package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class DragGestureDetectorKt$awaitLongPressOrCancellation$2 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Ref$ObjectRef $currentDown;
    public final /* synthetic */ Ref$ObjectRef $longPress;
    public int I$0;
    public /* synthetic */ Object L$0;
    public PointerEvent L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$awaitLongPressOrCancellation$2(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
        super(2, continuation);
        this.$currentDown = ref$ObjectRef;
        this.$longPress = ref$ObjectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(this.$currentDown, this.$longPress, continuation);
        dragGestureDetectorKt$awaitLongPressOrCancellation$2.L$0 = obj;
        return dragGestureDetectorKt$awaitLongPressOrCancellation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$awaitLongPressOrCancellation$2) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3 A[EDGE_INSN: B:68:0x00c3->B:13:0x00c3 BREAK  A[LOOP:0: B:7:0x00b0->B:10:0x00c0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b2  */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00a4 -> B:6:0x00a7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        int i;
        Object obj2;
        int size;
        int i2;
        int size2;
        int i3;
        Object awaitPointerEvent;
        Object obj3;
        Object obj4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.label;
        int i5 = 1;
        int i6 = 2;
        PointerEvent pointerEvent = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            i = 0;
            if (i != 0) {
            }
        } else if (i4 == 1) {
            i = this.I$0;
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
            PointerEvent pointerEvent2 = (PointerEvent) obj2;
            ?? r9 = pointerEvent2.changes;
            size = r9.size();
            i2 = 0;
            while (true) {
                if (i2 >= size) {
                }
                i2++;
            }
            ?? r92 = pointerEvent2.changes;
            size2 = r92.size();
            while (i3 < size2) {
            }
            PointerEventPass pointerEventPass = PointerEventPass.Final;
            this.L$0 = pointerEventHandlerCoroutine;
            this.L$1 = pointerEvent2;
            this.I$0 = i;
            this.label = i6;
            awaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass, this);
            if (awaitPointerEvent != coroutineSingletons) {
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            PointerEvent pointerEvent3 = this.L$1;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            ResultKt.throwOnFailure(obj);
            awaitPointerEvent = obj;
            ?? r5 = ((PointerEvent) awaitPointerEvent).changes;
            int size3 = r5.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size3) {
                    break;
                }
                if (((PointerInputChange) r5.get(i7)).isConsumed()) {
                    i = i5;
                    break;
                }
                i7++;
            }
            Ref$ObjectRef ref$ObjectRef = this.$currentDown;
            boolean m50isPointerUpDmW0f2w = DragGestureDetectorKt.m50isPointerUpDmW0f2w(pointerEvent3, ((PointerInputChange) ref$ObjectRef.element).id);
            Ref$ObjectRef ref$ObjectRef2 = this.$longPress;
            ?? r7 = pointerEvent3.changes;
            if (!m50isPointerUpDmW0f2w) {
                int size4 = r7.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = r7.get(i8);
                    if (((PointerInputChange) obj4).pressed) {
                        break;
                    }
                    i8++;
                }
                PointerInputChange pointerInputChange = (PointerInputChange) obj4;
                if (pointerInputChange != null) {
                    ref$ObjectRef.element = pointerInputChange;
                    ref$ObjectRef2.element = pointerInputChange;
                } else {
                    i = i5;
                    pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
                    pointerEvent = null;
                    if (i != 0) {
                        return Unit.INSTANCE;
                    }
                    PointerEventPass pointerEventPass2 = PointerEventPass.Main;
                    this.L$0 = pointerEventHandlerCoroutine;
                    this.L$1 = pointerEvent;
                    this.I$0 = i;
                    this.label = i5;
                    obj2 = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass2, this);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    PointerEvent pointerEvent22 = (PointerEvent) obj2;
                    ?? r93 = pointerEvent22.changes;
                    size = r93.size();
                    i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            i = i5;
                            break;
                        }
                        if (!PointerType.changedToUpIgnoreConsumed((PointerInputChange) r93.get(i2))) {
                            break;
                        }
                        i2++;
                    }
                    ?? r922 = pointerEvent22.changes;
                    size2 = r922.size();
                    for (i3 = 0; i3 < size2; i3++) {
                        PointerInputChange pointerInputChange2 = (PointerInputChange) r922.get(i3);
                        if (pointerInputChange2.isConsumed() || PointerType.m410isOutOfBoundsjwHxaWs(pointerInputChange2, SuspendingPointerInputModifierNodeImpl.this.boundsSize, pointerEventHandlerCoroutine.m411getExtendedTouchPaddingNHjbRc())) {
                            break;
                        }
                    }
                    PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                    this.L$0 = pointerEventHandlerCoroutine;
                    this.L$1 = pointerEvent22;
                    this.I$0 = i;
                    this.label = i6;
                    awaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass3, this);
                    if (awaitPointerEvent != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                    pointerEvent3 = pointerEvent22;
                    ?? r52 = ((PointerEvent) awaitPointerEvent).changes;
                    int size32 = r52.size();
                    int i72 = 0;
                    while (true) {
                        if (i72 >= size32) {
                        }
                        i72++;
                    }
                    Ref$ObjectRef ref$ObjectRef3 = this.$currentDown;
                    boolean m50isPointerUpDmW0f2w2 = DragGestureDetectorKt.m50isPointerUpDmW0f2w(pointerEvent3, ((PointerInputChange) ref$ObjectRef3.element).id);
                    Ref$ObjectRef ref$ObjectRef22 = this.$longPress;
                    ?? r72 = pointerEvent3.changes;
                    if (!m50isPointerUpDmW0f2w2) {
                        int size5 = r72.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size5) {
                                obj3 = null;
                                break;
                            }
                            obj3 = r72.get(i9);
                            if (PointerId.m405equalsimpl0(((PointerInputChange) obj3).id, ((PointerInputChange) ref$ObjectRef3.element).id)) {
                                break;
                            }
                            i9++;
                        }
                        ref$ObjectRef22.element = obj3;
                    }
                }
            }
            pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
            i5 = 1;
            i6 = 2;
            pointerEvent = null;
            if (i != 0) {
            }
        }
    }
}
