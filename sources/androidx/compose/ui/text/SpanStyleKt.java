package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.BrushStyle;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.network.HttpException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class SpanStyleKt {
    public static final TextForegroundStyle DefaultColorForegroundStyle;
    public static final long DefaultFontSize = TextUnitKt.getSp(14);
    public static final long DefaultLetterSpacing = TextUnitKt.getSp(0);
    public static final long DefaultBackgroundColor = Color.Transparent;

    static {
        long j = Color.Black;
        DefaultColorForegroundStyle = j != 16 ? new ColorStyle(j) : TextForegroundStyle.Unspecified.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0073, code lost:
    
        if (androidx.compose.ui.unit.TextUnit.m588equalsimpl0(r31, r19.letterSpacing) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002c, code lost:
    
        if (androidx.compose.ui.unit.TextUnit.m588equalsimpl0(r24, r19.fontSize) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0049, code lost:
    
        if (androidx.compose.ui.graphics.Color.m314equalsimpl0(r20, r19.textForegroundStyle.mo552getColor0d7_KjU()) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0053, code lost:
    
        if (r27.equals(r19.fontStyle) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x005d, code lost:
    
        if (r26.equals(r19.fontWeight) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0063, code lost:
    
        if (r29 != r19.fontFamily) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0129  */
    /* renamed from: fastMerge-dSHsh3o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SpanStyle m517fastMergedSHsh3o(SpanStyle spanStyle, long j, Brush brush, float f, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, DrawStyle drawStyle) {
        TextGeometricTransform textGeometricTransform2;
        long j5;
        DrawStyle drawStyle2;
        TextForegroundStyle colorStyle;
        TextForegroundStyle textForegroundStyle;
        boolean z;
        BaselineShift baselineShift2 = baselineShift;
        if (TextUnitKt.m592isUnspecifiedR2X_6o(j2)) {
        }
        if (brush == null) {
            if (j != 16) {
            }
        }
        if (fontStyle != null) {
        }
        if (fontWeight != null) {
        }
        if (fontFamily != null) {
        }
        if (TextUnitKt.m592isUnspecifiedR2X_6o(j3)) {
        }
        if ((textDecoration == null || textDecoration.equals(spanStyle.textDecoration)) && Intrinsics.areEqual(brush, spanStyle.textForegroundStyle.getBrush()) && ((brush == null || f == spanStyle.textForegroundStyle.getAlpha()) && ((fontSynthesis == null || fontSynthesis.equals(spanStyle.fontSynthesis)) && ((str == null || str.equals(spanStyle.fontFeatureSettings)) && (baselineShift2 == null || baselineShift2.equals(spanStyle.baselineShift)))))) {
            textGeometricTransform2 = textGeometricTransform;
            if ((textGeometricTransform2 == null || textGeometricTransform2.equals(spanStyle.textGeometricTransform)) && (localeList == null || localeList.equals(spanStyle.localeList))) {
                j5 = j4;
                if ((j5 == 16 || Color.m314equalsimpl0(j5, spanStyle.background)) && (shadow == null || shadow.equals(spanStyle.shadow))) {
                    drawStyle2 = drawStyle;
                    if (drawStyle2 == null || drawStyle2.equals(spanStyle.drawStyle)) {
                        return spanStyle;
                    }
                    TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.INSTANCE;
                    if (brush != null) {
                        if (j != 16) {
                            colorStyle = new ColorStyle(j);
                        }
                        colorStyle = unspecified;
                    } else if (brush instanceof SolidColor) {
                        long m615modulateDxMtmZc = FragmentManager$FragmentIntentSenderContract.m615modulateDxMtmZc(f, ((SolidColor) brush).value);
                        if (m615modulateDxMtmZc != 16) {
                            colorStyle = new ColorStyle(m615modulateDxMtmZc);
                        }
                        colorStyle = unspecified;
                    } else {
                        if (!(brush instanceof ShaderBrush)) {
                            throw new HttpException();
                        }
                        colorStyle = new BrushStyle((ShaderBrush) brush, f);
                    }
                    textForegroundStyle = spanStyle.textForegroundStyle;
                    textForegroundStyle.getClass();
                    z = colorStyle instanceof BrushStyle;
                    if (!z && (textForegroundStyle instanceof BrushStyle)) {
                        BrushStyle brushStyle = (BrushStyle) colorStyle;
                        float f2 = ((BrushStyle) colorStyle).alpha;
                        if (Float.isNaN(f2)) {
                            f2 = textForegroundStyle.getAlpha();
                        }
                        colorStyle = new BrushStyle(brushStyle.value, f2);
                    } else if ((z || (textForegroundStyle instanceof BrushStyle)) && ((!z && (textForegroundStyle instanceof BrushStyle)) || colorStyle.equals(unspecified))) {
                        colorStyle = textForegroundStyle;
                    }
                    FontFamily fontFamily2 = fontFamily != null ? spanStyle.fontFamily : fontFamily;
                    long j6 = TextUnitKt.m592isUnspecifiedR2X_6o(j2) ? j2 : spanStyle.fontSize;
                    FontWeight fontWeight2 = fontWeight != null ? spanStyle.fontWeight : fontWeight;
                    FontStyle fontStyle2 = fontStyle != null ? spanStyle.fontStyle : fontStyle;
                    FontSynthesis fontSynthesis2 = fontSynthesis != null ? spanStyle.fontSynthesis : fontSynthesis;
                    String str2 = str != null ? spanStyle.fontFeatureSettings : str;
                    long j7 = TextUnitKt.m592isUnspecifiedR2X_6o(j3) ? j3 : spanStyle.letterSpacing;
                    if (baselineShift2 == null) {
                        baselineShift2 = spanStyle.baselineShift;
                    }
                    if (textGeometricTransform2 == null) {
                        textGeometricTransform2 = spanStyle.textGeometricTransform;
                    }
                    LocaleList localeList2 = localeList != null ? spanStyle.localeList : localeList;
                    if (j5 == 16) {
                        j5 = spanStyle.background;
                    }
                    long j8 = j5;
                    TextDecoration textDecoration2 = textDecoration != null ? spanStyle.textDecoration : textDecoration;
                    Shadow shadow2 = shadow != null ? spanStyle.shadow : shadow;
                    if (drawStyle2 == null) {
                        drawStyle2 = spanStyle.drawStyle;
                    }
                    return new SpanStyle(colorStyle, j6, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j7, baselineShift2, textGeometricTransform2, localeList2, j8, textDecoration2, shadow2, drawStyle2);
                }
                drawStyle2 = drawStyle;
                TextForegroundStyle.Unspecified unspecified2 = TextForegroundStyle.Unspecified.INSTANCE;
                if (brush != null) {
                }
                textForegroundStyle = spanStyle.textForegroundStyle;
                textForegroundStyle.getClass();
                z = colorStyle instanceof BrushStyle;
                if (!z) {
                }
                if (z) {
                }
                colorStyle = textForegroundStyle;
                FontFamily fontFamily22 = fontFamily != null ? spanStyle.fontFamily : fontFamily;
                if (TextUnitKt.m592isUnspecifiedR2X_6o(j2)) {
                }
                if (fontWeight != null) {
                }
                if (fontStyle != null) {
                }
                if (fontSynthesis != null) {
                }
                if (str != null) {
                }
                if (TextUnitKt.m592isUnspecifiedR2X_6o(j3)) {
                }
                if (baselineShift2 == null) {
                }
                if (textGeometricTransform2 == null) {
                }
                if (localeList != null) {
                }
                if (j5 == 16) {
                }
                long j82 = j5;
                if (textDecoration != null) {
                }
                if (shadow != null) {
                }
                if (drawStyle2 == null) {
                }
                return new SpanStyle(colorStyle, j6, fontWeight2, fontStyle2, fontSynthesis2, fontFamily22, str2, j7, baselineShift2, textGeometricTransform2, localeList2, j82, textDecoration2, shadow2, drawStyle2);
            }
            j5 = j4;
            drawStyle2 = drawStyle;
            TextForegroundStyle.Unspecified unspecified22 = TextForegroundStyle.Unspecified.INSTANCE;
            if (brush != null) {
            }
            textForegroundStyle = spanStyle.textForegroundStyle;
            textForegroundStyle.getClass();
            z = colorStyle instanceof BrushStyle;
            if (!z) {
            }
            if (z) {
            }
            colorStyle = textForegroundStyle;
            FontFamily fontFamily222 = fontFamily != null ? spanStyle.fontFamily : fontFamily;
            if (TextUnitKt.m592isUnspecifiedR2X_6o(j2)) {
            }
            if (fontWeight != null) {
            }
            if (fontStyle != null) {
            }
            if (fontSynthesis != null) {
            }
            if (str != null) {
            }
            if (TextUnitKt.m592isUnspecifiedR2X_6o(j3)) {
            }
            if (baselineShift2 == null) {
            }
            if (textGeometricTransform2 == null) {
            }
            if (localeList != null) {
            }
            if (j5 == 16) {
            }
            long j822 = j5;
            if (textDecoration != null) {
            }
            if (shadow != null) {
            }
            if (drawStyle2 == null) {
            }
            return new SpanStyle(colorStyle, j6, fontWeight2, fontStyle2, fontSynthesis2, fontFamily222, str2, j7, baselineShift2, textGeometricTransform2, localeList2, j822, textDecoration2, shadow2, drawStyle2);
        }
        textGeometricTransform2 = textGeometricTransform;
        j5 = j4;
        drawStyle2 = drawStyle;
        TextForegroundStyle.Unspecified unspecified222 = TextForegroundStyle.Unspecified.INSTANCE;
        if (brush != null) {
        }
        textForegroundStyle = spanStyle.textForegroundStyle;
        textForegroundStyle.getClass();
        z = colorStyle instanceof BrushStyle;
        if (!z) {
        }
        if (z) {
        }
        colorStyle = textForegroundStyle;
        FontFamily fontFamily2222 = fontFamily != null ? spanStyle.fontFamily : fontFamily;
        if (TextUnitKt.m592isUnspecifiedR2X_6o(j2)) {
        }
        if (fontWeight != null) {
        }
        if (fontStyle != null) {
        }
        if (fontSynthesis != null) {
        }
        if (str != null) {
        }
        if (TextUnitKt.m592isUnspecifiedR2X_6o(j3)) {
        }
        if (baselineShift2 == null) {
        }
        if (textGeometricTransform2 == null) {
        }
        if (localeList != null) {
        }
        if (j5 == 16) {
        }
        long j8222 = j5;
        if (textDecoration != null) {
        }
        if (shadow != null) {
        }
        if (drawStyle2 == null) {
        }
        return new SpanStyle(colorStyle, j6, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2222, str2, j7, baselineShift2, textGeometricTransform2, localeList2, j8222, textDecoration2, shadow2, drawStyle2);
    }
}
