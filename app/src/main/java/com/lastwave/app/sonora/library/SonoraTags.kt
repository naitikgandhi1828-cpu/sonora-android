/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora.library

import com.lastwave.app.sonora.SonoraFlavor
import android.app.RecoverableSecurityException
import android.content.Context
import android.content.IntentSender
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import com.lastwave.app.data.generate.GeneratedTrack
import com.lastwave.app.playback.MusicPlayer
import com.lastwave.app.sonora.SonoraDsp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import okhttp3.Request
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.lang.reflect.InvocationTargetException
import java.net.URLEncoder
import java.security.MessageDigest
import java.util.UUID

/**
 * Sonora 1.9's Edit Tags, on LastWave's local songs.
 *
 * Reading and writing the file is done by Sonora's own tag code, run from
 * Sonora's dex unchanged: TagReader.parse (MP3 ID3, FLAC, MP4/M4A, Ogg…) and
 * BytesKt.write$3, Sonora's writer for MP3, FLAC and M4A/MP4/ALAC. The song is
 * edited in a private copy and copied back only after Sonora's writer has
 * finished, so a failed save never leaves a half-written song.
 */
object SonoraTags {
    /** What Sonora's writer can save into (its write$3 dispatch). */
    val WRITABLE = setOf("mp3", "flac", "m4a", "m4b", "mp4", "alac", "aac")

    data class Tags(
        val title: String = "",
        val artist: String = "",
        val albumArtist: String = "",
        val album: String = "",
        val genre: String = "",
        val composer: String = "",
        val year: String = "",
        val trackNumber: String = "",
        val trackTotal: String = "",
        val discNumber: String = "",
        val comment: String = "",
        val lyrics: String = "",
    )

    sealed class Cover {
        object Keep : Cover()
        object Remove : Cover()
        class Replace(val data: ByteArray) : Cover()
    }

    class Song(
        val track: GeneratedTrack,
        val file: SonoraLibrary.SongFile,
        val ext: String,
        val writable: Boolean,
        val tags: Tags,
        val artwork: ByteArray?,
        internal val dir: File,
        internal val original: File,
    ) {
        val formatLabel: String get() = buildString {
            append(ext.uppercase().ifBlank { "Audio" })
            if (file.sizeBytes > 0) append(" · %.1f MB".format(java.util.Locale.ROOT, file.sizeBytes / 1_048_576.0))
        }
    }

    /** Android has to ask before Sonora Wave may change another app's song. */
    class NeedsPermission(val intentSender: IntentSender) : Exception("Android needs your permission to change this song.")

    class SaveError(message: String) : Exception(message)

    // --- Sonora's classes ----------------------------------------------------

    private class Handles(api: SonoraDsp.Api) {
        val tagSet = api.sonoraClass("com.sonora.player.tags.TagSet")
        val tagSetCtor = tagSet.getConstructor(
            String::class.java, String::class.java, String::class.java, String::class.java, String::class.java, String::class.java,
            Int::class.javaObjectType, Int::class.javaObjectType, Int::class.javaObjectType, Int::class.javaObjectType, String::class.java, String::class.java,
        )
        val change = api.sonoraClass("com.sonora.player.tags.ArtworkChange")
        val keep: Any = api.sonoraClass("com.sonora.player.tags.ArtworkChange\$Keep").getField("INSTANCE").get(null)!!
        val remove: Any = api.sonoraClass("com.sonora.player.tags.ArtworkChange\$Remove").getField("INSTANCE").get(null)!!
        val replace = api.sonoraClass("com.sonora.player.tags.ArtworkChange\$Replace").getConstructor(ByteArray::class.java)
        val reader = api.sonoraClass("com.sonora.player.tags.TagReader")
        val parse = reader.getMethod("parse", File::class.java, Boolean::class.javaPrimitiveType)
        val write = api.sonoraClass("com.sonora.player.tags.BytesKt").getMethod("write\$3", tagSet, change, File::class.java)
    }

    @Volatile private var handles: Handles? = null

