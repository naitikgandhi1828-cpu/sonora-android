package androidx.compose.ui.text.input;

import android.view.Choreographer;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1 implements Choreographer.FrameCallback {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Runnable f$0;

    public /* synthetic */ TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1(Runnable runnable, int i) {
        this.$r8$classId = i;
        this.f$0 = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.run();
                break;
            default:
                this.f$0.run();
                break;
        }
    }
}
