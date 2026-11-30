package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$reverseScope$1;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$invoke$$inlined$onDispose$1;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class Animatable$runAnimation$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ TargetBasedAnimation $animation;
    public final /* synthetic */ Function1 $block;
    public final /* synthetic */ Object $initialVelocity;
    public final /* synthetic */ long $startTime;
    public AnimationState L$0;
    public Ref$BooleanRef L$1;
    public int label;
    public final /* synthetic */ Animatable this$0;

    /* renamed from: androidx.compose.animation.core.Animatable$runAnimation$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ Object $block;
        public final /* synthetic */ Object $clampingNeeded;
        public final /* synthetic */ Object $endState;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
            super(1);
            this.$r8$classId = i;
            this.this$0 = obj;
            this.$endState = obj2;
            this.$block = obj3;
            this.$clampingNeeded = obj4;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean z;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    AnimationScope animationScope = (AnimationScope) obj;
                    Animatable animatable = (Animatable) this.this$0;
                    AnimatableKt.updateState(animationScope, animatable.internalState);
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.value$delegate;
                    Object access$clampToBounds = Animatable.access$clampToBounds(animatable, parcelableSnapshotMutableState.getValue());
                    boolean areEqual = Intrinsics.areEqual(access$clampToBounds, parcelableSnapshotMutableState.getValue());
                    Function1 function1 = (Function1) this.$block;
                    if (!areEqual) {
                        animatable.internalState.value$delegate.setValue(access$clampToBounds);
                        ((AnimationState) this.$endState).value$delegate.setValue(access$clampToBounds);
                        if (function1 != null) {
                            function1.invoke(animatable);
                        }
                        animationScope.cancelAnimation();
                        ((Ref$BooleanRef) this.$clampingNeeded).element = true;
                    } else if (function1 != null) {
                        function1.invoke(animatable);
                    }
                    return Unit.INSTANCE;
                case 1:
                    long longValue = ((Number) obj).longValue();
                    State state = (State) ((MutableState) this.this$0).getValue();
                    long longValue2 = state != null ? ((Number) state.getValue()).longValue() : longValue;
                    InfiniteTransition infiniteTransition = (InfiniteTransition) this.$endState;
                    long j = infiniteTransition.startTimeNanos;
                    MutableVector mutableVector = infiniteTransition._animations;
                    CoroutineScope coroutineScope = (CoroutineScope) this.$clampingNeeded;
                    int i = 0;
                    Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.$block;
                    if (j == Long.MIN_VALUE || ref$FloatRef.element != AnimatableKt.getDurationScale(coroutineScope.getCoroutineContext())) {
                        infiniteTransition.startTimeNanos = longValue;
                        int i2 = mutableVector.size;
                        if (i2 > 0) {
                            Object[] objArr = mutableVector.content;
                            int i3 = 0;
                            do {
                                ((InfiniteTransition.TransitionAnimationState) objArr[i3]).startOnTheNextFrame = true;
                                i3++;
                            } while (i3 < i2);
                        }
                        ref$FloatRef.element = AnimatableKt.getDurationScale(coroutineScope.getCoroutineContext());
                    }
                    float f = ref$FloatRef.element;
                    if (f == 0.0f) {
                        int i4 = mutableVector.size;
                        if (i4 > 0) {
                            Object[] objArr2 = mutableVector.content;
                            do {
                                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) objArr2[i];
                                transitionAnimationState.value$delegate.setValue(transitionAnimationState.animation.mutableTargetValue);
                                transitionAnimationState.startOnTheNextFrame = true;
                                i++;
                            } while (i < i4);
                        }
                    } else {
                        long j2 = (long) ((longValue2 - infiniteTransition.startTimeNanos) / f);
                        int i5 = mutableVector.size;
                        if (i5 > 0) {
                            Object[] objArr3 = mutableVector.content;
                            z = true;
                            int i6 = 0;
                            do {
                                InfiniteTransition.TransitionAnimationState transitionAnimationState2 = (InfiniteTransition.TransitionAnimationState) objArr3[i6];
                                if (!transitionAnimationState2.isFinished) {
                                    InfiniteTransition.this.refreshChildNeeded$delegate.setValue(Boolean.FALSE);
                                    if (transitionAnimationState2.startOnTheNextFrame) {
                                        transitionAnimationState2.startOnTheNextFrame = false;
                                        transitionAnimationState2.playTimeNanosOffset = j2;
                                    }
                                    long j3 = j2 - transitionAnimationState2.playTimeNanosOffset;
                                    transitionAnimationState2.value$delegate.setValue(transitionAnimationState2.animation.getValueFromNanos(j3));
                                    transitionAnimationState2.isFinished = transitionAnimationState2.animation.isFinishedFromNanos(j3);
                                }
                                if (!transitionAnimationState2.isFinished) {
                                    z = false;
                                }
                                i6++;
                            } while (i6 < i5);
                        } else {
                            z = true;
                        }
                        infiniteTransition.isRunning$delegate.setValue(Boolean.valueOf(!z));
                    }
                    return Unit.INSTANCE;
                case 2:
                    AnimationScope animationScope2 = (AnimationScope) obj;
                    float floatValue = ((Number) animationScope2.value$delegate.getValue()).floatValue();
                    Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) this.this$0;
                    float f2 = floatValue - ref$FloatRef2.element;
                    float scrollBy = ((ScrollingLogic$doFlingAnimation$2$reverseScope$1) this.$endState).scrollBy(f2);
                    ref$FloatRef2.element = ((Number) animationScope2.value$delegate.getValue()).floatValue();
                    ((Ref$FloatRef) this.$block).element = ((Number) animationScope2.typeConverter.convertFromVector.invoke(animationScope2.velocityVector)).floatValue();
                    if (Math.abs(f2 - scrollBy) > 0.5f) {
                        animationScope2.cancelAnimation();
                    }
                    ((DefaultFlingBehavior) this.$clampingNeeded).getClass();
                    return Unit.INSTANCE;
                default:
                    LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.this$0;
                    if (legacyTextFieldState.getHasFocus()) {
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(legacyTextFieldState.processor, legacyTextFieldState.onValueChange, ref$ObjectRef, 12);
                        TextInputService textInputService = (TextInputService) this.$endState;
                        PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
                        platformTextInputService.startInput((TextFieldValue) this.$block, (ImeOptions) this.$clampingNeeded, appBarKt$settleAppBar$2, legacyTextFieldState.onImeActionPerformed);
                        TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
                        textInputService._currentInputSession.set(textInputSession);
                        ref$ObjectRef.element = textInputSession;
                        legacyTextFieldState.inputSession = textInputSession;
                    }
                    return new CoreTextFieldKt$CoreTextField$4$1$invoke$$inlined$onDispose$1();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Animatable$runAnimation$2(Animatable animatable, Object obj, TargetBasedAnimation targetBasedAnimation, long j, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.this$0 = animatable;
        this.$initialVelocity = obj;
        this.$animation = targetBasedAnimation;
        this.$startTime = j;
        this.$block = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TargetBasedAnimation targetBasedAnimation = this.$animation;
        return new Animatable$runAnimation$2(this.this$0, this.$initialVelocity, targetBasedAnimation, this.$startTime, this.$block, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$BooleanRef ref$BooleanRef;
        AnimationState animationState;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        Animatable animatable = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                animatable.internalState.velocityVector = (AnimationVector) animatable.typeConverter.convertToVector.invoke(this.$initialVelocity);
                TargetBasedAnimation targetBasedAnimation = this.$animation;
                animatable.targetValue$delegate.setValue(targetBasedAnimation.mutableTargetValue);
                animatable.isRunning$delegate.setValue(Boolean.TRUE);
                AnimationState animationState2 = animatable.internalState;
                AnimationState animationState3 = new AnimationState(animationState2.typeConverter, animationState2.value$delegate.getValue(), AnimatableKt.copy(animationState2.velocityVector), animationState2.lastFrameTimeNanos, Long.MIN_VALUE, animationState2.isRunning);
                Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                long j = this.$startTime;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(animatable, animationState3, this.$block, ref$BooleanRef2, 0);
                this.L$0 = animationState3;
                this.L$1 = ref$BooleanRef2;
                this.label = 1;
                if (AnimatableKt.animate(animationState3, targetBasedAnimation, j, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$BooleanRef = ref$BooleanRef2;
                animationState = animationState3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$BooleanRef = this.L$1;
                animationState = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!ref$BooleanRef.element) {
                i2 = 2;
            }
            Animatable.access$endAnimation(animatable);
            return new AnimationResult(i2, animationState);
        } catch (CancellationException e) {
            Animatable.access$endAnimation(animatable);
            throw e;
        }
    }
}
