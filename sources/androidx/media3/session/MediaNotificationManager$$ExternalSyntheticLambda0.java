package androidx.media3.session;

import android.os.Handler;
import androidx.media3.common.util.Util;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaNotificationManager$$ExternalSyntheticLambda0 implements Executor {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Handler f$0;

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda0(Handler handler, int i) {
        this.$r8$classId = i;
        this.f$0 = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Util.postOrRun(this.f$0, runnable);
                break;
            default:
                this.f$0.post(runnable);
                break;
        }
    }
}
