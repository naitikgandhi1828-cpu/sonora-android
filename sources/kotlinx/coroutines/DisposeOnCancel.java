package kotlinx.coroutines;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class DisposeOnCancel implements CancelHandler {
    public final /* synthetic */ int $r8$classId;
    public final Object handle;

    public /* synthetic */ DisposeOnCancel(int i, Object obj) {
        this.$r8$classId = i;
        this.handle = obj;
    }

    @Override // kotlinx.coroutines.CancelHandler
    public final void invoke(Throwable th) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((DisposableHandle) this.handle).dispose();
                break;
            case 1:
                ((ScheduledFuture) this.handle).cancel(false);
                break;
            default:
                ((Function1) this.handle).invoke(th);
                break;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "DisposeOnCancel[" + ((DisposableHandle) this.handle) + ']';
            case 1:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.handle) + ']';
            default:
                return "CancelHandler.UserSupplied[" + ((Function1) this.handle).getClass().getSimpleName() + '@' + JobKt.getHexAddress(this) + ']';
        }
    }
}
