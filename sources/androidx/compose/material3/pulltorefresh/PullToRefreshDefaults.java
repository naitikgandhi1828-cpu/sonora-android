package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.Scale;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PullToRefreshDefaults {
    public static final PullToRefreshDefaults INSTANCE = new PullToRefreshDefaults();
    public static final RoundedCornerShape shape = RoundedCornerShapeKt.CircleShape;
    public static final float PositionalThreshold = 80;
    public static final float Elevation = ElevationTokens.Level2;

    /* renamed from: Indicator-2poqoh4, reason: not valid java name */
    public final void m233Indicator2poqoh4(final PullToRefreshState pullToRefreshState, final boolean z, final Modifier modifier, long j, long j2, float f, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        long j3;
        long j4;
        int i4;
        float f2;
        long j5;
        long j6;
        final float f3;
        int i5;
        int i6;
        composerImpl.startRestartGroup(-1076870256);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(pullToRefreshState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j3 = j;
                if (composerImpl.changed(j3)) {
                    i6 = 2048;
                    i3 |= i6;
                }
            } else {
                j3 = j;
            }
            i6 = 1024;
            i3 |= i6;
        } else {
            j3 = j;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j4 = j2;
                if (composerImpl.changed(j4)) {
                    i5 = 16384;
                    i3 |= i5;
                }
            } else {
                j4 = j2;
            }
            i5 = 8192;
            i3 |= i5;
        } else {
            j4 = j2;
        }
        if ((196608 & i) == 0) {
            i3 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerImpl.changed(this) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            f3 = f;
            j5 = j3;
            j6 = j4;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    j3 = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).surfaceContainerHigh;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    j4 = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).onSurfaceVariant;
                    i3 &= -57345;
                }
                i4 = i3 & (-458753);
                f2 = PositionalThreshold;
            } else {
                composerImpl.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                f2 = f;
                i4 = i3 & (-458753);
            }
            long j7 = j3;
            composerImpl.endDefaults();
            float f4 = PullToRefreshKt.StrokeWidth;
            Modifier drawWithContent = ClipKt.drawWithContent(SizeKt.m103size3ABfNKs(modifier, PullToRefreshKt.SpinnerContainerSize), PullToRefreshKt$pullToRefreshIndicator$1.INSTANCE);
            final float f5 = Elevation;
            final RoundedCornerShape roundedCornerShape = shape;
            final float f6 = f2;
            final long j8 = j4;
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(ColorKt.graphicsLayer(drawWithContent, new Function1() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                    PullToRefreshStateImpl pullToRefreshStateImpl = (PullToRefreshStateImpl) PullToRefreshState.this;
                    boolean z2 = ((Number) pullToRefreshStateImpl.anim.getValue()).floatValue() > 0.0f || z;
                    reusableGraphicsLayerScope.setTranslationY((((Number) pullToRefreshStateImpl.anim.getValue()).floatValue() * reusableGraphicsLayerScope.mo53roundToPx0680j_4(f6)) - Size.m292getHeightimpl(reusableGraphicsLayerScope.size));
                    reusableGraphicsLayerScope.setShadowElevation(z2 ? reusableGraphicsLayerScope.graphicsDensity.getDensity() * f5 : 0.0f);
                    reusableGraphicsLayerScope.setShape(roundedCornerShape);
                    reusableGraphicsLayerScope.setClip(true);
                    return Unit.INSTANCE;
                }
            }), j7, roundedCornerShape);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            int i8 = ((i4 >> 3) & 14) | 24960;
            j5 = j7;
            j6 = j8;
            Scale.Crossfade(Boolean.valueOf(z), null, AnimatableKt.tween$default(100, 0, null, 6), null, ThreadMap_jvmKt.rememberComposableLambda(167807595, new Function3() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    if ((intValue & 6) == 0) {
                        intValue |= composerImpl2.changed(booleanValue) ? 4 : 2;
                    }
                    if ((intValue & 19) == 18 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else if (booleanValue) {
                        composerImpl2.startReplaceGroup(576835739);
                        ProgressIndicatorKt.m217CircularProgressIndicatorLxG7B9w(SizeKt.m103size3ABfNKs(Modifier.Companion.$$INSTANCE, PullToRefreshKt.SpinnerSize), j8, PullToRefreshKt.StrokeWidth, 0L, 0, composerImpl2, 390, 24);
                        composerImpl2.end(false);
                    } else {
                        composerImpl2.startReplaceGroup(577079337);
                        PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                        boolean changed = composerImpl2.changed(pullToRefreshState2);
                        Object rememberedValue = composerImpl2.rememberedValue();
                        if (changed || rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new Pending$keyMap$2(22, pullToRefreshState2);
                            composerImpl2.updateRememberedValue(rememberedValue);
                        }
                        PullToRefreshKt.m234access$CircularArrowProgressIndicatorRPmYEkk((Function0) rememberedValue, j8, composerImpl2, 0);
                        composerImpl2.end(false);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, i8, 10);
            composerImpl.end(true);
            f3 = f2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            final long j9 = j5;
            final long j10 = j6;
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    long j11 = j9;
                    PullToRefreshDefaults.this.m233Indicator2poqoh4(pullToRefreshState, z, modifier, j11, j10, f3, (ComposerImpl) obj, updateChangedFlags, i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
