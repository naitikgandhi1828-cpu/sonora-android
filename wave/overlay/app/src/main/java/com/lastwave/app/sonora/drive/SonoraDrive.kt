/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora.drive

import com.lastwave.app.sonora.SonoraFlavor
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.util.Log
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.google.android.gms.auth.api.identity.AuthorizationRequest
import com.google.android.gms.auth.api.identity.AuthorizationResult
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.common.api.Scope
import com.google.android.gms.tasks.Tasks
import com.lastwave.app.sonora.library.SonoraLibrary
import com.lastwave.app.sonora.library.VideoToAudio
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.URLEncoder
import java.security.MessageDigest
import java.util.concurrent.TimeUnit

/**
 * Sonora's Google Drive: link Drive folders, download their songs to the phone
 * (Music/Sonora Wave/Google Drive), keep them synced. Videos in those folders
 * (YouTube downloads, say) become songs: only their sound is saved and the
 * downloaded video is thrown away. Drive itself is only read, never changed.
 */
object SonoraDrive {
    private const val TAG = "SonoraDrive"
    private const val API = "https://www.googleapis.com/drive/v3"
    const val DRIVE_DIR = "Google Drive"
    private val SCOPE = Scope("https://www.googleapis.com/auth/drive.readonly")
    private val AUDIO_EXT = setOf("mp3", "m4a", "aac", "flac", "ogg", "oga", "opus", "wav", "aif", "aiff", "alac", "wma", "ape", "wv", "dsf", "dff", "mka")

    data class Folder(val id: String, val name: String, val sync: Boolean = true)
    data class Item(val id: String, val name: String, val mime: String, val size: Long, val md5: String?) {
        val isFolder get() = mime == "application/vnd.google-apps.folder"
        val ext get() = name.substringAfterLast('.', "").lowercase()
        val isAudio get() = mime.startsWith("audio/") || ext in AUDIO_EXT
        val isVideo get() = mime.startsWith("video/") || ext in VideoToAudio.VIDEO_EXTENSIONS
    }

    data class State(
        val connected: Boolean = false,
        val needsReconnect: Boolean = false,
        val folders: List<Folder> = emptyList(),
        val wifiOnly: Boolean = true,
        val syncing: Boolean = false,
        val progress: String? = null,
        val lastResult: String? = null,
        val lastSyncAt: Long = 0L,
        val downloaded: Int = 0,
        val setupProblem: Boolean = false,
    )

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state
    private val syncLock = Mutex()
    @Volatile private var loaded = false

    private fun prefs(c: Context) = c.applicationContext.getSharedPreferences("sonora_drive", Context.MODE_PRIVATE)

    fun init(context: Context) {
        if (loaded) return
        loaded = true
        val p = prefs(context)
        val folders = runCatching {
            val a = JSONArray(p.getString("folders", "[]"))
            List(a.length()) { a.getJSONObject(it).let { o -> Folder(o.getString("id"), o.getString("name"), o.optBoolean("sync", true)) } }
        }.getOrDefault(emptyList())
        _state.value = State(
            connected = p.getBoolean("connected", false), folders = folders, wifiOnly = p.getBoolean("wifiOnly", true),
            lastSyncAt = p.getLong("lastSyncAt", 0L), lastResult = p.getString("lastResult", null), downloaded = done(context).length(),
        )
    }

    /** Called on app start: keeps the background sync scheduled and syncs once. */
    fun onAppStart(context: Context) {
        init(context)
        schedule(context)
        if (_state.value.connected && _state.value.folders.any { it.sync }) runOnce(context)
    }

    // --- Connecting ------------------------------------------------------------

    private fun request() = AuthorizationRequest.builder().setRequestedScopes(listOf(SCOPE)).build()

    sealed interface Connect {
        data class NeedsUser(val intent: PendingIntent) : Connect
        data object Connected : Connect
        data class Failed(val message: String, val setup: Boolean) : Connect
    }

    /** Starts connecting. If Google needs the user's OK, the UI launches [Connect.NeedsUser.intent]. */
    suspend fun connect(context: Context): Connect = withContext(Dispatchers.IO) {
        try {
            val r = Tasks.await(Identity.getAuthorizationClient(context).authorize(request()), 30, TimeUnit.SECONDS)
            if (r.hasResolution()) Connect.NeedsUser(r.pendingIntent!!) else finishConnect(context, r)
        } catch (t: Throwable) {
            failure(t)
        }
    }

