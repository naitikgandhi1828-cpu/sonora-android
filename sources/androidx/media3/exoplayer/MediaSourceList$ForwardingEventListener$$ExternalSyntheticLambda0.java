package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f$0;
    public final /* synthetic */ Pair f$1;
    public final /* synthetic */ LoadEventInfo f$2;
    public final /* synthetic */ MediaLoadData f$3;

    public /* synthetic */ MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda0(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.$r8$classId = i;
        this.f$0 = forwardingEventListener;
        this.f$1 = pair;
        this.f$2 = loadEventInfo;
        this.f$3 = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DefaultAnalyticsCollector defaultAnalyticsCollector = MediaSourceList.this.eventListener;
                Pair pair = this.f$1;
                defaultAnalyticsCollector.onLoadCanceled(((Integer) pair.first).intValue(), (MediaSource$MediaPeriodId) pair.second, this.f$2, this.f$3);
                break;
            case 1:
                DefaultAnalyticsCollector defaultAnalyticsCollector2 = MediaSourceList.this.eventListener;
                Pair pair2 = this.f$1;
                defaultAnalyticsCollector2.onLoadStarted(((Integer) pair2.first).intValue(), (MediaSource$MediaPeriodId) pair2.second, this.f$2, this.f$3);
                break;
            default:
                DefaultAnalyticsCollector defaultAnalyticsCollector3 = MediaSourceList.this.eventListener;
                Pair pair3 = this.f$1;
                defaultAnalyticsCollector3.onLoadCompleted(((Integer) pair3.first).intValue(), (MediaSource$MediaPeriodId) pair3.second, this.f$2, this.f$3);
                break;
        }
    }
}
