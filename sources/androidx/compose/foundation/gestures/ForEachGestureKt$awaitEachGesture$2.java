package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class ForEachGestureKt$awaitEachGesture$2 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ RestrictedSuspendLambda $block;
    public final /* synthetic */ CoroutineContext $currentContext;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ForEachGestureKt$awaitEachGesture$2(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$currentContext = coroutineContext;
        this.$block = (RestrictedSuspendLambda) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ForEachGestureKt$awaitEachGesture$2 forEachGestureKt$awaitEachGesture$2 = new ForEachGestureKt$awaitEachGesture$2(this.$currentContext, this.$block, continuation);
        forEachGestureKt$awaitEachGesture$2.L$0 = obj;
        return forEachGestureKt$awaitEachGesture$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForEachGestureKt$awaitEachGesture$2) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0057 -> B:8:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x006c -> B:8:0x0028). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object awaitAllPointersUp;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3 = this.label;
        CoroutineContext coroutineContext = this.$currentContext;
        try {
        } catch (CancellationException e) {
            e = e;
            if (JobKt.isActive(coroutineContext)) {
                throw e;
            }
            this.L$0 = pointerEventHandlerCoroutine3;
            this.label = 3;
            Object awaitAllPointersUp2 = ScrollableKt.awaitAllPointersUp(pointerEventHandlerCoroutine3, this);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
            if (awaitAllPointersUp2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
            if (JobKt.isActive(coroutineContext)) {
            }
        }
        if (pointerEventHandlerCoroutine3 == 0) {
            ResultKt.throwOnFailure(obj);
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            if (JobKt.isActive(coroutineContext)) {
            }
        } else if (pointerEventHandlerCoroutine3 != 1) {
            if (pointerEventHandlerCoroutine3 == 2) {
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine4;
            } else {
                if (pointerEventHandlerCoroutine3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine5;
            }
            pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
            if (JobKt.isActive(coroutineContext)) {
                try {
                } catch (CancellationException e2) {
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine;
                    e = e2;
                    if (JobKt.isActive(coroutineContext)) {
                    }
                }
                ?? r1 = this.$block;
                this.L$0 = pointerEventHandlerCoroutine;
                this.label = 1;
                if (r1.invoke(pointerEventHandlerCoroutine, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine;
                this.L$0 = pointerEventHandlerCoroutine3;
                this.label = 2;
                awaitAllPointersUp = ScrollableKt.awaitAllPointersUp(pointerEventHandlerCoroutine3, this);
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                if (awaitAllPointersUp == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
                if (JobKt.isActive(coroutineContext)) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine6 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            ResultKt.throwOnFailure(obj);
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine6;
            this.L$0 = pointerEventHandlerCoroutine3;
            this.label = 2;
            awaitAllPointersUp = ScrollableKt.awaitAllPointersUp(pointerEventHandlerCoroutine3, this);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
            if (awaitAllPointersUp == coroutineSingletons) {
            }
            pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
            if (JobKt.isActive(coroutineContext)) {
            }
        }
    }
}
