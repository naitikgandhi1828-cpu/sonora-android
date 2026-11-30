package com.sonora.player.ui.browse;

import androidx.compose.animation.core.Animatable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class PlayerTransition$finishAt$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ float $target;
    public int label;
    public final /* synthetic */ PlayerTransition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerTransition$finishAt$1(PlayerTransition playerTransition, float f, Continuation continuation) {
        super(2, continuation);
        this.this$0 = playerTransition;
        this.$target = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PlayerTransition$finishAt$1(this.this$0, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlayerTransition$finishAt$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        float f = this.$target;
        PlayerTransition playerTransition = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable animatable = playerTransition.progress;
            Float f2 = new Float(f);
            this.label = 1;
            if (animatable.snapTo(f2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Animatable animatable2 = playerTransition.miniAlpha;
        Float f3 = new Float(f == 1.0f ? 0.0f : 1.0f);
        this.label = 2;
        if (animatable2.snapTo(f3, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }
}
