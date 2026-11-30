package androidx.compose.foundation.text;

import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.collections.EmptyList;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public abstract class TextFieldDelegateKt {
    public static final String EmptyTextReplacement = StringsKt__StringsJVMKt.repeat("H", 10);

    public static final long computeSizeForDefaultText(TextStyle textStyle, Density density, FontFamily.Resolver resolver, String str, int i) {
        AndroidParagraph m570ParagraphUdtVg6A$default = DensityKt.m570ParagraphUdtVg6A$default(str, textStyle, MathKt.Constraints$default(0, 0, 15), density, resolver, EmptyList.INSTANCE, i, 64);
        return IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(m570ParagraphUdtVg6A$default.paragraphIntrinsics.getMinIntrinsicWidth()), BasicTextKt.ceilToIntPx(m570ParagraphUdtVg6A$default.getHeight()));
    }
}
