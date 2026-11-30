package androidx.compose.foundation.gestures;

import androidx.compose.material3.SliderKt$sliderTapModifier$1;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.sonora.player.audio.PlayerController$$ExternalSyntheticLambda0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public abstract class TapGestureDetectorKt {
    public static final DraggableKt$NoOpOnDragStarted$1 NoPressGesture = new DraggableKt$NoOpOnDragStarted$1(3, null, 2);

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[LOOP:0: B:11:0x004b->B:12:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$consumeUntilUp(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, BaseContinuationImpl baseContinuationImpl) {
        TapGestureDetectorKt$consumeUntilUp$1 tapGestureDetectorKt$consumeUntilUp$1;
        int i;
        int size;
        int i2;
        int i3;
        int size2;
        if (baseContinuationImpl instanceof TapGestureDetectorKt$consumeUntilUp$1) {
            tapGestureDetectorKt$consumeUntilUp$1 = (TapGestureDetectorKt$consumeUntilUp$1) baseContinuationImpl;
            int i4 = tapGestureDetectorKt$consumeUntilUp$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tapGestureDetectorKt$consumeUntilUp$1.label = i4 - Integer.MIN_VALUE;
                Object obj = tapGestureDetectorKt$consumeUntilUp$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = tapGestureDetectorKt$consumeUntilUp$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    tapGestureDetectorKt$consumeUntilUp$1.L$0 = pointerEventHandlerCoroutine;
                    tapGestureDetectorKt$consumeUntilUp$1.label = 1;
                    obj = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, tapGestureDetectorKt$consumeUntilUp$1);
                    if (obj == coroutineSingletons) {
                    }
                    PointerEvent pointerEvent = (PointerEvent) obj;
                    ?? r2 = pointerEvent.changes;
                    size = r2.size();
                    i2 = 0;
                    while (i3 < size) {
                    }
                    ?? r9 = pointerEvent.changes;
                    size2 = r9.size();
                    while (i2 < size2) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerEventHandlerCoroutine = tapGestureDetectorKt$consumeUntilUp$1.L$0;
                ResultKt.throwOnFailure(obj);
                PointerEvent pointerEvent2 = (PointerEvent) obj;
                ?? r22 = pointerEvent2.changes;
                size = r22.size();
                i2 = 0;
                for (i3 = 0; i3 < size; i3++) {
                    ((PointerInputChange) r22.get(i3)).consume();
                }
                ?? r92 = pointerEvent2.changes;
                size2 = r92.size();
                while (i2 < size2) {
                    if (((PointerInputChange) r92.get(i2)).pressed) {
                        tapGestureDetectorKt$consumeUntilUp$1.L$0 = pointerEventHandlerCoroutine;
                        tapGestureDetectorKt$consumeUntilUp$1.label = 1;
                        obj = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, tapGestureDetectorKt$consumeUntilUp$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        PointerEvent pointerEvent22 = (PointerEvent) obj;
                        ?? r222 = pointerEvent22.changes;
                        size = r222.size();
                        i2 = 0;
                        while (i3 < size) {
                        }
                        ?? r922 = pointerEvent22.changes;
                        size2 = r922.size();
                        while (i2 < size2) {
                        }
                    } else {
                        i2++;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        tapGestureDetectorKt$consumeUntilUp$1 = new TapGestureDetectorKt$consumeUntilUp$1(baseContinuationImpl);
        Object obj2 = tapGestureDetectorKt$consumeUntilUp$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = tapGestureDetectorKt$consumeUntilUp$1.label;
        if (i != 0) {
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0048 -> B:10:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object awaitFirstDown(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r10, boolean r11, androidx.compose.ui.input.pointer.PointerEventPass r12, kotlin.coroutines.Continuation r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.Z$0
            androidx.compose.ui.input.pointer.PointerEventPass r11 = r0.L$1
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r12 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            kotlin.ResultKt.throwOnFailure(r13)
        L3c:
            r0.L$0 = r10
            r0.L$1 = r12
            r0.Z$0 = r11
            r0.label = r3
            java.lang.Object r13 = r10.awaitPointerEvent(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
            java.lang.Object r2 = r13.changes
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L55:
            if (r6 >= r4) goto L7c
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r11 == 0) goto L71
            boolean r8 = r7.isConsumed()
            if (r8 != 0) goto L6f
            boolean r8 = r7.previousPressed
            if (r8 != 0) goto L6f
            boolean r7 = r7.pressed
            if (r7 == 0) goto L6f
            r7 = r3
            goto L75
        L6f:
            r7 = r5
            goto L75
        L71:
            boolean r7 = androidx.compose.ui.input.pointer.PointerType.changedToDownIgnoreConsumed(r7)
        L75:
            if (r7 != 0) goto L79
            r2 = r5
            goto L7d
        L79:
            int r6 = r6 + 1
            goto L55
        L7c:
            r2 = r3
        L7d:
            if (r2 == 0) goto L3c
            java.lang.Object r10 = r13.changes
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, boolean, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object detectTapGestures$default(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0, SliderKt$sliderTapModifier$1.AnonymousClass1 anonymousClass1, Function1 function1, SuspendLambda suspendLambda, int i) {
        PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda02 = (i & 1) != 0 ? null : playerController$$ExternalSyntheticLambda0;
        Function3 function3 = anonymousClass1;
        if ((i & 4) != 0) {
            function3 = NoPressGesture;
        }
        Object coroutineScope = JobKt.coroutineScope(new TapGestureDetectorKt$detectTapGestures$2(suspendingPointerInputModifierNodeImpl, function3, null, playerController$$ExternalSyntheticLambda02, (i & 8) != 0 ? null : function1, null), suspendLambda);
        return coroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? coroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        r0 = r12.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r9 >= r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r12.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (r10.isConsumed() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        if (androidx.compose.ui.input.pointer.PointerType.m410isOutOfBoundsjwHxaWs(r10, androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.this.boundsSize, r8.m411getExtendedTouchPaddingNHjbRc()) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        r0 = androidx.compose.ui.input.pointer.PointerEventPass.Final;
        r1.L$0 = r8;
        r1.L$1 = r3;
        r1.label = 2;
        r0 = r8.awaitPointerEvent(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
    
        if (r0 != r2) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00af -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object waitForUpOrCancellation(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, PointerEventPass pointerEventPass, BaseContinuationImpl baseContinuationImpl) {
        TapGestureDetectorKt$waitForUpOrCancellation$2 tapGestureDetectorKt$waitForUpOrCancellation$2;
        int i;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        TapGestureDetectorKt$waitForUpOrCancellation$2 tapGestureDetectorKt$waitForUpOrCancellation$22;
        PointerEventPass pointerEventPass2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        PointerEventPass pointerEventPass3;
        PointerEvent pointerEvent;
        int size;
        int i2;
        Object awaitPointerEvent;
        if (baseContinuationImpl instanceof TapGestureDetectorKt$waitForUpOrCancellation$2) {
            tapGestureDetectorKt$waitForUpOrCancellation$2 = (TapGestureDetectorKt$waitForUpOrCancellation$2) baseContinuationImpl;
            int i3 = tapGestureDetectorKt$waitForUpOrCancellation$2.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tapGestureDetectorKt$waitForUpOrCancellation$2.label = i3 - Integer.MIN_VALUE;
                Object obj = tapGestureDetectorKt$waitForUpOrCancellation$2.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = tapGestureDetectorKt$waitForUpOrCancellation$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                    tapGestureDetectorKt$waitForUpOrCancellation$22 = tapGestureDetectorKt$waitForUpOrCancellation$2;
                    pointerEventPass2 = pointerEventPass;
                    tapGestureDetectorKt$waitForUpOrCancellation$22.L$0 = pointerEventHandlerCoroutine2;
                    tapGestureDetectorKt$waitForUpOrCancellation$22.L$1 = pointerEventPass2;
                    tapGestureDetectorKt$waitForUpOrCancellation$22.label = 1;
                    awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass2, tapGestureDetectorKt$waitForUpOrCancellation$22);
                    if (awaitPointerEvent != coroutineSingletons) {
                    }
                } else if (i == 1) {
                    pointerEventPass3 = tapGestureDetectorKt$waitForUpOrCancellation$2.L$1;
                    pointerEventHandlerCoroutine3 = tapGestureDetectorKt$waitForUpOrCancellation$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    pointerEvent = (PointerEvent) obj;
                    ?? r9 = pointerEvent.changes;
                    size = r9.size();
                    i2 = 0;
                    while (true) {
                        ?? r12 = pointerEvent.changes;
                        if (i2 >= size) {
                        }
                        i2++;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pointerEventPass3 = tapGestureDetectorKt$waitForUpOrCancellation$2.L$1;
                    pointerEventHandlerCoroutine3 = tapGestureDetectorKt$waitForUpOrCancellation$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    PointerEventPass pointerEventPass4 = pointerEventPass3;
                    tapGestureDetectorKt$waitForUpOrCancellation$22 = tapGestureDetectorKt$waitForUpOrCancellation$2;
                    pointerEventPass2 = pointerEventPass4;
                    ?? r0 = ((PointerEvent) obj).changes;
                    int size2 = r0.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        if (((PointerInputChange) r0.get(i4)).isConsumed()) {
                            return null;
                        }
                    }
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    tapGestureDetectorKt$waitForUpOrCancellation$22.L$0 = pointerEventHandlerCoroutine2;
                    tapGestureDetectorKt$waitForUpOrCancellation$22.L$1 = pointerEventPass2;
                    tapGestureDetectorKt$waitForUpOrCancellation$22.label = 1;
                    awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass2, tapGestureDetectorKt$waitForUpOrCancellation$22);
                    if (awaitPointerEvent != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                    obj = awaitPointerEvent;
                    TapGestureDetectorKt$waitForUpOrCancellation$2 tapGestureDetectorKt$waitForUpOrCancellation$23 = tapGestureDetectorKt$waitForUpOrCancellation$22;
                    pointerEventPass3 = pointerEventPass2;
                    tapGestureDetectorKt$waitForUpOrCancellation$2 = tapGestureDetectorKt$waitForUpOrCancellation$23;
                    pointerEvent = (PointerEvent) obj;
                    ?? r92 = pointerEvent.changes;
                    size = r92.size();
                    i2 = 0;
                    while (true) {
                        ?? r122 = pointerEvent.changes;
                        if (i2 >= size) {
                            return r122.get(0);
                        }
                        if (!PointerType.changedToUp((PointerInputChange) r92.get(i2))) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        tapGestureDetectorKt$waitForUpOrCancellation$2 = new TapGestureDetectorKt$waitForUpOrCancellation$2(baseContinuationImpl);
        Object obj2 = tapGestureDetectorKt$waitForUpOrCancellation$2.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = tapGestureDetectorKt$waitForUpOrCancellation$2.label;
        if (i != 0) {
        }
    }
}
