package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.Spatializer;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.collection.CircularIntArray;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.common.util.Util;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.PlaylistTimeline;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda1;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaSource$Factory;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector$SpatializerWrapperV32$1;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.BandwidthMeter$EventListener$EventDispatcher$HandlerAndListener;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.extractor.ts.NalUnitTargetBuffer;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda1;
import coil.disk.DiskLruCache;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.zzr;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.sonora.player.audio.SonoraRenderersFactory;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import okhttp3.ConnectionSpec;

/* loaded from: classes.dex */
public final class ExoPlayerImpl extends BasePlayer implements ExoPlayer {
    public final DefaultAnalyticsCollector analyticsCollector;
    public final Context applicationContext;
    public final Looper applicationLooper;
    public AudioAttributes audioAttributes;
    public final zzr audioBecomingNoisyManager;
    public final AudioFocusManager audioFocusManager;
    public Format audioFormat;
    public final CopyOnWriteArraySet audioOffloadListeners;
    public Player.Commands availableCommands;
    public final BandwidthMeter bandwidthMeter;
    public final SystemClock clock;
    public final ComponentListener componentListener;
    public final VorbisUtil$Mode constructorFinished;
    public CueGroup currentCueGroup;
    public final long detachSurfaceTimeoutMs;
    public final DeviceInfo deviceInfo;
    public final TrackSelectorResult emptyTrackSelectorResult;
    public final FrameMetadataListener frameMetadataListener;
    public boolean hasNotifiedFullWrongThreadWarning;
    public final ExoPlayerImplInternal internalPlayer;
    public final ListenerSet listeners;
    public int maskingWindowIndex;
    public long maskingWindowPositionMs;
    public final long maxSeekToPreviousPositionMs;
    public MediaMetadata mediaMetadata;
    public final MediaSource$Factory mediaSourceFactory;
    public final ArrayList mediaSourceHolderSnapshots;
    public Surface ownedSurface;
    public boolean pauseAtEndOfMediaItems;
    public boolean pendingDiscontinuity;
    public int pendingDiscontinuityReason;
    public int pendingOperationAcks;
    public final Timeline.Period period;
    public final Player.Commands permanentAvailableCommands;
    public PlaybackInfo playbackInfo;
    public final SystemHandlerWrapper playbackInfoUpdateHandler;
    public final ExoPlayerImpl$$ExternalSyntheticLambda21 playbackInfoUpdateListener;
    public boolean playerReleased;
    public MediaMetadata playlistMetadata;
    public final int priority;
    public final BaseRenderer[] renderers;
    public int repeatMode;
    public final long seekBackIncrementMs;
    public final long seekForwardIncrementMs;
    public boolean shuffleModeEnabled;
    public ShuffleOrder shuffleOrder;
    public boolean skipSilenceEnabled;
    public MediaMetadata staticAndDynamicMediaMetadata;
    public Size surfaceSize;
    public final boolean throwsWhenUsingWrongThread;
    public final MappingTrackSelector trackSelector;
    public final boolean useLazyPreparation;
    public Surface videoOutput;
    public final int videoScalingMode;
    public VideoSize videoSize;
    public float volume;
    public final ConnectionSpec.Builder wakeLockManager;
    public final ConnectionSpec.Builder wifiLockManager;
    public final Player wrappingPlayer;

