package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Splitter f$0;
    public final /* synthetic */ LoadEventInfo f$1;
    public final /* synthetic */ MediaLoadData f$2;

    public /* synthetic */ MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(Splitter splitter, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.$r8$classId = i;
        this.f$0 = splitter;
        this.f$1 = loadEventInfo;
        this.f$2 = mediaLoadData;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        MediaSourceEventListener mediaSourceEventListener = (MediaSourceEventListener) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Splitter splitter = this.f$0;
                mediaSourceEventListener.onLoadStarted(splitter.limit, (MediaSource$MediaPeriodId) splitter.trimmer, this.f$1, this.f$2);
                break;
            case 1:
                Splitter splitter2 = this.f$0;
                mediaSourceEventListener.onLoadCompleted(splitter2.limit, (MediaSource$MediaPeriodId) splitter2.trimmer, this.f$1, this.f$2);
                break;
            default:
                Splitter splitter3 = this.f$0;
                mediaSourceEventListener.onLoadCanceled(splitter3.limit, (MediaSource$MediaPeriodId) splitter3.trimmer, this.f$1, this.f$2);
                break;
        }
    }
}
