package androidx.media3.exoplayer.video;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.collection.CircularIntArray;
import androidx.compose.ui.draw.DrawResult;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor$Factory;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda4;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0;
import coil.memory.RealStrongMemoryCache;
import coil.util.Contexts;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import okio.internal.EocdRecord;

/* loaded from: classes.dex */
public final class PlaybackVideoGraphWrapper {
    public static final ProfileInstallReceiver$$ExternalSyntheticLambda0 NO_OP_EXECUTOR = new ProfileInstallReceiver$$ExternalSyntheticLambda0(1);
    public final SystemClock clock;
    public final ImmutableList compositionEffects;
    public Pair currentSurfaceAndSize;
    public final RealStrongMemoryCache defaultVideoSink;
    public SystemHandlerWrapper handler;
    public final InputVideoSink inputVideoSink;
    public final CopyOnWriteArraySet listeners;
    public Format outputFormat;
    public int pendingFlushCount;
    public final ReflectivePreviewingSingleInputVideoGraphFactory previewingVideoGraphFactory;
    public int state;
    public ExoPlayerImpl.FrameMetadataListener videoFrameMetadataListener;
    public final VideoFrameReleaseControl videoFrameReleaseControl;
    public final VideoFrameRenderControl videoFrameRenderControl;

    public final class InputVideoSink {
        public final EocdRecord frameReleaseInfo;
        public boolean hasRegisteredFirstInputStream;
        public long inputBufferTimestampAdjustmentUs;
        public Format inputFormat;
        public long inputStreamOffsetUs;
        public long inputStreamStartPositionUs;
        public boolean isInputStreamChangePending;
        public long lastBufferPresentationTimeUs;
        public long lastResetPositionUs;
        public VideoSink$Listener listener;
        public Executor listenerExecutor;
        public long pendingInputStreamBufferPresentationTimeUs;
        public final ArrayList videoEffects;

        public InputVideoSink(Context context) {
            Util.isFrameDropAllowedOnSurfaceInput(context);
            this.videoEffects = new ArrayList();
            this.frameReleaseInfo = new EocdRecord();
            this.lastBufferPresentationTimeUs = -9223372036854775807L;
            this.listener = VideoSink$Listener.NO_OP;
            this.listenerExecutor = PlaybackVideoGraphWrapper.NO_OP_EXECUTOR;
        }

