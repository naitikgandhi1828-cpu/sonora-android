package androidx.compose.animation.core;

import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.lifecycle.ViewModelProvider;
import coil.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VectorizedKeyframesSpec implements VectorizedDurationBasedAnimationSpec {
    public ViewModelProvider arcSpline;
    public final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 defaultEasing;
    public final int durationMillis;
    public final MutableIntObjectMap keyframes;
    public AnimationVector lastInitialValue;
    public AnimationVector lastTargetValue;
    public int[] modes;
    public float[] posArray;
    public float[] slopeArray;
    public float[] times;
    public final MutableIntList timestamps;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public VectorizedKeyframesSpec(MutableIntList mutableIntList, MutableIntObjectMap mutableIntObjectMap, int i, ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) {
        this.timestamps = mutableIntList;
        this.keyframes = mutableIntObjectMap;
        this.durationMillis = i;
        this.defaultEasing = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
    }

    public final int findEntryForTimeMillis(int i) {
        int i2;
        MutableIntList mutableIntList = this.timestamps;
        int i3 = mutableIntList._size;
        if (i3 < 0) {
            throw new IllegalArgumentException("fromIndex(0) > toIndex(" + i3 + ')');
        }
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = mutableIntList.get(i2);
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = -(i5 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public final int getDelayMillis() {
        return 0;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final float getEasedTimeFromIndex(int i, int i2, boolean z) {
        Easing easing;
        float f;
        MutableIntList mutableIntList = this.timestamps;
        if (i >= mutableIntList._size - 1) {
            f = i2;
        } else {
            int i3 = mutableIntList.get(i);
            int i4 = mutableIntList.get(i + 1);
            if (i2 != i3) {
                int i5 = i4 - i3;
                VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) this.keyframes.get(i3);
                if (vectorizedKeyframeSpecElementInfo == null || (easing = vectorizedKeyframeSpecElementInfo.easing) == null) {
                    easing = this.defaultEasing;
                }
                float f2 = i5;
                float transform = easing.transform((i2 - i3) / f2);
                return z ? transform : ((f2 * transform) + i3) / 1000;
            }
            f = i3;
        }
        return f / 1000;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int i;
        AnimationVector animationVector4 = animationVector;
        AnimationVector animationVector5 = animationVector2;
        int i2 = 1;
        int i3 = 0;
        int i4 = this.durationMillis;
        int coerceIn = (int) Collections.coerceIn((j / 1000000) - 0, 0L, i4);
        MutableIntObjectMap mutableIntObjectMap = this.keyframes;
        if (mutableIntObjectMap.contains(coerceIn)) {
            Object obj = mutableIntObjectMap.get(coerceIn);
            Intrinsics.checkNotNull(obj);
            return ((VectorizedKeyframeSpecElementInfo) obj).vectorValue;
        }
        if (coerceIn >= i4) {
            return animationVector5;
        }
        if (coerceIn <= 0) {
            return animationVector4;
        }
        init(animationVector4, animationVector5, animationVector3);
        if (this.arcSpline == null) {
            int findEntryForTimeMillis = findEntryForTimeMillis(coerceIn);
            float easedTimeFromIndex = getEasedTimeFromIndex(findEntryForTimeMillis, coerceIn, true);
            MutableIntList mutableIntList = this.timestamps;
            int i5 = mutableIntList.get(findEntryForTimeMillis);
            if (mutableIntObjectMap.contains(i5)) {
                Object obj2 = mutableIntObjectMap.get(i5);
                Intrinsics.checkNotNull(obj2);
                animationVector4 = ((VectorizedKeyframeSpecElementInfo) obj2).vectorValue;
            }
            int i6 = mutableIntList.get(findEntryForTimeMillis + 1);
            if (mutableIntObjectMap.contains(i6)) {
                Object obj3 = mutableIntObjectMap.get(i6);
                Intrinsics.checkNotNull(obj3);
                animationVector5 = ((VectorizedKeyframeSpecElementInfo) obj3).vectorValue;
            }
            AnimationVector animationVector6 = this.valueVector;
            if (animationVector6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                throw null;
            }
            int size$animation_core_release = animationVector6.getSize$animation_core_release();
            for (int i7 = 0; i7 < size$animation_core_release; i7++) {
                AnimationVector animationVector7 = this.valueVector;
                if (animationVector7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                    throw null;
                }
                float f = animationVector4.get$animation_core_release(i7);
                float f2 = animationVector5.get$animation_core_release(i7);
                TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
                animationVector7.set$animation_core_release((f2 * easedTimeFromIndex) + ((1 - easedTimeFromIndex) * f), i7);
            }
            AnimationVector animationVector8 = this.valueVector;
            if (animationVector8 != null) {
                return animationVector8;
            }
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            throw null;
        }
        float easedTimeFromIndex2 = getEasedTimeFromIndex(findEntryForTimeMillis(coerceIn), coerceIn, false);
        ViewModelProvider viewModelProvider = this.arcSpline;
        if (viewModelProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arcSpline");
            throw null;
        }
        float[] fArr = this.posArray;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("posArray");
            throw null;
        }
        ArcSpline$Arc[][] arcSpline$ArcArr = (ArcSpline$Arc[][]) viewModelProvider.impl;
        float f3 = arcSpline$ArcArr[0][0].time1;
        if (easedTimeFromIndex2 < f3 || easedTimeFromIndex2 > arcSpline$ArcArr[arcSpline$ArcArr.length - 1][0].time2) {
            if (easedTimeFromIndex2 > arcSpline$ArcArr[arcSpline$ArcArr.length - 1][0].time2) {
                i = arcSpline$ArcArr.length - 1;
                f3 = arcSpline$ArcArr[arcSpline$ArcArr.length - 1][0].time2;
            } else {
                i = 0;
            }
            float f4 = easedTimeFromIndex2 - f3;
            int i8 = 0;
            int i9 = 0;
            while (i8 < fArr.length) {
                ArcSpline$Arc arcSpline$Arc = arcSpline$ArcArr[i][i9];
                if (arcSpline$Arc.isLinear) {
                    float f5 = arcSpline$Arc.time1;
                    float f6 = arcSpline$Arc.oneOverDeltaTime;
                    float f7 = arcSpline$Arc.x2;
                    float f8 = arcSpline$Arc.x1;
                    fArr[i8] = (arcSpline$Arc.ellipseCenterX * f4) + Scale$$ExternalSyntheticOutline0.m(f7, f8, (f3 - f5) * f6, f8);
                    float f9 = (f3 - f5) * f6;
                    float f10 = arcSpline$Arc.y2;
                    float f11 = arcSpline$Arc.y1;
                    fArr[i8 + 1] = (arcSpline$Arc.ellipseCenterY * f4) + Scale$$ExternalSyntheticOutline0.m(f10, f11, f9, f11);
                } else {
                    arcSpline$Arc.setPoint(f3);
                    ArcSpline$Arc arcSpline$Arc2 = arcSpline$ArcArr[i][i9];
                    fArr[i8] = (arcSpline$Arc2.calcDX() * f4) + (arcSpline$Arc2.ellipseA * arcSpline$Arc2.tmpSinAngle) + arcSpline$Arc2.ellipseCenterX;
                    ArcSpline$Arc arcSpline$Arc3 = arcSpline$ArcArr[i][i9];
                    fArr[i8 + 1] = (arcSpline$Arc3.calcDY() * f4) + (arcSpline$Arc3.ellipseB * arcSpline$Arc3.tmpCosAngle) + arcSpline$Arc3.ellipseCenterY;
                }
                i8 += 2;
                i9++;
            }
        } else {
            int length = arcSpline$ArcArr.length;
            int i10 = 0;
            boolean z = false;
            while (i10 < length) {
                int i11 = i3;
                int i12 = i11;
                while (i11 < fArr.length) {
                    ArcSpline$Arc arcSpline$Arc4 = arcSpline$ArcArr[i10][i12];
                    if (easedTimeFromIndex2 <= arcSpline$Arc4.time2) {
                        if (arcSpline$Arc4.isLinear) {
                            float f12 = arcSpline$Arc4.time1;
                            float f13 = arcSpline$Arc4.oneOverDeltaTime;
                            float f14 = arcSpline$Arc4.x2;
                            float f15 = arcSpline$Arc4.x1;
                            fArr[i11] = Scale$$ExternalSyntheticOutline0.m(f14, f15, (easedTimeFromIndex2 - f12) * f13, f15);
                            float f16 = (easedTimeFromIndex2 - f12) * f13;
                            float f17 = arcSpline$Arc4.y2;
                            float f18 = arcSpline$Arc4.y1;
                            fArr[i11 + 1] = Scale$$ExternalSyntheticOutline0.m(f17, f18, f16, f18);
                        } else {
                            arcSpline$Arc4.setPoint(easedTimeFromIndex2);
                            ArcSpline$Arc arcSpline$Arc5 = arcSpline$ArcArr[i10][i12];
                            fArr[i11] = (arcSpline$Arc5.ellipseA * arcSpline$Arc5.tmpSinAngle) + arcSpline$Arc5.ellipseCenterX;
                            fArr[i11 + 1] = (arcSpline$Arc5.ellipseB * arcSpline$Arc5.tmpCosAngle) + arcSpline$Arc5.ellipseCenterY;
                        }
                        z = true;
                    }
                    i11 += 2;
                    i2 = 1;
                    i12++;
                }
                if (z) {
                    break;
                }
                i10 += i2;
                i3 = 0;
            }
        }
        float[] fArr2 = this.posArray;
        if (fArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("posArray");
            throw null;
        }
        int length2 = fArr2.length;
        for (int i13 = 0; i13 < length2; i13++) {
            AnimationVector animationVector9 = this.valueVector;
            if (animationVector9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                throw null;
            }
            float[] fArr3 = this.posArray;
            if (fArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("posArray");
                throw null;
            }
            animationVector9.set$animation_core_release(fArr3[i13], i13);
        }
        AnimationVector animationVector10 = this.valueVector;
        if (animationVector10 != null) {
            return animationVector10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int i = 0;
        long coerceIn = Collections.coerceIn((j / 1000000) - 0, 0L, this.durationMillis);
        if (coerceIn < 0) {
            return animationVector3;
        }
        init(animationVector, animationVector2, animationVector3);
        if (this.arcSpline == null) {
            AnimationVector valueFromNanos = getValueFromNanos((coerceIn - 1) * 1000000, animationVector, animationVector2, animationVector3);
            AnimationVector valueFromNanos2 = getValueFromNanos(coerceIn * 1000000, animationVector, animationVector2, animationVector3);
            int size$animation_core_release = valueFromNanos.getSize$animation_core_release();
            while (i < size$animation_core_release) {
                AnimationVector animationVector4 = this.velocityVector;
                if (animationVector4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                    throw null;
                }
                animationVector4.set$animation_core_release((valueFromNanos.get$animation_core_release(i) - valueFromNanos2.get$animation_core_release(i)) * 1000.0f, i);
                i++;
            }
            AnimationVector animationVector5 = this.velocityVector;
            if (animationVector5 != null) {
                return animationVector5;
            }
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            throw null;
        }
        int i2 = (int) coerceIn;
        float easedTimeFromIndex = getEasedTimeFromIndex(findEntryForTimeMillis(i2), i2, false);
        ViewModelProvider viewModelProvider = this.arcSpline;
        if (viewModelProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arcSpline");
            throw null;
        }
        float[] fArr = this.slopeArray;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slopeArray");
            throw null;
        }
        ArcSpline$Arc[][] arcSpline$ArcArr = (ArcSpline$Arc[][]) viewModelProvider.impl;
        float f = arcSpline$ArcArr[0][0].time1;
        if (easedTimeFromIndex < f) {
            easedTimeFromIndex = f;
        } else if (easedTimeFromIndex > arcSpline$ArcArr[arcSpline$ArcArr.length - 1][0].time2) {
            easedTimeFromIndex = arcSpline$ArcArr[arcSpline$ArcArr.length - 1][0].time2;
        }
        int length = arcSpline$ArcArr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < fArr.length) {
                ArcSpline$Arc arcSpline$Arc = arcSpline$ArcArr[i3][i5];
                if (easedTimeFromIndex <= arcSpline$Arc.time2) {
                    if (arcSpline$Arc.isLinear) {
                        fArr[i4] = arcSpline$Arc.ellipseCenterX;
                        fArr[i4 + 1] = arcSpline$Arc.ellipseCenterY;
                    } else {
                        arcSpline$Arc.setPoint(easedTimeFromIndex);
                        fArr[i4] = arcSpline$ArcArr[i3][i5].calcDX();
                        fArr[i4 + 1] = arcSpline$ArcArr[i3][i5].calcDY();
                    }
                    z = true;
                }
                i4 += 2;
                i5++;
            }
            if (z) {
                break;
            }
        }
        float[] fArr2 = this.slopeArray;
        if (fArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slopeArray");
            throw null;
        }
        int length2 = fArr2.length;
        while (i < length2) {
            AnimationVector animationVector6 = this.velocityVector;
            if (animationVector6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                throw null;
            }
            float[] fArr3 = this.slopeArray;
            if (fArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slopeArray");
                throw null;
            }
            animationVector6.set$animation_core_release(fArr3[i], i);
            i++;
        }
        AnimationVector animationVector7 = this.velocityVector;
        if (animationVector7 != null) {
            return animationVector7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        throw null;
    }

    public final void init(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        float[] fArr;
        float[] fArr2;
        boolean z = this.arcSpline != null;
        AnimationVector animationVector4 = this.valueVector;
        MutableIntObjectMap mutableIntObjectMap = this.keyframes;
        MutableIntList mutableIntList = this.timestamps;
        if (animationVector4 == null) {
            this.valueVector = animationVector.newVector$animation_core_release();
            this.velocityVector = animationVector3.newVector$animation_core_release();
            int i = mutableIntList._size;
            float[] fArr3 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr3[i2] = mutableIntList.get(i2) / 1000;
            }
            this.times = fArr3;
            int i3 = mutableIntList._size;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) mutableIntObjectMap.get(mutableIntList.get(i4));
                int i5 = vectorizedKeyframeSpecElementInfo != null ? vectorizedKeyframeSpecElementInfo.arcMode : 0;
                if (i5 != 0) {
                    z = true;
                }
                iArr[i4] = i5;
            }
            this.modes = iArr;
        }
        if (z) {
            if (this.arcSpline != null) {
                AnimationVector animationVector5 = this.lastInitialValue;
                if (animationVector5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastInitialValue");
                    throw null;
                }
                if (animationVector5.equals(animationVector)) {
                    AnimationVector animationVector6 = this.lastTargetValue;
                    if (animationVector6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastTargetValue");
                        throw null;
                    }
                    if (animationVector6.equals(animationVector2)) {
                        return;
                    }
                }
            }
            this.lastInitialValue = animationVector;
            this.lastTargetValue = animationVector2;
            int size$animation_core_release = animationVector.getSize$animation_core_release() + (animationVector.getSize$animation_core_release() % 2);
            this.posArray = new float[size$animation_core_release];
            this.slopeArray = new float[size$animation_core_release];
            int i6 = mutableIntList._size;
            float[][] fArr4 = new float[i6][];
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = mutableIntList.get(i7);
                if (i8 != 0) {
                    if (i8 != this.durationMillis) {
                        fArr = new float[size$animation_core_release];
                        Object obj = mutableIntObjectMap.get(i8);
                        Intrinsics.checkNotNull(obj);
                        VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo2 = (VectorizedKeyframeSpecElementInfo) obj;
                        for (int i9 = 0; i9 < size$animation_core_release; i9++) {
                            fArr[i9] = vectorizedKeyframeSpecElementInfo2.vectorValue.get$animation_core_release(i9);
                        }
                    } else if (mutableIntObjectMap.contains(i8)) {
                        fArr = new float[size$animation_core_release];
                        Object obj2 = mutableIntObjectMap.get(i8);
                        Intrinsics.checkNotNull(obj2);
                        VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo3 = (VectorizedKeyframeSpecElementInfo) obj2;
                        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
                            fArr[i10] = vectorizedKeyframeSpecElementInfo3.vectorValue.get$animation_core_release(i10);
                        }
                    } else {
                        fArr2 = new float[size$animation_core_release];
                        for (int i11 = 0; i11 < size$animation_core_release; i11++) {
                            fArr2[i11] = animationVector2.get$animation_core_release(i11);
                        }
                    }
                    fArr2 = fArr;
                } else if (mutableIntObjectMap.contains(i8)) {
                    fArr = new float[size$animation_core_release];
                    Object obj3 = mutableIntObjectMap.get(i8);
                    Intrinsics.checkNotNull(obj3);
                    VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo4 = (VectorizedKeyframeSpecElementInfo) obj3;
                    for (int i12 = 0; i12 < size$animation_core_release; i12++) {
                        fArr[i12] = vectorizedKeyframeSpecElementInfo4.vectorValue.get$animation_core_release(i12);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size$animation_core_release];
                    for (int i13 = 0; i13 < size$animation_core_release; i13++) {
                        fArr2[i13] = animationVector.get$animation_core_release(i13);
                    }
                }
                fArr4[i7] = fArr2;
            }
            int[] iArr2 = this.modes;
            if (iArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modes");
                throw null;
            }
            float[] fArr5 = this.times;
            if (fArr5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("times");
                throw null;
            }
            this.arcSpline = new ViewModelProvider(iArr2, fArr5, fArr4);
        }
    }
}
