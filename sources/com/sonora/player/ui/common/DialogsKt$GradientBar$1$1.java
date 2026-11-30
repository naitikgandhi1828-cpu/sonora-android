package com.sonora.player.ui.common;

import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import coil.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class DialogsKt$GradientBar$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $change$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: com.sonora.player.ui.common.DialogsKt$GradientBar$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ MutableState $change$delegate;
        public float F$0;
        public /* synthetic */ Object L$0;
        public PointerInputChange L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$change$delegate = mutableState;
        }

        public static final void invokeSuspend$pick(float f, SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, MutableState mutableState, float f2) {
            ArrayList arrayList = DialogsKt.HueStops;
            ((Function1) mutableState.getValue()).invoke(Float.valueOf(Collections.coerceIn((f2 - f) / Collections.coerceAtLeast(((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize >> 32)) - (2 * f), 1.0f), 0.0f, 1.0f)));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$change$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x008f A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x007d  */
        /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Iterable, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006c -> B:6:0x006f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
            float f;
            PointerInputChange pointerInputChange;
            Iterator it;
            Object obj2;
            PointerInputChange pointerInputChange2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            MutableState mutableState = this.$change$delegate;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                this.L$0 = pointerEventHandlerCoroutine;
                this.label = 1;
                obj = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, (r3 & 1) != 0, PointerEventPass.Main, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f = this.F$0;
                    pointerInputChange = this.L$1;
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    it = ((PointerEvent) obj).changes.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (PointerId.m405equalsimpl0(((PointerInputChange) obj2).id, pointerInputChange.id)) {
                            break;
                        }
                    }
                    pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null || !pointerInputChange2.pressed) {
                        return Unit.INSTANCE;
                    }
                    invokeSuspend$pick(f, pointerEventHandlerCoroutine2, mutableState, Offset.m281getXimpl(pointerInputChange2.position));
                    pointerInputChange2.consume();
                    this.L$0 = pointerEventHandlerCoroutine2;
                    this.L$1 = pointerInputChange;
                    this.F$0 = f;
                    this.label = 2;
                    obj = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    it = ((PointerEvent) obj).changes.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null) {
                        invokeSuspend$pick(f, pointerEventHandlerCoroutine2, mutableState, Offset.m281getXimpl(pointerInputChange2.position));
                        pointerInputChange2.consume();
                        this.L$0 = pointerEventHandlerCoroutine2;
                        this.L$1 = pointerInputChange;
                        this.F$0 = f;
                        this.label = 2;
                        obj = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, this);
                        if (obj == coroutineSingletons) {
                        }
                        it = ((PointerEvent) obj).changes.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        pointerInputChange2 = (PointerInputChange) obj2;
                        if (pointerInputChange2 == null) {
                        }
                    }
                    return Unit.INSTANCE;
                }
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
            float f2 = ((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize & 4294967295L)) / 2.0f;
            invokeSuspend$pick(f2, pointerEventHandlerCoroutine, mutableState, Offset.m281getXimpl(pointerInputChange3.position));
            pointerInputChange3.consume();
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            f = f2;
            pointerInputChange = pointerInputChange3;
            this.L$0 = pointerEventHandlerCoroutine2;
            this.L$1 = pointerInputChange;
            this.F$0 = f;
            this.label = 2;
            obj = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, this);
            if (obj == coroutineSingletons) {
            }
            it = ((PointerEvent) obj).changes.iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            pointerInputChange2 = (PointerInputChange) obj2;
            if (pointerInputChange2 == null) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogsKt$GradientBar$1$1(MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$change$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DialogsKt$GradientBar$1$1 dialogsKt$GradientBar$1$1 = new DialogsKt$GradientBar$1$1(this.$change$delegate, continuation);
        dialogsKt$GradientBar$1$1.L$0 = obj;
        return dialogsKt$GradientBar$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DialogsKt$GradientBar$1$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$change$delegate, null);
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
