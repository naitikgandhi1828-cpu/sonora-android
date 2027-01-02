package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class MinLinesConstrainer {
    public static MinLinesConstrainer last;
    public final DensityImpl density;
    public final FontFamily.Resolver fontFamilyResolver;
    public final TextStyle inputTextStyle;
    public final LayoutDirection layoutDirection;
    public float lineHeightCache = Float.NaN;
    public float oneLineHeightCache = Float.NaN;
    public final TextStyle resolvedStyle;

    public MinLinesConstrainer(LayoutDirection layoutDirection, TextStyle textStyle, DensityImpl densityImpl, FontFamily.Resolver resolver) {
        this.layoutDirection = layoutDirection;
        this.inputTextStyle = textStyle;
        this.density = densityImpl;
        this.fontFamilyResolver = resolver;
        this.resolvedStyle = TsUtil.resolveDefaults(textStyle, layoutDirection);
    }

    /* renamed from: coerceMinLines-Oh53vG4$foundation_release, reason: not valid java name */
    public final long m164coerceMinLinesOh53vG4$foundation_release(long j, int i) {
        int m566getMinHeightimpl;
        float f = this.oneLineHeightCache;
        float f2 = this.lineHeightCache;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = MinLinesConstrainerKt.EmptyTextReplacement;
            long Constraints$default = MathKt.Constraints$default(0, 0, 15);
            DensityImpl densityImpl = this.density;
            float height = DensityKt.m570ParagraphUdtVg6A$default(str, this.resolvedStyle, Constraints$default, densityImpl, this.fontFamilyResolver, null, 1, 96).getHeight();
            f2 = DensityKt.m570ParagraphUdtVg6A$default(MinLinesConstrainerKt.TwoLineTextReplacement, this.resolvedStyle, MathKt.Constraints$default(0, 0, 15), densityImpl, this.fontFamilyResolver, null, 2, 96).getHeight() - height;
            this.oneLineHeightCache = height;
            this.lineHeightCache = f2;
            f = height;
        }
        if (i != 1) {
            int round = Math.round((f2 * (i - 1)) + f);
            m566getMinHeightimpl = round >= 0 ? round : 0;
            int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
            if (m566getMinHeightimpl > m564getMaxHeightimpl) {
                m566getMinHeightimpl = m564getMaxHeightimpl;
            }
        } else {
            m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
        }
        return MathKt.Constraints(Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j), m566getMinHeightimpl, Constraints.m564getMaxHeightimpl(j));
    }
}
