package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.MediaPeriod;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class ProgressiveMediaPeriod$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ProgressiveMediaPeriod f$0;

    public /* synthetic */ ProgressiveMediaPeriod$$ExternalSyntheticLambda0(ProgressiveMediaPeriod progressiveMediaPeriod, int i) {
        this.$r8$classId = i;
        this.f$0 = progressiveMediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.isLengthKnown = true;
                break;
            case 1:
                this.f$0.maybeFinishPrepare();
                break;
            default:
                ProgressiveMediaPeriod progressiveMediaPeriod = this.f$0;
                if (!progressiveMediaPeriod.released) {
                    MediaPeriod.Callback callback = progressiveMediaPeriod.callback;
                    callback.getClass();
                    callback.onContinueLoadingRequested(progressiveMediaPeriod);
                    break;
                }
                break;
        }
    }
}
