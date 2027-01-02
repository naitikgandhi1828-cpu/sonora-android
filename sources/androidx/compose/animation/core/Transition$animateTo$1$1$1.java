package androidx.compose.animation.core;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class Transition$animateTo$1$1$1 extends SuspendLambda implements Function2 {
    public float F$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ Transition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transition$animateTo$1$1$1(Transition transition, Continuation continuation) {
        super(2, continuation);
        this.this$0 = transition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Transition$animateTo$1$1$1 transition$animateTo$1$1$1 = new Transition$animateTo$1$1$1(this.this$0, continuation);
        transition$animateTo$1$1$1.L$0 = obj;
        return transition$animateTo$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Transition$animateTo$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final float durationScale;
        CoroutineScope coroutineScope;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            durationScale = AnimatableKt.getDurationScale(coroutineScope2.getCoroutineContext());
            coroutineScope = coroutineScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            durationScale = this.F$0;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (JobKt.isActive(coroutineScope)) {
            final Transition transition = this.this$0;
            Function1 function1 = new Function1() { // from class: androidx.compose.animation.core.Transition$animateTo$1$1$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    long longValue = ((Number) obj2).longValue();
                    Transition transition2 = Transition.this;
                    if (!transition2.isSeeking()) {
                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = transition2.startTimeNanos$delegate;
                        if (parcelableSnapshotMutableLongState.getLongValue() == Long.MIN_VALUE) {
                            parcelableSnapshotMutableLongState.setLongValue(longValue);
                            transition2.transitionState.isRunning$delegate.setValue(Boolean.TRUE);
                        }
                        long longValue2 = longValue - parcelableSnapshotMutableLongState.getLongValue();
                        float f = durationScale;
                        if (f != 0.0f) {
                            longValue2 = MathKt.roundToLong(longValue2 / f);
                        }
                        if (transition2.parentTransition == null) {
                            transition2._playTimeNanos$delegate.setLongValue(longValue2);
                        }
                        transition2.onFrame$animation_core_release(longValue2, f == 0.0f);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = coroutineScope;
            this.F$0 = durationScale;
            this.label = 1;
            CoroutineContext coroutineContext = this._context;
            Intrinsics.checkNotNull(coroutineContext);
            if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(function1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }
}
