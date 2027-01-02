package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.draw.DrawResult;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessingPipeline;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.SonicAudioProcessor;
import androidx.media3.common.audio.ToInt16PcmAudioProcessor;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda5;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda19;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.AudioTimestampPoller;
import androidx.media3.exoplayer.video.VideoFrameReleaseControl;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac4Util$Ac4Presentation;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.mp4.BoxParser;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda3;
import coil.ImageLoader$Builder;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import com.google.common.math.IntMath$1;
import com.sonora.player.tags.FLACTagWriter$Parsed;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {
    public static int pendingReleaseCount;
    public static ScheduledExecutorService releaseExecutor;
    public static final Object releaseExecutorLock = new Object();
    public long accumulatedSkippedSilenceDurationUs;
    public MediaPositionParameters afterDrainParameters;
    public AudioAttributes audioAttributes;
    public AudioCapabilities audioCapabilities;
    public AudioCapabilitiesReceiver audioCapabilitiesReceiver;
    public final LoaderManagerImpl audioOffloadSupportProvider;
    public AudioProcessingPipeline audioProcessingPipeline;
    public final ImageLoader$Builder audioProcessorChain;
    public int audioSessionId;
    public AudioTrack audioTrack;
    public final DefaultAudioTrackProvider audioTrackBufferSizeProvider;
    public final AudioTrackPositionTracker audioTrackPositionTracker;
    public final DefaultAudioTrackProvider audioTrackProvider;
    public AuxEffectInfo auxEffectInfo;
    public ByteBuffer avSyncHeader;
    public int bytesUntilNextAvSync;
    public final ChannelMappingAudioProcessor channelMappingAudioProcessor;
    public Configuration configuration;
    public final Context context;
    public boolean externalAudioSessionIdProvided;
    public int framesPerEncodedSample;
    public boolean handledEndOfStream;
    public boolean handledOffloadOnPresentationEnded;
    public final FLACTagWriter$Parsed initializationExceptionPendingExceptionHolder;
    public ByteBuffer inputBuffer;
    public int inputBufferAccessUnitCount;
    public boolean isWaitingForOffloadEndOfStreamHandled;
    public long lastFeedElapsedRealtimeMs;
    public long lastTunnelingAvSyncPresentationTimeUs;
    public DrawResult listener;
    public MediaPositionParameters mediaPositionParameters;
    public final ArrayDeque mediaPositionParametersCheckpoints;
    public boolean offloadDisabledUntilNextConfiguration;
    public int offloadMode;
    public ImageLoader$Builder offloadStreamEventCallbackV29;
    public ImageLoader$Builder onRoutingChangedListener;
    public ByteBuffer outputBuffer;
    public Configuration pendingConfiguration;
    public Looper playbackLooper;
    public PlaybackParameters playbackParameters;
    public PlayerId playerId;
    public boolean playing;
    public final boolean preferAudioTrackPlaybackParams;
    public DrawResult preferredDevice;
    public Handler reportSkippedSilenceHandler;
    public boolean skipSilenceEnabled;
    public long skippedOutputFrameCountAtLastPosition;
    public long startMediaTimeUs;
    public boolean startMediaTimeUsNeedsInit;
    public boolean startMediaTimeUsNeedsSync;
    public boolean stoppedAudioTrack;
    public long submittedEncodedFrames;
    public long submittedPcmBytes;
    public final RegularImmutableList toFloatPcmAvailableAudioProcessors;
    public final RegularImmutableList toIntPcmAvailableAudioProcessors;
    public final TrimmingAudioProcessor trimmingAudioProcessor;
    public boolean tunneling;
    public float volume;
    public final FLACTagWriter$Parsed writeExceptionPendingExceptionHolder;
    public long writtenEncodedFrames;
    public long writtenPcmBytes;

    public final class Configuration {
        public final AudioProcessingPipeline audioProcessingPipeline;
        public final int bufferSize;
        public final boolean enableAudioTrackPlaybackParams;
        public final boolean enableOffloadGapless;
        public final Format inputFormat;
        public final int inputPcmFrameSize;
        public final int outputChannelConfig;
        public final int outputEncoding;
        public final int outputMode;
        public final int outputPcmFrameSize;
        public final int outputSampleRate;
        public final boolean tunneling;

        public Configuration(Format format, int i, int i2, int i3, int i4, int i5, int i6, int i7, AudioProcessingPipeline audioProcessingPipeline, boolean z, boolean z2, boolean z3) {
            this.inputFormat = format;
            this.inputPcmFrameSize = i;
            this.outputMode = i2;
            this.outputPcmFrameSize = i3;
            this.outputSampleRate = i4;
            this.outputChannelConfig = i5;
            this.outputEncoding = i6;
            this.bufferSize = i7;
            this.audioProcessingPipeline = audioProcessingPipeline;
            this.enableAudioTrackPlaybackParams = z;
            this.enableOffloadGapless = z2;
            this.tunneling = z3;
        }

        public final Ac4Util$Ac4Presentation buildAudioTrackConfig() {
            boolean z = this.outputMode == 1;
            int i = this.outputChannelConfig;
            boolean z2 = this.tunneling;
            int i2 = this.outputEncoding;
            int i3 = this.outputSampleRate;
            int i4 = this.bufferSize;
            Ac4Util$Ac4Presentation ac4Util$Ac4Presentation = new Ac4Util$Ac4Presentation();
            ac4Util$Ac4Presentation.channelMode = i2;
            ac4Util$Ac4Presentation.numOfUmxObjects = i3;
            ac4Util$Ac4Presentation.topChannelPairs = i;
            ac4Util$Ac4Presentation.isChannelCoded = z2;
            ac4Util$Ac4Presentation.hasBackChannels = z;
            ac4Util$Ac4Presentation.level = i4;
            return ac4Util$Ac4Presentation;
        }
    }

    public final class MediaPositionParameters {
        public final long audioTrackPositionUs;
        public long mediaPositionDriftUs;
        public final long mediaTimeUs;
        public final PlaybackParameters playbackParameters;

        public MediaPositionParameters(PlaybackParameters playbackParameters, long j, long j2) {
            this.playbackParameters = playbackParameters;
            this.mediaTimeUs = j;
            this.audioTrackPositionUs = j2;
        }
    }

    public DefaultAudioSink(Builder builder) {
        AudioCapabilities audioCapabilities;
        Context context = builder.context;
        this.context = context;
        AudioAttributes audioAttributes = AudioAttributes.DEFAULT;
        this.audioAttributes = audioAttributes;
        if (context != null) {
            AudioCapabilities audioCapabilities2 = AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES;
            int i = Util.SDK_INT;
            audioCapabilities = AudioCapabilities.getCapabilitiesInternal(context, audioAttributes, null);
        } else {
            audioCapabilities = (AudioCapabilities) builder.audioCapabilities;
        }
        this.audioCapabilities = audioCapabilities;
        this.audioProcessorChain = (ImageLoader$Builder) builder.audioProcessorChain;
        int i2 = Util.SDK_INT;
        this.preferAudioTrackPlaybackParams = false;
        this.offloadMode = 0;
        this.audioTrackBufferSizeProvider = (DefaultAudioTrackProvider) builder.audioTrackBufferSizeProvider;
        LoaderManagerImpl loaderManagerImpl = (LoaderManagerImpl) builder.audioOffloadSupportProvider;
        loaderManagerImpl.getClass();
        this.audioOffloadSupportProvider = loaderManagerImpl;
        this.audioTrackPositionTracker = new AudioTrackPositionTracker(new ViewModelProvider(this));
        ChannelMappingAudioProcessor channelMappingAudioProcessor = new ChannelMappingAudioProcessor();
        this.channelMappingAudioProcessor = channelMappingAudioProcessor;
        TrimmingAudioProcessor trimmingAudioProcessor = new TrimmingAudioProcessor();
        trimmingAudioProcessor.endBuffer = Util.EMPTY_BYTE_ARRAY;
        this.trimmingAudioProcessor = trimmingAudioProcessor;
        ToInt16PcmAudioProcessor toInt16PcmAudioProcessor = new ToInt16PcmAudioProcessor();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        Object[] objArr = {toInt16PcmAudioProcessor, channelMappingAudioProcessor, trimmingAudioProcessor};
        Maps.checkElementsNotNull(3, objArr);
        this.toIntPcmAvailableAudioProcessors = ImmutableList.asImmutableList(3, objArr);
        this.toFloatPcmAvailableAudioProcessors = ImmutableList.of((Object) new ToFloatPcmAudioProcessor());
        this.volume = 1.0f;
        this.audioSessionId = 0;
        this.auxEffectInfo = new AuxEffectInfo();
        PlaybackParameters playbackParameters = PlaybackParameters.DEFAULT;
        this.mediaPositionParameters = new MediaPositionParameters(playbackParameters, 0L, 0L);
        this.playbackParameters = playbackParameters;
        this.skipSilenceEnabled = false;
        this.mediaPositionParametersCheckpoints = new ArrayDeque();
        this.initializationExceptionPendingExceptionHolder = new FLACTagWriter$Parsed();
        this.writeExceptionPendingExceptionHolder = new FLACTagWriter$Parsed();
        this.audioTrackProvider = (DefaultAudioTrackProvider) builder.audioTrackProvider;
    }

    public static boolean isOffloadedPlayback(AudioTrack audioTrack) {
        return Util.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void applyAudioProcessorPlaybackParametersAndSkipSilence(long j) {
        PlaybackParameters playbackParameters;
        boolean z;
        DrawResult drawResult;
        boolean useAudioTrackPlaybackParams = useAudioTrackPlaybackParams();
        ImageLoader$Builder imageLoader$Builder = this.audioProcessorChain;
        if (useAudioTrackPlaybackParams) {
            playbackParameters = PlaybackParameters.DEFAULT;
        } else {
            if (!this.tunneling) {
                Configuration configuration = this.configuration;
                if (configuration.outputMode == 0) {
                    int i = configuration.inputFormat.pcmEncoding;
                    playbackParameters = this.playbackParameters;
                    imageLoader$Builder.getClass();
                    float f = playbackParameters.speed;
                    SonicAudioProcessor sonicAudioProcessor = (SonicAudioProcessor) imageLoader$Builder.options;
                    if (sonicAudioProcessor.speed != f) {
                        sonicAudioProcessor.speed = f;
                        sonicAudioProcessor.pendingSonicRecreation = true;
                    }
                    float f2 = sonicAudioProcessor.pitch;
                    float f3 = playbackParameters.pitch;
                    if (f2 != f3) {
                        sonicAudioProcessor.pitch = f3;
                        sonicAudioProcessor.pendingSonicRecreation = true;
                    }
                    this.playbackParameters = playbackParameters;
                }
            }
            playbackParameters = PlaybackParameters.DEFAULT;
            this.playbackParameters = playbackParameters;
        }
        PlaybackParameters playbackParameters2 = playbackParameters;
        if (!this.tunneling) {
            Configuration configuration2 = this.configuration;
            if (configuration2.outputMode == 0) {
                int i2 = configuration2.inputFormat.pcmEncoding;
                z = this.skipSilenceEnabled;
                ((SilenceSkippingAudioProcessor) imageLoader$Builder.defaults).enabled = z;
                this.skipSilenceEnabled = z;
                this.mediaPositionParametersCheckpoints.add(new MediaPositionParameters(playbackParameters2, Math.max(0L, j), Util.sampleCountToDurationUs(getWrittenFrames(), this.configuration.outputSampleRate)));
                AudioProcessingPipeline audioProcessingPipeline = this.configuration.audioProcessingPipeline;
                this.audioProcessingPipeline = audioProcessingPipeline;
                audioProcessingPipeline.flush();
                drawResult = this.listener;
                if (drawResult == null) {
                    final boolean z2 = this.skipSilenceEnabled;
                    final AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = ((MediaCodecAudioRenderer) drawResult.block).eventDispatcher;
                    Handler handler = audioRendererEventListener$EventDispatcher.handler;
                    if (handler != null) {
                        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher2 = AudioRendererEventListener$EventDispatcher.this;
                                audioRendererEventListener$EventDispatcher2.getClass();
                                int i3 = Util.SDK_INT;
                                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                                boolean z3 = exoPlayerImpl.skipSilenceEnabled;
                                boolean z4 = z2;
                                if (z3 == z4) {
                                    return;
                                }
                                exoPlayerImpl.skipSilenceEnabled = z4;
                                exoPlayerImpl.listeners.sendEvent(23, new ExoPlayerImpl$$ExternalSyntheticLambda19(1, z4));
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        this.skipSilenceEnabled = z;
        this.mediaPositionParametersCheckpoints.add(new MediaPositionParameters(playbackParameters2, Math.max(0L, j), Util.sampleCountToDurationUs(getWrittenFrames(), this.configuration.outputSampleRate)));
        AudioProcessingPipeline audioProcessingPipeline2 = this.configuration.audioProcessingPipeline;
        this.audioProcessingPipeline = audioProcessingPipeline2;
        audioProcessingPipeline2.flush();
        drawResult = this.listener;
        if (drawResult == null) {
        }
    }

    public final AudioTrack buildAudioTrack(Configuration configuration) {
        try {
            return buildAudioTrack(configuration.buildAudioTrackConfig(), this.audioAttributes, this.audioSessionId, configuration.inputFormat);
        } catch (AudioSink.InitializationException e) {
            DrawResult drawResult = this.listener;
            if (drawResult != null) {
                drawResult.onAudioSinkError(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x018c, code lost:
    
        if (((r6 == java.math.RoundingMode.HALF_EVEN) & ((r22 & 1) != 0)) != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x018f, code lost:
    
        if (r23 > 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0192, code lost:
    
        if (r8 > 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0195, code lost:
    
        if (r8 < 0) goto L84;
     */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void configure(Format format, int[] iArr) {
        AudioProcessingPipeline audioProcessingPipeline;
        int intValue;
        boolean z;
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        int i6;
        AudioProcessingPipeline audioProcessingPipeline2;
        int i7;
        int i8;
        int constrainValue;
        int maximumEncodedRateBytesPerSecond;
        maybeStartAudioCapabilitiesReceiver();
        boolean equals = "audio/raw".equals(format.sampleMimeType);
        boolean z5 = this.preferAudioTrackPlaybackParams;
        String str = format.sampleMimeType;
        int i9 = format.sampleRate;
        int i10 = format.channelCount;
        if (equals) {
            int i11 = format.pcmEncoding;
            Log.checkArgument(Util.isEncodingLinearPcm(i11));
            int pcmFrameSize = Util.getPcmFrameSize(i11, i10);
            ImmutableList.Builder builder = new ImmutableList.Builder(4);
            builder.addAll(this.toIntPcmAvailableAudioProcessors);
            AudioProcessor[] audioProcessorArr = (AudioProcessor[]) this.audioProcessorChain.applicationContext;
            int length = audioProcessorArr.length;
            Maps.checkElementsNotNull(length, audioProcessorArr);
            builder.ensureRoomFor(length);
            System.arraycopy(audioProcessorArr, 0, builder.contents, builder.size, length);
            builder.size += length;
            AudioProcessingPipeline audioProcessingPipeline3 = new AudioProcessingPipeline(builder.build());
            if (audioProcessingPipeline3.equals(this.audioProcessingPipeline)) {
                audioProcessingPipeline3 = this.audioProcessingPipeline;
            }
            int i12 = format.encoderDelay;
            TrimmingAudioProcessor trimmingAudioProcessor = this.trimmingAudioProcessor;
            trimmingAudioProcessor.trimStartFrames = i12;
            trimmingAudioProcessor.trimEndFrames = format.encoderPadding;
            this.channelMappingAudioProcessor.pendingOutputChannels = iArr;
            try {
                AudioProcessor.AudioFormat configure = audioProcessingPipeline3.configure(new AudioProcessor.AudioFormat(i9, i10, i11));
                int i13 = configure.channelCount;
                int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i13);
                i2 = configure.encoding;
                i5 = Util.getPcmFrameSize(i2, i13);
                audioProcessingPipeline = audioProcessingPipeline3;
                z = z5;
                i3 = 0;
                z2 = false;
                i = pcmFrameSize;
                intValue = audioTrackChannelConfig;
                i4 = configure.sampleRate;
            } catch (AudioProcessor.UnhandledAudioFormatException e) {
                throw new AudioSink.ConfigurationException(e, format);
            }
        } else {
            AudioProcessingPipeline audioProcessingPipeline4 = new AudioProcessingPipeline(RegularImmutableList.EMPTY);
            AudioOffloadSupport formatOffloadSupport = this.offloadMode != 0 ? getFormatOffloadSupport(format) : AudioOffloadSupport.DEFAULT_UNSUPPORTED;
            if (this.offloadMode == 0 || !formatOffloadSupport.isFormatSupported) {
                Pair encodingAndChannelConfigForPassthrough = this.audioCapabilities.getEncodingAndChannelConfigForPassthrough(this.audioAttributes, format);
                if (encodingAndChannelConfigForPassthrough == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                int intValue2 = ((Integer) encodingAndChannelConfigForPassthrough.first).intValue();
                audioProcessingPipeline = audioProcessingPipeline4;
                intValue = ((Integer) encodingAndChannelConfigForPassthrough.second).intValue();
                z = z5;
                i = -1;
                z2 = false;
                i2 = intValue2;
                i3 = 2;
            } else {
                str.getClass();
                int encoding = MimeTypes.getEncoding(str, format.codecs);
                int audioTrackChannelConfig2 = Util.getAudioTrackChannelConfig(i10);
                audioProcessingPipeline = audioProcessingPipeline4;
                z2 = formatOffloadSupport.isGaplessSupported;
                i2 = encoding;
                i = -1;
                i3 = 1;
                z = true;
                intValue = audioTrackChannelConfig2;
            }
            i4 = i9;
            i5 = i;
        }
        if (i2 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i3 + ") for: " + format, format);
        }
        if (intValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i3 + ") for: " + format, format);
        }
        boolean equals2 = "audio/vnd.dts.hd;profile=lbr".equals(str);
        int i14 = format.bitrate;
        if (equals2 && i14 == -1) {
            i14 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i4, intValue, i2);
        Log.checkState(minBufferSize != -2);
        int i15 = i5 != -1 ? i5 : 1;
        double d = z ? 8.0d : 1.0d;
        this.audioTrackBufferSizeProvider.getClass();
        if (i3 != 0) {
            if (i3 == 1) {
                z3 = z;
                z4 = z2;
                constrainValue = DurationKt.checkedCast((50000000 * DefaultAudioTrackProvider.getMaximumEncodedRateBytesPerSecond(i2)) / 1000000);
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException();
                }
                int i16 = i2 == 5 ? 500000 : i2 == 8 ? 1000000 : 250000;
                if (i14 != -1) {
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    roundingMode.getClass();
                    maximumEncodedRateBytesPerSecond = i14 / 8;
                    int i17 = i14 - (8 * maximumEncodedRateBytesPerSecond);
                    if (i17 != 0) {
                        int i18 = ((i14 ^ 8) >> 31) | 1;
                        switch (IntMath$1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
                            case 1:
                                if (i17 != 0) {
                                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                                }
                                break;
                            case 2:
                                break;
                            case 3:
                                break;
                            case 4:
                                maximumEncodedRateBytesPerSecond += i18;
                                break;
                            case OffsetKt.Right /* 5 */:
                                break;
                            case OffsetKt.End /* 6 */:
                            case 7:
                            case 8:
                                int abs = Math.abs(i17);
                                int abs2 = abs - (Math.abs(8) - abs);
                                if (abs2 == 0) {
                                    if (roundingMode != RoundingMode.HALF_UP) {
                                        break;
                                    }
                                    maximumEncodedRateBytesPerSecond += i18;
                                    break;
                                }
                                break;
                            default:
                                throw new AssertionError();
                        }
                    }
                } else {
                    maximumEncodedRateBytesPerSecond = DefaultAudioTrackProvider.getMaximumEncodedRateBytesPerSecond(i2);
                }
                int i19 = maximumEncodedRateBytesPerSecond;
                z3 = z;
                z4 = z2;
                constrainValue = DurationKt.checkedCast((i16 * i19) / 1000000);
            }
            i7 = i4;
            i8 = intValue;
            i6 = i2;
            audioProcessingPipeline2 = audioProcessingPipeline;
        } else {
            z3 = z;
            z4 = z2;
            long j = i4;
            i6 = i2;
            audioProcessingPipeline2 = audioProcessingPipeline;
            long j2 = i15;
            i7 = i4;
            i8 = intValue;
            constrainValue = Util.constrainValue(minBufferSize * 4, DurationKt.checkedCast(((250000 * j) * j2) / 1000000), DurationKt.checkedCast(((750000 * j) * j2) / 1000000));
        }
        int max = (((Math.max(minBufferSize, (int) (constrainValue * d)) + i15) - 1) / i15) * i15;
        this.offloadDisabledUntilNextConfiguration = false;
        Configuration configuration = new Configuration(format, i, i3, i5, i7, i8, i6, max, audioProcessingPipeline2, z3, z4, this.tunneling);
        if (isAudioTrackInitialized()) {
            this.pendingConfiguration = configuration;
        } else {
            this.configuration = configuration;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void disableTunneling() {
        if (this.tunneling) {
            this.tunneling = false;
            flush();
        }
    }

    public final void drainOutputBuffer(long j) {
        int write;
        DrawResult drawResult;
        ExoPlayerImplInternal.AnonymousClass1 anonymousClass1;
        boolean z;
        if (this.outputBuffer == null) {
            return;
        }
        FLACTagWriter$Parsed fLACTagWriter$Parsed = this.writeExceptionPendingExceptionHolder;
        if (((Exception) fLACTagWriter$Parsed.blocks) != null) {
            synchronized (releaseExecutorLock) {
                z = pendingReleaseCount > 0;
            }
            if (z || SystemClock.elapsedRealtime() < fLACTagWriter$Parsed.fileLength) {
                return;
            }
        }
        int remaining = this.outputBuffer.remaining();
        if (this.tunneling) {
            Log.checkState(j != -9223372036854775807L);
            if (j == Long.MIN_VALUE) {
                j = this.lastTunnelingAvSyncPresentationTimeUs;
            } else {
                this.lastTunnelingAvSyncPresentationTimeUs = j;
            }
            AudioTrack audioTrack = this.audioTrack;
            ByteBuffer byteBuffer = this.outputBuffer;
            if (Util.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining, 1, 1000 * j);
            } else {
                if (this.avSyncHeader == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.avSyncHeader = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.avSyncHeader.putInt(1431633921);
                }
                if (this.bytesUntilNextAvSync == 0) {
                    this.avSyncHeader.putInt(4, remaining);
                    this.avSyncHeader.putLong(8, j * 1000);
                    this.avSyncHeader.position(0);
                    this.bytesUntilNextAvSync = remaining;
                }
                int remaining2 = this.avSyncHeader.remaining();
                if (remaining2 > 0) {
                    int write2 = audioTrack.write(this.avSyncHeader, remaining2, 1);
                    if (write2 < 0) {
                        this.bytesUntilNextAvSync = 0;
                        write = write2;
                    } else if (write2 < remaining2) {
                        write = 0;
                    }
                }
                write = audioTrack.write(byteBuffer, remaining, 1);
                if (write < 0) {
                    this.bytesUntilNextAvSync = 0;
                } else {
                    this.bytesUntilNextAvSync -= write;
                }
            }
        } else {
            write = this.audioTrack.write(this.outputBuffer, remaining, 1);
        }
        this.lastFeedElapsedRealtimeMs = SystemClock.elapsedRealtime();
        if (write < 0) {
            if ((Util.SDK_INT >= 24 && write == -6) || write == -32) {
                if (getWrittenFrames() <= 0) {
                    if (isOffloadedPlayback(this.audioTrack)) {
                        if (this.configuration.outputMode == 1) {
                            this.offloadDisabledUntilNextConfiguration = true;
                        }
                    }
                }
                r2 = true;
            }
            AudioSink.WriteException writeException = new AudioSink.WriteException(write, this.configuration.inputFormat, r2);
            DrawResult drawResult2 = this.listener;
            if (drawResult2 != null) {
                drawResult2.onAudioSinkError(writeException);
            }
            if (writeException.isRecoverable) {
                this.audioCapabilities = AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES;
                throw writeException;
            }
            fLACTagWriter$Parsed.throwExceptionIfDeadlineIsReached(writeException);
            return;
        }
        fLACTagWriter$Parsed.blocks = null;
        fLACTagWriter$Parsed.audioStart = -9223372036854775807L;
        fLACTagWriter$Parsed.fileLength = -9223372036854775807L;
        if (isOffloadedPlayback(this.audioTrack)) {
            if (this.writtenEncodedFrames > 0) {
                this.isWaitingForOffloadEndOfStreamHandled = false;
            }
            if (this.playing && (drawResult = this.listener) != null && write < remaining && !this.isWaitingForOffloadEndOfStreamHandled && (anonymousClass1 = ((MediaCodecAudioRenderer) drawResult.block).wakeupListener) != null) {
                ExoPlayerImplInternal.this.requestForRendererSleep = true;
            }
        }
        int i = this.configuration.outputMode;
        if (i == 0) {
            this.writtenPcmBytes += write;
        }
        if (write == remaining) {
            if (i != 0) {
                Log.checkState(this.outputBuffer == this.inputBuffer);
                this.writtenEncodedFrames = (this.framesPerEncodedSample * this.inputBufferAccessUnitCount) + this.writtenEncodedFrames;
            }
            this.outputBuffer = null;
        }
    }

    public final boolean drainToEndOfStream() {
        if (!this.audioProcessingPipeline.isOperational()) {
            drainOutputBuffer(Long.MIN_VALUE);
            return this.outputBuffer == null;
        }
        AudioProcessingPipeline audioProcessingPipeline = this.audioProcessingPipeline;
        if (audioProcessingPipeline.isOperational() && !audioProcessingPipeline.inputEnded) {
            audioProcessingPipeline.inputEnded = true;
            ((AudioProcessor) audioProcessingPipeline.activeAudioProcessors.get(0)).queueEndOfStream();
        }
        processBuffers(Long.MIN_VALUE);
        if (!this.audioProcessingPipeline.isEnded()) {
            return false;
        }
        ByteBuffer byteBuffer = this.outputBuffer;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void enableTunnelingV21() {
        Log.checkState(this.externalAudioSessionIdProvided);
        if (this.tunneling) {
            return;
        }
        this.tunneling = true;
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void flush() {
        ImageLoader$Builder imageLoader$Builder;
        if (isAudioTrackInitialized()) {
            this.submittedPcmBytes = 0L;
            this.submittedEncodedFrames = 0L;
            this.writtenPcmBytes = 0L;
            this.writtenEncodedFrames = 0L;
            this.isWaitingForOffloadEndOfStreamHandled = false;
            this.framesPerEncodedSample = 0;
            this.mediaPositionParameters = new MediaPositionParameters(this.playbackParameters, 0L, 0L);
            this.startMediaTimeUs = 0L;
            this.afterDrainParameters = null;
            this.mediaPositionParametersCheckpoints.clear();
            this.inputBuffer = null;
            this.inputBufferAccessUnitCount = 0;
            this.outputBuffer = null;
            this.stoppedAudioTrack = false;
            this.handledEndOfStream = false;
            this.handledOffloadOnPresentationEnded = false;
            this.avSyncHeader = null;
            this.bytesUntilNextAvSync = 0;
            this.trimmingAudioProcessor.trimmedFrameCount = 0L;
            AudioProcessingPipeline audioProcessingPipeline = this.configuration.audioProcessingPipeline;
            this.audioProcessingPipeline = audioProcessingPipeline;
            audioProcessingPipeline.flush();
            AudioTrack audioTrack = this.audioTrackPositionTracker.audioTrack;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.audioTrack.pause();
            }
            if (isOffloadedPlayback(this.audioTrack)) {
                ImageLoader$Builder imageLoader$Builder2 = this.offloadStreamEventCallbackV29;
                imageLoader$Builder2.getClass();
                this.audioTrack.unregisterStreamEventCallback((DefaultAudioSink$StreamEventCallbackV29$1) imageLoader$Builder2.defaults);
                ((Handler) imageLoader$Builder2.applicationContext).removeCallbacksAndMessages(null);
            }
            Ac4Util$Ac4Presentation buildAudioTrackConfig = this.configuration.buildAudioTrackConfig();
            Configuration configuration = this.pendingConfiguration;
            if (configuration != null) {
                this.configuration = configuration;
                this.pendingConfiguration = null;
            }
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            audioTrackPositionTracker.resetSyncParams();
            audioTrackPositionTracker.audioTrack = null;
            audioTrackPositionTracker.audioTimestampPoller = null;
            if (Util.SDK_INT >= 24 && (imageLoader$Builder = this.onRoutingChangedListener) != null) {
                DefaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0 defaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0 = (DefaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0) imageLoader$Builder.options;
                defaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0.getClass();
                ((AudioTrack) imageLoader$Builder.applicationContext).removeOnRoutingChangedListener(defaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0);
                imageLoader$Builder.options = null;
                this.onRoutingChangedListener = null;
            }
            AudioTrack audioTrack2 = this.audioTrack;
            DrawResult drawResult = this.listener;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (releaseExecutorLock) {
                try {
                    if (releaseExecutor == null) {
                        releaseExecutor = Executors.newSingleThreadScheduledExecutor(new Util$$ExternalSyntheticLambda5(0));
                    }
                    pendingReleaseCount++;
                    releaseExecutor.schedule(new MediaSessionStub$$ExternalSyntheticLambda3(audioTrack2, drawResult, handler, buildAudioTrackConfig, 1), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.audioTrack = null;
        }
        FLACTagWriter$Parsed fLACTagWriter$Parsed = this.writeExceptionPendingExceptionHolder;
        fLACTagWriter$Parsed.blocks = null;
        fLACTagWriter$Parsed.audioStart = -9223372036854775807L;
        fLACTagWriter$Parsed.fileLength = -9223372036854775807L;
        FLACTagWriter$Parsed fLACTagWriter$Parsed2 = this.initializationExceptionPendingExceptionHolder;
        fLACTagWriter$Parsed2.blocks = null;
        fLACTagWriter$Parsed2.audioStart = -9223372036854775807L;
        fLACTagWriter$Parsed2.fileLength = -9223372036854775807L;
        this.skippedOutputFrameCountAtLastPosition = 0L;
        this.accumulatedSkippedSilenceDurationUs = 0L;
        Handler handler2 = this.reportSkippedSilenceHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final long getCurrentPositionUs(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        long j2;
        if (!isAudioTrackInitialized() || this.startMediaTimeUsNeedsInit) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.audioTrackPositionTracker.getCurrentPositionUs(z), Util.sampleCountToDurationUs(getWrittenFrames(), this.configuration.outputSampleRate));
        while (true) {
            arrayDeque = this.mediaPositionParametersCheckpoints;
            if (arrayDeque.isEmpty() || min < ((MediaPositionParameters) arrayDeque.getFirst()).audioTrackPositionUs) {
                break;
            }
            this.mediaPositionParameters = (MediaPositionParameters) arrayDeque.remove();
        }
        MediaPositionParameters mediaPositionParameters = this.mediaPositionParameters;
        long j3 = min - mediaPositionParameters.audioTrackPositionUs;
        long mediaDurationForPlayoutDuration = Util.getMediaDurationForPlayoutDuration(mediaPositionParameters.playbackParameters.speed, j3);
        boolean isEmpty = arrayDeque.isEmpty();
        ImageLoader$Builder imageLoader$Builder = this.audioProcessorChain;
        if (isEmpty) {
            SonicAudioProcessor sonicAudioProcessor = (SonicAudioProcessor) imageLoader$Builder.options;
            if (sonicAudioProcessor.isActive()) {
                if (sonicAudioProcessor.outputBytes >= 1024) {
                    long j4 = sonicAudioProcessor.inputBytes;
                    sonicAudioProcessor.sonic.getClass();
                    long j5 = j4 - ((r7.inputFrameCount * r7.channelCount) * 2);
                    int i = sonicAudioProcessor.outputAudioFormat.sampleRate;
                    int i2 = sonicAudioProcessor.inputAudioFormat.sampleRate;
                    j2 = i == i2 ? Util.scaleLargeValue(j3, j5, sonicAudioProcessor.outputBytes, RoundingMode.DOWN) : Util.scaleLargeValue(j3, j5 * i, sonicAudioProcessor.outputBytes * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (sonicAudioProcessor.speed * j3);
                }
                j3 = j2;
            }
            MediaPositionParameters mediaPositionParameters2 = this.mediaPositionParameters;
            j = mediaPositionParameters2.mediaTimeUs + j3;
            mediaPositionParameters2.mediaPositionDriftUs = j3 - mediaDurationForPlayoutDuration;
        } else {
            MediaPositionParameters mediaPositionParameters3 = this.mediaPositionParameters;
            j = mediaPositionParameters3.mediaTimeUs + mediaDurationForPlayoutDuration + mediaPositionParameters3.mediaPositionDriftUs;
        }
        long j6 = ((SilenceSkippingAudioProcessor) imageLoader$Builder.defaults).skippedFrames;
        long sampleCountToDurationUs = Util.sampleCountToDurationUs(j6, this.configuration.outputSampleRate) + j;
        long j7 = this.skippedOutputFrameCountAtLastPosition;
        if (j6 > j7) {
            long sampleCountToDurationUs2 = Util.sampleCountToDurationUs(j6 - j7, this.configuration.outputSampleRate);
            this.skippedOutputFrameCountAtLastPosition = j6;
            this.accumulatedSkippedSilenceDurationUs += sampleCountToDurationUs2;
            if (this.reportSkippedSilenceHandler == null) {
                this.reportSkippedSilenceHandler = new Handler(Looper.myLooper());
            }
            this.reportSkippedSilenceHandler.removeCallbacksAndMessages(null);
            this.reportSkippedSilenceHandler.postDelayed(new ComponentDialog$$ExternalSyntheticLambda1(11, this), 100L);
        }
        return sampleCountToDurationUs;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final AudioOffloadSupport getFormatOffloadSupport(Format format) {
        int i;
        boolean booleanValue;
        int playbackOffloadSupport;
        if (this.offloadDisabledUntilNextConfiguration) {
            return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
        AudioAttributes audioAttributes = this.audioAttributes;
        LoaderManagerImpl loaderManagerImpl = this.audioOffloadSupportProvider;
        loaderManagerImpl.getClass();
        format.getClass();
        audioAttributes.getClass();
        int i2 = Util.SDK_INT;
        if (i2 < 29 || (i = format.sampleRate) == -1) {
            return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
        Boolean bool = (Boolean) loaderManagerImpl.mLoaderViewModel;
        boolean z = false;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            Context context = (Context) loaderManagerImpl.mLifecycleOwner;
            if (context != null) {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager != null) {
                    String parameters = audioManager.getParameters("offloadVariableRateSupported");
                    loaderManagerImpl.mLoaderViewModel = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                } else {
                    loaderManagerImpl.mLoaderViewModel = Boolean.FALSE;
                }
            } else {
                loaderManagerImpl.mLoaderViewModel = Boolean.FALSE;
            }
            booleanValue = ((Boolean) loaderManagerImpl.mLoaderViewModel).booleanValue();
        }
        String str = format.sampleMimeType;
        str.getClass();
        int encoding = MimeTypes.getEncoding(str, format.codecs);
        if (encoding == 0 || i2 < Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(encoding)) {
            return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
        int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(format.channelCount);
        if (audioTrackChannelConfig == 0) {
            return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
        try {
            AudioFormat audioFormat = Util.getAudioFormat(i, audioTrackChannelConfig, encoding);
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, (android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder)) {
                    return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
                }
                BoxParser.StriData striData = new BoxParser.StriData();
                striData.hasLeftEyeView = true;
                striData.eyeViewsReversed = booleanValue;
                return striData.build();
            }
            playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, (android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder);
            if (playbackOffloadSupport == 0) {
                return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
            }
            BoxParser.StriData striData2 = new BoxParser.StriData();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                z = true;
            }
            striData2.hasLeftEyeView = true;
            striData2.hasRightEyeView = z;
            striData2.eyeViewsReversed = booleanValue;
            return striData2.build();
        } catch (IllegalArgumentException unused) {
            return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final int getFormatSupport(Format format) {
        maybeStartAudioCapabilitiesReceiver();
        if (!"audio/raw".equals(format.sampleMimeType)) {
            return this.audioCapabilities.getEncodingAndChannelConfigForPassthrough(this.audioAttributes, format) != null ? 2 : 0;
        }
        int i = format.pcmEncoding;
        if (Util.isEncodingLinearPcm(i)) {
            return i != 2 ? 1 : 2;
        }
        ErrorCode$EnumUnboxingLocalUtility.m(i, "Invalid PCM encoding: ", "DefaultAudioSink");
        return 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    public final long getSubmittedFrames() {
        return this.configuration.outputMode == 0 ? this.submittedPcmBytes / r0.inputPcmFrameSize : this.submittedEncodedFrames;
    }

    public final long getWrittenFrames() {
        Configuration configuration = this.configuration;
        if (configuration.outputMode != 0) {
            return this.writtenEncodedFrames;
        }
        long j = this.writtenPcmBytes;
        long j2 = configuration.outputPcmFrameSize;
        int i = Util.SDK_INT;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010d, code lost:
    
        if (r10.getPlaybackHeadPosition() == 0) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0277  */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleBuffer(ByteBuffer byteBuffer, long j, int i) {
        int i2;
        int packetDurationUs;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper;
        ByteBuffer byteBuffer2 = this.inputBuffer;
        Log.checkArgument(byteBuffer2 == null || byteBuffer == byteBuffer2);
        Configuration configuration = this.pendingConfiguration;
        AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
        if (configuration != null) {
            if (!drainToEndOfStream()) {
                return false;
            }
            Configuration configuration2 = this.pendingConfiguration;
            Configuration configuration3 = this.configuration;
            configuration2.getClass();
            if (configuration3.outputMode == configuration2.outputMode && configuration3.outputEncoding == configuration2.outputEncoding && configuration3.outputSampleRate == configuration2.outputSampleRate && configuration3.outputChannelConfig == configuration2.outputChannelConfig && configuration3.outputPcmFrameSize == configuration2.outputPcmFrameSize && configuration3.enableAudioTrackPlaybackParams == configuration2.enableAudioTrackPlaybackParams && configuration3.enableOffloadGapless == configuration2.enableOffloadGapless) {
                this.configuration = this.pendingConfiguration;
                this.pendingConfiguration = null;
                AudioTrack audioTrack = this.audioTrack;
                if (audioTrack != null && isOffloadedPlayback(audioTrack) && this.configuration.enableOffloadGapless) {
                    if (this.audioTrack.getPlayState() == 3) {
                        this.audioTrack.setOffloadEndOfStream();
                        audioTrackPositionTracker.expectRawPlaybackHeadReset = true;
                        AudioTimestampPoller audioTimestampPoller = audioTrackPositionTracker.audioTimestampPoller;
                        if (audioTimestampPoller != null && (audioTimestampWrapper = audioTimestampPoller.audioTimestamp) != null) {
                            audioTimestampWrapper.expectTimestampFramePositionReset = true;
                        }
                    }
                    AudioTrack audioTrack2 = this.audioTrack;
                    Format format = this.configuration.inputFormat;
                    audioTrack2.setOffloadDelayPadding(format.encoderDelay, format.encoderPadding);
                    this.isWaitingForOffloadEndOfStreamHandled = true;
                }
            } else {
                playPendingData();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            applyAudioProcessorPlaybackParametersAndSkipSilence(j);
        }
        boolean isAudioTrackInitialized = isAudioTrackInitialized();
        FLACTagWriter$Parsed fLACTagWriter$Parsed = this.initializationExceptionPendingExceptionHolder;
        if (!isAudioTrackInitialized) {
            try {
                if (!initializeAudioTrack()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e) {
                if (e.isRecoverable) {
                    throw e;
                }
                fLACTagWriter$Parsed.throwExceptionIfDeadlineIsReached(e);
                return false;
            }
        }
        fLACTagWriter$Parsed.blocks = null;
        fLACTagWriter$Parsed.audioStart = -9223372036854775807L;
        fLACTagWriter$Parsed.fileLength = -9223372036854775807L;
        if (this.startMediaTimeUsNeedsInit) {
            this.startMediaTimeUs = Math.max(0L, j);
            this.startMediaTimeUsNeedsSync = false;
            this.startMediaTimeUsNeedsInit = false;
            if (useAudioTrackPlaybackParams()) {
                setAudioTrackPlaybackParametersV23();
            }
            applyAudioProcessorPlaybackParametersAndSkipSilence(j);
            if (this.playing) {
                play();
            }
        }
        long writtenFrames = getWrittenFrames();
        AudioTrack audioTrack3 = audioTrackPositionTracker.audioTrack;
        audioTrack3.getClass();
        int playState = audioTrack3.getPlayState();
        if (audioTrackPositionTracker.needsPassthroughWorkarounds) {
            if (playState == 2) {
                audioTrackPositionTracker.hasData = false;
            } else if (playState == 1) {
            }
            return false;
        }
        boolean z = audioTrackPositionTracker.hasData;
        boolean hasPendingData = audioTrackPositionTracker.hasPendingData(writtenFrames);
        audioTrackPositionTracker.hasData = hasPendingData;
        if (z && !hasPendingData && playState != 1) {
            int i9 = audioTrackPositionTracker.bufferSize;
            long usToMs = Util.usToMs(audioTrackPositionTracker.bufferSizeUs);
            DefaultAudioSink defaultAudioSink = (DefaultAudioSink) audioTrackPositionTracker.listener.impl;
            if (defaultAudioSink.listener != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - defaultAudioSink.lastFeedElapsedRealtimeMs;
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = ((MediaCodecAudioRenderer) defaultAudioSink.listener.block).eventDispatcher;
                Handler handler = audioRendererEventListener$EventDispatcher.handler;
                if (handler != null) {
                    handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, i9, usToMs, elapsedRealtime));
                }
            }
        }
        if (this.inputBuffer == null) {
            Log.checkArgument(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            Configuration configuration4 = this.configuration;
            if (configuration4.outputMode != 0 && this.framesPerEncodedSample == 0) {
                int i10 = configuration4.outputEncoding;
                if (i10 != 20) {
                    packetDurationUs = 1024;
                    if (i10 != 30) {
                        switch (i10) {
                            case OffsetKt.Right /* 5 */:
                            case OffsetKt.End /* 6 */:
                                i5 = ((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10 ? AacUtil.BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256 : 1536;
                                packetDurationUs = i5;
                                break;
                            case 7:
                            case 8:
                                break;
                            case OffsetKt.Start /* 9 */:
                                int i11 = byteBuffer.getInt(byteBuffer.position());
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    i11 = Integer.reverseBytes(i11);
                                }
                                if ((i11 & (-2097152)) == -2097152 && (i6 = (i11 >>> 19) & 3) != 1 && (i7 = (i11 >>> 17) & 3) != 0) {
                                    int i12 = (i11 >>> 12) & 15;
                                    int i13 = (i11 >>> 10) & 3;
                                    if (i12 != 0 && i12 != 15 && i13 != 3) {
                                        int i14 = 1152;
                                        if (i7 != 1) {
                                            if (i7 != 2) {
                                                if (i7 != 3) {
                                                    throw new IllegalArgumentException();
                                                }
                                                i14 = 384;
                                            }
                                        } else if (i6 != 3) {
                                            i14 = 576;
                                        }
                                        packetDurationUs = i14;
                                        if (packetDurationUs == -1) {
                                            throw new IllegalArgumentException();
                                        }
                                    }
                                }
                                packetDurationUs = -1;
                                if (packetDurationUs == -1) {
                                }
                                break;
                            case OffsetKt.Left /* 10 */:
                                break;
                            case 11:
                            case 12:
                                packetDurationUs = 2048;
                                break;
                            default:
                                switch (i10) {
                                    case 14:
                                        int position = byteBuffer.position();
                                        int limit = byteBuffer.limit() - 10;
                                        int i15 = position;
                                        while (true) {
                                            if (i15 <= limit) {
                                                int i16 = byteBuffer.getInt(i15 + 4);
                                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                    i16 = Integer.reverseBytes(i16);
                                                }
                                                if ((i16 & (-2)) == -126718022) {
                                                    i8 = i15 - position;
                                                } else {
                                                    i15++;
                                                }
                                            } else {
                                                i8 = -1;
                                            }
                                        }
                                        if (i8 == -1) {
                                            packetDurationUs = 0;
                                            break;
                                        } else {
                                            i5 = (40 << ((byteBuffer.get((byteBuffer.position() + i8) + ((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                                            packetDurationUs = i5;
                                            break;
                                        }
                                    case OffsetKt.Horizontal /* 15 */:
                                        packetDurationUs = 512;
                                        break;
                                    case 16:
                                        break;
                                    case 17:
                                        byte[] bArr = new byte[16];
                                        int position2 = byteBuffer.position();
                                        byteBuffer.get(bArr);
                                        byteBuffer.position(position2);
                                        packetDurationUs = AacUtil.parseAc4SyncframeInfo(new VorbisBitArray(16, bArr)).sampleCount;
                                        break;
                                    case 18:
                                        break;
                                    default:
                                        throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m("Unexpected audio encoding: ", i10));
                                }
                        }
                    }
                    if (byteBuffer.getInt(0) != -233094848 && byteBuffer.getInt(0) != -398277519) {
                        if (byteBuffer.getInt(0) == 622876772) {
                            packetDurationUs = 4096;
                        } else {
                            int position3 = byteBuffer.position();
                            byte b3 = byteBuffer.get(position3);
                            if (b3 != -2) {
                                if (b3 == -1) {
                                    i3 = (byteBuffer.get(position3 + 4) & 7) << 4;
                                    b2 = byteBuffer.get(position3 + 7);
                                } else if (b3 != 31) {
                                    i3 = (byteBuffer.get(position3 + 4) & 1) << 6;
                                    b = byteBuffer.get(position3 + 5);
                                } else {
                                    i3 = (byteBuffer.get(position3 + 5) & 7) << 4;
                                    b2 = byteBuffer.get(position3 + 6);
                                }
                                i4 = b2 & 60;
                                packetDurationUs = (((i4 >> 2) | i3) + 1) * 32;
                            } else {
                                i3 = (byteBuffer.get(position3 + 5) & 1) << 6;
                                b = byteBuffer.get(position3 + 4);
                            }
                            i4 = b & 252;
                            packetDurationUs = (((i4 >> 2) | i3) + 1) * 32;
                        }
                    }
                } else {
                    if ((byteBuffer.get(5) & 2) == 0) {
                        i2 = 0;
                    } else {
                        byte b4 = byteBuffer.get(26);
                        int i17 = 28;
                        int i18 = 28;
                        for (int i19 = 0; i19 < b4; i19++) {
                            i18 += byteBuffer.get(i19 + 27);
                        }
                        byte b5 = byteBuffer.get(i18 + 26);
                        for (int i20 = 0; i20 < b5; i20++) {
                            i17 += byteBuffer.get(i18 + 27 + i20);
                        }
                        i2 = i18 + i17;
                    }
                    int i21 = byteBuffer.get(i2 + 26) + 27 + i2;
                    packetDurationUs = (int) ((AacUtil.getPacketDurationUs(byteBuffer.get(i21), byteBuffer.limit() - i21 > 1 ? byteBuffer.get(i21 + 1) : (byte) 0) * 48000) / 1000000);
                }
                this.framesPerEncodedSample = packetDurationUs;
                if (packetDurationUs == 0) {
                    return true;
                }
            }
            if (this.afterDrainParameters != null) {
                if (!drainToEndOfStream()) {
                    return false;
                }
                applyAudioProcessorPlaybackParametersAndSkipSilence(j);
                this.afterDrainParameters = null;
            }
            long sampleCountToDurationUs = Util.sampleCountToDurationUs(getSubmittedFrames() - this.trimmingAudioProcessor.trimmedFrameCount, this.configuration.inputFormat.sampleRate) + this.startMediaTimeUs;
            if (!this.startMediaTimeUsNeedsSync && Math.abs(sampleCountToDurationUs - j) > 200000) {
                DrawResult drawResult = this.listener;
                if (drawResult != null) {
                    drawResult.onAudioSinkError(new GoogleAuthException("Unexpected audio track timestamp discontinuity: expected " + sampleCountToDurationUs + ", got " + j));
                }
                this.startMediaTimeUsNeedsSync = true;
            }
            if (this.startMediaTimeUsNeedsSync) {
                if (!drainToEndOfStream()) {
                    return false;
                }
                long j2 = j - sampleCountToDurationUs;
                this.startMediaTimeUs += j2;
                this.startMediaTimeUsNeedsSync = false;
                applyAudioProcessorPlaybackParametersAndSkipSilence(j);
                DrawResult drawResult2 = this.listener;
                if (drawResult2 != null && j2 != 0) {
                    ((MediaCodecAudioRenderer) drawResult2.block).allowPositionDiscontinuity = true;
                }
            }
            if (this.configuration.outputMode == 0) {
                this.submittedPcmBytes += byteBuffer.remaining();
            } else {
                this.submittedEncodedFrames = (this.framesPerEncodedSample * i) + this.submittedEncodedFrames;
            }
            this.inputBuffer = byteBuffer;
            this.inputBufferAccessUnitCount = i;
        }
        processBuffers(j);
        if (!this.inputBuffer.hasRemaining()) {
            this.inputBuffer = null;
            this.inputBufferAccessUnitCount = 0;
            return true;
        }
        long writtenFrames2 = getWrittenFrames();
        if (audioTrackPositionTracker.forceResetWorkaroundTimeMs == -9223372036854775807L || writtenFrames2 <= 0) {
            return false;
        }
        audioTrackPositionTracker.clock.getClass();
        if (SystemClock.elapsedRealtime() - audioTrackPositionTracker.forceResetWorkaroundTimeMs < 200) {
            return false;
        }
        Log.w("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void handleDiscontinuity() {
        this.startMediaTimeUsNeedsSync = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean hasPendingData() {
        return isAudioTrackInitialized() && !(Util.SDK_INT >= 29 && this.audioTrack.isOffloadedPlayback() && this.handledOffloadOnPresentationEnded) && this.audioTrackPositionTracker.hasPendingData(getWrittenFrames());
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean initializeAudioTrack() {
        boolean z;
        boolean z2;
        AudioTrack buildAudioTrack;
        AudioCapabilitiesReceiver audioCapabilitiesReceiver;
        PlayerId playerId;
        LogSessionId logSessionId;
        boolean equals;
        FLACTagWriter$Parsed fLACTagWriter$Parsed = this.initializationExceptionPendingExceptionHolder;
        if (((Exception) fLACTagWriter$Parsed.blocks) != null) {
            synchronized (releaseExecutorLock) {
                z = pendingReleaseCount > 0;
            }
            if (z || SystemClock.elapsedRealtime() < fLACTagWriter$Parsed.fileLength) {
                z2 = true;
                if (!z2) {
                    return false;
                }
                try {
                    Configuration configuration = this.configuration;
                    configuration.getClass();
                    buildAudioTrack = buildAudioTrack(configuration);
                } catch (AudioSink.InitializationException e) {
                    Configuration configuration2 = this.configuration;
                    if (configuration2.bufferSize > 1000000) {
                        Configuration configuration3 = new Configuration(configuration2.inputFormat, configuration2.inputPcmFrameSize, configuration2.outputMode, configuration2.outputPcmFrameSize, configuration2.outputSampleRate, configuration2.outputChannelConfig, configuration2.outputEncoding, 1000000, configuration2.audioProcessingPipeline, configuration2.enableAudioTrackPlaybackParams, configuration2.enableOffloadGapless, configuration2.tunneling);
                        try {
                            buildAudioTrack = buildAudioTrack(configuration3);
                            this.configuration = configuration3;
                        } catch (AudioSink.InitializationException e2) {
                            e.addSuppressed(e2);
                            if (this.configuration.outputMode == 1) {
                            }
                        }
                    }
                    if (this.configuration.outputMode == 1) {
                        throw e;
                    }
                    this.offloadDisabledUntilNextConfiguration = true;
                    throw e;
                }
                this.audioTrack = buildAudioTrack;
                if (isOffloadedPlayback(buildAudioTrack)) {
                    AudioTrack audioTrack = this.audioTrack;
                    if (this.offloadStreamEventCallbackV29 == null) {
                        final ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
                        imageLoader$Builder.options = this;
                        imageLoader$Builder.applicationContext = new Handler(Looper.myLooper());
                        imageLoader$Builder.defaults = new AudioTrack.StreamEventCallback() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$StreamEventCallbackV29$1
                            @Override // android.media.AudioTrack.StreamEventCallback
                            public final void onDataRequest(AudioTrack audioTrack2, int i) {
                                DefaultAudioSink defaultAudioSink;
                                DrawResult drawResult;
                                ExoPlayerImplInternal.AnonymousClass1 anonymousClass1;
                                ImageLoader$Builder imageLoader$Builder2 = ImageLoader$Builder.this;
                                if (audioTrack2.equals(((DefaultAudioSink) imageLoader$Builder2.options).audioTrack) && (drawResult = (defaultAudioSink = (DefaultAudioSink) imageLoader$Builder2.options).listener) != null && defaultAudioSink.playing && (anonymousClass1 = ((MediaCodecAudioRenderer) drawResult.block).wakeupListener) != null) {
                                    anonymousClass1.onWakeup();
                                }
                            }

                            @Override // android.media.AudioTrack.StreamEventCallback
                            public final void onPresentationEnded(AudioTrack audioTrack2) {
                                ImageLoader$Builder imageLoader$Builder2 = ImageLoader$Builder.this;
                                if (audioTrack2.equals(((DefaultAudioSink) imageLoader$Builder2.options).audioTrack)) {
                                    ((DefaultAudioSink) imageLoader$Builder2.options).handledOffloadOnPresentationEnded = true;
                                }
                            }

                            @Override // android.media.AudioTrack.StreamEventCallback
                            public final void onTearDown(AudioTrack audioTrack2) {
                                DefaultAudioSink defaultAudioSink;
                                DrawResult drawResult;
                                ExoPlayerImplInternal.AnonymousClass1 anonymousClass1;
                                ImageLoader$Builder imageLoader$Builder2 = ImageLoader$Builder.this;
                                if (audioTrack2.equals(((DefaultAudioSink) imageLoader$Builder2.options).audioTrack) && (drawResult = (defaultAudioSink = (DefaultAudioSink) imageLoader$Builder2.options).listener) != null && defaultAudioSink.playing && (anonymousClass1 = ((MediaCodecAudioRenderer) drawResult.block).wakeupListener) != null) {
                                    anonymousClass1.onWakeup();
                                }
                            }
                        };
                        this.offloadStreamEventCallbackV29 = imageLoader$Builder;
                    }
                    ImageLoader$Builder imageLoader$Builder2 = this.offloadStreamEventCallbackV29;
                    Handler handler = (Handler) imageLoader$Builder2.applicationContext;
                    Objects.requireNonNull(handler);
                    audioTrack.registerStreamEventCallback(new MediaNotificationManager$$ExternalSyntheticLambda0(handler, 1), (DefaultAudioSink$StreamEventCallbackV29$1) imageLoader$Builder2.defaults);
                    Configuration configuration4 = this.configuration;
                    if (configuration4.enableOffloadGapless) {
                        AudioTrack audioTrack2 = this.audioTrack;
                        Format format = configuration4.inputFormat;
                        audioTrack2.setOffloadDelayPadding(format.encoderDelay, format.encoderPadding);
                    }
                }
                int i = Util.SDK_INT;
                if (i >= 31 && (playerId = this.playerId) != null) {
                    AudioTrack audioTrack3 = this.audioTrack;
                    PlayerId.LogSessionIdApi31 logSessionIdApi31 = playerId.logSessionIdApi31;
                    logSessionIdApi31.getClass();
                    LogSessionId logSessionId2 = logSessionIdApi31.logSessionId;
                    logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
                    equals = logSessionId2.equals(logSessionId);
                    if (!equals) {
                        audioTrack3.setLogSessionId(logSessionId2);
                    }
                }
                this.audioSessionId = this.audioTrack.getAudioSessionId();
                AudioTrack audioTrack4 = this.audioTrack;
                Configuration configuration5 = this.configuration;
                boolean z3 = configuration5.outputMode == 2;
                int i2 = configuration5.outputEncoding;
                int i3 = configuration5.outputPcmFrameSize;
                int i4 = configuration5.bufferSize;
                AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
                audioTrackPositionTracker.audioTrack = audioTrack4;
                audioTrackPositionTracker.bufferSize = i4;
                audioTrackPositionTracker.audioTimestampPoller = new AudioTimestampPoller(audioTrack4);
                audioTrackPositionTracker.outputSampleRate = audioTrack4.getSampleRate();
                audioTrackPositionTracker.needsPassthroughWorkarounds = z3 && i < 23 && (i2 == 5 || i2 == 6);
                boolean isEncodingLinearPcm = Util.isEncodingLinearPcm(i2);
                audioTrackPositionTracker.isOutputPcm = isEncodingLinearPcm;
                audioTrackPositionTracker.bufferSizeUs = isEncodingLinearPcm ? Util.sampleCountToDurationUs(i4 / i3, audioTrackPositionTracker.outputSampleRate) : -9223372036854775807L;
                audioTrackPositionTracker.rawPlaybackHeadPosition = 0L;
                audioTrackPositionTracker.rawPlaybackHeadWrapCount = 0L;
                audioTrackPositionTracker.expectRawPlaybackHeadReset = false;
                audioTrackPositionTracker.sumRawPlaybackHeadPosition = 0L;
                audioTrackPositionTracker.passthroughWorkaroundPauseOffset = 0L;
                audioTrackPositionTracker.hasData = false;
                audioTrackPositionTracker.stopTimestampUs = -9223372036854775807L;
                audioTrackPositionTracker.forceResetWorkaroundTimeMs = -9223372036854775807L;
                audioTrackPositionTracker.lastLatencySampleTimeUs = 0L;
                audioTrackPositionTracker.latencyUs = 0L;
                audioTrackPositionTracker.audioTrackPlaybackSpeed = 1.0f;
                if (isAudioTrackInitialized()) {
                    this.audioTrack.setVolume(this.volume);
                }
                this.auxEffectInfo.getClass();
                DrawResult drawResult = this.preferredDevice;
                if (drawResult != null && i >= 23) {
                    this.audioTrack.setPreferredDevice((AudioDeviceInfo) drawResult.block);
                    AudioCapabilitiesReceiver audioCapabilitiesReceiver2 = this.audioCapabilitiesReceiver;
                    if (audioCapabilitiesReceiver2 != null) {
                        audioCapabilitiesReceiver2.setRoutedDevice((AudioDeviceInfo) this.preferredDevice.block);
                    }
                }
                if (i >= 24 && (audioCapabilitiesReceiver = this.audioCapabilitiesReceiver) != null) {
                    AudioTrack audioTrack5 = this.audioTrack;
                    final ImageLoader$Builder imageLoader$Builder3 = new ImageLoader$Builder();
                    imageLoader$Builder3.applicationContext = audioTrack5;
                    imageLoader$Builder3.defaults = audioCapabilitiesReceiver;
                    imageLoader$Builder3.options = new AudioRouting.OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0
                        @Override // android.media.AudioRouting.OnRoutingChangedListener
                        public final void onRoutingChanged(AudioRouting audioRouting) {
                            ImageLoader$Builder imageLoader$Builder4 = ImageLoader$Builder.this;
                            if (((DefaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0) imageLoader$Builder4.options) == null || audioRouting.getRoutedDevice() == null) {
                                return;
                            }
                            ((AudioCapabilitiesReceiver) imageLoader$Builder4.defaults).setRoutedDevice(audioRouting.getRoutedDevice());
                        }
                    };
                    audioTrack5.addOnRoutingChangedListener((DefaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda0) imageLoader$Builder3.options, new Handler(Looper.myLooper()));
                    this.onRoutingChangedListener = imageLoader$Builder3;
                }
                this.startMediaTimeUsNeedsInit = true;
                DrawResult drawResult2 = this.listener;
                if (drawResult2 != null) {
                    Ac4Util$Ac4Presentation buildAudioTrackConfig = this.configuration.buildAudioTrackConfig();
                    AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = ((MediaCodecAudioRenderer) drawResult2.block).eventDispatcher;
                    Handler handler2 = audioRendererEventListener$EventDispatcher.handler;
                    if (handler2 != null) {
                        handler2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, buildAudioTrackConfig, 4));
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (!z2) {
        }
    }

    public final boolean isAudioTrackInitialized() {
        return this.audioTrack != null;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean isEnded() {
        return !isAudioTrackInitialized() || (this.handledEndOfStream && !hasPendingData());
    }

    public final void maybeStartAudioCapabilitiesReceiver() {
        Context context;
        AudioCapabilities capabilitiesInternal;
        AudioCapabilitiesReceiver.AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.audioCapabilitiesReceiver != null || (context = this.context) == null) {
            return;
        }
        this.playbackLooper = Looper.myLooper();
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(context, new Snapshot$Companion$$ExternalSyntheticLambda0(9, this), this.audioAttributes, this.preferredDevice);
        this.audioCapabilitiesReceiver = audioCapabilitiesReceiver;
        if (audioCapabilitiesReceiver.registered) {
            capabilitiesInternal = audioCapabilitiesReceiver.audioCapabilities;
            capabilitiesInternal.getClass();
        } else {
            audioCapabilitiesReceiver.registered = true;
            AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = audioCapabilitiesReceiver.externalSurroundSoundSettingObserver;
            if (externalSurroundSoundSettingObserver != null) {
                externalSurroundSoundSettingObserver.resolver.registerContentObserver(externalSurroundSoundSettingObserver.settingUri, false, externalSurroundSoundSettingObserver);
            }
            int i = Util.SDK_INT;
            Handler handler = audioCapabilitiesReceiver.handler;
            Context context2 = audioCapabilitiesReceiver.context;
            if (i >= 23 && (audioDeviceCallbackV23 = audioCapabilitiesReceiver.audioDeviceCallback) != null) {
                AudioManager audioManager = (AudioManager) context2.getSystemService("audio");
                audioManager.getClass();
                audioManager.registerAudioDeviceCallback(audioDeviceCallbackV23, handler);
            }
            capabilitiesInternal = AudioCapabilities.getCapabilitiesInternal(context2, context2.registerReceiver(audioCapabilitiesReceiver.hdmiAudioPlugBroadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), audioCapabilitiesReceiver.audioAttributes, audioCapabilitiesReceiver.routedDevice);
            audioCapabilitiesReceiver.audioCapabilities = capabilitiesInternal;
        }
        this.audioCapabilities = capabilitiesInternal;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void pause() {
        this.playing = false;
        if (isAudioTrackInitialized()) {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            audioTrackPositionTracker.resetSyncParams();
            if (audioTrackPositionTracker.stopTimestampUs == -9223372036854775807L) {
                AudioTimestampPoller audioTimestampPoller = audioTrackPositionTracker.audioTimestampPoller;
                audioTimestampPoller.getClass();
                audioTimestampPoller.reset();
            } else {
                audioTrackPositionTracker.stopPlaybackHeadPosition = audioTrackPositionTracker.getPlaybackHeadPosition();
                if (!isOffloadedPlayback(this.audioTrack)) {
                    return;
                }
            }
            this.audioTrack.pause();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void play() {
        this.playing = true;
        if (isAudioTrackInitialized()) {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker.stopTimestampUs != -9223372036854775807L) {
                audioTrackPositionTracker.clock.getClass();
                audioTrackPositionTracker.stopTimestampUs = Util.msToUs(SystemClock.elapsedRealtime());
            }
            AudioTimestampPoller audioTimestampPoller = audioTrackPositionTracker.audioTimestampPoller;
            audioTimestampPoller.getClass();
            audioTimestampPoller.reset();
            this.audioTrack.play();
        }
    }

    public final void playPendingData() {
        if (this.stoppedAudioTrack) {
            return;
        }
        this.stoppedAudioTrack = true;
        long writtenFrames = getWrittenFrames();
        AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
        audioTrackPositionTracker.stopPlaybackHeadPosition = audioTrackPositionTracker.getPlaybackHeadPosition();
        audioTrackPositionTracker.clock.getClass();
        audioTrackPositionTracker.stopTimestampUs = Util.msToUs(SystemClock.elapsedRealtime());
        audioTrackPositionTracker.endPlaybackHeadPosition = writtenFrames;
        if (isOffloadedPlayback(this.audioTrack)) {
            this.handledOffloadOnPresentationEnded = false;
        }
        this.audioTrack.stop();
        this.bytesUntilNextAvSync = 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void playToEndOfStream() {
        if (!this.handledEndOfStream && isAudioTrackInitialized() && drainToEndOfStream()) {
            playPendingData();
            this.handledEndOfStream = true;
        }
    }

    public final void processBuffers(long j) {
        ByteBuffer byteBuffer;
        drainOutputBuffer(j);
        if (this.outputBuffer != null) {
            return;
        }
        if (!this.audioProcessingPipeline.isOperational()) {
            ByteBuffer byteBuffer2 = this.inputBuffer;
            if (byteBuffer2 != null) {
                setOutputBuffer(byteBuffer2);
                drainOutputBuffer(j);
                return;
            }
            return;
        }
        while (!this.audioProcessingPipeline.isEnded()) {
            do {
                AudioProcessingPipeline audioProcessingPipeline = this.audioProcessingPipeline;
                if (audioProcessingPipeline.isOperational()) {
                    ByteBuffer byteBuffer3 = audioProcessingPipeline.outputBuffers[audioProcessingPipeline.getFinalOutputBufferIndex()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        audioProcessingPipeline.processData(AudioProcessor.EMPTY_BUFFER);
                        byteBuffer = audioProcessingPipeline.outputBuffers[audioProcessingPipeline.getFinalOutputBufferIndex()];
                    }
                } else {
                    byteBuffer = AudioProcessor.EMPTY_BUFFER;
                }
                if (byteBuffer.hasRemaining()) {
                    setOutputBuffer(byteBuffer);
                    drainOutputBuffer(j);
                } else {
                    ByteBuffer byteBuffer4 = this.inputBuffer;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    AudioProcessingPipeline audioProcessingPipeline2 = this.audioProcessingPipeline;
                    ByteBuffer byteBuffer5 = this.inputBuffer;
                    if (audioProcessingPipeline2.isOperational() && !audioProcessingPipeline2.inputEnded) {
                        audioProcessingPipeline2.processData(byteBuffer5);
                    }
                }
            } while (this.outputBuffer == null);
            return;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void release() {
        AudioCapabilitiesReceiver.AudioDeviceCallbackV23 audioDeviceCallbackV23;
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.audioCapabilitiesReceiver;
        if (audioCapabilitiesReceiver == null || !audioCapabilitiesReceiver.registered) {
            return;
        }
        audioCapabilitiesReceiver.audioCapabilities = null;
        int i = Util.SDK_INT;
        Context context = audioCapabilitiesReceiver.context;
        if (i >= 23 && (audioDeviceCallbackV23 = audioCapabilitiesReceiver.audioDeviceCallback) != null) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.getClass();
            audioManager.unregisterAudioDeviceCallback(audioDeviceCallbackV23);
        }
        context.unregisterReceiver(audioCapabilitiesReceiver.hdmiAudioPlugBroadcastReceiver);
        AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = audioCapabilitiesReceiver.externalSurroundSoundSettingObserver;
        if (externalSurroundSoundSettingObserver != null) {
            externalSurroundSoundSettingObserver.resolver.unregisterContentObserver(externalSurroundSoundSettingObserver);
        }
        audioCapabilitiesReceiver.registered = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void reset() {
        flush();
        ImmutableList.Itr listIterator = this.toIntPcmAvailableAudioProcessors.listIterator(0);
        while (listIterator.hasNext()) {
            ((AudioProcessor) listIterator.next()).reset();
        }
        ImmutableList.Itr listIterator2 = this.toFloatPcmAvailableAudioProcessors.listIterator(0);
        while (listIterator2.hasNext()) {
            ((AudioProcessor) listIterator2.next()).reset();
        }
        AudioProcessingPipeline audioProcessingPipeline = this.audioProcessingPipeline;
        if (audioProcessingPipeline != null) {
            int i = 0;
            while (true) {
                RegularImmutableList regularImmutableList = audioProcessingPipeline.audioProcessors;
                if (i >= regularImmutableList.size()) {
                    break;
                }
                AudioProcessor audioProcessor = (AudioProcessor) regularImmutableList.get(i);
                audioProcessor.flush();
                audioProcessor.reset();
                i++;
            }
            audioProcessingPipeline.outputBuffers = new ByteBuffer[0];
            AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.NOT_SET;
            audioProcessingPipeline.inputEnded = false;
        }
        this.playing = false;
        this.offloadDisabledUntilNextConfiguration = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setAudioAttributes(AudioAttributes audioAttributes) {
        if (this.audioAttributes.equals(audioAttributes)) {
            return;
        }
        this.audioAttributes = audioAttributes;
        if (this.tunneling) {
            return;
        }
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.audioCapabilitiesReceiver;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.audioAttributes = audioAttributes;
            audioCapabilitiesReceiver.onNewAudioCapabilities(AudioCapabilities.getCapabilitiesInternal(audioCapabilitiesReceiver.context, audioAttributes, audioCapabilitiesReceiver.routedDevice));
        }
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setAudioSessionId(int i) {
        if (this.audioSessionId != i) {
            this.audioSessionId = i;
            this.externalAudioSessionIdProvided = i != 0;
            flush();
        }
    }

    public final void setAudioTrackPlaybackParametersV23() {
        if (isAudioTrackInitialized()) {
            try {
                this.audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.playbackParameters.speed).setPitch(this.playbackParameters.pitch).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                Log.w("DefaultAudioSink", "Failed to set playback params", e);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.audioTrack.getPlaybackParams().getSpeed(), this.audioTrack.getPlaybackParams().getPitch());
            this.playbackParameters = playbackParameters;
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            audioTrackPositionTracker.audioTrackPlaybackSpeed = playbackParameters.speed;
            AudioTimestampPoller audioTimestampPoller = audioTrackPositionTracker.audioTimestampPoller;
            if (audioTimestampPoller != null) {
                audioTimestampPoller.reset();
            }
            audioTrackPositionTracker.resetSyncParams();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setAuxEffectInfo(AuxEffectInfo auxEffectInfo) {
        if (this.auxEffectInfo.equals(auxEffectInfo)) {
            return;
        }
        auxEffectInfo.getClass();
        if (this.audioTrack != null) {
            this.auxEffectInfo.getClass();
        }
        this.auxEffectInfo = auxEffectInfo;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setClock(androidx.media3.common.util.SystemClock systemClock) {
        this.audioTrackPositionTracker.clock = systemClock;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setListener(DrawResult drawResult) {
        this.listener = drawResult;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setOffloadDelayPadding(int i, int i2) {
        Configuration configuration;
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack == null || !isOffloadedPlayback(audioTrack) || (configuration = this.configuration) == null || !configuration.enableOffloadGapless) {
            return;
        }
        this.audioTrack.setOffloadDelayPadding(i, i2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setOffloadMode(int i) {
        Log.checkState(Util.SDK_INT >= 29);
        this.offloadMode = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setOutputBuffer(ByteBuffer byteBuffer) {
        ByteBuffer order;
        int i;
        byte b;
        int i2;
        int i3;
        float f;
        Log.checkState(this.outputBuffer == null);
        if (byteBuffer.hasRemaining()) {
            if (this.configuration.outputMode == 0) {
                int scaleLargeValue = (int) Util.scaleLargeValue(Util.msToUs(20L), this.configuration.outputSampleRate, 1000000L, RoundingMode.UP);
                long writtenFrames = getWrittenFrames();
                long j = scaleLargeValue;
                if (writtenFrames < j) {
                    Configuration configuration = this.configuration;
                    int i4 = configuration.outputEncoding;
                    int i5 = (int) writtenFrames;
                    order = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i5 < scaleLargeValue) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                i3 = (byteBuffer.get() & 255) << 24;
                            } else if (i4 == 4) {
                                float constrainValue = Util.constrainValue(byteBuffer.getFloat(), -1.0f, 1.0f);
                                if (constrainValue < 0.0f) {
                                    constrainValue = -constrainValue;
                                    f = -2.1474836E9f;
                                } else {
                                    f = 2.1474836E9f;
                                }
                                i3 = (int) (constrainValue * f);
                            } else if (i4 == 21) {
                                i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            } else if (i4 != 22) {
                                if (i4 == 268435456) {
                                    i = (byteBuffer.get() & 255) << 24;
                                    i2 = (byteBuffer.get() & 255) << 16;
                                } else if (i4 == 1342177280) {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i2 = (byteBuffer.get() & 255) << 8;
                                } else {
                                    if (i4 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i2 = byteBuffer.get() & 255;
                                }
                                i3 = i | i2;
                            } else {
                                i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            }
                            int i6 = (int) ((i3 * i5) / j);
                            if (i4 != 2) {
                                order.put((byte) (i6 >> 16));
                                order.put((byte) (i6 >> 24));
                            } else if (i4 == 3) {
                                order.put((byte) (i6 >> 24));
                            } else if (i4 != 4) {
                                if (i4 == 21) {
                                    order.put((byte) (i6 >> 8));
                                    order.put((byte) (i6 >> 16));
                                    order.put((byte) (i6 >> 24));
                                } else if (i4 == 22) {
                                    order.put((byte) i6);
                                    order.put((byte) (i6 >> 8));
                                    order.put((byte) (i6 >> 16));
                                    order.put((byte) (i6 >> 24));
                                } else if (i4 == 268435456) {
                                    order.put((byte) (i6 >> 24));
                                    order.put((byte) (i6 >> 16));
                                } else if (i4 == 1342177280) {
                                    order.put((byte) (i6 >> 24));
                                    order.put((byte) (i6 >> 16));
                                    order.put((byte) (i6 >> 8));
                                } else {
                                    if (i4 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    order.put((byte) (i6 >> 24));
                                    order.put((byte) (i6 >> 16));
                                    order.put((byte) (i6 >> 8));
                                    order.put((byte) i6);
                                }
                            } else if (i6 < 0) {
                                order.putFloat((-i6) / (-2.1474836E9f));
                            } else {
                                order.putFloat(i6 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != configuration.outputPcmFrameSize + position) {
                                i5++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i62 = (int) ((i3 * i5) / j);
                        if (i4 != 2) {
                        }
                        if (byteBuffer.position() != configuration.outputPcmFrameSize + position) {
                        }
                    }
                    order.put(byteBuffer);
                    order.flip();
                    this.outputBuffer = order;
                }
            }
            order = byteBuffer;
            this.outputBuffer = order;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.playbackParameters = new PlaybackParameters(Util.constrainValue(playbackParameters.speed, 0.1f, 8.0f), Util.constrainValue(playbackParameters.pitch, 0.1f, 8.0f));
        if (useAudioTrackPlaybackParams()) {
            setAudioTrackPlaybackParametersV23();
            return;
        }
        MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(playbackParameters, -9223372036854775807L, -9223372036854775807L);
        if (isAudioTrackInitialized()) {
            this.afterDrainParameters = mediaPositionParameters;
        } else {
            this.mediaPositionParameters = mediaPositionParameters;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setPlayerId(PlayerId playerId) {
        this.playerId = playerId;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.preferredDevice = audioDeviceInfo == null ? null : new DrawResult(audioDeviceInfo);
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.audioCapabilitiesReceiver;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.setRoutedDevice(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack != null) {
            DrawResult drawResult = this.preferredDevice;
            audioTrack.setPreferredDevice(drawResult != null ? (AudioDeviceInfo) drawResult.block : null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setSkipSilenceEnabled(boolean z) {
        this.skipSilenceEnabled = z;
        MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(useAudioTrackPlaybackParams() ? PlaybackParameters.DEFAULT : this.playbackParameters, -9223372036854775807L, -9223372036854775807L);
        if (isAudioTrackInitialized()) {
            this.afterDrainParameters = mediaPositionParameters;
        } else {
            this.mediaPositionParameters = mediaPositionParameters;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setVolume(float f) {
        if (this.volume != f) {
            this.volume = f;
            if (isAudioTrackInitialized()) {
                this.audioTrack.setVolume(this.volume);
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean supportsFormat(Format format) {
        return getFormatSupport(format) != 0;
    }

    public final boolean useAudioTrackPlaybackParams() {
        Configuration configuration = this.configuration;
        return configuration != null && configuration.enableAudioTrackPlaybackParams && Util.SDK_INT >= 23;
    }

    public final AudioTrack buildAudioTrack(Ac4Util$Ac4Presentation ac4Util$Ac4Presentation, AudioAttributes audioAttributes, int i, Format format) {
        try {
            AudioTrack audioTrack = this.audioTrackProvider.getAudioTrack(ac4Util$Ac4Presentation, audioAttributes, i);
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new AudioSink.InitializationException(state, ac4Util$Ac4Presentation.numOfUmxObjects, ac4Util$Ac4Presentation.topChannelPairs, ac4Util$Ac4Presentation.channelMode, format, ac4Util$Ac4Presentation.hasBackChannels, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioSink.InitializationException(0, ac4Util$Ac4Presentation.numOfUmxObjects, ac4Util$Ac4Presentation.topChannelPairs, ac4Util$Ac4Presentation.channelMode, format, ac4Util$Ac4Presentation.hasBackChannels, e);
        }
    }

    public final class Builder {
        public final Object audioCapabilities;
        public Object audioOffloadSupportProvider;
        public Object audioProcessorChain;
        public Object audioTrackBufferSizeProvider;
        public final Object audioTrackProvider;
        public boolean buildCalled;
        public final Context context;

        public Builder(Context context, VideoFrameReleaseControl videoFrameReleaseControl) {
            this.context = context.getApplicationContext();
            this.audioCapabilities = videoFrameReleaseControl;
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            this.audioTrackProvider = RegularImmutableList.EMPTY;
            this.audioOffloadSupportProvider = androidx.media3.common.util.SystemClock.DEFAULT;
        }

        public Builder(Context context) {
            this.context = context;
            this.audioCapabilities = AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES;
            this.audioTrackBufferSizeProvider = DefaultAudioTrackProvider.DEFAULT$1;
            this.audioTrackProvider = DefaultAudioTrackProvider.DEFAULT;
        }
    }
}