    private fun handles(context: Context): Handles {
        handles?.let { return it }
        val api = SonoraDsp.load(context) ?: throw SaveError("Sonora's tag code couldn't load on this phone.")
        return Handles(api).also { handles = it }
    }

    // --- Load ------------------------------------------------------------------

    /** Copies the song into a private folder and reads its tags with Sonora's reader. */
    suspend fun load(context: Context, url: String): Song = withContext(Dispatchers.IO) {
        val track = SonoraLibrary.localSongs(context).firstOrNull { it.url == url }
            ?: GeneratedTrack(name = url.substringAfterLast('/').substringBeforeLast('.'), artist = "", url = url)
        val file = SonoraLibrary.describe(context, track)
        val ext = file.ext.lowercase().ifBlank { url.substringAfterLast('.', "").lowercase() }
        val dir = File(context.cacheDir, "sonora_tags/" + UUID.randomUUID()).apply { mkdirs() }
        val original = File(dir, "song" + if (ext.isNotBlank()) ".$ext" else "")
        openInput(context, url).use { input -> original.outputStream().use { input.copyTo(it) } }
        val h = handles(context)
        val fields = runCatching { h.parse.invoke(null, original, true) }.getOrNull()
        fun s(n: String) = fields?.let { f -> f.javaClass.getField(n).get(f) as String? }.orEmpty()
        fun i(n: String) = fields?.let { f -> f.javaClass.getField(n).get(f) as Int? }?.toString().orEmpty()
        val tags = if (fields == null) {
            Tags(title = track.name, artist = track.artist, album = track.album.orEmpty(), albumArtist = track.albumArtist.orEmpty())
        } else {
            Tags(
                title = s("title"), artist = s("artist"), albumArtist = s("albumArtist"), album = s("album"),
                genre = s("genre"), composer = s("composer"), year = i("year"), trackNumber = i("trackNumber"),
                trackTotal = i("trackTotal"), discNumber = i("discNumber"), comment = s("comment"), lyrics = s("lyrics"),
            )
        }
        val art = fields?.let { f -> f.javaClass.getField("artwork").get(f) as ByteArray? }
        Song(track, file, ext, ext in WRITABLE && fields != null, tags, art, dir, original)
    }

    private fun openInput(context: Context, url: String) = when {
        url.startsWith("/") -> File(url).inputStream()
        url.startsWith("file://") -> File(Uri.parse(url).path!!).inputStream()
        else -> context.contentResolver.openInputStream(Uri.parse(url)) ?: throw SaveError("Couldn't open this song.")
    }

    // --- Save ------------------------------------------------------------------

    /**
     * Writes [tags] and [cover] into a copy with Sonora's writer, then copies it
     * over the song. Throws [NeedsPermission] when Android must ask first: call
     * [finishSave] once the user allows it.
     */
    suspend fun save(context: Context, song: Song, tags: Tags, cover: Cover): String? = withContext(Dispatchers.IO) {
        if (song.writable) {
            val h = handles(context)
            val edited = File(song.dir, "edited" + if (song.ext.isNotBlank()) ".${song.ext}" else "")
            song.original.copyTo(edited, overwrite = true)
            val tagSet = h.tagSetCtor.newInstance(
                tags.title.n(), tags.artist.n(), tags.albumArtist.n(), tags.album.n(), tags.genre.n(), tags.composer.n(),
                tags.year.int(), tags.trackNumber.int(), tags.trackTotal.int(), tags.discNumber.int(), tags.comment.n(), tags.lyrics.n(),
            )
            val change = when (cover) {
                Cover.Keep -> h.keep
                Cover.Remove -> h.remove
                is Cover.Replace -> h.replace.newInstance(cover.data)
            }
            try {
                h.write.invoke(null, tagSet, change, edited)
            } catch (e: InvocationTargetException) {
                throw SaveError(e.targetException?.message ?: "Sonora couldn't save the tags into this file.")
            }
        }
        finishSave(context, song, tags, cover)
    }

