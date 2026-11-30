package kotlinx.coroutines;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class ChildContinuation extends JobNode {
    public final /* synthetic */ int $r8$classId;
    public final CancellableContinuationImpl child;

    public /* synthetic */ ChildContinuation(CancellableContinuationImpl cancellableContinuationImpl, int i) {
        this.$r8$classId = i;
        this.child = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.JobNode
    public final boolean getOnCancelling() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return true;
            default:
                return false;
        }
    }

    @Override // kotlinx.coroutines.JobNode
    public final void invoke(Throwable th) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                JobSupport job = getJob();
                CancellableContinuationImpl cancellableContinuationImpl = this.child;
                Throwable continuationCancellationCause = cancellableContinuationImpl.getContinuationCancellationCause(job);
                if (cancellableContinuationImpl.isReusable()) {
                    DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) cancellableContinuationImpl.delegate;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = DispatchedContinuation._reusableCancellableContinuation$volatile$FU;
                        Object obj = atomicReferenceFieldUpdater.get(dispatchedContinuation);
                        Symbol symbol = InlineList.REUSABLE_CLAIMED;
                        if (Intrinsics.areEqual(obj, symbol)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(dispatchedContinuation, symbol, continuationCancellationCause)) {
                                if (atomicReferenceFieldUpdater.get(dispatchedContinuation) != symbol) {
                                    break;
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (!atomicReferenceFieldUpdater.compareAndSet(dispatchedContinuation, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(dispatchedContinuation) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                cancellableContinuationImpl.cancel(continuationCancellationCause);
                if (!cancellableContinuationImpl.isReusable()) {
                    cancellableContinuationImpl.detachChild$kotlinx_coroutines_core();
                    break;
                }
                break;
            default:
                this.child.resumeWith(Unit.INSTANCE);
                break;
        }
    }
}
