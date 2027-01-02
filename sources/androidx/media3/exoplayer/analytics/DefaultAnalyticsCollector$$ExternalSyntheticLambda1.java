package androidx.media3.exoplayer.analytics;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.FlagSet;
import androidx.media3.common.util.ListenerSet;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class DefaultAnalyticsCollector$$ExternalSyntheticLambda1 implements ListenerSet.Event, ListenerSet.IterationFinishedEvent {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DefaultAnalyticsCollector$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                mediaMetricsListener.getClass();
                break;
            case 1:
                mediaMetricsListener.getClass();
                break;
            case 2:
                mediaMetricsListener.getClass();
                break;
            case 3:
                mediaMetricsListener.getClass();
                break;
            case 4:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Right /* 5 */:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.End /* 6 */:
                mediaMetricsListener.getClass();
                break;
            case 7:
                mediaMetricsListener.getClass();
                break;
            case 8:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Start /* 9 */:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Left /* 10 */:
                mediaMetricsListener.getClass();
                break;
            case 11:
                mediaMetricsListener.getClass();
                break;
            case 12:
                mediaMetricsListener.getClass();
                break;
            case 13:
                mediaMetricsListener.getClass();
                break;
            case 14:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Horizontal /* 15 */:
            default:
                mediaMetricsListener.getClass();
                break;
            case 16:
                mediaMetricsListener.getClass();
                break;
            case 17:
                mediaMetricsListener.getClass();
                break;
            case 18:
                mediaMetricsListener.getClass();
                break;
            case 19:
                mediaMetricsListener.getClass();
                break;
            case 20:
                mediaMetricsListener.getClass();
                break;
            case 21:
                mediaMetricsListener.getClass();
                break;
            case 22:
                mediaMetricsListener.getClass();
                break;
            case 23:
                mediaMetricsListener.getClass();
                break;
            case 24:
                mediaMetricsListener.getClass();
                break;
            case 25:
                mediaMetricsListener.getClass();
                break;
            case 26:
                mediaMetricsListener.getClass();
                break;
            case 27:
                mediaMetricsListener.getClass();
                break;
            case 28:
                mediaMetricsListener.getClass();
                break;
        }
    }
}
