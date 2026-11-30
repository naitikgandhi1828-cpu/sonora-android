package androidx.compose.ui.text;

import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;

/* loaded from: classes.dex */
public abstract class ParagraphStyleKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DefaultLineHeight;

    static {
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        DefaultLineHeight = TextUnit.Unspecified;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0032, code lost:
    
        if (androidx.compose.ui.unit.TextUnit.m588equalsimpl0(r12, r14.lineHeight) != false) goto L14;
     */
    /* renamed from: fastMerge-j5T8yCg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ParagraphStyle m516fastMergej5T8yCg(ParagraphStyle paragraphStyle, int i, int i2, long j, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion) {
        long j2;
        int i5 = i;
        int i6 = i2;
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformParagraphStyle2 = platformParagraphStyle;
        LineHeightStyle lineHeightStyle2 = lineHeightStyle;
        int i7 = i3;
        int i8 = i4;
        TextMotion textMotion2 = textMotion;
        if (TextAlign.m554equalsimpl0(i, Integer.MIN_VALUE) || TextAlign.m554equalsimpl0(i, paragraphStyle.textAlign)) {
            if (TextUnitKt.m592isUnspecifiedR2X_6o(j)) {
                j2 = j;
            } else {
                j2 = j;
            }
            if ((textIndent2 == null || textIndent2.equals(paragraphStyle.textIndent)) && ((TextDirection.m556equalsimpl0(i6, Integer.MIN_VALUE) || TextDirection.m556equalsimpl0(i6, paragraphStyle.textDirection)) && ((platformParagraphStyle2 == null || platformParagraphStyle2.equals(paragraphStyle.platformStyle)) && ((lineHeightStyle2 == null || lineHeightStyle2.equals(paragraphStyle.lineHeightStyle)) && ((i7 == 0 || i7 == paragraphStyle.lineBreak) && ((TextRangeKt.m528equalsimpl0(i8, Integer.MIN_VALUE) || TextRangeKt.m528equalsimpl0(i8, paragraphStyle.hyphens)) && (textMotion2 == null || textMotion2.equals(paragraphStyle.textMotion)))))))) {
                return paragraphStyle;
            }
        } else {
            j2 = j;
        }
        long j3 = TextUnitKt.m592isUnspecifiedR2X_6o(j) ? paragraphStyle.lineHeight : j2;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.textIndent;
        }
        if (TextAlign.m554equalsimpl0(i, Integer.MIN_VALUE)) {
            i5 = paragraphStyle.textAlign;
        }
        if (TextDirection.m556equalsimpl0(i6, Integer.MIN_VALUE)) {
            i6 = paragraphStyle.textDirection;
        }
        PlatformParagraphStyle platformParagraphStyle3 = paragraphStyle.platformStyle;
        if (platformParagraphStyle3 != null && platformParagraphStyle2 == null) {
            platformParagraphStyle2 = platformParagraphStyle3;
        }
        if (lineHeightStyle2 == null) {
            lineHeightStyle2 = paragraphStyle.lineHeightStyle;
        }
        if (i7 == 0) {
            i7 = paragraphStyle.lineBreak;
        }
        if (TextRangeKt.m528equalsimpl0(i8, Integer.MIN_VALUE)) {
            i8 = paragraphStyle.hyphens;
        }
        if (textMotion2 == null) {
            textMotion2 = paragraphStyle.textMotion;
        }
        return new ParagraphStyle(i5, i6, j3, textIndent2, platformParagraphStyle2, lineHeightStyle2, i7, i8, textMotion2);
    }
}
