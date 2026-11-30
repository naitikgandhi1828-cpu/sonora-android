package androidx.compose.material3;

import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material.ripple.RippleTheme;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.graphics.Color;

/* loaded from: classes.dex */
public final class CompatRippleTheme implements RippleTheme {
    public static final CompatRippleTheme INSTANCE = new CompatRippleTheme();

    @Override // androidx.compose.material.ripple.RippleTheme
    /* renamed from: defaultColor-WaAFU9c */
    public final long mo190defaultColorWaAFU9c(ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(-1844533201);
        long j = ((Color) composerImpl.consume(ContentColorKt.LocalContentColor)).value;
        composerImpl.end(false);
        return j;
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    public final RippleAlpha rippleAlpha(ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(-290975286);
        RippleAlpha rippleAlpha = DividerKt.RippleAlpha;
        composerImpl.end(false);
        return rippleAlpha;
    }
}
