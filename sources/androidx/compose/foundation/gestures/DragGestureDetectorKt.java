package androidx.compose.foundation.gestures;

import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$4;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public abstract class DragGestureDetectorKt {
    public static final float mouseToTouchSlopRatio = ((float) 0.125d) / 18;

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00be, code lost:
    
        if (androidx.compose.ui.geometry.Offset.m279equalsimpl0(androidx.compose.ui.input.pointer.PointerType.positionChangeInternal(r11, true), 0) == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x005f -> B:10:0x0064). Please report as a decompilation issue!!! */
    /* renamed from: awaitDragOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m47awaitDragOrCancellationrnUCldI(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, ContinuationImpl continuationImpl) {
        DragGestureDetectorKt$awaitDragOrCancellation$1 dragGestureDetectorKt$awaitDragOrCancellation$1;
        int i;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        Ref$LongRef ref$LongRef;
        Object awaitPointerEvent;
        Object obj;
        Object obj2;
        if (continuationImpl instanceof DragGestureDetectorKt$awaitDragOrCancellation$1) {
            dragGestureDetectorKt$awaitDragOrCancellation$1 = (DragGestureDetectorKt$awaitDragOrCancellation$1) continuationImpl;
            int i2 = dragGestureDetectorKt$awaitDragOrCancellation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitDragOrCancellation$1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = dragGestureDetectorKt$awaitDragOrCancellation$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = dragGestureDetectorKt$awaitDragOrCancellation$1.label;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$LongRef = dragGestureDetectorKt$awaitDragOrCancellation$1.L$1;
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3 = dragGestureDetectorKt$awaitDragOrCancellation$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    PointerEvent pointerEvent = (PointerEvent) obj3;
                    ?? r5 = pointerEvent.changes;
                    int size = r5.size();
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            obj = null;
                            break;
                        }
                        obj = r5.get(i4);
                        if (PointerId.m405equalsimpl0(((PointerInputChange) obj).id, ref$LongRef.element)) {
                            break;
                        }
                        i4++;
                    }
                    PointerInputChange pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange == null) {
                        if (PointerType.changedToUpIgnoreConsumed(pointerInputChange)) {
                            ?? r2 = pointerEvent.changes;
                            int size2 = r2.size();
                            while (true) {
                                if (i3 >= size2) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = r2.get(i3);
                                if (((PointerInputChange) obj2).pressed) {
                                    break;
                                }
                                i3++;
                            }
                            PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                            if (pointerInputChange2 != null) {
                                ref$LongRef.element = pointerInputChange2.id;
                                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                            }
                        }
                        dragGestureDetectorKt$awaitDragOrCancellation$1.L$0 = pointerEventHandlerCoroutine2;
                        dragGestureDetectorKt$awaitDragOrCancellation$1.L$1 = ref$LongRef;
                        dragGestureDetectorKt$awaitDragOrCancellation$1.label = 1;
                        awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitDragOrCancellation$1);
                        if (awaitPointerEvent != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine2;
                        obj3 = awaitPointerEvent;
                        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                        PointerEvent pointerEvent2 = (PointerEvent) obj3;
                        ?? r52 = pointerEvent2.changes;
                        int size3 = r52.size();
                        int i32 = 0;
                        int i42 = 0;
                        while (true) {
                            if (i42 < size3) {
                            }
                            i42++;
                        }
                        PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
                        if (pointerInputChange3 == null) {
                            pointerInputChange3 = null;
                        }
                    }
                    if (pointerInputChange3 == null || pointerInputChange3.isConsumed()) {
                        return null;
                    }
                    return pointerInputChange3;
                }
                ResultKt.throwOnFailure(obj3);
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                if (m50isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                    return null;
                }
                Ref$LongRef ref$LongRef2 = new Ref$LongRef();
                ref$LongRef2.element = j;
                ref$LongRef = ref$LongRef2;
                dragGestureDetectorKt$awaitDragOrCancellation$1.L$0 = pointerEventHandlerCoroutine2;
                dragGestureDetectorKt$awaitDragOrCancellation$1.L$1 = ref$LongRef;
                dragGestureDetectorKt$awaitDragOrCancellation$1.label = 1;
                awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitDragOrCancellation$1);
                if (awaitPointerEvent != coroutineSingletons) {
                }
            }
        }
        dragGestureDetectorKt$awaitDragOrCancellation$1 = new DragGestureDetectorKt$awaitDragOrCancellation$1(continuationImpl);
        Object obj32 = dragGestureDetectorKt$awaitDragOrCancellation$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = dragGestureDetectorKt$awaitDragOrCancellation$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.List] */
    /* renamed from: awaitLongPressOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m48awaitLongPressOrCancellationrnUCldI(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, ContinuationImpl continuationImpl) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$1 dragGestureDetectorKt$awaitLongPressOrCancellation$1;
        int i;
        Object obj;
        PointerInputChange pointerInputChange;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof DragGestureDetectorKt$awaitLongPressOrCancellation$1) {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = (DragGestureDetectorKt$awaitLongPressOrCancellation$1) continuationImpl;
            int i2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.result;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    if (m50isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                        return null;
                    }
                    ?? r12 = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
                    int size = r12.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = r12.get(i3);
                        if (PointerId.m405equalsimpl0(((PointerInputChange) obj).id, j)) {
                            break;
                        }
                        i3++;
                    }
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange == null) {
                        return null;
                    }
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                    ref$ObjectRef3.element = pointerInputChange;
                    long longPressTimeoutMillis = pointerEventHandlerCoroutine.getViewConfiguration().getLongPressTimeoutMillis();
                    try {
                        Function2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(ref$ObjectRef3, ref$ObjectRef2, null);
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$0 = pointerInputChange;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$1 = ref$ObjectRef2;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.label = 1;
                        if (pointerEventHandlerCoroutine.withTimeout(longPressTimeoutMillis, dragGestureDetectorKt$awaitLongPressOrCancellation$2, dragGestureDetectorKt$awaitLongPressOrCancellation$1) == obj3) {
                            return obj3;
                        }
                        return null;
                    } catch (PointerEventTimeoutCancellationException unused) {
                        ref$ObjectRef = ref$ObjectRef2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$ObjectRef = dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$1;
                    pointerInputChange = dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        return null;
                    } catch (PointerEventTimeoutCancellationException unused2) {
                    }
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) ref$ObjectRef.element;
                return pointerInputChange2 != null ? pointerInputChange : pointerInputChange2;
            }
        }
        dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(continuationImpl);
        Object obj22 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.result;
        Object obj32 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
        if (i != 0) {
        }
        PointerInputChange pointerInputChange22 = (PointerInputChange) ref$ObjectRef.element;
        if (pointerInputChange22 != null) {
        }
    }

    public static final Object detectDragGestures(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, Function1 function1, Function0 function0, Function0 function02, Function2 function2, SuspendLambda suspendLambda) {
        Object awaitEachGesture = ScrollableKt.awaitEachGesture(suspendingPointerInputModifierNodeImpl, new DragGestureDetectorKt$detectDragGestures$9(DragGestureDetectorKt$detectDragGestures$7.INSTANCE, new Ref$LongRef(), null, new DragGestureDetectorKt$detectDragGestures$5(0, function1), function2, function02, new ModalBottomSheetKt$ModalBottomSheet$2$1$4(function0, 1), null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (awaitEachGesture != coroutineSingletons) {
            awaitEachGesture = unit;
        }
        return awaitEachGesture == coroutineSingletons ? awaitEachGesture : unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0042 -> B:10:0x0045). Please report as a decompilation issue!!! */
    /* renamed from: drag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m49dragjO51t88(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, Function1 function1, ContinuationImpl continuationImpl) {
        DragGestureDetectorKt$drag$1 dragGestureDetectorKt$drag$1;
        int i;
        PointerInputChange pointerInputChange;
        if (continuationImpl instanceof DragGestureDetectorKt$drag$1) {
            dragGestureDetectorKt$drag$1 = (DragGestureDetectorKt$drag$1) continuationImpl;
            int i2 = dragGestureDetectorKt$drag$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$drag$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dragGestureDetectorKt$drag$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = dragGestureDetectorKt$drag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    dragGestureDetectorKt$drag$1.L$0 = pointerEventHandlerCoroutine;
                    dragGestureDetectorKt$drag$1.L$1 = function1;
                    dragGestureDetectorKt$drag$1.label = 1;
                    obj = m47awaitDragOrCancellationrnUCldI(pointerEventHandlerCoroutine, j, dragGestureDetectorKt$drag$1);
                    if (obj == coroutineSingletons) {
                    }
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange == null) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Function1 function12 = dragGestureDetectorKt$drag$1.L$1;
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = dragGestureDetectorKt$drag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    function1 = function12;
                    pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange == null) {
                        if (PointerType.changedToUpIgnoreConsumed(pointerInputChange)) {
                            return Boolean.TRUE;
                        }
                        function1.invoke(pointerInputChange);
                        j = pointerInputChange.id;
                        dragGestureDetectorKt$drag$1.L$0 = pointerEventHandlerCoroutine;
                        dragGestureDetectorKt$drag$1.L$1 = function1;
                        dragGestureDetectorKt$drag$1.label = 1;
                        obj = m47awaitDragOrCancellationrnUCldI(pointerEventHandlerCoroutine, j, dragGestureDetectorKt$drag$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        pointerInputChange = (PointerInputChange) obj;
                        if (pointerInputChange == null) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        dragGestureDetectorKt$drag$1 = new DragGestureDetectorKt$drag$1(continuationImpl);
        Object obj2 = dragGestureDetectorKt$drag$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = dragGestureDetectorKt$drag$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    public static final boolean m50isPointerUpDmW0f2w(PointerEvent pointerEvent, long j) {
        Object obj;
        ?? r6 = pointerEvent.changes;
        int size = r6.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = r6.get(i);
            if (PointerId.m405equalsimpl0(((PointerInputChange) obj).id, j)) {
                break;
            }
            i++;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null && pointerInputChange.pressed) {
            z = true;
        }
        return true ^ z;
    }
}
