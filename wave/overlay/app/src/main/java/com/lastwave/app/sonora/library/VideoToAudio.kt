/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora.library

import android.content.Context
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMuxer
import android.net.Uri
import android.provider.DocumentsContract
import android.provider.OpenableColumns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.nio.ByteBuffer
import kotlin.coroutines.coroutineContext

/**
 * Sonora's video-to-audio: keeps only the sound of a video (a YouTube
 * download, say) as a song, then the video goes.
 *
 * The audio track is copied bit for bit when Android can store it as is
 * (AAC -> .m4a, Opus -> .ogg, Vorbis -> .webm), so nothing is lost; any other
 * codec is re-encoded to 256 kbps AAC.
 */
object VideoToAudio {
    data class Converted(val uri: Uri, val name: String, val copiedLosslessly: Boolean)

    val VIDEO_EXTENSIONS = setOf("mp4", "m4v", "mkv", "webm", "mov", "3gp", "avi", "ts")

    /** Converts [video] (any readable URI) into Music/Sonora Wave/[subDir]. */
    suspend fun convert(context: Context, video: Uri, subDir: String, baseName: String? = null): Converted = withContext(Dispatchers.IO) {
        val name = SonoraLibrary.safeName((baseName ?: displayName(context, video)).substringBeforeLast('.'))
        val tmp = File(context.cacheDir, "sonora_v2a_${System.nanoTime()}")
        try {
            val ex = MediaExtractor().apply { setDataSource(context, video, null) }
            val track = (0 until ex.trackCount).firstOrNull { ex.getTrackFormat(it).getString(MediaFormat.KEY_MIME).orEmpty().startsWith("audio/") }
                ?: run { ex.release(); error("This video has no sound track.") }
            val format = ex.getTrackFormat(track)
            val mime = format.getString(MediaFormat.KEY_MIME).orEmpty()
            val (muxerFormat, ext, outMime) = when (mime) {
                MediaFormat.MIMETYPE_AUDIO_AAC -> Triple(MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4, "m4a", "audio/mp4")
                MediaFormat.MIMETYPE_AUDIO_OPUS -> Triple(MediaMuxer.OutputFormat.MUXER_OUTPUT_OGG, "ogg", "audio/ogg")
                MediaFormat.MIMETYPE_AUDIO_VORBIS -> Triple(MediaMuxer.OutputFormat.MUXER_OUTPUT_WEBM, "webm", "audio/webm")
                else -> Triple(-1, "m4a", "audio/mp4")
            }
            ex.selectTrack(track)
            val lossless = muxerFormat >= 0 && runCatching { remux(ex, format, tmp, muxerFormat) }.isSuccess
            ex.release()
            if (!lossless) {
                tmp.delete()
                transcode(context, video, tmp)
            }
            val uri = tmp.inputStream().use { SonoraLibrary.saveAudio(context, it, "$name.$ext", outMime, subDir) }
            Converted(uri, "$name.$ext", lossless)
        } finally {
            tmp.delete()
        }
    }

    /** Deletes the original video. True if it is gone. */
    fun deleteVideo(context: Context, video: Uri): Boolean = runCatching {
        when (video.scheme) {
            "file" -> File(video.path!!).delete()
            else -> if (DocumentsContract.isDocumentUri(context, video)) DocumentsContract.deleteDocument(context.contentResolver, video)
            else context.contentResolver.delete(video, null, null) > 0
        }
    }.getOrDefault(false)

