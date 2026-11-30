package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.compose.ui.platform.LayerMatrixCache;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.util.ReleasableExecutor$1;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Path;

/* loaded from: classes.dex */
public final class SingleSampleMediaSource extends BaseMediaSource {
    public final DataSource.Factory dataSourceFactory;
    public final DataSpec dataSpec;
    public final Format format;
    public final Path.Companion loadErrorHandlingPolicy;
    public final MediaItem mediaItem;
    public final SinglePeriodTimeline timeline;
    public TransferListener transferListener;
    public final long durationUs = -9223372036854775807L;
    public final boolean treatLoadErrorsAsEndOfStream = true;

    public SingleSampleMediaSource(MediaItem.SubtitleConfiguration subtitleConfiguration, DataSource.Factory factory, Path.Companion companion) {
        MediaItem.LiveConfiguration.Builder builder;
        MediaItem.LocalConfiguration localConfiguration;
        this.dataSourceFactory = factory;
        this.loadErrorHandlingPolicy = companion;
        boolean z = true;
        MediaItem.ClippingConfiguration.Builder builder2 = new MediaItem.ClippingConfiguration.Builder();
        LayerMatrixCache layerMatrixCache = new LayerMatrixCache();
        List emptyList = Collections.emptyList();
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder3 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        Uri uri = Uri.EMPTY;
        String uri2 = subtitleConfiguration.uri.toString();
        uri2.getClass();
        ImmutableList copyOf = ImmutableList.copyOf((Collection) ImmutableList.of((Object) subtitleConfiguration));
        if (((Uri) layerMatrixCache.androidMatrixCache) != null && ((UUID) layerMatrixCache.getMatrix) == null) {
            z = false;
        }
        Log.checkState(z);
        if (uri != null) {
            MediaItem.DrmConfiguration drmConfiguration = ((UUID) layerMatrixCache.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache) : null;
            builder = builder3;
            localConfiguration = new MediaItem.LocalConfiguration(uri, null, drmConfiguration, null, emptyList, null, copyOf, -9223372036854775807L);
        } else {
            builder = builder3;
            localConfiguration = null;
        }
        MediaItem mediaItem = new MediaItem(uri2, new MediaItem.ClippingProperties(builder2), localConfiguration, new MediaItem.LiveConfiguration(builder), MediaMetadata.EMPTY, requestMetadata);
        this.mediaItem = mediaItem;
        Format.Builder builder4 = new Format.Builder();
        String str = subtitleConfiguration.mimeType;
        builder4.sampleMimeType = MimeTypes.normalizeMimeType(str == null ? "text/x-unknown" : str);
        builder4.language = subtitleConfiguration.language;
        builder4.selectionFlags = subtitleConfiguration.selectionFlags;
        builder4.roleFlags = subtitleConfiguration.roleFlags;
        builder4.label = subtitleConfiguration.label;
        String str2 = subtitleConfiguration.id;
        builder4.id = str2 != null ? str2 : null;
        this.format = new Format(builder4);
        Map emptyMap = Collections.emptyMap();
        Uri uri3 = subtitleConfiguration.uri;
        Log.checkStateNotNull(uri3, "The uri must be set.");
        this.dataSpec = new DataSpec(uri3, 1, null, emptyMap, 0L, -1L, null, 1);
        this.timeline = new SinglePeriodTimeline(-9223372036854775807L, true, false, mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final MediaPeriod createPeriod(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, DefaultAllocator defaultAllocator, long j) {
        TransferListener transferListener = this.transferListener;
        Splitter splitter = new Splitter((CopyOnWriteArrayList) this.eventDispatcher.strategy, 0, mediaSource$MediaPeriodId);
        return new SingleSampleMediaPeriod(this.dataSpec, this.dataSourceFactory, transferListener, this.format, this.durationUs, this.loadErrorHandlingPolicy, splitter, this.treatLoadErrorsAsEndOfStream);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final MediaItem getMediaItem() {
        return this.mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void maybeThrowSourceInfoRefreshError() {
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void prepareSourceInternal(TransferListener transferListener) {
        this.transferListener = transferListener;
        refreshSourceInfo(this.timeline);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void releasePeriod(MediaPeriod mediaPeriod) {
        Loader loader = ((SingleSampleMediaPeriod) mediaPeriod).loader;
        Loader.LoadTask loadTask = loader.currentTask;
        if (loadTask != null) {
            loadTask.cancel(true);
        }
        ReleasableExecutor$1 releasableExecutor$1 = loader.downloadExecutor;
        DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 = releasableExecutor$1.val$releaseCallback;
        releasableExecutor$1.val$executor.shutdown();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void releaseSourceInternal() {
    }
}
