package androidx.media3.exoplayer.analytics;

import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;

/* loaded from: classes.dex */
public abstract /* synthetic */ class MediaMetricsListener$$ExternalSyntheticApiModelOutline1 {
    public static /* bridge */ /* synthetic */ MediaMetricsManager m(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ NetworkEvent.Builder m() {
        return new NetworkEvent.Builder();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ PlaybackErrorEvent.Builder m624m() {
        return new PlaybackErrorEvent.Builder();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ PlaybackMetrics.Builder m625m(Object obj) {
        return (PlaybackMetrics.Builder) obj;
    }
}
