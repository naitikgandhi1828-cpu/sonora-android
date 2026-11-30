package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class RippleAnimation {
    public final boolean bounded;
    public final ParcelableSnapshotMutableState finishRequested$delegate;
    public final CompletableDeferredImpl finishSignalDeferred;
    public final ParcelableSnapshotMutableState finishedFadingIn$delegate;
    public Offset origin;
    public final float radius;
    public Float startRadius;
    public Offset targetCenter;
    public final Animatable animatedAlpha = AnimatableKt.Animatable$default(0.0f);
    public final Animatable animatedRadiusPercent = AnimatableKt.Animatable$default(0.0f);
    public final Animatable animatedCenterPercent = AnimatableKt.Animatable$default(0.0f);

    public RippleAnimation(Offset offset, float f, boolean z) {
        this.origin = offset;
        this.radius = f;
        this.bounded = z;
        CompletableDeferredImpl completableDeferredImpl = new CompletableDeferredImpl(true);
        completableDeferredImpl.initParentJob(null);
        this.finishSignalDeferred = completableDeferredImpl;
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.finishedFadingIn$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.finishRequested$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object animate(ContinuationImpl continuationImpl) {
        RippleAnimation$animate$1 rippleAnimation$animate$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Unit unit;
        Object coroutineScope;
        if (continuationImpl instanceof RippleAnimation$animate$1) {
            rippleAnimation$animate$1 = (RippleAnimation$animate$1) continuationImpl;
            int i2 = rippleAnimation$animate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rippleAnimation$animate$1.label = i2 - Integer.MIN_VALUE;
                Object obj = rippleAnimation$animate$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = rippleAnimation$animate$1.label;
                unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    rippleAnimation$animate$1.L$0 = this;
                    rippleAnimation$animate$1.label = 1;
                    Object coroutineScope2 = JobKt.coroutineScope(new RippleAnimation$fadeIn$2(this, null), rippleAnimation$animate$1);
                    if (coroutineScope2 != coroutineSingletons) {
                        coroutineScope2 = unit;
                    }
                    if (coroutineScope2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ResultKt.throwOnFailure(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = rippleAnimation$animate$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        rippleAnimation$animate$1.L$0 = null;
                        rippleAnimation$animate$1.label = 3;
                        this.getClass();
                        coroutineScope = JobKt.coroutineScope(new RippleAnimation$fadeOut$2(this, null), rippleAnimation$animate$1);
                        if (coroutineScope != coroutineSingletons) {
                            coroutineScope = unit;
                        }
                        return coroutineScope == coroutineSingletons ? coroutineSingletons : unit;
                    }
                    this = rippleAnimation$animate$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.finishedFadingIn$delegate.setValue(Boolean.TRUE);
                rippleAnimation$animate$1.L$0 = this;
                rippleAnimation$animate$1.label = 2;
                if (this.finishSignalDeferred.awaitInternal(rippleAnimation$animate$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                rippleAnimation$animate$1.L$0 = null;
                rippleAnimation$animate$1.label = 3;
                this.getClass();
                coroutineScope = JobKt.coroutineScope(new RippleAnimation$fadeOut$2(this, null), rippleAnimation$animate$1);
                if (coroutineScope != coroutineSingletons) {
                }
                if (coroutineScope == coroutineSingletons) {
                }
            }
        }
        rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuationImpl);
        Object obj2 = rippleAnimation$animate$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = rippleAnimation$animate$1.label;
        unit = Unit.INSTANCE;
        if (i != 0) {
        }
        this.finishedFadingIn$delegate.setValue(Boolean.TRUE);
        rippleAnimation$animate$1.L$0 = this;
        rippleAnimation$animate$1.label = 2;
        if (this.finishSignalDeferred.awaitInternal(rippleAnimation$animate$1) == coroutineSingletons) {
        }
        rippleAnimation$animate$1.L$0 = null;
        rippleAnimation$animate$1.label = 3;
        this.getClass();
        coroutineScope = JobKt.coroutineScope(new RippleAnimation$fadeOut$2(this, null), rippleAnimation$animate$1);
        if (coroutineScope != coroutineSingletons) {
        }
        if (coroutineScope == coroutineSingletons) {
        }
    }
}
