package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.draw.DrawResult;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import coil.ImageLoader$Builder;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda5;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {
    public boolean allowPositionDiscontinuity;
    public final AudioSink audioSink;
    public boolean audioSinkNeedsReset;
    public int codecMaxInputSize;
    public boolean codecNeedsDiscardChannelsWorkaround;
    public boolean codecNeedsVorbisToAndroidChannelMappingWorkaround;
    public final Context context;
    public long currentPositionUs;
    public Format decryptOnlyCodecFormat;
    public final AudioRendererEventListener$EventDispatcher eventDispatcher;
    public boolean hasPendingReportedSkippedSilence;
    public Format inputFormat;
    public final ImageLoader$Builder loudnessCodecController;
    public int rendererPriority;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, boolean z, Handler handler, ExoPlayerImpl.ComponentListener componentListener, AudioSink audioSink) {
        super(1, factory, z, 44100.0f);
        ImageLoader$Builder imageLoader$Builder = Util.SDK_INT >= 35 ? new ImageLoader$Builder(22) : null;
        this.context = context.getApplicationContext();
        this.audioSink = audioSink;
        this.loudnessCodecController = imageLoader$Builder;
        this.rendererPriority = -1000;
        this.eventDispatcher = new AudioRendererEventListener$EventDispatcher(handler, componentListener);
        audioSink.setListener(new DrawResult(this));
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation canReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        boolean z = this.sourceDrmSession == null && shouldUseBypass(format2);
        int i = canReuseCodec.discardReasons;
        if (z) {
            i |= 32768;
        }
        if (getCodecMaxInputSize(mediaCodecInfo, format2) > this.codecMaxInputSize) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.name, format, format2, i2 == 0 ? canReuseCodec.result : 0, i2);
    }

    public final int getAudioOffloadSupport(Format format) {
        AudioOffloadSupport formatOffloadSupport = this.audioSink.getFormatOffloadSupport(format);
        if (!formatOffloadSupport.isFormatSupported) {
            return 0;
        }
        int i = formatOffloadSupport.isGaplessSupported ? 1536 : 512;
        return formatOffloadSupport.isSpeedChangeSupported ? i | 2048 : i;
    }

    public final int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        int i;
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.name) || (i = Util.SDK_INT) >= 24 || (i == 23 && Util.isTv(this.context))) {
            return format.maxInputSize;
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float getCodecOperatingRateV23(float f, Format[] formatArr) {
        int i = -1;
        for (Format format : formatArr) {
            int i2 = format.sampleRate;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final ArrayList getDecoderInfos(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format, boolean z) {
        RegularImmutableList decoderInfosSoftMatch;
        if (format.sampleMimeType == null) {
            decoderInfosSoftMatch = RegularImmutableList.EMPTY;
        } else {
            if (this.audioSink.supportsFormat(format)) {
                List decoderInfos = MediaCodecUtil.getDecoderInfos("audio/raw", false, false);
                MediaCodecInfo mediaCodecInfo = decoderInfos.isEmpty() ? null : (MediaCodecInfo) decoderInfos.get(0);
                if (mediaCodecInfo != null) {
                    decoderInfosSoftMatch = ImmutableList.of((Object) mediaCodecInfo);
                }
            }
            decoderInfosSoftMatch = MediaCodecUtil.getDecoderInfosSoftMatch(loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, z, false);
        }
        HashMap hashMap = MediaCodecUtil.decoderInfosCache;
        ArrayList arrayList = new ArrayList(decoderInfosSoftMatch);
        Collections.sort(arrayList, new DriveAPI$$ExternalSyntheticLambda5(2, new Snapshot$Companion$$ExternalSyntheticLambda0(10, format)));
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final MediaClock getMediaClock() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d5, code lost:
    
        if ("AXON 7 mini".equals(r6) == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Request getMediaCodecConfiguration(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        boolean z;
        MediaFormat mediaFormat;
        Format[] formatArr = this.streamFormats;
        formatArr.getClass();
        int codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length != 1) {
            for (Format format2 : formatArr) {
                if (mediaCodecInfo.canReuseCodec(format, format2).result != 0) {
                    codecMaxInputSize = Math.max(codecMaxInputSize, getCodecMaxInputSize(mediaCodecInfo, format2));
                }
            }
        }
        this.codecMaxInputSize = codecMaxInputSize;
        int i = Util.SDK_INT;
        String str = mediaCodecInfo.name;
        if (i < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Util.MANUFACTURER)) {
            String str2 = Util.DEVICE;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
                this.codecNeedsDiscardChannelsWorkaround = z;
                this.codecNeedsVorbisToAndroidChannelMappingWorkaround = !str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
                int i2 = this.codecMaxInputSize;
                mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", mediaCodecInfo.codecMimeType);
                mediaFormat.setInteger("channel-count", format.channelCount);
                int i3 = format.sampleRate;
                mediaFormat.setInteger("sample-rate", i3);
                Log.setCsdBuffers(mediaFormat, format.initializationData);
                Log.maybeSetInteger(mediaFormat, "max-input-size", i2);
                if (i >= 23) {
                    mediaFormat.setInteger("priority", 0);
                    if (f != -1.0f) {
                        if (i == 23) {
                            String str3 = Util.MODEL;
                            if (!"ZTE B2017G".equals(str3)) {
                            }
                        }
                        mediaFormat.setFloat("operating-rate", f);
                    }
                }
                String str4 = format.sampleMimeType;
                if (i <= 28 && "audio/ac4".equals(str4)) {
                    mediaFormat.setInteger("ac4-is-sync", 1);
                }
                if (i >= 24) {
                    Format.Builder builder = new Format.Builder();
                    builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/raw");
                    builder.channelCount = format.channelCount;
                    builder.sampleRate = i3;
                    builder.pcmEncoding = 4;
                    if (this.audioSink.getFormatSupport(new Format(builder)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.rendererPriority));
                }
                this.decryptOnlyCodecFormat = ("audio/raw".equals(mediaCodecInfo.mimeType) || "audio/raw".equals(str4)) ? null : format;
                return new Request(mediaCodecInfo, mediaFormat, format, null, mediaCrypto, this.loudnessCodecController);
            }
        }
        z = false;
        this.codecNeedsDiscardChannelsWorkaround = z;
        this.codecNeedsVorbisToAndroidChannelMappingWorkaround = !str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        int i22 = this.codecMaxInputSize;
        mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", mediaCodecInfo.codecMimeType);
        mediaFormat.setInteger("channel-count", format.channelCount);
        int i32 = format.sampleRate;
        mediaFormat.setInteger("sample-rate", i32);
        Log.setCsdBuffers(mediaFormat, format.initializationData);
        Log.maybeSetInteger(mediaFormat, "max-input-size", i22);
        if (i >= 23) {
        }
        String str42 = format.sampleMimeType;
        if (i <= 28) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i >= 24) {
        }
        if (i >= 32) {
        }
        if (i >= 35) {
        }
        this.decryptOnlyCodecFormat = ("audio/raw".equals(mediaCodecInfo.mimeType) || "audio/raw".equals(str42)) ? null : format;
        return new Request(mediaCodecInfo, mediaFormat, format, null, mediaCrypto, this.loudnessCodecController);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final PlaybackParameters getPlaybackParameters() {
        return this.audioSink.getPlaybackParameters();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final long getPositionUs() {
        if (this.state == 2) {
            updateCurrentPosition();
        }
        return this.currentPositionUs;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) {
        Format format;
        if (Util.SDK_INT < 29 || (format = decoderInputBuffer.format) == null || !Objects.equals(format.sampleMimeType, "audio/opus") || !this.bypassEnabled) {
            return;
        }
        ByteBuffer byteBuffer = decoderInputBuffer.supplementalData;
        byteBuffer.getClass();
        Format format2 = decoderInputBuffer.format;
        format2.getClass();
        if (byteBuffer.remaining() == 8) {
            this.audioSink.setOffloadDelayPadding(format2.encoderDelay, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [androidx.media3.exoplayer.mediacodec.LoudnessCodecController$1] */
    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void handleMessage(int i, Object obj) {
        final ImageLoader$Builder imageLoader$Builder;
        LoudnessCodecController create;
        boolean addMediaCodec;
        AudioSink audioSink = this.audioSink;
        if (i == 2) {
            obj.getClass();
            audioSink.setVolume(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            AudioAttributes audioAttributes = (AudioAttributes) obj;
            audioAttributes.getClass();
            audioSink.setAudioAttributes(audioAttributes);
            return;
        }
        if (i == 6) {
            AuxEffectInfo auxEffectInfo = (AuxEffectInfo) obj;
            auxEffectInfo.getClass();
            audioSink.setAuxEffectInfo(auxEffectInfo);
            return;
        }
        if (i == 12) {
            if (Util.SDK_INT >= 23) {
                audioSink.setPreferredDevice((AudioDeviceInfo) obj);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.rendererPriority = ((Integer) obj).intValue();
            MediaCodecAdapter mediaCodecAdapter = this.codec;
            if (mediaCodecAdapter != null && Util.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.rendererPriority));
                mediaCodecAdapter.setParameters(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            obj.getClass();
            audioSink.setSkipSilenceEnabled(((Boolean) obj).booleanValue());
            return;
        }
        if (i != 10) {
            if (i == 11) {
                this.wakeupListener = (ExoPlayerImplInternal.AnonymousClass1) obj;
                return;
            }
            return;
        }
        obj.getClass();
        int intValue = ((Integer) obj).intValue();
        audioSink.setAudioSessionId(intValue);
        if (Util.SDK_INT < 35 || (imageLoader$Builder = this.loudnessCodecController) == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) imageLoader$Builder.options;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            imageLoader$Builder.options = null;
        }
        create = LoudnessCodecController.create(intValue, DirectExecutor.INSTANCE, new LoudnessCodecController$OnLoudnessCodecUpdateListener() { // from class: androidx.media3.exoplayer.mediacodec.LoudnessCodecController$1
            public final Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle2) {
                ((LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0) ImageLoader$Builder.this.defaults).getClass();
                return bundle2;
            }
        });
        imageLoader$Builder.options = create;
        Iterator it = ((HashSet) imageLoader$Builder.applicationContext).iterator();
        while (it.hasNext()) {
            addMediaCodec = create.addMediaCodec((MediaCodec) it.next());
            if (!addMediaCodec) {
                it.remove();
            }
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final boolean hasSkippedSilenceSinceLastCall() {
        boolean z = this.hasPendingReportedSkippedSilence;
        this.hasPendingReportedSkippedSilence = false;
        return z;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isEnded() {
        return this.outputStreamEnded && this.audioSink.isEnded();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final boolean isReady() {
        return this.audioSink.hasPendingData() || super.isReady();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecError(Exception exc) {
        Log.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, exc, 5));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecInitialized(long j, long j2, String str) {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, str, j, j2));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecReleased(String str) {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, str, 8));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onDisabled() {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        this.audioSinkNeedsReset = true;
        this.inputFormat = null;
        try {
            this.audioSink.flush();
            try {
                super.onDisabled();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.onDisabled();
                throw th;
            } finally {
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onEnabled(boolean z, boolean z2) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.decoderCounters = decoderCounters;
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, decoderCounters, 0));
        }
        RendererConfiguration rendererConfiguration = this.configuration;
        rendererConfiguration.getClass();
        boolean z3 = rendererConfiguration.tunneling;
        AudioSink audioSink = this.audioSink;
        if (z3) {
            audioSink.enableTunnelingV21();
        } else {
            audioSink.disableTunneling();
        }
        PlayerId playerId = this.playerId;
        playerId.getClass();
        audioSink.setPlayerId(playerId);
        SystemClock systemClock = this.clock;
        systemClock.getClass();
        audioSink.setClock(systemClock);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation onInputFormatChanged(LoaderManagerImpl loaderManagerImpl) {
        Format format = (Format) loaderManagerImpl.mLoaderViewModel;
        format.getClass();
        this.inputFormat = format;
        DecoderReuseEvaluation onInputFormatChanged = super.onInputFormatChanged(loaderManagerImpl);
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new MediaLibrary$$ExternalSyntheticLambda5(audioRendererEventListener$EventDispatcher, format, onInputFormatChanged));
        }
        return onInputFormatChanged;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onOutputFormatChanged(Format format, MediaFormat mediaFormat) {
        int i;
        Format format2 = this.decryptOnlyCodecFormat;
        int[] iArr = null;
        if (format2 != null) {
            format = format2;
        } else if (this.codec != null) {
            mediaFormat.getClass();
            int pcmEncoding = "audio/raw".equals(format.sampleMimeType) ? format.pcmEncoding : (Util.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? Util.getPcmEncoding(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding");
            Format.Builder builder = new Format.Builder();
            builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/raw");
            builder.pcmEncoding = pcmEncoding;
            builder.encoderDelay = format.encoderDelay;
            builder.encoderPadding = format.encoderPadding;
            builder.metadata = format.metadata;
            builder.id = format.id;
            builder.label = format.label;
            builder.labels = ImmutableList.copyOf((Collection) format.labels);
            builder.language = format.language;
            builder.selectionFlags = format.selectionFlags;
            builder.roleFlags = format.roleFlags;
            builder.channelCount = mediaFormat.getInteger("channel-count");
            builder.sampleRate = mediaFormat.getInteger("sample-rate");
            Format format3 = new Format(builder);
            boolean z = this.codecNeedsDiscardChannelsWorkaround;
            int i2 = format3.channelCount;
            if (z && i2 == 6 && (i = format.channelCount) < 6) {
                iArr = new int[i];
                for (int i3 = 0; i3 < i; i3++) {
                    iArr[i3] = i3;
                }
            } else if (this.codecNeedsVorbisToAndroidChannelMappingWorkaround) {
                if (i2 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i2 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i2 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i2 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i2 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            format = format3;
        }
        try {
            int i4 = Util.SDK_INT;
            AudioSink audioSink = this.audioSink;
            if (i4 >= 29) {
                if (this.bypassEnabled) {
                    RendererConfiguration rendererConfiguration = this.configuration;
                    rendererConfiguration.getClass();
                    if (rendererConfiguration.offloadModePreferred != 0) {
                        RendererConfiguration rendererConfiguration2 = this.configuration;
                        rendererConfiguration2.getClass();
                        audioSink.setOffloadMode(rendererConfiguration2.offloadModePreferred);
                    }
                }
                audioSink.setOffloadMode(0);
            }
            audioSink.configure(format, iArr);
        } catch (AudioSink.ConfigurationException e) {
            throw createRendererException(e, e.format, false, 5001);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onOutputStreamOffsetUsChanged(long j) {
        this.audioSink.setOutputStreamOffsetUs(j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onPositionReset(long j, boolean z) {
        super.onPositionReset(j, z);
        this.audioSink.flush();
        this.currentPositionUs = j;
        this.hasPendingReportedSkippedSilence = false;
        this.allowPositionDiscontinuity = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onProcessedStreamChange() {
        this.audioSink.handleDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onRelease() {
        ImageLoader$Builder imageLoader$Builder;
        this.audioSink.release();
        if (Util.SDK_INT < 35 || (imageLoader$Builder = this.loudnessCodecController) == null) {
            return;
        }
        ((HashSet) imageLoader$Builder.applicationContext).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) imageLoader$Builder.options;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onReset() {
        AudioSink audioSink = this.audioSink;
        this.hasPendingReportedSkippedSilence = false;
        try {
            try {
                disableBypass();
                releaseCodec();
                DrmSession drmSession = this.sourceDrmSession;
                if (drmSession != null) {
                    drmSession.release(null);
                }
                this.sourceDrmSession = null;
            } catch (Throwable th) {
                DrmSession drmSession2 = this.sourceDrmSession;
                if (drmSession2 != null) {
                    drmSession2.release(null);
                }
                this.sourceDrmSession = null;
                throw th;
            }
        } finally {
            if (this.audioSinkNeedsReset) {
                this.audioSinkNeedsReset = false;
                audioSink.reset();
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStarted() {
        this.audioSink.play();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStopped() {
        updateCurrentPosition();
        this.audioSink.pause();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean processOutputBuffer(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) {
        int i4;
        int i5;
        byteBuffer.getClass();
        if (this.decryptOnlyCodecFormat != null && (i2 & 2) != 0) {
            mediaCodecAdapter.getClass();
            mediaCodecAdapter.releaseOutputBuffer(i);
            return true;
        }
        AudioSink audioSink = this.audioSink;
        if (z) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.releaseOutputBuffer(i);
            }
            this.decoderCounters.skippedOutputBufferCount += i3;
            audioSink.handleDiscontinuity();
            return true;
        }
        try {
            if (!audioSink.handleBuffer(byteBuffer, j3, i3)) {
                return false;
            }
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.releaseOutputBuffer(i);
            }
            this.decoderCounters.renderedOutputBufferCount += i3;
            return true;
        } catch (AudioSink.InitializationException e) {
            Format format2 = this.inputFormat;
            if (this.bypassEnabled) {
                RendererConfiguration rendererConfiguration = this.configuration;
                rendererConfiguration.getClass();
                if (rendererConfiguration.offloadModePreferred != 0) {
                    i5 = 5004;
                    throw createRendererException(e, format2, e.isRecoverable, i5);
                }
            }
            i5 = 5001;
            throw createRendererException(e, format2, e.isRecoverable, i5);
        } catch (AudioSink.WriteException e2) {
            if (this.bypassEnabled) {
                RendererConfiguration rendererConfiguration2 = this.configuration;
                rendererConfiguration2.getClass();
                if (rendererConfiguration2.offloadModePreferred != 0) {
                    i4 = 5003;
                    throw createRendererException(e2, format, e2.isRecoverable, i4);
                }
            }
            i4 = 5002;
            throw createRendererException(e2, format, e2.isRecoverable, i4);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void renderToEndOfStream() {
        try {
            this.audioSink.playToEndOfStream();
        } catch (AudioSink.WriteException e) {
            throw createRendererException(e, e.format, e.isRecoverable, this.bypassEnabled ? 5003 : 5002);
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.audioSink.setPlaybackParameters(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean shouldUseBypass(Format format) {
        RendererConfiguration rendererConfiguration = this.configuration;
        rendererConfiguration.getClass();
        if (rendererConfiguration.offloadModePreferred != 0) {
            int audioOffloadSupport = getAudioOffloadSupport(format);
            if ((audioOffloadSupport & 512) != 0) {
                RendererConfiguration rendererConfiguration2 = this.configuration;
                rendererConfiguration2.getClass();
                if (rendererConfiguration2.offloadModePreferred == 2 || (audioOffloadSupport & 1024) != 0) {
                    return true;
                }
                if (format.encoderDelay == 0 && format.encoderPadding == 0) {
                    return true;
                }
            }
        }
        return this.audioSink.supportsFormat(format);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if ((r3.isEmpty() ? null : (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) r3.get(0)) != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int supportsFormat(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format) {
        int i;
        String str;
        Format.Builder builder;
        RegularImmutableList decoderInfosSoftMatch;
        boolean z;
        if (!"audio".equals(MimeTypes.getTopLevelType(format.sampleMimeType))) {
            return BaseRenderer.create(0, 0, 0, 0);
        }
        boolean z2 = true;
        int i2 = format.cryptoType;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        AudioSink audioSink = this.audioSink;
        if (z4) {
            if (z3) {
                List decoderInfos = MediaCodecUtil.getDecoderInfos("audio/raw", false, false);
            }
            i = getAudioOffloadSupport(format);
            if (audioSink.supportsFormat(format)) {
                return BaseRenderer.create(4, 8, 32, i);
            }
            str = format.sampleMimeType;
            if (!"audio/raw".equals(str) && !audioSink.supportsFormat(format)) {
                return BaseRenderer.create(1, 0, 0, 0);
            }
            builder = new Format.Builder();
            builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/raw");
            builder.channelCount = format.channelCount;
            builder.sampleRate = format.sampleRate;
            builder.pcmEncoding = 2;
            if (audioSink.supportsFormat(new Format(builder))) {
                return BaseRenderer.create(1, 0, 0, 0);
            }
            if (str == null) {
                decoderInfosSoftMatch = RegularImmutableList.EMPTY;
            } else {
                if (audioSink.supportsFormat(format)) {
                    List decoderInfos2 = MediaCodecUtil.getDecoderInfos("audio/raw", false, false);
                    MediaCodecInfo mediaCodecInfo = decoderInfos2.isEmpty() ? null : (MediaCodecInfo) decoderInfos2.get(0);
                    if (mediaCodecInfo != null) {
                        decoderInfosSoftMatch = ImmutableList.of((Object) mediaCodecInfo);
                    }
                }
                decoderInfosSoftMatch = MediaCodecUtil.getDecoderInfosSoftMatch(loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, false, false);
            }
            if (decoderInfosSoftMatch.isEmpty()) {
                return BaseRenderer.create(1, 0, 0, 0);
            }
            if (!z4) {
                return BaseRenderer.create(2, 0, 0, 0);
            }
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) decoderInfosSoftMatch.get(0);
            boolean isFormatSupported = mediaCodecInfo2.isFormatSupported(format);
            if (!isFormatSupported) {
                for (int i4 = 1; i4 < decoderInfosSoftMatch.size; i4++) {
                    MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) decoderInfosSoftMatch.get(i4);
                    if (mediaCodecInfo3.isFormatSupported(format)) {
                        z = false;
                        mediaCodecInfo2 = mediaCodecInfo3;
                        break;
                    }
                }
            }
            z = true;
            z2 = isFormatSupported;
            int i5 = z2 ? 4 : 3;
            if (z2 && mediaCodecInfo2.isSeamlessAdaptationSupported(format)) {
                i3 = 16;
            }
            return i | i5 | i3 | 32 | (mediaCodecInfo2.hardwareAccelerated ? 64 : 0) | (z ? 128 : 0);
        }
        i = 0;
        str = format.sampleMimeType;
        if (!"audio/raw".equals(str)) {
        }
        builder = new Format.Builder();
        builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/raw");
        builder.channelCount = format.channelCount;
        builder.sampleRate = format.sampleRate;
        builder.pcmEncoding = 2;
        if (audioSink.supportsFormat(new Format(builder))) {
        }
    }

    public final void updateCurrentPosition() {
        long currentPositionUs = this.audioSink.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                currentPositionUs = Math.max(this.currentPositionUs, currentPositionUs);
            }
            this.currentPositionUs = currentPositionUs;
            this.allowPositionDiscontinuity = false;
        }
    }
}
