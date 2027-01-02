package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.util.Pair;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.PlaylistTimeline;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.metadata.MetadataRenderer;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.text.TextRenderer;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.ts.NalUnitTargetBuffer;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, PlayerMessage.Sender {
    public static final long BUFFERING_MAXIMUM_INTERVAL_MS = Util.usToMs(10000);
    public final DefaultAnalyticsCollector analyticsCollector;
    public final SystemHandlerWrapper applicationLooperHandler;
    public final long backBufferDurationUs;
    public final BandwidthMeter bandwidthMeter;
    public final SystemClock clock;
    public boolean deliverPendingMessageAtStartPositionRequired;
    public final TrackSelectorResult emptyTrackSelectorResult;
    public int enabledRendererCount;
    public boolean foregroundMode;
    public final SystemHandlerWrapper handler;
    public boolean isRebuffering;
    public long lastRebufferRealtimeMs;
    public final DefaultLivePlaybackSpeedControl livePlaybackSpeedControl;
    public final DefaultLoadControl loadControl;
    public final DefaultMediaClock mediaClock;
    public final MediaSourceList mediaSourceList;
    public int nextPendingMessageIndexHint;
    public boolean offloadSchedulingEnabled;
    public boolean pauseAtEndOfWindow;
    public SeekPosition pendingInitialSeekPosition;
    public final ArrayList pendingMessages;
    public boolean pendingPauseAtEndOfPeriod;
    public ExoPlaybackException pendingRecoverableRendererError;
    public final Timeline.Period period;
    public PlaybackInfo playbackInfo;
    public NalUnitTargetBuffer playbackInfoUpdate;
    public final ExoPlayerImpl$$ExternalSyntheticLambda21 playbackInfoUpdateListener;
    public final Looper playbackLooper;
    public final NetworkTypeObserver playbackLooperProvider;
    public long playbackMaybeBecameStuckAtMs;
    public final PlayerId playerId;
    public ExoPlayer.PreloadConfiguration preloadConfiguration;
    public final MediaPeriodQueue queue;
    public final long releaseTimeoutMs;
    public boolean released;
    public final BaseRenderer[] rendererCapabilities;
    public long rendererPositionElapsedRealtimeUs;
    public long rendererPositionUs;
    public final boolean[] rendererReportedReady;
    public final BaseRenderer[] renderers;
    public final Set renderersToReset;
    public int repeatMode;
    public boolean requestForRendererSleep;
    public SeekParameters seekParameters;
    public boolean shouldContinueLoading;
    public boolean shuffleModeEnabled;
    public final MappingTrackSelector trackSelector;
    public final Timeline.Window window;

    /* renamed from: androidx.media3.exoplayer.ExoPlayerImplInternal$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public AnonymousClass1() {
        }

        public final void onWakeup() {
            ExoPlayerImplInternal exoPlayerImplInternal = ExoPlayerImplInternal.this;
            exoPlayerImplInternal.getClass();
            if (exoPlayerImplInternal.offloadSchedulingEnabled) {
                exoPlayerImplInternal.handler.sendEmptyMessage(2);
            }
        }
    }

    public final class MediaSourceListUpdateMessage {
        public final ArrayList mediaSourceHolders;
        public final long positionUs;
        public final ShuffleOrder shuffleOrder;
        public final int windowIndex;

        public MediaSourceListUpdateMessage(ArrayList arrayList, ShuffleOrder shuffleOrder, int i, long j) {
            this.mediaSourceHolders = arrayList;
            this.shuffleOrder = shuffleOrder;
            this.windowIndex = i;
            this.positionUs = j;
        }
    }

    public final class MoveMediaItemsMessage {
        public final int fromIndex;
        public final int newFromIndex;
        public final ShuffleOrder shuffleOrder;
        public final int toIndex;

        public MoveMediaItemsMessage(int i, int i2, int i3, ShuffleOrder shuffleOrder) {
            this.fromIndex = i;
            this.toIndex = i2;
            this.newFromIndex = i3;
            this.shuffleOrder = shuffleOrder;
        }
    }

    public final class PositionUpdateForPlaylistChange {
        public final boolean endPlayback;
        public final boolean forceBufferingState;
        public final MediaSource$MediaPeriodId periodId;
        public final long periodPositionUs;
        public final long requestedContentPositionUs;
        public final boolean setTargetLiveOffset;

        public PositionUpdateForPlaylistChange(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.periodId = mediaSource$MediaPeriodId;
            this.periodPositionUs = j;
            this.requestedContentPositionUs = j2;
            this.forceBufferingState = z;
            this.endPlayback = z2;
            this.setTargetLiveOffset = z3;
        }
    }

    public final class SeekPosition {
        public final Timeline timeline;
        public final int windowIndex;
        public final long windowPositionUs;

        public SeekPosition(Timeline timeline, int i, long j) {
            this.timeline = timeline;
            this.windowIndex = i;
            this.windowPositionUs = j;
        }
    }

    public ExoPlayerImplInternal(BaseRenderer[] baseRendererArr, MappingTrackSelector mappingTrackSelector, TrackSelectorResult trackSelectorResult, DefaultLoadControl defaultLoadControl, BandwidthMeter bandwidthMeter, int i, boolean z, DefaultAnalyticsCollector defaultAnalyticsCollector, SeekParameters seekParameters, DefaultLivePlaybackSpeedControl defaultLivePlaybackSpeedControl, long j, boolean z2, Looper looper, SystemClock systemClock, ExoPlayerImpl$$ExternalSyntheticLambda21 exoPlayerImpl$$ExternalSyntheticLambda21, PlayerId playerId) {
        Looper looper2;
        ExoPlayer.PreloadConfiguration preloadConfiguration = ExoPlayer.PreloadConfiguration.DEFAULT;
        this.playbackInfoUpdateListener = exoPlayerImpl$$ExternalSyntheticLambda21;
        this.renderers = baseRendererArr;
        this.trackSelector = mappingTrackSelector;
        this.emptyTrackSelectorResult = trackSelectorResult;
        this.loadControl = defaultLoadControl;
        this.bandwidthMeter = bandwidthMeter;
        this.repeatMode = i;
        this.shuffleModeEnabled = z;
        this.seekParameters = seekParameters;
        this.livePlaybackSpeedControl = defaultLivePlaybackSpeedControl;
        this.releaseTimeoutMs = j;
        this.pauseAtEndOfWindow = z2;
        this.clock = systemClock;
        this.playerId = playerId;
        this.preloadConfiguration = preloadConfiguration;
        this.analyticsCollector = defaultAnalyticsCollector;
        this.playbackMaybeBecameStuckAtMs = -9223372036854775807L;
        this.lastRebufferRealtimeMs = -9223372036854775807L;
        this.backBufferDurationUs = defaultLoadControl.backBufferDurationUs;
        Timeline.AnonymousClass1 anonymousClass1 = Timeline.EMPTY;
        PlaybackInfo createDummy = PlaybackInfo.createDummy(trackSelectorResult);
        this.playbackInfo = createDummy;
        this.playbackInfoUpdate = new NalUnitTargetBuffer(createDummy);
        this.rendererCapabilities = new BaseRenderer[baseRendererArr.length];
        this.rendererReportedReady = new boolean[baseRendererArr.length];
        DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) mappingTrackSelector;
        defaultTrackSelector.getClass();
        boolean z3 = false;
        for (int i2 = 0; i2 < baseRendererArr.length; i2++) {
            BaseRenderer baseRenderer = baseRendererArr[i2];
            baseRenderer.index = i2;
            baseRenderer.playerId = playerId;
            baseRenderer.clock = systemClock;
            this.rendererCapabilities[i2] = baseRenderer;
            BaseRenderer baseRenderer2 = this.rendererCapabilities[i2];
            synchronized (baseRenderer2.lock) {
                baseRenderer2.rendererCapabilitiesListener = defaultTrackSelector;
            }
        }
        this.mediaClock = new DefaultMediaClock(this, systemClock);
        this.pendingMessages = new ArrayList();
        this.renderersToReset = Collections.newSetFromMap(new IdentityHashMap());
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        mappingTrackSelector.listener = this;
        mappingTrackSelector.bandwidthMeter = bandwidthMeter;
        this.deliverPendingMessageAtStartPositionRequired = true;
        SystemHandlerWrapper createHandler = systemClock.createHandler(looper, null);
        this.applicationLooperHandler = createHandler;
        this.queue = new MediaPeriodQueue(defaultAnalyticsCollector, createHandler, new Snapshot$Companion$$ExternalSyntheticLambda0(6, this));
        this.mediaSourceList = new MediaSourceList(this, defaultAnalyticsCollector, createHandler, playerId);
        NetworkTypeObserver networkTypeObserver = new NetworkTypeObserver();
        this.playbackLooperProvider = networkTypeObserver;
        synchronized (networkTypeObserver.networkTypeLock) {
            try {
                if (((Looper) networkTypeObserver.mainHandler) == null) {
                    if (networkTypeObserver.networkType == 0 && ((HandlerThread) networkTypeObserver.listeners) == null) {
                        z3 = true;
                    }
                    Log.checkState(z3);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    networkTypeObserver.listeners = handlerThread;
                    handlerThread.start();
                    networkTypeObserver.mainHandler = ((HandlerThread) networkTypeObserver.listeners).getLooper();
                }
                networkTypeObserver.networkType++;
                looper2 = (Looper) networkTypeObserver.mainHandler;
            } finally {
            }
        }
        this.playbackLooper = looper2;
        this.handler = systemClock.createHandler(looper2, this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    public static boolean isLoadingPossible(MediaPeriodHolder mediaPeriodHolder) {
        if (mediaPeriodHolder == null) {
            return false;
        }
        try {
            ?? r1 = mediaPeriodHolder.mediaPeriod;
            if (mediaPeriodHolder.prepared) {
                for (SampleStream sampleStream : mediaPeriodHolder.sampleStreams) {
                    if (sampleStream != null) {
                        sampleStream.maybeThrowError();
                    }
                }
            } else {
                r1.maybeThrowPrepareError();
            }
            return (!mediaPeriodHolder.prepared ? 0L : r1.getNextLoadPositionUs()) != Long.MIN_VALUE;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean isRendererEnabled(BaseRenderer baseRenderer) {
        return baseRenderer.state != 0;
    }

    public static Pair resolveSeekPositionUs(Timeline timeline, SeekPosition seekPosition, boolean z, int i, boolean z2, Timeline.Window window, Timeline.Period period) {
        Pair periodPositionUs;
        int resolveSubsequentPeriod;
        Timeline timeline2 = seekPosition.timeline;
        if (timeline.isEmpty()) {
            return null;
        }
        Timeline timeline3 = timeline2.isEmpty() ? timeline : timeline2;
        try {
            periodPositionUs = timeline3.getPeriodPositionUs(window, period, seekPosition.windowIndex, seekPosition.windowPositionUs);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(timeline3)) {
            return periodPositionUs;
        }
        if (timeline.getIndexOfPeriod(periodPositionUs.first) != -1) {
            return (timeline3.getPeriodByUid(periodPositionUs.first, period).isPlaceholder && timeline3.getWindow(period.windowIndex, window, 0L).firstPeriodIndex == timeline3.getIndexOfPeriod(periodPositionUs.first)) ? timeline.getPeriodPositionUs(window, period, timeline.getPeriodByUid(periodPositionUs.first, period).windowIndex, seekPosition.windowPositionUs) : periodPositionUs;
        }
        if (z && (resolveSubsequentPeriod = resolveSubsequentPeriod(window, period, i, z2, periodPositionUs.first, timeline3, timeline)) != -1) {
            return timeline.getPeriodPositionUs(window, period, resolveSubsequentPeriod, -9223372036854775807L);
        }
        return null;
    }

    public static int resolveSubsequentPeriod(Timeline.Window window, Timeline.Period period, int i, boolean z, Object obj, Timeline timeline, Timeline timeline2) {
        Object obj2 = timeline.getWindow(timeline.getPeriodByUid(obj, period).windowIndex, window, 0L).uid;
        for (int i2 = 0; i2 < timeline2.getWindowCount(); i2++) {
            if (timeline2.getWindow(i2, window, 0L).uid.equals(obj2)) {
                return i2;
            }
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        int periodCount = timeline.getPeriodCount();
        int i3 = indexOfPeriod;
        int i4 = -1;
        for (int i5 = 0; i5 < periodCount && i4 == -1; i5++) {
            i3 = timeline.getNextPeriodIndex(i3, period, window, i, z);
            if (i3 == -1) {
                break;
            }
            i4 = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(i3));
        }
        if (i4 == -1) {
            return -1;
        }
        return timeline2.getPeriod(i4, period, false).windowIndex;
    }

    public static void setCurrentStreamFinal(BaseRenderer baseRenderer, long j) {
        baseRenderer.streamIsFinal = true;
        if (baseRenderer instanceof TextRenderer) {
            TextRenderer textRenderer = (TextRenderer) baseRenderer;
            Log.checkState(textRenderer.streamIsFinal);
            textRenderer.finalStreamEndPositionUs = j;
        }
    }

    public final void addMediaItemsInternal(MediaSourceListUpdateMessage mediaSourceListUpdateMessage, int i) {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        MediaSourceList mediaSourceList = this.mediaSourceList;
        if (i == -1) {
            i = mediaSourceList.mediaSourceHolders.size();
        }
        handleMediaSourceListInfoRefreshed(mediaSourceList.addMediaSources(i, mediaSourceListUpdateMessage.mediaSourceHolders, mediaSourceListUpdateMessage.shuffleOrder), false);
    }

    public final void disableRenderer(int i) {
        BaseRenderer baseRenderer = this.renderers[i];
        if (isRendererEnabled(baseRenderer)) {
            maybeTriggerOnRendererReadyChanged(i, false);
            DefaultMediaClock defaultMediaClock = this.mediaClock;
            if (baseRenderer == defaultMediaClock.rendererClockSource) {
                defaultMediaClock.rendererClock = null;
                defaultMediaClock.rendererClockSource = null;
                defaultMediaClock.isUsingStandaloneClock = true;
            }
            int i2 = baseRenderer.state;
            if (i2 == 2) {
                Log.checkState(i2 == 2);
                baseRenderer.state = 1;
                baseRenderer.onStopped();
            }
            Log.checkState(baseRenderer.state == 1);
            baseRenderer.formatHolder.clear();
            baseRenderer.state = 0;
            baseRenderer.stream = null;
            baseRenderer.streamFormats = null;
            baseRenderer.streamIsFinal = false;
            baseRenderer.onDisabled();
            this.enabledRendererCount--;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:335:0x05e7, code lost:
    
        if (r4 >= r14.calculateTotalTargetBufferBytes()) goto L327;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03d3  */
    /* JADX WARN: Type inference failed for: r1v48, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v68, types: [androidx.media3.exoplayer.trackselection.TrackSelectorResult] */
    /* JADX WARN: Type inference failed for: r4v16, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v52, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44, types: [int] */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void doSomeWork() {
        long j;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j2;
        boolean z5;
        boolean z6;
        boolean z7;
        PlaybackInfo playbackInfo;
        int i2;
        MediaPeriodHolder mediaPeriodHolder;
        boolean z8;
        MediaPeriodHolder mediaPeriodHolder2;
        MediaPeriodHolder mediaPeriodHolder3;
        boolean z9;
        boolean z10;
        MediaPeriodQueue mediaPeriodQueue;
        MediaPeriodHolder mediaPeriodHolder4;
        MediaPeriodHolder mediaPeriodHolder5;
        MediaPeriodHolder advancePlayingPeriod;
        boolean z11;
        ?? r9;
        BaseRenderer[] baseRendererArr;
        BaseRenderer[] baseRendererArr2;
        this.clock.getClass();
        long uptimeMillis = android.os.SystemClock.uptimeMillis();
        this.handler.removeMessages(2);
        long j3 = -9223372036854775807L;
        if (this.playbackInfo.timeline.isEmpty() || !this.mediaSourceList.isPrepared) {
            j = uptimeMillis;
            i = 3;
            z = true;
            z2 = false;
        } else {
            MediaPeriodQueue mediaPeriodQueue2 = this.queue;
            long j4 = this.rendererPositionUs;
            MediaPeriodHolder mediaPeriodHolder6 = mediaPeriodQueue2.loading;
            if (mediaPeriodHolder6 != null) {
                Log.checkState(mediaPeriodHolder6.next == null);
                if (mediaPeriodHolder6.prepared) {
                    mediaPeriodHolder6.mediaPeriod.reevaluateBuffer(j4 - mediaPeriodHolder6.rendererPositionOffsetUs);
                }
            }
            MediaPeriodQueue mediaPeriodQueue3 = this.queue;
            MediaPeriodHolder mediaPeriodHolder7 = mediaPeriodQueue3.loading;
            if (mediaPeriodHolder7 == null || (!mediaPeriodHolder7.info.isFinal && mediaPeriodHolder7.isFullyBuffered() && mediaPeriodQueue3.loading.info.durationUs != -9223372036854775807L && mediaPeriodQueue3.length < 100)) {
                MediaPeriodQueue mediaPeriodQueue4 = this.queue;
                long j5 = this.rendererPositionUs;
                PlaybackInfo playbackInfo2 = this.playbackInfo;
                MediaPeriodHolder mediaPeriodHolder8 = mediaPeriodQueue4.loading;
                MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder8 == null ? mediaPeriodQueue4.getMediaPeriodInfo(playbackInfo2.timeline, playbackInfo2.periodId, playbackInfo2.requestedContentPositionUs, playbackInfo2.positionUs) : mediaPeriodQueue4.getFollowingMediaPeriodInfo(playbackInfo2.timeline, mediaPeriodHolder8, j5);
                if (mediaPeriodInfo != null) {
                    MediaPeriodQueue mediaPeriodQueue5 = this.queue;
                    MediaPeriodHolder mediaPeriodHolder9 = mediaPeriodQueue5.loading;
                    long j6 = mediaPeriodHolder9 == null ? 1000000000000L : (mediaPeriodHolder9.rendererPositionOffsetUs + mediaPeriodHolder9.info.durationUs) - mediaPeriodInfo.startPositionUs;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= mediaPeriodQueue5.preloadPriorityList.size()) {
                            mediaPeriodHolder = null;
                            break;
                        }
                        MediaPeriodInfo mediaPeriodInfo2 = ((MediaPeriodHolder) mediaPeriodQueue5.preloadPriorityList.get(i3)).info;
                        long j7 = mediaPeriodInfo2.durationUs;
                        if ((j7 == j3 || j7 == mediaPeriodInfo.durationUs) && mediaPeriodInfo2.startPositionUs == mediaPeriodInfo.startPositionUs && mediaPeriodInfo2.id.equals(mediaPeriodInfo.id)) {
                            mediaPeriodHolder = (MediaPeriodHolder) mediaPeriodQueue5.preloadPriorityList.remove(i3);
                            break;
                        } else {
                            i3++;
                            j3 = -9223372036854775807L;
                        }
                    }
                    if (mediaPeriodHolder == null) {
                        ExoPlayerImplInternal exoPlayerImplInternal = (ExoPlayerImplInternal) mediaPeriodQueue5.mediaPeriodHolderFactory.f$0;
                        DefaultAllocator defaultAllocator = exoPlayerImplInternal.loadControl.allocator;
                        exoPlayerImplInternal.preloadConfiguration.getClass();
                        mediaPeriodHolder = new MediaPeriodHolder(exoPlayerImplInternal.rendererCapabilities, j6, exoPlayerImplInternal.trackSelector, defaultAllocator, exoPlayerImplInternal.mediaSourceList, mediaPeriodInfo, exoPlayerImplInternal.emptyTrackSelectorResult);
                    } else {
                        mediaPeriodHolder.info = mediaPeriodInfo;
                        mediaPeriodHolder.rendererPositionOffsetUs = j6;
                    }
                    MediaPeriodHolder mediaPeriodHolder10 = mediaPeriodQueue5.loading;
                    if (mediaPeriodHolder10 == null) {
                        mediaPeriodQueue5.playing = mediaPeriodHolder;
                        mediaPeriodQueue5.reading = mediaPeriodHolder;
                    } else if (mediaPeriodHolder != mediaPeriodHolder10.next) {
                        mediaPeriodHolder10.disableTrackSelectionsInResult();
                        mediaPeriodHolder10.next = mediaPeriodHolder;
                        mediaPeriodHolder10.enableTrackSelectionsInResult();
                    }
                    mediaPeriodQueue5.oldFrontPeriodUid = null;
                    mediaPeriodQueue5.loading = mediaPeriodHolder;
                    z8 = true;
                    mediaPeriodQueue5.length++;
                    mediaPeriodQueue5.notifyQueueUpdate();
                    if (!mediaPeriodHolder.prepareCalled) {
                        long j8 = mediaPeriodInfo.startPositionUs;
                        mediaPeriodHolder.prepareCalled = true;
                        mediaPeriodHolder.mediaPeriod.prepare(this, j8);
                    } else if (mediaPeriodHolder.prepared) {
                        this.handler.obtainMessage(8, mediaPeriodHolder.mediaPeriod).sendToTarget();
                    }
                    if (this.queue.playing == mediaPeriodHolder) {
                        resetRendererPosition(mediaPeriodInfo.startPositionUs);
                    }
                    handleLoadingMediaPeriodChanged(false);
                    if (this.shouldContinueLoading) {
                        maybeContinueLoading();
                    } else {
                        this.shouldContinueLoading = isLoadingPossible(this.queue.loading);
                        updateIsLoading();
                    }
                    MediaPeriodQueue mediaPeriodQueue6 = this.queue;
                    mediaPeriodHolder2 = mediaPeriodQueue6.reading;
                    if (mediaPeriodHolder2 != null) {
                        MediaPeriodHolder mediaPeriodHolder11 = mediaPeriodHolder2.next;
                        BaseRenderer[] baseRendererArr3 = this.renderers;
                        if (mediaPeriodHolder11 == null || this.pendingPauseAtEndOfPeriod) {
                            j = uptimeMillis;
                            z = z8;
                            if (mediaPeriodHolder2.info.isFinal || this.pendingPauseAtEndOfPeriod) {
                                for (int i4 = 0; i4 < baseRendererArr3.length; i4++) {
                                    BaseRenderer baseRenderer = baseRendererArr3[i4];
                                    SampleStream sampleStream = mediaPeriodHolder2.sampleStreams[i4];
                                    if (sampleStream != null && baseRenderer.stream == sampleStream && baseRenderer.hasReadStreamToEnd()) {
                                        long j9 = mediaPeriodHolder2.info.durationUs;
                                        setCurrentStreamFinal(baseRenderer, (j9 == -9223372036854775807L || j9 == Long.MIN_VALUE) ? -9223372036854775807L : j9 + mediaPeriodHolder2.rendererPositionOffsetUs);
                                    }
                                }
                            }
                        } else if (mediaPeriodHolder2.prepared) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < baseRendererArr3.length) {
                                    BaseRenderer baseRenderer2 = baseRendererArr3[i5];
                                    SampleStream sampleStream2 = mediaPeriodHolder2.sampleStreams[i5];
                                    if (baseRenderer2.stream != sampleStream2) {
                                        break;
                                    }
                                    if (sampleStream2 != null && !baseRenderer2.hasReadStreamToEnd()) {
                                        MediaPeriodHolder mediaPeriodHolder12 = mediaPeriodHolder2.next;
                                        if (!mediaPeriodHolder2.info.isFollowedByTransitionToSameStream) {
                                            break;
                                        }
                                        if (!mediaPeriodHolder12.prepared) {
                                            break;
                                        }
                                        if (!(baseRenderer2 instanceof TextRenderer) && !(baseRenderer2 instanceof MetadataRenderer) && baseRenderer2.readingPositionUs < mediaPeriodHolder12.getStartPositionRendererTime()) {
                                            break;
                                        }
                                    }
                                    i5++;
                                } else {
                                    MediaPeriodHolder mediaPeriodHolder13 = mediaPeriodHolder2.next;
                                    if (mediaPeriodHolder13.prepared || this.rendererPositionUs >= mediaPeriodHolder13.getStartPositionRendererTime()) {
                                        TrackSelectorResult trackSelectorResult = mediaPeriodHolder2.trackSelectorResult;
                                        MediaPeriodHolder mediaPeriodHolder14 = mediaPeriodQueue6.reading;
                                        Log.checkStateNotNull(mediaPeriodHolder14);
                                        mediaPeriodQueue6.reading = mediaPeriodHolder14.next;
                                        mediaPeriodQueue6.notifyQueueUpdate();
                                        MediaPeriodHolder mediaPeriodHolder15 = mediaPeriodQueue6.reading;
                                        Log.checkStateNotNull(mediaPeriodHolder15);
                                        TrackSelectorResult trackSelectorResult2 = mediaPeriodHolder15.trackSelectorResult;
                                        Timeline timeline = this.playbackInfo.timeline;
                                        j = uptimeMillis;
                                        z = z8;
                                        updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaPeriodHolder15.info.id, timeline, mediaPeriodHolder2.info.id, -9223372036854775807L, false);
                                        if (!mediaPeriodHolder15.prepared || mediaPeriodHolder15.mediaPeriod.readDiscontinuity() == -9223372036854775807L) {
                                            for (int i6 = 0; i6 < baseRendererArr3.length; i6++) {
                                                boolean isRendererEnabled = trackSelectorResult.isRendererEnabled(i6);
                                                boolean isRendererEnabled2 = trackSelectorResult2.isRendererEnabled(i6);
                                                if (isRendererEnabled && !baseRendererArr3[i6].streamIsFinal) {
                                                    boolean z12 = this.rendererCapabilities[i6].trackType == -2 ? z : false;
                                                    RendererConfiguration rendererConfiguration = trackSelectorResult.rendererConfigurations[i6];
                                                    RendererConfiguration rendererConfiguration2 = trackSelectorResult2.rendererConfigurations[i6];
                                                    if (!isRendererEnabled2 || !rendererConfiguration2.equals(rendererConfiguration) || z12) {
                                                        setCurrentStreamFinal(baseRendererArr3[i6], mediaPeriodHolder15.getStartPositionRendererTime());
                                                    }
                                                }
                                            }
                                        } else {
                                            long startPositionRendererTime = mediaPeriodHolder15.getStartPositionRendererTime();
                                            for (BaseRenderer baseRenderer3 : baseRendererArr3) {
                                                if (baseRenderer3.stream != null) {
                                                    setCurrentStreamFinal(baseRenderer3, startPositionRendererTime);
                                                }
                                            }
                                            if (!mediaPeriodHolder15.isFullyBuffered()) {
                                                mediaPeriodQueue6.removeAfter(mediaPeriodHolder15);
                                                handleLoadingMediaPeriodChanged(false);
                                                maybeContinueLoading();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        MediaPeriodQueue mediaPeriodQueue7 = this.queue;
                        mediaPeriodHolder3 = mediaPeriodQueue7.reading;
                        if (mediaPeriodHolder3 != null || mediaPeriodQueue7.playing == mediaPeriodHolder3 || mediaPeriodHolder3.allRenderersInCorrectState) {
                            z9 = false;
                        } else {
                            TrackSelectorResult trackSelectorResult3 = mediaPeriodHolder3.trackSelectorResult;
                            int i7 = 0;
                            boolean z13 = false;
                            while (true) {
                                baseRendererArr2 = this.renderers;
                                if (i7 >= baseRendererArr2.length) {
                                    break;
                                }
                                BaseRenderer baseRenderer4 = baseRendererArr2[i7];
                                if (isRendererEnabled(baseRenderer4)) {
                                    SampleStream sampleStream3 = baseRenderer4.stream;
                                    SampleStream[] sampleStreamArr = mediaPeriodHolder3.sampleStreams;
                                    boolean z14 = sampleStream3 != sampleStreamArr[i7] ? z : false;
                                    if (!trackSelectorResult3.isRendererEnabled(i7) || z14) {
                                        if (!baseRenderer4.streamIsFinal) {
                                            ExoTrackSelection exoTrackSelection = trackSelectorResult3.selections[i7];
                                            int length = exoTrackSelection != null ? exoTrackSelection.length() : 0;
                                            Format[] formatArr = new Format[length];
                                            for (int i8 = 0; i8 < length; i8++) {
                                                formatArr[i8] = exoTrackSelection.getFormat(i8);
                                            }
                                            baseRenderer4.replaceStream(formatArr, sampleStreamArr[i7], mediaPeriodHolder3.getStartPositionRendererTime(), mediaPeriodHolder3.rendererPositionOffsetUs, mediaPeriodHolder3.info.id);
                                            boolean z15 = this.offloadSchedulingEnabled;
                                            if (z15 && z15) {
                                                this.offloadSchedulingEnabled = false;
                                                if (this.playbackInfo.sleepingForOffload) {
                                                    this.handler.sendEmptyMessage(2);
                                                }
                                            }
                                        } else if (baseRenderer4.isEnded()) {
                                            disableRenderer(i7);
                                        } else {
                                            z13 = z;
                                        }
                                        i7++;
                                    }
                                }
                                i7++;
                            }
                            z9 = false;
                            if (!z13) {
                                enableRenderers(new boolean[baseRendererArr2.length], this.queue.reading.getStartPositionRendererTime());
                            }
                        }
                        z10 = z9;
                        while (shouldPlayWhenReady() && !this.pendingPauseAtEndOfPeriod && (mediaPeriodHolder4 = (mediaPeriodQueue = this.queue).playing) != null && (mediaPeriodHolder5 = mediaPeriodHolder4.next) != null && this.rendererPositionUs >= mediaPeriodHolder5.getStartPositionRendererTime() && mediaPeriodHolder5.allRenderersInCorrectState) {
                            if (z10) {
                                maybeNotifyPlaybackInfoChanged();
                            }
                            advancePlayingPeriod = mediaPeriodQueue.advancePlayingPeriod();
                            advancePlayingPeriod.getClass();
                            if (this.playbackInfo.periodId.periodUid.equals(advancePlayingPeriod.info.id.periodUid)) {
                                MediaSource$MediaPeriodId mediaSource$MediaPeriodId = this.playbackInfo.periodId;
                                if (mediaSource$MediaPeriodId.adGroupIndex == -1) {
                                    MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = advancePlayingPeriod.info.id;
                                    if (mediaSource$MediaPeriodId2.adGroupIndex == -1 && mediaSource$MediaPeriodId.nextAdGroupIndex != mediaSource$MediaPeriodId2.nextAdGroupIndex) {
                                        z11 = z;
                                        MediaPeriodInfo mediaPeriodInfo3 = advancePlayingPeriod.info;
                                        MediaSource$MediaPeriodId mediaSource$MediaPeriodId3 = mediaPeriodInfo3.id;
                                        long j10 = mediaPeriodInfo3.startPositionUs;
                                        boolean z16 = z9;
                                        this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId3, j10, mediaPeriodInfo3.requestedContentPositionUs, j10, !z11, 0);
                                        resetPendingPauseAtEndOfPeriod();
                                        updatePlaybackPositions();
                                        if (this.playbackInfo.playbackState == 3) {
                                            startRenderers();
                                        }
                                        ?? r1 = mediaPeriodQueue.playing.trackSelectorResult;
                                        r9 = z16;
                                        while (true) {
                                            baseRendererArr = this.renderers;
                                            if (r9 < baseRendererArr.length) {
                                                if (r1.isRendererEnabled(r9)) {
                                                    baseRendererArr[r9].enableMayRenderStartOfStream();
                                                }
                                                r9++;
                                            }
                                        }
                                        z10 = z;
                                        z9 = z16;
                                    }
                                }
                            }
                            z11 = z9;
                            MediaPeriodInfo mediaPeriodInfo32 = advancePlayingPeriod.info;
                            MediaSource$MediaPeriodId mediaSource$MediaPeriodId32 = mediaPeriodInfo32.id;
                            long j102 = mediaPeriodInfo32.startPositionUs;
                            boolean z162 = z9;
                            this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId32, j102, mediaPeriodInfo32.requestedContentPositionUs, j102, !z11, 0);
                            resetPendingPauseAtEndOfPeriod();
                            updatePlaybackPositions();
                            if (this.playbackInfo.playbackState == 3) {
                            }
                            ?? r12 = mediaPeriodQueue.playing.trackSelectorResult;
                            r9 = z162;
                            while (true) {
                                baseRendererArr = this.renderers;
                                if (r9 < baseRendererArr.length) {
                                    break;
                                }
                                r9++;
                            }
                            z10 = z;
                            z9 = z162;
                        }
                        z2 = z9;
                        i = 3;
                        this.preloadConfiguration.getClass();
                    }
                    j = uptimeMillis;
                    z = z8;
                    MediaPeriodQueue mediaPeriodQueue72 = this.queue;
                    mediaPeriodHolder3 = mediaPeriodQueue72.reading;
                    if (mediaPeriodHolder3 != null) {
                    }
                    z9 = false;
                    z10 = z9;
                    while (shouldPlayWhenReady()) {
                        if (z10) {
                        }
                        advancePlayingPeriod = mediaPeriodQueue.advancePlayingPeriod();
                        advancePlayingPeriod.getClass();
                        if (this.playbackInfo.periodId.periodUid.equals(advancePlayingPeriod.info.id.periodUid)) {
                        }
                        z11 = z9;
                        MediaPeriodInfo mediaPeriodInfo322 = advancePlayingPeriod.info;
                        MediaSource$MediaPeriodId mediaSource$MediaPeriodId322 = mediaPeriodInfo322.id;
                        long j1022 = mediaPeriodInfo322.startPositionUs;
                        boolean z1622 = z9;
                        this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId322, j1022, mediaPeriodInfo322.requestedContentPositionUs, j1022, !z11, 0);
                        resetPendingPauseAtEndOfPeriod();
                        updatePlaybackPositions();
                        if (this.playbackInfo.playbackState == 3) {
                        }
                        ?? r122 = mediaPeriodQueue.playing.trackSelectorResult;
                        r9 = z1622;
                        while (true) {
                            baseRendererArr = this.renderers;
                            if (r9 < baseRendererArr.length) {
                            }
                            r9++;
                        }
                        z10 = z;
                        z9 = z1622;
                    }
                    z2 = z9;
                    i = 3;
                    this.preloadConfiguration.getClass();
                }
            }
            z8 = true;
            if (this.shouldContinueLoading) {
            }
            MediaPeriodQueue mediaPeriodQueue62 = this.queue;
            mediaPeriodHolder2 = mediaPeriodQueue62.reading;
            if (mediaPeriodHolder2 != null) {
            }
            j = uptimeMillis;
            z = z8;
            MediaPeriodQueue mediaPeriodQueue722 = this.queue;
            mediaPeriodHolder3 = mediaPeriodQueue722.reading;
            if (mediaPeriodHolder3 != null) {
            }
            z9 = false;
            z10 = z9;
            while (shouldPlayWhenReady()) {
            }
            z2 = z9;
            i = 3;
            this.preloadConfiguration.getClass();
        }
        int i9 = this.playbackInfo.playbackState;
        if (i9 == z || i9 == 4) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder16 = this.queue.playing;
        if (mediaPeriodHolder16 == null) {
            scheduleNextWork(j);
            return;
        }
        long j11 = j;
        Trace.beginSection("doSomeWork");
        updatePlaybackPositions();
        if (mediaPeriodHolder16.prepared) {
            this.clock.getClass();
            this.rendererPositionElapsedRealtimeUs = Util.msToUs(android.os.SystemClock.elapsedRealtime());
            mediaPeriodHolder16.mediaPeriod.discardBuffer(this.playbackInfo.positionUs - this.backBufferDurationUs);
            z3 = z;
            z4 = z3;
            int i10 = z2;
            while (true) {
                BaseRenderer[] baseRendererArr4 = this.renderers;
                if (i10 >= baseRendererArr4.length) {
                    break;
                }
                BaseRenderer baseRenderer5 = baseRendererArr4[i10];
                if (isRendererEnabled(baseRenderer5)) {
                    baseRenderer5.render(this.rendererPositionUs, this.rendererPositionElapsedRealtimeUs);
                    z4 = (z4 && baseRenderer5.isEnded()) ? true : z2;
                    boolean z17 = mediaPeriodHolder16.sampleStreams[i10] != baseRenderer5.stream ? true : z2;
                    boolean z18 = (z17 || ((z17 || !baseRenderer5.hasReadStreamToEnd()) ? z2 : true) || baseRenderer5.isReady() || baseRenderer5.isEnded()) ? true : z2;
                    maybeTriggerOnRendererReadyChanged(i10, z18);
                    z3 = (z3 && z18) ? true : z2;
                    if (!z18) {
                        maybeThrowRendererStreamError(i10);
                    }
                } else {
                    maybeTriggerOnRendererReadyChanged(i10, z2);
                }
                i10++;
            }
        } else {
            mediaPeriodHolder16.mediaPeriod.maybeThrowPrepareError();
            z3 = true;
            z4 = true;
        }
        long j12 = mediaPeriodHolder16.info.durationUs;
        boolean z19 = (z4 && mediaPeriodHolder16.prepared && (j12 == -9223372036854775807L || j12 <= this.playbackInfo.positionUs)) ? true : z2;
        if (z19 && this.pendingPauseAtEndOfPeriod) {
            this.pendingPauseAtEndOfPeriod = z2;
            setPlayWhenReadyInternal(z2, this.playbackInfo.playbackSuppressionReason, z2, 5);
        }
        if (!z19 || !mediaPeriodHolder16.info.isFinal) {
            PlaybackInfo playbackInfo3 = this.playbackInfo;
            if (playbackInfo3.playbackState == 2) {
                if (this.enabledRendererCount == 0) {
                    z6 = isTimelineReady();
                    j2 = j11;
                } else {
                    if (z3) {
                        if (playbackInfo3.isLoading) {
                            MediaPeriodQueue mediaPeriodQueue8 = this.queue;
                            long j13 = shouldUseLivePlaybackSpeedControl(playbackInfo3.timeline, mediaPeriodQueue8.playing.info.id) ? this.livePlaybackSpeedControl.currentTargetLiveOffsetUs : -9223372036854775807L;
                            MediaPeriodHolder mediaPeriodHolder17 = mediaPeriodQueue8.loading;
                            boolean z20 = (mediaPeriodHolder17.isFullyBuffered() && mediaPeriodHolder17.info.isFinal) ? true : z2;
                            boolean z21 = (!mediaPeriodHolder17.info.id.isAd() || mediaPeriodHolder17.prepared) ? z2 : true;
                            if (!z20 && !z21) {
                                long totalBufferedDurationUs = getTotalBufferedDurationUs(mediaPeriodHolder17.getBufferedPositionUs());
                                Timeline timeline2 = this.playbackInfo.timeline;
                                float f = this.mediaClock.getPlaybackParameters().speed;
                                boolean z22 = this.playbackInfo.playWhenReady;
                                boolean z23 = this.isRebuffering;
                                DefaultLoadControl defaultLoadControl = this.loadControl;
                                defaultLoadControl.getClass();
                                if (f == 1.0f) {
                                    j2 = j11;
                                } else {
                                    j2 = j11;
                                    totalBufferedDurationUs = Math.round(totalBufferedDurationUs / f);
                                }
                                long j14 = z23 ? defaultLoadControl.bufferForPlaybackAfterRebufferUs : defaultLoadControl.bufferForPlaybackUs;
                                if (j13 != -9223372036854775807L) {
                                    j14 = Math.min(j13 / 2, j14);
                                }
                                if (j14 > 0 && totalBufferedDurationUs < j14) {
                                    DefaultAllocator defaultAllocator2 = defaultLoadControl.allocator;
                                    synchronized (defaultAllocator2) {
                                        int i11 = defaultAllocator2.allocatedCount * defaultAllocator2.individualAllocationSize;
                                    }
                                }
                                z6 = true;
                            }
                        }
                        j2 = j11;
                        z6 = true;
                    } else {
                        j2 = j11;
                    }
                    z6 = z2;
                }
                if (z6) {
                    setState(i);
                    this.pendingRecoverableRendererError = null;
                    if (shouldPlayWhenReady()) {
                        updateRebufferingState(z2, z2);
                        DefaultMediaClock defaultMediaClock = this.mediaClock;
                        z5 = true;
                        defaultMediaClock.standaloneClockIsStarted = true;
                        defaultMediaClock.standaloneClock.start();
                        startRenderers();
                        if (this.playbackInfo.playbackState == 2) {
                            int i12 = z2;
                            while (true) {
                                BaseRenderer[] baseRendererArr5 = this.renderers;
                                if (i12 >= baseRendererArr5.length) {
                                    break;
                                }
                                if (isRendererEnabled(baseRendererArr5[i12]) && this.renderers[i12].stream == mediaPeriodHolder16.sampleStreams[i12]) {
                                    maybeThrowRendererStreamError(i12);
                                }
                                i12++;
                            }
                            PlaybackInfo playbackInfo4 = this.playbackInfo;
                            if (!playbackInfo4.isLoading && playbackInfo4.totalBufferedDurationUs < 500000 && isLoadingPossible(this.queue.loading)) {
                                z7 = z5;
                                if (z7) {
                                    this.playbackMaybeBecameStuckAtMs = -9223372036854775807L;
                                } else if (this.playbackMaybeBecameStuckAtMs == -9223372036854775807L) {
                                    this.clock.getClass();
                                    this.playbackMaybeBecameStuckAtMs = android.os.SystemClock.elapsedRealtime();
                                } else {
                                    this.clock.getClass();
                                    if (android.os.SystemClock.elapsedRealtime() - this.playbackMaybeBecameStuckAtMs >= 4000) {
                                        throw new IllegalStateException("Playback stuck buffering and not loading");
                                    }
                                }
                                boolean z24 = (shouldPlayWhenReady() || this.playbackInfo.playbackState != i) ? z2 : z5;
                                if (this.offloadSchedulingEnabled || !this.requestForRendererSleep || !z24) {
                                    z5 = z2;
                                }
                                playbackInfo = this.playbackInfo;
                                if (playbackInfo.sleepingForOffload != z5) {
                                    this.playbackInfo = new PlaybackInfo(playbackInfo.timeline, playbackInfo.periodId, playbackInfo.requestedContentPositionUs, playbackInfo.discontinuityStartPositionUs, playbackInfo.playbackState, playbackInfo.playbackError, playbackInfo.isLoading, playbackInfo.trackGroups, playbackInfo.trackSelectorResult, playbackInfo.staticMetadata, playbackInfo.loadingMediaPeriodId, playbackInfo.playWhenReady, playbackInfo.playWhenReadyChangeReason, playbackInfo.playbackSuppressionReason, playbackInfo.playbackParameters, playbackInfo.bufferedPositionUs, playbackInfo.totalBufferedDurationUs, playbackInfo.positionUs, playbackInfo.positionUpdateTimeMs, z5);
                                }
                                this.requestForRendererSleep = z2;
                                if (!z5 && (i2 = this.playbackInfo.playbackState) != 4 && (z24 || i2 == 2 || (i2 == i && this.enabledRendererCount != 0))) {
                                    scheduleNextWork(j2);
                                }
                                Trace.endSection();
                            }
                        }
                        z7 = z2;
                        if (z7) {
                        }
                        if (shouldPlayWhenReady()) {
                        }
                        if (this.offloadSchedulingEnabled) {
                        }
                        z5 = z2;
                        playbackInfo = this.playbackInfo;
                        if (playbackInfo.sleepingForOffload != z5) {
                        }
                        this.requestForRendererSleep = z2;
                        if (!z5) {
                            scheduleNextWork(j2);
                        }
                        Trace.endSection();
                    }
                }
            } else {
                j2 = j11;
            }
            z5 = true;
            if (this.playbackInfo.playbackState == i && (this.enabledRendererCount != 0 ? !z3 : !isTimelineReady())) {
                updateRebufferingState(shouldPlayWhenReady(), z2);
                setState(2);
                if (this.isRebuffering) {
                    for (MediaPeriodHolder mediaPeriodHolder18 = this.queue.playing; mediaPeriodHolder18 != null; mediaPeriodHolder18 = mediaPeriodHolder18.next) {
                        ExoTrackSelection[] exoTrackSelectionArr = mediaPeriodHolder18.trackSelectorResult.selections;
                        int length2 = exoTrackSelectionArr.length;
                        for (?? r92 = z2; r92 < length2; r92++) {
                            ExoTrackSelection exoTrackSelection2 = exoTrackSelectionArr[r92];
                            if (exoTrackSelection2 != null) {
                                exoTrackSelection2.onRebuffer();
                            }
                        }
                    }
                    DefaultLivePlaybackSpeedControl defaultLivePlaybackSpeedControl = this.livePlaybackSpeedControl;
                    long j15 = defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs;
                    if (j15 != -9223372036854775807L) {
                        long j16 = j15 + defaultLivePlaybackSpeedControl.targetLiveOffsetRebufferDeltaUs;
                        defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs = j16;
                        long j17 = defaultLivePlaybackSpeedControl.maxTargetLiveOffsetUs;
                        if (j17 != -9223372036854775807L && j16 > j17) {
                            defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs = j17;
                        }
                        defaultLivePlaybackSpeedControl.lastPlaybackSpeedUpdateMs = -9223372036854775807L;
                    }
                }
                stopRenderers();
            }
            if (this.playbackInfo.playbackState == 2) {
            }
            z7 = z2;
            if (z7) {
            }
            if (shouldPlayWhenReady()) {
            }
            if (this.offloadSchedulingEnabled) {
            }
            z5 = z2;
            playbackInfo = this.playbackInfo;
            if (playbackInfo.sleepingForOffload != z5) {
            }
            this.requestForRendererSleep = z2;
            if (!z5) {
            }
            Trace.endSection();
        }
        setState(4);
        stopRenderers();
        j2 = j11;
        z5 = true;
        if (this.playbackInfo.playbackState == 2) {
        }
        z7 = z2;
        if (z7) {
        }
        if (shouldPlayWhenReady()) {
        }
        if (this.offloadSchedulingEnabled) {
        }
        z5 = z2;
        playbackInfo = this.playbackInfo;
        if (playbackInfo.sleepingForOffload != z5) {
        }
        this.requestForRendererSleep = z2;
        if (!z5) {
        }
        Trace.endSection();
    }

    public final void enableRenderers(boolean[] zArr, long j) {
        BaseRenderer[] baseRendererArr;
        Set set;
        int i;
        MediaPeriodQueue mediaPeriodQueue;
        MediaPeriodHolder mediaPeriodHolder;
        TrackSelectorResult trackSelectorResult;
        Set set2;
        int i2;
        MediaClock mediaClock;
        MediaPeriodQueue mediaPeriodQueue2 = this.queue;
        MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodQueue2.reading;
        TrackSelectorResult trackSelectorResult2 = mediaPeriodHolder2.trackSelectorResult;
        int i3 = 0;
        while (true) {
            baseRendererArr = this.renderers;
            int length = baseRendererArr.length;
            set = this.renderersToReset;
            if (i3 >= length) {
                break;
            }
            if (!trackSelectorResult2.isRendererEnabled(i3) && set.remove(baseRendererArr[i3])) {
                baseRendererArr[i3].reset();
            }
            i3++;
        }
        int i4 = 0;
        while (i4 < baseRendererArr.length) {
            if (trackSelectorResult2.isRendererEnabled(i4)) {
                boolean z = zArr[i4];
                BaseRenderer baseRenderer = baseRendererArr[i4];
                if (!isRendererEnabled(baseRenderer)) {
                    MediaPeriodHolder mediaPeriodHolder3 = mediaPeriodQueue2.reading;
                    boolean z2 = mediaPeriodHolder3 == mediaPeriodQueue2.playing;
                    TrackSelectorResult trackSelectorResult3 = mediaPeriodHolder3.trackSelectorResult;
                    RendererConfiguration rendererConfiguration = trackSelectorResult3.rendererConfigurations[i4];
                    ExoTrackSelection exoTrackSelection = trackSelectorResult3.selections[i4];
                    if (exoTrackSelection != null) {
                        mediaPeriodQueue = mediaPeriodQueue2;
                        i2 = exoTrackSelection.length();
                    } else {
                        mediaPeriodQueue = mediaPeriodQueue2;
                        i2 = 0;
                    }
                    Format[] formatArr = new Format[i2];
                    trackSelectorResult = trackSelectorResult2;
                    for (int i5 = 0; i5 < i2; i5++) {
                        formatArr[i5] = exoTrackSelection.getFormat(i5);
                    }
                    boolean z3 = shouldPlayWhenReady() && this.playbackInfo.playbackState == 3;
                    boolean z4 = !z && z3;
                    this.enabledRendererCount++;
                    set.add(baseRenderer);
                    SampleStream sampleStream = mediaPeriodHolder3.sampleStreams[i4];
                    mediaPeriodHolder = mediaPeriodHolder2;
                    boolean z5 = z3;
                    long j2 = mediaPeriodHolder3.rendererPositionOffsetUs;
                    MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder3.info;
                    Log.checkState(baseRenderer.state == 0);
                    baseRenderer.configuration = rendererConfiguration;
                    baseRenderer.state = 1;
                    baseRenderer.onEnabled(z4, z2);
                    boolean z6 = z2;
                    i = i4;
                    set2 = set;
                    baseRenderer.replaceStream(formatArr, sampleStream, j, j2, mediaPeriodInfo.id);
                    baseRenderer.streamIsFinal = false;
                    baseRenderer.lastResetPositionUs = j;
                    baseRenderer.readingPositionUs = j;
                    baseRenderer.onPositionReset(j, z4);
                    baseRenderer.handleMessage(11, new AnonymousClass1());
                    DefaultMediaClock defaultMediaClock = this.mediaClock;
                    defaultMediaClock.getClass();
                    MediaClock mediaClock2 = baseRenderer.getMediaClock();
                    if (mediaClock2 != null && mediaClock2 != (mediaClock = defaultMediaClock.rendererClock)) {
                        if (mediaClock != null) {
                            throw new ExoPlaybackException(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
                        }
                        defaultMediaClock.rendererClock = mediaClock2;
                        defaultMediaClock.rendererClockSource = baseRenderer;
                        ((MediaCodecAudioRenderer) mediaClock2).setPlaybackParameters(defaultMediaClock.standaloneClock.playbackParameters);
                    }
                    if (z5 && z6) {
                        Log.checkState(baseRenderer.state == 1);
                        baseRenderer.state = 2;
                        baseRenderer.onStarted();
                    }
                    i4 = i + 1;
                    set = set2;
                    mediaPeriodQueue2 = mediaPeriodQueue;
                    trackSelectorResult2 = trackSelectorResult;
                    mediaPeriodHolder2 = mediaPeriodHolder;
                }
            }
            i = i4;
            mediaPeriodQueue = mediaPeriodQueue2;
            mediaPeriodHolder = mediaPeriodHolder2;
            trackSelectorResult = trackSelectorResult2;
            set2 = set;
            i4 = i + 1;
            set = set2;
            mediaPeriodQueue2 = mediaPeriodQueue;
            trackSelectorResult2 = trackSelectorResult;
            mediaPeriodHolder2 = mediaPeriodHolder;
        }
        mediaPeriodHolder2.allRenderersInCorrectState = true;
    }

    public final long getLiveOffsetUs(Timeline timeline, Object obj, long j) {
        Timeline.Period period = this.period;
        int i = timeline.getPeriodByUid(obj, period).windowIndex;
        Timeline.Window window = this.window;
        timeline.getWindow(i, window);
        if (window.windowStartTimeMs == -9223372036854775807L || !window.isLive() || !window.isDynamic) {
            return -9223372036854775807L;
        }
        long j2 = window.elapsedRealtimeEpochOffsetMs;
        return Util.msToUs((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + android.os.SystemClock.elapsedRealtime()) - window.windowStartTimeMs) - (j + period.positionInWindowUs);
    }

    public final Pair getPlaceholderFirstMediaPeriodPositionUs(Timeline timeline) {
        if (timeline.isEmpty()) {
            return Pair.create(PlaybackInfo.PLACEHOLDER_MEDIA_PERIOD_ID, 0L);
        }
        Pair periodPositionUs = timeline.getPeriodPositionUs(this.window, this.period, timeline.getFirstWindowIndex(this.shuffleModeEnabled), -9223372036854775807L);
        MediaSource$MediaPeriodId resolveMediaPeriodIdForAdsAfterPeriodPositionChange = this.queue.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(timeline, periodPositionUs.first, 0L);
        long longValue = ((Long) periodPositionUs.second).longValue();
        if (resolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
            Object obj = resolveMediaPeriodIdForAdsAfterPeriodPositionChange.periodUid;
            Timeline.Period period = this.period;
            timeline.getPeriodByUid(obj, period);
            longValue = resolveMediaPeriodIdForAdsAfterPeriodPositionChange.adIndexInAdGroup == period.getFirstAdIndexToPlay(resolveMediaPeriodIdForAdsAfterPeriodPositionChange.adGroupIndex) ? period.adPlaybackState.adResumePositionUs : 0L;
        }
        return Pair.create(resolveMediaPeriodIdForAdsAfterPeriodPositionChange, Long.valueOf(longValue));
    }

    public final long getTotalBufferedDurationUs(long j) {
        MediaPeriodHolder mediaPeriodHolder = this.queue.loading;
        if (mediaPeriodHolder == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.rendererPositionUs - mediaPeriodHolder.rendererPositionOffsetUs));
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    public final void handleContinueLoadingRequested(MediaPeriod mediaPeriod) {
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        MediaPeriodHolder mediaPeriodHolder = mediaPeriodQueue.loading;
        if (mediaPeriodHolder == null || mediaPeriodHolder.mediaPeriod != mediaPeriod) {
            MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodQueue.preloading;
            if (mediaPeriodHolder2 == null || mediaPeriodHolder2.mediaPeriod != mediaPeriod) {
                return;
            }
            maybeContinuePreloading();
            return;
        }
        long j = this.rendererPositionUs;
        if (mediaPeriodHolder != null) {
            Log.checkState(mediaPeriodHolder.next == null);
            if (mediaPeriodHolder.prepared) {
                mediaPeriodHolder.mediaPeriod.reevaluateBuffer(j - mediaPeriodHolder.rendererPositionOffsetUs);
            }
        }
        maybeContinueLoading();
    }

    public final void handleIoException(int i, IOException iOException) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, iOException, i);
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        if (mediaPeriodHolder != null) {
            exoPlaybackException = exoPlaybackException.copyWithMediaPeriodId(mediaPeriodHolder.info.id);
        }
        Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackException);
        stopInternal(false, false);
        this.playbackInfo = this.playbackInfo.copyWithPlaybackError(exoPlaybackException);
    }

    public final void handleLoadingMediaPeriodChanged(boolean z) {
        MediaPeriodHolder mediaPeriodHolder = this.queue.loading;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = mediaPeriodHolder == null ? this.playbackInfo.periodId : mediaPeriodHolder.info.id;
        boolean equals = this.playbackInfo.loadingMediaPeriodId.equals(mediaSource$MediaPeriodId);
        if (!equals) {
            this.playbackInfo = this.playbackInfo.copyWithLoadingMediaPeriodId(mediaSource$MediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        playbackInfo.bufferedPositionUs = mediaPeriodHolder == null ? playbackInfo.positionUs : mediaPeriodHolder.getBufferedPositionUs();
        PlaybackInfo playbackInfo2 = this.playbackInfo;
        playbackInfo2.totalBufferedDurationUs = getTotalBufferedDurationUs(playbackInfo2.bufferedPositionUs);
        if ((!equals || z) && mediaPeriodHolder != null && mediaPeriodHolder.prepared) {
            updateLoadControlTrackSelection(mediaPeriodHolder.trackSelectorResult);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:214:0x01e4, code lost:
    
        if (r5.getAdState(r6, r8) != 2) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x01e6, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x01f5, code lost:
    
        if (r5.isServerSideInsertedAdGroup(r3.adGroupIndex) != false) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0228  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.media3.common.Timeline$Period] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.media3.common.Timeline] */
    /* JADX WARN: Type inference failed for: r26v22 */
    /* JADX WARN: Type inference failed for: r26v29 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.media3.common.Timeline] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r41v0, types: [androidx.media3.common.Timeline, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMediaSourceListInfoRefreshed(Timeline timeline, boolean z) {
        long j;
        int i;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId;
        long j2;
        int i2;
        long j3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        long j4;
        long j5;
        PositionUpdateForPlaylistChange positionUpdateForPlaylistChange;
        int i4;
        int i5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j6;
        SeekPosition seekPosition;
        boolean z10;
        int i6;
        Object obj;
        ?? r2;
        int i7;
        ?? r26;
        long j7;
        long j8;
        long j9;
        long j10;
        boolean z11;
        long j11;
        boolean z12;
        int i8;
        long j12;
        PlaybackInfo playbackInfo = this.playbackInfo;
        SeekPosition seekPosition2 = this.pendingInitialSeekPosition;
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        int i9 = this.repeatMode;
        boolean z13 = this.shuffleModeEnabled;
        Timeline.Window window = this.window;
        ?? r15 = this.period;
        if (timeline.isEmpty()) {
            r26 = 1;
            j = -9223372036854775807L;
            positionUpdateForPlaylistChange = new PositionUpdateForPlaylistChange(PlaybackInfo.PLACEHOLDER_MEDIA_PERIOD_ID, 0L, -9223372036854775807L, false, true, false);
            j2 = 0;
            i = -1;
        } else {
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = playbackInfo.periodId;
            Object obj2 = mediaSource$MediaPeriodId2.periodUid;
            ?? r22 = playbackInfo.timeline;
            boolean z14 = r22.isEmpty() || r22.getPeriodByUid(mediaSource$MediaPeriodId2.periodUid, r15).isPlaceholder;
            j = (playbackInfo.periodId.isAd() || z14) ? playbackInfo.requestedContentPositionUs : playbackInfo.positionUs;
            if (seekPosition2 != null) {
                i = -1;
                Pair resolveSeekPositionUs = resolveSeekPositionUs(timeline, seekPosition2, true, i9, z13, window, r15);
                if (resolveSeekPositionUs == null) {
                    i5 = timeline.getFirstWindowIndex(z13);
                    j3 = j;
                    z9 = true;
                    z7 = false;
                    z8 = false;
                } else {
                    if (seekPosition2.windowPositionUs == -9223372036854775807L) {
                        i5 = timeline.getPeriodByUid(resolveSeekPositionUs.first, r15).windowIndex;
                        j3 = j;
                        z6 = false;
                    } else {
                        obj2 = resolveSeekPositionUs.first;
                        j3 = ((Long) resolveSeekPositionUs.second).longValue();
                        i5 = -1;
                        z6 = true;
                    }
                    z7 = z6;
                    z8 = playbackInfo.playbackState == 4;
                    z9 = false;
                }
                z3 = z9;
                z4 = z7;
                z2 = z8;
                mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                j2 = 0;
                i2 = i5;
            } else {
                i = -1;
                if (playbackInfo.timeline.isEmpty()) {
                    i3 = timeline.getFirstWindowIndex(z13);
                } else if (timeline.getIndexOfPeriod(obj2) == -1) {
                    int resolveSubsequentPeriod = resolveSubsequentPeriod(window, r15, i9, z13, obj2, playbackInfo.timeline, timeline);
                    if (resolveSubsequentPeriod == -1) {
                        resolveSubsequentPeriod = timeline.getFirstWindowIndex(z13);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    i2 = resolveSubsequentPeriod;
                    z3 = z5;
                    j3 = j;
                    mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                    j2 = 0;
                    z2 = false;
                    z4 = false;
                } else if (j == -9223372036854775807L) {
                    i3 = timeline.getPeriodByUid(obj2, r15).windowIndex;
                } else if (z14) {
                    mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                    playbackInfo.timeline.getPeriodByUid(mediaSource$MediaPeriodId.periodUid, r15);
                    if (playbackInfo.timeline.getWindow(r15.windowIndex, window, 0L).firstPeriodIndex == playbackInfo.timeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid)) {
                        j2 = 0;
                        Pair periodPositionUs = timeline.getPeriodPositionUs(window, r15, timeline.getPeriodByUid(obj2, r15).windowIndex, j + r15.positionInWindowUs);
                        obj2 = periodPositionUs.first;
                        j3 = ((Long) periodPositionUs.second).longValue();
                    } else {
                        j2 = 0;
                        j3 = j;
                    }
                    i2 = -1;
                    z2 = false;
                    z3 = false;
                    z4 = true;
                } else {
                    mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                    j2 = 0;
                    i2 = -1;
                    j3 = j;
                    z2 = false;
                    z3 = false;
                    z4 = false;
                }
                i2 = i3;
                j3 = j;
                mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                j2 = 0;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if (i2 != i) {
                Pair periodPositionUs2 = timeline.getPeriodPositionUs(window, r15, i2, -9223372036854775807L);
                obj2 = periodPositionUs2.first;
                j3 = ((Long) periodPositionUs2.second).longValue();
                j4 = -9223372036854775807L;
            } else {
                j4 = j3;
            }
            MediaSource$MediaPeriodId resolveMediaPeriodIdForAdsAfterPeriodPositionChange = mediaPeriodQueue.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(timeline, obj2, j3);
            int i10 = resolveMediaPeriodIdForAdsAfterPeriodPositionChange.nextAdGroupIndex;
            boolean z15 = mediaSource$MediaPeriodId.periodUid.equals(obj2) && !mediaSource$MediaPeriodId.isAd() && !resolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd() && (i10 == i || ((i4 = mediaSource$MediaPeriodId.nextAdGroupIndex) != i && i10 >= i4));
            Timeline.Period periodByUid = timeline.getPeriodByUid(obj2, r15);
            if (!z14 && j == j4 && mediaSource$MediaPeriodId.periodUid.equals(resolveMediaPeriodIdForAdsAfterPeriodPositionChange.periodUid)) {
                if (mediaSource$MediaPeriodId.isAd()) {
                    int i11 = mediaSource$MediaPeriodId.adGroupIndex;
                    if (periodByUid.isServerSideInsertedAdGroup(i11)) {
                        int i12 = mediaSource$MediaPeriodId.adIndexInAdGroup;
                        if (periodByUid.getAdState(i11, i12) != 4) {
                        }
                    }
                }
                if (resolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
                }
                boolean z16 = false;
                if (!z15 || z16) {
                    resolveMediaPeriodIdForAdsAfterPeriodPositionChange = mediaSource$MediaPeriodId;
                }
                if (resolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
                    j5 = j3;
                } else if (resolveMediaPeriodIdForAdsAfterPeriodPositionChange.equals(mediaSource$MediaPeriodId)) {
                    j5 = playbackInfo.positionUs;
                } else {
                    timeline.getPeriodByUid(resolveMediaPeriodIdForAdsAfterPeriodPositionChange.periodUid, r15);
                    j5 = resolveMediaPeriodIdForAdsAfterPeriodPositionChange.adIndexInAdGroup == r15.getFirstAdIndexToPlay(resolveMediaPeriodIdForAdsAfterPeriodPositionChange.adGroupIndex) ? r15.adPlaybackState.adResumePositionUs : j2;
                }
                positionUpdateForPlaylistChange = new PositionUpdateForPlaylistChange(resolveMediaPeriodIdForAdsAfterPeriodPositionChange, j5, j4, z2, z3, z4);
            }
            boolean z162 = false;
            if (!z15) {
            }
            resolveMediaPeriodIdForAdsAfterPeriodPositionChange = mediaSource$MediaPeriodId;
            if (resolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
            }
            positionUpdateForPlaylistChange = new PositionUpdateForPlaylistChange(resolveMediaPeriodIdForAdsAfterPeriodPositionChange, j5, j4, z2, z3, z4);
        }
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId3 = positionUpdateForPlaylistChange.periodId;
        long j13 = positionUpdateForPlaylistChange.requestedContentPositionUs;
        boolean z17 = positionUpdateForPlaylistChange.forceBufferingState;
        long j14 = positionUpdateForPlaylistChange.periodPositionUs;
        boolean z18 = i;
        boolean z19 = (this.playbackInfo.periodId.equals(mediaSource$MediaPeriodId3) && j14 == this.playbackInfo.positionUs) ? false : true;
        try {
            if (positionUpdateForPlaylistChange.endPlayback) {
                try {
                    if (this.playbackInfo.playbackState != 1) {
                        i7 = 4;
                        try {
                            setState(4);
                        } catch (Throwable th) {
                            th = th;
                            z18 = 1;
                            j6 = j14;
                            i6 = 4;
                            j = j13;
                            seekPosition = null;
                            z10 = false;
                            PlaybackInfo playbackInfo2 = this.playbackInfo;
                            updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaSource$MediaPeriodId3, playbackInfo2.timeline, playbackInfo2.periodId, !positionUpdateForPlaylistChange.setTargetLiveOffset ? j6 : -9223372036854775807L, false);
                            if (!z19) {
                            }
                            PlaybackInfo playbackInfo3 = this.playbackInfo;
                            obj = playbackInfo3.periodId.periodUid;
                            Timeline timeline2 = playbackInfo3.timeline;
                            if (z19) {
                            }
                            z18 = z10;
                            long j15 = this.playbackInfo.discontinuityStartPositionUs;
                            if (timeline.getIndexOfPeriod(obj) != -1) {
                            }
                            this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId3, j6, j, j15, z18, i6);
                            resetPendingPauseAtEndOfPeriod();
                            resolvePendingMessagePositions(timeline, this.playbackInfo.timeline);
                            this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline);
                            if (!timeline.isEmpty()) {
                            }
                            handleLoadingMediaPeriodChanged(z10);
                            this.handler.sendEmptyMessage(2);
                            throw th;
                        }
                    } else {
                        i7 = 4;
                    }
                    r2 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    r2 = 0;
                    i7 = 4;
                    j6 = j14;
                    i6 = i7;
                    j = j13;
                    z18 = 1;
                    seekPosition = null;
                    z10 = r2;
                    PlaybackInfo playbackInfo22 = this.playbackInfo;
                    updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaSource$MediaPeriodId3, playbackInfo22.timeline, playbackInfo22.periodId, !positionUpdateForPlaylistChange.setTargetLiveOffset ? j6 : -9223372036854775807L, false);
                    if (!z19 || j != this.playbackInfo.requestedContentPositionUs) {
                        PlaybackInfo playbackInfo32 = this.playbackInfo;
                        obj = playbackInfo32.periodId.periodUid;
                        Timeline timeline22 = playbackInfo32.timeline;
                        if (z19 || !z || timeline22.isEmpty() || timeline22.getPeriodByUid(obj, this.period).isPlaceholder) {
                            z18 = z10;
                        }
                        long j152 = this.playbackInfo.discontinuityStartPositionUs;
                        if (timeline.getIndexOfPeriod(obj) != -1) {
                            i6 = 3;
                        }
                        this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId3, j6, j, j152, z18, i6);
                    }
                    resetPendingPauseAtEndOfPeriod();
                    resolvePendingMessagePositions(timeline, this.playbackInfo.timeline);
                    this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline);
                    if (!timeline.isEmpty()) {
                        this.pendingInitialSeekPosition = seekPosition;
                    }
                    handleLoadingMediaPeriodChanged(z10);
                    this.handler.sendEmptyMessage(2);
                    throw th;
                }
                try {
                    resetInternal(false, false, false, true);
                } catch (Throwable th3) {
                    th = th3;
                    j6 = j14;
                    i6 = i7;
                    j = j13;
                    z18 = 1;
                    seekPosition = null;
                    z10 = r2;
                    PlaybackInfo playbackInfo222 = this.playbackInfo;
                    updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaSource$MediaPeriodId3, playbackInfo222.timeline, playbackInfo222.periodId, !positionUpdateForPlaylistChange.setTargetLiveOffset ? j6 : -9223372036854775807L, false);
                    if (!z19) {
                    }
                    PlaybackInfo playbackInfo322 = this.playbackInfo;
                    obj = playbackInfo322.periodId.periodUid;
                    Timeline timeline222 = playbackInfo322.timeline;
                    if (z19) {
                    }
                    z18 = z10;
                    long j1522 = this.playbackInfo.discontinuityStartPositionUs;
                    if (timeline.getIndexOfPeriod(obj) != -1) {
                    }
                    this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId3, j6, j, j1522, z18, i6);
                    resetPendingPauseAtEndOfPeriod();
                    resolvePendingMessagePositions(timeline, this.playbackInfo.timeline);
                    this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline);
                    if (!timeline.isEmpty()) {
                    }
                    handleLoadingMediaPeriodChanged(z10);
                    this.handler.sendEmptyMessage(2);
                    throw th;
                }
            } else {
                r2 = 0;
                i7 = 4;
            }
            BaseRenderer[] baseRendererArr = this.renderers;
            int length = baseRendererArr.length;
            while (r2 < length) {
                BaseRenderer baseRenderer = baseRendererArr[r2];
                Timeline timeline3 = baseRenderer.timeline;
                j = Util.SDK_INT;
                if (!Objects.equals(timeline3, timeline)) {
                    baseRenderer.timeline = timeline;
                }
                r2++;
            }
            try {
                if (z19) {
                    long j16 = j14;
                    j = j13;
                    z11 = true;
                    z12 = false;
                    i8 = 4;
                    j12 = j16;
                    if (!timeline.isEmpty()) {
                        for (MediaPeriodHolder mediaPeriodHolder = this.queue.playing; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.next) {
                            if (mediaPeriodHolder.info.id.equals(mediaSource$MediaPeriodId3)) {
                                mediaPeriodHolder.info = this.queue.getUpdatedMediaPeriodInfo(timeline, mediaPeriodHolder.info);
                                mediaPeriodHolder.updateClipping();
                            }
                        }
                        MediaPeriodQueue mediaPeriodQueue2 = this.queue;
                        j12 = seekToPeriodPosition(mediaSource$MediaPeriodId3, j16, mediaPeriodQueue2.playing != mediaPeriodQueue2.reading, z17);
                    }
                } else {
                    try {
                        MediaPeriodQueue mediaPeriodQueue3 = this.queue;
                        long j17 = this.rendererPositionUs;
                        try {
                            MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodQueue3.reading;
                            if (mediaPeriodHolder2 == null) {
                                j = j13;
                                j8 = j2;
                                z11 = true;
                                j11 = j14;
                            } else {
                                j = j13;
                                try {
                                    j8 = mediaPeriodHolder2.rendererPositionOffsetUs;
                                    if (mediaPeriodHolder2.prepared) {
                                        int i13 = 0;
                                        while (true) {
                                            BaseRenderer[] baseRendererArr2 = this.renderers;
                                            if (i13 >= baseRendererArr2.length) {
                                                break;
                                            }
                                            try {
                                                if (isRendererEnabled(baseRendererArr2[i13])) {
                                                    BaseRenderer baseRenderer2 = baseRendererArr2[i13];
                                                    if (baseRenderer2.stream == mediaPeriodHolder2.sampleStreams[i13]) {
                                                        j7 = j14;
                                                        try {
                                                            long j18 = baseRenderer2.readingPositionUs;
                                                            if (j18 == Long.MIN_VALUE) {
                                                                j8 = Long.MIN_VALUE;
                                                                j10 = j7;
                                                                break;
                                                            } else {
                                                                j8 = Math.max(j18, j8);
                                                                j9 = j7;
                                                                i13++;
                                                                j14 = j9;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            z18 = 1;
                                                            r26 = j7;
                                                            r15 = 0;
                                                            i6 = 4;
                                                            seekPosition = null;
                                                            z10 = r15;
                                                            j6 = r26;
                                                            PlaybackInfo playbackInfo2222 = this.playbackInfo;
                                                            updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaSource$MediaPeriodId3, playbackInfo2222.timeline, playbackInfo2222.periodId, !positionUpdateForPlaylistChange.setTargetLiveOffset ? j6 : -9223372036854775807L, false);
                                                            if (!z19) {
                                                            }
                                                            PlaybackInfo playbackInfo3222 = this.playbackInfo;
                                                            obj = playbackInfo3222.periodId.periodUid;
                                                            Timeline timeline2222 = playbackInfo3222.timeline;
                                                            if (z19) {
                                                            }
                                                            z18 = z10;
                                                            long j15222 = this.playbackInfo.discontinuityStartPositionUs;
                                                            if (timeline.getIndexOfPeriod(obj) != -1) {
                                                            }
                                                            this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId3, j6, j, j15222, z18, i6);
                                                            resetPendingPauseAtEndOfPeriod();
                                                            resolvePendingMessagePositions(timeline, this.playbackInfo.timeline);
                                                            this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline);
                                                            if (!timeline.isEmpty()) {
                                                            }
                                                            handleLoadingMediaPeriodChanged(z10);
                                                            this.handler.sendEmptyMessage(2);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                j9 = j14;
                                                i13++;
                                                j14 = j9;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                j7 = j14;
                                            }
                                        }
                                    }
                                    j10 = j14;
                                    z11 = true;
                                    j11 = j10;
                                } catch (Throwable th6) {
                                    th = th6;
                                    j7 = j14;
                                }
                            }
                            z12 = false;
                            i8 = 4;
                            j12 = j11;
                            if (!mediaPeriodQueue3.updateQueuedPeriods(timeline, j17, j8)) {
                                seekToCurrentPosition(false);
                                j12 = j11;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            j7 = j14;
                            j = j13;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        r26 = j14;
                        j = j13;
                        z18 = 1;
                    }
                }
                PlaybackInfo playbackInfo4 = this.playbackInfo;
                updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaSource$MediaPeriodId3, playbackInfo4.timeline, playbackInfo4.periodId, positionUpdateForPlaylistChange.setTargetLiveOffset ? j12 : -9223372036854775807L, false);
                if (z19 || j != this.playbackInfo.requestedContentPositionUs) {
                    PlaybackInfo playbackInfo5 = this.playbackInfo;
                    Object obj3 = playbackInfo5.periodId.periodUid;
                    Timeline timeline4 = playbackInfo5.timeline;
                    if (!z19 || !z || timeline4.isEmpty() || timeline4.getPeriodByUid(obj3, this.period).isPlaceholder) {
                        z11 = z12;
                    }
                    long j19 = this.playbackInfo.discontinuityStartPositionUs;
                    if (timeline.getIndexOfPeriod(obj3) != -1) {
                        i8 = 3;
                    }
                    this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId3, j12, j, j19, z11, i8);
                }
                resetPendingPauseAtEndOfPeriod();
                resolvePendingMessagePositions(timeline, this.playbackInfo.timeline);
                this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline);
                if (!timeline.isEmpty()) {
                    this.pendingInitialSeekPosition = null;
                }
                handleLoadingMediaPeriodChanged(z12);
                this.handler.sendEmptyMessage(2);
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j6 = j14;
            j = j13;
            z18 = 1;
            seekPosition = null;
            z10 = false;
            i6 = 4;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        MediaPeriodHolder mediaPeriodHolder;
        int i;
        MediaPeriodHolder mediaPeriodHolder2;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    setPlayWhenReadyInternal(z, i3 >> 4, true, i3 & 15);
                    break;
                case 2:
                    doSomeWork();
                    break;
                case 3:
                    seekToInternal((SeekPosition) message.obj);
                    break;
                case 4:
                    setPlaybackParametersInternal((PlaybackParameters) message.obj);
                    break;
                case OffsetKt.Right /* 5 */:
                    this.seekParameters = (SeekParameters) message.obj;
                    break;
                case OffsetKt.End /* 6 */:
                    stopInternal(false, true);
                    break;
                case 7:
                    releaseInternal();
                    return true;
                case 8:
                    handlePeriodPrepared((MediaPeriod) message.obj);
                    break;
                case OffsetKt.Start /* 9 */:
                    handleContinueLoadingRequested((MediaPeriod) message.obj);
                    break;
                case OffsetKt.Left /* 10 */:
                    reselectTracksInternal();
                    break;
                case 11:
                    setRepeatModeInternal(message.arg1);
                    break;
                case 12:
                    setShuffleModeEnabledInternal(message.arg1 != 0);
                    break;
                case 13:
                    setForegroundModeInternal(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    PlayerMessage playerMessage = (PlayerMessage) message.obj;
                    playerMessage.getClass();
                    sendMessageToTarget(playerMessage);
                    break;
                case OffsetKt.Horizontal /* 15 */:
                    sendMessageToTargetThread((PlayerMessage) message.obj);
                    break;
                case 16:
                    PlaybackParameters playbackParameters = (PlaybackParameters) message.obj;
                    handlePlaybackParameters(playbackParameters, playbackParameters.speed, true, false);
                    break;
                case 17:
                    setMediaItemsInternal((MediaSourceListUpdateMessage) message.obj);
                    break;
                case 18:
                    addMediaItemsInternal((MediaSourceListUpdateMessage) message.obj, message.arg1);
                    break;
                case 19:
                    moveMediaItemsInternal((MoveMediaItemsMessage) message.obj);
                    break;
                case 20:
                    removeMediaItemsInternal(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    setShuffleOrderInternal((ShuffleOrder) message.obj);
                    break;
                case 22:
                    mediaSourceListUpdateRequestedInternal();
                    break;
                case 23:
                    setPauseAtEndOfWindowInternal(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    reselectTracksInternal();
                    seekToCurrentPosition(true);
                    break;
                case 26:
                    reselectTracksInternal();
                    seekToCurrentPosition(true);
                    break;
                case 27:
                    updateMediaSourcesWithMediaItemsInternal(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    setPreloadConfigurationInternal((ExoPlayer.PreloadConfiguration) message.obj);
                    break;
                case 29:
                    prepareInternal();
                    break;
            }
        } catch (ParserException e) {
            boolean z2 = e.contentIsMalformed;
            int i4 = e.dataType;
            if (i4 == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (i4 == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                handleIoException(r3, e);
            }
            r3 = i2;
            handleIoException(r3, e);
        } catch (DataSourceException e2) {
            handleIoException(e2.reason, e2);
        } catch (ExoPlaybackException e3) {
            e = e3;
            int i5 = e.type;
            MediaPeriodQueue mediaPeriodQueue = this.queue;
            if (i5 == 1 && (mediaPeriodHolder2 = mediaPeriodQueue.reading) != null) {
                e = e.copyWithMediaPeriodId(mediaPeriodHolder2.info.id);
            }
            if (e.isRecoverable && (this.pendingRecoverableRendererError == null || (i = e.errorCode) == 5004 || i == 5003)) {
                Log.w("ExoPlayerImplInternal", "Recoverable renderer error", e);
                ExoPlaybackException exoPlaybackException = this.pendingRecoverableRendererError;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.pendingRecoverableRendererError;
                } else {
                    this.pendingRecoverableRendererError = e;
                }
                SystemHandlerWrapper systemHandlerWrapper = this.handler;
                SystemHandlerWrapper.SystemMessage obtainMessage = systemHandlerWrapper.obtainMessage(25, e);
                systemHandlerWrapper.getClass();
                Message message2 = obtainMessage.message;
                message2.getClass();
                systemHandlerWrapper.handler.sendMessageAtFrontOfQueue(message2);
                obtainMessage.recycle();
            } else {
                ExoPlaybackException exoPlaybackException2 = this.pendingRecoverableRendererError;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(e);
                    e = this.pendingRecoverableRendererError;
                }
                Log.e("ExoPlayerImplInternal", "Playback error", e);
                if (e.type == 1 && mediaPeriodQueue.playing != mediaPeriodQueue.reading) {
                    while (true) {
                        mediaPeriodHolder = mediaPeriodQueue.playing;
                        if (mediaPeriodHolder == mediaPeriodQueue.reading) {
                            break;
                        }
                        mediaPeriodQueue.advancePlayingPeriod();
                    }
                    mediaPeriodHolder.getClass();
                    maybeNotifyPlaybackInfoChanged();
                    MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.info;
                    MediaSource$MediaPeriodId mediaSource$MediaPeriodId = mediaPeriodInfo.id;
                    long j = mediaPeriodInfo.startPositionUs;
                    this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, j, mediaPeriodInfo.requestedContentPositionUs, j, true, 0);
                }
                stopInternal(true, false);
                this.playbackInfo = this.playbackInfo.copyWithPlaybackError(e);
            }
        } catch (DrmSession.DrmSessionException e4) {
            handleIoException(e4.errorCode, e4);
        } catch (IOException e5) {
            handleIoException(2000, e5);
        } catch (RuntimeException e6) {
            ExoPlaybackException exoPlaybackException3 = new ExoPlaybackException(2, e6, ((e6 instanceof IllegalStateException) || (e6 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackException3);
            stopInternal(true, false);
            this.playbackInfo = this.playbackInfo.copyWithPlaybackError(exoPlaybackException3);
        }
        maybeNotifyPlaybackInfoChanged();
        return true;
    }

    public final void handlePeriodPrepared(MediaPeriod mediaPeriod) {
        MediaPeriodHolder mediaPeriodHolder;
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodQueue.loading;
        int i = 0;
        boolean z = mediaPeriodHolder2 != null && mediaPeriodHolder2.mediaPeriod == mediaPeriod;
        DefaultMediaClock defaultMediaClock = this.mediaClock;
        if (z) {
            mediaPeriodHolder2.getClass();
            if (!mediaPeriodHolder2.prepared) {
                float f = defaultMediaClock.getPlaybackParameters().speed;
                PlaybackInfo playbackInfo = this.playbackInfo;
                mediaPeriodHolder2.handlePrepared(f, playbackInfo.timeline, playbackInfo.playWhenReady);
            }
            updateLoadControlTrackSelection(mediaPeriodHolder2.trackSelectorResult);
            if (mediaPeriodHolder2 == mediaPeriodQueue.playing) {
                resetRendererPosition(mediaPeriodHolder2.info.startPositionUs);
                enableRenderers(new boolean[this.renderers.length], mediaPeriodQueue.reading.getStartPositionRendererTime());
                PlaybackInfo playbackInfo2 = this.playbackInfo;
                MediaSource$MediaPeriodId mediaSource$MediaPeriodId = playbackInfo2.periodId;
                MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder2.info;
                long j = playbackInfo2.requestedContentPositionUs;
                long j2 = mediaPeriodInfo.startPositionUs;
                this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, j2, j, j2, false, 5);
            }
            maybeContinueLoading();
            return;
        }
        while (true) {
            if (i >= mediaPeriodQueue.preloadPriorityList.size()) {
                mediaPeriodHolder = null;
                break;
            }
            mediaPeriodHolder = (MediaPeriodHolder) mediaPeriodQueue.preloadPriorityList.get(i);
            if (mediaPeriodHolder.mediaPeriod == mediaPeriod) {
                break;
            } else {
                i++;
            }
        }
        if (mediaPeriodHolder != null) {
            Log.checkState(!mediaPeriodHolder.prepared);
            float f2 = defaultMediaClock.getPlaybackParameters().speed;
            PlaybackInfo playbackInfo3 = this.playbackInfo;
            mediaPeriodHolder.handlePrepared(f2, playbackInfo3.timeline, playbackInfo3.playWhenReady);
            MediaPeriodHolder mediaPeriodHolder3 = mediaPeriodQueue.preloading;
            if (mediaPeriodHolder3 == null || mediaPeriodHolder3.mediaPeriod != mediaPeriod) {
                return;
            }
            maybeContinuePreloading();
        }
    }

    public final void handlePlaybackParameters(PlaybackParameters playbackParameters, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.playbackInfoUpdate.incrementPendingOperationAcks(1);
            }
            this.playbackInfo = this.playbackInfo.copyWithPlaybackParameters(playbackParameters);
        }
        float f2 = playbackParameters.speed;
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        while (true) {
            i = 0;
            if (mediaPeriodHolder == null) {
                break;
            }
            ExoTrackSelection[] exoTrackSelectionArr = mediaPeriodHolder.trackSelectorResult.selections;
            int length = exoTrackSelectionArr.length;
            while (i < length) {
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
                if (exoTrackSelection != null) {
                    exoTrackSelection.onPlaybackSpeed(f2);
                }
                i++;
            }
            mediaPeriodHolder = mediaPeriodHolder.next;
        }
        BaseRenderer[] baseRendererArr = this.renderers;
        int length2 = baseRendererArr.length;
        while (i < length2) {
            BaseRenderer baseRenderer = baseRendererArr[i];
            if (baseRenderer != null) {
                baseRenderer.setPlaybackSpeed(f, playbackParameters.speed);
            }
            i++;
        }
    }

    public final PlaybackInfo handlePositionDiscontinuity(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, long j, long j2, long j3, boolean z, int i) {
        TrackSelectorResult trackSelectorResult;
        List list;
        TrackGroupArray trackGroupArray;
        RegularImmutableList regularImmutableList;
        boolean z2;
        int i2;
        int i3;
        this.deliverPendingMessageAtStartPositionRequired = (!this.deliverPendingMessageAtStartPositionRequired && j == this.playbackInfo.positionUs && mediaSource$MediaPeriodId.equals(this.playbackInfo.periodId)) ? false : true;
        resetPendingPauseAtEndOfPeriod();
        PlaybackInfo playbackInfo = this.playbackInfo;
        TrackGroupArray trackGroupArray2 = playbackInfo.trackGroups;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.trackSelectorResult;
        List list2 = playbackInfo.staticMetadata;
        if (this.mediaSourceList.isPrepared) {
            MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
            TrackGroupArray trackGroupArray3 = mediaPeriodHolder == null ? TrackGroupArray.EMPTY : mediaPeriodHolder.trackGroups;
            TrackSelectorResult trackSelectorResult3 = mediaPeriodHolder == null ? this.emptyTrackSelectorResult : mediaPeriodHolder.trackSelectorResult;
            ExoTrackSelection[] exoTrackSelectionArr = trackSelectorResult3.selections;
            ImmutableList.Builder builder = new ImmutableList.Builder(4);
            int length = exoTrackSelectionArr.length;
            int i4 = 0;
            boolean z3 = false;
            while (i4 < length) {
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i4];
                if (exoTrackSelection != null) {
                    Metadata metadata = exoTrackSelection.getFormat(0).metadata;
                    if (metadata == null) {
                        builder.add(new Metadata(new Metadata.Entry[0]));
                    } else {
                        builder.add(metadata);
                        i3 = 1;
                        z3 = true;
                        i4 += i3;
                    }
                }
                i3 = 1;
                i4 += i3;
            }
            if (z3) {
                regularImmutableList = builder.build();
            } else {
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                regularImmutableList = RegularImmutableList.EMPTY;
            }
            if (mediaPeriodHolder != null) {
                MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.info;
                if (mediaPeriodInfo.requestedContentPositionUs != j2) {
                    mediaPeriodHolder.info = mediaPeriodInfo.copyWithRequestedContentPositionUs(j2);
                }
            }
            MediaPeriodHolder mediaPeriodHolder2 = this.queue.playing;
            if (mediaPeriodHolder2 != null) {
                TrackSelectorResult trackSelectorResult4 = mediaPeriodHolder2.trackSelectorResult;
                boolean z4 = false;
                int i5 = 0;
                while (true) {
                    BaseRenderer[] baseRendererArr = this.renderers;
                    if (i5 >= baseRendererArr.length) {
                        z2 = true;
                        break;
                    }
                    if (trackSelectorResult4.isRendererEnabled(i5)) {
                        i2 = 1;
                        if (baseRendererArr[i5].trackType != 1) {
                            z2 = false;
                            break;
                        }
                        if (trackSelectorResult4.rendererConfigurations[i5].offloadModePreferred != 0) {
                            z4 = true;
                        }
                    } else {
                        i2 = 1;
                    }
                    i5 += i2;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.offloadSchedulingEnabled) {
                    this.offloadSchedulingEnabled = z5;
                    if (!z5 && this.playbackInfo.sleepingForOffload) {
                        this.handler.sendEmptyMessage(2);
                    }
                }
            }
            list = regularImmutableList;
            trackGroupArray = trackGroupArray3;
            trackSelectorResult = trackSelectorResult3;
        } else if (mediaSource$MediaPeriodId.equals(playbackInfo.periodId)) {
            trackSelectorResult = trackSelectorResult2;
            list = list2;
            trackGroupArray = trackGroupArray2;
        } else {
            trackGroupArray = TrackGroupArray.EMPTY;
            trackSelectorResult = this.emptyTrackSelectorResult;
            list = RegularImmutableList.EMPTY;
        }
        if (z) {
            NalUnitTargetBuffer nalUnitTargetBuffer = this.playbackInfoUpdate;
            if (!nalUnitTargetBuffer.isCompleted || nalUnitTargetBuffer.nalLength == 5) {
                nalUnitTargetBuffer.isFilling = true;
                nalUnitTargetBuffer.isCompleted = true;
                nalUnitTargetBuffer.nalLength = i;
            } else {
                Log.checkArgument(i == 5);
            }
        }
        PlaybackInfo playbackInfo2 = this.playbackInfo;
        return playbackInfo2.copyWithNewPosition(mediaSource$MediaPeriodId, j, j2, j3, getTotalBufferedDurationUs(playbackInfo2.bufferedPositionUs), trackGroupArray, trackSelectorResult, list);
    }

    public final boolean isTimelineReady() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        long j = mediaPeriodHolder.info.durationUs;
        return mediaPeriodHolder.prepared && (j == -9223372036854775807L || this.playbackInfo.positionUs < j || !shouldPlayWhenReady());
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final void maybeContinueLoading() {
        boolean shouldContinueLoading;
        if (isLoadingPossible(this.queue.loading)) {
            MediaPeriodHolder mediaPeriodHolder = this.queue.loading;
            long totalBufferedDurationUs = getTotalBufferedDurationUs(!mediaPeriodHolder.prepared ? 0L : mediaPeriodHolder.mediaPeriod.getNextLoadPositionUs());
            MediaPeriodHolder mediaPeriodHolder2 = this.queue.playing;
            long j = shouldUseLivePlaybackSpeedControl(this.playbackInfo.timeline, mediaPeriodHolder.info.id) ? this.livePlaybackSpeedControl.currentTargetLiveOffsetUs : -9223372036854775807L;
            PlayerId playerId = this.playerId;
            Timeline timeline = this.playbackInfo.timeline;
            float f = this.mediaClock.getPlaybackParameters().speed;
            boolean z = this.playbackInfo.playWhenReady;
            LoadControl$Parameters loadControl$Parameters = new LoadControl$Parameters(playerId, totalBufferedDurationUs, f, this.isRebuffering, j);
            shouldContinueLoading = this.loadControl.shouldContinueLoading(loadControl$Parameters);
            MediaPeriodHolder mediaPeriodHolder3 = this.queue.playing;
            if (!shouldContinueLoading && mediaPeriodHolder3.prepared && totalBufferedDurationUs < 500000 && this.backBufferDurationUs > 0) {
                mediaPeriodHolder3.mediaPeriod.discardBuffer(this.playbackInfo.positionUs);
                shouldContinueLoading = this.loadControl.shouldContinueLoading(loadControl$Parameters);
            }
        } else {
            shouldContinueLoading = false;
        }
        this.shouldContinueLoading = shouldContinueLoading;
        if (shouldContinueLoading) {
            MediaPeriodHolder mediaPeriodHolder4 = this.queue.loading;
            mediaPeriodHolder4.getClass();
            LoadingInfo.Builder builder = new LoadingInfo.Builder();
            builder.playbackPositionUs = this.rendererPositionUs - mediaPeriodHolder4.rendererPositionOffsetUs;
            float f2 = this.mediaClock.getPlaybackParameters().speed;
            Log.checkArgument(f2 > 0.0f || f2 == -3.4028235E38f);
            builder.playbackSpeed = f2;
            long j2 = this.lastRebufferRealtimeMs;
            Log.checkArgument(j2 >= 0 || j2 == -9223372036854775807L);
            builder.lastRebufferRealtimeMs = j2;
            LoadingInfo loadingInfo = new LoadingInfo(builder);
            Log.checkState(mediaPeriodHolder4.next == null);
            mediaPeriodHolder4.mediaPeriod.continueLoading(loadingInfo);
        }
        updateIsLoading();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    public final void maybeContinuePreloading() {
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        mediaPeriodQueue.maybeUpdatePreloadMediaPeriodHolder();
        MediaPeriodHolder mediaPeriodHolder = mediaPeriodQueue.preloading;
        if (mediaPeriodHolder != null) {
            if (!mediaPeriodHolder.prepareCalled || mediaPeriodHolder.prepared) {
                ?? r1 = mediaPeriodHolder.mediaPeriod;
                if (r1.isLoading()) {
                    return;
                }
                Timeline timeline = this.playbackInfo.timeline;
                if (mediaPeriodHolder.prepared) {
                    r1.getBufferedPositionUs();
                }
                Iterator it = this.loadControl.loadingStates.values().iterator();
                while (it.hasNext()) {
                    if (((DefaultLoadControl.PlayerLoadingState) it.next()).isLoading) {
                        return;
                    }
                }
                if (!mediaPeriodHolder.prepareCalled) {
                    MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.info;
                    mediaPeriodHolder.prepareCalled = true;
                    r1.prepare(this, mediaPeriodInfo.startPositionUs);
                    return;
                }
                LoadingInfo.Builder builder = new LoadingInfo.Builder();
                builder.playbackPositionUs = this.rendererPositionUs - mediaPeriodHolder.rendererPositionOffsetUs;
                float f = this.mediaClock.getPlaybackParameters().speed;
                Log.checkArgument(f > 0.0f || f == -3.4028235E38f);
                builder.playbackSpeed = f;
                long j = this.lastRebufferRealtimeMs;
                Log.checkArgument(j >= 0 || j == -9223372036854775807L);
                builder.lastRebufferRealtimeMs = j;
                LoadingInfo loadingInfo = new LoadingInfo(builder);
                Log.checkState(mediaPeriodHolder.next == null);
                r1.continueLoading(loadingInfo);
            }
        }
    }

    public final void maybeNotifyPlaybackInfoChanged() {
        NalUnitTargetBuffer nalUnitTargetBuffer = this.playbackInfoUpdate;
        PlaybackInfo playbackInfo = this.playbackInfo;
        boolean z = nalUnitTargetBuffer.isFilling | (((PlaybackInfo) nalUnitTargetBuffer.nalData) != playbackInfo);
        nalUnitTargetBuffer.isFilling = z;
        nalUnitTargetBuffer.nalData = playbackInfo;
        if (z) {
            ExoPlayerImpl exoPlayerImpl = this.playbackInfoUpdateListener.f$0;
            exoPlayerImpl.playbackInfoUpdateHandler.post(new MediaLibrary$$ExternalSyntheticLambda5(exoPlayerImpl, 4, nalUnitTargetBuffer));
            this.playbackInfoUpdate = new NalUnitTargetBuffer(this.playbackInfo);
        }
    }

    public final void maybeThrowRendererStreamError(int i) {
        BaseRenderer baseRenderer = this.renderers[i];
        try {
            SampleStream sampleStream = baseRenderer.stream;
            sampleStream.getClass();
            sampleStream.maybeThrowError();
        } catch (IOException | RuntimeException e) {
            int i2 = baseRenderer.trackType;
            if (i2 != 3 && i2 != 5) {
                throw e;
            }
            TrackSelectorResult trackSelectorResult = this.queue.playing.trackSelectorResult;
            Log.e("ExoPlayerImplInternal", "Disabling track due to error: " + Format.toLogString(trackSelectorResult.selections[i].getSelectedFormat()), e);
            TrackSelectorResult trackSelectorResult2 = new TrackSelectorResult((RendererConfiguration[]) trackSelectorResult.rendererConfigurations.clone(), (ExoTrackSelection[]) trackSelectorResult.selections.clone(), trackSelectorResult.tracks, trackSelectorResult.info);
            trackSelectorResult2.rendererConfigurations[i] = null;
            trackSelectorResult2.selections[i] = null;
            disableRenderer(i);
            MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
            mediaPeriodHolder.applyTrackSelection(trackSelectorResult2, this.playbackInfo.positionUs, false, new boolean[mediaPeriodHolder.rendererCapabilities.length]);
        }
    }

    public final void maybeTriggerOnRendererReadyChanged(int i, boolean z) {
        boolean[] zArr = this.rendererReportedReady;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.applicationLooperHandler.post(new ExoPlayerImplInternal$$ExternalSyntheticLambda1(this, i, z));
        }
    }

    public final void mediaSourceListUpdateRequestedInternal() {
        handleMediaSourceListInfoRefreshed(this.mediaSourceList.createTimeline(), true);
    }

    public final void moveMediaItemsInternal(MoveMediaItemsMessage moveMediaItemsMessage) {
        Timeline createTimeline;
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        int i = moveMediaItemsMessage.fromIndex;
        MediaSourceList mediaSourceList = this.mediaSourceList;
        mediaSourceList.getClass();
        ArrayList arrayList = mediaSourceList.mediaSourceHolders;
        int i2 = moveMediaItemsMessage.toIndex;
        int i3 = moveMediaItemsMessage.newFromIndex;
        Log.checkArgument(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        mediaSourceList.shuffleOrder = moveMediaItemsMessage.shuffleOrder;
        if (i == i2 || i == i3) {
            createTimeline = mediaSourceList.createTimeline();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((MediaSourceList.MediaSourceHolder) arrayList.get(min)).firstWindowIndexInChild;
            Util.moveItems(arrayList, i, i2, i3);
            while (min <= max) {
                MediaSourceList.MediaSourceHolder mediaSourceHolder = (MediaSourceList.MediaSourceHolder) arrayList.get(min);
                mediaSourceHolder.firstWindowIndexInChild = i4;
                i4 += mediaSourceHolder.mediaSource.timeline.timeline.getWindowCount();
                min++;
            }
            createTimeline = mediaSourceList.createTimeline();
        }
        handleMediaSourceListInfoRefreshed(createTimeline, false);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void onContinueLoadingRequested(SequenceableLoader sequenceableLoader) {
        this.handler.obtainMessage(9, (MediaPeriod) sequenceableLoader).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void onPrepared(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(8, mediaPeriod).sendToTarget();
    }

    public final void prepareInternal() {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        int i = 0;
        resetInternal(false, false, false, true);
        DefaultLoadControl defaultLoadControl = this.loadControl;
        defaultLoadControl.getClass();
        long id = Thread.currentThread().getId();
        long j = defaultLoadControl.threadId;
        Log.checkState("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        defaultLoadControl.threadId = id;
        HashMap hashMap = defaultLoadControl.loadingStates;
        PlayerId playerId = this.playerId;
        if (!hashMap.containsKey(playerId)) {
            hashMap.put(playerId, new DefaultLoadControl.PlayerLoadingState());
        }
        DefaultLoadControl.PlayerLoadingState playerLoadingState = (DefaultLoadControl.PlayerLoadingState) hashMap.get(playerId);
        playerLoadingState.getClass();
        int i2 = defaultLoadControl.targetBufferBytesOverwrite;
        if (i2 == -1) {
            i2 = 13107200;
        }
        playerLoadingState.targetBufferBytes = i2;
        playerLoadingState.isLoading = false;
        setState(this.playbackInfo.timeline.isEmpty() ? 4 : 2);
        DefaultBandwidthMeter defaultBandwidthMeter = (DefaultBandwidthMeter) this.bandwidthMeter;
        defaultBandwidthMeter.getClass();
        MediaSourceList mediaSourceList = this.mediaSourceList;
        Log.checkState(!mediaSourceList.isPrepared);
        mediaSourceList.mediaTransferListener = defaultBandwidthMeter;
        while (true) {
            ArrayList arrayList = mediaSourceList.mediaSourceHolders;
            if (i >= arrayList.size()) {
                mediaSourceList.isPrepared = true;
                this.handler.sendEmptyMessage(2);
                return;
            } else {
                MediaSourceList.MediaSourceHolder mediaSourceHolder = (MediaSourceList.MediaSourceHolder) arrayList.get(i);
                mediaSourceList.prepareChildSource(mediaSourceHolder);
                mediaSourceList.enabledMediaSourceHolders.add(mediaSourceHolder);
                i++;
            }
        }
    }

    public final void releaseInternal() {
        try {
            resetInternal(true, false, true, false);
            releaseRenderers();
            DefaultLoadControl defaultLoadControl = this.loadControl;
            if (defaultLoadControl.loadingStates.remove(this.playerId) != null) {
                defaultLoadControl.updateAllocator();
            }
            if (defaultLoadControl.loadingStates.isEmpty()) {
                defaultLoadControl.threadId = -1L;
            }
            setState(1);
            this.playbackLooperProvider.releaseLooper();
            synchronized (this) {
                this.released = true;
                notifyAll();
            }
        } catch (Throwable th) {
            this.playbackLooperProvider.releaseLooper();
            synchronized (this) {
                this.released = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void releaseRenderers() {
        for (int i = 0; i < this.renderers.length; i++) {
            BaseRenderer baseRenderer = this.rendererCapabilities[i];
            synchronized (baseRenderer.lock) {
                baseRenderer.rendererCapabilitiesListener = null;
            }
            BaseRenderer baseRenderer2 = this.renderers[i];
            Log.checkState(baseRenderer2.state == 0);
            baseRenderer2.onRelease();
        }
    }

    public final void removeMediaItemsInternal(int i, int i2, ShuffleOrder shuffleOrder) {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        MediaSourceList mediaSourceList = this.mediaSourceList;
        mediaSourceList.getClass();
        Log.checkArgument(i >= 0 && i <= i2 && i2 <= mediaSourceList.mediaSourceHolders.size());
        mediaSourceList.shuffleOrder = shuffleOrder;
        mediaSourceList.removeMediaSourcesInternal(i, i2);
        handleMediaSourceListInfoRefreshed(mediaSourceList.createTimeline(), false);
    }

    public final void reselectTracksInternal() {
        float f = this.mediaClock.getPlaybackParameters().speed;
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        MediaPeriodHolder mediaPeriodHolder = mediaPeriodQueue.playing;
        MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodQueue.reading;
        TrackSelectorResult trackSelectorResult = null;
        MediaPeriodHolder mediaPeriodHolder3 = mediaPeriodHolder;
        boolean z = true;
        while (mediaPeriodHolder3 != null && mediaPeriodHolder3.prepared) {
            PlaybackInfo playbackInfo = this.playbackInfo;
            TrackSelectorResult selectTracks = mediaPeriodHolder3.selectTracks(f, playbackInfo.timeline, playbackInfo.playWhenReady);
            TrackSelectorResult trackSelectorResult2 = mediaPeriodHolder3 == this.queue.playing ? selectTracks : trackSelectorResult;
            TrackSelectorResult trackSelectorResult3 = mediaPeriodHolder3.trackSelectorResult;
            if (trackSelectorResult3 != null) {
                int length = trackSelectorResult3.selections.length;
                ExoTrackSelection[] exoTrackSelectionArr = selectTracks.selections;
                if (length == exoTrackSelectionArr.length) {
                    for (int i = 0; i < exoTrackSelectionArr.length; i++) {
                        if (selectTracks.isEquivalent(trackSelectorResult3, i)) {
                        }
                    }
                    if (mediaPeriodHolder3 == mediaPeriodHolder2) {
                        z = false;
                    }
                    mediaPeriodHolder3 = mediaPeriodHolder3.next;
                    trackSelectorResult = trackSelectorResult2;
                }
            }
            if (z) {
                MediaPeriodQueue mediaPeriodQueue2 = this.queue;
                MediaPeriodHolder mediaPeriodHolder4 = mediaPeriodQueue2.playing;
                boolean removeAfter = mediaPeriodQueue2.removeAfter(mediaPeriodHolder4);
                boolean[] zArr = new boolean[this.renderers.length];
                trackSelectorResult2.getClass();
                long applyTrackSelection = mediaPeriodHolder4.applyTrackSelection(trackSelectorResult2, this.playbackInfo.positionUs, removeAfter, zArr);
                PlaybackInfo playbackInfo2 = this.playbackInfo;
                boolean z2 = (playbackInfo2.playbackState == 4 || applyTrackSelection == playbackInfo2.positionUs) ? false : true;
                PlaybackInfo playbackInfo3 = this.playbackInfo;
                this.playbackInfo = handlePositionDiscontinuity(playbackInfo3.periodId, applyTrackSelection, playbackInfo3.requestedContentPositionUs, playbackInfo3.discontinuityStartPositionUs, z2, 5);
                if (z2) {
                    resetRendererPosition(applyTrackSelection);
                }
                boolean[] zArr2 = new boolean[this.renderers.length];
                int i2 = 0;
                while (true) {
                    BaseRenderer[] baseRendererArr = this.renderers;
                    if (i2 >= baseRendererArr.length) {
                        break;
                    }
                    BaseRenderer baseRenderer = baseRendererArr[i2];
                    boolean isRendererEnabled = isRendererEnabled(baseRenderer);
                    zArr2[i2] = isRendererEnabled;
                    SampleStream sampleStream = mediaPeriodHolder4.sampleStreams[i2];
                    if (isRendererEnabled) {
                        if (sampleStream != baseRenderer.stream) {
                            disableRenderer(i2);
                        } else if (zArr[i2]) {
                            long j = this.rendererPositionUs;
                            baseRenderer.streamIsFinal = false;
                            baseRenderer.lastResetPositionUs = j;
                            baseRenderer.readingPositionUs = j;
                            baseRenderer.onPositionReset(j, false);
                            i2++;
                        }
                    }
                    i2++;
                }
                enableRenderers(zArr2, this.rendererPositionUs);
            } else {
                this.queue.removeAfter(mediaPeriodHolder3);
                if (mediaPeriodHolder3.prepared) {
                    mediaPeriodHolder3.applyTrackSelection(selectTracks, Math.max(mediaPeriodHolder3.info.startPositionUs, this.rendererPositionUs - mediaPeriodHolder3.rendererPositionOffsetUs), false, new boolean[mediaPeriodHolder3.rendererCapabilities.length]);
                }
            }
            handleLoadingMediaPeriodChanged(true);
            if (this.playbackInfo.playbackState != 4) {
                maybeContinueLoading();
                updatePlaybackPositions();
                this.handler.sendEmptyMessage(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void resetInternal(boolean z, boolean z2, boolean z3, boolean z4) {
        BaseRenderer[] baseRendererArr;
        long j;
        boolean z5;
        Timeline timeline;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId;
        Timeline timeline2;
        List list;
        this.handler.removeMessages(2);
        this.pendingRecoverableRendererError = null;
        updateRebufferingState(false, true);
        DefaultMediaClock defaultMediaClock = this.mediaClock;
        defaultMediaClock.standaloneClockIsStarted = false;
        StandaloneMediaClock standaloneMediaClock = defaultMediaClock.standaloneClock;
        if (standaloneMediaClock.started) {
            standaloneMediaClock.resetPosition(standaloneMediaClock.getPositionUs());
            standaloneMediaClock.started = false;
        }
        this.rendererPositionUs = 1000000000000L;
        int i = 0;
        while (true) {
            baseRendererArr = this.renderers;
            if (i >= baseRendererArr.length) {
                break;
            }
            try {
                disableRenderer(i);
            } catch (ExoPlaybackException | RuntimeException e) {
                Log.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
            i++;
        }
        if (z) {
            for (BaseRenderer baseRenderer : baseRendererArr) {
                if (this.renderersToReset.remove(baseRenderer)) {
                    try {
                        baseRenderer.reset();
                    } catch (RuntimeException e2) {
                        Log.e("ExoPlayerImplInternal", "Reset failed.", e2);
                    }
                }
            }
        }
        this.enabledRendererCount = 0;
        PlaybackInfo playbackInfo = this.playbackInfo;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = playbackInfo.periodId;
        long j2 = playbackInfo.positionUs;
        if (!this.playbackInfo.periodId.isAd()) {
            PlaybackInfo playbackInfo2 = this.playbackInfo;
            Timeline.Period period = this.period;
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId3 = playbackInfo2.periodId;
            Timeline timeline3 = playbackInfo2.timeline;
            if (!timeline3.isEmpty() && !timeline3.getPeriodByUid(mediaSource$MediaPeriodId3.periodUid, period).isPlaceholder) {
                j = this.playbackInfo.positionUs;
                if (z2) {
                    this.pendingInitialSeekPosition = null;
                    Pair placeholderFirstMediaPeriodPositionUs = getPlaceholderFirstMediaPeriodPositionUs(this.playbackInfo.timeline);
                    mediaSource$MediaPeriodId2 = (MediaSource$MediaPeriodId) placeholderFirstMediaPeriodPositionUs.first;
                    j2 = ((Long) placeholderFirstMediaPeriodPositionUs.second).longValue();
                    j = -9223372036854775807L;
                    if (!mediaSource$MediaPeriodId2.equals(this.playbackInfo.periodId)) {
                        z5 = true;
                        long j3 = j2;
                        long j4 = j;
                        this.queue.clear();
                        this.shouldContinueLoading = false;
                        timeline = this.playbackInfo.timeline;
                        if (z3 || !(timeline instanceof PlaylistTimeline)) {
                            mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                            timeline2 = timeline;
                        } else {
                            PlaylistTimeline playlistTimeline = (PlaylistTimeline) timeline;
                            ShuffleOrder shuffleOrder = this.mediaSourceList.shuffleOrder;
                            Timeline[] timelineArr = playlistTimeline.timelines;
                            Timeline[] timelineArr2 = new Timeline[timelineArr.length];
                            for (int i2 = 0; i2 < timelineArr.length; i2++) {
                                timelineArr2[i2] = new PlaylistTimeline.AnonymousClass1(timelineArr[i2]);
                            }
                            PlaylistTimeline playlistTimeline2 = new PlaylistTimeline(timelineArr2, playlistTimeline.uids, shuffleOrder);
                            if (mediaSource$MediaPeriodId2.adGroupIndex != -1) {
                                playlistTimeline2.getPeriodByUid(mediaSource$MediaPeriodId2.periodUid, this.period);
                                int i3 = this.period.windowIndex;
                                Timeline.Window window = this.window;
                                playlistTimeline2.getWindow(i3, window, 0L);
                                if (window.isLive()) {
                                    mediaSource$MediaPeriodId = new MediaSource$MediaPeriodId(mediaSource$MediaPeriodId2.windowSequenceNumber, mediaSource$MediaPeriodId2.periodUid);
                                    timeline2 = playlistTimeline2;
                                }
                            }
                            mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                            timeline2 = playlistTimeline2;
                        }
                        PlaybackInfo playbackInfo3 = this.playbackInfo;
                        int i4 = playbackInfo3.playbackState;
                        ExoPlaybackException exoPlaybackException = z4 ? null : playbackInfo3.playbackError;
                        TrackGroupArray trackGroupArray = z5 ? TrackGroupArray.EMPTY : playbackInfo3.trackGroups;
                        TrackSelectorResult trackSelectorResult = z5 ? this.emptyTrackSelectorResult : playbackInfo3.trackSelectorResult;
                        if (z5) {
                            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                            list = RegularImmutableList.EMPTY;
                        } else {
                            list = playbackInfo3.staticMetadata;
                        }
                        this.playbackInfo = new PlaybackInfo(timeline2, mediaSource$MediaPeriodId, j4, j3, i4, exoPlaybackException, false, trackGroupArray, trackSelectorResult, list, mediaSource$MediaPeriodId, playbackInfo3.playWhenReady, playbackInfo3.playWhenReadyChangeReason, playbackInfo3.playbackSuppressionReason, playbackInfo3.playbackParameters, j3, 0L, j3, 0L, false);
                        if (z3) {
                            MediaPeriodQueue mediaPeriodQueue = this.queue;
                            if (!mediaPeriodQueue.preloadPriorityList.isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                for (int i5 = 0; i5 < mediaPeriodQueue.preloadPriorityList.size(); i5++) {
                                    ((MediaPeriodHolder) mediaPeriodQueue.preloadPriorityList.get(i5)).release();
                                }
                                mediaPeriodQueue.preloadPriorityList = arrayList;
                                mediaPeriodQueue.preloading = null;
                                mediaPeriodQueue.maybeUpdatePreloadMediaPeriodHolder();
                            }
                            MediaSourceList mediaSourceList = this.mediaSourceList;
                            HashMap hashMap = mediaSourceList.childSources;
                            for (MediaSourceList.MediaSourceAndListener mediaSourceAndListener : hashMap.values()) {
                                try {
                                    mediaSourceAndListener.mediaSource.releaseSource(mediaSourceAndListener.caller);
                                } catch (RuntimeException e3) {
                                    Log.e("MediaSourceList", "Failed to release child source.", e3);
                                }
                                BaseMediaSource baseMediaSource = mediaSourceAndListener.mediaSource;
                                MediaSourceList.ForwardingEventListener forwardingEventListener = mediaSourceAndListener.eventListener;
                                baseMediaSource.removeEventListener(forwardingEventListener);
                                mediaSourceAndListener.mediaSource.removeDrmEventListener(forwardingEventListener);
                            }
                            hashMap.clear();
                            mediaSourceList.enabledMediaSourceHolders.clear();
                            mediaSourceList.isPrepared = false;
                            return;
                        }
                        return;
                    }
                }
                z5 = false;
                long j32 = j2;
                long j42 = j;
                this.queue.clear();
                this.shouldContinueLoading = false;
                timeline = this.playbackInfo.timeline;
                if (z3) {
                }
                mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
                timeline2 = timeline;
                PlaybackInfo playbackInfo32 = this.playbackInfo;
                int i42 = playbackInfo32.playbackState;
                if (z4) {
                }
                TrackGroupArray trackGroupArray2 = z5 ? TrackGroupArray.EMPTY : playbackInfo32.trackGroups;
                TrackSelectorResult trackSelectorResult2 = z5 ? this.emptyTrackSelectorResult : playbackInfo32.trackSelectorResult;
                if (z5) {
                }
                this.playbackInfo = new PlaybackInfo(timeline2, mediaSource$MediaPeriodId, j42, j32, i42, exoPlaybackException, false, trackGroupArray2, trackSelectorResult2, list, mediaSource$MediaPeriodId, playbackInfo32.playWhenReady, playbackInfo32.playWhenReadyChangeReason, playbackInfo32.playbackSuppressionReason, playbackInfo32.playbackParameters, j32, 0L, j32, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.playbackInfo.requestedContentPositionUs;
        if (z2) {
        }
        z5 = false;
        long j322 = j2;
        long j422 = j;
        this.queue.clear();
        this.shouldContinueLoading = false;
        timeline = this.playbackInfo.timeline;
        if (z3) {
        }
        mediaSource$MediaPeriodId = mediaSource$MediaPeriodId2;
        timeline2 = timeline;
        PlaybackInfo playbackInfo322 = this.playbackInfo;
        int i422 = playbackInfo322.playbackState;
        if (z4) {
        }
        TrackGroupArray trackGroupArray22 = z5 ? TrackGroupArray.EMPTY : playbackInfo322.trackGroups;
        TrackSelectorResult trackSelectorResult22 = z5 ? this.emptyTrackSelectorResult : playbackInfo322.trackSelectorResult;
        if (z5) {
        }
        this.playbackInfo = new PlaybackInfo(timeline2, mediaSource$MediaPeriodId, j422, j322, i422, exoPlaybackException, false, trackGroupArray22, trackSelectorResult22, list, mediaSource$MediaPeriodId, playbackInfo322.playWhenReady, playbackInfo322.playWhenReadyChangeReason, playbackInfo322.playbackSuppressionReason, playbackInfo322.playbackParameters, j322, 0L, j322, 0L, false);
        if (z3) {
        }
    }

    public final void resetPendingPauseAtEndOfPeriod() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        this.pendingPauseAtEndOfPeriod = mediaPeriodHolder != null && mediaPeriodHolder.info.isLastInTimelineWindow && this.pauseAtEndOfWindow;
    }

    public final void resetRendererPosition(long j) {
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        long j2 = j + (mediaPeriodHolder == null ? 1000000000000L : mediaPeriodHolder.rendererPositionOffsetUs);
        this.rendererPositionUs = j2;
        this.mediaClock.standaloneClock.resetPosition(j2);
        for (BaseRenderer baseRenderer : this.renderers) {
            if (isRendererEnabled(baseRenderer)) {
                long j3 = this.rendererPositionUs;
                baseRenderer.streamIsFinal = false;
                baseRenderer.lastResetPositionUs = j3;
                baseRenderer.readingPositionUs = j3;
                baseRenderer.onPositionReset(j3, false);
            }
        }
        for (MediaPeriodHolder mediaPeriodHolder2 = r0.playing; mediaPeriodHolder2 != null; mediaPeriodHolder2 = mediaPeriodHolder2.next) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolder2.trackSelectorResult.selections) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onDiscontinuity();
                }
            }
        }
    }

    public final void resolvePendingMessagePositions(Timeline timeline, Timeline timeline2) {
        if (timeline.isEmpty() && timeline2.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.pendingMessages;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ErrorCode$EnumUnboxingLocalUtility.m(arrayList.get(size));
            throw null;
        }
    }

    public final void scheduleNextWork(long j) {
        this.handler.handler.sendEmptyMessageAtTime(2, j + ((this.playbackInfo.playbackState != 3 || shouldPlayWhenReady()) ? BUFFERING_MAXIMUM_INTERVAL_MS : 1000L));
    }

    public final void seekToCurrentPosition(boolean z) {
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = this.queue.playing.info.id;
        long seekToPeriodPosition = seekToPeriodPosition(mediaSource$MediaPeriodId, this.playbackInfo.positionUs, true, false);
        if (seekToPeriodPosition != this.playbackInfo.positionUs) {
            PlaybackInfo playbackInfo = this.playbackInfo;
            this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, seekToPeriodPosition, playbackInfo.requestedContentPositionUs, playbackInfo.discontinuityStartPositionUs, z, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final void seekToInternal(SeekPosition seekPosition) {
        long j;
        long j2;
        boolean z;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId;
        long j3;
        long j4;
        long j5;
        PlaybackInfo playbackInfo;
        int i;
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        Pair resolveSeekPositionUs = resolveSeekPositionUs(this.playbackInfo.timeline, seekPosition, true, this.repeatMode, this.shuffleModeEnabled, this.window, this.period);
        if (resolveSeekPositionUs == null) {
            Pair placeholderFirstMediaPeriodPositionUs = getPlaceholderFirstMediaPeriodPositionUs(this.playbackInfo.timeline);
            mediaSource$MediaPeriodId = (MediaSource$MediaPeriodId) placeholderFirstMediaPeriodPositionUs.first;
            long longValue = ((Long) placeholderFirstMediaPeriodPositionUs.second).longValue();
            z = !this.playbackInfo.timeline.isEmpty();
            j = longValue;
            j2 = -9223372036854775807L;
        } else {
            Object obj = resolveSeekPositionUs.first;
            long longValue2 = ((Long) resolveSeekPositionUs.second).longValue();
            long j6 = seekPosition.windowPositionUs == -9223372036854775807L ? -9223372036854775807L : longValue2;
            MediaSource$MediaPeriodId resolveMediaPeriodIdForAdsAfterPeriodPositionChange = this.queue.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(this.playbackInfo.timeline, obj, longValue2);
            if (resolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
                this.playbackInfo.timeline.getPeriodByUid(resolveMediaPeriodIdForAdsAfterPeriodPositionChange.periodUid, this.period);
                j = this.period.getFirstAdIndexToPlay(resolveMediaPeriodIdForAdsAfterPeriodPositionChange.adGroupIndex) == resolveMediaPeriodIdForAdsAfterPeriodPositionChange.adIndexInAdGroup ? this.period.adPlaybackState.adResumePositionUs : 0L;
                j2 = j6;
                mediaSource$MediaPeriodId = resolveMediaPeriodIdForAdsAfterPeriodPositionChange;
                z = true;
            } else {
                j = longValue2;
                j2 = j6;
                z = seekPosition.windowPositionUs == -9223372036854775807L;
                mediaSource$MediaPeriodId = resolveMediaPeriodIdForAdsAfterPeriodPositionChange;
            }
        }
        try {
            if (this.playbackInfo.timeline.isEmpty()) {
                this.pendingInitialSeekPosition = seekPosition;
            } else {
                if (resolveSeekPositionUs != null) {
                    if (mediaSource$MediaPeriodId.equals(this.playbackInfo.periodId)) {
                        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
                        long adjustedSeekPositionUs = (mediaPeriodHolder == null || !mediaPeriodHolder.prepared || j == 0) ? j : mediaPeriodHolder.mediaPeriod.getAdjustedSeekPositionUs(j, this.seekParameters);
                        if (Util.usToMs(adjustedSeekPositionUs) == Util.usToMs(this.playbackInfo.positionUs) && ((i = (playbackInfo = this.playbackInfo).playbackState) == 2 || i == 3)) {
                            long j7 = playbackInfo.positionUs;
                            this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, j7, j2, j7, z, 2);
                            return;
                        }
                        j4 = adjustedSeekPositionUs;
                    } else {
                        j4 = j;
                    }
                    boolean z2 = this.playbackInfo.playbackState == 4;
                    MediaPeriodQueue mediaPeriodQueue = this.queue;
                    long seekToPeriodPosition = seekToPeriodPosition(mediaSource$MediaPeriodId, j4, mediaPeriodQueue.playing != mediaPeriodQueue.reading, z2);
                    z |= j != seekToPeriodPosition;
                    try {
                        PlaybackInfo playbackInfo2 = this.playbackInfo;
                        Timeline timeline = playbackInfo2.timeline;
                        updatePlaybackSpeedSettingsForNewPeriod(timeline, mediaSource$MediaPeriodId, timeline, playbackInfo2.periodId, j2, true);
                        j5 = seekToPeriodPosition;
                        this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, j5, j2, j5, z, 2);
                    } catch (Throwable th) {
                        th = th;
                        j3 = seekToPeriodPosition;
                        this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, j3, j2, j3, z, 2);
                        throw th;
                    }
                }
                if (this.playbackInfo.playbackState != 1) {
                    setState(4);
                }
                resetInternal(false, true, false, true);
            }
            j5 = j;
            this.playbackInfo = handlePositionDiscontinuity(mediaSource$MediaPeriodId, j5, j2, j5, z, 2);
        } catch (Throwable th2) {
            th = th2;
            j3 = j;
        }
    }

    /* JADX WARN: Type inference failed for: r9v9, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final long seekToPeriodPosition(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, long j, boolean z, boolean z2) {
        BaseRenderer[] baseRendererArr;
        stopRenderers();
        updateRebufferingState(false, true);
        if (z2 || this.playbackInfo.playbackState == 3) {
            setState(2);
        }
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        MediaPeriodHolder mediaPeriodHolder = mediaPeriodQueue.playing;
        MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodHolder;
        while (mediaPeriodHolder2 != null && !mediaSource$MediaPeriodId.equals(mediaPeriodHolder2.info.id)) {
            mediaPeriodHolder2 = mediaPeriodHolder2.next;
        }
        if (z || mediaPeriodHolder != mediaPeriodHolder2 || (mediaPeriodHolder2 != null && mediaPeriodHolder2.rendererPositionOffsetUs + j < 0)) {
            int i = 0;
            while (true) {
                baseRendererArr = this.renderers;
                if (i >= baseRendererArr.length) {
                    break;
                }
                disableRenderer(i);
                i++;
            }
            if (mediaPeriodHolder2 != null) {
                while (mediaPeriodQueue.playing != mediaPeriodHolder2) {
                    mediaPeriodQueue.advancePlayingPeriod();
                }
                mediaPeriodQueue.removeAfter(mediaPeriodHolder2);
                mediaPeriodHolder2.rendererPositionOffsetUs = 1000000000000L;
                enableRenderers(new boolean[baseRendererArr.length], mediaPeriodQueue.reading.getStartPositionRendererTime());
            }
        }
        if (mediaPeriodHolder2 != null) {
            mediaPeriodQueue.removeAfter(mediaPeriodHolder2);
            if (!mediaPeriodHolder2.prepared) {
                mediaPeriodHolder2.info = mediaPeriodHolder2.info.copyWithStartPositionUs(j);
            } else if (mediaPeriodHolder2.hasEnabledTracks) {
                ?? r9 = mediaPeriodHolder2.mediaPeriod;
                j = r9.seekToUs(j);
                r9.discardBuffer(j - this.backBufferDurationUs);
            }
            resetRendererPosition(j);
            maybeContinueLoading();
        } else {
            mediaPeriodQueue.clear();
            resetRendererPosition(j);
        }
        handleLoadingMediaPeriodChanged(false);
        this.handler.sendEmptyMessage(2);
        return j;
    }

    public final void sendMessageToTarget(PlayerMessage playerMessage) {
        Looper looper = playerMessage.looper;
        Looper looper2 = this.playbackLooper;
        SystemHandlerWrapper systemHandlerWrapper = this.handler;
        if (looper != looper2) {
            systemHandlerWrapper.obtainMessage(15, playerMessage).sendToTarget();
            return;
        }
        synchronized (playerMessage) {
        }
        try {
            playerMessage.target.handleMessage(playerMessage.type, playerMessage.payload);
            playerMessage.markAsProcessed(true);
            int i = this.playbackInfo.playbackState;
            if (i == 3 || i == 2) {
                systemHandlerWrapper.sendEmptyMessage(2);
            }
        } catch (Throwable th) {
            playerMessage.markAsProcessed(true);
            throw th;
        }
    }

    public final void sendMessageToTargetThread(PlayerMessage playerMessage) {
        Looper looper = playerMessage.looper;
        if (looper.getThread().isAlive()) {
            this.clock.createHandler(looper, null).post(new MediaLibrary$$ExternalSyntheticLambda5(this, 5, playerMessage));
        } else {
            Log.w("TAG", "Trying to send message on a dead thread.");
            playerMessage.markAsProcessed(false);
        }
    }

    public final void setForegroundModeInternal(boolean z, AtomicBoolean atomicBoolean) {
        if (this.foregroundMode != z) {
            this.foregroundMode = z;
            if (!z) {
                for (BaseRenderer baseRenderer : this.renderers) {
                    if (!isRendererEnabled(baseRenderer) && this.renderersToReset.remove(baseRenderer)) {
                        baseRenderer.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void setMediaItemsInternal(MediaSourceListUpdateMessage mediaSourceListUpdateMessage) {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        int i = mediaSourceListUpdateMessage.windowIndex;
        ArrayList arrayList = mediaSourceListUpdateMessage.mediaSourceHolders;
        ShuffleOrder shuffleOrder = mediaSourceListUpdateMessage.shuffleOrder;
        if (i != -1) {
            this.pendingInitialSeekPosition = new SeekPosition(new PlaylistTimeline(arrayList, shuffleOrder), mediaSourceListUpdateMessage.windowIndex, mediaSourceListUpdateMessage.positionUs);
        }
        MediaSourceList mediaSourceList = this.mediaSourceList;
        ArrayList arrayList2 = mediaSourceList.mediaSourceHolders;
        mediaSourceList.removeMediaSourcesInternal(0, arrayList2.size());
        handleMediaSourceListInfoRefreshed(mediaSourceList.addMediaSources(arrayList2.size(), arrayList, shuffleOrder), false);
    }

    public final void setPauseAtEndOfWindowInternal(boolean z) {
        this.pauseAtEndOfWindow = z;
        resetPendingPauseAtEndOfPeriod();
        if (this.pendingPauseAtEndOfPeriod) {
            MediaPeriodQueue mediaPeriodQueue = this.queue;
            if (mediaPeriodQueue.reading != mediaPeriodQueue.playing) {
                seekToCurrentPosition(true);
                handleLoadingMediaPeriodChanged(false);
            }
        }
    }

    public final void setPlayWhenReadyInternal(boolean z, int i, boolean z2, int i2) {
        this.playbackInfoUpdate.incrementPendingOperationAcks(z2 ? 1 : 0);
        this.playbackInfo = this.playbackInfo.copyWithPlayWhenReady(i2, i, z);
        updateRebufferingState(false, false);
        for (MediaPeriodHolder mediaPeriodHolder = this.queue.playing; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.next) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolder.trackSelectorResult.selections) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onPlayWhenReadyChanged(z);
                }
            }
        }
        if (!shouldPlayWhenReady()) {
            stopRenderers();
            updatePlaybackPositions();
            return;
        }
        int i3 = this.playbackInfo.playbackState;
        SystemHandlerWrapper systemHandlerWrapper = this.handler;
        if (i3 != 3) {
            if (i3 == 2) {
                systemHandlerWrapper.sendEmptyMessage(2);
            }
        } else {
            DefaultMediaClock defaultMediaClock = this.mediaClock;
            defaultMediaClock.standaloneClockIsStarted = true;
            defaultMediaClock.standaloneClock.start();
            startRenderers();
            systemHandlerWrapper.sendEmptyMessage(2);
        }
    }

    public final void setPlaybackParametersInternal(PlaybackParameters playbackParameters) {
        this.handler.removeMessages(16);
        DefaultMediaClock defaultMediaClock = this.mediaClock;
        defaultMediaClock.setPlaybackParameters(playbackParameters);
        PlaybackParameters playbackParameters2 = defaultMediaClock.getPlaybackParameters();
        handlePlaybackParameters(playbackParameters2, playbackParameters2.speed, true, true);
    }

    public final void setPreloadConfigurationInternal(ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.preloadConfiguration = preloadConfiguration;
        Timeline timeline = this.playbackInfo.timeline;
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        mediaPeriodQueue.getClass();
        preloadConfiguration.getClass();
        if (mediaPeriodQueue.preloadPriorityList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < mediaPeriodQueue.preloadPriorityList.size(); i++) {
            ((MediaPeriodHolder) mediaPeriodQueue.preloadPriorityList.get(i)).release();
        }
        mediaPeriodQueue.preloadPriorityList = arrayList;
        mediaPeriodQueue.preloading = null;
        mediaPeriodQueue.maybeUpdatePreloadMediaPeriodHolder();
    }

    public final void setRepeatModeInternal(int i) {
        this.repeatMode = i;
        Timeline timeline = this.playbackInfo.timeline;
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        mediaPeriodQueue.repeatMode = i;
        if (!mediaPeriodQueue.updateForPlaybackModeChange(timeline)) {
            seekToCurrentPosition(true);
        }
        handleLoadingMediaPeriodChanged(false);
    }

    public final void setShuffleModeEnabledInternal(boolean z) {
        this.shuffleModeEnabled = z;
        Timeline timeline = this.playbackInfo.timeline;
        MediaPeriodQueue mediaPeriodQueue = this.queue;
        mediaPeriodQueue.shuffleModeEnabled = z;
        if (!mediaPeriodQueue.updateForPlaybackModeChange(timeline)) {
            seekToCurrentPosition(true);
        }
        handleLoadingMediaPeriodChanged(false);
    }

    public final void setShuffleOrderInternal(ShuffleOrder shuffleOrder) {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        MediaSourceList mediaSourceList = this.mediaSourceList;
        int size = mediaSourceList.mediaSourceHolders.size();
        if (shuffleOrder.getLength() != size) {
            shuffleOrder = shuffleOrder.cloneAndClear().cloneAndInsert(0, size);
        }
        mediaSourceList.shuffleOrder = shuffleOrder;
        handleMediaSourceListInfoRefreshed(mediaSourceList.createTimeline(), false);
    }

    public final void setState(int i) {
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.playbackState != i) {
            if (i != 2) {
                this.playbackMaybeBecameStuckAtMs = -9223372036854775807L;
            }
            this.playbackInfo = playbackInfo.copyWithPlaybackState(i);
        }
    }

    public final boolean shouldPlayWhenReady() {
        PlaybackInfo playbackInfo = this.playbackInfo;
        return playbackInfo.playWhenReady && playbackInfo.playbackSuppressionReason == 0;
    }

    public final boolean shouldUseLivePlaybackSpeedControl(Timeline timeline, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        if (mediaSource$MediaPeriodId.isAd() || timeline.isEmpty()) {
            return false;
        }
        int i = timeline.getPeriodByUid(mediaSource$MediaPeriodId.periodUid, this.period).windowIndex;
        Timeline.Window window = this.window;
        timeline.getWindow(i, window);
        return window.isLive() && window.isDynamic && window.windowStartTimeMs != -9223372036854775807L;
    }

    public final void startRenderers() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        if (mediaPeriodHolder == null) {
            return;
        }
        TrackSelectorResult trackSelectorResult = mediaPeriodHolder.trackSelectorResult;
        int i = 0;
        while (true) {
            BaseRenderer[] baseRendererArr = this.renderers;
            if (i >= baseRendererArr.length) {
                return;
            }
            if (trackSelectorResult.isRendererEnabled(i)) {
                BaseRenderer baseRenderer = baseRendererArr[i];
                int i2 = baseRenderer.state;
                if (i2 == 1) {
                    Log.checkState(i2 == 1);
                    baseRenderer.state = 2;
                    baseRenderer.onStarted();
                }
            }
            i++;
        }
    }

    public final void stopInternal(boolean z, boolean z2) {
        resetInternal(z || !this.foregroundMode, false, true, false);
        this.playbackInfoUpdate.incrementPendingOperationAcks(z2 ? 1 : 0);
        DefaultLoadControl defaultLoadControl = this.loadControl;
        if (defaultLoadControl.loadingStates.remove(this.playerId) != null) {
            defaultLoadControl.updateAllocator();
        }
        setState(1);
    }

    public final void stopRenderers() {
        int i;
        DefaultMediaClock defaultMediaClock = this.mediaClock;
        defaultMediaClock.standaloneClockIsStarted = false;
        StandaloneMediaClock standaloneMediaClock = defaultMediaClock.standaloneClock;
        if (standaloneMediaClock.started) {
            standaloneMediaClock.resetPosition(standaloneMediaClock.getPositionUs());
            standaloneMediaClock.started = false;
        }
        for (BaseRenderer baseRenderer : this.renderers) {
            if (isRendererEnabled(baseRenderer) && (i = baseRenderer.state) == 2) {
                Log.checkState(i == 2);
                baseRenderer.state = 1;
                baseRenderer.onStopped();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    public final void updateIsLoading() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.loading;
        boolean z = this.shouldContinueLoading || (mediaPeriodHolder != null && mediaPeriodHolder.mediaPeriod.isLoading());
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (z != playbackInfo.isLoading) {
            this.playbackInfo = new PlaybackInfo(playbackInfo.timeline, playbackInfo.periodId, playbackInfo.requestedContentPositionUs, playbackInfo.discontinuityStartPositionUs, playbackInfo.playbackState, playbackInfo.playbackError, z, playbackInfo.trackGroups, playbackInfo.trackSelectorResult, playbackInfo.staticMetadata, playbackInfo.loadingMediaPeriodId, playbackInfo.playWhenReady, playbackInfo.playWhenReadyChangeReason, playbackInfo.playbackSuppressionReason, playbackInfo.playbackParameters, playbackInfo.bufferedPositionUs, playbackInfo.totalBufferedDurationUs, playbackInfo.positionUs, playbackInfo.positionUpdateTimeMs, playbackInfo.sleepingForOffload);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void updateLoadControlTrackSelection(TrackSelectorResult trackSelectorResult) {
        MediaPeriodHolder mediaPeriodHolder = this.queue.loading;
        mediaPeriodHolder.getClass();
        getTotalBufferedDurationUs(mediaPeriodHolder.getBufferedPositionUs());
        if (shouldUseLivePlaybackSpeedControl(this.playbackInfo.timeline, mediaPeriodHolder.info.id)) {
            long j = this.livePlaybackSpeedControl.currentTargetLiveOffsetUs;
        }
        Timeline timeline = this.playbackInfo.timeline;
        float f = this.mediaClock.getPlaybackParameters().speed;
        boolean z = this.playbackInfo.playWhenReady;
        ExoTrackSelection[] exoTrackSelectionArr = trackSelectorResult.selections;
        DefaultLoadControl defaultLoadControl = this.loadControl;
        DefaultLoadControl.PlayerLoadingState playerLoadingState = (DefaultLoadControl.PlayerLoadingState) defaultLoadControl.loadingStates.get(this.playerId);
        playerLoadingState.getClass();
        int i = defaultLoadControl.targetBufferBytesOverwrite;
        if (i == -1) {
            int length = exoTrackSelectionArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = 13107200;
                if (i2 < length) {
                    ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
                    if (exoTrackSelection != null) {
                        switch (exoTrackSelection.getTrackGroup().type) {
                            case -2:
                                i4 = 0;
                                i3 += i4;
                                break;
                            case -1:
                            case 1:
                                i3 += i4;
                                break;
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                i4 = 144310272;
                                i3 += i4;
                                break;
                            case 2:
                                i4 = 131072000;
                                i3 += i4;
                                break;
                            case 3:
                            case 4:
                            case OffsetKt.Right /* 5 */:
                            case OffsetKt.End /* 6 */:
                                i4 = 131072;
                                i3 += i4;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i2++;
                } else {
                    i = Math.max(13107200, i3);
                }
            }
        }
        playerLoadingState.targetBufferBytes = i;
        defaultLoadControl.updateAllocator();
    }

    public final void updateMediaSourcesWithMediaItemsInternal(int i, int i2, List list) {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        MediaSourceList mediaSourceList = this.mediaSourceList;
        mediaSourceList.getClass();
        ArrayList arrayList = mediaSourceList.mediaSourceHolders;
        Log.checkArgument(i >= 0 && i <= i2 && i2 <= arrayList.size());
        Log.checkArgument(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((MediaSourceList.MediaSourceHolder) arrayList.get(i3)).mediaSource.updateMediaItem((MediaItem) list.get(i3 - i));
        }
        handleMediaSourceListInfoRefreshed(mediaSourceList.createTimeline(), false);
    }

    /* JADX WARN: Type inference failed for: r1v32, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final void updatePlaybackPositions() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.playing;
        if (mediaPeriodHolder == null) {
            return;
        }
        long readDiscontinuity = mediaPeriodHolder.prepared ? mediaPeriodHolder.mediaPeriod.readDiscontinuity() : -9223372036854775807L;
        if (readDiscontinuity != -9223372036854775807L) {
            if (!mediaPeriodHolder.isFullyBuffered()) {
                this.queue.removeAfter(mediaPeriodHolder);
                handleLoadingMediaPeriodChanged(false);
                maybeContinueLoading();
            }
            resetRendererPosition(readDiscontinuity);
            if (readDiscontinuity != this.playbackInfo.positionUs) {
                PlaybackInfo playbackInfo = this.playbackInfo;
                this.playbackInfo = handlePositionDiscontinuity(playbackInfo.periodId, readDiscontinuity, playbackInfo.requestedContentPositionUs, readDiscontinuity, true, 5);
            }
        } else {
            DefaultMediaClock defaultMediaClock = this.mediaClock;
            boolean z = mediaPeriodHolder != this.queue.reading;
            BaseRenderer baseRenderer = defaultMediaClock.rendererClockSource;
            StandaloneMediaClock standaloneMediaClock = defaultMediaClock.standaloneClock;
            if (baseRenderer == null || baseRenderer.isEnded() || ((z && defaultMediaClock.rendererClockSource.state != 2) || (!defaultMediaClock.rendererClockSource.isReady() && (z || defaultMediaClock.rendererClockSource.hasReadStreamToEnd())))) {
                defaultMediaClock.isUsingStandaloneClock = true;
                if (defaultMediaClock.standaloneClockIsStarted) {
                    standaloneMediaClock.start();
                }
            } else {
                MediaClock mediaClock = defaultMediaClock.rendererClock;
                mediaClock.getClass();
                long positionUs = mediaClock.getPositionUs();
                if (defaultMediaClock.isUsingStandaloneClock) {
                    if (positionUs >= standaloneMediaClock.getPositionUs()) {
                        defaultMediaClock.isUsingStandaloneClock = false;
                        if (defaultMediaClock.standaloneClockIsStarted) {
                            standaloneMediaClock.start();
                        }
                    } else if (standaloneMediaClock.started) {
                        standaloneMediaClock.resetPosition(standaloneMediaClock.getPositionUs());
                        standaloneMediaClock.started = false;
                    }
                }
                standaloneMediaClock.resetPosition(positionUs);
                PlaybackParameters playbackParameters = mediaClock.getPlaybackParameters();
                if (!playbackParameters.equals(standaloneMediaClock.playbackParameters)) {
                    standaloneMediaClock.setPlaybackParameters(playbackParameters);
                    defaultMediaClock.listener.handler.obtainMessage(16, playbackParameters).sendToTarget();
                }
            }
            long positionUs2 = defaultMediaClock.getPositionUs();
            this.rendererPositionUs = positionUs2;
            long j = positionUs2 - mediaPeriodHolder.rendererPositionOffsetUs;
            long j2 = this.playbackInfo.positionUs;
            if (!this.pendingMessages.isEmpty() && !this.playbackInfo.periodId.isAd()) {
                if (this.deliverPendingMessageAtStartPositionRequired) {
                    this.deliverPendingMessageAtStartPositionRequired = false;
                }
                PlaybackInfo playbackInfo2 = this.playbackInfo;
                playbackInfo2.timeline.getIndexOfPeriod(playbackInfo2.periodId.periodUid);
                int min = Math.min(this.nextPendingMessageIndexHint, this.pendingMessages.size());
                if (min > 0 && this.pendingMessages.get(min - 1) != null) {
                    throw new ClassCastException();
                }
                if (min < this.pendingMessages.size() && this.pendingMessages.get(min) != null) {
                    throw new ClassCastException();
                }
                this.nextPendingMessageIndexHint = min;
            }
            if (this.mediaClock.hasSkippedSilenceSinceLastCall()) {
                boolean z2 = !this.playbackInfoUpdate.isCompleted;
                PlaybackInfo playbackInfo3 = this.playbackInfo;
                this.playbackInfo = handlePositionDiscontinuity(playbackInfo3.periodId, j, playbackInfo3.requestedContentPositionUs, j, z2, 6);
            } else {
                PlaybackInfo playbackInfo4 = this.playbackInfo;
                playbackInfo4.positionUs = j;
                playbackInfo4.positionUpdateTimeMs = android.os.SystemClock.elapsedRealtime();
            }
        }
        this.playbackInfo.bufferedPositionUs = this.queue.loading.getBufferedPositionUs();
        PlaybackInfo playbackInfo5 = this.playbackInfo;
        playbackInfo5.totalBufferedDurationUs = getTotalBufferedDurationUs(playbackInfo5.bufferedPositionUs);
        PlaybackInfo playbackInfo6 = this.playbackInfo;
        if (playbackInfo6.playWhenReady && playbackInfo6.playbackState == 3 && shouldUseLivePlaybackSpeedControl(playbackInfo6.timeline, playbackInfo6.periodId)) {
            PlaybackInfo playbackInfo7 = this.playbackInfo;
            float f = 1.0f;
            if (playbackInfo7.playbackParameters.speed == 1.0f) {
                DefaultLivePlaybackSpeedControl defaultLivePlaybackSpeedControl = this.livePlaybackSpeedControl;
                long liveOffsetUs = getLiveOffsetUs(playbackInfo7.timeline, playbackInfo7.periodId.periodUid, playbackInfo7.positionUs);
                long j3 = this.playbackInfo.totalBufferedDurationUs;
                if (defaultLivePlaybackSpeedControl.mediaConfigurationTargetLiveOffsetUs != -9223372036854775807L) {
                    long j4 = liveOffsetUs - j3;
                    long j5 = defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetUs;
                    if (j5 == -9223372036854775807L) {
                        defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetUs = j4;
                        defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetDeviationUs = 0L;
                    } else {
                        defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetUs = Math.max(j4, (long) ((j4 * 9.999871E-4f) + (j5 * 0.999f)));
                        defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetDeviationUs = (long) ((9.999871E-4f * Math.abs(j4 - r14)) + (0.999f * defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetDeviationUs));
                    }
                    if (defaultLivePlaybackSpeedControl.lastPlaybackSpeedUpdateMs == -9223372036854775807L || android.os.SystemClock.elapsedRealtime() - defaultLivePlaybackSpeedControl.lastPlaybackSpeedUpdateMs >= 1000) {
                        defaultLivePlaybackSpeedControl.lastPlaybackSpeedUpdateMs = android.os.SystemClock.elapsedRealtime();
                        long j6 = (defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetDeviationUs * 3) + defaultLivePlaybackSpeedControl.smoothedMinPossibleLiveOffsetUs;
                        if (defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs > j6) {
                            float msToUs = Util.msToUs(1000L);
                            long[] jArr = {j6, defaultLivePlaybackSpeedControl.idealTargetLiveOffsetUs, defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs - (((long) ((defaultLivePlaybackSpeedControl.adjustedPlaybackSpeed - 1.0f) * msToUs)) + ((long) ((defaultLivePlaybackSpeedControl.maxPlaybackSpeed - 1.0f) * msToUs)))};
                            long j7 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j8 = jArr[i];
                                if (j8 > j7) {
                                    j7 = j8;
                                }
                            }
                            defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs = j7;
                        } else {
                            long constrainValue = Util.constrainValue(liveOffsetUs - ((long) (Math.max(0.0f, defaultLivePlaybackSpeedControl.adjustedPlaybackSpeed - 1.0f) / 1.0E-7f)), defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs, j6);
                            defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs = constrainValue;
                            long j9 = defaultLivePlaybackSpeedControl.maxTargetLiveOffsetUs;
                            if (j9 != -9223372036854775807L && constrainValue > j9) {
                                defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs = j9;
                            }
                        }
                        long j10 = liveOffsetUs - defaultLivePlaybackSpeedControl.currentTargetLiveOffsetUs;
                        if (Math.abs(j10) < defaultLivePlaybackSpeedControl.maxLiveOffsetErrorUsForUnitSpeed) {
                            defaultLivePlaybackSpeedControl.adjustedPlaybackSpeed = 1.0f;
                        } else {
                            defaultLivePlaybackSpeedControl.adjustedPlaybackSpeed = Util.constrainValue((1.0E-7f * j10) + 1.0f, defaultLivePlaybackSpeedControl.minPlaybackSpeed, defaultLivePlaybackSpeedControl.maxPlaybackSpeed);
                        }
                        f = defaultLivePlaybackSpeedControl.adjustedPlaybackSpeed;
                    } else {
                        f = defaultLivePlaybackSpeedControl.adjustedPlaybackSpeed;
                    }
                }
                if (this.mediaClock.getPlaybackParameters().speed != f) {
                    PlaybackParameters playbackParameters2 = new PlaybackParameters(f, this.playbackInfo.playbackParameters.pitch);
                    this.handler.removeMessages(16);
                    this.mediaClock.setPlaybackParameters(playbackParameters2);
                    handlePlaybackParameters(this.playbackInfo.playbackParameters, this.mediaClock.getPlaybackParameters().speed, false, false);
                }
            }
        }
    }

    public final void updatePlaybackSpeedSettingsForNewPeriod(Timeline timeline, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, Timeline timeline2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId2, long j, boolean z) {
        if (!shouldUseLivePlaybackSpeedControl(timeline, mediaSource$MediaPeriodId)) {
            PlaybackParameters playbackParameters = mediaSource$MediaPeriodId.isAd() ? PlaybackParameters.DEFAULT : this.playbackInfo.playbackParameters;
            DefaultMediaClock defaultMediaClock = this.mediaClock;
            if (defaultMediaClock.getPlaybackParameters().equals(playbackParameters)) {
                return;
            }
            this.handler.removeMessages(16);
            defaultMediaClock.setPlaybackParameters(playbackParameters);
            handlePlaybackParameters(this.playbackInfo.playbackParameters, playbackParameters.speed, false, false);
            return;
        }
        Object obj = mediaSource$MediaPeriodId.periodUid;
        Timeline.Period period = this.period;
        int i = timeline.getPeriodByUid(obj, period).windowIndex;
        Timeline.Window window = this.window;
        timeline.getWindow(i, window);
        MediaItem.LiveConfiguration liveConfiguration = window.liveConfiguration;
        DefaultLivePlaybackSpeedControl defaultLivePlaybackSpeedControl = this.livePlaybackSpeedControl;
        defaultLivePlaybackSpeedControl.getClass();
        defaultLivePlaybackSpeedControl.mediaConfigurationTargetLiveOffsetUs = Util.msToUs(liveConfiguration.targetOffsetMs);
        defaultLivePlaybackSpeedControl.minTargetLiveOffsetUs = Util.msToUs(liveConfiguration.minOffsetMs);
        defaultLivePlaybackSpeedControl.maxTargetLiveOffsetUs = Util.msToUs(liveConfiguration.maxOffsetMs);
        float f = liveConfiguration.minPlaybackSpeed;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        defaultLivePlaybackSpeedControl.minPlaybackSpeed = f;
        float f2 = liveConfiguration.maxPlaybackSpeed;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        defaultLivePlaybackSpeedControl.maxPlaybackSpeed = f2;
        if (f == 1.0f && f2 == 1.0f) {
            defaultLivePlaybackSpeedControl.mediaConfigurationTargetLiveOffsetUs = -9223372036854775807L;
        }
        defaultLivePlaybackSpeedControl.maybeResetTargetLiveOffsetUs();
        if (j != -9223372036854775807L) {
            defaultLivePlaybackSpeedControl.targetLiveOffsetOverrideUs = getLiveOffsetUs(timeline, obj, j);
            defaultLivePlaybackSpeedControl.maybeResetTargetLiveOffsetUs();
            return;
        }
        if (!Objects.equals(!timeline2.isEmpty() ? timeline2.getWindow(timeline2.getPeriodByUid(mediaSource$MediaPeriodId2.periodUid, period).windowIndex, window, 0L).uid : null, window.uid) || z) {
            defaultLivePlaybackSpeedControl.targetLiveOffsetOverrideUs = -9223372036854775807L;
            defaultLivePlaybackSpeedControl.maybeResetTargetLiveOffsetUs();
        }
    }

    public final void updateRebufferingState(boolean z, boolean z2) {
        long j;
        this.isRebuffering = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.clock.getClass();
            j = android.os.SystemClock.elapsedRealtime();
        }
        this.lastRebufferRealtimeMs = j;
    }

    public final synchronized void waitUninterruptibly(ExoPlayer$Builder$$ExternalSyntheticLambda0 exoPlayer$Builder$$ExternalSyntheticLambda0, long j) {
        this.clock.getClass();
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) exoPlayer$Builder$$ExternalSyntheticLambda0.get()).booleanValue() && j > 0) {
            try {
                this.clock.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            this.clock.getClass();
            j = elapsedRealtime - android.os.SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }
}