    /** Copies the edited song back and updates LastWave's library. Returns the cover shown in the app. */
    suspend fun finishSave(context: Context, song: Song, tags: Tags, cover: Cover): String? = withContext(Dispatchers.IO) {
        if (song.writable) writeBack(context, song)
        val art = when (cover) {
            Cover.Keep -> song.track.artworkUrl
            Cover.Remove -> null
            is Cover.Replace -> storeCover(context, cover.data)
        }
        val t = song.track
        val updated = t.copy(
            name = tags.title.ifBlank { t.name },
            artist = tags.artist.ifBlank { t.artist },
            album = tags.album.ifBlank { null },
            albumArtist = tags.albumArtist.ifBlank { null },
            trackNumber = tags.trackNumber.int() ?: t.trackNumber,
            discNumber = tags.discNumber.int() ?: t.discNumber,
            artworkUrl = art,
        )
        SonoraLibrary.updateSongs(context, mapOf(t.url to updated))
        art
    }

    private fun writeBack(context: Context, song: Song) {
        val edited = File(song.dir, "edited" + if (song.ext.isNotBlank()) ".${song.ext}" else "")
        check(edited.isFile && edited.length() > 0) { "Nothing to save." }
        val url = song.track.url
        val media = song.file.mediaUri
        val resolver = context.contentResolver
        fun copyTo(open: () -> java.io.OutputStream?) {
            val out = open() ?: throw SaveError("Android refused to open this song for saving.")
            try {
                out.use { o -> edited.inputStream().use { it.copyTo(o) } }
            } catch (t: Throwable) {
                // The song was already cut open: put the original back.
                runCatching { open()?.use { o -> song.original.inputStream().use { it.copyTo(o) } } }
                throw SaveError("Couldn't save the file: ${t.message ?: t.javaClass.simpleName}")
            }
        }
        val path = when {
            url.startsWith("/") -> url
            url.startsWith("file://") -> Uri.parse(url).path
            else -> null
        }
        when {
            path != null && File(path).canWrite() -> copyTo { FileOutputStream(path) }
            media != null -> try {
                // A tiny probe: no bytes are written, but Android checks ownership.
                resolver.openFileDescriptor(media, "rw")?.close()
                copyTo { resolver.openOutputStream(media, "wt") }
            } catch (e: SecurityException) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    throw NeedsPermission(MediaStore.createWriteRequest(resolver, listOf(media)).intentSender)
                }
                if (e is RecoverableSecurityException) throw NeedsPermission(e.userAction.actionIntent.intentSender)
                throw SaveError("Android doesn't let ${SonoraFlavor.NAME} change this song.")
            }
            url.startsWith("content://") -> try {
                copyTo { resolver.openOutputStream(Uri.parse(url), "wt") }
            } catch (e: SecurityException) {
                throw SaveError("Android doesn't let ${SonoraFlavor.NAME} change this song. Add its folder again in Local music to allow saving.")
            }
            else -> throw SaveError("Android doesn't let ${SonoraFlavor.NAME} change this song.")
        }
        path?.let { MediaScannerConnection.scanFile(context, arrayOf(it), null, null) }
        // The saved song is now the original for any further edit.
        edited.copyTo(song.original, overwrite = true)
    }

    private fun storeCover(context: Context, data: ByteArray): String {
        val dir = File(context.filesDir, "sonora_covers").apply { mkdirs() }
        val sha = MessageDigest.getInstance("SHA-1").digest(data).joinToString("") { "%02x".format(it) }
        val f = File(dir, "$sha.jpg")
        if (!f.isFile) f.writeBytes(data)
        return Uri.fromFile(f).toString()
    }

    fun discard(song: Song) {
        runCatching { song.dir.deleteRecursively() }
    }

    /** Shows the new tags and cover in the player right away (queue and Now Playing). */
    fun showInPlayer(player: MusicPlayer, url: String, tags: Tags, art: String?) {
        player._state.update { s ->
            fun fix(p: com.lastwave.app.playback.PlayableTrack) = if (p.playbackUrl != url) p else p.copy(
                title = tags.title.ifBlank { p.title },
                artist = tags.artist.ifBlank { p.artist },
                album = tags.album.ifBlank { null },
                artworkUrl = art,
            )
            s.copy(current = s.current?.let(::fix), queue = s.queue.map(::fix))
        }
    }

    // --- Pictures --------------------------------------------------------------

    /** Sonora reads photos up to 64 MB and embeds JPEG or PNG; anything else is turned into a JPEG. */
    suspend fun readPhoto(context: Context, uri: Uri): ByteArray? = withContext(Dispatchers.IO) {
        runCatching {
            val raw = context.contentResolver.openInputStream(uri)?.use { input ->
                val out = ByteArrayOutputStream()
                val buf = ByteArray(65536)
                var total = 0L
                while (true) {
                    val n = input.read(buf)
                    if (n < 0) break
                    total += n
                    if (total > 64L * 1024 * 1024) return@runCatching null
                    out.write(buf, 0, n)
                }
                out.toByteArray()
            } ?: return@runCatching null
            embeddable(raw)
        }.getOrNull()
    }

    fun embeddable(raw: ByteArray): ByteArray? {
        val jpeg = raw.size > 3 && raw[0] == 0xFF.toByte() && raw[1] == 0xD8.toByte()
        val png = raw.size > 8 && raw[0] == 0x89.toByte() && raw[1] == 'P'.code.toByte() && raw[2] == 'N'.code.toByte()
        if ((jpeg || png) && raw.size <= 8 * 1024 * 1024) return raw
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(raw, 0, raw.size, bounds)
        if (bounds.outWidth <= 0) return null
        var sample = 1
        while (maxOf(bounds.outWidth, bounds.outHeight) / sample > 3000) sample *= 2
        val bmp = BitmapFactory.decodeByteArray(raw, 0, raw.size, BitmapFactory.Options().apply { inSampleSize = sample }) ?: return null
        return ByteArrayOutputStream().also { bmp.compress(Bitmap.CompressFormat.JPEG, 92, it) }.toByteArray()
    }

    /** A small preview, decoded off the main thread. */
    suspend fun preview(data: ByteArray?): Bitmap? = if (data == null) null else withContext(Dispatchers.Default) {
        runCatching {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(data, 0, data.size, bounds)
            var sample = 1
            while (maxOf(bounds.outWidth, bounds.outHeight) / sample > 900) sample *= 2
            BitmapFactory.decodeByteArray(data, 0, data.size, BitmapFactory.Options().apply { inSampleSize = sample })
        }.getOrNull()
    }

    suspend fun download(url: String): ByteArray? = withContext(Dispatchers.IO) {
        runCatching {
            val req = Request.Builder().url(url).header("User-Agent", "SonoraWave/1.0").build()
            SonoraLibrary.http.newCall(req).execute().use { r -> if (r.isSuccessful) r.body?.bytes() else null }
        }.getOrNull()?.let(::embeddable)
    }

    // --- Auto-fill from Internet -------------------------------------------------

    data class Match(
        val source: String,
        val title: String,
        val artist: String,
        val album: String,
        val albumArtist: String,
        val genre: String,
        val year: String,
        val trackNumber: String,
        val trackTotal: String,
        val discNumber: String,
        val coverThumb: String?,
        val coverUrl: String?,
        internal val deezerId: Long? = null,
    )

    /** Sonora's query: "artist title", or the file name ("01 - Artist - Title.mp3") when the title is empty. */
    fun query(tags: Tags, fileName: String): String {
        if (tags.title.isNotBlank()) return listOf(tags.artist, tags.title).filter { it.isNotBlank() }.joinToString(" ") { it.trim() }
        var name = fileName.substringBeforeLast('.').replace('_', ' ')
        name = name.replace(Regex("^\\s*\\d+[\\s.)\\-]*"), "")
        val parts = name.split(" - ", " – ", " — ").map { it.trim() }.filter { it.isNotEmpty() }
        val artist = tags.artist.ifBlank { if (parts.size >= 2) parts.first() else "" }
        val title = if (parts.size >= 2) parts.drop(1).joinToString(" ") else name.trim()
        return listOf(artist, title).filter { it.isNotBlank() }.joinToString(" ")
    }

    /** Only the search text is sent (iTunes and Deezer), as in Sonora. */
    suspend fun lookup(query: String): List<Match> = withContext(Dispatchers.IO) {
        val out = mutableListOf<Match>()
        val q = URLEncoder.encode(query, "UTF-8")
        runCatching {
            val r = json("https://itunes.apple.com/search?entity=song&limit=12&term=$q").getJSONArray("results")
            for (i in 0 until r.length()) {
                val o = r.getJSONObject(i)
                val thumb = o.optString("artworkUrl100").ifBlank { null }
                out += Match(
                    "iTunes", o.optString("trackName"), o.optString("artistName"), o.optString("collectionName"),
                    o.optString("collectionArtistName").ifBlank { o.optString("artistName") }, o.optString("primaryGenreName"),
                    o.optString("releaseDate").take(4), o.optInt("trackNumber").pos(), o.optInt("trackCount").pos(),
                    o.optInt("discNumber").pos(), thumb, thumb?.replace("100x100bb", "1200x1200bb"),
                )
            }
        }
        runCatching {
            val d = json("https://api.deezer.com/search/track?limit=12&q=$q").getJSONArray("data")
            for (i in 0 until d.length()) {
                val o = d.getJSONObject(i)
                val al = o.optJSONObject("album")
                out += Match(
                    "Deezer", o.optString("title"), o.optJSONObject("artist")?.optString("name").orEmpty(), al?.optString("title").orEmpty(),
                    "", "", "", "", "", "", al?.optString("cover_medium")?.ifBlank { null }, al?.optString("cover_xl")?.ifBlank { null },
                    deezerId = o.optLong("id").takeIf { it > 0 },
                )
            }
        }
        out.filter { it.title.isNotBlank() }
    }

    /** Deezer's search leaves out track numbers, year and genre: fetch them for the chosen match. */
    suspend fun complete(m: Match): Match = withContext(Dispatchers.IO) {
        val id = m.deezerId ?: return@withContext m
        runCatching {
            val t = json("https://api.deezer.com/track/$id")
            val albumId = t.optJSONObject("album")?.optLong("id")
            val al = albumId?.let { json("https://api.deezer.com/album/$it") }
            val genre = al?.optJSONObject("genres")?.optJSONArray("data")?.optJSONObject(0)?.optString("name").orEmpty()
            m.copy(
                albumArtist = al?.optJSONObject("artist")?.optString("name").orEmpty(),
                genre = genre,
                year = (t.optString("release_date").ifBlank { al?.optString("release_date").orEmpty() }).take(4),
                trackNumber = t.optInt("track_position").pos(),
                trackTotal = (al?.optInt("nb_tracks") ?: 0).pos(),
                discNumber = t.optInt("disk_number").pos(),
            )
        }.getOrDefault(m)
    }

    /** Sonora's applyLookup: every non-empty value replaces the field; numbers must be 1…9999. */
    fun apply(tags: Tags, m: Match): Tags {
        fun t(new: String, old: String) = new.trim().ifEmpty { old }
        fun n(new: String, old: String) = new.toIntOrNull()?.takeIf { it in 1..9999 }?.toString() ?: old
        return tags.copy(
            title = t(m.title, tags.title), artist = t(m.artist, tags.artist), album = t(m.album, tags.album),
            albumArtist = t(m.albumArtist, tags.albumArtist), genre = t(m.genre, tags.genre), year = n(m.year, tags.year),
            trackNumber = n(m.trackNumber, tags.trackNumber), trackTotal = n(m.trackTotal, tags.trackTotal),
            discNumber = n(m.discNumber, tags.discNumber),
        )
    }

    private fun json(url: String): JSONObject {
        val req = Request.Builder().url(url).header("User-Agent", "SonoraWave/1.0 (github.com/naitikgandhi1828-cpu/sonora-android)").build()
        SonoraLibrary.http.newCall(req).execute().use { r ->
            if (!r.isSuccessful) throw SaveError("HTTP ${r.code}")
            return JSONObject(r.body!!.string())
        }
    }

    private fun Int.pos() = if (this > 0) toString() else ""
    private fun String.n(): String? = trim().ifEmpty { null }
    private fun String.int(): Int? = trim().toIntOrNull()
}
