package androidx.compose.ui.text;

import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.WindowCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import kotlin.collections.EmptyList;
import kotlin.math.MathKt;
import okhttp3.Request;
import okhttp3.internal.http2.Hpack;

/* loaded from: classes.dex */
public final class TextMeasurer {
    public final Density defaultDensity;
    public final FontFamily.Resolver defaultFontFamilyResolver;
    public final LayoutDirection defaultLayoutDirection;
    public final ViewModelProvider textLayoutCache;

    public TextMeasurer(FontFamily.Resolver resolver, Density density, LayoutDirection layoutDirection, int i) {
        this.defaultFontFamilyResolver = resolver;
        this.defaultDensity = density;
        this.defaultLayoutDirection = layoutDirection;
        this.textLayoutCache = i > 0 ? new ViewModelProvider(i) : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x005b, code lost:
    
        if (r10.multiParagraph.intrinsics.getHasStaleResolvedFonts() != false) goto L9;
     */
    /* renamed from: measure-wNUYSr0$default, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TextLayoutResult m519measurewNUYSr0$default(TextMeasurer textMeasurer, String str, TextStyle textStyle) {
        TextLayoutResult textLayoutResult;
        long Constraints$default = MathKt.Constraints$default(0, 0, 15);
        LayoutDirection layoutDirection = textMeasurer.defaultLayoutDirection;
        Density density = textMeasurer.defaultDensity;
        FontFamily.Resolver resolver = textMeasurer.defaultFontFamilyResolver;
        textMeasurer.getClass();
        AnnotatedString annotatedString = new AnnotatedString(str, null, 6);
        EmptyList emptyList = EmptyList.INSTANCE;
        TextLayoutInput textLayoutInput = new TextLayoutInput(annotatedString, textStyle, emptyList, Integer.MAX_VALUE, true, 1, density, layoutDirection, resolver, Constraints$default);
        ViewModelProvider viewModelProvider = textMeasurer.textLayoutCache;
        if (viewModelProvider != null) {
            textLayoutResult = (TextLayoutResult) ((Hpack.Reader) viewModelProvider.impl).get(new CacheTextLayoutInput(textLayoutInput));
            if (textLayoutResult != null) {
            }
        }
        textLayoutResult = null;
        if (textLayoutResult != null) {
            return new TextLayoutResult(textLayoutInput, textLayoutResult.multiParagraph, MathKt.m715constrain4WqzIAM(Constraints$default, IntSizeKt.IntSize((int) Math.ceil(r0.width), (int) Math.ceil(r0.height))));
        }
        Request.Builder builder = new Request.Builder(annotatedString, TsUtil.resolveDefaults(textStyle, layoutDirection), emptyList, density, resolver);
        int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(Constraints$default);
        int m565getMaxWidthimpl = Constraints.m561getHasBoundedWidthimpl(Constraints$default) ? Constraints.m565getMaxWidthimpl(Constraints$default) : Integer.MAX_VALUE;
        if (m567getMinWidthimpl != m565getMaxWidthimpl) {
            m565getMaxWidthimpl = Collections.coerceIn((int) Math.ceil(builder.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
        }
        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(Constraints$default);
        int min = Math.min(0, 262142);
        int min2 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
        int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min2 == Integer.MAX_VALUE ? min : min2);
        TextLayoutResult textLayoutResult2 = new TextLayoutResult(textLayoutInput, new MultiParagraph(builder, MathKt.Constraints(min, min2, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), Integer.MAX_VALUE, WindowCompat.m608equalsimpl0$1(1, 2)), MathKt.m715constrain4WqzIAM(Constraints$default, IntSizeKt.IntSize((int) Math.ceil(r1.width), (int) Math.ceil(r1.height))));
        if (viewModelProvider != null) {
        }
        return textLayoutResult2;
    }
}