        public final void flush(boolean z) {
            this.hasRegisteredFirstInputStream = false;
            this.lastBufferPresentationTimeUs = -9223372036854775807L;
            PlaybackVideoGraphWrapper playbackVideoGraphWrapper = PlaybackVideoGraphWrapper.this;
            if (playbackVideoGraphWrapper.state == 1) {
                playbackVideoGraphWrapper.pendingFlushCount++;
                RealStrongMemoryCache realStrongMemoryCache = playbackVideoGraphWrapper.defaultVideoSink;
                if (z) {
                    VideoFrameReleaseControl videoFrameReleaseControl = (VideoFrameReleaseControl) realStrongMemoryCache.weakMemoryCache;
                    VideoFrameReleaseHelper videoFrameReleaseHelper = videoFrameReleaseControl.frameReleaseHelper;
                    videoFrameReleaseHelper.frameIndex = 0L;
                    videoFrameReleaseHelper.lastAdjustedFrameIndex = -1L;
                    videoFrameReleaseHelper.pendingLastAdjustedFrameIndex = -1L;
                    videoFrameReleaseControl.lastPresentationTimeUs = -9223372036854775807L;
                    videoFrameReleaseControl.initialPositionUs = -9223372036854775807L;
                    videoFrameReleaseControl.lowerFirstFrameState(1);
                    videoFrameReleaseControl.joiningDeadlineMs = -9223372036854775807L;
                }
                VideoFrameRenderControl videoFrameRenderControl = (VideoFrameRenderControl) realStrongMemoryCache.cache;
                CircularIntArray circularIntArray = videoFrameRenderControl.presentationTimestampsUs;
                circularIntArray.head = 0;
                circularIntArray.tail = 0;
                videoFrameRenderControl.lastPresentationTimeUs = -9223372036854775807L;
                TimedValueQueue timedValueQueue = videoFrameRenderControl.streamOffsets;
                if (timedValueQueue.size() > 0) {
                    Log.checkArgument(timedValueQueue.size() > 0);
                    while (timedValueQueue.size() > 1) {
                        timedValueQueue.pollFirst();
                    }
                    Object pollFirst = timedValueQueue.pollFirst();
                    pollFirst.getClass();
                    timedValueQueue.add(0L, (Long) pollFirst);
                }
                VideoSize videoSize = videoFrameRenderControl.pendingOutputVideoSize;
                TimedValueQueue timedValueQueue2 = videoFrameRenderControl.videoSizeChanges;
                if (videoSize != null) {
                    timedValueQueue2.clear();
                } else if (timedValueQueue2.size() > 0) {
                    Log.checkArgument(timedValueQueue2.size() > 0);
                    while (timedValueQueue2.size() > 1) {
                        timedValueQueue2.pollFirst();
                    }
                    Object pollFirst2 = timedValueQueue2.pollFirst();
                    pollFirst2.getClass();
                    videoFrameRenderControl.pendingOutputVideoSize = (VideoSize) pollFirst2;
                }
                SystemHandlerWrapper systemHandlerWrapper = playbackVideoGraphWrapper.handler;
                Log.checkStateNotNull(systemHandlerWrapper);
                systemHandlerWrapper.post(new ComponentDialog$$ExternalSyntheticLambda1(15, playbackVideoGraphWrapper));
            }
            this.pendingInputStreamBufferPresentationTimeUs = -9223372036854775807L;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
        
            if (r8 >= r4) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean handleInputFrame(long j, boolean z, long j2, long j3, Splitter splitter) {
            PlaybackVideoGraphWrapper playbackVideoGraphWrapper = PlaybackVideoGraphWrapper.this;
            Log.checkState(false);
            long j4 = j - this.inputBufferTimestampAdjustmentUs;
            try {
                if (playbackVideoGraphWrapper.videoFrameReleaseControl.getFrameReleaseAction(j4, j2, j3, this.inputStreamStartPositionUs, z, this.frameReleaseInfo) == 4) {
                    return false;
                }
                if (j4 < this.lastResetPositionUs && !z) {
                    ((MediaCodecVideoRenderer) splitter.strategy).skipOutputBuffer((MediaCodecAdapter) splitter.trimmer, splitter.limit);
                    return true;
                }
                render(j2, j3);
                if (this.isInputStreamChangePending) {
                    long j5 = this.pendingInputStreamBufferPresentationTimeUs;
                    if (j5 != -9223372036854775807L) {
                        if (playbackVideoGraphWrapper.pendingFlushCount == 0) {
                            long j6 = playbackVideoGraphWrapper.videoFrameRenderControl.lastPresentationTimeUs;
                            if (j6 != -9223372036854775807L) {
                            }
                        }
                        return false;
                    }
                    maybeRegisterInputStream();
                    this.isInputStreamChangePending = false;
                    this.pendingInputStreamBufferPresentationTimeUs = -9223372036854775807L;
                }
                Log.checkStateNotNull(null);
                throw null;
            } catch (ExoPlaybackException e) {
                Format format = this.inputFormat;
                Log.checkStateNotNull(format);
                throw new VideoSink$VideoSinkException(e, format);
            }
        }

        public final void initialize(Format format) {
            PlaybackVideoGraphWrapper playbackVideoGraphWrapper = PlaybackVideoGraphWrapper.this;
            Log.checkState(playbackVideoGraphWrapper.state == 0);
            ColorInfo colorInfo = format.colorInfo;
            if (colorInfo == null || !colorInfo.isDataSpaceValid()) {
                colorInfo = ColorInfo.SDR_BT709_LIMITED;
            }
            if (colorInfo.colorTransfer != 7 || Util.SDK_INT < 34) {
            }
            Looper myLooper = Looper.myLooper();
            Log.checkStateNotNull(myLooper);
            playbackVideoGraphWrapper.handler = playbackVideoGraphWrapper.clock.createHandler(myLooper, null);
            try {
                ReflectivePreviewingSingleInputVideoGraphFactory reflectivePreviewingSingleInputVideoGraphFactory = playbackVideoGraphWrapper.previewingVideoGraphFactory;
                RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
                reflectivePreviewingSingleInputVideoGraphFactory.create();
                Pair pair = playbackVideoGraphWrapper.currentSurfaceAndSize;
                if (pair == null) {
                    throw null;
                }
                int i = ((Size) pair.second).width;
                throw null;
            } catch (VideoFrameProcessingException e) {
                throw new VideoSink$VideoSinkException(e, format);
            }
        }

        public final void join(boolean z) {
            ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).join(z);
        }

