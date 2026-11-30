package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AndroidClipboardManager implements ClipboardManager {
    public final android.content.ClipboardManager clipboardManager;

    public AndroidClipboardManager(Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.clipboardManager = (android.content.ClipboardManager) systemService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setText(AnnotatedString annotatedString) {
        boolean isEmpty = annotatedString.getSpanStyles().isEmpty();
        String str = annotatedString.text;
        if (!isEmpty) {
            SpannableString spannableString = new SpannableString(str);
            DrawResult drawResult = new DrawResult();
            drawResult.block = Parcel.obtain();
            List spanStyles = annotatedString.getSpanStyles();
            int size = spanStyles.size();
            for (int i = 0; i < size; i++) {
                AnnotatedString.Range range = (AnnotatedString.Range) spanStyles.get(i);
                SpanStyle spanStyle = (SpanStyle) range.item;
                ((Parcel) drawResult.block).recycle();
                drawResult.block = Parcel.obtain();
                long mo552getColor0d7_KjU = spanStyle.textForegroundStyle.mo552getColor0d7_KjU();
                long j = Color.Unspecified;
                if (!Color.m314equalsimpl0(mo552getColor0d7_KjU, j)) {
                    drawResult.encode((byte) 1);
                    ((Parcel) drawResult.block).writeLong(spanStyle.textForegroundStyle.mo552getColor0d7_KjU());
                }
                long j2 = TextUnit.Unspecified;
                long j3 = spanStyle.fontSize;
                byte b = 2;
                if (!TextUnit.m588equalsimpl0(j3, j2)) {
                    drawResult.encode((byte) 2);
                    drawResult.m247encodeR2X_6o(j3);
                }
                FontWeight fontWeight = spanStyle.fontWeight;
                if (fontWeight != null) {
                    drawResult.encode((byte) 3);
                    ((Parcel) drawResult.block).writeInt(fontWeight.weight);
                }
                FontStyle fontStyle = spanStyle.fontStyle;
                if (fontStyle != null) {
                    drawResult.encode((byte) 4);
                    int i2 = fontStyle.value;
                    drawResult.encode((!FontStyle.m538equalsimpl0(i2, 0) && FontStyle.m538equalsimpl0(i2, 1)) ? (byte) 1 : (byte) 0);
                }
                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                if (fontSynthesis != null) {
                    drawResult.encode((byte) 5);
                    int i3 = fontSynthesis.value;
                    if (!FontSynthesis.m539equalsimpl0(i3, 0)) {
                        if (FontSynthesis.m539equalsimpl0(i3, 1)) {
                            b = 1;
                        } else if (!FontSynthesis.m539equalsimpl0(i3, 2)) {
                            if (FontSynthesis.m539equalsimpl0(i3, 3)) {
                                b = 3;
                            }
                        }
                        drawResult.encode(b);
                    }
                    b = 0;
                    drawResult.encode(b);
                }
                String str2 = spanStyle.fontFeatureSettings;
                if (str2 != null) {
                    drawResult.encode((byte) 6);
                    ((Parcel) drawResult.block).writeString(str2);
                }
                long j4 = spanStyle.letterSpacing;
                if (!TextUnit.m588equalsimpl0(j4, j2)) {
                    drawResult.encode((byte) 7);
                    drawResult.m247encodeR2X_6o(j4);
                }
                BaselineShift baselineShift = spanStyle.baselineShift;
                if (baselineShift != null) {
                    drawResult.encode((byte) 8);
                    drawResult.encode(baselineShift.multiplier);
                }
                TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
                if (textGeometricTransform != null) {
                    drawResult.encode((byte) 9);
                    drawResult.encode(textGeometricTransform.scaleX);
                    drawResult.encode(textGeometricTransform.skewX);
                }
                long j5 = spanStyle.background;
                if (!Color.m314equalsimpl0(j5, j)) {
                    drawResult.encode((byte) 10);
                    ((Parcel) drawResult.block).writeLong(j5);
                }
                TextDecoration textDecoration = spanStyle.textDecoration;
                if (textDecoration != null) {
                    drawResult.encode((byte) 11);
                    ((Parcel) drawResult.block).writeInt(textDecoration.mask);
                }
                Shadow shadow = spanStyle.shadow;
                if (shadow != null) {
                    drawResult.encode((byte) 12);
                    ((Parcel) drawResult.block).writeLong(shadow.color);
                    long j6 = shadow.offset;
                    drawResult.encode(Offset.m281getXimpl(j6));
                    drawResult.encode(Offset.m282getYimpl(j6));
                    drawResult.encode(shadow.blurRadius);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) drawResult.block).marshall(), 0)), range.start, range.end, 33);
            }
            str = spannableString;
        }
        this.clipboardManager.setPrimaryClip(ClipData.newPlainText("plain text", str));
    }
}
