package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$LongRef;
import okhttp3.internal.http1.HeadersReader;

/* loaded from: classes.dex */
public final class DragGestureDetectorKt$detectDragGestures$9 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Function2 $onDrag;
    public final /* synthetic */ Function0 $onDragCancel;
    public final /* synthetic */ Lambda $onDragEnd;
    public final /* synthetic */ Lambda $onDragStart;
    public final /* synthetic */ Orientation $orientationLock;
    public final /* synthetic */ Ref$LongRef $overSlop;
    public final /* synthetic */ Lambda $shouldAwaitTouchSlop;
    public float F$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Ref$LongRef L$4;
    public HeadersReader L$5;
    public PointerInputChange L$6;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DragGestureDetectorKt$detectDragGestures$9(Function0 function0, Ref$LongRef ref$LongRef, Orientation orientation, Function3 function3, Function2 function2, Function0 function02, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$shouldAwaitTouchSlop = (Lambda) function0;
        this.$overSlop = ref$LongRef;
        this.$orientationLock = orientation;
        this.$onDragStart = (Lambda) function3;
        this.$onDrag = function2;
        this.$onDragCancel = function02;
        this.$onDragEnd = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Function0 function0 = this.$onDragCancel;
        ?? r7 = this.$onDragEnd;
        DragGestureDetectorKt$detectDragGestures$9 dragGestureDetectorKt$detectDragGestures$9 = new DragGestureDetectorKt$detectDragGestures$9(this.$shouldAwaitTouchSlop, this.$overSlop, this.$orientationLock, this.$onDragStart, this.$onDrag, function0, r7, continuation);
        dragGestureDetectorKt$detectDragGestures$9.L$0 = obj;
        return dragGestureDetectorKt$detectDragGestures$9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectDragGestures$9) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x03cd, code lost:
    
        if ((r1 != null ? r1 == androidx.compose.foundation.gestures.Orientation.Vertical ? androidx.compose.ui.geometry.Offset.m282getYimpl(r7) : androidx.compose.ui.geometry.Offset.m281getXimpl(r7) : androidx.compose.ui.geometry.Offset.m280getDistanceimpl(r7)) == 0.0f) goto L155;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x034d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0159 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b0  */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v56, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x02c7 -> B:61:0x02ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x034b -> B:9:0x034e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0109 -> B:64:0x02d3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        Object awaitFirstDown;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        PointerInputChange pointerInputChange;
        boolean booleanValue;
        Object awaitFirstDown2;
        PointerInputChange pointerInputChange2;
        Ref$LongRef ref$LongRef;
        PointerEventPass pointerEventPass;
        Orientation orientation;
        DragGestureDetectorKt$detectDragGestures$9 dragGestureDetectorKt$detectDragGestures$9;
        CoroutineSingletons coroutineSingletons;
        Function2 function2;
        long j;
        PointerInputChange pointerInputChange3;
        Ref$LongRef ref$LongRef2;
        HeadersReader headersReader;
        PointerInputChange pointerInputChange4;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Ref$LongRef ref$LongRef3;
        Object obj2;
        float f;
        int size;
        int i;
        Object obj3;
        PointerInputChange pointerInputChange5;
        float abs;
        Offset offset;
        long Offset;
        Object obj4;
        long j2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5;
        Ref$LongRef ref$LongRef4;
        Orientation orientation2;
        PointerInputChange pointerInputChange6;
        PointerEventPass pointerEventPass2;
        Object awaitPointerEvent;
        int size2;
        int i2;
        CoroutineSingletons coroutineSingletons2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine6;
        Object obj5;
        PointerInputChange pointerInputChange7;
        Object obj6;
        DragGestureDetectorKt$detectDragGestures$9 dragGestureDetectorKt$detectDragGestures$92 = this;
        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dragGestureDetectorKt$detectDragGestures$92.label;
        Ref$LongRef ref$LongRef5 = dragGestureDetectorKt$detectDragGestures$92.$overSlop;
        PointerEventPass pointerEventPass3 = PointerEventPass.Main;
        int i4 = 2;
        Orientation orientation3 = dragGestureDetectorKt$detectDragGestures$92.$orientationLock;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$0;
            PointerEventPass pointerEventPass4 = PointerEventPass.Initial;
            dragGestureDetectorKt$detectDragGestures$92.L$0 = pointerEventHandlerCoroutine;
            dragGestureDetectorKt$detectDragGestures$92.label = 1;
            awaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, false, pointerEventPass4, dragGestureDetectorKt$detectDragGestures$92);
            if (awaitFirstDown == coroutineSingletons3) {
                return coroutineSingletons3;
            }
        } else if (i3 == 1) {
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$0;
            ResultKt.throwOnFailure(obj);
            awaitFirstDown = obj;
        } else if (i3 == 2) {
            booleanValue = dragGestureDetectorKt$detectDragGestures$92.Z$0;
            pointerInputChange = (PointerInputChange) dragGestureDetectorKt$detectDragGestures$92.L$1;
            pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$0;
            ResultKt.throwOnFailure(obj);
            awaitFirstDown2 = obj;
            pointerInputChange2 = (PointerInputChange) awaitFirstDown2;
            ref$LongRef5.element = 0L;
            if (!booleanValue) {
                ref$LongRef = ref$LongRef5;
                pointerEventPass = pointerEventPass3;
                orientation = orientation3;
                dragGestureDetectorKt$detectDragGestures$9 = dragGestureDetectorKt$detectDragGestures$92;
                coroutineSingletons = coroutineSingletons3;
                if (pointerInputChange != null) {
                }
                return Unit.INSTANCE;
            }
            j2 = pointerInputChange2.id;
            if (!DragGestureDetectorKt.m50isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j2)) {
            }
        } else {
            if (i3 == 3) {
                f = dragGestureDetectorKt$detectDragGestures$92.F$0;
                HeadersReader headersReader2 = dragGestureDetectorKt$detectDragGestures$92.L$5;
                Ref$LongRef ref$LongRef6 = dragGestureDetectorKt$detectDragGestures$92.L$4;
                Ref$LongRef ref$LongRef7 = (Ref$LongRef) dragGestureDetectorKt$detectDragGestures$92.L$3;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine7 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$2;
                PointerInputChange pointerInputChange8 = (PointerInputChange) dragGestureDetectorKt$detectDragGestures$92.L$1;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine8 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
                headersReader = headersReader2;
                ref$LongRef3 = ref$LongRef6;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine7;
                pointerInputChange4 = pointerInputChange8;
                ref$LongRef2 = ref$LongRef7;
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine8;
                PointerEvent pointerEvent = (PointerEvent) obj2;
                ?? r15 = pointerEvent.changes;
                size = r15.size();
                i = 0;
                while (true) {
                    if (i < size) {
                    }
                    i++;
                    coroutineSingletons3 = coroutineSingletons;
                    orientation3 = orientation;
                    ref$LongRef5 = ref$LongRef;
                    pointerEventPass3 = pointerEventPass;
                }
                pointerInputChange5 = (PointerInputChange) obj3;
                if (pointerInputChange5 != null) {
                }
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                pointerInputChange2 = pointerInputChange4;
                pointerInputChange = null;
                dragGestureDetectorKt$detectDragGestures$9 = this;
                if (pointerInputChange != null) {
                }
                if (pointerInputChange != null) {
                }
                return Unit.INSTANCE;
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$LongRef4 = dragGestureDetectorKt$detectDragGestures$92.L$4;
                pointerEventHandlerCoroutine5 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$3;
                Orientation orientation4 = (Orientation) dragGestureDetectorKt$detectDragGestures$92.L$2;
                Function2 function22 = (Function2) dragGestureDetectorKt$detectDragGestures$92.L$1;
                pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$0;
                ResultKt.throwOnFailure(obj);
                awaitPointerEvent = obj;
                pointerEventPass2 = pointerEventPass3;
                pointerInputChange6 = null;
                dragGestureDetectorKt$detectDragGestures$9 = dragGestureDetectorKt$detectDragGestures$92;
                function2 = function22;
                coroutineSingletons = coroutineSingletons3;
                orientation2 = orientation4;
                PointerEvent pointerEvent2 = (PointerEvent) awaitPointerEvent;
                ?? r10 = pointerEvent2.changes;
                size2 = r10.size();
                i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        pointerEventPass = pointerEventPass2;
                        coroutineSingletons2 = coroutineSingletons;
                        pointerEventHandlerCoroutine6 = pointerEventHandlerCoroutine4;
                        obj5 = pointerInputChange6;
                        break;
                    }
                    obj5 = r10.get(i2);
                    pointerEventPass = pointerEventPass2;
                    coroutineSingletons2 = coroutineSingletons;
                    pointerEventHandlerCoroutine6 = pointerEventHandlerCoroutine4;
                    if (PointerId.m405equalsimpl0(((PointerInputChange) obj5).id, ref$LongRef4.element)) {
                        break;
                    }
                    i2++;
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine6;
                    coroutineSingletons = coroutineSingletons2;
                    pointerEventPass2 = pointerEventPass;
                }
                pointerInputChange7 = (PointerInputChange) obj5;
                if (pointerInputChange7 == null) {
                    if (PointerType.changedToUpIgnoreConsumed(pointerInputChange7)) {
                        ?? r6 = pointerEvent2.changes;
                        int size3 = r6.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                obj6 = pointerInputChange6;
                                break;
                            }
                            obj6 = r6.get(i5);
                            if (((PointerInputChange) obj6).pressed) {
                                break;
                            }
                            i5++;
                        }
                        PointerInputChange pointerInputChange9 = (PointerInputChange) obj6;
                        if (pointerInputChange9 != null) {
                            ref$LongRef4.element = pointerInputChange9.id;
                        }
                    } else {
                        long positionChangeInternal = PointerType.positionChangeInternal(pointerInputChange7, true);
                    }
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine6;
                    coroutineSingletons = coroutineSingletons2;
                    dragGestureDetectorKt$detectDragGestures$9.L$0 = pointerEventHandlerCoroutine4;
                    dragGestureDetectorKt$detectDragGestures$9.L$1 = function2;
                    dragGestureDetectorKt$detectDragGestures$9.L$2 = orientation2;
                    dragGestureDetectorKt$detectDragGestures$9.L$3 = pointerEventHandlerCoroutine5;
                    dragGestureDetectorKt$detectDragGestures$9.L$4 = ref$LongRef4;
                    pointerInputChange6 = null;
                    dragGestureDetectorKt$detectDragGestures$9.L$5 = null;
                    dragGestureDetectorKt$detectDragGestures$9.L$6 = null;
                    dragGestureDetectorKt$detectDragGestures$9.label = 5;
                    pointerEventPass2 = pointerEventPass;
                    awaitPointerEvent = pointerEventHandlerCoroutine5.awaitPointerEvent(pointerEventPass2, dragGestureDetectorKt$detectDragGestures$9);
                    if (awaitPointerEvent == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    PointerEvent pointerEvent22 = (PointerEvent) awaitPointerEvent;
                    ?? r102 = pointerEvent22.changes;
                    size2 = r102.size();
                    i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                        }
                        i2++;
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine6;
                        coroutineSingletons = coroutineSingletons2;
                        pointerEventPass2 = pointerEventPass;
                    }
                    pointerInputChange7 = (PointerInputChange) obj5;
                    if (pointerInputChange7 == null) {
                        pointerInputChange7 = pointerInputChange6;
                    }
                }
                if (pointerInputChange7 == null || pointerInputChange7.isConsumed()) {
                    pointerInputChange3 = pointerInputChange6;
                } else if (PointerType.changedToUpIgnoreConsumed(pointerInputChange7)) {
                    function2.invoke(pointerInputChange7, new Offset(PointerType.positionChangeInternal(pointerInputChange7, false)));
                    pointerInputChange7.consume();
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine6;
                    orientation = orientation2;
                    j = pointerInputChange7.id;
                    coroutineSingletons = coroutineSingletons2;
                    Ref$LongRef ref$LongRef8 = new Ref$LongRef();
                    ref$LongRef8.element = j;
                    ref$LongRef4 = ref$LongRef8;
                    pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine2;
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine5;
                    orientation2 = orientation;
                    dragGestureDetectorKt$detectDragGestures$9.L$0 = pointerEventHandlerCoroutine4;
                    dragGestureDetectorKt$detectDragGestures$9.L$1 = function2;
                    dragGestureDetectorKt$detectDragGestures$9.L$2 = orientation2;
                    dragGestureDetectorKt$detectDragGestures$9.L$3 = pointerEventHandlerCoroutine5;
                    dragGestureDetectorKt$detectDragGestures$9.L$4 = ref$LongRef4;
                    pointerInputChange6 = null;
                    dragGestureDetectorKt$detectDragGestures$9.L$5 = null;
                    dragGestureDetectorKt$detectDragGestures$9.L$6 = null;
                    dragGestureDetectorKt$detectDragGestures$9.label = 5;
                    pointerEventPass2 = pointerEventPass;
                    awaitPointerEvent = pointerEventHandlerCoroutine5.awaitPointerEvent(pointerEventPass2, dragGestureDetectorKt$detectDragGestures$9);
                    if (awaitPointerEvent == coroutineSingletons) {
                    }
                    PointerEvent pointerEvent222 = (PointerEvent) awaitPointerEvent;
                    ?? r1022 = pointerEvent222.changes;
                    size2 = r1022.size();
                    i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                        }
                        i2++;
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine6;
                        coroutineSingletons = coroutineSingletons2;
                        pointerEventPass2 = pointerEventPass;
                    }
                    pointerInputChange7 = (PointerInputChange) obj5;
                    if (pointerInputChange7 == null) {
                    }
                    if (pointerInputChange7 == null) {
                        if (PointerType.changedToUpIgnoreConsumed(pointerInputChange7)) {
                        }
                    }
                    pointerInputChange3 = pointerInputChange6;
                } else {
                    pointerInputChange3 = pointerInputChange7;
                }
                if (pointerInputChange3 == null) {
                    dragGestureDetectorKt$detectDragGestures$9.$onDragCancel.invoke();
                } else {
                    dragGestureDetectorKt$detectDragGestures$9.$onDragEnd.invoke(pointerInputChange3);
                }
                return Unit.INSTANCE;
            }
            f = dragGestureDetectorKt$detectDragGestures$92.F$0;
            pointerInputChange5 = dragGestureDetectorKt$detectDragGestures$92.L$6;
            HeadersReader headersReader3 = dragGestureDetectorKt$detectDragGestures$92.L$5;
            Ref$LongRef ref$LongRef9 = dragGestureDetectorKt$detectDragGestures$92.L$4;
            Ref$LongRef ref$LongRef10 = (Ref$LongRef) dragGestureDetectorKt$detectDragGestures$92.L$3;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine9 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$2;
            PointerInputChange pointerInputChange10 = (PointerInputChange) dragGestureDetectorKt$detectDragGestures$92.L$1;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine10 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) dragGestureDetectorKt$detectDragGestures$92.L$0;
            ResultKt.throwOnFailure(obj);
            ref$LongRef = ref$LongRef5;
            pointerEventPass = pointerEventPass3;
            orientation = orientation3;
            dragGestureDetectorKt$detectDragGestures$9 = dragGestureDetectorKt$detectDragGestures$92;
            coroutineSingletons = coroutineSingletons3;
            pointerInputChange4 = pointerInputChange10;
            ref$LongRef3 = ref$LongRef9;
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine10;
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine9;
            ref$LongRef2 = ref$LongRef10;
            headersReader = headersReader3;
            if (!pointerInputChange5.isConsumed()) {
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                pointerInputChange2 = pointerInputChange4;
                pointerInputChange = null;
                if (pointerInputChange != null && !pointerInputChange.isConsumed()) {
                    dragGestureDetectorKt$detectDragGestures$92 = dragGestureDetectorKt$detectDragGestures$9;
                    coroutineSingletons3 = coroutineSingletons;
                    orientation3 = orientation;
                    ref$LongRef5 = ref$LongRef;
                    pointerEventPass3 = pointerEventPass;
                    i4 = 2;
                    j2 = pointerInputChange2.id;
                    if (!DragGestureDetectorKt.m50isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j2)) {
                        ref$LongRef = ref$LongRef5;
                        pointerEventPass = pointerEventPass3;
                        orientation = orientation3;
                        pointerInputChange = null;
                        dragGestureDetectorKt$detectDragGestures$9 = dragGestureDetectorKt$detectDragGestures$92;
                        coroutineSingletons = coroutineSingletons3;
                        if (pointerInputChange != null) {
                            dragGestureDetectorKt$detectDragGestures$92 = dragGestureDetectorKt$detectDragGestures$9;
                            coroutineSingletons3 = coroutineSingletons;
                            orientation3 = orientation;
                            ref$LongRef5 = ref$LongRef;
                            pointerEventPass3 = pointerEventPass;
                            i4 = 2;
                            j2 = pointerInputChange2.id;
                            if (!DragGestureDetectorKt.m50isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j2)) {
                                ViewConfiguration viewConfiguration = pointerEventHandlerCoroutine2.getViewConfiguration();
                                f = PointerType.m408equalsimpl0$1(pointerInputChange2.type, i4) ? viewConfiguration.getTouchSlop() * DragGestureDetectorKt.mouseToTouchSlopRatio : viewConfiguration.getTouchSlop();
                                ref$LongRef3 = new Ref$LongRef();
                                ref$LongRef3.element = j2;
                                ref$LongRef2 = ref$LongRef5;
                                headersReader = new HeadersReader(orientation3);
                                pointerInputChange4 = pointerInputChange2;
                                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                                dragGestureDetectorKt$detectDragGestures$92.L$0 = pointerEventHandlerCoroutine3;
                                dragGestureDetectorKt$detectDragGestures$92.L$1 = pointerInputChange4;
                                dragGestureDetectorKt$detectDragGestures$92.L$2 = pointerEventHandlerCoroutine2;
                                dragGestureDetectorKt$detectDragGestures$92.L$3 = ref$LongRef2;
                                dragGestureDetectorKt$detectDragGestures$92.L$4 = ref$LongRef3;
                                dragGestureDetectorKt$detectDragGestures$92.L$5 = headersReader;
                                dragGestureDetectorKt$detectDragGestures$92.L$6 = null;
                                dragGestureDetectorKt$detectDragGestures$92.F$0 = f;
                                dragGestureDetectorKt$detectDragGestures$92.label = 3;
                                obj2 = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$detectDragGestures$92);
                                if (obj2 == coroutineSingletons3) {
                                    return coroutineSingletons3;
                                }
                                PointerEvent pointerEvent3 = (PointerEvent) obj2;
                                ?? r152 = pointerEvent3.changes;
                                size = r152.size();
                                i = 0;
                                while (true) {
                                    if (i < size) {
                                        ref$LongRef = ref$LongRef5;
                                        pointerEventPass = pointerEventPass3;
                                        orientation = orientation3;
                                        coroutineSingletons = coroutineSingletons3;
                                        obj3 = null;
                                        break;
                                    }
                                    Object obj7 = r152.get(i);
                                    orientation = orientation3;
                                    ref$LongRef = ref$LongRef5;
                                    pointerEventPass = pointerEventPass3;
                                    coroutineSingletons = coroutineSingletons3;
                                    if (PointerId.m405equalsimpl0(((PointerInputChange) obj7).id, ref$LongRef3.element)) {
                                        obj3 = obj7;
                                        break;
                                    }
                                    i++;
                                    coroutineSingletons3 = coroutineSingletons;
                                    orientation3 = orientation;
                                    ref$LongRef5 = ref$LongRef;
                                    pointerEventPass3 = pointerEventPass;
                                }
                                pointerInputChange5 = (PointerInputChange) obj3;
                                if (pointerInputChange5 != null && !pointerInputChange5.isConsumed()) {
                                    if (PointerType.changedToUpIgnoreConsumed(pointerInputChange5)) {
                                        headersReader.getClass();
                                        long m285plusMKHz9U = Offset.m285plusMKHz9U(headersReader.headerLimit, Offset.m284minusMKHz9U(pointerInputChange5.position, pointerInputChange5.previousPosition));
                                        headersReader.headerLimit = m285plusMKHz9U;
                                        Orientation orientation5 = Orientation.Horizontal;
                                        Orientation orientation6 = (Orientation) headersReader.source;
                                        if (orientation6 != null) {
                                            abs = Math.abs(orientation6 == orientation5 ? Offset.m281getXimpl(m285plusMKHz9U) : Offset.m282getYimpl(m285plusMKHz9U));
                                        } else {
                                            abs = Offset.m280getDistanceimpl(m285plusMKHz9U);
                                        }
                                        if (abs < f) {
                                            offset = null;
                                        } else {
                                            if (orientation6 == null) {
                                                float m280getDistanceimpl = Offset.m280getDistanceimpl(headersReader.headerLimit);
                                                Offset = Offset.m284minusMKHz9U(headersReader.headerLimit, Offset.m286timestuRUvjQ(f, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r0 & 4294967295L)) / m280getDistanceimpl) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r0 >> 32)) / m280getDistanceimpl) << 32)));
                                            } else {
                                                long j3 = headersReader.headerLimit;
                                                float m281getXimpl = orientation6 == orientation5 ? Offset.m281getXimpl(j3) : Offset.m282getYimpl(j3);
                                                long j4 = headersReader.headerLimit;
                                                float signum = m281getXimpl - (Math.signum(orientation6 == orientation5 ? Offset.m281getXimpl(j4) : Offset.m282getYimpl(j4)) * f);
                                                long j5 = headersReader.headerLimit;
                                                float m282getYimpl = orientation6 == orientation5 ? Offset.m282getYimpl(j5) : Offset.m281getXimpl(j5);
                                                Offset = orientation6 == orientation5 ? TsUtil.Offset(signum, m282getYimpl) : TsUtil.Offset(m282getYimpl, signum);
                                            }
                                            offset = new Offset(Offset);
                                        }
                                        if (offset != null) {
                                            pointerInputChange5.consume();
                                            ref$LongRef2.element = offset.packedValue;
                                            if (pointerInputChange5.isConsumed()) {
                                                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                                pointerInputChange2 = pointerInputChange4;
                                                pointerInputChange = pointerInputChange5;
                                                dragGestureDetectorKt$detectDragGestures$9 = this;
                                                if (pointerInputChange != null) {
                                                }
                                            } else {
                                                headersReader.headerLimit = 0L;
                                            }
                                        } else {
                                            PointerEventPass pointerEventPass5 = PointerEventPass.Final;
                                            dragGestureDetectorKt$detectDragGestures$9 = this;
                                            dragGestureDetectorKt$detectDragGestures$9.L$0 = pointerEventHandlerCoroutine3;
                                            dragGestureDetectorKt$detectDragGestures$9.L$1 = pointerInputChange4;
                                            dragGestureDetectorKt$detectDragGestures$9.L$2 = pointerEventHandlerCoroutine2;
                                            dragGestureDetectorKt$detectDragGestures$9.L$3 = ref$LongRef2;
                                            dragGestureDetectorKt$detectDragGestures$9.L$4 = ref$LongRef3;
                                            dragGestureDetectorKt$detectDragGestures$9.L$5 = headersReader;
                                            dragGestureDetectorKt$detectDragGestures$9.L$6 = pointerInputChange5;
                                            dragGestureDetectorKt$detectDragGestures$9.F$0 = f;
                                            dragGestureDetectorKt$detectDragGestures$9.label = 4;
                                            if (pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass5, dragGestureDetectorKt$detectDragGestures$9) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            if (!pointerInputChange5.isConsumed()) {
                                                dragGestureDetectorKt$detectDragGestures$92 = dragGestureDetectorKt$detectDragGestures$9;
                                                coroutineSingletons3 = coroutineSingletons;
                                                orientation3 = orientation;
                                                ref$LongRef5 = ref$LongRef;
                                                pointerEventPass3 = pointerEventPass;
                                                dragGestureDetectorKt$detectDragGestures$92.L$0 = pointerEventHandlerCoroutine3;
                                                dragGestureDetectorKt$detectDragGestures$92.L$1 = pointerInputChange4;
                                                dragGestureDetectorKt$detectDragGestures$92.L$2 = pointerEventHandlerCoroutine2;
                                                dragGestureDetectorKt$detectDragGestures$92.L$3 = ref$LongRef2;
                                                dragGestureDetectorKt$detectDragGestures$92.L$4 = ref$LongRef3;
                                                dragGestureDetectorKt$detectDragGestures$92.L$5 = headersReader;
                                                dragGestureDetectorKt$detectDragGestures$92.L$6 = null;
                                                dragGestureDetectorKt$detectDragGestures$92.F$0 = f;
                                                dragGestureDetectorKt$detectDragGestures$92.label = 3;
                                                obj2 = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$detectDragGestures$92);
                                                if (obj2 == coroutineSingletons3) {
                                                }
                                                PointerEvent pointerEvent32 = (PointerEvent) obj2;
                                                ?? r1522 = pointerEvent32.changes;
                                                size = r1522.size();
                                                i = 0;
                                                while (true) {
                                                    if (i < size) {
                                                    }
                                                    i++;
                                                    coroutineSingletons3 = coroutineSingletons;
                                                    orientation3 = orientation;
                                                    ref$LongRef5 = ref$LongRef;
                                                    pointerEventPass3 = pointerEventPass;
                                                }
                                                pointerInputChange5 = (PointerInputChange) obj3;
                                                if (pointerInputChange5 != null) {
                                                    if (PointerType.changedToUpIgnoreConsumed(pointerInputChange5)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ?? r0 = pointerEvent32.changes;
                                        int size4 = r0.size();
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= size4) {
                                                obj4 = null;
                                                break;
                                            }
                                            obj4 = r0.get(i6);
                                            if (((PointerInputChange) obj4).pressed) {
                                                break;
                                            }
                                            i6++;
                                        }
                                        PointerInputChange pointerInputChange11 = (PointerInputChange) obj4;
                                        if (pointerInputChange11 != null) {
                                            ref$LongRef3.element = pointerInputChange11.id;
                                        }
                                    }
                                    dragGestureDetectorKt$detectDragGestures$92 = this;
                                    coroutineSingletons3 = coroutineSingletons;
                                    orientation3 = orientation;
                                    ref$LongRef5 = ref$LongRef;
                                    pointerEventPass3 = pointerEventPass;
                                    dragGestureDetectorKt$detectDragGestures$92.L$0 = pointerEventHandlerCoroutine3;
                                    dragGestureDetectorKt$detectDragGestures$92.L$1 = pointerInputChange4;
                                    dragGestureDetectorKt$detectDragGestures$92.L$2 = pointerEventHandlerCoroutine2;
                                    dragGestureDetectorKt$detectDragGestures$92.L$3 = ref$LongRef2;
                                    dragGestureDetectorKt$detectDragGestures$92.L$4 = ref$LongRef3;
                                    dragGestureDetectorKt$detectDragGestures$92.L$5 = headersReader;
                                    dragGestureDetectorKt$detectDragGestures$92.L$6 = null;
                                    dragGestureDetectorKt$detectDragGestures$92.F$0 = f;
                                    dragGestureDetectorKt$detectDragGestures$92.label = 3;
                                    obj2 = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$detectDragGestures$92);
                                    if (obj2 == coroutineSingletons3) {
                                    }
                                    PointerEvent pointerEvent322 = (PointerEvent) obj2;
                                    ?? r15222 = pointerEvent322.changes;
                                    size = r15222.size();
                                    i = 0;
                                    while (true) {
                                        if (i < size) {
                                        }
                                        i++;
                                        coroutineSingletons3 = coroutineSingletons;
                                        orientation3 = orientation;
                                        ref$LongRef5 = ref$LongRef;
                                        pointerEventPass3 = pointerEventPass;
                                    }
                                    pointerInputChange5 = (PointerInputChange) obj3;
                                    if (pointerInputChange5 != null) {
                                    }
                                }
                                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                pointerInputChange2 = pointerInputChange4;
                                pointerInputChange = null;
                                dragGestureDetectorKt$detectDragGestures$9 = this;
                                if (pointerInputChange != null) {
                                }
                            }
                        }
                    }
                }
                if (pointerInputChange != null) {
                    Ref$LongRef ref$LongRef11 = ref$LongRef;
                    dragGestureDetectorKt$detectDragGestures$9.$onDragStart.invoke(pointerInputChange2, pointerInputChange, new Offset(ref$LongRef11.element));
                    Offset offset2 = new Offset(ref$LongRef11.element);
                    function2 = dragGestureDetectorKt$detectDragGestures$9.$onDrag;
                    function2.invoke(pointerInputChange, offset2);
                    PointerEvent pointerEvent4 = SuspendingPointerInputModifierNodeImpl.this.currentEvent;
                    j = pointerInputChange.id;
                    if (DragGestureDetectorKt.m50isPointerUpDmW0f2w(pointerEvent4, j)) {
                        pointerInputChange3 = null;
                        if (pointerInputChange3 == null) {
                        }
                    }
                    Ref$LongRef ref$LongRef82 = new Ref$LongRef();
                    ref$LongRef82.element = j;
                    ref$LongRef4 = ref$LongRef82;
                    pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine2;
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine5;
                    orientation2 = orientation;
                    dragGestureDetectorKt$detectDragGestures$9.L$0 = pointerEventHandlerCoroutine4;
                    dragGestureDetectorKt$detectDragGestures$9.L$1 = function2;
                    dragGestureDetectorKt$detectDragGestures$9.L$2 = orientation2;
                    dragGestureDetectorKt$detectDragGestures$9.L$3 = pointerEventHandlerCoroutine5;
                    dragGestureDetectorKt$detectDragGestures$9.L$4 = ref$LongRef4;
                    pointerInputChange6 = null;
                    dragGestureDetectorKt$detectDragGestures$9.L$5 = null;
                    dragGestureDetectorKt$detectDragGestures$9.L$6 = null;
                    dragGestureDetectorKt$detectDragGestures$9.label = 5;
                    pointerEventPass2 = pointerEventPass;
                    awaitPointerEvent = pointerEventHandlerCoroutine5.awaitPointerEvent(pointerEventPass2, dragGestureDetectorKt$detectDragGestures$9);
                    if (awaitPointerEvent == coroutineSingletons) {
                    }
                    PointerEvent pointerEvent2222 = (PointerEvent) awaitPointerEvent;
                    ?? r10222 = pointerEvent2222.changes;
                    size2 = r10222.size();
                    i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                        }
                        i2++;
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine6;
                        coroutineSingletons = coroutineSingletons2;
                        pointerEventPass2 = pointerEventPass;
                    }
                    pointerInputChange7 = (PointerInputChange) obj5;
                    if (pointerInputChange7 == null) {
                    }
                    if (pointerInputChange7 == null) {
                    }
                    pointerInputChange3 = pointerInputChange6;
                    if (pointerInputChange3 == null) {
                    }
                }
                return Unit.INSTANCE;
            }
        }
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
        pointerInputChange = (PointerInputChange) awaitFirstDown;
        booleanValue = ((Boolean) dragGestureDetectorKt$detectDragGestures$92.$shouldAwaitTouchSlop.invoke()).booleanValue();
        if (!booleanValue) {
            pointerInputChange.consume();
        }
        dragGestureDetectorKt$detectDragGestures$92.L$0 = pointerEventHandlerCoroutine2;
        dragGestureDetectorKt$detectDragGestures$92.L$1 = pointerInputChange;
        dragGestureDetectorKt$detectDragGestures$92.Z$0 = booleanValue;
        dragGestureDetectorKt$detectDragGestures$92.label = 2;
        awaitFirstDown2 = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine2, (r3 & 1) != 0, PointerEventPass.Main, dragGestureDetectorKt$detectDragGestures$92);
        if (awaitFirstDown2 == coroutineSingletons3) {
            return coroutineSingletons3;
        }
        pointerInputChange2 = (PointerInputChange) awaitFirstDown2;
        ref$LongRef5.element = 0L;
        if (!booleanValue) {
        }
        j2 = pointerInputChange2.id;
        if (!DragGestureDetectorKt.m50isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j2)) {
        }
    }
}
