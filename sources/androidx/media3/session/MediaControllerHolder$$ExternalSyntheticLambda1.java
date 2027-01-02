package androidx.media3.session;

import android.view.Choreographer;
import androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Util;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerHolder$$ExternalSyntheticLambda1 implements Executor {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaControllerHolder$$ExternalSyntheticLambda1(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Util.postOrRun(((MediaControllerHolder) this.f$0).handler, runnable);
                break;
            default:
                ((Choreographer) this.f$0).postFrameCallback(new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1(runnable, 0));
                break;
        }
    }
}
