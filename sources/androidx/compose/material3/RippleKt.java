package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.Indication;
import androidx.compose.material.ripple.PlatformRipple;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;

/* loaded from: classes.dex */
public abstract class RippleKt {
    public static final RippleNodeFactory DefaultBoundedRipple;
    public static final RippleNodeFactory DefaultUnboundedRipple;
    public static final StaticProvidableCompositionLocal LocalUseFallbackRippleImplementation = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$9);
    public static final DynamicProvidableCompositionLocal LocalRippleConfiguration = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, ShapesKt$LocalShapes$1.INSTANCE$8);

    static {
        long j = Color.Unspecified;
        DefaultBoundedRipple = new RippleNodeFactory(true, Float.NaN, j);
        DefaultUnboundedRipple = new RippleNodeFactory(false, Float.NaN, j);
    }

    /* renamed from: rippleOrFallbackImplementation-9IZ8Weo, reason: not valid java name */
    public static final Indication m219rippleOrFallbackImplementation9IZ8Weo(boolean z, float f, ComposerImpl composerImpl, int i, int i2) {
        Indication rippleNodeFactory;
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        long j = Color.Unspecified;
        composerImpl.startReplaceGroup(-1280632857);
        if (((Boolean) composerImpl.consume(LocalUseFallbackRippleImplementation)).booleanValue()) {
            TweenSpec tweenSpec = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec;
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(new Color(j), composerImpl);
            boolean z3 = (((i & 14) ^ 6) > 4 && composerImpl.changed(z)) || (i & 6) == 4;
            if ((((i & 112) ^ 48) <= 32 || !composerImpl.changed(f)) && (i & 48) != 32) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z4 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new PlatformRipple(z, f, rememberUpdatedState);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            rippleNodeFactory = (PlatformRipple) rememberedValue;
        } else {
            rippleNodeFactory = (Dp.m572equalsimpl0(f, Float.NaN) && Color.m314equalsimpl0(j, j)) ? z ? DefaultBoundedRipple : DefaultUnboundedRipple : new RippleNodeFactory(z, f, j);
        }
        composerImpl.end(false);
        return rippleNodeFactory;
    }
}