    /** The user's answer from Google's consent screen. */
    fun onConsent(context: Context, data: Intent?): Connect = try {
        finishConnect(context, Identity.getAuthorizationClient(context).getAuthorizationResultFromIntent(data))
    } catch (t: Throwable) {
        failure(t)
    }

    private fun finishConnect(context: Context, r: AuthorizationResult): Connect {
        if (r.accessToken.isNullOrBlank()) return Connect.Failed("Google didn't give access to Drive.", setup = false)
        prefs(context).edit().putBoolean("connected", true).apply()
        _state.update { it.copy(connected = true, needsReconnect = false, setupProblem = false) }
        schedule(context)
        return Connect.Connected
    }

    private fun failure(t: Throwable): Connect {
        Log.w(TAG, "Drive connect failed", t)
        val cause = (t as? java.util.concurrent.ExecutionException)?.cause ?: t
        val code = (cause as? ApiException)?.statusCode
        // 10 = DEVELOPER_ERROR: no OAuth client for this app's package + signing key.
        val setup = code == 10 || cause.message.orEmpty().contains("10:")
        _state.update { it.copy(setupProblem = setup) }
        return Connect.Failed(
            if (setup) "Google Drive isn't set up for ${SonoraFlavor.NAME} yet. See the steps below." else "Couldn't connect: ${cause.message ?: cause.javaClass.simpleName}",
            setup,
        )
    }

    fun disconnect(context: Context) {
        prefs(context).edit().putBoolean("connected", false).apply()
        _state.update { it.copy(connected = false, needsReconnect = false) }
        schedule(context)
    }

    /** A fresh access token without asking the user, or null if they must reconnect. */
    private fun token(context: Context): String? = runCatching {
        val r = Tasks.await(Identity.getAuthorizationClient(context).authorize(request()), 30, TimeUnit.SECONDS)
        if (r.hasResolution()) null else r.accessToken
    }.getOrNull().also { if (it == null) _state.update { s -> s.copy(needsReconnect = true) } }

    /** The package name and signing SHA-1 Google Cloud needs for an Android OAuth client. */
    fun setupInfo(context: Context): Pair<String, String> {
        val sha1 = runCatching {
            val pm = context.packageManager
            @Suppress("DEPRECATION")
            val sig = pm.getPackageInfo(context.packageName, PackageManager.GET_SIGNING_CERTIFICATES).signingInfo!!.apkContentsSigners[0]
            MessageDigest.getInstance("SHA-1").digest(sig.toByteArray()).joinToString(":") { "%02X".format(it) }
        }.getOrDefault("?")
        return context.packageName to sha1
    }

    // --- Folders -----------------------------------------------------------

    /** Folders inside [parent] ("root" = My Drive, null = Shared with me). */
    suspend fun listFolders(context: Context, parent: String?): List<Item> = withContext(Dispatchers.IO) {
        val t = token(context) ?: error("Connect Google Drive first.")
        val q = if (parent == null) "sharedWithMe and mimeType='application/vnd.google-apps.folder' and trashed=false"
        else "'$parent' in parents and mimeType='application/vnd.google-apps.folder' and trashed=false"
        list(t, q).sortedBy { it.name.lowercase() }
    }

    fun addFolder(context: Context, id: String, name: String) {
        saveFolders(context, _state.value.folders.filterNot { it.id == id } + Folder(id, name, true))
        schedule(context)
        runOnce(context)
    }

    fun setSynced(context: Context, id: String, sync: Boolean) {
        saveFolders(context, _state.value.folders.map { if (it.id == id) it.copy(sync = sync) else it })
        schedule(context)
    }

    fun removeFolder(context: Context, id: String) {
        saveFolders(context, _state.value.folders.filterNot { it.id == id })
        schedule(context)
    }

    fun setWifiOnly(context: Context, on: Boolean) {
        prefs(context).edit().putBoolean("wifiOnly", on).apply()
        _state.update { it.copy(wifiOnly = on) }
        schedule(context)
    }

    private fun saveFolders(context: Context, folders: List<Folder>) {
        val a = JSONArray().apply { folders.forEach { put(JSONObject().put("id", it.id).put("name", it.name).put("sync", it.sync)) } }
        prefs(context).edit().putString("folders", a.toString()).apply()
        _state.update { it.copy(folders = folders) }
    }

