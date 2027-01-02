package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.lifecycle.LiveData$1;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.util.ReleasableExecutor$1;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import coil.ImageLoader$Builder;
import com.google.common.base.Splitter;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Path;

/* loaded from: classes.dex */
public final class ProgressiveMediaSource extends BaseMediaSource {
    public final int continueLoadingCheckIntervalBytes;
    public final DataSource.Factory dataSourceFactory;
    public final DrmSessionManager drmSessionManager;
    public final Path.Companion loadableLoadErrorHandlingPolicy;
    public MediaItem mediaItem;
    public final Snapshot$Companion$$ExternalSyntheticLambda0 progressiveMediaExtractorFactory;
    public final boolean suppressPrepareError;
    public boolean timelineIsLive;
    public boolean timelineIsSeekable;
    public TransferListener transferListener;
    public boolean timelineIsPlaceholder = true;
    public long timelineDurationUs = -9223372036854775807L;

    /* renamed from: androidx.media3.exoplayer.source.ProgressiveMediaSource$1, reason: invalid class name */
    public final class AnonymousClass1 extends ForwardingTimeline {
        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            super.getPeriod(i, period, z);
            period.isPlaceholder = true;
            return period;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
            super.getWindow(i, window, j);
            window.isPlaceholder = true;
            return window;
        }
    }

    public final class Factory implements MediaSource$Factory {
        public final int continueLoadingCheckIntervalBytes;
        public final DataSource.Factory dataSourceFactory;
        public final ImageLoader$Builder drmSessionManagerProvider;
        public final Path.Companion loadErrorHandlingPolicy;
        public final Snapshot$Companion$$ExternalSyntheticLambda0 progressiveMediaExtractorFactory;
        public boolean suppressPrepareError;

        public Factory(DataSource.Factory factory, ExtractorsFactory extractorsFactory) {
            Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = new Snapshot$Companion$$ExternalSyntheticLambda0(11, extractorsFactory);
            ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(21);
            Path.Companion companion = new Path.Companion(2);
            this.dataSourceFactory = factory;
            this.progressiveMediaExtractorFactory = snapshot$Companion$$ExternalSyntheticLambda0;
            this.drmSessionManagerProvider = imageLoader$Builder;
            this.loadErrorHandlingPolicy = companion;
            this.continueLoadingCheckIntervalBytes = 1048576;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource$Factory
        public final ProgressiveMediaSource createMediaSource(MediaItem mediaItem) {
            DrmSessionManager drmSessionManager;
            mediaItem.localConfiguration.getClass();
            DataSource.Factory factory = this.dataSourceFactory;
            Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = this.progressiveMediaExtractorFactory;
            ImageLoader$Builder imageLoader$Builder = this.drmSessionManagerProvider;
            imageLoader$Builder.getClass();
            mediaItem.localConfiguration.getClass();
            MediaItem.DrmConfiguration drmConfiguration = mediaItem.localConfiguration.drmConfiguration;
            if (drmConfiguration == null) {
                drmSessionManager = DrmSessionManager.DRM_UNSUPPORTED;
            } else {
                synchronized (imageLoader$Builder.applicationContext) {
                    try {
                        if (!drmConfiguration.equals((MediaItem.DrmConfiguration) imageLoader$Builder.defaults)) {
                            imageLoader$Builder.defaults = drmConfiguration;
                            imageLoader$Builder.options = ImageLoader$Builder.createManager(drmConfiguration);
                        }
                        drmSessionManager = (DefaultDrmSessionManager) imageLoader$Builder.options;
                        drmSessionManager.getClass();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return new ProgressiveMediaSource(mediaItem, factory, snapshot$Companion$$ExternalSyntheticLambda0, drmSessionManager, this.loadErrorHandlingPolicy, this.continueLoadingCheckIntervalBytes, this.suppressPrepareError);
        }
    }

    public ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0, DrmSessionManager drmSessionManager, Path.Companion companion, int i, boolean z) {
        this.mediaItem = mediaItem;
        this.dataSourceFactory = factory;
        this.progressiveMediaExtractorFactory = snapshot$Companion$$ExternalSyntheticLambda0;
        this.drmSessionManager = drmSessionManager;
        this.loadableLoadErrorHandlingPolicy = companion;
        this.continueLoadingCheckIntervalBytes = i;
        this.suppressPrepareError = z;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final boolean canUpdateMediaItem(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = getMediaItem().localConfiguration;
        localConfiguration.getClass();
        MediaItem.LocalConfiguration localConfiguration2 = mediaItem.localConfiguration;
        if (localConfiguration2 != null && localConfiguration2.uri.equals(localConfiguration.uri) && localConfiguration2.imageDurationMs == localConfiguration.imageDurationMs) {
            int i = Util.SDK_INT;
            if (Objects.equals(localConfiguration2.customCacheKey, localConfiguration.customCacheKey)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final MediaPeriod createPeriod(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, DefaultAllocator defaultAllocator, long j) {
        DataSource createDataSource = this.dataSourceFactory.createDataSource();
        TransferListener transferListener = this.transferListener;
        if (transferListener != null) {
            createDataSource.addTransferListener(transferListener);
        }
        MediaItem.LocalConfiguration localConfiguration = getMediaItem().localConfiguration;
        localConfiguration.getClass();
        Log.checkStateNotNull(this.playerId);
        ExtractorsFactory extractorsFactory = (ExtractorsFactory) this.progressiveMediaExtractorFactory.f$0;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.applicationContext = extractorsFactory;
        DrmSessionEventListener.EventDispatcher eventDispatcher = new DrmSessionEventListener.EventDispatcher(this.drmEventDispatcher.listenerAndHandlers, 0, mediaSource$MediaPeriodId);
        Splitter splitter = new Splitter((CopyOnWriteArrayList) this.eventDispatcher.strategy, 0, mediaSource$MediaPeriodId);
        long msToUs = Util.msToUs(localConfiguration.imageDurationMs);
        return new ProgressiveMediaPeriod(localConfiguration.uri, createDataSource, imageLoader$Builder, this.drmSessionManager, eventDispatcher, this.loadableLoadErrorHandlingPolicy, splitter, this, defaultAllocator, localConfiguration.customCacheKey, this.continueLoadingCheckIntervalBytes, this.suppressPrepareError, msToUs, null);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final synchronized MediaItem getMediaItem() {
        return this.mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void maybeThrowSourceInfoRefreshError() {
    }

    public final void notifySourceInfoRefreshed() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.timelineDurationUs, this.timelineIsSeekable, this.timelineIsLive, getMediaItem());
        if (this.timelineIsPlaceholder) {
            singlePeriodTimeline = new AnonymousClass1(singlePeriodTimeline);
        }
        refreshSourceInfo(singlePeriodTimeline);
    }

    public final void onSourceInfoRefreshed(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.timelineDurationUs;
        }
        if (!this.timelineIsPlaceholder && this.timelineDurationUs == j && this.timelineIsSeekable == z && this.timelineIsLive == z2) {
            return;
        }
        this.timelineDurationUs = j;
        this.timelineIsSeekable = z;
        this.timelineIsLive = z2;
        this.timelineIsPlaceholder = false;
        notifySourceInfoRefreshed();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void prepareSourceInternal(TransferListener transferListener) {
        this.transferListener = transferListener;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        PlayerId playerId = this.playerId;
        Log.checkStateNotNull(playerId);
        DrmSessionManager drmSessionManager = this.drmSessionManager;
        drmSessionManager.setPlayer(myLooper, playerId);
        drmSessionManager.prepare();
        notifySourceInfoRefreshed();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void releasePeriod(MediaPeriod mediaPeriod) {
        ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) mediaPeriod;
        if (progressiveMediaPeriod.prepared) {
            for (SampleQueue sampleQueue : progressiveMediaPeriod.sampleQueues) {
                sampleQueue.discardToEnd();
                DrmSession drmSession = sampleQueue.currentDrmSession;
                if (drmSession != null) {
                    drmSession.release(sampleQueue.drmEventDispatcher);
                    sampleQueue.currentDrmSession = null;
                    sampleQueue.downstreamFormat = null;
                }
            }
        }
        Loader loader = progressiveMediaPeriod.loader;
        Loader.LoadTask loadTask = loader.currentTask;
        if (loadTask != null) {
            loadTask.cancel(true);
        }
        LiveData$1 liveData$1 = new LiveData$1(5, progressiveMediaPeriod);
        ReleasableExecutor$1 releasableExecutor$1 = loader.downloadExecutor;
        releasableExecutor$1.execute(liveData$1);
        DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 = releasableExecutor$1.val$releaseCallback;
        releasableExecutor$1.val$executor.shutdown();
        progressiveMediaPeriod.handler.removeCallbacksAndMessages(null);
        progressiveMediaPeriod.callback = null;
        progressiveMediaPeriod.released = true;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void releaseSourceInternal() {
        this.drmSessionManager.release();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final synchronized void updateMediaItem(MediaItem mediaItem) {
        this.mediaItem = mediaItem;
    }
}
