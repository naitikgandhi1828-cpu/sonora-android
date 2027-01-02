package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.OggOpusAudioPacketizer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.FrameworkCryptoConfig;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.extractor.AacUtil;
import coil.util.Bitmaps;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import okhttp3.Request;

/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {
    public static final byte[] ADAPTATION_WORKAROUND_BUFFER = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final float assumedMinimumCodecOperatingRate;
    public ArrayDeque availableCodecInfos;
    public final DecoderInputBuffer buffer;
    public final BatchBuffer bypassBatchBuffer;
    public boolean bypassDrainAndReinitialize;
    public boolean bypassEnabled;
    public final DecoderInputBuffer bypassSampleBuffer;
    public boolean bypassSampleBufferPending;
    public MediaCodecAdapter codec;
    public int codecAdaptationWorkaroundMode;
    public final MediaCodecAdapter.Factory codecAdapterFactory;
    public int codecDrainAction;
    public int codecDrainState;
    public DrmSession codecDrmSession;
    public boolean codecHasOutputMediaFormat;
    public long codecHotswapDeadlineMs;
    public MediaCodecInfo codecInfo;
    public Format codecInputFormat;
    public boolean codecNeedsAdaptationWorkaroundBuffer;
    public boolean codecNeedsEosFlushWorkaround;
    public boolean codecNeedsEosOutputExceptionWorkaround;
    public boolean codecNeedsEosPropagation;
    public boolean codecNeedsSosFlushWorkaround;
    public float codecOperatingRate;
    public MediaFormat codecOutputMediaFormat;
    public boolean codecOutputMediaFormatChanged;
    public boolean codecReceivedBuffers;
    public boolean codecReceivedEos;
    public int codecReconfigurationState;
    public boolean codecReconfigured;
    public float currentPlaybackSpeed;
    public DecoderCounters decoderCounters;
    public final boolean enableDecoderFallback;
    public Format inputFormat;
    public int inputIndex;
    public boolean inputStreamEnded;
    public boolean isDecodeOnlyOutputBuffer;
    public boolean isLastOutputBuffer;
    public long largestQueuedPresentationTimeUs;
    public long lastBufferInStreamPresentationTimeUs;
    public long lastOutputBufferProcessedRealtimeMs;
    public long lastProcessedOutputBufferTimeUs;
    public final LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 mediaCodecSelector;
    public MediaCrypto mediaCrypto;
    public boolean needToNotifyOutputFormatChangeAfterStreamChange;
    public final DecoderInputBuffer noDataBuffer;
    public final OggOpusAudioPacketizer oggOpusAudioPacketizer;
    public ByteBuffer outputBuffer;
    public final MediaCodec.BufferInfo outputBufferInfo;
    public Format outputFormat;
    public int outputIndex;
    public boolean outputStreamEnded;
    public OutputStreamInfo outputStreamInfo;
    public boolean pendingOutputEndOfStream;
    public final ArrayDeque pendingOutputStreamChanges;
    public ExoPlaybackException pendingPlaybackException;
    public DecoderInitializationException preferredDecoderInitializationException;
    public final long renderTimeLimitMs;
    public boolean shouldSkipAdaptationWorkaroundOutputBuffer;
    public DrmSession sourceDrmSession;
    public float targetPlaybackSpeed;
    public boolean waitingForFirstSampleInFormat;
    public ExoPlayerImplInternal.AnonymousClass1 wakeupListener;

    public final class OutputStreamInfo {
        public static final OutputStreamInfo UNSET = new OutputStreamInfo(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);
        public final TimedValueQueue formatQueue = new TimedValueQueue(0, (byte) 0);
        public final long previousStreamLastBufferTimeUs;
        public final long startPositionUs;
        public final long streamOffsetUs;

        public OutputStreamInfo(long j, long j2, long j3) {
            this.previousStreamLastBufferTimeUs = j;
            this.startPositionUs = j2;
            this.streamOffsetUs = j3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecRenderer(int i, MediaCodecAdapter.Factory factory, boolean z, float f) {
        super(i);
        LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 = LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0.DEFAULT$1;
        this.codecAdapterFactory = factory;
        this.mediaCodecSelector = loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0;
        this.enableDecoderFallback = z;
        this.assumedMinimumCodecOperatingRate = f;
        this.noDataBuffer = new DecoderInputBuffer(0);
        this.buffer = new DecoderInputBuffer(0);
        this.bypassSampleBuffer = new DecoderInputBuffer(2);
        BatchBuffer batchBuffer = new BatchBuffer(2);
        batchBuffer.maxSampleCount = 32;
        this.bypassBatchBuffer = batchBuffer;
        this.outputBufferInfo = new MediaCodec.BufferInfo();
        this.currentPlaybackSpeed = 1.0f;
        this.targetPlaybackSpeed = 1.0f;
        this.renderTimeLimitMs = -9223372036854775807L;
        this.pendingOutputStreamChanges = new ArrayDeque();
        this.outputStreamInfo = OutputStreamInfo.UNSET;
        batchBuffer.ensureSpaceForWrite(0);
        batchBuffer.data.order(ByteOrder.nativeOrder());
        OggOpusAudioPacketizer oggOpusAudioPacketizer = new OggOpusAudioPacketizer();
        oggOpusAudioPacketizer.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        oggOpusAudioPacketizer.granulePosition = 0;
        oggOpusAudioPacketizer.pageSequenceNumber = 2;
        this.oggOpusAudioPacketizer = oggOpusAudioPacketizer;
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecReconfigurationState = 0;
        this.inputIndex = -1;
        this.outputIndex = -1;
        this.codecHotswapDeadlineMs = -9223372036854775807L;
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.lastBufferInStreamPresentationTimeUs = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.lastOutputBufferProcessedRealtimeMs = -9223372036854775807L;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.decoderCounters = new DecoderCounters();
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0320, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0326, code lost:
    
        r26.bypassSampleBufferPending = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0322 A[LOOP:0: B:23:0x0096->B:120:0x0322, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0320 A[EDGE_INSN: B:121:0x0320->B:103:0x0320 BREAK  A[LOOP:0: B:23:0x0096->B:120:0x0322], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean bypassRender(long j, long j2) {
        boolean z;
        BatchBuffer batchBuffer;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        Log.checkState(!this.outputStreamEnded);
        BatchBuffer batchBuffer2 = this.bypassBatchBuffer;
        if (batchBuffer2.hasSamples()) {
            ByteBuffer byteBuffer = batchBuffer2.data;
            int i3 = this.outputIndex;
            int i4 = batchBuffer2.sampleCount;
            long j3 = batchBuffer2.timeUs;
            boolean isDecodeOnly = isDecodeOnly(this.lastResetPositionUs, batchBuffer2.lastSampleTimeUs);
            boolean flag = batchBuffer2.getFlag(4);
            Format format = this.outputFormat;
            format.getClass();
            if (!processOutputBuffer(j, j2, null, byteBuffer, i3, 0, i4, j3, isDecodeOnly, flag, format)) {
                return false;
            }
            batchBuffer = batchBuffer2;
            onProcessedOutputBuffer$1(batchBuffer.lastSampleTimeUs);
            batchBuffer.clear();
            z = false;
        } else {
            z = false;
            batchBuffer = batchBuffer2;
        }
        if (this.inputStreamEnded) {
            this.outputStreamEnded = true;
            return z;
        }
        boolean z4 = true;
        boolean z5 = this.bypassSampleBufferPending;
        DecoderInputBuffer decoderInputBuffer = this.bypassSampleBuffer;
        if (z5) {
            Log.checkState(batchBuffer.append(decoderInputBuffer));
            this.bypassSampleBufferPending = z;
        }
        if (this.bypassDrainAndReinitialize) {
            if (batchBuffer.hasSamples()) {
                return true;
            }
            disableBypass();
            this.bypassDrainAndReinitialize = z;
            maybeInitCodecOrBypass();
            if (!this.bypassEnabled) {
                return z;
            }
        }
        Log.checkState(!this.inputStreamEnded);
        LoaderManagerImpl loaderManagerImpl = this.formatHolder;
        loaderManagerImpl.clear();
        decoderInputBuffer.clear();
        ?? r1 = z;
        while (true) {
            decoderInputBuffer.clear();
            int readSource = readSource(loaderManagerImpl, decoderInputBuffer, r1);
            if (readSource == -5) {
                z2 = r1;
                z3 = z4;
                onInputFormatChanged(loaderManagerImpl);
                break;
            }
            if (readSource != -4) {
                if (readSource != -3) {
                    throw new IllegalStateException();
                }
                if (hasReadStreamToEnd()) {
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                }
            } else {
                if (decoderInputBuffer.getFlag(4)) {
                    this.inputStreamEnded = z4;
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                    break;
                }
                this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, decoderInputBuffer.timeUs);
                if (hasReadStreamToEnd() || this.buffer.getFlag(536870912)) {
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                }
                byte[] bArr = null;
                if (this.waitingForFirstSampleInFormat) {
                    Format format2 = this.inputFormat;
                    format2.getClass();
                    this.outputFormat = format2;
                    if (Objects.equals(format2.sampleMimeType, "audio/opus") && !this.outputFormat.initializationData.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.outputFormat.initializationData.get(r1);
                        int i5 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        Format format3 = this.outputFormat;
                        format3.getClass();
                        Format.Builder buildUpon = format3.buildUpon();
                        buildUpon.encoderDelay = i5;
                        this.outputFormat = new Format(buildUpon);
                    }
                    onOutputFormatChanged(this.outputFormat, null);
                    this.waitingForFirstSampleInFormat = r1;
                }
                decoderInputBuffer.flip();
                Format format4 = this.outputFormat;
                if (format4 != null && Objects.equals(format4.sampleMimeType, "audio/opus")) {
                    if (decoderInputBuffer.getFlag(268435456)) {
                        decoderInputBuffer.format = this.outputFormat;
                        handleInputBufferSupplementalData(decoderInputBuffer);
                    }
                    if (this.lastResetPositionUs - decoderInputBuffer.timeUs <= 80000) {
                        Format format5 = this.outputFormat;
                        format5.getClass();
                        OggOpusAudioPacketizer oggOpusAudioPacketizer = this.oggOpusAudioPacketizer;
                        oggOpusAudioPacketizer.getClass();
                        decoderInputBuffer.data.getClass();
                        if (decoderInputBuffer.data.limit() - decoderInputBuffer.data.position() != 0) {
                            if (oggOpusAudioPacketizer.pageSequenceNumber == 2) {
                                List list = format5.initializationData;
                                if (list.size() == z4 || list.size() == 3) {
                                    bArr = (byte[]) list.get(r1);
                                }
                            }
                            ByteBuffer byteBuffer2 = decoderInputBuffer.data;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i6 = limit - position;
                            int i7 = (i6 + 255) / 255;
                            int i8 = i7 + 27 + i6;
                            if (oggOpusAudioPacketizer.pageSequenceNumber == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i8 = i + 44 + i8;
                            } else {
                                i = r1;
                            }
                            int i9 = i8;
                            if (oggOpusAudioPacketizer.outputBuffer.capacity() < i9) {
                                oggOpusAudioPacketizer.outputBuffer = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                oggOpusAudioPacketizer.outputBuffer.clear();
                            }
                            ByteBuffer byteBuffer3 = oggOpusAudioPacketizer.outputBuffer;
                            if (oggOpusAudioPacketizer.pageSequenceNumber == 2) {
                                if (bArr != null) {
                                    OggOpusAudioPacketizer.writeOggPacketHeader(byteBuffer3, 0L, 0, 1, true);
                                    i2 = limit;
                                    long length = bArr.length;
                                    Bitmaps.checkArgument(length, "out of range: %s", (length >> 8) == 0);
                                    byteBuffer3.put((byte) length);
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, Util.crc32(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = limit;
                                    byteBuffer3.put(OggOpusAudioPacketizer.OGG_DEFAULT_ID_HEADER_PAGE);
                                }
                                byteBuffer3.put(OggOpusAudioPacketizer.OGG_DEFAULT_COMMENT_HEADER_PAGE);
                            } else {
                                i2 = limit;
                            }
                            int packetDurationUs = oggOpusAudioPacketizer.granulePosition + ((int) ((AacUtil.getPacketDurationUs(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            oggOpusAudioPacketizer.granulePosition = packetDurationUs;
                            OggOpusAudioPacketizer.writeOggPacketHeader(byteBuffer3, packetDurationUs, oggOpusAudioPacketizer.pageSequenceNumber, i7, false);
                            for (int i10 = 0; i10 < i7; i10++) {
                                if (i6 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i6 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i6);
                                    i6 = 0;
                                }
                            }
                            int i11 = i2;
                            while (position < i11) {
                                byteBuffer3.put(byteBuffer2.get(position));
                                position++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (oggOpusAudioPacketizer.pageSequenceNumber == 2) {
                                z2 = false;
                                byteBuffer3.putInt(i + 66, Util.crc32(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                z2 = false;
                                byteBuffer3.putInt(22, Util.crc32(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            oggOpusAudioPacketizer.pageSequenceNumber++;
                            oggOpusAudioPacketizer.outputBuffer = byteBuffer3;
                            decoderInputBuffer.clear();
                            decoderInputBuffer.ensureSpaceForWrite(oggOpusAudioPacketizer.outputBuffer.remaining());
                            decoderInputBuffer.data.put(oggOpusAudioPacketizer.outputBuffer);
                            decoderInputBuffer.flip();
                            if (batchBuffer.hasSamples()) {
                                long j4 = this.lastResetPositionUs;
                                if (isDecodeOnly(j4, batchBuffer.lastSampleTimeUs) != isDecodeOnly(j4, decoderInputBuffer.timeUs)) {
                                    break;
                                }
                            }
                            if (batchBuffer.append(decoderInputBuffer)) {
                                break;
                            }
                            r1 = z2;
                            z4 = true;
                        }
                    }
                }
                z2 = r1;
                if (batchBuffer.hasSamples()) {
                }
                if (batchBuffer.append(decoderInputBuffer)) {
                }
            }
        }
        z2 = r1;
        z3 = z4;
        if (batchBuffer.hasSamples()) {
            batchBuffer.flip();
        }
        return (batchBuffer.hasSamples() || this.inputStreamEnded || this.bypassDrainAndReinitialize) ? z3 : z2;
    }

    public abstract DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2);

    public MediaCodecDecoderException createDecoderException(IllegalStateException illegalStateException, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(illegalStateException, mediaCodecInfo);
    }

    public final void disableBypass() {
        this.bypassDrainAndReinitialize = false;
        this.bypassBatchBuffer.clear();
        this.bypassSampleBuffer.clear();
        this.bypassSampleBufferPending = false;
        this.bypassEnabled = false;
        OggOpusAudioPacketizer oggOpusAudioPacketizer = this.oggOpusAudioPacketizer;
        oggOpusAudioPacketizer.getClass();
        oggOpusAudioPacketizer.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        oggOpusAudioPacketizer.granulePosition = 0;
        oggOpusAudioPacketizer.pageSequenceNumber = 2;
    }

    public final boolean drainAndUpdateCodecDrmSessionV23() {
        if (this.codecReceivedBuffers) {
            this.codecDrainState = 1;
            if (this.codecNeedsEosFlushWorkaround) {
                this.codecDrainAction = 3;
                return false;
            }
            this.codecDrainAction = 2;
        } else {
            updateDrmSessionV23();
        }
        return true;
    }

    public final boolean drainOutputBuffer(long j, long j2) {
        boolean z;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        boolean processOutputBuffer;
        ByteBuffer byteBuffer;
        int i;
        int i2;
        long j3;
        boolean z3;
        boolean z4;
        Format format;
        int dequeueOutputBufferIndex;
        MediaCodecAdapter mediaCodecAdapter = this.codec;
        mediaCodecAdapter.getClass();
        boolean z5 = this.outputIndex >= 0;
        MediaCodec.BufferInfo bufferInfo2 = this.outputBufferInfo;
        if (!z5) {
            if (this.codecNeedsEosOutputExceptionWorkaround && this.codecReceivedEos) {
                try {
                    dequeueOutputBufferIndex = mediaCodecAdapter.dequeueOutputBufferIndex(bufferInfo2);
                } catch (IllegalStateException unused) {
                    processEndOfStream();
                    if (this.outputStreamEnded) {
                        releaseCodec();
                    }
                    return false;
                }
            } else {
                dequeueOutputBufferIndex = mediaCodecAdapter.dequeueOutputBufferIndex(bufferInfo2);
            }
            if (dequeueOutputBufferIndex < 0) {
                if (dequeueOutputBufferIndex == -2) {
                    this.codecHasOutputMediaFormat = true;
                    MediaCodecAdapter mediaCodecAdapter2 = this.codec;
                    mediaCodecAdapter2.getClass();
                    MediaFormat outputFormat = mediaCodecAdapter2.getOutputFormat();
                    if (this.codecAdaptationWorkaroundMode != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                        this.shouldSkipAdaptationWorkaroundOutputBuffer = true;
                    } else {
                        this.codecOutputMediaFormat = outputFormat;
                        this.codecOutputMediaFormatChanged = true;
                    }
                    return true;
                }
                if (this.codecNeedsEosPropagation && (this.inputStreamEnded || this.codecDrainState == 2)) {
                    processEndOfStream();
                }
                long j4 = this.lastOutputBufferProcessedRealtimeMs;
                if (j4 != -9223372036854775807L) {
                    long j5 = j4 + 100;
                    this.clock.getClass();
                    if (j5 < System.currentTimeMillis()) {
                        processEndOfStream();
                    }
                }
                return false;
            }
            if (this.shouldSkipAdaptationWorkaroundOutputBuffer) {
                this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
                mediaCodecAdapter.releaseOutputBuffer(dequeueOutputBufferIndex);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                processEndOfStream();
                return false;
            }
            this.outputIndex = dequeueOutputBufferIndex;
            ByteBuffer outputBuffer = mediaCodecAdapter.getOutputBuffer(dequeueOutputBufferIndex);
            this.outputBuffer = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo2.offset);
                this.outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            long j6 = bufferInfo2.presentationTimeUs;
            this.isDecodeOnlyOutputBuffer = j6 < this.lastResetPositionUs;
            long j7 = this.lastBufferInStreamPresentationTimeUs;
            this.isLastOutputBuffer = j7 != -9223372036854775807L && j7 <= j6;
            updateOutputFormatForTime(j6);
        }
        if (this.codecNeedsEosOutputExceptionWorkaround && this.codecReceivedEos) {
            try {
                byteBuffer = this.outputBuffer;
                i = this.outputIndex;
                i2 = bufferInfo2.flags;
                j3 = bufferInfo2.presentationTimeUs;
                z3 = this.isDecodeOnlyOutputBuffer;
                z4 = this.isLastOutputBuffer;
                format = this.outputFormat;
                format.getClass();
                z = true;
                z2 = false;
            } catch (IllegalStateException unused2) {
                z2 = false;
            }
            try {
                processOutputBuffer = processOutputBuffer(j, j2, mediaCodecAdapter, byteBuffer, i, i2, 1, j3, z3, z4, format);
                bufferInfo = bufferInfo2;
            } catch (IllegalStateException unused3) {
                processEndOfStream();
                if (this.outputStreamEnded) {
                    releaseCodec();
                }
                return z2;
            }
        } else {
            z = true;
            z2 = false;
            ByteBuffer byteBuffer2 = this.outputBuffer;
            int i3 = this.outputIndex;
            int i4 = bufferInfo2.flags;
            long j8 = bufferInfo2.presentationTimeUs;
            boolean z6 = this.isDecodeOnlyOutputBuffer;
            boolean z7 = this.isLastOutputBuffer;
            Format format2 = this.outputFormat;
            format2.getClass();
            bufferInfo = bufferInfo2;
            processOutputBuffer = processOutputBuffer(j, j2, mediaCodecAdapter, byteBuffer2, i3, i4, 1, j8, z6, z7, format2);
        }
        if (processOutputBuffer) {
            onProcessedOutputBuffer$1(bufferInfo.presentationTimeUs);
            boolean z8 = (bufferInfo.flags & 4) != 0 ? z : z2;
            if (!z8 && this.codecReceivedEos && this.isLastOutputBuffer) {
                this.clock.getClass();
                this.lastOutputBufferProcessedRealtimeMs = System.currentTimeMillis();
            }
            this.outputIndex = -1;
            this.outputBuffer = null;
            if (!z8) {
                return z;
            }
            processEndOfStream();
        }
        return z2;
    }

    public final boolean feedInputBuffer() {
        MediaCodecAdapter mediaCodecAdapter = this.codec;
        if (mediaCodecAdapter == null || this.codecDrainState == 2 || this.inputStreamEnded) {
            return false;
        }
        int i = this.inputIndex;
        DecoderInputBuffer decoderInputBuffer = this.buffer;
        if (i < 0) {
            int dequeueInputBufferIndex = mediaCodecAdapter.dequeueInputBufferIndex();
            this.inputIndex = dequeueInputBufferIndex;
            if (dequeueInputBufferIndex < 0) {
                return false;
            }
            decoderInputBuffer.data = mediaCodecAdapter.getInputBuffer(dequeueInputBufferIndex);
            decoderInputBuffer.clear();
        }
        if (this.codecDrainState == 1) {
            if (!this.codecNeedsEosPropagation) {
                this.codecReceivedEos = true;
                mediaCodecAdapter.queueInputBuffer(this.inputIndex, 0, 4, 0L);
                this.inputIndex = -1;
                decoderInputBuffer.data = null;
            }
            this.codecDrainState = 2;
            return false;
        }
        if (this.codecNeedsAdaptationWorkaroundBuffer) {
            this.codecNeedsAdaptationWorkaroundBuffer = false;
            ByteBuffer byteBuffer = decoderInputBuffer.data;
            byteBuffer.getClass();
            byteBuffer.put(ADAPTATION_WORKAROUND_BUFFER);
            mediaCodecAdapter.queueInputBuffer(this.inputIndex, 38, 0, 0L);
            this.inputIndex = -1;
            decoderInputBuffer.data = null;
            this.codecReceivedBuffers = true;
            return true;
        }
        if (this.codecReconfigurationState == 1) {
            int i2 = 0;
            while (true) {
                Format format = this.codecInputFormat;
                format.getClass();
                if (i2 >= format.initializationData.size()) {
                    break;
                }
                byte[] bArr = (byte[]) this.codecInputFormat.initializationData.get(i2);
                ByteBuffer byteBuffer2 = decoderInputBuffer.data;
                byteBuffer2.getClass();
                byteBuffer2.put(bArr);
                i2++;
            }
            this.codecReconfigurationState = 2;
        }
        ByteBuffer byteBuffer3 = decoderInputBuffer.data;
        byteBuffer3.getClass();
        int position = byteBuffer3.position();
        LoaderManagerImpl loaderManagerImpl = this.formatHolder;
        loaderManagerImpl.clear();
        try {
            int readSource = readSource(loaderManagerImpl, decoderInputBuffer, 0);
            if (readSource == -3) {
                if (hasReadStreamToEnd()) {
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                }
                return false;
            }
            if (readSource == -5) {
                if (this.codecReconfigurationState == 2) {
                    decoderInputBuffer.clear();
                    this.codecReconfigurationState = 1;
                }
                onInputFormatChanged(loaderManagerImpl);
                return true;
            }
            if (decoderInputBuffer.getFlag(4)) {
                this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                if (this.codecReconfigurationState == 2) {
                    decoderInputBuffer.clear();
                    this.codecReconfigurationState = 1;
                }
                this.inputStreamEnded = true;
                if (!this.codecReceivedBuffers) {
                    processEndOfStream();
                    return false;
                }
                if (!this.codecNeedsEosPropagation) {
                    this.codecReceivedEos = true;
                    mediaCodecAdapter.queueInputBuffer(this.inputIndex, 0, 4, 0L);
                    this.inputIndex = -1;
                    decoderInputBuffer.data = null;
                }
                return false;
            }
            if (!this.codecReceivedBuffers && !decoderInputBuffer.getFlag(1)) {
                decoderInputBuffer.clear();
                if (this.codecReconfigurationState == 2) {
                    this.codecReconfigurationState = 1;
                }
                return true;
            }
            if (shouldSkipDecoderInputBuffer(decoderInputBuffer)) {
                decoderInputBuffer.clear();
                this.decoderCounters.skippedInputBufferCount++;
                return true;
            }
            boolean flag = decoderInputBuffer.getFlag(1073741824);
            if (flag) {
                CryptoInfo cryptoInfo = decoderInputBuffer.cryptoInfo;
                if (position == 0) {
                    cryptoInfo.getClass();
                } else {
                    if (cryptoInfo.numBytesOfClearData == null) {
                        int[] iArr = new int[1];
                        cryptoInfo.numBytesOfClearData = iArr;
                        cryptoInfo.frameworkCryptoInfo.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = cryptoInfo.numBytesOfClearData;
                    iArr2[0] = iArr2[0] + position;
                }
            }
            long j = decoderInputBuffer.timeUs;
            if (this.waitingForFirstSampleInFormat) {
                ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
                if (arrayDeque.isEmpty()) {
                    TimedValueQueue timedValueQueue = this.outputStreamInfo.formatQueue;
                    Format format2 = this.inputFormat;
                    format2.getClass();
                    timedValueQueue.add(j, format2);
                } else {
                    TimedValueQueue timedValueQueue2 = ((OutputStreamInfo) arrayDeque.peekLast()).formatQueue;
                    Format format3 = this.inputFormat;
                    format3.getClass();
                    timedValueQueue2.add(j, format3);
                }
                this.waitingForFirstSampleInFormat = false;
            }
            this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, j);
            if (hasReadStreamToEnd() || decoderInputBuffer.getFlag(536870912)) {
                this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
            }
            decoderInputBuffer.flip();
            if (decoderInputBuffer.getFlag(268435456)) {
                handleInputBufferSupplementalData(decoderInputBuffer);
            }
            onQueueInputBuffer(decoderInputBuffer);
            int codecBufferFlags = getCodecBufferFlags(decoderInputBuffer);
            if (flag) {
                mediaCodecAdapter.queueSecureInputBuffer(this.inputIndex, decoderInputBuffer.cryptoInfo, j, codecBufferFlags);
            } else {
                int i3 = this.inputIndex;
                ByteBuffer byteBuffer4 = decoderInputBuffer.data;
                byteBuffer4.getClass();
                mediaCodecAdapter.queueInputBuffer(i3, byteBuffer4.limit(), codecBufferFlags, j);
            }
            this.inputIndex = -1;
            decoderInputBuffer.data = null;
            this.codecReceivedBuffers = true;
            this.codecReconfigurationState = 0;
            this.decoderCounters.queuedInputBufferCount++;
            return true;
        } catch (DecoderInputBuffer.InsufficientCapacityException e) {
            onCodecError(e);
            readSourceOmittingSampleData(0);
            flushCodec();
            return true;
        }
    }

    public final void flushCodec() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.codec;
            Log.checkStateNotNull(mediaCodecAdapter);
            mediaCodecAdapter.flush();
        } finally {
            resetCodecStateForFlush();
        }
    }

    public final boolean flushOrReleaseCodec() {
        if (this.codec == null) {
            return false;
        }
        int i = this.codecDrainAction;
        if (i == 3 || ((this.codecNeedsSosFlushWorkaround && !this.codecHasOutputMediaFormat) || (this.codecNeedsEosFlushWorkaround && this.codecReceivedEos))) {
            releaseCodec();
            return true;
        }
        if (i == 2) {
            int i2 = Util.SDK_INT;
            Log.checkState(i2 >= 23);
            if (i2 >= 23) {
                try {
                    updateDrmSessionV23();
                } catch (ExoPlaybackException e) {
                    Log.w("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                    releaseCodec();
                    return true;
                }
            }
        }
        flushCodec();
        return false;
    }

    public final List getAvailableCodecInfos(boolean z) {
        Format format = this.inputFormat;
        format.getClass();
        LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 = this.mediaCodecSelector;
        ArrayList decoderInfos = getDecoderInfos(loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, z);
        if (decoderInfos.isEmpty() && z) {
            decoderInfos = getDecoderInfos(loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, false);
            if (!decoderInfos.isEmpty()) {
                Log.w("MediaCodecRenderer", "Drm session requires secure decoder for " + format.sampleMimeType + ", but no secure decoder available. Trying to proceed with " + decoderInfos + ".");
            }
        }
        return decoderInfos;
    }

    public int getCodecBufferFlags(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    public boolean getCodecNeedsEosPropagation() {
        return false;
    }

    public abstract float getCodecOperatingRateV23(float f, Format[] formatArr);

    public abstract ArrayList getDecoderInfos(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format, boolean z);

    public abstract Request getMediaCodecConfiguration(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f);

    public abstract void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer);

    /* JADX WARN: Removed duplicated region for block: B:32:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initCodec(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) {
        float codecOperatingRateV23;
        int i;
        LogSessionId logSessionId;
        boolean equals;
        String stringId;
        Format format = this.inputFormat;
        format.getClass();
        String str = mediaCodecInfo.name;
        int i2 = Util.SDK_INT;
        if (i2 < 23) {
            codecOperatingRateV23 = -1.0f;
        } else {
            float f = this.targetPlaybackSpeed;
            Format[] formatArr = this.streamFormats;
            formatArr.getClass();
            codecOperatingRateV23 = getCodecOperatingRateV23(f, formatArr);
        }
        float f2 = codecOperatingRateV23 > this.assumedMinimumCodecOperatingRate ? codecOperatingRateV23 : -1.0f;
        onReadyToInitializeCodec(format);
        this.clock.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Request mediaCodecConfiguration = getMediaCodecConfiguration(mediaCodecInfo, format, mediaCrypto, f2);
        if (i2 >= 31) {
            PlayerId playerId = this.playerId;
            playerId.getClass();
            PlayerId.LogSessionIdApi31 logSessionIdApi31 = playerId.logSessionIdApi31;
            logSessionIdApi31.getClass();
            LogSessionId logSessionId2 = logSessionIdApi31.logSessionId;
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            equals = logSessionId2.equals(logSessionId);
            if (!equals) {
                MediaFormat mediaFormat = (MediaFormat) mediaCodecConfiguration.method;
                stringId = logSessionId2.getStringId();
                mediaFormat.setString("log-session-id", stringId);
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            MediaCodecAdapter createAdapter = this.codecAdapterFactory.createAdapter(mediaCodecConfiguration);
            this.codec = createAdapter;
            createAdapter.registerOnBufferAvailableListener(new ViewModelProvider(this));
            Trace.endSection();
            this.clock.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!mediaCodecInfo.isFormatSupported(format)) {
                String logString = Format.toLogString(format);
                Locale locale = Locale.US;
                Log.w("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + logString + ", " + str + "]");
            }
            this.codecInfo = mediaCodecInfo;
            this.codecOperatingRate = f2;
            this.codecInputFormat = format;
            if (i2 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Util.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i = 2;
                    this.codecAdaptationWorkaroundMode = i;
                    this.codecNeedsSosFlushWorkaround = i2 != 29 && "c2.android.aac.decoder".equals(str);
                    this.codecNeedsEosFlushWorkaround = i2 > 23 && "OMX.google.vorbis.decoder".equals(str);
                    this.codecNeedsEosOutputExceptionWorkaround = i2 != 21 && "OMX.google.aac.decoder".equals(str);
                    String str3 = mediaCodecInfo.name;
                    this.codecNeedsEosPropagation = (i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || (i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || (("Amazon".equals(Util.MANUFACTURER) && "AFTS".equals(Util.MODEL) && mediaCodecInfo.secure) || getCodecNeedsEosPropagation());
                    this.codec.getClass();
                    if (this.state == 2) {
                        this.clock.getClass();
                        this.codecHotswapDeadlineMs = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.decoderCounters.decoderInitCount++;
                    onCodecInitialized(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                }
            }
            if (i2 < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Util.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    i = 1;
                    this.codecAdaptationWorkaroundMode = i;
                    this.codecNeedsSosFlushWorkaround = i2 != 29 && "c2.android.aac.decoder".equals(str);
                    this.codecNeedsEosFlushWorkaround = i2 > 23 && "OMX.google.vorbis.decoder".equals(str);
                    this.codecNeedsEosOutputExceptionWorkaround = i2 != 21 && "OMX.google.aac.decoder".equals(str);
                    String str32 = mediaCodecInfo.name;
                    if (i2 <= 25) {
                        this.codecNeedsEosPropagation = (i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str32)) || (i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str32) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str32) || "OMX.bcm.vdec.avc.tunnel".equals(str32) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str32) || "OMX.bcm.vdec.hevc.tunnel".equals(str32) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str32))) || (("Amazon".equals(Util.MANUFACTURER) && "AFTS".equals(Util.MODEL) && mediaCodecInfo.secure) || getCodecNeedsEosPropagation());
                        this.codec.getClass();
                        if (this.state == 2) {
                        }
                        this.decoderCounters.decoderInitCount++;
                        onCodecInitialized(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                    }
                    this.codecNeedsEosPropagation = (i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str32)) || (i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str32) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str32) || "OMX.bcm.vdec.avc.tunnel".equals(str32) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str32) || "OMX.bcm.vdec.hevc.tunnel".equals(str32) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str32))) || (("Amazon".equals(Util.MANUFACTURER) && "AFTS".equals(Util.MODEL) && mediaCodecInfo.secure) || getCodecNeedsEosPropagation());
                    this.codec.getClass();
                    if (this.state == 2) {
                    }
                    this.decoderCounters.decoderInitCount++;
                    onCodecInitialized(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                }
            }
            i = 0;
            this.codecAdaptationWorkaroundMode = i;
            this.codecNeedsSosFlushWorkaround = i2 != 29 && "c2.android.aac.decoder".equals(str);
            this.codecNeedsEosFlushWorkaround = i2 > 23 && "OMX.google.vorbis.decoder".equals(str);
            this.codecNeedsEosOutputExceptionWorkaround = i2 != 21 && "OMX.google.aac.decoder".equals(str);
            String str322 = mediaCodecInfo.name;
            this.codecNeedsEosPropagation = (i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str322)) || (i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str322) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str322) || "OMX.bcm.vdec.avc.tunnel".equals(str322) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str322) || "OMX.bcm.vdec.hevc.tunnel".equals(str322) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str322))) || (("Amazon".equals(Util.MANUFACTURER) && "AFTS".equals(Util.MODEL) && mediaCodecInfo.secure) || getCodecNeedsEosPropagation());
            this.codec.getClass();
            if (this.state == 2) {
            }
            this.decoderCounters.decoderInitCount++;
            onCodecInitialized(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean isDecodeOnly(long j, long j2) {
        Format format;
        return j2 < j && ((format = this.outputFormat) == null || !Objects.equals(format.sampleMimeType, "audio/opus") || j - j2 > 80000);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public boolean isReady() {
        boolean isReady;
        if (this.inputFormat == null) {
            return false;
        }
        if (hasReadStreamToEnd()) {
            isReady = this.streamIsFinal;
        } else {
            SampleStream sampleStream = this.stream;
            sampleStream.getClass();
            isReady = sampleStream.isReady();
        }
        if (!isReady) {
            if (!(this.outputIndex >= 0)) {
                if (this.codecHotswapDeadlineMs == -9223372036854775807L) {
                    return false;
                }
                this.clock.getClass();
                if (SystemClock.elapsedRealtime() >= this.codecHotswapDeadlineMs) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
    
        if (r7 != 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008f, code lost:
    
        if (r1.getError() != null) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void maybeInitCodecOrBypass() {
        Format format;
        MediaCrypto mediaCrypto;
        if (this.codec != null || this.bypassEnabled || (format = this.inputFormat) == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.sourceDrmSession == null && shouldUseBypass(format);
        String str = format.sampleMimeType;
        if (z2) {
            disableBypass();
            boolean equals = "audio/mp4a-latm".equals(str);
            BatchBuffer batchBuffer = this.bypassBatchBuffer;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                batchBuffer.getClass();
                batchBuffer.maxSampleCount = 32;
            } else {
                batchBuffer.getClass();
                batchBuffer.maxSampleCount = 1;
            }
            this.bypassEnabled = true;
            return;
        }
        setCodecDrmSession(this.sourceDrmSession);
        if (this.codecDrmSession != null) {
            Log.checkState(this.mediaCrypto == null);
            DrmSession drmSession = this.codecDrmSession;
            CryptoConfig cryptoConfig = drmSession.getCryptoConfig();
            if (FrameworkCryptoConfig.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC && (cryptoConfig instanceof FrameworkCryptoConfig)) {
                int state = drmSession.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException error = drmSession.getError();
                    error.getClass();
                    throw createRendererException(error, this.inputFormat, false, error.errorCode);
                }
            }
            if (cryptoConfig != null) {
                if (cryptoConfig instanceof FrameworkCryptoConfig) {
                    FrameworkCryptoConfig frameworkCryptoConfig = (FrameworkCryptoConfig) cryptoConfig;
                    try {
                        this.mediaCrypto = new MediaCrypto(frameworkCryptoConfig.uuid, frameworkCryptoConfig.sessionId);
                    } catch (MediaCryptoException e) {
                        throw createRendererException(e, this.inputFormat, false, 6006);
                    }
                }
            }
        }
        try {
            DrmSession drmSession2 = this.codecDrmSession;
            if (drmSession2 != null) {
                if (drmSession2.getState() != 3) {
                    if (this.codecDrmSession.getState() == 4) {
                    }
                }
                DrmSession drmSession3 = this.codecDrmSession;
                Log.checkStateNotNull(str);
                if (drmSession3.requiresSecureDecoder(str)) {
                    maybeInitCodecWithFallback(this.mediaCrypto, z);
                    mediaCrypto = this.mediaCrypto;
                    if (mediaCrypto == null && this.codec == null) {
                        mediaCrypto.release();
                        this.mediaCrypto = null;
                        return;
                    }
                }
            }
            z = false;
            maybeInitCodecWithFallback(this.mediaCrypto, z);
            mediaCrypto = this.mediaCrypto;
            if (mediaCrypto == null) {
            }
        } catch (DecoderInitializationException e2) {
            throw createRendererException(e2, format, false, 4001);
        }
    }

    public final void maybeInitCodecWithFallback(MediaCrypto mediaCrypto, boolean z) {
        Format format = this.inputFormat;
        format.getClass();
        if (this.availableCodecInfos == null) {
            try {
                List availableCodecInfos = getAvailableCodecInfos(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.availableCodecInfos = arrayDeque;
                if (this.enableDecoderFallback) {
                    arrayDeque.addAll(availableCodecInfos);
                } else if (!availableCodecInfos.isEmpty()) {
                    this.availableCodecInfos.add((MediaCodecInfo) availableCodecInfos.get(0));
                }
                this.preferredDecoderInitializationException = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(format, e, z, -49998);
            }
        }
        if (this.availableCodecInfos.isEmpty()) {
            throw new DecoderInitializationException(format, null, z, -49999);
        }
        ArrayDeque arrayDeque2 = this.availableCodecInfos;
        arrayDeque2.getClass();
        while (this.codec == null) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) arrayDeque2.peekFirst();
            mediaCodecInfo.getClass();
            if (!shouldInitCodec(mediaCodecInfo)) {
                return;
            }
            try {
                initCodec(mediaCodecInfo, mediaCrypto);
            } catch (Exception e2) {
                Log.w("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo, e2);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException("Decoder init failed: " + mediaCodecInfo.name + ", " + format, e2, format.sampleMimeType, z, mediaCodecInfo, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                onCodecError(decoderInitializationException);
                DecoderInitializationException decoderInitializationException2 = this.preferredDecoderInitializationException;
                if (decoderInitializationException2 == null) {
                    this.preferredDecoderInitializationException = decoderInitializationException;
                } else {
                    this.preferredDecoderInitializationException = new DecoderInitializationException(decoderInitializationException2.getMessage(), decoderInitializationException2.getCause(), decoderInitializationException2.mimeType, decoderInitializationException2.secureDecoderRequired, decoderInitializationException2.codecInfo, decoderInitializationException2.diagnosticInfo);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.preferredDecoderInitializationException;
                }
            }
        }
        this.availableCodecInfos = null;
    }

    public abstract void onCodecError(Exception exc);

    public abstract void onCodecInitialized(long j, long j2, String str);

    public abstract void onCodecReleased(String str);

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void onDisabled() {
        this.inputFormat = null;
        setOutputStreamInfo(OutputStreamInfo.UNSET);
        this.pendingOutputStreamChanges.clear();
        flushOrReleaseCodec();
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0151, code lost:
    
        if (drainAndUpdateCodecDrmSessionV23() == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0163, code lost:
    
        if (drainAndUpdateCodecDrmSessionV23() == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (r4.requiresSecureDecoder(r3) != false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x011d, code lost:
    
        if (drainAndUpdateCodecDrmSessionV23() == false) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecoderReuseEvaluation onInputFormatChanged(LoaderManagerImpl loaderManagerImpl) {
        Format format;
        int i;
        CryptoConfig cryptoConfig;
        CryptoConfig cryptoConfig2;
        boolean z = true;
        this.waitingForFirstSampleInFormat = true;
        Format format2 = (Format) loaderManagerImpl.mLoaderViewModel;
        format2.getClass();
        String str = format2.sampleMimeType;
        if (str == null) {
            throw createRendererException(new IllegalArgumentException("Sample MIME type is null."), format2, false, 4005);
        }
        if (!str.equals("video/av01") || format2.initializationData.isEmpty()) {
            format = format2;
        } else {
            Format.Builder buildUpon = format2.buildUpon();
            buildUpon.initializationData = null;
            format = new Format(buildUpon);
        }
        DrmSession drmSession = (DrmSession) loaderManagerImpl.mLifecycleOwner;
        DrmSession drmSession2 = this.sourceDrmSession;
        if (drmSession2 != drmSession) {
            if (drmSession != null) {
                drmSession.acquire(null);
            }
            if (drmSession2 != null) {
                drmSession2.release(null);
            }
        }
        this.sourceDrmSession = drmSession;
        this.inputFormat = format;
        if (this.bypassEnabled) {
            this.bypassDrainAndReinitialize = true;
            return null;
        }
        MediaCodecAdapter mediaCodecAdapter = this.codec;
        if (mediaCodecAdapter == null) {
            this.availableCodecInfos = null;
            maybeInitCodecOrBypass();
            return null;
        }
        MediaCodecInfo mediaCodecInfo = this.codecInfo;
        mediaCodecInfo.getClass();
        Format format3 = this.codecInputFormat;
        format3.getClass();
        DrmSession drmSession3 = this.codecDrmSession;
        DrmSession drmSession4 = this.sourceDrmSession;
        if (drmSession3 != drmSession4) {
            if (drmSession4 != null && drmSession3 != null && (cryptoConfig = drmSession4.getCryptoConfig()) != null && (cryptoConfig2 = drmSession3.getCryptoConfig()) != null && cryptoConfig.getClass().equals(cryptoConfig2.getClass())) {
                if (cryptoConfig instanceof FrameworkCryptoConfig) {
                    if (drmSession4.getSchemeUuid().equals(drmSession3.getSchemeUuid()) && Util.SDK_INT >= 23) {
                        UUID uuid = C.PLAYREADY_UUID;
                        if (!uuid.equals(drmSession3.getSchemeUuid()) && !uuid.equals(drmSession4.getSchemeUuid())) {
                            if (!mediaCodecInfo.secure) {
                                if (drmSession4.getState() != 2) {
                                    if (drmSession4.getState() == 3 || drmSession4.getState() == 4) {
                                        String str2 = format.sampleMimeType;
                                        str2.getClass();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (this.codecReceivedBuffers) {
                this.codecDrainState = 1;
                this.codecDrainAction = 3;
            } else {
                releaseCodec();
                maybeInitCodecOrBypass();
            }
            return new DecoderReuseEvaluation(mediaCodecInfo.name, format3, format, 0, 128);
        }
        boolean z2 = this.sourceDrmSession != this.codecDrmSession;
        Log.checkState(!z2 || Util.SDK_INT >= 23);
        DecoderReuseEvaluation canReuseCodec = canReuseCodec(mediaCodecInfo, format3, format);
        int i2 = canReuseCodec.result;
        if (i2 != 0) {
            i = 16;
            if (i2 == 1) {
                if (updateCodecOperatingRate(format)) {
                    this.codecInputFormat = format;
                    if (!z2) {
                        if (this.codecReceivedBuffers) {
                            this.codecDrainState = 1;
                            if (this.codecNeedsEosFlushWorkaround) {
                                this.codecDrainAction = 3;
                                i = 2;
                            } else {
                                this.codecDrainAction = 1;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                }
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException();
                }
                if (updateCodecOperatingRate(format)) {
                    this.codecInputFormat = format;
                    if (z2) {
                    }
                }
                return (i2 != 0 || (this.codec == mediaCodecAdapter && this.codecDrainAction != 3)) ? canReuseCodec : new DecoderReuseEvaluation(mediaCodecInfo.name, format3, format, 0, i);
            }
            if (updateCodecOperatingRate(format)) {
                this.codecReconfigured = true;
                this.codecReconfigurationState = 1;
                int i3 = this.codecAdaptationWorkaroundMode;
                if (i3 != 2 && (i3 != 1 || format.width != format3.width || format.height != format3.height)) {
                    z = false;
                }
                this.codecNeedsAdaptationWorkaroundBuffer = z;
                this.codecInputFormat = format;
                if (z2) {
                }
            }
            if (i2 != 0) {
            }
        }
        if (this.codecReceivedBuffers) {
            this.codecDrainState = 1;
            this.codecDrainAction = 3;
        } else {
            releaseCodec();
            maybeInitCodecOrBypass();
        }
        i = 0;
        if (i2 != 0) {
        }
    }

    public abstract void onOutputFormatChanged(Format format, MediaFormat mediaFormat);

    public void onOutputStreamOffsetUsChanged(long j) {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void onPositionReset(long j, boolean z) {
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        this.pendingOutputEndOfStream = false;
        if (this.bypassEnabled) {
            this.bypassBatchBuffer.clear();
            this.bypassSampleBuffer.clear();
            this.bypassSampleBufferPending = false;
            OggOpusAudioPacketizer oggOpusAudioPacketizer = this.oggOpusAudioPacketizer;
            oggOpusAudioPacketizer.getClass();
            oggOpusAudioPacketizer.outputBuffer = AudioProcessor.EMPTY_BUFFER;
            oggOpusAudioPacketizer.granulePosition = 0;
            oggOpusAudioPacketizer.pageSequenceNumber = 2;
        } else if (flushOrReleaseCodec()) {
            maybeInitCodecOrBypass();
        }
        if (this.outputStreamInfo.formatQueue.size() > 0) {
            this.waitingForFirstSampleInFormat = true;
        }
        this.outputStreamInfo.formatQueue.clear();
        this.pendingOutputStreamChanges.clear();
    }

    public void onProcessedOutputBuffer$1(long j) {
        this.lastProcessedOutputBufferTimeUs = j;
        while (true) {
            ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
            if (arrayDeque.isEmpty() || j < ((OutputStreamInfo) arrayDeque.peek()).previousStreamLastBufferTimeUs) {
                return;
            }
            OutputStreamInfo outputStreamInfo = (OutputStreamInfo) arrayDeque.poll();
            outputStreamInfo.getClass();
            setOutputStreamInfo(outputStreamInfo);
            onProcessedStreamChange();
        }
    }

    public abstract void onProcessedStreamChange();

    public void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
    }

    public void onReadyToInitializeCodec(Format format) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r7 >= r5) goto L13;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStreamChanged(Format[] formatArr, long j, long j2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        if (this.outputStreamInfo.streamOffsetUs == -9223372036854775807L) {
            setOutputStreamInfo(new OutputStreamInfo(-9223372036854775807L, j, j2));
            return;
        }
        ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
        if (arrayDeque.isEmpty()) {
            long j3 = this.largestQueuedPresentationTimeUs;
            if (j3 != -9223372036854775807L) {
                long j4 = this.lastProcessedOutputBufferTimeUs;
                if (j4 != -9223372036854775807L) {
                }
            }
            setOutputStreamInfo(new OutputStreamInfo(-9223372036854775807L, j, j2));
            if (this.outputStreamInfo.streamOffsetUs != -9223372036854775807L) {
                onProcessedStreamChange();
                return;
            }
            return;
        }
        arrayDeque.add(new OutputStreamInfo(this.largestQueuedPresentationTimeUs, j, j2));
    }

    public final void processEndOfStream() {
        int i = this.codecDrainAction;
        if (i == 1) {
            flushCodec();
            return;
        }
        if (i == 2) {
            flushCodec();
            updateDrmSessionV23();
        } else if (i != 3) {
            this.outputStreamEnded = true;
            renderToEndOfStream();
        } else {
            releaseCodec();
            maybeInitCodecOrBypass();
        }
    }

    public abstract boolean processOutputBuffer(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format);

    public final boolean readSourceOmittingSampleData(int i) {
        LoaderManagerImpl loaderManagerImpl = this.formatHolder;
        loaderManagerImpl.clear();
        DecoderInputBuffer decoderInputBuffer = this.noDataBuffer;
        decoderInputBuffer.clear();
        int readSource = readSource(loaderManagerImpl, decoderInputBuffer, i | 4);
        if (readSource == -5) {
            onInputFormatChanged(loaderManagerImpl);
            return true;
        }
        if (readSource != -4 || !decoderInputBuffer.getFlag(4)) {
            return false;
        }
        this.inputStreamEnded = true;
        processEndOfStream();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void releaseCodec() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.codec;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
                this.decoderCounters.decoderReleaseCount++;
                MediaCodecInfo mediaCodecInfo = this.codecInfo;
                mediaCodecInfo.getClass();
                onCodecReleased(mediaCodecInfo.name);
            }
            this.codec = null;
            try {
                MediaCrypto mediaCrypto = this.mediaCrypto;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.codec = null;
            try {
                MediaCrypto mediaCrypto2 = this.mediaCrypto;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0078 A[LOOP:1: B:33:0x0053->B:42:0x0078, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079 A[EDGE_INSN: B:43:0x0079->B:44:? BREAK  A[LOOP:1: B:33:0x0053->B:42:0x0078], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[LOOP:2: B:45:0x0079->B:54:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a A[EDGE_INSN: B:55:0x009a->B:56:0x009a BREAK  A[LOOP:2: B:45:0x0079->B:54:0x0099], SYNTHETIC] */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void render(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.pendingOutputEndOfStream) {
            this.pendingOutputEndOfStream = false;
            processEndOfStream();
        }
        ExoPlaybackException exoPlaybackException = this.pendingPlaybackException;
        if (exoPlaybackException != null) {
            this.pendingPlaybackException = null;
            throw exoPlaybackException;
        }
        try {
            if (this.outputStreamEnded) {
                renderToEndOfStream();
                return;
            }
            if (this.inputFormat != null || readSourceOmittingSampleData(2)) {
                maybeInitCodecOrBypass();
                if (this.bypassEnabled) {
                    Trace.beginSection("bypassRender");
                    while (bypassRender(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.codec != null) {
                    this.clock.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (drainOutputBuffer(j, j2)) {
                        long j3 = this.renderTimeLimitMs;
                        if (j3 != -9223372036854775807L) {
                            this.clock.getClass();
                            if (SystemClock.elapsedRealtime() - elapsedRealtime >= j3) {
                                z2 = false;
                                if (z2) {
                                    break;
                                }
                            }
                        }
                        z2 = true;
                        if (z2) {
                        }
                    }
                    while (feedInputBuffer()) {
                        long j4 = this.renderTimeLimitMs;
                        if (j4 != -9223372036854775807L) {
                            this.clock.getClass();
                            if (SystemClock.elapsedRealtime() - elapsedRealtime >= j4) {
                                z = false;
                                if (z) {
                                    break;
                                }
                            }
                        }
                        z = true;
                        if (z) {
                        }
                    }
                    Trace.endSection();
                } else {
                    DecoderCounters decoderCounters = this.decoderCounters;
                    int i = decoderCounters.skippedInputBufferCount;
                    SampleStream sampleStream = this.stream;
                    sampleStream.getClass();
                    decoderCounters.skippedInputBufferCount = i + sampleStream.skipData(j - this.streamOffsetUs);
                    readSourceOmittingSampleData(1);
                }
                synchronized (this.decoderCounters) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw createRendererException(e, this.inputFormat, false, Util.getErrorCodeForMediaDrmErrorCode(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z4 = e2 instanceof MediaCodec.CodecException;
            if (!z4) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            onCodecError(e2);
            if (z4 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z3 = true;
            }
            if (z3) {
                releaseCodec();
            }
            MediaCodecDecoderException createDecoderException = createDecoderException(e2, this.codecInfo);
            throw createRendererException(createDecoderException, this.inputFormat, z3, createDecoderException.errorCode == 1101 ? 4006 : 4003);
        }
    }

    public void renderToEndOfStream() {
    }

    public void resetCodecStateForFlush() {
        this.inputIndex = -1;
        this.buffer.data = null;
        this.outputIndex = -1;
        this.outputBuffer = null;
        this.codecHotswapDeadlineMs = -9223372036854775807L;
        this.codecReceivedEos = false;
        this.lastOutputBufferProcessedRealtimeMs = -9223372036854775807L;
        this.codecReceivedBuffers = false;
        this.codecNeedsAdaptationWorkaroundBuffer = false;
        this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
        this.isDecodeOnlyOutputBuffer = false;
        this.isLastOutputBuffer = false;
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.lastBufferInStreamPresentationTimeUs = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.codecReconfigurationState = this.codecReconfigured ? 1 : 0;
    }

    public final void resetCodecStateForRelease() {
        resetCodecStateForFlush();
        this.pendingPlaybackException = null;
        this.availableCodecInfos = null;
        this.codecInfo = null;
        this.codecInputFormat = null;
        this.codecOutputMediaFormat = null;
        this.codecOutputMediaFormatChanged = false;
        this.codecHasOutputMediaFormat = false;
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecNeedsSosFlushWorkaround = false;
        this.codecNeedsEosFlushWorkaround = false;
        this.codecNeedsEosOutputExceptionWorkaround = false;
        this.codecNeedsEosPropagation = false;
        this.codecReconfigured = false;
        this.codecReconfigurationState = 0;
    }

    public final void setCodecDrmSession(DrmSession drmSession) {
        DrmSession drmSession2 = this.codecDrmSession;
        if (drmSession2 != drmSession) {
            if (drmSession != null) {
                drmSession.acquire(null);
            }
            if (drmSession2 != null) {
                drmSession2.release(null);
            }
        }
        this.codecDrmSession = drmSession;
    }

    public final void setOutputStreamInfo(OutputStreamInfo outputStreamInfo) {
        this.outputStreamInfo = outputStreamInfo;
        long j = outputStreamInfo.streamOffsetUs;
        if (j != -9223372036854775807L) {
            this.needToNotifyOutputFormatChangeAfterStreamChange = true;
            onOutputStreamOffsetUsChanged(j);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void setPlaybackSpeed(float f, float f2) {
        this.currentPlaybackSpeed = f;
        this.targetPlaybackSpeed = f2;
        updateCodecOperatingRate(this.codecInputFormat);
    }

    public boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    public boolean shouldSkipDecoderInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        return false;
    }

    public boolean shouldUseBypass(Format format) {
        return false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final int supportsFormat(Format format) {
        try {
            return supportsFormat(this.mediaCodecSelector, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw this.createRendererException(e, format, false, 4002);
        }
    }

    public abstract int supportsFormat(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format);

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public final boolean updateCodecOperatingRate(Format format) {
        if (Util.SDK_INT >= 23 && this.codec != null && this.codecDrainAction != 3 && this.state != 0) {
            float f = this.targetPlaybackSpeed;
            format.getClass();
            Format[] formatArr = this.streamFormats;
            formatArr.getClass();
            float codecOperatingRateV23 = getCodecOperatingRateV23(f, formatArr);
            float f2 = this.codecOperatingRate;
            if (f2 == codecOperatingRateV23) {
                return true;
            }
            if (codecOperatingRateV23 == -1.0f) {
                if (this.codecReceivedBuffers) {
                    this.codecDrainState = 1;
                    this.codecDrainAction = 3;
                    return false;
                }
                releaseCodec();
                maybeInitCodecOrBypass();
                return false;
            }
            if (f2 == -1.0f && codecOperatingRateV23 <= this.assumedMinimumCodecOperatingRate) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", codecOperatingRateV23);
            MediaCodecAdapter mediaCodecAdapter = this.codec;
            mediaCodecAdapter.getClass();
            mediaCodecAdapter.setParameters(bundle);
            this.codecOperatingRate = codecOperatingRateV23;
        }
        return true;
    }

    public final void updateDrmSessionV23() {
        DrmSession drmSession = this.sourceDrmSession;
        drmSession.getClass();
        CryptoConfig cryptoConfig = drmSession.getCryptoConfig();
        if (cryptoConfig instanceof FrameworkCryptoConfig) {
            try {
                MediaCrypto mediaCrypto = this.mediaCrypto;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((FrameworkCryptoConfig) cryptoConfig).sessionId);
            } catch (MediaCryptoException e) {
                throw createRendererException(e, this.inputFormat, false, 6006);
            }
        }
        setCodecDrmSession(this.sourceDrmSession);
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
    }

    public final void updateOutputFormatForTime(long j) {
        Format format = (Format) this.outputStreamInfo.formatQueue.pollFloor(j);
        if (format == null && this.needToNotifyOutputFormatChangeAfterStreamChange && this.codecOutputMediaFormat != null) {
            format = (Format) this.outputStreamInfo.formatQueue.pollFirst();
        }
        if (format != null) {
            this.outputFormat = format;
        } else if (!this.codecOutputMediaFormatChanged || this.outputFormat == null) {
            return;
        }
        Format format2 = this.outputFormat;
        format2.getClass();
        onOutputFormatChanged(format2, this.codecOutputMediaFormat);
        this.codecOutputMediaFormatChanged = false;
        this.needToNotifyOutputFormatChangeAfterStreamChange = false;
    }

    public final class DecoderInitializationException extends Exception {
        public final MediaCodecInfo codecInfo;
        public final String diagnosticInfo;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, MediaCodecUtil.DecoderQueryException decoderQueryException, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + format, decoderQueryException, format.sampleMimeType, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i));
        }

        public DecoderInitializationException(String str, Throwable th, String str2, boolean z, MediaCodecInfo mediaCodecInfo, String str3) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.codecInfo = mediaCodecInfo;
            this.diagnosticInfo = str3;
        }
    }
}
