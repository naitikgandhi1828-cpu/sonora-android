package com.sonora.player.ui.visual;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.ui.geometry.Offset;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;

/* loaded from: classes.dex */
public abstract class AmbientGlowMotion {
    public static final Offset[] anchors = {new Offset(TsUtil.Offset(0.22f, 0.2f)), new Offset(TsUtil.Offset(0.8f, 0.46f)), new Offset(TsUtil.Offset(0.32f, 0.84f))};
    public static final double[] periodsX = {19.0d, 23.0d, 29.0d};
    public static final double[] periodsY = {17.0d, 26.0d, 21.0d};
    public static final CubicBezierEasing easeInEaseOut = new CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f);

    public static float backAndForth(double d, double d2) {
        if (Double.isInfinite(d) || Double.isNaN(d) || d2 <= 0.0d) {
            return 0.0f;
        }
        double d3 = 2;
        double d4 = (d % (d3 * d2)) / d2;
        if (d4 < 0.0d) {
            d4 += 2.0d;
        }
        if (d4 > 1.0d) {
            d4 = d3 - d4;
        }
        return easeInEaseOut.transform(Collections.coerceIn((float) d4, 0.0f, 1.0f));
    }
}