    // --- Sync ------------------------------------------------------------------

    /** Downloads what is new in every synced folder. Returns a one-line summary. */
    suspend fun syncNow(context: Context): String = withContext(Dispatchers.IO) { syncLocked(context) }

    private suspend fun syncLocked(context: Context): String = syncLock.withLock {
        init(context)
        val s = _state.value
        if (!s.connected) return "Connect Google Drive first."
        if (s.wifiOnly && isMetered(context)) return finish(context, "Waiting for Wi-Fi.")
        val token = token(context) ?: return finish(context, "Reconnect Google Drive to keep syncing.")
        _state.update { it.copy(syncing = true, progress = "Looking for new songs…") }
        var added = 0
        var converted = 0
        var failed = 0
        try {
            val done = done(context)
            for (f in s.folders.filter { it.sync }) {
                walk(token, f.id, SonoraLibrary.safeName(f.name)) { item, path ->
                    val known = done.optJSONObject(item.id)
                    if (known != null && (item.md5 == null || known.optString("md5") == item.md5)) return@walk
                    if (!item.isAudio && !item.isVideo) return@walk
                    _state.update { it.copy(progress = "Downloading ${item.name}") }
                    val ok = runCatching {
                        val subDir = "$DRIVE_DIR/$path"
                        val uri = if (item.isAudio) {
                            download(token, item.id) { input ->
                                SonoraLibrary.saveAudio(context, input, SonoraLibrary.safeName(item.name), item.mime.takeIf { it.startsWith("audio/") } ?: "audio/mpeg", subDir)
                            }
                        } else {
                            // Only the sound is kept: the video is downloaded to a temp file and deleted.
                            val tmp = File(context.cacheDir, "sonora_drive_${item.id}.${item.ext.ifBlank { "mp4" }}")
                            try {
                                download(token, item.id) { input -> tmp.outputStream().use { input.copyTo(it) } }
                                VideoToAudio.convert(context, Uri.fromFile(tmp), subDir, item.name).uri.also { converted++ }
                            } finally {
                                tmp.delete()
                            }
                        }
                        done.put(item.id, JSONObject().put("uri", uri.toString()).put("md5", item.md5 ?: ""))
                        prefs(context).edit().putString("done", done.toString()).apply()
                        added++
                    }.onFailure { Log.w(TAG, "Couldn't sync ${item.name}", it) }.isSuccess
                    if (!ok) failed++
                }
            }
            if (added > 0) SonoraLibrary.library(context).rescanAll()
            val msg = buildString {
                append(if (added == 0) "Up to date." else "Added $added song${if (added == 1) "" else "s"}")
                if (converted > 0) append(" ($converted from videos)")
                if (failed > 0) append(", $failed couldn't be downloaded")
                if (added > 0) append(".")
            }
            _state.update { it.copy(downloaded = done.length()) }
            return finish(context, msg)
        } catch (t: Throwable) {
            Log.w(TAG, "Drive sync failed", t)
            return finish(context, "Sync failed: ${t.message ?: t.javaClass.simpleName}")
        }
    }

    private fun finish(context: Context, msg: String): String {
        val now = System.currentTimeMillis()
        prefs(context).edit().putString("lastResult", msg).putLong("lastSyncAt", now).apply()
        _state.update { it.copy(syncing = false, progress = null, lastResult = msg, lastSyncAt = now) }
        return msg
    }

    /** Deletes the songs downloaded from Drive (Drive itself is untouched). */
    suspend fun removeDownloads(context: Context): Int = withContext(Dispatchers.IO) {
        val done = done(context)
        var n = 0
        for (k in done.keys()) {
            val uri = done.optJSONObject(k)?.optString("uri")?.takeIf { it.isNotBlank() } ?: continue
            val u = Uri.parse(uri)
            val ok = runCatching {
                if (android.provider.DocumentsContract.isDocumentUri(context, u)) android.provider.DocumentsContract.deleteDocument(context.contentResolver, u)
                else context.contentResolver.delete(u, null, null) > 0
            }.getOrDefault(false)
            if (ok) n++
        }
        prefs(context).edit().putString("done", "{}").apply()
        _state.update { it.copy(downloaded = 0) }
        SonoraLibrary.library(context).rescanAll()
        n
    }

