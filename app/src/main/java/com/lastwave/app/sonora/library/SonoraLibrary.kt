/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora.library

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.IntentSender
import android.net.Uri
import android.os.Build
import android.provider.DocumentsContract
import android.provider.MediaStore
import android.provider.OpenableColumns
import android.util.Log
import com.lastwave.app.data.generate.GeneratedTrack
import com.lastwave.app.data.generate.isLocalFile
import com.lastwave.app.data.localmusic.LocalMusicLibrary
import com.lastwave.app.data.playlist.PlaylistRepository
import com.lastwave.app.playback.MusicPlayer
import com.lastwave.app.sonora.SonoraDsp
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.io.File
import java.io.InputStream
import java.net.URLEncoder
import java.security.MessageDigest
import java.util.concurrent.TimeUnit

@EntryPoint
@InstallIn(SingletonComponent::class)
interface SonoraWaveEntryPoint {
    fun localMusicLibrary(): LocalMusicLibrary
    fun playlistRepository(): PlaylistRepository
    fun musicPlayer(): MusicPlayer
    fun settingsPreferences(): com.lastwave.app.data.local.SettingsPreferences
}

/**
 * Sonora 1.9's library tools for LastWave's local songs: duplicate copies,
 * covers from the web, and the shared "save into Music/Sonora Wave" path used
 * by video conversion and Google Drive.
 */
object SonoraLibrary {
    private const val TAG = "SonoraLibrary"
    const val MUSIC_DIR = "Music/" + com.lastwave.app.sonora.SonoraFlavor.NAME

    private fun entry(context: Context) =
        EntryPointAccessors.fromApplication(context.applicationContext, SonoraWaveEntryPoint::class.java)

    fun library(context: Context): LocalMusicLibrary = entry(context).localMusicLibrary()

    suspend fun localSongs(context: Context): List<GeneratedTrack> =
        entry(context).playlistRepository().getLocalSongs()?.tracks.orEmpty().filter { it.isLocalFile() }

