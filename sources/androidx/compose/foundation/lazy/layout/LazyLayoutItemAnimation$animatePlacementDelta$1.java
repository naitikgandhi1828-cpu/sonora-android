package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.ModalBottomSheetKt$Scrim$1$1;
import androidx.compose.ui.unit.IntOffset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ FiniteAnimationSpec $spec;
    public final /* synthetic */ long $totalDelta;
    public FiniteAnimationSpec L$0;
    public int label;
    public final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimation$animatePlacementDelta$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$totalDelta = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutItemAnimation$animatePlacementDelta$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FiniteAnimationSpec finiteAnimationSpec;
        Animatable animatable;
        IntOffset intOffset;
        ModalBottomSheetKt$Scrim$1$1 modalBottomSheetKt$Scrim$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        LazyLayoutItemAnimation lazyLayoutItemAnimation = this.this$0;
        long j = this.$totalDelta;
        Animatable animatable2 = lazyLayoutItemAnimation.placementDeltaAnimation;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean isRunning = animatable2.isRunning();
            finiteAnimationSpec = this.$spec;
            if (isRunning) {
                finiteAnimationSpec = finiteAnimationSpec instanceof SpringSpec ? (SpringSpec) finiteAnimationSpec : LazyLayoutItemAnimationKt.InterruptionSpec;
            }
            if (!animatable2.isRunning()) {
                IntOffset intOffset2 = new IntOffset(j);
                this.L$0 = finiteAnimationSpec;
                this.label = 1;
                if (animatable2.snapTo(intOffset2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            long m579minusqkQi6aY = IntOffset.m579minusqkQi6aY(((IntOffset) animatable2.getValue()).packedValue, j);
            animatable = lazyLayoutItemAnimation.placementDeltaAnimation;
            intOffset = new IntOffset(m579minusqkQi6aY);
            modalBottomSheetKt$Scrim$1$1 = new ModalBottomSheetKt$Scrim$1$1(lazyLayoutItemAnimation, m579minusqkQi6aY);
            this.L$0 = null;
            this.label = 2;
            if (Animatable.animateTo$default(animatable, intOffset, finiteAnimationSpec, modalBottomSheetKt$Scrim$1$1, this, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
            int i2 = LazyLayoutItemAnimation.$r8$clinit;
            lazyLayoutItemAnimation.setPlacementAnimationInProgress(false);
            lazyLayoutItemAnimation.isRunningMovingAwayAnimation = false;
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i22 = LazyLayoutItemAnimation.$r8$clinit;
            lazyLayoutItemAnimation.setPlacementAnimationInProgress(false);
            lazyLayoutItemAnimation.isRunningMovingAwayAnimation = false;
            return Unit.INSTANCE;
        }
        finiteAnimationSpec = this.L$0;
        ResultKt.throwOnFailure(obj);
        lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
        long m579minusqkQi6aY2 = IntOffset.m579minusqkQi6aY(((IntOffset) animatable2.getValue()).packedValue, j);
        animatable = lazyLayoutItemAnimation.placementDeltaAnimation;
        intOffset = new IntOffset(m579minusqkQi6aY2);
        modalBottomSheetKt$Scrim$1$1 = new ModalBottomSheetKt$Scrim$1$1(lazyLayoutItemAnimation, m579minusqkQi6aY2);
        this.L$0 = null;
        this.label = 2;
        if (Animatable.animateTo$default(animatable, intOffset, finiteAnimationSpec, modalBottomSheetKt$Scrim$1$1, this, 4) == coroutineSingletons) {
        }
        int i222 = LazyLayoutItemAnimation.$r8$clinit;
        lazyLayoutItemAnimation.setPlacementAnimationInProgress(false);
        lazyLayoutItemAnimation.isRunningMovingAwayAnimation = false;
        return Unit.INSTANCE;
    }
}
