package com.sonora.player.ui.visual;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.TweenSpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class VinylDiscViewKt$VinylDisc$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Animatable $fade;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinylDiscViewKt$VinylDisc$3$1(Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$fade = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VinylDiscViewKt$VinylDisc$3$1(this.$fade, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VinylDiscViewKt$VinylDisc$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Float f = new Float(0.0f);
            this.label = 1;
            if (this.$fade.snapTo(f, this) == coroutineSingletons) {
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
        Float f2 = new Float(1.0f);
        TweenSpec tween$default = AnimatableKt.tween$default(300, 0, null, 6);
        this.label = 2;
        if (Animatable.animateTo$default(this.$fade, f2, tween$default, null, this, 12) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }
}