    fun displayName(context: Context, uri: Uri): String {
        if (uri.scheme == "file") return File(uri.path.orEmpty()).name
        return runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                if (c.moveToFirst()) c.getString(0) else null
            }
        }.getOrNull() ?: "Audio"
    }

    private suspend fun remux(ex: MediaExtractor, format: MediaFormat, out: File, muxerFormat: Int) {
        val muxer = MediaMuxer(out.path, muxerFormat)
        try {
            val t = muxer.addTrack(format)
            muxer.start()
            val buf = ByteBuffer.allocateDirect(1 shl 20)
            val info = MediaCodec.BufferInfo()
            while (true) {
                coroutineContext.ensureActive()
                val size = ex.readSampleData(buf, 0)
                if (size < 0) break
                info.set(0, size, ex.sampleTime.coerceAtLeast(0), MediaCodec.BUFFER_FLAG_KEY_FRAME)
                muxer.writeSampleData(t, buf, info)
                ex.advance()
            }
            muxer.stop()
        } finally {
            runCatching { muxer.release() }
        }
    }

    /** Any other codec: decode to PCM and encode 256 kbps AAC (.m4a). */
    private suspend fun transcode(context: Context, video: Uri, out: File) {
        val ex = MediaExtractor().apply { setDataSource(context, video, null) }
        val track = (0 until ex.trackCount).first { ex.getTrackFormat(it).getString(MediaFormat.KEY_MIME).orEmpty().startsWith("audio/") }
        ex.selectTrack(track)
        val inFormat = ex.getTrackFormat(track)
        val rate = inFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE)
        val channels = inFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT).coerceIn(1, 8)
        val decoder = MediaCodec.createDecoderByType(inFormat.getString(MediaFormat.KEY_MIME)!!).apply { configure(inFormat, null, null, 0); start() }
        val encFormat = MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_AAC, rate, channels).apply {
            setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC)
            setInteger(MediaFormat.KEY_BIT_RATE, 256_000)
            setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 1 shl 16)
        }
        val encoder = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC).apply { configure(encFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE); start() }
        val muxer = MediaMuxer(out.path, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
        var muxTrack = -1
        val info = MediaCodec.BufferInfo()
        var inputDone = false
        var decodeDone = false
        var encodeDone = false
        val pending = ArrayDeque<Pair<ByteArray, Long>>()
        try {
            while (!encodeDone) {
                coroutineContext.ensureActive()
                if (!inputDone) {
                    val i = decoder.dequeueInputBuffer(10_000)
                    if (i >= 0) {
                        val b = decoder.getInputBuffer(i)!!
                        val n = ex.readSampleData(b, 0)
                        if (n < 0) {
                            decoder.queueInputBuffer(i, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM); inputDone = true
                        } else {
                            decoder.queueInputBuffer(i, 0, n, ex.sampleTime, 0); ex.advance()
                        }
                    }
                }
                if (!decodeDone) {
                    val o = decoder.dequeueOutputBuffer(info, 10_000)
                    if (o >= 0) {
                        if (info.size > 0) {
                            val b = decoder.getOutputBuffer(o)!!
                            val bytes = ByteArray(info.size).also { b.position(info.offset); b.get(it) }
                            pending += bytes to info.presentationTimeUs
                        }
                        if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) decodeDone = true
                        decoder.releaseOutputBuffer(o, false)
                    }
                }
                // Feed PCM to the encoder in chunks it accepts.
                while (pending.isNotEmpty() || decodeDone) {
                    val i = encoder.dequeueInputBuffer(0)
                    if (i < 0) break
                    val b = encoder.getInputBuffer(i)!!.apply { clear() }
                    if (pending.isEmpty()) {
                        encoder.queueInputBuffer(i, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM); break
                    }
                    val (bytes, pts) = pending.removeFirst()
                    val n = minOf(bytes.size, b.remaining())
                    b.put(bytes, 0, n)
                    encoder.queueInputBuffer(i, 0, n, pts, 0)
                    if (n < bytes.size) {
                        val rest = bytes.copyOfRange(n, bytes.size)
                        val restPts = pts + n.toLong() / (2 * channels) * 1_000_000L / rate
                        pending.addFirst(rest to restPts)
                    }
                }
                val e = encoder.dequeueOutputBuffer(info, 10_000)
                when {
                    e == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> { muxTrack = muxer.addTrack(encoder.outputFormat); muxer.start() }
                    e >= 0 -> {
                        val b = encoder.getOutputBuffer(e)!!
                        if (info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG != 0) info.size = 0
                        if (info.size > 0 && muxTrack >= 0) muxer.writeSampleData(muxTrack, b, info)
                        if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) encodeDone = true
                        encoder.releaseOutputBuffer(e, false)
                    }
                }
            }
            muxer.stop()
        } finally {
            runCatching { decoder.stop(); decoder.release() }
            runCatching { encoder.stop(); encoder.release() }
            runCatching { muxer.release() }
            ex.release()
        }
    }
}
