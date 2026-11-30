package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.compose.ui.platform.LayerMatrixCache;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import com.google.common.collect.RegularImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class SinglePeriodTimeline extends Timeline {
    public static final Object UID = new Object();
    public final boolean isSeekable;
    public final MediaItem.LiveConfiguration liveConfiguration;
    public final MediaItem mediaItem;
    public final long periodDurationUs;
    public final long windowDurationUs;

    static {
        MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
        LayerMatrixCache layerMatrixCache = new LayerMatrixCache();
        List emptyList = Collections.emptyList();
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        Uri uri = Uri.EMPTY;
        Log.checkState(((Uri) layerMatrixCache.androidMatrixCache) == null || ((UUID) layerMatrixCache.getMatrix) != null);
        if (uri != null) {
            new MediaItem.LocalConfiguration(uri, null, ((UUID) layerMatrixCache.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache) : null, null, emptyList, null, regularImmutableList, -9223372036854775807L);
        }
        new MediaItem.ClippingProperties(builder);
        new MediaItem.LiveConfiguration(builder2);
        MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2, MediaItem mediaItem) {
        MediaItem.LiveConfiguration liveConfiguration = z2 ? mediaItem.liveConfiguration : null;
        this.periodDurationUs = j;
        this.windowDurationUs = j;
        this.isSeekable = z;
        mediaItem.getClass();
        this.mediaItem = mediaItem;
        this.liveConfiguration = liveConfiguration;
    }

    @Override // androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        return UID.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        Log.checkIndex(i, 1);
        Object obj = z ? UID : null;
        period.getClass();
        period.set(null, obj, 0, this.periodDurationUs, 0L, AdPlaybackState.NONE, false);
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final int getPeriodCount() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int i) {
        Log.checkIndex(i, 1);
        return UID;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        Log.checkIndex(i, 1);
        window.set(Timeline.Window.SINGLE_WINDOW_UID, this.mediaItem, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.isSeekable, false, this.liveConfiguration, 0L, this.windowDurationUs, 0, 0, 0L);
        return window;
    }

    @Override // androidx.media3.common.Timeline
    public final int getWindowCount() {
        return 1;
    }
}
