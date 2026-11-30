package androidx.media3.common.util;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SettableFuture f$0;
    public final /* synthetic */ ListenableFuture f$1;

    public /* synthetic */ Util$$ExternalSyntheticLambda2(SettableFuture settableFuture, ListenableFuture listenableFuture, int i) {
        this.$r8$classId = i;
        this.f$0 = settableFuture;
        this.f$1 = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SettableFuture settableFuture = this.f$0;
                ListenableFuture listenableFuture = this.f$1;
                if (settableFuture.value instanceof AbstractFuture.Cancellation) {
                    listenableFuture.cancel(false);
                    break;
                }
                break;
            default:
                SettableFuture settableFuture2 = this.f$0;
                ListenableFuture listenableFuture2 = this.f$1;
                if (settableFuture2.value instanceof AbstractFuture.Cancellation) {
                    listenableFuture2.cancel(false);
                    break;
                }
                break;
        }
    }
}
