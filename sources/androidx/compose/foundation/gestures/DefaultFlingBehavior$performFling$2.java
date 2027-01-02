package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.Animatable$runAnimation$2;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ float $initialVelocity;
    public final /* synthetic */ ScrollingLogic$doFlingAnimation$2$reverseScope$1 $this_performFling;
    public Ref$FloatRef L$0;
    public AnimationState L$1;
    public int label;
    public final /* synthetic */ DefaultFlingBehavior this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollingLogic$doFlingAnimation$2$reverseScope$1 scrollingLogic$doFlingAnimation$2$reverseScope$1, Continuation continuation) {
        super(2, continuation);
        this.$initialVelocity = f;
        this.this$0 = defaultFlingBehavior;
        this.$this_performFling = scrollingLogic$doFlingAnimation$2$reverseScope$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultFlingBehavior$performFling$2(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultFlingBehavior$performFling$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        AnimationState animationState;
        Ref$FloatRef ref$FloatRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f = this.$initialVelocity;
            if (Math.abs(f) > 1.0f) {
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                ref$FloatRef2.element = f;
                Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                AnimationState AnimationState$default = AnimatableKt.AnimationState$default(0.0f, f, 28);
                try {
                    DefaultFlingBehavior defaultFlingBehavior = this.this$0;
                    DecayAnimationSpecImpl decayAnimationSpecImpl = defaultFlingBehavior.flingDecay;
                    Animatable$runAnimation$2.AnonymousClass1 anonymousClass1 = new Animatable$runAnimation$2.AnonymousClass1(ref$FloatRef3, this.$this_performFling, ref$FloatRef2, defaultFlingBehavior, 2);
                    this.L$0 = ref$FloatRef2;
                    this.L$1 = AnimationState$default;
                    this.label = 1;
                    if (AnimatableKt.animateDecay$default(AnimationState$default, decayAnimationSpecImpl, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$FloatRef = ref$FloatRef2;
                } catch (CancellationException unused) {
                    animationState = AnimationState$default;
                    ref$FloatRef = ref$FloatRef2;
                    ref$FloatRef.element = ((Number) animationState.typeConverter.convertFromVector.invoke(animationState.velocityVector)).floatValue();
                    f = ref$FloatRef.element;
                    return new Float(f);
                }
            }
            return new Float(f);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        animationState = this.L$1;
        ref$FloatRef = this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (CancellationException unused2) {
            ref$FloatRef.element = ((Number) animationState.typeConverter.convertFromVector.invoke(animationState.velocityVector)).floatValue();
            f = ref$FloatRef.element;
            return new Float(f);
        }
        f = ref$FloatRef.element;
        return new Float(f);
    }
}
