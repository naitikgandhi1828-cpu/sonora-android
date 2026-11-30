package androidx.compose.material.ripple;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* loaded from: classes.dex */
public final class DebugRippleTheme implements RippleTheme {
    public static final DebugRippleTheme INSTANCE = new DebugRippleTheme();

    @Override // androidx.compose.material.ripple.RippleTheme
    /* renamed from: defaultColor-WaAFU9c, reason: not valid java name */
    public final long mo190defaultColorWaAFU9c(ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(2042140174);
        long j = Color.Black;
        ColorKt.m331luminance8_81llA(j);
        composerImpl.end(false);
        return j;
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    public final RippleAlpha rippleAlpha(ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(-1629816343);
        RippleAlpha rippleAlpha = ((double) ColorKt.m331luminance8_81llA(Color.Black)) > 0.5d ? RippleThemeKt.LightThemeHighContrastRippleAlpha : RippleThemeKt.LightThemeLowContrastRippleAlpha;
        composerImpl.end(false);
        return rippleAlpha;
    }
}
