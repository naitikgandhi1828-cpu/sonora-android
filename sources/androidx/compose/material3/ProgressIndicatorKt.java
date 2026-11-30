package androidx.compose.material3;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ImageKt$Image$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt$Surface$1;
import androidx.compose.material3.tokens.ProgressIndicatorTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class ProgressIndicatorKt {
    public static final CubicBezierEasing CircularEasing;
    public static final float CircularIndicatorDiameter;
    public static final float SemanticsBoundsPadding;

    static {
        float f = 10;
        SemanticsBoundsPadding = f;
        OffsetKt.m92paddingVpY3zN4$default(SemanticsModifierKt.semantics(LayoutIdKt.layout(Modifier.Companion.$$INSTANCE, SliderDefaults$Track$5.INSTANCE$3), true, SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$6), 0.0f, f, 1);
        CircularIndicatorDiameter = ProgressIndicatorTokens.Size - (ProgressIndicatorTokens.TrackThickness * 2);
        new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);
        new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
        new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);
        new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);
        CircularEasing = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x019c, code lost:
    
        if (r39.changed(r5) == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d8  */
    /* renamed from: CircularProgressIndicator-LxG7B9w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m217CircularProgressIndicatorLxG7B9w(final Modifier modifier, final long j, final float f, long j2, int i, ComposerImpl composerImpl, final int i2, final int i3) {
        int i4;
        long j3;
        int i5;
        long j4;
        Stroke stroke;
        boolean z;
        boolean changedInstance;
        Object rememberedValue;
        long j5;
        int i6;
        Modifier modifier2;
        final long j6;
        final int i7;
        int i8;
        composerImpl.startRestartGroup(-115871647);
        if ((i2 & 6) == 0) {
            i4 = (composerImpl.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl.changed(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl.changed(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                j3 = j2;
                if (composerImpl.changed(j3)) {
                    i8 = 2048;
                    i4 |= i8;
                }
            } else {
                j3 = j2;
            }
            i8 = 1024;
            i4 |= i8;
        } else {
            j3 = j2;
        }
        int i9 = i4 | 24576;
        if ((i9 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i7 = i;
            j6 = j3;
        } else {
            composerImpl.startDefaults();
            if ((i2 & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i3 & 8) != 0) {
                    int i10 = ProgressIndicatorDefaults.CircularIndeterminateStrokeCap;
                    j3 = Color.Transparent;
                    i9 &= -7169;
                }
                i5 = ProgressIndicatorDefaults.CircularIndeterminateStrokeCap;
            } else {
                composerImpl.skipToGroupEnd();
                if ((i3 & 8) != 0) {
                    i9 &= -7169;
                }
                i5 = i;
            }
            long j7 = j3;
            int i11 = i9;
            composerImpl.endDefaults();
            Stroke stroke2 = new Stroke(((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo59toPx0680j_4(f), 0.0f, i5, 0, null, 26);
            Object rememberedValue2 = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue2 == obj) {
                rememberedValue2 = new InfiniteTransition();
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            InfiniteTransition infiniteTransition = (InfiniteTransition) rememberedValue2;
            infiniteTransition.run$animation_core_release(0, composerImpl);
            TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.IntToVector;
            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 = EasingKt.LinearEasing;
            final InfiniteTransition.TransitionAnimationState animateValue = AnimatableKt.animateValue(infiniteTransition, 0, 5, twoWayConverterImpl, AnimatableKt.m18infiniteRepeatable9IiC70o$default(AnimatableKt.tween$default(6660, 0, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, 2)), null, composerImpl, 33208, 16);
            final InfiniteTransition.TransitionAnimationState animateFloat = AnimatableKt.animateFloat(infiniteTransition, 286.0f, AnimatableKt.m18infiniteRepeatable9IiC70o$default(AnimatableKt.tween$default(1332, 0, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, 2)), composerImpl);
            KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = new KeyframesSpec.KeyframesSpecConfig();
            keyframesSpecConfig.durationMillis = 1332;
            KeyframesSpec.KeyframeEntity at = keyframesSpecConfig.at(Float.valueOf(0.0f), 0);
            CubicBezierEasing cubicBezierEasing = CircularEasing;
            at.easing = cubicBezierEasing;
            keyframesSpecConfig.at(Float.valueOf(290.0f), 666);
            final InfiniteTransition.TransitionAnimationState animateFloat2 = AnimatableKt.animateFloat(infiniteTransition, 290.0f, AnimatableKt.m18infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig)), composerImpl);
            KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig2 = new KeyframesSpec.KeyframesSpecConfig();
            keyframesSpecConfig2.durationMillis = 1332;
            keyframesSpecConfig2.at(Float.valueOf(0.0f), 666).easing = cubicBezierEasing;
            keyframesSpecConfig2.at(Float.valueOf(290.0f), keyframesSpecConfig2.durationMillis);
            final InfiniteTransition.TransitionAnimationState animateFloat3 = AnimatableKt.animateFloat(infiniteTransition, 290.0f, AnimatableKt.m18infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig2)), composerImpl);
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(SemanticsModifierKt.semantics(modifier, true, ImageKt$Image$1.AnonymousClass1.INSTANCE$3), CircularIndicatorDiameter);
            if (((i11 & 7168) ^ 3072) > 2048) {
                j4 = j7;
            } else {
                j4 = j7;
            }
            if ((i11 & 3072) != 2048) {
                stroke = stroke2;
                z = false;
                changedInstance = ((i11 & 896) != 256) | z | composerImpl.changedInstance(stroke) | composerImpl.changed(animateValue) | composerImpl.changed(animateFloat2) | composerImpl.changed(animateFloat3) | composerImpl.changed(animateFloat) | ((((i11 & 112) ^ 48) <= 32 && composerImpl.changed(j)) || (i11 & 48) == 32);
                rememberedValue = composerImpl.rememberedValue();
                if (!changedInstance || rememberedValue == obj) {
                    final long j8 = j4;
                    j5 = j4;
                    final Stroke stroke3 = stroke;
                    i6 = 0;
                    modifier2 = m103size3ABfNKs;
                    Object obj2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            float f2;
                            DrawScope drawScope = (DrawScope) obj3;
                            Stroke stroke4 = stroke3;
                            ProgressIndicatorKt.m218drawCircularIndicator42QJj7c(drawScope, 0.0f, 360.0f, j8, stroke4);
                            float floatValue = (((Number) animateValue.value$delegate.getValue()).floatValue() * 216.0f) % 360.0f;
                            float floatValue2 = ((Number) animateFloat2.value$delegate.getValue()).floatValue();
                            InfiniteTransition.TransitionAnimationState transitionAnimationState = animateFloat3;
                            float abs = Math.abs(floatValue2 - ((Number) transitionAnimationState.value$delegate.getValue()).floatValue());
                            float floatValue3 = ((Number) transitionAnimationState.value$delegate.getValue()).floatValue() + ((Number) animateFloat.value$delegate.getValue()).floatValue() + (floatValue - 90.0f);
                            if (ColorKt.m327equalsimpl0$3(stroke4.cap, 0)) {
                                f2 = 0.0f;
                            } else {
                                f2 = ((f / (ProgressIndicatorKt.CircularIndicatorDiameter / 2)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.m218drawCircularIndicator42QJj7c(drawScope, f2 + floatValue3, Math.max(abs, 0.1f), j, stroke4);
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(obj2);
                    rememberedValue = obj2;
                } else {
                    modifier2 = m103size3ABfNKs;
                    j5 = j4;
                    i6 = 0;
                }
                ImageKt.Canvas(modifier2, (Function1) rememberedValue, composerImpl, i6);
                j6 = j5;
                i7 = i5;
            }
            z = true;
            stroke = stroke2;
            changedInstance = ((i11 & 896) != 256) | z | composerImpl.changedInstance(stroke) | composerImpl.changed(animateValue) | composerImpl.changed(animateFloat2) | composerImpl.changed(animateFloat3) | composerImpl.changed(animateFloat) | ((((i11 & 112) ^ 48) <= 32 && composerImpl.changed(j)) || (i11 & 48) == 32);
            rememberedValue = composerImpl.rememberedValue();
            if (changedInstance) {
            }
            final long j82 = j4;
            j5 = j4;
            final Stroke stroke32 = stroke;
            i6 = 0;
            modifier2 = m103size3ABfNKs;
            Object obj22 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    float f2;
                    DrawScope drawScope = (DrawScope) obj3;
                    Stroke stroke4 = stroke32;
                    ProgressIndicatorKt.m218drawCircularIndicator42QJj7c(drawScope, 0.0f, 360.0f, j82, stroke4);
                    float floatValue = (((Number) animateValue.value$delegate.getValue()).floatValue() * 216.0f) % 360.0f;
                    float floatValue2 = ((Number) animateFloat2.value$delegate.getValue()).floatValue();
                    InfiniteTransition.TransitionAnimationState transitionAnimationState = animateFloat3;
                    float abs = Math.abs(floatValue2 - ((Number) transitionAnimationState.value$delegate.getValue()).floatValue());
                    float floatValue3 = ((Number) transitionAnimationState.value$delegate.getValue()).floatValue() + ((Number) animateFloat.value$delegate.getValue()).floatValue() + (floatValue - 90.0f);
                    if (ColorKt.m327equalsimpl0$3(stroke4.cap, 0)) {
                        f2 = 0.0f;
                    } else {
                        f2 = ((f / (ProgressIndicatorKt.CircularIndicatorDiameter / 2)) * 57.29578f) / 2.0f;
                    }
                    ProgressIndicatorKt.m218drawCircularIndicator42QJj7c(drawScope, f2 + floatValue3, Math.max(abs, 0.1f), j, stroke4);
                    return Unit.INSTANCE;
                }
            };
            composerImpl.updateRememberedValue(obj22);
            rememberedValue = obj22;
            ImageKt.Canvas(modifier2, (Function1) rememberedValue, composerImpl, i6);
            j6 = j5;
            i7 = i5;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    float f2 = f;
                    ProgressIndicatorKt.m217CircularProgressIndicatorLxG7B9w(Modifier.this, j, f2, j6, i7, (ComposerImpl) obj3, updateChangedFlags, i3);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: drawCircularIndicator-42QJj7c, reason: not valid java name */
    public static final void m218drawCircularIndicator42QJj7c(DrawScope drawScope, float f, float f2, long j, Stroke stroke) {
        float f3 = 2;
        float f4 = stroke.width / f3;
        float m294getWidthimpl = Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc()) - (f3 * f4);
        drawScope.mo366drawArcyD3GUKo(j, f, f2, TsUtil.Offset(f4, f4), FragmentManager$FragmentIntentSenderContract.Size(m294getWidthimpl, m294getWidthimpl), (r25 & 64) != 0 ? 1.0f : 0.0f, stroke, null, 3);
    }
}
