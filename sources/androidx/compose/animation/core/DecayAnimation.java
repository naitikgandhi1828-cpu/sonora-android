package androidx.compose.animation.core;

import androidx.compose.animation.AndroidFlingSpline;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.FlingCalculatorKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.emoji2.text.MetadataRepo;
import coil.util.Collections;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DecayAnimation implements Animation {
    public final MetadataRepo animationSpec;
    public final long durationNanos;
    public final AnimationVector endVelocity;
    public final Object initialValue;
    public final AnimationVector initialValueVector;
    public final AnimationVector initialVelocityVector;
    public final Object targetValue;
    public final TwoWayConverterImpl typeConverter;

    public DecayAnimation(DecayAnimationSpecImpl decayAnimationSpecImpl, TwoWayConverterImpl twoWayConverterImpl, Object obj, AnimationVector animationVector) {
        AnimationVector animationVector2 = animationVector;
        MetadataRepo metadataRepo = new MetadataRepo(decayAnimationSpecImpl.floatDecaySpec);
        this.animationSpec = metadataRepo;
        this.typeConverter = twoWayConverterImpl;
        this.initialValue = obj;
        AnimationVector animationVector3 = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
        this.initialValueVector = animationVector3;
        this.initialVelocityVector = AnimatableKt.copy(animationVector);
        if (((AnimationVector) metadataRepo.mTypeface) == null) {
            metadataRepo.mTypeface = animationVector3.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = (AnimationVector) metadataRepo.mTypeface;
        String str = "targetVector";
        if (animationVector4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetVector");
            throw null;
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        int i = 0;
        while (i < size$animation_core_release) {
            AnimationVector animationVector5 = (AnimationVector) metadataRepo.mTypeface;
            if (animationVector5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                throw null;
            }
            float f = animationVector3.get$animation_core_release(i);
            float f2 = animationVector2.get$animation_core_release(i);
            FlingCalculator flingCalculator = (FlingCalculator) ((DrawResult) metadataRepo.mMetadataList).block;
            double splineDeceleration = flingCalculator.getSplineDeceleration(f2);
            double d = FlingCalculatorKt.DecelerationRate;
            float f3 = flingCalculator.friction * flingCalculator.magicPhysicalCoefficient;
            animationVector5.set$animation_core_release((Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * splineDeceleration) * f3))) + f, i);
            i++;
            animationVector2 = animationVector;
            animationVector3 = animationVector3;
            str = str;
        }
        String str2 = str;
        AnimationVector animationVector6 = (AnimationVector) metadataRepo.mTypeface;
        if (animationVector6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
            throw null;
        }
        this.targetValue = twoWayConverterImpl.convertFromVector.invoke(animationVector6);
        MetadataRepo metadataRepo2 = this.animationSpec;
        AnimationVector animationVector7 = this.initialValueVector;
        if (((AnimationVector) metadataRepo2.mRootNode) == null) {
            metadataRepo2.mRootNode = animationVector7.newVector$animation_core_release();
        }
        AnimationVector animationVector8 = (AnimationVector) metadataRepo2.mRootNode;
        if (animationVector8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            throw null;
        }
        int size$animation_core_release2 = animationVector8.getSize$animation_core_release();
        long j = 0;
        for (int i2 = 0; i2 < size$animation_core_release2; i2++) {
            animationVector7.getClass();
            j = Math.max(j, ((long) (Math.exp(((FlingCalculator) ((DrawResult) metadataRepo2.mMetadataList).block).getSplineDeceleration(animationVector.get$animation_core_release(i2)) / (FlingCalculatorKt.DecelerationRate - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.durationNanos = j;
        AnimationVector copy = AnimatableKt.copy(this.animationSpec.getVelocityFromNanos(j, this.initialValueVector, animationVector));
        this.endVelocity = copy;
        int size$animation_core_release3 = copy.getSize$animation_core_release();
        for (int i3 = 0; i3 < size$animation_core_release3; i3++) {
            AnimationVector animationVector9 = this.endVelocity;
            float f4 = animationVector9.get$animation_core_release(i3);
            this.animationSpec.getClass();
            this.animationSpec.getClass();
            animationVector9.set$animation_core_release(Collections.coerceIn(f4, -0.0f, 0.0f), i3);
        }
    }

    @Override // androidx.compose.animation.core.Animation
    public final long getDurationNanos() {
        return this.durationNanos;
    }

    @Override // androidx.compose.animation.core.Animation
    public final Object getTargetValue() {
        return this.targetValue;
    }

    @Override // androidx.compose.animation.core.Animation
    public final TwoWayConverterImpl getTypeConverter() {
        return this.typeConverter;
    }

    @Override // androidx.compose.animation.core.Animation
    public final Object getValueFromNanos(long j) {
        if (isFinishedFromNanos(j)) {
            return this.targetValue;
        }
        Function1 function1 = this.typeConverter.convertFromVector;
        MetadataRepo metadataRepo = this.animationSpec;
        AnimationVector animationVector = (AnimationVector) metadataRepo.mEmojiCharArray;
        AnimationVector animationVector2 = this.initialValueVector;
        if (animationVector == null) {
            metadataRepo.mEmojiCharArray = animationVector2.newVector$animation_core_release();
        }
        AnimationVector animationVector3 = (AnimationVector) metadataRepo.mEmojiCharArray;
        String str = "valueVector";
        if (animationVector3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            throw null;
        }
        int size$animation_core_release = animationVector3.getSize$animation_core_release();
        int i = 0;
        while (i < size$animation_core_release) {
            AnimationVector animationVector4 = (AnimationVector) metadataRepo.mEmojiCharArray;
            if (animationVector4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                throw null;
            }
            float f = animationVector2.get$animation_core_release(i);
            long j2 = j / 1000000;
            FlingCalculator.FlingInfo flingInfo = ((FlingCalculator) ((DrawResult) metadataRepo.mMetadataList).block).flingInfo(this.initialVelocityVector.get$animation_core_release(i));
            String str2 = str;
            long j3 = flingInfo.duration;
            animationVector4.set$animation_core_release((Math.signum(flingInfo.initialVelocity) * flingInfo.distance * AndroidFlingSpline.flingPosition(j3 > 0 ? j2 / j3 : 1.0f).distanceCoefficient) + f, i);
            i++;
            str = str2;
        }
        String str3 = str;
        AnimationVector animationVector5 = (AnimationVector) metadataRepo.mEmojiCharArray;
        if (animationVector5 != null) {
            return function1.invoke(animationVector5);
        }
        Intrinsics.throwUninitializedPropertyAccessException(str3);
        throw null;
    }

    @Override // androidx.compose.animation.core.Animation
    public final AnimationVector getVelocityVectorFromNanos(long j) {
        if (isFinishedFromNanos(j)) {
            return this.endVelocity;
        }
        return this.animationSpec.getVelocityFromNanos(j, this.initialValueVector, this.initialVelocityVector);
    }

    @Override // androidx.compose.animation.core.Animation
    public final boolean isInfinite() {
        return false;
    }
}
