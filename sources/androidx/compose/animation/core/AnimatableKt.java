package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.snapshots.SnapshotKt$takeNewSnapshot$1;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.platform.AndroidFontResourceLoader;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public abstract class AnimatableKt {
    public static final AnimationVector1D positiveInfinityBounds1D = new AnimationVector1D(Float.POSITIVE_INFINITY);
    public static final AnimationVector2D positiveInfinityBounds2D = new AnimationVector2D(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final AnimationVector3D positiveInfinityBounds3D = new AnimationVector3D(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final AnimationVector4D positiveInfinityBounds4D = new AnimationVector4D(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final AnimationVector1D negativeInfinityBounds1D = new AnimationVector1D(Float.NEGATIVE_INFINITY);
    public static final AnimationVector2D negativeInfinityBounds2D = new AnimationVector2D(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final AnimationVector3D negativeInfinityBounds3D = new AnimationVector3D(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final AnimationVector4D negativeInfinityBounds4D = new AnimationVector4D(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static Animatable Animatable$default(float f) {
        return new Animatable(Float.valueOf(f), VectorConvertersKt.FloatToVector, Float.valueOf(0.01f), 8);
    }

    public static AnimationState AnimationState$default(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new AnimationState(VectorConvertersKt.FloatToVector, Float.valueOf(f), new AnimationVector1D(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0128 A[Catch: CancellationException -> 0x0040, TryCatch #0 {CancellationException -> 0x0040, blocks: (B:13:0x0038, B:16:0x0111, B:18:0x0128, B:20:0x014e, B:22:0x0158, B:30:0x0165, B:31:0x016a, B:33:0x016b, B:41:0x0054), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x017f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018f  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.animation.core.AnimationState] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object animate(final AnimationState animationState, final Animation animation, long j, final Function1 function1, Continuation continuation) {
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$4;
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$42;
        CoroutineSingletons coroutineSingletons;
        ?? r2;
        ?? r4;
        Ref$ObjectRef ref$ObjectRef;
        AnimationScope animationScope;
        AnimationScope animationScope2;
        Function1 function12;
        Object withFrameNanos;
        Ref$ObjectRef ref$ObjectRef2;
        Object obj;
        Object withFrameNanos2;
        AnimationState animationState2 = animationState;
        Animation animation2 = animation;
        try {
            if (continuation instanceof SuspendAnimationKt$animate$4) {
                suspendAnimationKt$animate$4 = (SuspendAnimationKt$animate$4) continuation;
                int i = suspendAnimationKt$animate$4.label;
                r4 = -2147483648;
                if ((i & Integer.MIN_VALUE) != 0) {
                    suspendAnimationKt$animate$4.label = i - Integer.MIN_VALUE;
                    suspendAnimationKt$animate$42 = suspendAnimationKt$animate$4;
                    Object obj2 = suspendAnimationKt$animate$42.result;
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    r2 = suspendAnimationKt$animate$42.label;
                    AndroidFontResourceLoader androidFontResourceLoader = AndroidFontResourceLoader.$$INSTANCE;
                    if (r2 != 0) {
                        ResultKt.throwOnFailure(obj2);
                        final Object valueFromNanos = animation2.getValueFromNanos(0L);
                        final AnimationVector velocityVectorFromNanos = animation2.getVelocityVectorFromNanos(0L);
                        final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                        CoroutineContext coroutineContext = suspendAnimationKt$animate$42._context;
                        if (j == Long.MIN_VALUE) {
                            try {
                                Intrinsics.checkNotNull(coroutineContext);
                                final float durationScale = getDurationScale(coroutineContext);
                                Function1 function13 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        long longValue = ((Number) obj3).longValue();
                                        Animation animation3 = animation;
                                        TwoWayConverterImpl typeConverter = animation3.getTypeConverter();
                                        Object targetValue = animation3.getTargetValue();
                                        SuspendAnimationKt$animate$7 suspendAnimationKt$animate$7 = new SuspendAnimationKt$animate$7(1, animationState);
                                        AnimationScope animationScope3 = new AnimationScope(valueFromNanos, typeConverter, velocityVectorFromNanos, longValue, targetValue, longValue, suspendAnimationKt$animate$7);
                                        AnimatableKt.doAnimationFrameWithScale(animationScope3, longValue, durationScale, animation, animationState, function1);
                                        Ref$ObjectRef.this.element = animationScope3;
                                        return Unit.INSTANCE;
                                    }
                                };
                                suspendAnimationKt$animate$42.L$0 = animationState2;
                                suspendAnimationKt$animate$42.L$1 = animation2;
                                function12 = function1;
                                suspendAnimationKt$animate$42.L$2 = function12;
                                suspendAnimationKt$animate$42.L$3 = ref$ObjectRef3;
                                suspendAnimationKt$animate$42.label = 1;
                                if (!animation.isInfinite()) {
                                    SnapshotKt$takeNewSnapshot$1 snapshotKt$takeNewSnapshot$1 = new SnapshotKt$takeNewSnapshot$1(1, function13);
                                    Intrinsics.checkNotNull(coroutineContext);
                                    withFrameNanos = AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(snapshotKt$takeNewSnapshot$1, suspendAnimationKt$animate$42);
                                } else {
                                    if (suspendAnimationKt$animate$42.getContext().get(androidFontResourceLoader) != null) {
                                        throw new ClassCastException();
                                    }
                                    withFrameNanos = AnchoredGroupPath.getMonotonicFrameClock(suspendAnimationKt$animate$42.getContext()).withFrameNanos(function13, suspendAnimationKt$animate$42);
                                }
                                if (withFrameNanos == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                r4 = animationState2;
                                r2 = ref$ObjectRef3;
                            } catch (CancellationException e) {
                                e = e;
                                ref$ObjectRef = ref$ObjectRef3;
                                animationScope = (AnimationScope) ref$ObjectRef.element;
                                if (animationScope != null) {
                                }
                                animationScope2 = (AnimationScope) ref$ObjectRef.element;
                                if (animationScope2 != null) {
                                    animationState2.isRunning = false;
                                }
                                throw e;
                            }
                        } else {
                            function12 = function1;
                            try {
                                ref$ObjectRef2 = ref$ObjectRef3;
                                try {
                                    AnimationScope animationScope3 = new AnimationScope(valueFromNanos, animation.getTypeConverter(), velocityVectorFromNanos, j, animation.getTargetValue(), j, new SuspendAnimationKt$animate$7(0, animationState2));
                                    Intrinsics.checkNotNull(coroutineContext);
                                    doAnimationFrameWithScale(animationScope3, j, getDurationScale(coroutineContext), animation, animationState, function1);
                                    ref$ObjectRef2.element = animationScope3;
                                    r4 = animationState2;
                                    r2 = ref$ObjectRef2;
                                } catch (CancellationException e2) {
                                    e = e2;
                                    ref$ObjectRef = ref$ObjectRef2;
                                    animationScope = (AnimationScope) ref$ObjectRef.element;
                                    if (animationScope != null) {
                                        animationScope.isRunning$delegate.setValue(Boolean.FALSE);
                                    }
                                    animationScope2 = (AnimationScope) ref$ObjectRef.element;
                                    if (animationScope2 != null && animationScope2.lastFrameTimeNanos == animationState2.lastFrameTimeNanos) {
                                        animationState2.isRunning = false;
                                    }
                                    throw e;
                                }
                            } catch (CancellationException e3) {
                                e = e3;
                                ref$ObjectRef2 = ref$ObjectRef3;
                            }
                        }
                    } else if (r2 == 1) {
                        Ref$ObjectRef ref$ObjectRef4 = suspendAnimationKt$animate$42.L$3;
                        Function1 function14 = suspendAnimationKt$animate$42.L$2;
                        Animation animation3 = suspendAnimationKt$animate$42.L$1;
                        AnimationState animationState3 = suspendAnimationKt$animate$42.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function12 = function14;
                        animation2 = animation3;
                        r2 = ref$ObjectRef4;
                        r4 = animationState3;
                    } else {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ref$ObjectRef ref$ObjectRef5 = suspendAnimationKt$animate$42.L$3;
                        Function1 function15 = suspendAnimationKt$animate$42.L$2;
                        Animation animation4 = suspendAnimationKt$animate$42.L$1;
                        AnimationState animationState4 = suspendAnimationKt$animate$42.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function12 = function15;
                        animation2 = animation4;
                        r2 = ref$ObjectRef5;
                        r4 = animationState4;
                    }
                    do {
                        CoroutineContext coroutineContext2 = suspendAnimationKt$animate$42._context;
                        obj = r2.element;
                        Intrinsics.checkNotNull(obj);
                        if (((Boolean) ((AnimationScope) obj).isRunning$delegate.getValue()).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        Intrinsics.checkNotNull(coroutineContext2);
                        final float durationScale2 = getDurationScale(coroutineContext2);
                        final Ref$ObjectRef ref$ObjectRef6 = r2;
                        final Animation animation5 = animation2;
                        final AnimationState animationState5 = r4;
                        final Function1 function16 = function12;
                        Function1 function17 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$9
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                long longValue = ((Number) obj3).longValue();
                                Object obj4 = Ref$ObjectRef.this.element;
                                Intrinsics.checkNotNull(obj4);
                                AnimatableKt.doAnimationFrameWithScale((AnimationScope) obj4, longValue, durationScale2, animation5, animationState5, function16);
                                return Unit.INSTANCE;
                            }
                        };
                        suspendAnimationKt$animate$42.L$0 = r4;
                        suspendAnimationKt$animate$42.L$1 = animation2;
                        suspendAnimationKt$animate$42.L$2 = function12;
                        suspendAnimationKt$animate$42.L$3 = r2;
                        suspendAnimationKt$animate$42.label = 2;
                        if (!animation2.isInfinite()) {
                            SnapshotKt$takeNewSnapshot$1 snapshotKt$takeNewSnapshot$12 = new SnapshotKt$takeNewSnapshot$1(1, function17);
                            Intrinsics.checkNotNull(coroutineContext2);
                            withFrameNanos2 = AnchoredGroupPath.getMonotonicFrameClock(coroutineContext2).withFrameNanos(snapshotKt$takeNewSnapshot$12, suspendAnimationKt$animate$42);
                        } else {
                            if (suspendAnimationKt$animate$42.getContext().get(androidFontResourceLoader) != null) {
                                throw new ClassCastException();
                            }
                            withFrameNanos2 = AnchoredGroupPath.getMonotonicFrameClock(suspendAnimationKt$animate$42.getContext()).withFrameNanos(function17, suspendAnimationKt$animate$42);
                        }
                    } while (withFrameNanos2 != coroutineSingletons);
                    return coroutineSingletons;
                }
            }
            if (r2 != 0) {
            }
            do {
                CoroutineContext coroutineContext22 = suspendAnimationKt$animate$42._context;
                obj = r2.element;
                Intrinsics.checkNotNull(obj);
                if (((Boolean) ((AnimationScope) obj).isRunning$delegate.getValue()).booleanValue()) {
                }
            } while (withFrameNanos2 != coroutineSingletons);
            return coroutineSingletons;
        } catch (CancellationException e4) {
            e = e4;
            animationState2 = r4;
            ref$ObjectRef = r2;
        }
        suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuation);
        suspendAnimationKt$animate$42 = suspendAnimationKt$animate$4;
        Object obj22 = suspendAnimationKt$animate$42.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        r2 = suspendAnimationKt$animate$42.label;
        AndroidFontResourceLoader androidFontResourceLoader2 = AndroidFontResourceLoader.$$INSTANCE;
    }

    public static /* synthetic */ Object animate$default(float f, float f2, FiniteAnimationSpec finiteAnimationSpec, Function2 function2, Continuation continuation, int i) {
        if ((i & 8) != 0) {
            finiteAnimationSpec = spring$default(0.0f, 0.0f, null, 7);
        }
        return animate(f, f2, 0.0f, finiteAnimationSpec, function2, continuation);
    }

    public static Object animateDecay$default(AnimationState animationState, DecayAnimationSpecImpl decayAnimationSpecImpl, Function1 function1, ContinuationImpl continuationImpl) {
        Object animate = animate(animationState, new DecayAnimation(decayAnimationSpecImpl, animationState.typeConverter, animationState.value$delegate.getValue(), animationState.velocityVector), Long.MIN_VALUE, function1, continuationImpl);
        return animate == CoroutineSingletons.COROUTINE_SUSPENDED ? animate : Unit.INSTANCE;
    }

    public static final InfiniteTransition.TransitionAnimationState animateFloat(InfiniteTransition infiniteTransition, float f, InfiniteRepeatableSpec infiniteRepeatableSpec, ComposerImpl composerImpl) {
        return animateValue(infiniteTransition, Float.valueOf(0.0f), Float.valueOf(f), VectorConvertersKt.FloatToVector, infiniteRepeatableSpec, "FloatAnimation", composerImpl, 33208, 0);
    }

    public static Object animateTo$default(AnimationState animationState, Float f, AnimationSpec animationSpec, boolean z, Function1 function1, ContinuationImpl continuationImpl, int i) {
        if ((i & 2) != 0) {
            animationSpec = spring$default(0.0f, 0.0f, null, 7);
        }
        AnimationSpec animationSpec2 = animationSpec;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            function1 = SuspendAnimationKt$animateTo$2.INSTANCE;
        }
        Object animate = animate(animationState, new TargetBasedAnimation(animationSpec2, animationState.typeConverter, animationState.value$delegate.getValue(), f, animationState.velocityVector), z ? animationState.lastFrameTimeNanos : Long.MIN_VALUE, function1, continuationImpl);
        return animate == CoroutineSingletons.COROUTINE_SUSPENDED ? animate : Unit.INSTANCE;
    }

    public static final InfiniteTransition.TransitionAnimationState animateValue(InfiniteTransition infiniteTransition, Number number, Number number2, TwoWayConverterImpl twoWayConverterImpl, InfiniteRepeatableSpec infiniteRepeatableSpec, String str, ComposerImpl composerImpl, int i, int i2) {
        Object rememberedValue = composerImpl.rememberedValue();
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (rememberedValue == neverEqualPolicy) {
            rememberedValue = infiniteTransition.new TransitionAnimationState(number, number2, twoWayConverterImpl, infiniteRepeatableSpec);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) rememberedValue;
        boolean z = true;
        boolean z2 = ((((i & 112) ^ 48) > 32 && composerImpl.changedInstance(number)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composerImpl.changedInstance(number2)) || (i & 384) == 256);
        if ((((57344 & i) ^ 24576) <= 16384 || !composerImpl.changedInstance(infiniteRepeatableSpec)) && (i & 24576) != 16384) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object rememberedValue2 = composerImpl.rememberedValue();
        if (z3 || rememberedValue2 == neverEqualPolicy) {
            rememberedValue2 = new AndroidDialog_androidKt$Dialog$2$1(number, transitionAnimationState, number2, infiniteRepeatableSpec, 1);
            composerImpl.updateRememberedValue(rememberedValue2);
        }
        AnchoredGroupPath.SideEffect((Function0) rememberedValue2, composerImpl);
        boolean changedInstance = composerImpl.changedInstance(infiniteTransition);
        Object rememberedValue3 = composerImpl.rememberedValue();
        if (changedInstance || rememberedValue3 == neverEqualPolicy) {
            rememberedValue3 = new ScaffoldKt$Scaffold$1$1(infiniteTransition, 3, transitionAnimationState);
            composerImpl.updateRememberedValue(rememberedValue3);
        }
        AnchoredGroupPath.DisposableEffect(transitionAnimationState, (Function1) rememberedValue3, composerImpl);
        return transitionAnimationState;
    }

    public static final AnimationVector copy(AnimationVector animationVector) {
        AnimationVector newVector$animation_core_release = animationVector.newVector$animation_core_release();
        int size$animation_core_release = newVector$animation_core_release.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            newVector$animation_core_release.set$animation_core_release(animationVector.get$animation_core_release(i), i);
        }
        return newVector$animation_core_release;
    }

    public static AnimationState copy$default(AnimationState animationState, float f) {
        float f2 = ((AnimationVector1D) animationState.velocityVector).value;
        return new AnimationState(animationState.typeConverter, Float.valueOf(f), new AnimationVector1D(f2), animationState.lastFrameTimeNanos, animationState.finishedTimeNanos, animationState.isRunning);
    }

    public static final void doAnimationFrameWithScale(AnimationScope animationScope, long j, float f, Animation animation, AnimationState animationState, Function1 function1) {
        long durationNanos = f == 0.0f ? animation.getDurationNanos() : (long) ((j - animationScope.startTimeNanos) / f);
        animationScope.lastFrameTimeNanos = j;
        animationScope.value$delegate.setValue(animation.getValueFromNanos(durationNanos));
        animationScope.velocityVector = animation.getVelocityVectorFromNanos(durationNanos);
        if (animation.isFinishedFromNanos(durationNanos)) {
            animationScope.finishedTimeNanos = animationScope.lastFrameTimeNanos;
            animationScope.isRunning$delegate.setValue(Boolean.FALSE);
        }
        updateState(animationScope, animationState);
        function1.invoke(animationScope);
    }

    public static final float getDurationScale(CoroutineContext coroutineContext) {
        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContext.get(Alignment.Companion.$$INSTANCE);
        float scaleFactor = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
        if (scaleFactor >= 0.0f) {
            return scaleFactor;
        }
        throw new IllegalStateException("negative scale factor");
    }

    /* renamed from: infiniteRepeatable-9IiC70o$default, reason: not valid java name */
    public static InfiniteRepeatableSpec m18infiniteRepeatable9IiC70o$default(DurationBasedAnimationSpec durationBasedAnimationSpec) {
        return new InfiniteRepeatableSpec(durationBasedAnimationSpec, 1, 0);
    }

    public static SpringSpec spring$default(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new SpringSpec(f, f2, obj);
    }

    public static TweenSpec tween$default(int i, int i2, Easing easing, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            easing = EasingKt.FastOutSlowInEasing;
        }
        return new TweenSpec(i, i2, easing);
    }

    public static final void updateState(AnimationScope animationScope, AnimationState animationState) {
        animationState.value$delegate.setValue(animationScope.value$delegate.getValue());
        AnimationVector animationVector = animationState.velocityVector;
        AnimationVector animationVector2 = animationScope.velocityVector;
        int size$animation_core_release = animationVector.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            animationVector.set$animation_core_release(animationVector2.get$animation_core_release(i), i);
        }
        animationState.finishedTimeNanos = animationScope.finishedTimeNanos;
        animationState.lastFrameTimeNanos = animationScope.lastFrameTimeNanos;
        animationState.isRunning = ((Boolean) animationScope.isRunning$delegate.getValue()).booleanValue();
    }

    public static final Object animate(float f, float f2, float f3, AnimationSpec animationSpec, Function2 function2, Continuation continuation) {
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        AnimationVector1D animationVector1D = new AnimationVector1D(new Float(f3).floatValue());
        Object animate = animate(new AnimationState(twoWayConverterImpl, f4, animationVector1D, 56), new TargetBasedAnimation(animationSpec, twoWayConverterImpl, f4, f5, animationVector1D), Long.MIN_VALUE, new Recomposer$effectJob$1$1(function2), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (animate != coroutineSingletons) {
            animate = unit;
        }
        return animate == coroutineSingletons ? animate : unit;
    }
}
