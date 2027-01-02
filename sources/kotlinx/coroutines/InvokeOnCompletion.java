package kotlinx.coroutines;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobSupport;

/* loaded from: classes.dex */
public final class InvokeOnCompletion extends JobNode {
    public final /* synthetic */ int $r8$classId;
    public final Object handler;

    public /* synthetic */ InvokeOnCompletion(int i, Object obj) {
        this.$r8$classId = i;
        this.handler = obj;
    }

    @Override // kotlinx.coroutines.JobNode
    public final boolean getOnCancelling() {
        switch (this.$r8$classId) {
        }
        return false;
    }

    @Override // kotlinx.coroutines.JobNode
    public final void invoke(Throwable th) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Function1) this.handler).invoke(th);
                break;
            case 1:
                ((DisposableHandle) this.handler).dispose();
                break;
            default:
                Object obj = JobSupport._state$volatile$FU.get(getJob());
                boolean z = obj instanceof CompletedExceptionally;
                JobSupport.AwaitContinuation awaitContinuation = (JobSupport.AwaitContinuation) this.handler;
                if (!z) {
                    awaitContinuation.resumeWith(JobKt.unboxState(obj));
                    break;
                } else {
                    awaitContinuation.resumeWith(ResultKt.createFailure(((CompletedExceptionally) obj).cause));
                    break;
                }
        }
    }
}
