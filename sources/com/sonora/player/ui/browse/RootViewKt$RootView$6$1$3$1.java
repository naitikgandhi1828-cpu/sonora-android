package com.sonora.player.ui.browse;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$6$1$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PlayerTransition $transition;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootViewKt$RootView$6$1$3$1(PlayerTransition playerTransition, Continuation continuation) {
        super(2, continuation);
        this.$transition = playerTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RootViewKt$RootView$6$1$3$1 rootViewKt$RootView$6$1$3$1 = new RootViewKt$RootView$6$1$3$1(this.$transition, continuation);
        rootViewKt$RootView$6$1$3$1.L$0 = obj;
        return rootViewKt$RootView$6$1$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RootViewKt$RootView$6$1$3$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            this.label = 1;
            Object awaitPointerEventScope = suspendingPointerInputModifierNodeImpl.awaitPointerEventScope(new PlayerTransition$interceptWhileClosing$2(this.$transition, null), this);
            if (awaitPointerEventScope != coroutineSingletons) {
                awaitPointerEventScope = unit;
            }
            if (awaitPointerEventScope == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