        public final void maybeRegisterInputStream() {
            if (this.inputFormat == null) {
                return;
            }
            new ArrayList(this.videoEffects);
            Format format = this.inputFormat;
            format.getClass();
            Log.checkStateNotNull(null);
            ColorInfo colorInfo = format.colorInfo;
            if (colorInfo == null || !colorInfo.isDataSpaceValid()) {
                ColorInfo colorInfo2 = ColorInfo.SDR_BT709_LIMITED;
            }
            int i = format.width;
            Log.checkArgument("width must be positive, but is: " + i, i > 0);
            int i2 = format.height;
            Log.checkArgument("height must be positive, but is: " + i2, i2 > 0);
            throw null;
        }

        public final void render(long j, long j2) {
            try {
                PlaybackVideoGraphWrapper.access$1800(PlaybackVideoGraphWrapper.this, j, j2);
            } catch (ExoPlaybackException e) {
                Format format = this.inputFormat;
                if (format == null) {
                    format = new Format(new Format.Builder());
                }
                throw new VideoSink$VideoSinkException(e, format);
            }
        }

        public final void setChangeFrameRateStrategy(int i) {
            VideoFrameReleaseHelper videoFrameReleaseHelper = ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).frameReleaseHelper;
            if (videoFrameReleaseHelper.changeFrameRateStrategy == i) {
                return;
            }
            videoFrameReleaseHelper.changeFrameRateStrategy = i;
            videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(true);
        }

        public final void setOutputSurfaceInfo(Surface surface, Size size) {
            PlaybackVideoGraphWrapper playbackVideoGraphWrapper = PlaybackVideoGraphWrapper.this;
            Pair pair = playbackVideoGraphWrapper.currentSurfaceAndSize;
            if (pair != null && ((Surface) pair.first).equals(surface) && ((Size) playbackVideoGraphWrapper.currentSurfaceAndSize.second).equals(size)) {
                return;
            }
            playbackVideoGraphWrapper.currentSurfaceAndSize = Pair.create(surface, size);
            int i = size.width;
        }

