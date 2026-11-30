package kotlinx.coroutines;

import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class InterruptibleKt$runInterruptible$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ BitmapFactoryDecoder$$ExternalSyntheticLambda0 $block;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterruptibleKt$runInterruptible$2(BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0, Continuation continuation) {
        super(2, continuation);
        this.$block = bitmapFactoryDecoder$$ExternalSyntheticLambda0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(this.$block, continuation);
        interruptibleKt$runInterruptible$2.L$0 = obj;
        return interruptibleKt$runInterruptible$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InterruptibleKt$runInterruptible$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        ResultKt.throwOnFailure(obj);
        CoroutineContext coroutineContext = ((CoroutineScope) this.L$0).getCoroutineContext();
        BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0 = this.$block;
        try {
            ThreadState threadState = new ThreadState();
            threadState.cancelHandle = JobKt.invokeOnCompletion(JobKt.getJob(coroutineContext), true, threadState);
            try {
                do {
                    atomicIntegerFieldUpdater = ThreadState._state$volatile$FU;
                    i = atomicIntegerFieldUpdater.get(threadState);
                    if (i != 0) {
                        if (i != 2 && i != 3) {
                            ThreadState.invalidState(i);
                            throw null;
                        }
                    }
                    return bitmapFactoryDecoder$$ExternalSyntheticLambda0.invoke();
                } while (!atomicIntegerFieldUpdater.compareAndSet(threadState, i, 0));
                return bitmapFactoryDecoder$$ExternalSyntheticLambda0.invoke();
            } finally {
                threadState.clearInterrupt();
            }
        } catch (InterruptedException e) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
        }
    }
}
