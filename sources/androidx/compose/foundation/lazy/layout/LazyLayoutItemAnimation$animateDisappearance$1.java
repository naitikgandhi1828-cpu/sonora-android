package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class LazyLayoutItemAnimation$animateDisappearance$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ GraphicsLayer $layer;
    public final /* synthetic */ FiniteAnimationSpec $spec;
    public int label;
    public final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimation$animateDisappearance$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, GraphicsLayer graphicsLayer, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$layer = graphicsLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animateDisappearance$1(this.this$0, this.$spec, this.$layer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutItemAnimation$animateDisappearance$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        LazyLayoutItemAnimation lazyLayoutItemAnimation = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = lazyLayoutItemAnimation.visibilityAnimation;
                Float f = new Float(0.0f);
                FiniteAnimationSpec finiteAnimationSpec = this.$spec;
                LazyLayoutItemAnimation$animateAppearance$2.AnonymousClass1 anonymousClass1 = new LazyLayoutItemAnimation$animateAppearance$2.AnonymousClass1(this.$layer, lazyLayoutItemAnimation, 1);
                this.label = 1;
                if (Animatable.animateTo$default(animatable, f, finiteAnimationSpec, anonymousClass1, this, 4) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            lazyLayoutItemAnimation.isDisappearanceAnimationFinished$delegate.setValue(Boolean.TRUE);
            lazyLayoutItemAnimation.setDisappearanceAnimationInProgress(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            int i2 = LazyLayoutItemAnimation.$r8$clinit;
            lazyLayoutItemAnimation.setDisappearanceAnimationInProgress(false);
            throw th;
        }
    }
}