    val http: OkHttpClient by lazy {
        OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS).build()
    }

    // --- Duplicate Songs ---------------------------------------------------

    /**
     * A local song's file. [key] names the file itself: two library entries
     * with the same key are one file listed twice, never two copies.
     * [urls] are every library entry that points at this file.
     */
    data class SongFile(
        val track: GeneratedTrack,
        val sizeBytes: Long,
        val ext: String,
        val mediaUri: Uri?,
        val label: String,
        val key: String = track.url,
        val urls: List<String> = listOf(track.url),
    )
    data class DuplicateGroup(val keep: SongFile, val copies: List<SongFile>)

    /**
     * [sure]: Sonora's clear duplicates. [possible]: same song by its loose
     * rules, for the user to confirm. [listedTwice]: one file that appears more
     * than once in the library (only the extra entries go, the file stays).
     */
    data class Duplicates(
        val sure: List<DuplicateGroup>,
        val possible: List<DuplicateGroup>,
        val listedTwice: List<DuplicateGroup> = emptyList(),
        /** Video files (MP4…) of songs that are also in the library as audio: keep = the audio. */
        val videoCopies: List<DuplicateGroup> = emptyList(),
        /** Songs that are only in the library as video files, grouped by song. */
        val videoOnly: List<List<SongFile>> = emptyList(),
    )

    /** An MP4/MKV/WebM… file that really has a picture (an .mp4 with only sound is a song). */
    fun isVideoFile(context: Context, f: SongFile): Boolean {
        if (f.ext.lowercase() !in VideoToAudio.VIDEO_EXTENSIONS) return false
        val r = android.media.MediaMetadataRetriever()
        return try {
            val url = f.track.url
            if (url.startsWith("/")) r.setDataSource(url) else r.setDataSource(context, Uri.parse(url))
            r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_HAS_VIDEO) == "yes"
        } catch (_: Throwable) {
            false
        } finally {
            runCatching { r.release() }
        }
    }

    fun uriOf(f: SongFile): Uri = f.track.url.let { if (it.startsWith("/")) Uri.fromFile(File(it)) else Uri.parse(it) }

    /**
     * Sonora 1.9's duplicate rules, run from Sonora's own code (DuplicateFinder):
     * clear duplicates share its signature (same folded title, artist without
     * "feat.", album, and length to the second); possible duplicates share its
     * loose title (labels like "(Remastered)" dropped) and primary artist with
     * lengths within 3 s. The better copy is Sonora's isBetter (lossless, higher
     * bitrate, larger…). Entries for the same file are merged first, so a
     * song is never "deleted" as a copy of itself.
     */
    suspend fun findDuplicates(context: Context): Duplicates = withContext(Dispatchers.IO) {
        val api = SonoraDsp.load(context) ?: error("Sonora's library code couldn't load on this phone.")
        data class Row(val file: SongFile, val quality: Any, val sig: String, val loose: String, val sec: Double, val tags: String)
        val described = localSongs(context).map { describe(context, it) }
        val byFile = described.groupBy { it.key }
        val listedTwice = byFile.values.filter { it.size > 1 }.map { DuplicateGroup(it.first(), it.drop(1)) }
        val rows = byFile.values.map { same ->
            val f = same.first().copy(urls = same.map { it.track.url })
            val t = f.track
            val sec = (t.durationMs ?: 0L) / 1000.0
            Row(
                f, api.qualityTrack(t.url, f.label, t.name, t.artist, t.album.orEmpty(), sec, f.sizeBytes, f.ext),
                api.duplicateSignature(t.name, t.artist, t.albumArtist.orEmpty(), t.album.orEmpty(), f.label, sec),
                api.looseKey(t.name, t.artist, t.albumArtist.orEmpty(), t.album.orEmpty(), f.label), sec,
                // Sonora's signature without the length: same title, artist and album.
                api.duplicateSignature(t.name, t.artist, t.albumArtist.orEmpty(), t.album.orEmpty(), f.label, 0.0),
            )
        }
        fun group(rs: List<Row>): DuplicateGroup {
            var best = rs.first()
            for (r in rs.drop(1)) if (api.isBetter(r.quality, best.quality)) best = r
            return DuplicateGroup(best.file, rs.filter { it !== best }.map { it.file })
        }
        // Videos are never "the better copy" of a song: they are handled on their own.
        val videoKeys = rows.filter { isVideoFile(context, it.file) }.map { it.file.key }.toHashSet()
        val videoRows = rows.filter { it.file.key in videoKeys }
        val audioRows = rows.filter { it.file.key !in videoKeys }
        val audioByLoose = audioRows.filter { it.loose.substringBefore('\u001f').isNotBlank() }.groupBy { it.loose }
        val videoCopies = mutableListOf<DuplicateGroup>()
        val videoOnly = mutableListOf<List<SongFile>>()
        videoRows.groupBy { it.loose }.forEach { (loose, vids) ->
            val audio = audioByLoose[loose]
            if (audio != null && loose.substringBefore('\u001f').isNotBlank()) videoCopies += DuplicateGroup(group(audio).keep, vids.map { it.file })
            else videoOnly += vids.map { it.file }
        }
        /** Splits rows into runs whose lengths are within [gap] s of each other (unknown lengths join the first run). */
        fun clusters(rs: List<Row>, gap: Double): List<List<Row>> {
            val unknown = rs.filter { it.sec <= 0 }
            val known = rs.filter { it.sec > 0 }.sortedBy { it.sec }
            if (known.isEmpty()) return listOf(unknown)
            val out = mutableListOf(mutableListOf(known.first()))
            for (r in known.drop(1)) if (r.sec - out.last().last().sec <= gap) out.last() += r else out += mutableListOf(r)
            out.first().addAll(0, unknown)
            return out
        }
        // Clear duplicates: same title, artist and album, lengths within 3 s
        // (a re-encode or another download of the same song is often a second
        // or two longer, which Sonora's to-the-second rule missed).
        val sure = audioRows.groupBy { it.tags }.values.flatMap { clusters(it, 3.0) }.filter { it.size > 1 }
        val inSure = sure.flatten().map { it.file.key }.toHashSet()
        // Possible: same song by Sonora's loose title (labels like "(Remastered)"
        // dropped, album ignored), lengths within 10 s.
        val possible = audioRows.filter { it.loose.substringBefore('\u001f').isNotBlank() }
            .groupBy { it.loose }.values.flatMap { clusters(it, 10.0) }
            .filter { c -> c.size > 1 && !c.all { it.file.key in inSure } }
            .map { c ->
                // Keep one representative of each clear group, so a song isn't offered twice.
                val seen = HashSet<String>()
                c.filter { r -> r.file.key !in inSure || seen.add(sure.first { g -> g.any { it.file.key == r.file.key } }.first().file.key) }
            }
            .filter { it.size > 1 }
        Duplicates(sure.map(::group), possible.map(::group), listedTwice, videoCopies, videoOnly)
    }

    /** Size, extension, MediaStore row and file identity of a local song (path, SAF document or media URI). */
    fun describe(context: Context, t: GeneratedTrack): SongFile {
        val url = t.url
        var size = 0L
        var name = Uri.decode(url.substringAfterLast('/')).substringAfterLast('/').substringAfterLast(':')
        var path: String? = null
        var docId: String? = null
        when {
            url.startsWith("/") -> { path = url; size = File(url).length() }
            url.startsWith("file://") -> { path = Uri.parse(url).path; size = File(path.orEmpty()).length() }
            else -> runCatching {
                val uri = Uri.parse(url)
                context.contentResolver.query(uri, arrayOf(OpenableColumns.SIZE, OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                    if (c.moveToFirst()) { size = c.getLong(0); name = c.getString(1) ?: name }
                }
                if (DocumentsContract.isDocumentUri(context, uri) && uri.authority == "com.android.externalstorage.documents") {
                    val id = DocumentsContract.getDocumentId(uri)
                    docId = id
                    val volume = id.substringBefore(':')
                    val rel = id.substringAfter(':')
                    path = if (volume == "primary") "/storage/emulated/0/$rel" else "/storage/$volume/$rel"
                }
            }
        }
        val media = when {
            url.startsWith("content://media/") -> Uri.parse(url)
            else -> path?.let { mediaUriForPath(context, it) }
                ?: docId?.let { mediaUriForDocument(context, it) }
                ?: mediaUriByNameAndSize(context, name, size)
        }
        val key = when {
            path != null -> "p:" + path!!.replace("/sdcard/", "/storage/emulated/0/")
            media != null -> "m:" + ContentUris.parseId(media)
            else -> "u:$url"
        }
        return SongFile(t, size, name.substringAfterLast('.', ""), media, name, key)
    }

    private fun mediaUriForPath(context: Context, path: String): Uri? = runCatching {
        val collection = MediaStore.Audio.Media.getContentUri(MediaStore.VOLUME_EXTERNAL)
        @Suppress("DEPRECATION")
        context.contentResolver.query(collection, arrayOf(MediaStore.Audio.Media._ID), "${MediaStore.Audio.Media.DATA}=?", arrayOf(path), null)?.use { c ->
            if (c.moveToFirst()) ContentUris.withAppendedId(collection, c.getLong(0)) else null
        }
    }.getOrNull()

    /** SAF document "primary:Music/a.mp3" or "1A2B-3C4D:Music/a.mp3" (SD card) → its MediaStore row. */
    private fun mediaUriForDocument(context: Context, docId: String): Uri? = runCatching {
        val volume = docId.substringBefore(':').let { if (it == "primary") MediaStore.VOLUME_EXTERNAL_PRIMARY else it.lowercase() }
        val rel = docId.substringAfter(':')
        val dir = rel.substringBeforeLast('/', "").let { if (it.isEmpty()) "" else "$it/" }
        val collection = MediaStore.Audio.Media.getContentUri(volume)
        context.contentResolver.query(
            collection, arrayOf(MediaStore.Audio.Media._ID),
            "${MediaStore.Audio.Media.RELATIVE_PATH}=? AND ${MediaStore.Audio.Media.DISPLAY_NAME}=?",
            arrayOf(dir, rel.substringAfterLast('/')), null,
        )?.use { c -> if (c.moveToFirst()) ContentUris.withAppendedId(collection, c.getLong(0)) else null }
    }.getOrNull()

    /** Last try: exactly one song on the phone with this file name and size. */
    private fun mediaUriByNameAndSize(context: Context, name: String, size: Long): Uri? = runCatching {
        if (name.isBlank() || size <= 0) return@runCatching null
        val collection = MediaStore.Audio.Media.getContentUri(MediaStore.VOLUME_EXTERNAL)
        context.contentResolver.query(
            collection, arrayOf(MediaStore.Audio.Media._ID),
            "${MediaStore.Audio.Media.DISPLAY_NAME}=? AND ${MediaStore.Audio.Media.SIZE}=?", arrayOf(name, size.toString()), null,
        )?.use { c -> if (c.count == 1 && c.moveToFirst()) ContentUris.withAppendedId(collection, c.getLong(0)) else null }
    }.getOrNull()

    /**
     * Android asks the user once to confirm deleting other apps' files. Null
     * when nothing needs asking (or on Android 10, where [deleteNow] tries).
     */
    fun deleteRequest(context: Context, files: List<SongFile>): IntentSender? {
        val uris = files.mapNotNull { it.mediaUri }.distinct()
        if (uris.isEmpty() || Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return null
        return MediaStore.createDeleteRequest(context.contentResolver, uris).intentSender
    }

    /** Deletes what can be deleted without asking (and everything on Android 10 we may delete). */
    suspend fun deleteNow(context: Context, files: List<SongFile>): Int = withContext(Dispatchers.IO) {
        var n = 0
        for (f in files) {
            val ok = runCatching {
                when {
                    f.mediaUri != null && Build.VERSION.SDK_INT < Build.VERSION_CODES.R -> context.contentResolver.delete(f.mediaUri, null, null) > 0
                    f.mediaUri == null && f.track.url.startsWith("content://") ->
                        DocumentsContract.deleteDocument(context.contentResolver, Uri.parse(f.track.url))
                    f.mediaUri == null && f.track.url.startsWith("/") -> File(f.track.url).delete()
                    else -> false
                }
            }.getOrDefault(false)
            if (ok) n++
        }
        n
    }

    /** True when the song's file no longer exists. */
    fun isGone(context: Context, f: SongFile): Boolean = when {
        f.mediaUri != null -> runCatching {
            context.contentResolver.query(f.mediaUri, arrayOf(MediaStore.Audio.Media._ID), null, null, null)?.use { it.count == 0 } ?: true
        }.getOrDefault(true)
        f.track.url.startsWith("/") -> !File(f.track.url).exists()
        else -> runCatching { context.contentResolver.openInputStream(Uri.parse(f.track.url))?.close(); false }.getOrDefault(true)
    }

    /** Takes deleted songs (every entry of each) out of LastWave's library; returns how many files are gone. */
    suspend fun forget(context: Context, files: List<SongFile>): Int = withContext(Dispatchers.IO) {
        val gone = files.filter { isGone(context, it) }
        if (gone.isNotEmpty()) library(context).removeTracks(gone.flatMap { it.urls }.distinct())
        gone.size
    }

    /** One file listed more than once: drop the extra library entries, keep the file. */
    suspend fun removeExtraEntries(context: Context, groups: List<DuplicateGroup>): Int {
        val keep = groups.map { it.keep.track.url }.toSet()
        val extra = groups.flatMap { g -> g.copies.map { it.track.url } }.filter { it !in keep }.distinct()
        if (extra.isNotEmpty()) library(context).removeTracks(extra)
        return extra.size
    }

    // --- Find Album Art (Sonora: iTunes, Deezer, MusicBrainz / Cover Art Archive) --

    data class CoverCandidate(val source: String, val title: String, val thumbUrl: String, val fullUrl: String)
    data class Album(val title: String, val artist: String, val tracks: List<GeneratedTrack>) {
        val hasCover: Boolean get() = tracks.any { it.artworkUrl != null }
    }

    suspend fun albums(context: Context): List<Album> = localSongs(context)
        .groupBy { (it.album?.takeIf { a -> a.isNotBlank() } ?: it.name) to (it.albumArtist?.takeIf { a -> a.isNotBlank() } ?: it.artist) }
        .map { (k, v) -> Album(k.first, k.second, v) }
        .sortedWith(compareBy<Album> { it.hasCover }.thenBy { it.title.lowercase() })

    /** Only the album and artist names are sent, as in Sonora. */
    suspend fun searchCovers(album: String, artist: String): List<CoverCandidate> = withContext(Dispatchers.IO) {
        val term = "$artist $album".trim()
        val out = mutableListOf<CoverCandidate>()
        runCatching {
            val j = getJson("https://itunes.apple.com/search?entity=album&limit=8&term=${enc(term)}")
            val r = j.getJSONArray("results")
            for (i in 0 until r.length()) {
                val o = r.getJSONObject(i)
                val small = o.optString("artworkUrl100")
                if (small.isBlank()) continue
                out += CoverCandidate("iTunes", o.optString("collectionName"), small, small.replace("100x100bb", "1200x1200bb"))
            }
        }.onFailure { Log.w(TAG, "iTunes cover search failed", it) }
        runCatching {
            val j = getJson("https://api.deezer.com/search/album?limit=8&q=${enc(term)}")
            val d = j.getJSONArray("data")
            for (i in 0 until d.length()) {
                val o = d.getJSONObject(i)
                val big = o.optString("cover_xl")
                if (big.isBlank()) continue
                out += CoverCandidate("Deezer", o.optString("title"), o.optString("cover_medium", big), big)
            }
        }.onFailure { Log.w(TAG, "Deezer cover search failed", it) }
        runCatching {
            val q = "release:\"${album.replace("\"", "")}\" AND artist:\"${artist.replace("\"", "")}\""
            val j = getJson("https://musicbrainz.org/ws/2/release?fmt=json&limit=6&query=${enc(q)}")
            val r = j.getJSONArray("releases")
            for (i in 0 until r.length()) {
                val o = r.getJSONObject(i)
                val id = o.optString("id")
                if (id.isBlank()) continue
                out += CoverCandidate("MusicBrainz", o.optString("title"),
                    "https://coverartarchive.org/release/$id/front-250", "https://coverartarchive.org/release/$id/front-1200")
            }
        }.onFailure { Log.w(TAG, "MusicBrainz cover search failed", it) }
        out.distinctBy { it.fullUrl }
    }

    /** The album (as [albums] groups it) of the local song at [url]; just that song if it isn't in the library. */
    suspend fun albumFor(context: Context, url: String, title: String, artist: String): Album {
        val songs = localSongs(context)
        val t = songs.firstOrNull { it.url == url } ?: return Album(title, artist, listOf(GeneratedTrack(name = title, artist = artist, url = url)))
        val name = t.album?.takeIf { it.isNotBlank() } ?: t.name
        val by = t.albumArtist?.takeIf { it.isNotBlank() } ?: t.artist
        val same = if (t.album.isNullOrBlank()) listOf(t) else songs.filter {
            it.album == t.album && (it.albumArtist?.takeIf { a -> a.isNotBlank() } ?: it.artist) == by
        }
        return Album(name, by, same)
    }

    /** Shows a newly chosen cover in the player right away (queue and Now Playing). */
    fun showInPlayer(player: MusicPlayer, urls: Set<String>, art: String) {
        player._state.update { s ->
            s.copy(
                current = s.current?.let { if (it.playbackUrl in urls) it.copy(artworkUrl = art) else it },
                queue = s.queue.map { if (it.playbackUrl in urls) it.copy(artworkUrl = art) else it },
            )
        }
    }

    /** Downloads [cover] and sets it on every song of the album. Returns the cover's file URI. */
    suspend fun applyCover(context: Context, tracks: List<GeneratedTrack>, cover: CoverCandidate): String = withContext(Dispatchers.IO) {
        val dir = File(context.filesDir, "sonora_covers").apply { mkdirs() }
        val file = File(dir, sha1(cover.fullUrl) + ".jpg")
        if (!file.isFile || file.length() == 0L) {
            val ok = download(cover.fullUrl, file) || download(cover.thumbUrl, file)
            check(ok) { "Couldn't download that cover." }
        }
        val art = Uri.fromFile(file).toString()
        entry(context).playlistRepository().mergeLocalSongs(
            updates = tracks.associate { it.url to it.copy(artworkUrl = art) },
            additions = emptyList(),
        )
        art
    }

    /** Saves changed songs in LastWave's library (Local songs). */
    suspend fun updateSongs(context: Context, updates: Map<String, GeneratedTrack>) {
        entry(context).playlistRepository().mergeLocalSongs(updates = updates, additions = emptyList())
    }

    /** Sonora's "download missing artwork": first good match for each album without a cover. */
    suspend fun fillMissingCovers(context: Context, progress: (Int, Int) -> Unit): Int {
        val missing = albums(context).filter { !it.hasCover && it.title.isNotBlank() }
        var done = 0
        missing.forEachIndexed { i, a ->
            progress(i, missing.size)
            val c = searchCovers(a.title, a.artist).firstOrNull() ?: return@forEachIndexed
            if (runCatching { applyCover(context, a.tracks, c) }.isSuccess) done++
        }
        progress(missing.size, missing.size)
        return done
    }

    // --- Saving into Music/Sonora Wave ---------------------------------------

    /** Writes [source] as a new song in Music/Sonora Wave/[subDir]; Android indexes it at once. */
    /** The Download location chosen in Sonora (also LastWave's), when it is still usable. */
    fun downloadTree(context: Context): Uri? = runCatching {
        val s = kotlinx.coroutines.runBlocking(Dispatchers.IO) {
            kotlinx.coroutines.withTimeoutOrNull(3000) { entry(context).settingsPreferences().settings.first().downloadTreeUri }
        }.orEmpty()
        if (com.lastwave.app.data.download.SafTreeFiles.hasPersistedAccess(context, s)) com.lastwave.app.data.download.SafTreeFiles.parseTreeUri(s) else null
    }.getOrNull()

    /** Where Sonora's tools save songs, for showing the user. */
    fun downloadLocationLabel(context: Context): String {
        val s = runCatching {
            kotlinx.coroutines.runBlocking(Dispatchers.IO) { entry(context).settingsPreferences().settings.first().downloadTreeUri }
        }.getOrDefault("")
        return com.lastwave.app.data.download.SafTreeFiles.describeLocation(context, s) ?: "Internal storage › $MUSIC_DIR"
    }

    suspend fun setDownloadTree(context: Context, uri: Uri?) {
        val prefs = entry(context).settingsPreferences()
        val old = prefs.settings.first().downloadTreeUri
        if (uri == null) {
            com.lastwave.app.data.download.SafTreeFiles.releasePersistedAccess(context, old)
            prefs.setDownloadTreeUri("")
        } else {
            prefs.setDownloadTreeUri(uri.toString())
        }
    }

    /**
     * Saves a song: into the Download location the user chose (any folder, SD
     * card too), else Music/<app>/[subDir] on internal storage.
     */
    fun saveAudio(context: Context, source: InputStream, displayName: String, mime: String, subDir: String): Uri {
        downloadTree(context)?.let { tree ->
            val doc = com.lastwave.app.data.download.SafTreeFiles.createFile(context, tree, subDir.split('/'), displayName, mime)
                ?: error("Couldn't create $displayName in your Download location. Choose it again in Sonora → Library.")
            try {
                com.lastwave.app.data.download.SafTreeFiles.openWriteStream(context, doc)?.use { out -> source.copyTo(out) }
                    ?: error("Couldn't write $displayName")
            } catch (t: Throwable) {
                runCatching { DocumentsContract.deleteDocument(context.contentResolver, doc) }
                throw t
            }
            return doc
        }
        val values = ContentValues().apply {
            put(MediaStore.Audio.Media.DISPLAY_NAME, displayName)
            put(MediaStore.Audio.Media.MIME_TYPE, mime)
            put(MediaStore.Audio.Media.RELATIVE_PATH, listOf(MUSIC_DIR, subDir).filter { it.isNotBlank() }.joinToString("/"))
            put(MediaStore.Audio.Media.IS_PENDING, 1)
        }
        val resolver = context.contentResolver
        val uri = resolver.insert(MediaStore.Audio.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY), values)
            ?: error("Android refused to create $displayName")
        try {
            resolver.openOutputStream(uri)?.use { out -> source.copyTo(out) } ?: error("Couldn't write $displayName")
            resolver.update(uri, ContentValues().apply { put(MediaStore.Audio.Media.IS_PENDING, 0) }, null, null)
        } catch (t: Throwable) {
            runCatching { resolver.delete(uri, null, null) }
            throw t
        }
        return uri
    }

    /** True when LastWave only scans chosen folders, so Music/Sonora Wave must be one of them. */
    fun needsSonoraFolder(context: Context): Boolean {
        val folders = library(context).folders.value
        return folders.isNotEmpty() && folders.none { l -> library(context).folderLabel(l).let { it == MUSIC_DIR || MUSIC_DIR.startsWith("$it/") || it == "Internal storage" } }
    }

    /** Initial location for the folder picker: Music/Sonora Wave. */
    fun sonoraFolderHint(): Uri =
        DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:$MUSIC_DIR")

    fun safeName(s: String) = s.replace(Regex("[\\\\/:*?\"<>|\\p{Cntrl}]"), "_").trim().ifBlank { "Untitled" }

    // --- HTTP ----------------------------------------------------------------

    private fun enc(s: String) = URLEncoder.encode(s, "UTF-8")

    private fun getJson(url: String): JSONObject {
        val req = Request.Builder().url(url).header("User-Agent", "SonoraWave/1.0 (github.com/naitikgandhi1828-cpu/sonora-android)").build()
        http.newCall(req).execute().use { r ->
            check(r.isSuccessful) { "HTTP ${r.code}" }
            return JSONObject(r.body!!.string())
        }
    }

    private fun download(url: String, to: File): Boolean = runCatching {
        val req = Request.Builder().url(url).header("User-Agent", "SonoraWave/1.0").build()
        http.newCall(req).execute().use { r ->
            if (!r.isSuccessful) return false
            val tmp = File(to.path + ".part")
            r.body!!.byteStream().use { i -> tmp.outputStream().use { o -> i.copyTo(o) } }
            tmp.length() > 0 && tmp.renameTo(to)
        }
    }.getOrDefault(false)

    private fun sha1(s: String) = MessageDigest.getInstance("SHA-1").digest(s.toByteArray()).joinToString("") { "%02x".format(it) }
}