        public final void setPlaybackSpeed(float f) {
            ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).setPlaybackSpeed(f);
        }

        public final void setStreamTimestampInfo(long j, long j2, long j3, long j4) {
            if (this.inputStreamOffsetUs == j2) {
                int i = (this.inputBufferTimestampAdjustmentUs > j3 ? 1 : (this.inputBufferTimestampAdjustmentUs == j3 ? 0 : -1));
            }
            this.inputStreamStartPositionUs = j;
            this.inputStreamOffsetUs = j2;
            this.inputBufferTimestampAdjustmentUs = j3;
            this.lastResetPositionUs = j4;
        }

        public final void setVideoEffects(List list) {
            ArrayList arrayList = this.videoEffects;
            if (arrayList.equals(list)) {
                return;
            }
            arrayList.clear();
            arrayList.addAll(list);
            arrayList.addAll(PlaybackVideoGraphWrapper.this.compositionEffects);
            maybeRegisterInputStream();
        }
    }

    public final class ReflectiveDefaultVideoFrameProcessorFactory implements VideoFrameProcessor$Factory {
        static {
            Contexts.memoize(new ExoPlayer$Builder$$ExternalSyntheticLambda4(3));
        }
    }

    public final class ReflectivePreviewingSingleInputVideoGraphFactory {
        public final ReflectiveDefaultVideoFrameProcessorFactory videoFrameProcessorFactory;

        public ReflectivePreviewingSingleInputVideoGraphFactory(ReflectiveDefaultVideoFrameProcessorFactory reflectiveDefaultVideoFrameProcessorFactory) {
            this.videoFrameProcessorFactory = reflectiveDefaultVideoFrameProcessorFactory;
        }

        public final void create() {
            try {
                ((ReflectivePreviewingSingleInputVideoGraphFactory) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(VideoFrameProcessor$Factory.class).newInstance(this.videoFrameProcessorFactory)).create();
            } catch (Exception e) {
                int i = VideoFrameProcessingException.$r8$clinit;
                if (!(e instanceof VideoFrameProcessingException)) {
                    throw new VideoFrameProcessingException(e);
                }
            }
        }
    }

    public PlaybackVideoGraphWrapper(DefaultAudioSink.Builder builder) {
        InputVideoSink inputVideoSink = new InputVideoSink(builder.context);
        this.inputVideoSink = inputVideoSink;
        SystemClock systemClock = (SystemClock) builder.audioOffloadSupportProvider;
        this.clock = systemClock;
        VideoFrameReleaseControl videoFrameReleaseControl = (VideoFrameReleaseControl) builder.audioCapabilities;
        this.videoFrameReleaseControl = videoFrameReleaseControl;
        videoFrameReleaseControl.clock = systemClock;
        VideoFrameRenderControl videoFrameRenderControl = new VideoFrameRenderControl(new DrawResult(this), videoFrameReleaseControl);
        this.videoFrameRenderControl = videoFrameRenderControl;
        ReflectivePreviewingSingleInputVideoGraphFactory reflectivePreviewingSingleInputVideoGraphFactory = (ReflectivePreviewingSingleInputVideoGraphFactory) builder.audioTrackBufferSizeProvider;
        Log.checkStateNotNull(reflectivePreviewingSingleInputVideoGraphFactory);
        this.previewingVideoGraphFactory = reflectivePreviewingSingleInputVideoGraphFactory;
        this.compositionEffects = (ImmutableList) builder.audioTrackProvider;
        this.defaultVideoSink = new RealStrongMemoryCache(videoFrameReleaseControl, videoFrameRenderControl);
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.listeners = copyOnWriteArraySet;
        this.state = 0;
        copyOnWriteArraySet.add(inputVideoSink);
    }

    public static void access$1800(PlaybackVideoGraphWrapper playbackVideoGraphWrapper, long j, long j2) {
        VideoFrameRenderControl videoFrameRenderControl = playbackVideoGraphWrapper.videoFrameRenderControl;
        CircularIntArray circularIntArray = videoFrameRenderControl.presentationTimestampsUs;
        int i = circularIntArray.tail;
        if (i == 0) {
            return;
        }
        if (i == 0) {
            throw new NoSuchElementException();
        }
        long j3 = ((long[]) circularIntArray.elements)[circularIntArray.head];
        Long l = (Long) videoFrameRenderControl.streamOffsets.pollFloor(j3);
        VideoFrameReleaseControl videoFrameReleaseControl = videoFrameRenderControl.videoFrameReleaseControl;
        if (l != null && l.longValue() != videoFrameRenderControl.outputStreamOffsetUs) {
            videoFrameRenderControl.outputStreamOffsetUs = l.longValue();
            videoFrameReleaseControl.lowerFirstFrameState(2);
        }
        int frameReleaseAction = videoFrameRenderControl.videoFrameReleaseControl.getFrameReleaseAction(j3, j, j2, videoFrameRenderControl.outputStreamOffsetUs, false, videoFrameRenderControl.videoFrameReleaseInfo);
        PlaybackVideoGraphWrapper playbackVideoGraphWrapper2 = (PlaybackVideoGraphWrapper) videoFrameRenderControl.frameRenderer.block;
        if (frameReleaseAction != 0 && frameReleaseAction != 1) {
            if (frameReleaseAction != 2 && frameReleaseAction != 3 && frameReleaseAction != 4) {
                if (frameReleaseAction != 5) {
                    throw new IllegalStateException(String.valueOf(frameReleaseAction));
                }
                return;
            }
            videoFrameRenderControl.lastPresentationTimeUs = j3;
            circularIntArray.remove();
            Iterator it = playbackVideoGraphWrapper2.listeners.iterator();
            while (it.hasNext()) {
                InputVideoSink inputVideoSink = (InputVideoSink) it.next();
                inputVideoSink.listenerExecutor.execute(new PlaybackVideoGraphWrapper$InputVideoSink$$ExternalSyntheticLambda0(inputVideoSink, inputVideoSink.listener, 2));
            }
            Log.checkStateNotNull(null);
            throw null;
        }
        videoFrameRenderControl.lastPresentationTimeUs = j3;
        long remove = circularIntArray.remove();
        VideoSize videoSize = (VideoSize) videoFrameRenderControl.videoSizeChanges.pollFloor(remove);
        if (videoSize != null && !videoSize.equals(VideoSize.UNKNOWN) && !videoSize.equals(videoFrameRenderControl.reportedVideoSize)) {
            videoFrameRenderControl.reportedVideoSize = videoSize;
            Format.Builder builder = new Format.Builder();
            builder.width = videoSize.width;
            builder.height = videoSize.height;
            builder.sampleMimeType = MimeTypes.normalizeMimeType("video/raw");
            playbackVideoGraphWrapper2.outputFormat = new Format(builder);
            Iterator it2 = playbackVideoGraphWrapper2.listeners.iterator();
            while (it2.hasNext()) {
                InputVideoSink inputVideoSink2 = (InputVideoSink) it2.next();
                inputVideoSink2.listenerExecutor.execute(new PlaybackVideoGraphWrapper$InputVideoSink$$ExternalSyntheticLambda0(inputVideoSink2, inputVideoSink2.listener, videoSize));
            }
        }
        boolean z = videoFrameReleaseControl.firstFrameState != 3;
        videoFrameReleaseControl.firstFrameState = 3;
        videoFrameReleaseControl.clock.getClass();
        videoFrameReleaseControl.lastReleaseRealtimeUs = Util.msToUs(android.os.SystemClock.elapsedRealtime());
        if (z && playbackVideoGraphWrapper2.currentSurfaceAndSize != null) {
            Iterator it3 = playbackVideoGraphWrapper2.listeners.iterator();
            while (it3.hasNext()) {
                InputVideoSink inputVideoSink3 = (InputVideoSink) it3.next();
                inputVideoSink3.listenerExecutor.execute(new PlaybackVideoGraphWrapper$InputVideoSink$$ExternalSyntheticLambda0(inputVideoSink3, inputVideoSink3.listener, 1));
            }
        }
        if (playbackVideoGraphWrapper2.videoFrameMetadataListener != null) {
            if (playbackVideoGraphWrapper2.outputFormat == null) {
                new Format(new Format.Builder());
            }
            ExoPlayerImpl.FrameMetadataListener frameMetadataListener = playbackVideoGraphWrapper2.videoFrameMetadataListener;
            playbackVideoGraphWrapper2.clock.getClass();
            frameMetadataListener.onVideoFrameAboutToBeRendered(remove, System.nanoTime());
        }
        Log.checkStateNotNull(null);
        throw null;
    }
}