    private fun done(context: Context) = runCatching { JSONObject(prefs(context).getString("done", "{}")!!) }.getOrDefault(JSONObject())

    private suspend fun walk(token: String, folderId: String, path: String, visit: suspend (Item, String) -> Unit) {
        for (item in list(token, "'$folderId' in parents and trashed=false")) {
            if (item.isFolder) walk(token, item.id, "$path/${SonoraLibrary.safeName(item.name)}", visit) else visit(item, path)
        }
    }

    private fun list(token: String, q: String): List<Item> {
        val out = mutableListOf<Item>()
        var page: String? = null
        do {
            val url = "$API/files?q=${URLEncoder.encode(q, "UTF-8")}&pageSize=1000&supportsAllDrives=true&includeItemsFromAllDrives=true" +
                "&fields=nextPageToken,files(id,name,mimeType,size,md5Checksum)" + (page?.let { "&pageToken=$it" } ?: "")
            val j = SonoraLibrary.http.newCall(Request.Builder().url(url).header("Authorization", "Bearer $token").build()).execute().use { r ->
                check(r.isSuccessful) { driveError(r.code, r.body?.string()) }
                JSONObject(r.body!!.string())
            }
            val files = j.optJSONArray("files") ?: JSONArray()
            for (i in 0 until files.length()) {
                val o = files.getJSONObject(i)
                out += Item(o.getString("id"), o.optString("name"), o.optString("mimeType"), o.optLong("size"), o.optString("md5Checksum").ifBlank { null })
            }
            page = j.optString("nextPageToken").ifBlank { null }
        } while (page != null)
        return out
    }

    private inline fun <T> download(token: String, id: String, use: (java.io.InputStream) -> T): T {
        val req = Request.Builder().url("$API/files/$id?alt=media&supportsAllDrives=true").header("Authorization", "Bearer $token").build()
        SonoraLibrary.http.newCall(req).execute().use { r ->
            check(r.isSuccessful) { driveError(r.code, r.body?.string()) }
            return r.body!!.byteStream().use(use)
        }
    }

    private fun driveError(code: Int, body: String?): String = when {
        body.orEmpty().contains("accessNotConfigured") || body.orEmpty().contains("SERVICE_DISABLED") ->
            "The Google Drive API isn't switched on for your Google Cloud project. Enable “Google Drive API” in the Cloud Console."
        code == 401 -> "Google Drive asked to sign in again."
        code == 403 && body.orEmpty().contains("downloadQuota") -> "Google Drive's download limit was reached. Try again later."
        code == 403 -> "Google Drive refused this file."
        code == 404 -> "This file is no longer in Google Drive."
        code == 429 || code >= 500 -> "Google Drive is busy right now. Try again in a moment."
        else -> "Google Drive answered with error $code."
    }

    private fun isMetered(context: Context): Boolean {
        val cm = context.getSystemService(ConnectivityManager::class.java) ?: return true
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return true
        return !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
    }

    // --- Background sync -------------------------------------------------------

    private const val PERIODIC = "sonora-drive-sync"
    private const val ONCE = "sonora-drive-sync-now"

    private fun constraints() = Constraints.Builder()
        .setRequiredNetworkType(if (_state.value.wifiOnly) NetworkType.UNMETERED else NetworkType.CONNECTED).build()

    /** Every 6 hours while connected with a synced folder; nothing otherwise. */
    fun schedule(context: Context) {
        val wm = runCatching { WorkManager.getInstance(context) }.getOrNull() ?: return
        val s = _state.value
        if (s.connected && s.folders.any { it.sync }) {
            wm.enqueueUniquePeriodicWork(
                PERIODIC, ExistingPeriodicWorkPolicy.UPDATE,
                PeriodicWorkRequestBuilder<SonoraDriveWorker>(6, TimeUnit.HOURS).setConstraints(constraints()).build(),
            )
        } else {
            wm.cancelUniqueWork(PERIODIC)
        }
    }

    fun runOnce(context: Context) {
        val wm = runCatching { WorkManager.getInstance(context) }.getOrNull() ?: return
        wm.enqueueUniqueWork(ONCE, ExistingWorkPolicy.KEEP, OneTimeWorkRequestBuilder<SonoraDriveWorker>().setConstraints(constraints()).build())
    }
}

class SonoraDriveWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        SonoraDrive.syncNow(applicationContext)
        return Result.success()
    }
}