    public final class ComponentListener implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        public ComponentListener() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.getClass();
            Surface surface = new Surface(surfaceTexture);
            exoPlayerImpl.setVideoOutputInternal(surface);
            exoPlayerImpl.ownedSurface = surface;
            exoPlayerImpl.maybeNotifySurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.setVideoOutputInternal(null);
            exoPlayerImpl.maybeNotifySurfaceSizeChanged(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            ExoPlayerImpl.this.getClass();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.getClass();
            exoPlayerImpl.maybeNotifySurfaceSizeChanged(0, 0);
        }
    }

    public final class FrameMetadataListener implements PlayerMessage.Target {
        public FrameMetadataListener cameraMotionListener;
        public FrameMetadataListener videoFrameMetadataListener;

        @Override // androidx.media3.exoplayer.PlayerMessage.Target
        public final void handleMessage(int i, Object obj) {
            if (i == 7) {
                this.videoFrameMetadataListener = (FrameMetadataListener) obj;
            } else if (i == 8) {
                this.cameraMotionListener = (FrameMetadataListener) obj;
            } else if (i == 10000 && obj != null) {
                throw new ClassCastException();
            }
        }

        public final void onCameraMotion(long j, float[] fArr) {
            FrameMetadataListener frameMetadataListener = this.cameraMotionListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.onCameraMotion(j, fArr);
            }
        }

        public final void onCameraMotionReset() {
            FrameMetadataListener frameMetadataListener = this.cameraMotionListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.onCameraMotionReset();
            }
        }

        public final void onVideoFrameAboutToBeRendered(long j, long j2) {
            FrameMetadataListener frameMetadataListener = this.videoFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.onVideoFrameAboutToBeRendered(j, j2);
            }
        }
    }

    public final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {
        public final MaskingMediaSource mediaSource;
        public Timeline timeline;
        public final Object uid;

        public MediaSourceHolderSnapshot(Object obj, MaskingMediaSource maskingMediaSource) {
            this.uid = obj;
            this.mediaSource = maskingMediaSource;
            this.timeline = maskingMediaSource.timeline;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        public final Timeline getTimeline() {
            return this.timeline;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        public final Object getUid() {
            return this.uid;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.exoplayer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExoPlayerImpl(ExoPlayer.Builder builder) {
        super(0);
        int i = 2;
        this.constructorFinished = new VorbisUtil$Mode();
        try {
            Log.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.5.1] [" + Util.DEVICE_DEBUG_INFO + "]");
            Context context = builder.context;
            Context applicationContext = context.getApplicationContext();
            this.applicationContext = applicationContext;
            SystemClock systemClock = builder.clock;
            DefaultAnalyticsCollector defaultAnalyticsCollector = new DefaultAnalyticsCollector(systemClock);
            this.analyticsCollector = defaultAnalyticsCollector;
            this.priority = builder.priority;
            this.audioAttributes = builder.audioAttributes;
            this.videoScalingMode = builder.videoScalingMode;
            this.skipSilenceEnabled = false;
            this.detachSurfaceTimeoutMs = builder.detachSurfaceTimeoutMs;
            ComponentListener componentListener = new ComponentListener();
            this.componentListener = componentListener;
            this.frameMetadataListener = new FrameMetadataListener();
            Handler handler = new Handler(builder.looper);
            BaseRenderer[] createRenderers = ((SonoraRenderersFactory) builder.renderersFactorySupplier.f$0).createRenderers(handler, componentListener, componentListener, componentListener, componentListener);
            this.renderers = createRenderers;
            Log.checkState(createRenderers.length > 0);
            MappingTrackSelector mappingTrackSelector = (MappingTrackSelector) builder.trackSelectorSupplier.get();
            this.trackSelector = mappingTrackSelector;
            this.mediaSourceFactory = (MediaSource$Factory) builder.mediaSourceFactorySupplier.get();
            BandwidthMeter bandwidthMeter = (BandwidthMeter) builder.bandwidthMeterSupplier.get();
            this.bandwidthMeter = bandwidthMeter;
            this.useLazyPreparation = builder.useLazyPreparation;
            SeekParameters seekParameters = builder.seekParameters;
            this.seekBackIncrementMs = builder.seekBackIncrementMs;
            this.seekForwardIncrementMs = builder.seekForwardIncrementMs;
            this.maxSeekToPreviousPositionMs = builder.maxSeekToPreviousPositionMs;
            this.pauseAtEndOfMediaItems = false;
            Looper looper = builder.looper;
            this.applicationLooper = looper;
            this.clock = systemClock;
            this.wrappingPlayer = this;
            this.listeners = new ListenerSet(looper, systemClock, new ExoPlayerImpl$$ExternalSyntheticLambda21(this, i));
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.audioOffloadListeners = copyOnWriteArraySet;
            this.mediaSourceHolderSnapshots = new ArrayList();
            this.shuffleOrder = new ShuffleOrder.DefaultShuffleOrder();
            TrackSelectorResult trackSelectorResult = new TrackSelectorResult(new RendererConfiguration[createRenderers.length], new ExoTrackSelection[createRenderers.length], Tracks.EMPTY, null);
            this.emptyTrackSelectorResult = trackSelectorResult;
            this.period = new Timeline.Period();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = length;
                int i4 = iArr[i2];
                Log.checkState(!false);
                sparseBooleanArray.append(i4, true);
                i2++;
                length = i3;
                iArr = iArr;
            }
            Log.checkState(!false);
            sparseBooleanArray.append(29, true);
            Log.checkState(!false);
            FlagSet flagSet = new FlagSet(sparseBooleanArray);
            this.permanentAvailableCommands = new Player.Commands(flagSet);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            int i5 = 0;
            while (i5 < flagSet.flags.size()) {
                int i6 = flagSet.get(i5);
                Log.checkState(!false);
                sparseBooleanArray2.append(i6, true);
                i5++;
                flagSet = flagSet;
            }
            Log.checkState(!false);
            sparseBooleanArray2.append(4, true);
            Log.checkState(!false);
            sparseBooleanArray2.append(10, true);
            Log.checkState(!false);
            this.availableCommands = new Player.Commands(new FlagSet(sparseBooleanArray2));
            this.playbackInfoUpdateHandler = systemClock.createHandler(looper, null);
            ExoPlayerImpl$$ExternalSyntheticLambda21 exoPlayerImpl$$ExternalSyntheticLambda21 = new ExoPlayerImpl$$ExternalSyntheticLambda21(this, 0);
            this.playbackInfoUpdateListener = exoPlayerImpl$$ExternalSyntheticLambda21;
            this.playbackInfo = PlaybackInfo.createDummy(trackSelectorResult);
            defaultAnalyticsCollector.setPlayer(this, looper);
            int i7 = Util.SDK_INT;
            String str = builder.playerName;
            this.internalPlayer = new ExoPlayerImplInternal(createRenderers, mappingTrackSelector, trackSelectorResult, new DefaultLoadControl(), bandwidthMeter, this.repeatMode, this.shuffleModeEnabled, defaultAnalyticsCollector, seekParameters, builder.livePlaybackSpeedControl, builder.releaseTimeoutMs, this.pauseAtEndOfMediaItems, looper, systemClock, exoPlayerImpl$$ExternalSyntheticLambda21, i7 < 31 ? new PlayerId(str) : IntSizeKt.registerMediaMetricsListener(applicationContext, this, builder.usePlatformDiagnostics, str));
            this.volume = 1.0f;
            this.repeatMode = 0;
            MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
            this.mediaMetadata = mediaMetadata;
            this.playlistMetadata = mediaMetadata;
            this.staticAndDynamicMediaMetadata = mediaMetadata;
            this.maskingWindowIndex = -1;
            AudioManager audioManager = (AudioManager) this.applicationContext.getSystemService("audio");
            int generateAudioSessionId = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            this.currentCueGroup = CueGroup.EMPTY_TIME_ZERO;
            this.throwsWhenUsingWrongThread = true;
            addListener(this.analyticsCollector);
            Handler handler2 = new Handler(looper);
            DefaultAnalyticsCollector defaultAnalyticsCollector2 = this.analyticsCollector;
            DefaultBandwidthMeter defaultBandwidthMeter = (DefaultBandwidthMeter) bandwidthMeter;
            defaultBandwidthMeter.getClass();
            defaultAnalyticsCollector2.getClass();
            DrawResult drawResult = defaultBandwidthMeter.eventDispatcher;
            drawResult.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) drawResult.block;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                BandwidthMeter$EventListener$EventDispatcher$HandlerAndListener bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener = (BandwidthMeter$EventListener$EventDispatcher$HandlerAndListener) it.next();
                if (bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener.listener == defaultAnalyticsCollector2) {
                    bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener.released = true;
                    copyOnWriteArrayList.remove(bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener);
                }
            }
            copyOnWriteArrayList.add(new BandwidthMeter$EventListener$EventDispatcher$HandlerAndListener(handler2, defaultAnalyticsCollector2));
            copyOnWriteArraySet.add(this.componentListener);
            zzr zzrVar = new zzr(context, handler, this.componentListener);
            this.audioBecomingNoisyManager = zzrVar;
            zzrVar.setEnabled(builder.handleAudioBecomingNoisy);
            AudioFocusManager audioFocusManager = new AudioFocusManager(context, handler, this.componentListener);
            this.audioFocusManager = audioFocusManager;
            audioFocusManager.setAudioAttributes(builder.handleAudioFocus ? this.audioAttributes : null);
            ConnectionSpec.Builder builder2 = new ConnectionSpec.Builder(context, 1);
            this.wakeLockManager = builder2;
            boolean z = builder.wakeMode != 0;
            if (z && ((PowerManager.WakeLock) builder2.tlsVersions) == null) {
                PowerManager powerManager = (PowerManager) ((Context) builder2.cipherSuites).getSystemService("power");
                if (powerManager == null) {
                    Log.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    ConnectionSpec.Builder builder3 = new ConnectionSpec.Builder(context, 2);
                    this.wifiLockManager = builder3;
                    builder3.setEnabled(builder.wakeMode != 2);
                    CircularIntArray circularIntArray = new CircularIntArray(0);
                    circularIntArray.tail = 0;
                    circularIntArray.capacityBitmask = 0;
                    this.deviceInfo = circularIntArray.build();
                    this.videoSize = VideoSize.UNKNOWN;
                    this.surfaceSize = Size.UNKNOWN;
                    this.trackSelector.setAudioAttributes(this.audioAttributes);
                    sendRendererMessage(1, 10, Integer.valueOf(generateAudioSessionId));
                    sendRendererMessage(2, 10, Integer.valueOf(generateAudioSessionId));
                    sendRendererMessage(1, 3, this.audioAttributes);
                    sendRendererMessage(2, 4, Integer.valueOf(this.videoScalingMode));
                    sendRendererMessage(2, 5, 0);
                    sendRendererMessage(1, 9, Boolean.valueOf(this.skipSilenceEnabled));
                    sendRendererMessage(2, 7, this.frameMetadataListener);
                    sendRendererMessage(6, 8, this.frameMetadataListener);
                    sendRendererMessage(-1, 16, Integer.valueOf(this.priority));
                    this.constructorFinished.open();
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                builder2.tlsVersions = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
            builder2.tls = z;
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) builder2.tlsVersions;
            if (wakeLock != null) {
                if (z && builder2.supportsTlsExtensions) {
                    wakeLock.acquire();
                } else {
                    wakeLock.release();
                }
            }
            ConnectionSpec.Builder builder32 = new ConnectionSpec.Builder(context, 2);
            this.wifiLockManager = builder32;
            builder32.setEnabled(builder.wakeMode != 2);
            CircularIntArray circularIntArray2 = new CircularIntArray(0);
            circularIntArray2.tail = 0;
            circularIntArray2.capacityBitmask = 0;
            this.deviceInfo = circularIntArray2.build();
            this.videoSize = VideoSize.UNKNOWN;
            this.surfaceSize = Size.UNKNOWN;
            this.trackSelector.setAudioAttributes(this.audioAttributes);
            sendRendererMessage(1, 10, Integer.valueOf(generateAudioSessionId));
            sendRendererMessage(2, 10, Integer.valueOf(generateAudioSessionId));
            sendRendererMessage(1, 3, this.audioAttributes);
            sendRendererMessage(2, 4, Integer.valueOf(this.videoScalingMode));
            sendRendererMessage(2, 5, 0);
            sendRendererMessage(1, 9, Boolean.valueOf(this.skipSilenceEnabled));
            sendRendererMessage(2, 7, this.frameMetadataListener);
            sendRendererMessage(6, 8, this.frameMetadataListener);
            sendRendererMessage(-1, 16, Integer.valueOf(this.priority));
            this.constructorFinished.open();
        } catch (Throwable th) {
            this.constructorFinished.open();
            throw th;
        }
    }

    public static long getRequestedContentPositionUs(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo.timeline.getPeriodByUid(playbackInfo.periodId.periodUid, period);
        long j = playbackInfo.requestedContentPositionUs;
        if (j != -9223372036854775807L) {
            return period.positionInWindowUs + j;
        }
        return playbackInfo.timeline.getWindow(period.windowIndex, window, 0L).defaultPositionUs;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void addListener(Player.Listener listener) {
        listener.getClass();
        this.listeners.add(listener);
    }

    @Override // androidx.media3.common.Player
    public final void addMediaItems(int i, List list) {
        verifyApplicationThread();
        ArrayList createMediaSources = createMediaSources(list);
        verifyApplicationThread();
        Log.checkArgument(i >= 0);
        ArrayList arrayList = this.mediaSourceHolderSnapshots;
        int min = Math.min(i, arrayList.size());
        if (!arrayList.isEmpty()) {
            updatePlaybackInfo(addMediaSourcesInternal(this.playbackInfo, min, createMediaSources), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.maskingWindowIndex == -1;
        verifyApplicationThread();
        setMediaSourcesInternal(createMediaSources, -1, -9223372036854775807L, z);
    }

    public final ArrayList addMediaSourceHolders(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            MediaSourceList.MediaSourceHolder mediaSourceHolder = new MediaSourceList.MediaSourceHolder((BaseMediaSource) arrayList.get(i2), this.useLazyPreparation);
            arrayList2.add(mediaSourceHolder);
            this.mediaSourceHolderSnapshots.add(i2 + i, new MediaSourceHolderSnapshot(mediaSourceHolder.uid, mediaSourceHolder.mediaSource));
        }
        this.shuffleOrder = this.shuffleOrder.cloneAndInsert(i, arrayList2.size());
        return arrayList2;
    }

    public final PlaybackInfo addMediaSourcesInternal(PlaybackInfo playbackInfo, int i, ArrayList arrayList) {
        Timeline timeline = playbackInfo.timeline;
        this.pendingOperationAcks++;
        ArrayList addMediaSourceHolders = addMediaSourceHolders(i, arrayList);
        PlaylistTimeline createMaskingTimeline = createMaskingTimeline();
        PlaybackInfo maskTimelineAndPosition = maskTimelineAndPosition(playbackInfo, createMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(timeline, createMaskingTimeline, getCurrentWindowIndexInternal(playbackInfo), getContentPositionInternal(playbackInfo)));
        ShuffleOrder shuffleOrder = this.shuffleOrder;
        SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
        ExoPlayerImplInternal.MediaSourceListUpdateMessage mediaSourceListUpdateMessage = new ExoPlayerImplInternal.MediaSourceListUpdateMessage(addMediaSourceHolders, shuffleOrder, -1, -9223372036854775807L);
        systemHandlerWrapper.getClass();
        SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
        obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(18, i, 0, mediaSourceListUpdateMessage);
        obtainSystemMessage.sendToTarget();
        return maskTimelineAndPosition;
    }

    public final MediaMetadata buildUpdatedMediaMetadata() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.staticAndDynamicMediaMetadata;
        }
        MediaItem mediaItem = currentTimeline.getWindow(getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).mediaItem;
        MediaMetadata.Builder buildUpon = this.staticAndDynamicMediaMetadata.buildUpon();
        MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
        if (mediaMetadata != null) {
            CharSequence charSequence = mediaMetadata.title;
            if (charSequence != null) {
                buildUpon.title = charSequence;
            }
            CharSequence charSequence2 = mediaMetadata.artist;
            if (charSequence2 != null) {
                buildUpon.artist = charSequence2;
            }
            CharSequence charSequence3 = mediaMetadata.albumTitle;
            if (charSequence3 != null) {
                buildUpon.albumTitle = charSequence3;
            }
            CharSequence charSequence4 = mediaMetadata.albumArtist;
            if (charSequence4 != null) {
                buildUpon.albumArtist = charSequence4;
            }
            CharSequence charSequence5 = mediaMetadata.displayTitle;
            if (charSequence5 != null) {
                buildUpon.displayTitle = charSequence5;
            }
            CharSequence charSequence6 = mediaMetadata.subtitle;
            if (charSequence6 != null) {
                buildUpon.subtitle = charSequence6;
            }
            CharSequence charSequence7 = mediaMetadata.description;
            if (charSequence7 != null) {
                buildUpon.description = charSequence7;
            }
            Long l = mediaMetadata.durationMs;
            if (l != null) {
                buildUpon.setDurationMs(l);
            }
            Rating rating = mediaMetadata.userRating;
            if (rating != null) {
                buildUpon.userRating = rating;
            }
            Rating rating2 = mediaMetadata.overallRating;
            if (rating2 != null) {
                buildUpon.overallRating = rating2;
            }
            byte[] bArr = mediaMetadata.artworkData;
            Uri uri = mediaMetadata.artworkUri;
            if (uri != null || bArr != null) {
                buildUpon.artworkUri = uri;
                buildUpon.setArtworkData(bArr, mediaMetadata.artworkDataType);
            }
            Integer num = mediaMetadata.trackNumber;
            if (num != null) {
                buildUpon.trackNumber = num;
            }
            Integer num2 = mediaMetadata.totalTrackCount;
            if (num2 != null) {
                buildUpon.totalTrackCount = num2;
            }
            Integer num3 = mediaMetadata.folderType;
            if (num3 != null) {
                buildUpon.folderType = num3;
            }
            Boolean bool = mediaMetadata.isBrowsable;
            if (bool != null) {
                buildUpon.isBrowsable = bool;
            }
            Boolean bool2 = mediaMetadata.isPlayable;
            if (bool2 != null) {
                buildUpon.isPlayable = bool2;
            }
            Integer num4 = mediaMetadata.year;
            if (num4 != null) {
                buildUpon.recordingYear = num4;
            }
            Integer num5 = mediaMetadata.recordingYear;
            if (num5 != null) {
                buildUpon.recordingYear = num5;
            }
            Integer num6 = mediaMetadata.recordingMonth;
            if (num6 != null) {
                buildUpon.recordingMonth = num6;
            }
            Integer num7 = mediaMetadata.recordingDay;
            if (num7 != null) {
                buildUpon.recordingDay = num7;
            }
            Integer num8 = mediaMetadata.releaseYear;
            if (num8 != null) {
                buildUpon.releaseYear = num8;
            }
            Integer num9 = mediaMetadata.releaseMonth;
            if (num9 != null) {
                buildUpon.releaseMonth = num9;
            }
            Integer num10 = mediaMetadata.releaseDay;
            if (num10 != null) {
                buildUpon.releaseDay = num10;
            }
            CharSequence charSequence8 = mediaMetadata.writer;
            if (charSequence8 != null) {
                buildUpon.writer = charSequence8;
            }
            CharSequence charSequence9 = mediaMetadata.composer;
            if (charSequence9 != null) {
                buildUpon.composer = charSequence9;
            }
            CharSequence charSequence10 = mediaMetadata.conductor;
            if (charSequence10 != null) {
                buildUpon.conductor = charSequence10;
            }
            Integer num11 = mediaMetadata.discNumber;
            if (num11 != null) {
                buildUpon.discNumber = num11;
            }
            Integer num12 = mediaMetadata.totalDiscCount;
            if (num12 != null) {
                buildUpon.totalDiscCount = num12;
            }
            CharSequence charSequence11 = mediaMetadata.genre;
            if (charSequence11 != null) {
                buildUpon.genre = charSequence11;
            }
            CharSequence charSequence12 = mediaMetadata.compilation;
            if (charSequence12 != null) {
                buildUpon.compilation = charSequence12;
            }
            CharSequence charSequence13 = mediaMetadata.station;
            if (charSequence13 != null) {
                buildUpon.station = charSequence13;
            }
            Integer num13 = mediaMetadata.mediaType;
            if (num13 != null) {
                buildUpon.mediaType = num13;
            }
            Bundle bundle = mediaMetadata.extras;
            if (bundle != null) {
                buildUpon.extras = bundle;
            }
            ImmutableList immutableList = mediaMetadata.supportedCommands;
            if (!immutableList.isEmpty()) {
                buildUpon.supportedCommands = ImmutableList.copyOf((Collection) immutableList);
            }
        }
        return new MediaMetadata(buildUpon);
    }

    public final PlaylistTimeline createMaskingTimeline() {
        return new PlaylistTimeline(this.mediaSourceHolderSnapshots, this.shuffleOrder);
    }

    public final ArrayList createMediaSources(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.mediaSourceFactory.createMediaSource((MediaItem) list.get(i)));
        }
        return arrayList;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void decreaseDeviceVolume() {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Looper getApplicationLooper() {
        return this.applicationLooper;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final AudioAttributes getAudioAttributes() {
        verifyApplicationThread();
        return this.audioAttributes;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Player.Commands getAvailableCommands() {
        verifyApplicationThread();
        return this.availableCommands;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getBufferedPosition() {
        verifyApplicationThread();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        return playbackInfo.loadingMediaPeriodId.equals(playbackInfo.periodId) ? Util.usToMs(this.playbackInfo.bufferedPositionUs) : getDuration();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getContentBufferedPosition() {
        verifyApplicationThread();
        if (this.playbackInfo.timeline.isEmpty()) {
            return this.maskingWindowPositionMs;
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.loadingMediaPeriodId.windowSequenceNumber != playbackInfo.periodId.windowSequenceNumber) {
            return Util.usToMs(playbackInfo.timeline.getWindow(getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).durationUs);
        }
        long j = playbackInfo.bufferedPositionUs;
        if (this.playbackInfo.loadingMediaPeriodId.isAd()) {
            PlaybackInfo playbackInfo2 = this.playbackInfo;
            Timeline.Period periodByUid = playbackInfo2.timeline.getPeriodByUid(playbackInfo2.loadingMediaPeriodId.periodUid, this.period);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.playbackInfo.loadingMediaPeriodId.adGroupIndex);
            j = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.durationUs : adGroupTimeUs;
        }
        PlaybackInfo playbackInfo3 = this.playbackInfo;
        Timeline timeline = playbackInfo3.timeline;
        Object obj = playbackInfo3.loadingMediaPeriodId.periodUid;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        return Util.usToMs(j + period.positionInWindowUs);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getContentPosition() {
        verifyApplicationThread();
        return getContentPositionInternal(this.playbackInfo);
    }

    public final long getContentPositionInternal(PlaybackInfo playbackInfo) {
        if (!playbackInfo.periodId.isAd()) {
            return Util.usToMs(getCurrentPositionUsInternal(playbackInfo));
        }
        Object obj = playbackInfo.periodId.periodUid;
        Timeline timeline = playbackInfo.timeline;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        long j = playbackInfo.requestedContentPositionUs;
        return j == -9223372036854775807L ? Util.usToMs(timeline.getWindow(getCurrentWindowIndexInternal(playbackInfo), (Timeline.Window) this.window, 0L).defaultPositionUs) : Util.usToMs(period.positionInWindowUs) + Util.usToMs(j);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentAdGroupIndex() {
        verifyApplicationThread();
        if (isPlayingAd()) {
            return this.playbackInfo.periodId.adGroupIndex;
        }
        return -1;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentAdIndexInAdGroup() {
        verifyApplicationThread();
        if (isPlayingAd()) {
            return this.playbackInfo.periodId.adIndexInAdGroup;
        }
        return -1;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final CueGroup getCurrentCues() {
        verifyApplicationThread();
        return this.currentCueGroup;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentMediaItemIndex() {
        verifyApplicationThread();
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
        if (currentWindowIndexInternal == -1) {
            return 0;
        }
        return currentWindowIndexInternal;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentPeriodIndex() {
        verifyApplicationThread();
        if (this.playbackInfo.timeline.isEmpty()) {
            return 0;
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        return playbackInfo.timeline.getIndexOfPeriod(playbackInfo.periodId.periodUid);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getCurrentPosition() {
        verifyApplicationThread();
        return Util.usToMs(getCurrentPositionUsInternal(this.playbackInfo));
    }

    public final long getCurrentPositionUsInternal(PlaybackInfo playbackInfo) {
        if (playbackInfo.timeline.isEmpty()) {
            return Util.msToUs(this.maskingWindowPositionMs);
        }
        long estimatedPositionUs = playbackInfo.sleepingForOffload ? playbackInfo.getEstimatedPositionUs() : playbackInfo.positionUs;
        if (playbackInfo.periodId.isAd()) {
            return estimatedPositionUs;
        }
        Timeline timeline = playbackInfo.timeline;
        Object obj = playbackInfo.periodId.periodUid;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        return estimatedPositionUs + period.positionInWindowUs;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Timeline getCurrentTimeline() {
        verifyApplicationThread();
        return this.playbackInfo.timeline;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Tracks getCurrentTracks() {
        verifyApplicationThread();
        return this.playbackInfo.trackSelectorResult.tracks;
    }

    public final int getCurrentWindowIndexInternal(PlaybackInfo playbackInfo) {
        if (playbackInfo.timeline.isEmpty()) {
            return this.maskingWindowIndex;
        }
        return playbackInfo.timeline.getPeriodByUid(playbackInfo.periodId.periodUid, this.period).windowIndex;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final DeviceInfo getDeviceInfo() {
        verifyApplicationThread();
        return this.deviceInfo;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getDeviceVolume() {
        verifyApplicationThread();
        return 0;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getDuration() {
        verifyApplicationThread();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = playbackInfo.periodId;
        Timeline timeline = playbackInfo.timeline;
        Object obj = mediaSource$MediaPeriodId.periodUid;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        return Util.usToMs(period.getAdDurationUs(mediaSource$MediaPeriodId.adGroupIndex, mediaSource$MediaPeriodId.adIndexInAdGroup));
    }

    @Override // androidx.media3.common.Player
    public final long getMaxSeekToPreviousPosition() {
        verifyApplicationThread();
        return this.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final MediaMetadata getMediaMetadata() {
        verifyApplicationThread();
        return this.mediaMetadata;
    }

    public final Pair getPeriodPositionUsAfterTimelineChanged(Timeline timeline, PlaylistTimeline playlistTimeline, int i, long j) {
        if (timeline.isEmpty() || playlistTimeline.isEmpty()) {
            boolean z = !timeline.isEmpty() && playlistTimeline.isEmpty();
            return maskWindowPositionMsOrGetPeriodPositionUs(playlistTimeline, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair periodPositionUs = timeline.getPeriodPositionUs((Timeline.Window) this.window, this.period, i, Util.msToUs(j));
        Object obj = periodPositionUs.first;
        if (playlistTimeline.getIndexOfPeriod(obj) != -1) {
            return periodPositionUs;
        }
        int resolveSubsequentPeriod = ExoPlayerImplInternal.resolveSubsequentPeriod((Timeline.Window) this.window, this.period, this.repeatMode, this.shuffleModeEnabled, obj, timeline, playlistTimeline);
        if (resolveSubsequentPeriod == -1) {
            return maskWindowPositionMsOrGetPeriodPositionUs(playlistTimeline, -1, -9223372036854775807L);
        }
        Timeline.Window window = (Timeline.Window) this.window;
        playlistTimeline.getWindow(resolveSubsequentPeriod, window, 0L);
        return maskWindowPositionMsOrGetPeriodPositionUs(playlistTimeline, resolveSubsequentPeriod, Util.usToMs(window.defaultPositionUs));
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean getPlayWhenReady() {
        verifyApplicationThread();
        return this.playbackInfo.playWhenReady;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final PlaybackParameters getPlaybackParameters() {
        verifyApplicationThread();
        return this.playbackInfo.playbackParameters;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getPlaybackState() {
        verifyApplicationThread();
        return this.playbackInfo.playbackState;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getPlaybackSuppressionReason() {
        verifyApplicationThread();
        return this.playbackInfo.playbackSuppressionReason;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final PlaybackException getPlayerError() {
        verifyApplicationThread();
        return this.playbackInfo.playbackError;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final MediaMetadata getPlaylistMetadata() {
        verifyApplicationThread();
        return this.playlistMetadata;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getRepeatMode() {
        verifyApplicationThread();
        return this.repeatMode;
    }

    @Override // androidx.media3.common.Player
    public final long getSeekBackIncrement() {
        verifyApplicationThread();
        return this.seekBackIncrementMs;
    }

    @Override // androidx.media3.common.Player
    public final long getSeekForwardIncrement() {
        verifyApplicationThread();
        return this.seekForwardIncrementMs;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean getShuffleModeEnabled() {
        verifyApplicationThread();
        return this.shuffleModeEnabled;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getTotalBufferedDuration() {
        verifyApplicationThread();
        return Util.usToMs(this.playbackInfo.totalBufferedDurationUs);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final TrackSelectionParameters getTrackSelectionParameters() {
        verifyApplicationThread();
        return ((DefaultTrackSelector) this.trackSelector).getParameters();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final VideoSize getVideoSize() {
        verifyApplicationThread();
        return this.videoSize;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final float getVolume() {
        verifyApplicationThread();
        return this.volume;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void increaseDeviceVolume() {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isDeviceMuted() {
        verifyApplicationThread();
        return false;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isLoading() {
        verifyApplicationThread();
        return this.playbackInfo.isLoading;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isPlayingAd() {
        verifyApplicationThread();
        return this.playbackInfo.periodId.isAd();
    }

    public final PlaybackInfo maskTimelineAndPosition(PlaybackInfo playbackInfo, Timeline timeline, Pair pair) {
        List list;
        Log.checkArgument(timeline.isEmpty() || pair != null);
        Timeline timeline2 = playbackInfo.timeline;
        long contentPositionInternal = getContentPositionInternal(playbackInfo);
        PlaybackInfo copyWithTimeline = playbackInfo.copyWithTimeline(timeline);
        if (timeline.isEmpty()) {
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId = PlaybackInfo.PLACEHOLDER_MEDIA_PERIOD_ID;
            long msToUs = Util.msToUs(this.maskingWindowPositionMs);
            PlaybackInfo copyWithLoadingMediaPeriodId = copyWithTimeline.copyWithNewPosition(mediaSource$MediaPeriodId, msToUs, msToUs, msToUs, 0L, TrackGroupArray.EMPTY, this.emptyTrackSelectorResult, RegularImmutableList.EMPTY).copyWithLoadingMediaPeriodId(mediaSource$MediaPeriodId);
            copyWithLoadingMediaPeriodId.bufferedPositionUs = copyWithLoadingMediaPeriodId.positionUs;
            return copyWithLoadingMediaPeriodId;
        }
        Object obj = copyWithTimeline.periodId.periodUid;
        int i = Util.SDK_INT;
        boolean equals = obj.equals(pair.first);
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = !equals ? new MediaSource$MediaPeriodId(pair.first) : copyWithTimeline.periodId;
        long longValue = ((Long) pair.second).longValue();
        long msToUs2 = Util.msToUs(contentPositionInternal);
        if (!timeline2.isEmpty()) {
            msToUs2 -= timeline2.getPeriodByUid(obj, this.period).positionInWindowUs;
        }
        if (!equals || longValue < msToUs2) {
            Log.checkState(!mediaSource$MediaPeriodId2.isAd());
            TrackGroupArray trackGroupArray = !equals ? TrackGroupArray.EMPTY : copyWithTimeline.trackGroups;
            TrackSelectorResult trackSelectorResult = !equals ? this.emptyTrackSelectorResult : copyWithTimeline.trackSelectorResult;
            if (equals) {
                list = copyWithTimeline.staticMetadata;
            } else {
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                list = RegularImmutableList.EMPTY;
            }
            PlaybackInfo copyWithLoadingMediaPeriodId2 = copyWithTimeline.copyWithNewPosition(mediaSource$MediaPeriodId2, longValue, longValue, longValue, 0L, trackGroupArray, trackSelectorResult, list).copyWithLoadingMediaPeriodId(mediaSource$MediaPeriodId2);
            copyWithLoadingMediaPeriodId2.bufferedPositionUs = longValue;
            return copyWithLoadingMediaPeriodId2;
        }
        if (longValue != msToUs2) {
            Log.checkState(!mediaSource$MediaPeriodId2.isAd());
            long max = Math.max(0L, copyWithTimeline.totalBufferedDurationUs - (longValue - msToUs2));
            long j = copyWithTimeline.bufferedPositionUs;
            if (copyWithTimeline.loadingMediaPeriodId.equals(copyWithTimeline.periodId)) {
                j = longValue + max;
            }
            PlaybackInfo copyWithNewPosition = copyWithTimeline.copyWithNewPosition(mediaSource$MediaPeriodId2, longValue, longValue, longValue, max, copyWithTimeline.trackGroups, copyWithTimeline.trackSelectorResult, copyWithTimeline.staticMetadata);
            copyWithNewPosition.bufferedPositionUs = j;
            return copyWithNewPosition;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(copyWithTimeline.loadingMediaPeriodId.periodUid);
        if (indexOfPeriod != -1 && timeline.getPeriod(indexOfPeriod, this.period, false).windowIndex == timeline.getPeriodByUid(mediaSource$MediaPeriodId2.periodUid, this.period).windowIndex) {
            return copyWithTimeline;
        }
        timeline.getPeriodByUid(mediaSource$MediaPeriodId2.periodUid, this.period);
        long adDurationUs = mediaSource$MediaPeriodId2.isAd() ? this.period.getAdDurationUs(mediaSource$MediaPeriodId2.adGroupIndex, mediaSource$MediaPeriodId2.adIndexInAdGroup) : this.period.durationUs;
        PlaybackInfo copyWithLoadingMediaPeriodId3 = copyWithTimeline.copyWithNewPosition(mediaSource$MediaPeriodId2, copyWithTimeline.positionUs, copyWithTimeline.positionUs, copyWithTimeline.discontinuityStartPositionUs, adDurationUs - copyWithTimeline.positionUs, copyWithTimeline.trackGroups, copyWithTimeline.trackSelectorResult, copyWithTimeline.staticMetadata).copyWithLoadingMediaPeriodId(mediaSource$MediaPeriodId2);
        copyWithLoadingMediaPeriodId3.bufferedPositionUs = adDurationUs;
        return copyWithLoadingMediaPeriodId3;
    }

    public final Pair maskWindowPositionMsOrGetPeriodPositionUs(Timeline timeline, int i, long j) {
        if (timeline.isEmpty()) {
            this.maskingWindowIndex = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.maskingWindowPositionMs = j;
            return null;
        }
        if (i == -1 || i >= timeline.getWindowCount()) {
            i = timeline.getFirstWindowIndex(this.shuffleModeEnabled);
            j = Util.usToMs(timeline.getWindow(i, (Timeline.Window) this.window, 0L).defaultPositionUs);
        }
        return timeline.getPeriodPositionUs((Timeline.Window) this.window, this.period, i, Util.msToUs(j));
    }

    public final void maybeNotifySurfaceSizeChanged(int i, int i2) {
        Size size = this.surfaceSize;
        if (i == size.width && i2 == size.height) {
            return;
        }
        this.surfaceSize = new Size(i, i2);
        this.listeners.sendEvent(24, new ExoPlayerImpl$$ExternalSyntheticLambda15(i, i2, 0));
        sendRendererMessage(2, 14, new Size(i, i2));
    }

    @Override // androidx.media3.common.Player
    public final void moveMediaItems(int i, int i2, int i3) {
        verifyApplicationThread();
        Log.checkArgument(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.mediaSourceHolderSnapshots;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        Timeline currentTimeline = getCurrentTimeline();
        this.pendingOperationAcks++;
        Util.moveItems(arrayList, i, min, min2);
        PlaylistTimeline createMaskingTimeline = createMaskingTimeline();
        PlaybackInfo playbackInfo = this.playbackInfo;
        PlaybackInfo maskTimelineAndPosition = maskTimelineAndPosition(playbackInfo, createMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(currentTimeline, createMaskingTimeline, getCurrentWindowIndexInternal(playbackInfo), getContentPositionInternal(this.playbackInfo)));
        ShuffleOrder shuffleOrder = this.shuffleOrder;
        ExoPlayerImplInternal exoPlayerImplInternal = this.internalPlayer;
        exoPlayerImplInternal.getClass();
        exoPlayerImplInternal.handler.obtainMessage(19, new ExoPlayerImplInternal.MoveMediaItemsMessage(i, min, min2, shuffleOrder)).sendToTarget();
        updatePlaybackInfo(maskTimelineAndPosition, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void prepare() {
        verifyApplicationThread();
        boolean playWhenReady = getPlayWhenReady();
        int updateAudioFocus = this.audioFocusManager.updateAudioFocus(2, playWhenReady);
        updatePlayWhenReady(updateAudioFocus, updateAudioFocus == -1 ? 2 : 1, playWhenReady);
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.playbackState != 1) {
            return;
        }
        PlaybackInfo copyWithPlaybackError = playbackInfo.copyWithPlaybackError(null);
        PlaybackInfo copyWithPlaybackState = copyWithPlaybackError.copyWithPlaybackState(copyWithPlaybackError.timeline.isEmpty() ? 4 : 2);
        this.pendingOperationAcks++;
        SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
        systemHandlerWrapper.getClass();
        SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
        obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(29);
        obtainSystemMessage.sendToTarget();
        updatePlaybackInfo(copyWithPlaybackState, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final void release() {
        String str;
        boolean z;
        DiskLruCache.Editor editor;
        DefaultTrackSelector$SpatializerWrapperV32$1 defaultTrackSelector$SpatializerWrapperV32$1;
        int i = 10;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.5.1] [");
        sb.append(Util.DEVICE_DEBUG_INFO);
        sb.append("] [");
        HashSet hashSet = MediaLibraryInfo.registeredModules;
        synchronized (MediaLibraryInfo.class) {
            str = MediaLibraryInfo.registeredModulesString;
        }
        sb.append(str);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        verifyApplicationThread();
        this.audioBecomingNoisyManager.setEnabled(false);
        ConnectionSpec.Builder builder = this.wakeLockManager;
        builder.supportsTlsExtensions = false;
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) builder.tlsVersions;
        if (wakeLock != null) {
            wakeLock.release();
        }
        ConnectionSpec.Builder builder2 = this.wifiLockManager;
        builder2.supportsTlsExtensions = false;
        WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) builder2.tlsVersions;
        if (wifiLock != null) {
            wifiLock.release();
        }
        AudioFocusManager audioFocusManager = this.audioFocusManager;
        audioFocusManager.playerControl = null;
        audioFocusManager.abandonAudioFocusIfHeld();
        audioFocusManager.setAudioFocusState(0);
        ExoPlayerImplInternal exoPlayerImplInternal = this.internalPlayer;
        synchronized (exoPlayerImplInternal) {
            if (!exoPlayerImplInternal.released && exoPlayerImplInternal.playbackLooper.getThread().isAlive()) {
                exoPlayerImplInternal.handler.sendEmptyMessage(7);
                exoPlayerImplInternal.waitUninterruptibly(new ExoPlayer$Builder$$ExternalSyntheticLambda0(2, exoPlayerImplInternal), exoPlayerImplInternal.releaseTimeoutMs);
                z = exoPlayerImplInternal.released;
            }
            z = true;
        }
        if (!z) {
            this.listeners.sendEvent(10, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(19));
        }
        this.listeners.release();
        this.playbackInfoUpdateHandler.handler.removeCallbacksAndMessages(null);
        BandwidthMeter bandwidthMeter = this.bandwidthMeter;
        DefaultAnalyticsCollector defaultAnalyticsCollector = this.analyticsCollector;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((DefaultBandwidthMeter) bandwidthMeter).eventDispatcher.block;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            BandwidthMeter$EventListener$EventDispatcher$HandlerAndListener bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener = (BandwidthMeter$EventListener$EventDispatcher$HandlerAndListener) it.next();
            if (bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener.listener == defaultAnalyticsCollector) {
                bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener.released = true;
                copyOnWriteArrayList.remove(bandwidthMeter$EventListener$EventDispatcher$HandlerAndListener);
            }
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.sleepingForOffload) {
            this.playbackInfo = playbackInfo.copyWithEstimatedPosition();
        }
        PlaybackInfo copyWithPlaybackState = this.playbackInfo.copyWithPlaybackState(1);
        this.playbackInfo = copyWithPlaybackState;
        PlaybackInfo copyWithLoadingMediaPeriodId = copyWithPlaybackState.copyWithLoadingMediaPeriodId(copyWithPlaybackState.periodId);
        this.playbackInfo = copyWithLoadingMediaPeriodId;
        copyWithLoadingMediaPeriodId.bufferedPositionUs = copyWithLoadingMediaPeriodId.positionUs;
        this.playbackInfo.totalBufferedDurationUs = 0L;
        DefaultAnalyticsCollector defaultAnalyticsCollector2 = this.analyticsCollector;
        SystemHandlerWrapper systemHandlerWrapper = defaultAnalyticsCollector2.handler;
        Log.checkStateNotNull(systemHandlerWrapper);
        systemHandlerWrapper.post(new ComponentDialog$$ExternalSyntheticLambda1(i, defaultAnalyticsCollector2));
        DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) this.trackSelector;
        synchronized (defaultTrackSelector.lock) {
            try {
                if (Util.SDK_INT >= 32 && (editor = defaultTrackSelector.spatializer) != null && (defaultTrackSelector$SpatializerWrapperV32$1 = (DefaultTrackSelector$SpatializerWrapperV32$1) editor.this$0) != null && ((Handler) editor.written) != null) {
                    ((Spatializer) editor.entry).removeOnSpatializerStateChangedListener(defaultTrackSelector$SpatializerWrapperV32$1);
                    ((Handler) editor.written).removeCallbacksAndMessages(null);
                    editor.written = null;
                    editor.this$0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        defaultTrackSelector.listener = null;
        defaultTrackSelector.bandwidthMeter = null;
        Surface surface = this.ownedSurface;
        if (surface != null) {
            surface.release();
            this.ownedSurface = null;
        }
        this.currentCueGroup = CueGroup.EMPTY_TIME_ZERO;
        this.playerReleased = true;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void removeListener(Player.Listener listener) {
        verifyApplicationThread();
        this.listeners.remove(listener);
    }

    @Override // androidx.media3.common.Player
    public final void removeMediaItems(int i, int i2) {
        verifyApplicationThread();
        Log.checkArgument(i >= 0 && i2 >= i);
        int size = this.mediaSourceHolderSnapshots.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        PlaybackInfo removeMediaItemsInternal = removeMediaItemsInternal(this.playbackInfo, i, min);
        updatePlaybackInfo(removeMediaItemsInternal, 0, !removeMediaItemsInternal.periodId.periodUid.equals(this.playbackInfo.periodId.periodUid), 4, getCurrentPositionUsInternal(removeMediaItemsInternal), -1, false);
    }

    public final PlaybackInfo removeMediaItemsInternal(PlaybackInfo playbackInfo, int i, int i2) {
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(playbackInfo);
        long contentPositionInternal = getContentPositionInternal(playbackInfo);
        ArrayList arrayList = this.mediaSourceHolderSnapshots;
        int size = arrayList.size();
        this.pendingOperationAcks++;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            arrayList.remove(i3);
        }
        this.shuffleOrder = this.shuffleOrder.cloneAndRemove(i, i2);
        PlaylistTimeline createMaskingTimeline = createMaskingTimeline();
        PlaybackInfo maskTimelineAndPosition = maskTimelineAndPosition(playbackInfo, createMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(playbackInfo.timeline, createMaskingTimeline, currentWindowIndexInternal, contentPositionInternal));
        int i4 = maskTimelineAndPosition.playbackState;
        if (i4 != 1 && i4 != 4 && i < i2 && i2 == size && currentWindowIndexInternal >= maskTimelineAndPosition.timeline.getWindowCount()) {
            maskTimelineAndPosition = maskTimelineAndPosition.copyWithPlaybackState(4);
        }
        ShuffleOrder shuffleOrder = this.shuffleOrder;
        SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
        systemHandlerWrapper.getClass();
        SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
        obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(20, i, i2, shuffleOrder);
        obtainSystemMessage.sendToTarget();
        return maskTimelineAndPosition;
    }

    @Override // androidx.media3.common.Player
    public final void replaceMediaItems(int i, int i2, List list) {
        verifyApplicationThread();
        Log.checkArgument(i >= 0 && i2 >= i);
        ArrayList arrayList = this.mediaSourceHolderSnapshots;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((MediaSourceHolderSnapshot) arrayList.get(i3)).mediaSource.mediaSource.canUpdateMediaItem((MediaItem) list.get(i3 - i))) {
                }
            }
            this.pendingOperationAcks++;
            SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
            systemHandlerWrapper.getClass();
            SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
            obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(27, i, min, list);
            obtainSystemMessage.sendToTarget();
            for (int i4 = i; i4 < min; i4++) {
                MediaSourceHolderSnapshot mediaSourceHolderSnapshot = (MediaSourceHolderSnapshot) arrayList.get(i4);
                mediaSourceHolderSnapshot.timeline = new PlaylistTimeline.AnonymousClass1(mediaSourceHolderSnapshot.timeline, (MediaItem) list.get(i4 - i));
            }
            updatePlaybackInfo(this.playbackInfo.copyWithTimeline(createMaskingTimeline()), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList createMediaSources = createMediaSources(list);
        if (!arrayList.isEmpty()) {
            PlaybackInfo removeMediaItemsInternal = removeMediaItemsInternal(addMediaSourcesInternal(this.playbackInfo, min, createMediaSources), i, min);
            updatePlaybackInfo(removeMediaItemsInternal, 0, !removeMediaItemsInternal.periodId.periodUid.equals(this.playbackInfo.periodId.periodUid), 4, getCurrentPositionUsInternal(removeMediaItemsInternal), -1, false);
        } else {
            boolean z = this.maskingWindowIndex == -1;
            verifyApplicationThread();
            setMediaSourcesInternal(createMediaSources, -1, -9223372036854775807L, z);
        }
    }

    @Override // androidx.media3.common.BasePlayer
    public final void seekTo(int i, long j, boolean z) {
        verifyApplicationThread();
        if (i == -1) {
            return;
        }
        Log.checkArgument(i >= 0);
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty() || i < timeline.getWindowCount()) {
            DefaultAnalyticsCollector defaultAnalyticsCollector = this.analyticsCollector;
            if (!defaultAnalyticsCollector.isSeeking) {
                AnalyticsListener$EventTime generateCurrentPlayerMediaPeriodEventTime = defaultAnalyticsCollector.generateCurrentPlayerMediaPeriodEventTime();
                defaultAnalyticsCollector.isSeeking = true;
                defaultAnalyticsCollector.sendEvent(generateCurrentPlayerMediaPeriodEventTime, -1, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(24));
            }
            this.pendingOperationAcks++;
            if (isPlayingAd()) {
                Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                NalUnitTargetBuffer nalUnitTargetBuffer = new NalUnitTargetBuffer(this.playbackInfo);
                nalUnitTargetBuffer.incrementPendingOperationAcks(1);
                ExoPlayerImpl exoPlayerImpl = this.playbackInfoUpdateListener.f$0;
                exoPlayerImpl.playbackInfoUpdateHandler.post(new MediaLibrary$$ExternalSyntheticLambda5(exoPlayerImpl, 4, nalUnitTargetBuffer));
                return;
            }
            PlaybackInfo playbackInfo = this.playbackInfo;
            int i2 = playbackInfo.playbackState;
            if (i2 == 3 || (i2 == 4 && !timeline.isEmpty())) {
                playbackInfo = this.playbackInfo.copyWithPlaybackState(2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            PlaybackInfo maskTimelineAndPosition = maskTimelineAndPosition(playbackInfo, timeline, maskWindowPositionMsOrGetPeriodPositionUs(timeline, i, j));
            this.internalPlayer.handler.obtainMessage(3, new ExoPlayerImplInternal.SeekPosition(timeline, i, Util.msToUs(j))).sendToTarget();
            updatePlaybackInfo(maskTimelineAndPosition, 0, true, 1, getCurrentPositionUsInternal(maskTimelineAndPosition), currentMediaItemIndex, z);
        }
    }

    public final void sendRendererMessage(int i, int i2, Object obj) {
        for (BaseRenderer baseRenderer : this.renderers) {
            if (i == -1 || baseRenderer.trackType == i) {
                int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
                Timeline timeline = this.playbackInfo.timeline;
                int i3 = currentWindowIndexInternal == -1 ? 0 : currentWindowIndexInternal;
                ExoPlayerImplInternal exoPlayerImplInternal = this.internalPlayer;
                PlayerMessage playerMessage = new PlayerMessage(exoPlayerImplInternal, baseRenderer, timeline, i3, this.clock, exoPlayerImplInternal.playbackLooper);
                Log.checkState(!playerMessage.isSent);
                playerMessage.type = i2;
                Log.checkState(!playerMessage.isSent);
                playerMessage.payload = obj;
                playerMessage.send();
            }
        }
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        verifyApplicationThread();
        if (this.playerReleased) {
            return;
        }
        AudioAttributes audioAttributes2 = this.audioAttributes;
        int i = Util.SDK_INT;
        boolean equals = Objects.equals(audioAttributes2, audioAttributes);
        ListenerSet listenerSet = this.listeners;
        if (!equals) {
            this.audioAttributes = audioAttributes;
            sendRendererMessage(1, 3, audioAttributes);
            listenerSet.queueEvent(20, new ExoPlayerImpl$$ExternalSyntheticLambda22(audioAttributes, 0));
        }
        AudioAttributes audioAttributes3 = z ? audioAttributes : null;
        AudioFocusManager audioFocusManager = this.audioFocusManager;
        audioFocusManager.setAudioAttributes(audioAttributes3);
        this.trackSelector.setAudioAttributes(audioAttributes);
        boolean playWhenReady = getPlayWhenReady();
        int updateAudioFocus = audioFocusManager.updateAudioFocus(getPlaybackState(), playWhenReady);
        updatePlayWhenReady(updateAudioFocus, updateAudioFocus == -1 ? 2 : 1, playWhenReady);
        listenerSet.flushEvents();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceMuted(boolean z) {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceVolume(int i) {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list) {
        verifyApplicationThread();
        ArrayList createMediaSources = createMediaSources(list);
        verifyApplicationThread();
        setMediaSourcesInternal(createMediaSources, -1, -9223372036854775807L, true);
    }

    public final void setMediaSourcesInternal(ArrayList arrayList, int i, long j, boolean z) {
        long j2;
        int i2;
        int i3;
        int i4 = i;
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
        long currentPosition = getCurrentPosition();
        this.pendingOperationAcks++;
        ArrayList arrayList2 = this.mediaSourceHolderSnapshots;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i5 = size - 1; i5 >= 0; i5--) {
                arrayList2.remove(i5);
            }
            this.shuffleOrder = this.shuffleOrder.cloneAndRemove(0, size);
        }
        ArrayList addMediaSourceHolders = addMediaSourceHolders(0, arrayList);
        PlaylistTimeline createMaskingTimeline = createMaskingTimeline();
        boolean isEmpty = createMaskingTimeline.isEmpty();
        int i6 = createMaskingTimeline.windowCount;
        if (!isEmpty && i4 >= i6) {
            throw new IllegalSeekPositionException();
        }
        if (z) {
            i4 = createMaskingTimeline.getFirstWindowIndex(this.shuffleModeEnabled);
            j2 = -9223372036854775807L;
        } else {
            if (i4 == -1) {
                i2 = currentWindowIndexInternal;
                j2 = currentPosition;
                PlaybackInfo maskTimelineAndPosition = maskTimelineAndPosition(this.playbackInfo, createMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(createMaskingTimeline, i2, j2));
                i3 = maskTimelineAndPosition.playbackState;
                if (i2 != -1 && i3 != 1) {
                    i3 = (!createMaskingTimeline.isEmpty() || i2 >= i6) ? 4 : 2;
                }
                PlaybackInfo copyWithPlaybackState = maskTimelineAndPosition.copyWithPlaybackState(i3);
                this.internalPlayer.handler.obtainMessage(17, new ExoPlayerImplInternal.MediaSourceListUpdateMessage(addMediaSourceHolders, this.shuffleOrder, i2, Util.msToUs(j2))).sendToTarget();
                updatePlaybackInfo(copyWithPlaybackState, 0, this.playbackInfo.periodId.periodUid.equals(copyWithPlaybackState.periodId.periodUid) && !this.playbackInfo.timeline.isEmpty(), 4, getCurrentPositionUsInternal(copyWithPlaybackState), -1, false);
            }
            j2 = j;
        }
        i2 = i4;
        PlaybackInfo maskTimelineAndPosition2 = maskTimelineAndPosition(this.playbackInfo, createMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(createMaskingTimeline, i2, j2));
        i3 = maskTimelineAndPosition2.playbackState;
        if (i2 != -1) {
            if (createMaskingTimeline.isEmpty()) {
            }
        }
        PlaybackInfo copyWithPlaybackState2 = maskTimelineAndPosition2.copyWithPlaybackState(i3);
        this.internalPlayer.handler.obtainMessage(17, new ExoPlayerImplInternal.MediaSourceListUpdateMessage(addMediaSourceHolders, this.shuffleOrder, i2, Util.msToUs(j2))).sendToTarget();
        updatePlaybackInfo(copyWithPlaybackState2, 0, this.playbackInfo.periodId.periodUid.equals(copyWithPlaybackState2.periodId.periodUid) && !this.playbackInfo.timeline.isEmpty(), 4, getCurrentPositionUsInternal(copyWithPlaybackState2), -1, false);
    }

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(boolean z) {
        verifyApplicationThread();
        int updateAudioFocus = this.audioFocusManager.updateAudioFocus(getPlaybackState(), z);
        updatePlayWhenReady(updateAudioFocus, updateAudioFocus == -1 ? 2 : 1, z);
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        verifyApplicationThread();
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.DEFAULT;
        }
        if (this.playbackInfo.playbackParameters.equals(playbackParameters)) {
            return;
        }
        PlaybackInfo copyWithPlaybackParameters = this.playbackInfo.copyWithPlaybackParameters(playbackParameters);
        this.pendingOperationAcks++;
        this.internalPlayer.handler.obtainMessage(4, playbackParameters).sendToTarget();
        updatePlaybackInfo(copyWithPlaybackParameters, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        verifyApplicationThread();
        if (mediaMetadata.equals(this.playlistMetadata)) {
            return;
        }
        this.playlistMetadata = mediaMetadata;
        this.listeners.sendEvent(15, new ExoPlayerImpl$$ExternalSyntheticLambda21(this, 1));
    }

    @Override // androidx.media3.common.Player
    public final void setRepeatMode(int i) {
        verifyApplicationThread();
        if (this.repeatMode != i) {
            this.repeatMode = i;
            SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
            systemHandlerWrapper.getClass();
            SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
            obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(11, i, 0);
            obtainSystemMessage.sendToTarget();
            ExoPlayerImpl$$ExternalSyntheticLambda17 exoPlayerImpl$$ExternalSyntheticLambda17 = new ExoPlayerImpl$$ExternalSyntheticLambda17(i, 0);
            ListenerSet listenerSet = this.listeners;
            listenerSet.queueEvent(8, exoPlayerImpl$$ExternalSyntheticLambda17);
            updateAvailableCommands();
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.common.Player
    public final void setShuffleModeEnabled(boolean z) {
        verifyApplicationThread();
        if (this.shuffleModeEnabled != z) {
            this.shuffleModeEnabled = z;
            SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
            systemHandlerWrapper.getClass();
            SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
            obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(12, z ? 1 : 0, 0);
            obtainSystemMessage.sendToTarget();
            ExoPlayerImpl$$ExternalSyntheticLambda19 exoPlayerImpl$$ExternalSyntheticLambda19 = new ExoPlayerImpl$$ExternalSyntheticLambda19(0, z);
            ListenerSet listenerSet = this.listeners;
            listenerSet.queueEvent(9, exoPlayerImpl$$ExternalSyntheticLambda19);
            updateAvailableCommands();
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        verifyApplicationThread();
        MappingTrackSelector mappingTrackSelector = this.trackSelector;
        mappingTrackSelector.getClass();
        DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) mappingTrackSelector;
        if (trackSelectionParameters.equals(defaultTrackSelector.getParameters())) {
            return;
        }
        if (trackSelectionParameters instanceof DefaultTrackSelector.Parameters) {
            defaultTrackSelector.setParametersInternal((DefaultTrackSelector.Parameters) trackSelectionParameters);
        }
        DefaultTrackSelector.Parameters.Builder builder = new DefaultTrackSelector.Parameters.Builder(defaultTrackSelector.getParameters());
        builder.init(trackSelectionParameters);
        defaultTrackSelector.setParametersInternal(new DefaultTrackSelector.Parameters(builder));
        this.listeners.sendEvent(19, new ExoPlayerImpl$$ExternalSyntheticLambda23(trackSelectionParameters, 0));
    }

    public final void setVideoOutputInternal(Surface surface) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (BaseRenderer baseRenderer : this.renderers) {
            if (baseRenderer.trackType == 2) {
                int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
                Timeline timeline = this.playbackInfo.timeline;
                int i = currentWindowIndexInternal == -1 ? 0 : currentWindowIndexInternal;
                ExoPlayerImplInternal exoPlayerImplInternal = this.internalPlayer;
                PlayerMessage playerMessage = new PlayerMessage(exoPlayerImplInternal, baseRenderer, timeline, i, this.clock, exoPlayerImplInternal.playbackLooper);
                Log.checkState(!playerMessage.isSent);
                playerMessage.type = 1;
                Log.checkState(!playerMessage.isSent);
                playerMessage.payload = surface;
                playerMessage.send();
                arrayList.add(playerMessage);
            }
        }
        Surface surface2 = this.videoOutput;
        if (surface2 == null || surface2 == surface) {
            z = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PlayerMessage) it.next()).blockUntilDelivered(this.detachSurfaceTimeoutMs);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            z = false;
            Surface surface3 = this.videoOutput;
            Surface surface4 = this.ownedSurface;
            if (surface3 == surface4) {
                surface4.release();
                this.ownedSurface = null;
            }
        }
        this.videoOutput = surface;
        if (z) {
            stopInternal(new ExoPlaybackException(2, new HttpException("Detaching surface timed out."), 1003));
        }
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setVideoSurface(Surface surface) {
        verifyApplicationThread();
        setVideoOutputInternal(surface);
        int i = surface == null ? 0 : -1;
        maybeNotifySurfaceSizeChanged(i, i);
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(float f) {
        verifyApplicationThread();
        float constrainValue = Util.constrainValue(f, 0.0f, 1.0f);
        if (this.volume == constrainValue) {
            return;
        }
        this.volume = constrainValue;
        sendRendererMessage(1, 2, Float.valueOf(this.audioFocusManager.volumeMultiplier * constrainValue));
        this.listeners.sendEvent(22, new ExoPlayerImpl$$ExternalSyntheticLambda14(constrainValue, 0));
    }

    @Override // androidx.media3.common.Player
    public final void stop() {
        verifyApplicationThread();
        this.audioFocusManager.updateAudioFocus(1, getPlayWhenReady());
        stopInternal(null);
        this.currentCueGroup = new CueGroup(this.playbackInfo.positionUs, RegularImmutableList.EMPTY);
    }

    public final void stopInternal(ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo = this.playbackInfo;
        PlaybackInfo copyWithLoadingMediaPeriodId = playbackInfo.copyWithLoadingMediaPeriodId(playbackInfo.periodId);
        copyWithLoadingMediaPeriodId.bufferedPositionUs = copyWithLoadingMediaPeriodId.positionUs;
        copyWithLoadingMediaPeriodId.totalBufferedDurationUs = 0L;
        PlaybackInfo copyWithPlaybackState = copyWithLoadingMediaPeriodId.copyWithPlaybackState(1);
        if (exoPlaybackException != null) {
            copyWithPlaybackState = copyWithPlaybackState.copyWithPlaybackError(exoPlaybackException);
        }
        PlaybackInfo playbackInfo2 = copyWithPlaybackState;
        this.pendingOperationAcks++;
        SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
        systemHandlerWrapper.getClass();
        SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
        obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(6);
        obtainSystemMessage.sendToTarget();
        updatePlaybackInfo(playbackInfo2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void updateAvailableCommands() {
        Player.Commands commands = this.availableCommands;
        int i = Util.SDK_INT;
        Player player = this.wrappingPlayer;
        boolean isPlayingAd = player.isPlayingAd();
        boolean isCurrentMediaItemSeekable = player.isCurrentMediaItemSeekable();
        boolean hasPreviousMediaItem = player.hasPreviousMediaItem();
        boolean hasNextMediaItem = player.hasNextMediaItem();
        boolean isCurrentMediaItemLive = player.isCurrentMediaItemLive();
        boolean isCurrentMediaItemDynamic = player.isCurrentMediaItemDynamic();
        boolean isEmpty = player.getCurrentTimeline().isEmpty();
        Player.Commands.Builder builder = new Player.Commands.Builder();
        builder.flagsBuilder = new FlagSet.Builder();
        FlagSet flagSet = this.permanentAvailableCommands.flags;
        FlagSet.Builder builder2 = (FlagSet.Builder) builder.flagsBuilder;
        builder2.addAll(flagSet);
        boolean z = !isPlayingAd;
        builder.addIf(4, z);
        builder.addIf(5, isCurrentMediaItemSeekable && !isPlayingAd);
        builder.addIf(6, hasPreviousMediaItem && !isPlayingAd);
        builder.addIf(7, !isEmpty && (hasPreviousMediaItem || !isCurrentMediaItemLive || isCurrentMediaItemSeekable) && !isPlayingAd);
        builder.addIf(8, hasNextMediaItem && !isPlayingAd);
        builder.addIf(9, !isEmpty && (hasNextMediaItem || (isCurrentMediaItemLive && isCurrentMediaItemDynamic)) && !isPlayingAd);
        builder.addIf(10, z);
        builder.addIf(11, isCurrentMediaItemSeekable && !isPlayingAd);
        builder.addIf(12, isCurrentMediaItemSeekable && !isPlayingAd);
        Player.Commands commands2 = new Player.Commands(builder2.build());
        this.availableCommands = commands2;
        if (commands2.equals(commands)) {
            return;
        }
        this.listeners.queueEvent(13, new ExoPlayerImpl$$ExternalSyntheticLambda21(this, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final void updatePlayWhenReady(int i, int i2, boolean z) {
        ?? r14 = (!z || i == -1) ? 0 : 1;
        int i3 = i == 0 ? 1 : 0;
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.playWhenReady == r14 && playbackInfo.playbackSuppressionReason == i3 && playbackInfo.playWhenReadyChangeReason == i2) {
            return;
        }
        this.pendingOperationAcks++;
        boolean z2 = playbackInfo.sleepingForOffload;
        PlaybackInfo playbackInfo2 = playbackInfo;
        if (z2) {
            playbackInfo2 = playbackInfo.copyWithEstimatedPosition();
        }
        PlaybackInfo copyWithPlayWhenReady = playbackInfo2.copyWithPlayWhenReady(i2, i3, r14);
        int i4 = (i3 << 4) | i2;
        SystemHandlerWrapper systemHandlerWrapper = this.internalPlayer.handler;
        systemHandlerWrapper.getClass();
        SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
        obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(1, r14, i4);
        obtainSystemMessage.sendToTarget();
        updatePlaybackInfo(copyWithPlayWhenReady, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void updatePlaybackInfo(final PlaybackInfo playbackInfo, final int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        final MediaItem mediaItem;
        boolean z3;
        boolean z4;
        int i5;
        Object obj;
        MediaItem mediaItem2;
        Object obj2;
        int i6;
        long j2;
        long j3;
        long j4;
        long requestedContentPositionUs;
        Object obj3;
        MediaItem mediaItem3;
        Object obj4;
        int i7;
        PlaybackInfo playbackInfo2 = this.playbackInfo;
        this.playbackInfo = playbackInfo;
        boolean equals = playbackInfo2.timeline.equals(playbackInfo.timeline);
        Timeline timeline = playbackInfo2.timeline;
        Timeline timeline2 = playbackInfo.timeline;
        if (timeline2.isEmpty() && timeline.isEmpty()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (timeline2.isEmpty() != timeline.isEmpty()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else {
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId = playbackInfo2.periodId;
            Object obj5 = mediaSource$MediaPeriodId.periodUid;
            Timeline.Period period = this.period;
            int i8 = timeline.getPeriodByUid(obj5, period).windowIndex;
            Timeline.Window window = (Timeline.Window) this.window;
            Object obj6 = timeline.getWindow(i8, window, 0L).uid;
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = playbackInfo.periodId;
            if (obj6.equals(timeline2.getWindow(timeline2.getPeriodByUid(mediaSource$MediaPeriodId2.periodUid, period).windowIndex, window, 0L).uid)) {
                pair = (z && i2 == 0 && mediaSource$MediaPeriodId.windowSequenceNumber < mediaSource$MediaPeriodId2.windowSequenceNumber) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z && i2 == 0) {
                    i4 = 1;
                } else if (z && i2 == 1) {
                    i4 = 2;
                } else {
                    if (equals) {
                        throw new IllegalStateException();
                    }
                    i4 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
            }
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        final int intValue = ((Integer) pair.second).intValue();
        if (booleanValue) {
            mediaItem = !playbackInfo.timeline.isEmpty() ? playbackInfo.timeline.getWindow(playbackInfo.timeline.getPeriodByUid(playbackInfo.periodId.periodUid, this.period).windowIndex, (Timeline.Window) this.window, 0L).mediaItem : null;
            this.staticAndDynamicMediaMetadata = MediaMetadata.EMPTY;
        } else {
            mediaItem = null;
        }
        if (booleanValue || !playbackInfo2.staticMetadata.equals(playbackInfo.staticMetadata)) {
            MediaMetadata.Builder buildUpon = this.staticAndDynamicMediaMetadata.buildUpon();
            List list = playbackInfo.staticMetadata;
            for (int i9 = 0; i9 < list.size(); i9++) {
                Metadata metadata = (Metadata) list.get(i9);
                int i10 = 0;
                while (true) {
                    Metadata.Entry[] entryArr = metadata.entries;
                    if (i10 < entryArr.length) {
                        entryArr[i10].populateMediaMetadata(buildUpon);
                        i10++;
                    }
                }
            }
            this.staticAndDynamicMediaMetadata = new MediaMetadata(buildUpon);
        }
        MediaMetadata buildUpdatedMediaMetadata = buildUpdatedMediaMetadata();
        boolean equals2 = buildUpdatedMediaMetadata.equals(this.mediaMetadata);
        this.mediaMetadata = buildUpdatedMediaMetadata;
        boolean z5 = playbackInfo2.playWhenReady != playbackInfo.playWhenReady;
        boolean z6 = playbackInfo2.playbackState != playbackInfo.playbackState;
        if (z6 || z5) {
            updateWakeAndWifiLock();
        }
        boolean z7 = playbackInfo2.isLoading != playbackInfo.isLoading;
        if (!equals) {
            final int i11 = 0;
            this.listeners.queueEvent(0, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj7) {
                    Player.Listener listener = (Player.Listener) obj7;
                    switch (i11) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onTimelineChanged(((PlaybackInfo) playbackInfo).timeline, i);
                            break;
                        default:
                            listener.onMediaItemTransition(i, (MediaItem) playbackInfo);
                            break;
                    }
                }
            });
        }
        if (z) {
            Timeline.Period period2 = new Timeline.Period();
            if (playbackInfo2.timeline.isEmpty()) {
                z3 = z6;
                z4 = z7;
                i5 = i3;
                obj = null;
                mediaItem2 = null;
                obj2 = null;
                i6 = -1;
            } else {
                Object obj7 = playbackInfo2.periodId.periodUid;
                playbackInfo2.timeline.getPeriodByUid(obj7, period2);
                int i12 = period2.windowIndex;
                int indexOfPeriod = playbackInfo2.timeline.getIndexOfPeriod(obj7);
                z3 = z6;
                z4 = z7;
                obj = playbackInfo2.timeline.getWindow(i12, (Timeline.Window) this.window, 0L).uid;
                mediaItem2 = ((Timeline.Window) this.window).mediaItem;
                i5 = i12;
                i6 = indexOfPeriod;
                obj2 = obj7;
            }
            if (i2 == 0) {
                if (playbackInfo2.periodId.isAd()) {
                    MediaSource$MediaPeriodId mediaSource$MediaPeriodId3 = playbackInfo2.periodId;
                    j4 = period2.getAdDurationUs(mediaSource$MediaPeriodId3.adGroupIndex, mediaSource$MediaPeriodId3.adIndexInAdGroup);
                    requestedContentPositionUs = getRequestedContentPositionUs(playbackInfo2);
                } else if (playbackInfo2.periodId.nextAdGroupIndex != -1) {
                    j4 = getRequestedContentPositionUs(this.playbackInfo);
                    requestedContentPositionUs = j4;
                } else {
                    j2 = period2.positionInWindowUs;
                    j3 = period2.durationUs;
                    j4 = j2 + j3;
                    requestedContentPositionUs = j4;
                }
            } else if (playbackInfo2.periodId.isAd()) {
                j4 = playbackInfo2.positionUs;
                requestedContentPositionUs = getRequestedContentPositionUs(playbackInfo2);
            } else {
                j2 = period2.positionInWindowUs;
                j3 = playbackInfo2.positionUs;
                j4 = j2 + j3;
                requestedContentPositionUs = j4;
            }
            long usToMs = Util.usToMs(j4);
            long usToMs2 = Util.usToMs(requestedContentPositionUs);
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId4 = playbackInfo2.periodId;
            Player.PositionInfo positionInfo = new Player.PositionInfo(obj, i5, mediaItem2, obj2, i6, usToMs, usToMs2, mediaSource$MediaPeriodId4.adGroupIndex, mediaSource$MediaPeriodId4.adIndexInAdGroup);
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            if (this.playbackInfo.timeline.isEmpty()) {
                obj3 = null;
                mediaItem3 = null;
                obj4 = null;
                i7 = -1;
            } else {
                PlaybackInfo playbackInfo3 = this.playbackInfo;
                Object obj8 = playbackInfo3.periodId.periodUid;
                playbackInfo3.timeline.getPeriodByUid(obj8, this.period);
                int indexOfPeriod2 = this.playbackInfo.timeline.getIndexOfPeriod(obj8);
                Timeline timeline3 = this.playbackInfo.timeline;
                Timeline.Window window2 = (Timeline.Window) this.window;
                i7 = indexOfPeriod2;
                obj3 = timeline3.getWindow(currentMediaItemIndex, window2, 0L).uid;
                mediaItem3 = window2.mediaItem;
                obj4 = obj8;
            }
            long usToMs3 = Util.usToMs(j);
            long usToMs4 = this.playbackInfo.periodId.isAd() ? Util.usToMs(getRequestedContentPositionUs(this.playbackInfo)) : usToMs3;
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId5 = this.playbackInfo.periodId;
            this.listeners.queueEvent(11, new MediaNotificationManager$$ExternalSyntheticLambda1(i2, positionInfo, new Player.PositionInfo(obj3, currentMediaItemIndex, mediaItem3, obj4, i7, usToMs3, usToMs4, mediaSource$MediaPeriodId5.adGroupIndex, mediaSource$MediaPeriodId5.adIndexInAdGroup)));
        } else {
            z3 = z6;
            z4 = z7;
        }
        if (booleanValue) {
            final int i13 = 1;
            this.listeners.queueEvent(1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj72) {
                    Player.Listener listener = (Player.Listener) obj72;
                    switch (i13) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onTimelineChanged(((PlaybackInfo) mediaItem).timeline, intValue);
                            break;
                        default:
                            listener.onMediaItemTransition(intValue, (MediaItem) mediaItem);
                            break;
                    }
                }
            });
        }
        if (playbackInfo2.playbackError != playbackInfo.playbackError) {
            final int i14 = 7;
            this.listeners.queueEvent(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i14) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
            if (playbackInfo.playbackError != null) {
                final int i15 = 8;
                this.listeners.queueEvent(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj9) {
                        Player.Listener listener = (Player.Listener) obj9;
                        switch (i15) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                PlaybackInfo playbackInfo4 = playbackInfo;
                                listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                                break;
                            case 1:
                                PlaybackInfo playbackInfo5 = playbackInfo;
                                listener.onLoadingChanged(playbackInfo5.isLoading);
                                listener.onIsLoadingChanged(playbackInfo5.isLoading);
                                break;
                            case 2:
                                PlaybackInfo playbackInfo6 = playbackInfo;
                                listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                                break;
                            case 3:
                                listener.onPlaybackStateChanged(playbackInfo.playbackState);
                                break;
                            case 4:
                                listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                                break;
                            case OffsetKt.Right /* 5 */:
                                listener.onIsPlayingChanged(playbackInfo.isPlaying());
                                break;
                            case OffsetKt.End /* 6 */:
                                listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                                break;
                            case 7:
                                listener.onPlayerErrorChanged(playbackInfo.playbackError);
                                break;
                            case 8:
                                listener.onPlayerError(playbackInfo.playbackError);
                                break;
                            default:
                                listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                                break;
                        }
                    }
                });
            }
        }
        TrackSelectorResult trackSelectorResult = playbackInfo2.trackSelectorResult;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.trackSelectorResult;
        if (trackSelectorResult != trackSelectorResult2) {
            MappingTrackSelector mappingTrackSelector = this.trackSelector;
            ReorderingSeiMessageQueue reorderingSeiMessageQueue = trackSelectorResult2.info;
            mappingTrackSelector.getClass();
            final int i16 = 9;
            this.listeners.queueEvent(2, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i16) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (!equals2) {
            this.listeners.queueEvent(14, new ExoPlayerImpl$$ExternalSyntheticLambda10(this.mediaMetadata, 0));
        }
        if (z4) {
            final int i17 = 1;
            this.listeners.queueEvent(3, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i17) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (z3 || z5) {
            final int i18 = 2;
            this.listeners.queueEvent(-1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i18) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (z3) {
            final int i19 = 3;
            this.listeners.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i19) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (z5 || playbackInfo2.playWhenReadyChangeReason != playbackInfo.playWhenReadyChangeReason) {
            final int i20 = 0;
            this.listeners.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i20) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (playbackInfo2.playbackSuppressionReason != playbackInfo.playbackSuppressionReason) {
            final int i21 = 4;
            this.listeners.queueEvent(6, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i21) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (playbackInfo2.isPlaying() != playbackInfo.isPlaying()) {
            final int i22 = 5;
            this.listeners.queueEvent(7, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i22) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        if (!playbackInfo2.playbackParameters.equals(playbackInfo.playbackParameters)) {
            final int i23 = 6;
            this.listeners.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj9) {
                    Player.Listener listener = (Player.Listener) obj9;
                    switch (i23) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlaybackInfo playbackInfo4 = playbackInfo;
                            listener.onPlayWhenReadyChanged(playbackInfo4.playWhenReadyChangeReason, playbackInfo4.playWhenReady);
                            break;
                        case 1:
                            PlaybackInfo playbackInfo5 = playbackInfo;
                            listener.onLoadingChanged(playbackInfo5.isLoading);
                            listener.onIsLoadingChanged(playbackInfo5.isLoading);
                            break;
                        case 2:
                            PlaybackInfo playbackInfo6 = playbackInfo;
                            listener.onPlayerStateChanged(playbackInfo6.playbackState, playbackInfo6.playWhenReady);
                            break;
                        case 3:
                            listener.onPlaybackStateChanged(playbackInfo.playbackState);
                            break;
                        case 4:
                            listener.onPlaybackSuppressionReasonChanged(playbackInfo.playbackSuppressionReason);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onIsPlayingChanged(playbackInfo.isPlaying());
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onPlaybackParametersChanged(playbackInfo.playbackParameters);
                            break;
                        case 7:
                            listener.onPlayerErrorChanged(playbackInfo.playbackError);
                            break;
                        case 8:
                            listener.onPlayerError(playbackInfo.playbackError);
                            break;
                        default:
                            listener.onTracksChanged(playbackInfo.trackSelectorResult.tracks);
                            break;
                    }
                }
            });
        }
        updateAvailableCommands();
        this.listeners.flushEvents();
        if (playbackInfo2.sleepingForOffload != playbackInfo.sleepingForOffload) {
            Iterator it = this.audioOffloadListeners.iterator();
            while (it.hasNext()) {
                ExoPlayerImpl.this.updateWakeAndWifiLock();
            }
        }
    }

    public final void updateWakeAndWifiLock() {
        int playbackState = getPlaybackState();
        ConnectionSpec.Builder builder = this.wifiLockManager;
        ConnectionSpec.Builder builder2 = this.wakeLockManager;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                verifyApplicationThread();
                boolean z = getPlayWhenReady() && !this.playbackInfo.sleepingForOffload;
                builder2.supportsTlsExtensions = z;
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) builder2.tlsVersions;
                if (wakeLock != null) {
                    if (builder2.tls && z) {
                        wakeLock.acquire();
                    } else {
                        wakeLock.release();
                    }
                }
                boolean playWhenReady = getPlayWhenReady();
                builder.supportsTlsExtensions = playWhenReady;
                WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) builder.tlsVersions;
                if (wifiLock == null) {
                    return;
                }
                if (builder.tls && playWhenReady) {
                    wifiLock.acquire();
                    return;
                } else {
                    wifiLock.release();
                    return;
                }
            }
            if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        builder2.supportsTlsExtensions = false;
        PowerManager.WakeLock wakeLock2 = (PowerManager.WakeLock) builder2.tlsVersions;
        if (wakeLock2 != null) {
            wakeLock2.release();
        }
        builder.supportsTlsExtensions = false;
        WifiManager.WifiLock wifiLock2 = (WifiManager.WifiLock) builder.tlsVersions;
        if (wifiLock2 == null) {
            return;
        }
        wifiLock2.release();
    }

    public final void verifyApplicationThread() {
        VorbisUtil$Mode vorbisUtil$Mode = this.constructorFinished;
        synchronized (vorbisUtil$Mode) {
            boolean z = false;
            while (!vorbisUtil$Mode.blockFlag) {
                try {
                    vorbisUtil$Mode.wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.applicationLooper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.applicationLooper.getThread().getName();
            int i = Util.SDK_INT;
            Locale locale = Locale.US;
            String str = "Player is accessed on the wrong thread.\nCurrent thread: '" + name + "'\nExpected thread: '" + name2 + "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread";
            if (this.throwsWhenUsingWrongThread) {
                throw new IllegalStateException(str);
            }
            Log.w("ExoPlayerImpl", str, this.hasNotifiedFullWrongThreadWarning ? null : new IllegalStateException());
            this.hasNotifiedFullWrongThreadWarning = true;
        }
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void decreaseDeviceVolume(int i) {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void increaseDeviceVolume(int i) {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceMuted(int i, boolean z) {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceVolume(int i, int i2) {
        verifyApplicationThread();
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list, int i, long j) {
        verifyApplicationThread();
        ArrayList createMediaSources = createMediaSources(list);
        verifyApplicationThread();
        setMediaSourcesInternal(createMediaSources, i, j, false);
    }
}
