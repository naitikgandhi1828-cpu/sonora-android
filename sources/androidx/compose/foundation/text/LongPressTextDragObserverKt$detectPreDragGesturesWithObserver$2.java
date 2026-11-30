package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ TextDragObserver $observer;
    public /* synthetic */ Object L$0;
    public PointerInputChange L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2(TextDragObserver textDragObserver, Continuation continuation) {
        super(2, continuation);
        this.$observer = textDragObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 = new LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2(this.$observer, continuation);
        longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2.L$0 = obj;
        return longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005e  */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:6:0x0053). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        PointerInputChange pointerInputChange;
        int size;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        TextDragObserver textDragObserver = this.$observer;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            this.L$0 = pointerEventHandlerCoroutine;
            this.label = 1;
            obj = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, (r3 & 1) != 0, PointerEventPass.Main, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerInputChange = this.L$1;
                pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                ?? r13 = ((PointerEvent) obj).changes;
                size = r13.size();
                i = 0;
                while (i < size) {
                    PointerInputChange pointerInputChange2 = (PointerInputChange) r13.get(i);
                    if (PointerId.m405equalsimpl0(pointerInputChange2.id, pointerInputChange.id) && pointerInputChange2.pressed) {
                        this.L$0 = pointerEventHandlerCoroutine2;
                        this.L$1 = pointerInputChange;
                        this.label = 2;
                        obj = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ?? r132 = ((PointerEvent) obj).changes;
                        size = r132.size();
                        i = 0;
                        while (i < size) {
                        }
                    } else {
                        i++;
                    }
                }
                textDragObserver.onUp();
                return Unit.INSTANCE;
            }
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
        long j = pointerInputChange3.position;
        textDragObserver.mo139onDownk4lQ0M();
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
        pointerInputChange = pointerInputChange3;
        this.L$0 = pointerEventHandlerCoroutine2;
        this.L$1 = pointerInputChange;
        this.label = 2;
        obj = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, this);
        if (obj == coroutineSingletons) {
        }
        ?? r1322 = ((PointerEvent) obj).changes;
        size = r1322.size();
        i = 0;
        while (i < size) {
        }
        textDragObserver.onUp();
        return Unit.INSTANCE;
    }
}
