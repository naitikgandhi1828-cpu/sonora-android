package kotlinx.coroutines.channels;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class BufferedChannel$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ BufferedChannel$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                InlineList.callUndeliveredElement((Function1) this.f$0, this.f$1, (CoroutineContext) obj3);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = MutexImpl.owner$volatile$FU;
                MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner = (MutexImpl.CancellableContinuationWithOwner) this.f$1;
                Object obj4 = cancellableContinuationWithOwner.owner;
                MutexImpl mutexImpl = (MutexImpl) this.f$0;
                atomicReferenceFieldUpdater.set(mutexImpl, obj4);
                mutexImpl.unlock(cancellableContinuationWithOwner.owner);
                break;
        }
        return Unit.INSTANCE;
    }
}
