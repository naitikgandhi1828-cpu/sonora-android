package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class StylusHandwritingNode$suspendingPointerInputModifierNode$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ StylusHandwritingNodeWithNegativePadding this$0;

    /* renamed from: androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public /* synthetic */ Object L$0;
        public PointerInputChange L$1;
        public PointerEventPass L$2;
        public int label;
        public final /* synthetic */ StylusHandwritingNodeWithNegativePadding this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StylusHandwritingNodeWithNegativePadding stylusHandwritingNodeWithNegativePadding, Continuation continuation) {
            super(2, continuation);
            this.this$0 = stylusHandwritingNodeWithNegativePadding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x018a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x018b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0158 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0185 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00c8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00fe A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0164  */
        /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0156 -> B:7:0x0159). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00c6 -> B:28:0x00c9). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
            Object awaitFirstDown;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
            PointerEventPass pointerEventPass;
            PointerInputChange pointerInputChange;
            Object awaitPointerEvent;
            int size;
            int i;
            List list;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
            Object obj2;
            PointerInputChange pointerInputChange2;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
            PointerInputChange pointerInputChange3;
            Object awaitPointerEvent2;
            int size2;
            int i2;
            Object obj3;
            PointerInputChange pointerInputChange4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            StylusHandwritingNodeWithNegativePadding stylusHandwritingNodeWithNegativePadding = this.this$0;
            Unit unit = Unit.INSTANCE;
            PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
            int i4 = 2;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                this.L$0 = pointerEventHandlerCoroutine;
                this.label = 1;
                awaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, true, pointerEventPass2, this);
                if (awaitFirstDown == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i3 == 1) {
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                awaitFirstDown = obj;
            } else {
                if (i3 == 2) {
                    pointerEventPass = this.L$2;
                    pointerInputChange = this.L$1;
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    awaitPointerEvent = obj;
                    ?? r8 = ((PointerEvent) awaitPointerEvent).changes;
                    size = r8.size();
                    i = 0;
                    list = r8;
                    while (true) {
                        if (i >= size) {
                            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                            obj2 = null;
                            break;
                        }
                        obj2 = list.get(i);
                        PointerInputChange pointerInputChange5 = (PointerInputChange) obj2;
                        List list2 = list;
                        if (!pointerInputChange5.isConsumed()) {
                            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                            if (PointerId.m405equalsimpl0(pointerInputChange5.id, pointerInputChange.id) && pointerInputChange5.pressed) {
                                break;
                            }
                        } else {
                            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                        }
                        i++;
                        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                        list = list2;
                    }
                    pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 != null) {
                        if (pointerInputChange2.uptimeMillis - pointerInputChange.uptimeMillis < pointerEventHandlerCoroutine3.getViewConfiguration().getLongPressTimeoutMillis()) {
                            if (Offset.m280getDistanceimpl(Offset.m284minusMKHz9U(pointerInputChange2.position, pointerInputChange.position)) <= pointerEventHandlerCoroutine3.getViewConfiguration().getHandwritingSlop()) {
                                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                i4 = 2;
                                this.L$0 = pointerEventHandlerCoroutine2;
                                this.L$1 = pointerInputChange;
                                this.L$2 = pointerEventPass;
                                this.label = i4;
                                awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass, this);
                                if (awaitPointerEvent == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                ?? r82 = ((PointerEvent) awaitPointerEvent).changes;
                                size = r82.size();
                                i = 0;
                                list = r82;
                                while (true) {
                                    if (i >= size) {
                                    }
                                    i++;
                                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                    list = list2;
                                }
                                pointerInputChange2 = (PointerInputChange) obj2;
                                if (pointerInputChange2 != null) {
                                }
                            }
                            if (pointerInputChange2 != null || !((Boolean) stylusHandwritingNodeWithNegativePadding.onHandwritingSlopExceeded.invoke()).booleanValue()) {
                                return unit;
                            }
                            pointerInputChange2.consume();
                            pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                            pointerInputChange3 = pointerInputChange;
                            this.L$0 = pointerEventHandlerCoroutine4;
                            this.L$1 = pointerInputChange3;
                            this.L$2 = null;
                            this.label = 3;
                            awaitPointerEvent2 = pointerEventHandlerCoroutine4.awaitPointerEvent(pointerEventPass2, this);
                            if (awaitPointerEvent2 == coroutineSingletons) {
                            }
                            ?? r6 = ((PointerEvent) awaitPointerEvent2).changes;
                            size2 = r6.size();
                            i2 = 0;
                            while (true) {
                                if (i2 >= size2) {
                                }
                                i2++;
                            }
                            pointerInputChange4 = (PointerInputChange) obj3;
                            if (pointerInputChange4 == null) {
                            }
                        }
                    }
                    pointerInputChange2 = null;
                    if (pointerInputChange2 != null) {
                    }
                    return unit;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerInputChange3 = this.L$1;
                pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                awaitPointerEvent2 = obj;
                ?? r62 = ((PointerEvent) awaitPointerEvent2).changes;
                size2 = r62.size();
                i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        obj3 = null;
                        break;
                    }
                    obj3 = r62.get(i2);
                    PointerInputChange pointerInputChange6 = (PointerInputChange) obj3;
                    if (!pointerInputChange6.isConsumed()) {
                        if (PointerId.m405equalsimpl0(pointerInputChange6.id, pointerInputChange3.id) && pointerInputChange6.pressed) {
                            break;
                        }
                    }
                    i2++;
                }
                pointerInputChange4 = (PointerInputChange) obj3;
                if (pointerInputChange4 == null) {
                    return unit;
                }
                pointerInputChange4.consume();
                this.L$0 = pointerEventHandlerCoroutine4;
                this.L$1 = pointerInputChange3;
                this.L$2 = null;
                this.label = 3;
                awaitPointerEvent2 = pointerEventHandlerCoroutine4.awaitPointerEvent(pointerEventPass2, this);
                if (awaitPointerEvent2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ?? r622 = ((PointerEvent) awaitPointerEvent2).changes;
                size2 = r622.size();
                i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                    }
                    i2++;
                }
                pointerInputChange4 = (PointerInputChange) obj3;
                if (pointerInputChange4 == null) {
                }
            }
            PointerInputChange pointerInputChange7 = (PointerInputChange) awaitFirstDown;
            if (!PointerType.m408equalsimpl0$1(pointerInputChange7.type, 3) && !PointerType.m408equalsimpl0$1(pointerInputChange7.type, 4)) {
                return unit;
            }
            long j = pointerInputChange7.position;
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            pointerEventPass = (stylusHandwritingNodeWithNegativePadding.focused || ((Offset.m281getXimpl(j) > 0.0f ? 1 : (Offset.m281getXimpl(j) == 0.0f ? 0 : -1)) >= 0 && (Offset.m281getXimpl(j) > ((float) ((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize >> 32))) ? 1 : (Offset.m281getXimpl(j) == ((float) ((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize >> 32))) ? 0 : -1)) < 0 && (Offset.m282getYimpl(j) > 0.0f ? 1 : (Offset.m282getYimpl(j) == 0.0f ? 0 : -1)) >= 0 && (Offset.m282getYimpl(j) > ((float) ((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize & 4294967295L))) ? 1 : (Offset.m282getYimpl(j) == ((float) ((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize & 4294967295L))) ? 0 : -1)) < 0)) ? pointerEventPass2 : PointerEventPass.Main;
            pointerInputChange = pointerInputChange7;
            this.L$0 = pointerEventHandlerCoroutine2;
            this.L$1 = pointerInputChange;
            this.L$2 = pointerEventPass;
            this.label = i4;
            awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass, this);
            if (awaitPointerEvent == coroutineSingletons) {
            }
            ?? r822 = ((PointerEvent) awaitPointerEvent).changes;
            size = r822.size();
            i = 0;
            list = r822;
            while (true) {
                if (i >= size) {
                }
                i++;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                list = list2;
            }
            pointerInputChange2 = (PointerInputChange) obj2;
            if (pointerInputChange2 != null) {
            }
            pointerInputChange2 = null;
            if (pointerInputChange2 != null) {
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylusHandwritingNode$suspendingPointerInputModifierNode$1(StylusHandwritingNodeWithNegativePadding stylusHandwritingNodeWithNegativePadding, Continuation continuation) {
        super(2, continuation);
        this.this$0 = stylusHandwritingNodeWithNegativePadding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StylusHandwritingNode$suspendingPointerInputModifierNode$1 stylusHandwritingNode$suspendingPointerInputModifierNode$1 = new StylusHandwritingNode$suspendingPointerInputModifierNode$1(this.this$0, continuation);
        stylusHandwritingNode$suspendingPointerInputModifierNode$1.L$0 = obj;
        return stylusHandwritingNode$suspendingPointerInputModifierNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylusHandwritingNode$suspendingPointerInputModifierNode$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (ScrollableKt.awaitEachGesture(suspendingPointerInputModifierNodeImpl, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
