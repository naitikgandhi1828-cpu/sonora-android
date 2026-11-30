package androidx.compose.ui.text;

import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.android.AndroidLayoutApi34;
import androidx.compose.ui.text.android.StaticLayoutFactory;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.TextLayout_androidKt;
import androidx.compose.ui.text.android.style.IndentationFixSpan;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt$NoopSpan$1;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import java.util.ArrayList;
import kotlin.UIntArray;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class AndroidParagraph {
    public final CharSequence charSequence;
    public final long constraints;
    public final TextLayout layout;
    public final int maxLines;
    public final AndroidParagraphIntrinsics paragraphIntrinsics;
    public final Object placeholderRects;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022c  */
    /* JADX WARN: Type inference failed for: r0v40, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i, boolean z, long j) {
        int i2;
        int i3;
        int i4;
        TextLayout constructTextLayout;
        TextLayout textLayout;
        ShaderBrushSpan[] shaderBrushSpanArr;
        CharSequence charSequence;
        Object obj;
        Rect rect;
        float primaryHorizontal;
        this.paragraphIntrinsics = androidParagraphIntrinsics;
        this.maxLines = i;
        this.constraints = j;
        if (Constraints.m566getMinHeightimpl(j) != 0 || Constraints.m567getMinWidthimpl(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        TextStyle textStyle = androidParagraphIntrinsics.style;
        CharSequence charSequence2 = androidParagraphIntrinsics.charSequence;
        CharSequence charSequence3 = charSequence2;
        if (z) {
            charSequence3 = charSequence2;
            if (!TextUnit.m588equalsimpl0(textStyle.spanStyle.letterSpacing, TextUnitKt.getSp(0))) {
                charSequence3 = charSequence2;
                if (!TextUnit.m588equalsimpl0(textStyle.spanStyle.letterSpacing, TextUnit.Unspecified)) {
                    ParagraphStyle paragraphStyle = textStyle.paragraphStyle;
                    charSequence3 = charSequence2;
                    if (!TextAlign.m554equalsimpl0(paragraphStyle.textAlign, Integer.MIN_VALUE)) {
                        int i5 = paragraphStyle.textAlign;
                        charSequence3 = charSequence2;
                        if (!TextAlign.m554equalsimpl0(i5, 5)) {
                            charSequence3 = charSequence2;
                            if (!TextAlign.m554equalsimpl0(i5, 4)) {
                                int length = charSequence2.length();
                                charSequence3 = charSequence2;
                                if (length != 0) {
                                    SpannableString spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : new SpannableString(charSequence2);
                                    spannableString.setSpan(new IndentationFixSpan(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence3 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.charSequence = charSequence3;
        int i6 = textStyle.paragraphStyle.textAlign;
        int i7 = TextAlign.m554equalsimpl0(i6, 1) ? 3 : TextAlign.m554equalsimpl0(i6, 2) ? 4 : TextAlign.m554equalsimpl0(i6, 3) ? 2 : (!TextAlign.m554equalsimpl0(i6, 5) && TextAlign.m554equalsimpl0(i6, 6)) ? 1 : 0;
        ParagraphStyle paragraphStyle2 = textStyle.paragraphStyle;
        boolean m554equalsimpl0 = TextAlign.m554equalsimpl0(paragraphStyle2.textAlign, 4);
        int i8 = TextRangeKt.m528equalsimpl0(paragraphStyle2.hyphens, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i9 = paragraphStyle2.lineBreak;
        int i10 = i9 & 255;
        if (!TsUtil.m630equalsimpl0(i10, 1)) {
            if (TsUtil.m630equalsimpl0(i10, 2)) {
                i2 = 1;
            } else if (TsUtil.m630equalsimpl0(i10, 3)) {
                i2 = 2;
            }
            i3 = (i9 >> 8) & 255;
            if (!IntSizeKt.m586equalsimpl0(i3, 1)) {
                if (IntSizeKt.m586equalsimpl0(i3, 2)) {
                    i4 = 1;
                } else if (IntSizeKt.m586equalsimpl0(i3, 3)) {
                    i4 = 2;
                } else if (IntSizeKt.m586equalsimpl0(i3, 4)) {
                    i4 = 3;
                }
                int i11 = (i9 >> 16) & 255;
                int i12 = (i11 != 1 && i11 == 2) ? 1 : 0;
                TextUtils.TruncateAt truncateAt = !z ? TextUtils.TruncateAt.END : null;
                constructTextLayout = constructTextLayout(i7, m554equalsimpl0 ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
                if (z || constructTextLayout.getHeight() <= Constraints.m564getMaxHeightimpl(j) || i <= 1) {
                    this.layout = constructTextLayout;
                } else {
                    int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
                    int i13 = 0;
                    while (true) {
                        int i14 = constructTextLayout.lineCount;
                        if (i13 >= i14) {
                            i13 = i14;
                            break;
                        } else if (constructTextLayout.getLineBottom(i13) > m564getMaxHeightimpl) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (i13 >= 0 && i13 != this.maxLines) {
                        constructTextLayout = constructTextLayout(i7, m554equalsimpl0 ? 1 : 0, truncateAt, i13 < 1 ? 1 : i13, i8, i2, i4, i12);
                    }
                    this.layout = constructTextLayout;
                }
                AndroidParagraphIntrinsics androidParagraphIntrinsics2 = this.paragraphIntrinsics;
                SpanStyle spanStyle = textStyle.spanStyle;
                androidParagraphIntrinsics2.textPaint.m549setBrush12SF9DM(spanStyle.textForegroundStyle.getBrush(), FragmentManager$FragmentIntentSenderContract.Size(getWidth(), getHeight()), spanStyle.textForegroundStyle.getAlpha());
                textLayout = this.layout;
                if (textLayout.layout.getText() instanceof Spanned) {
                    Layout layout = textLayout.layout;
                    CharSequence text = layout.getText();
                    Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
                    Spanned spanned = (Spanned) text;
                    if (spanned.nextSpanTransition(-1, spanned.length(), ShaderBrushSpan.class) != spanned.length()) {
                        CharSequence text2 = layout.getText();
                        Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type android.text.Spanned");
                        shaderBrushSpanArr = (ShaderBrushSpan[]) ((Spanned) text2).getSpans(0, layout.getText().length(), ShaderBrushSpan.class);
                        if (shaderBrushSpanArr != null) {
                            UIntArray.Iterator it = Intrinsics.iterator(shaderBrushSpanArr);
                            while (it.hasNext()) {
                                ((ShaderBrushSpan) it.next()).size$delegate.setValue(new Size(FragmentManager$FragmentIntentSenderContract.Size(getWidth(), getHeight())));
                            }
                        }
                        charSequence = this.charSequence;
                        if (charSequence instanceof Spanned) {
                            Spanned spanned2 = (Spanned) charSequence;
                            Object[] spans = spanned2.getSpans(0, charSequence.length(), PlaceholderSpan.class);
                            ArrayList arrayList = new ArrayList(spans.length);
                            for (Object obj2 : spans) {
                                PlaceholderSpan placeholderSpan = (PlaceholderSpan) obj2;
                                int spanStart = spanned2.getSpanStart(placeholderSpan);
                                int spanEnd = spanned2.getSpanEnd(placeholderSpan);
                                int lineForOffset = this.layout.layout.getLineForOffset(spanStart);
                                boolean z2 = lineForOffset >= this.maxLines;
                                boolean z3 = this.layout.layout.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.layout.layout.getEllipsisStart(lineForOffset);
                                boolean z4 = spanEnd > this.layout.getLineEnd(lineForOffset);
                                if (z3 || z4 || z2) {
                                    rect = null;
                                } else {
                                    int ordinal = (this.layout.layout.isRtlCharAt(spanStart) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr).ordinal();
                                    if (ordinal == 0) {
                                        primaryHorizontal = this.layout.getPrimaryHorizontal(spanStart, false);
                                    } else {
                                        if (ordinal != 1) {
                                            throw new HttpException();
                                        }
                                        float primaryHorizontal2 = this.layout.getPrimaryHorizontal(spanStart, false);
                                        if (!placeholderSpan.isLaidOut) {
                                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                                        }
                                        primaryHorizontal = primaryHorizontal2 - placeholderSpan.widthPx;
                                    }
                                    if (!placeholderSpan.isLaidOut) {
                                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                                    }
                                    float lineBaseline = this.layout.getLineBaseline(lineForOffset) - placeholderSpan.getHeightPx();
                                    rect = new Rect(primaryHorizontal, lineBaseline, placeholderSpan.widthPx + primaryHorizontal, placeholderSpan.getHeightPx() + lineBaseline);
                                }
                                arrayList.add(rect);
                            }
                            obj = arrayList;
                        } else {
                            obj = EmptyList.INSTANCE;
                        }
                        this.placeholderRects = obj;
                    }
                }
                shaderBrushSpanArr = null;
                if (shaderBrushSpanArr != null) {
                }
                charSequence = this.charSequence;
                if (charSequence instanceof Spanned) {
                }
                this.placeholderRects = obj;
            }
            i4 = 0;
            int i112 = (i9 >> 16) & 255;
            if (i112 != 1) {
                if (!z) {
                }
                constructTextLayout = constructTextLayout(i7, m554equalsimpl0 ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
                if (z) {
                }
                this.layout = constructTextLayout;
                AndroidParagraphIntrinsics androidParagraphIntrinsics22 = this.paragraphIntrinsics;
                SpanStyle spanStyle2 = textStyle.spanStyle;
                androidParagraphIntrinsics22.textPaint.m549setBrush12SF9DM(spanStyle2.textForegroundStyle.getBrush(), FragmentManager$FragmentIntentSenderContract.Size(getWidth(), getHeight()), spanStyle2.textForegroundStyle.getAlpha());
                textLayout = this.layout;
                if (textLayout.layout.getText() instanceof Spanned) {
                }
                shaderBrushSpanArr = null;
                if (shaderBrushSpanArr != null) {
                }
                charSequence = this.charSequence;
                if (charSequence instanceof Spanned) {
                }
                this.placeholderRects = obj;
            }
            if (!z) {
            }
            constructTextLayout = constructTextLayout(i7, m554equalsimpl0 ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
            if (z) {
            }
            this.layout = constructTextLayout;
            AndroidParagraphIntrinsics androidParagraphIntrinsics222 = this.paragraphIntrinsics;
            SpanStyle spanStyle22 = textStyle.spanStyle;
            androidParagraphIntrinsics222.textPaint.m549setBrush12SF9DM(spanStyle22.textForegroundStyle.getBrush(), FragmentManager$FragmentIntentSenderContract.Size(getWidth(), getHeight()), spanStyle22.textForegroundStyle.getAlpha());
            textLayout = this.layout;
            if (textLayout.layout.getText() instanceof Spanned) {
            }
            shaderBrushSpanArr = null;
            if (shaderBrushSpanArr != null) {
            }
            charSequence = this.charSequence;
            if (charSequence instanceof Spanned) {
            }
            this.placeholderRects = obj;
        }
        i2 = 0;
        i3 = (i9 >> 8) & 255;
        if (!IntSizeKt.m586equalsimpl0(i3, 1)) {
        }
        i4 = 0;
        int i1122 = (i9 >> 16) & 255;
        if (i1122 != 1) {
        }
        if (!z) {
        }
        constructTextLayout = constructTextLayout(i7, m554equalsimpl0 ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
        if (z) {
        }
        this.layout = constructTextLayout;
        AndroidParagraphIntrinsics androidParagraphIntrinsics2222 = this.paragraphIntrinsics;
        SpanStyle spanStyle222 = textStyle.spanStyle;
        androidParagraphIntrinsics2222.textPaint.m549setBrush12SF9DM(spanStyle222.textForegroundStyle.getBrush(), FragmentManager$FragmentIntentSenderContract.Size(getWidth(), getHeight()), spanStyle222.textForegroundStyle.getAlpha());
        textLayout = this.layout;
        if (textLayout.layout.getText() instanceof Spanned) {
        }
        shaderBrushSpanArr = null;
        if (shaderBrushSpanArr != null) {
        }
        charSequence = this.charSequence;
        if (charSequence instanceof Spanned) {
        }
        this.placeholderRects = obj;
    }

    public final TextLayout constructTextLayout(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        float width = getWidth();
        AndroidParagraphIntrinsics androidParagraphIntrinsics = this.paragraphIntrinsics;
        AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$1 = AndroidParagraphHelper_androidKt.NoopSpan;
        PlatformTextStyle platformTextStyle = androidParagraphIntrinsics.style.platformStyle;
        return new TextLayout(this.charSequence, width, androidParagraphIntrinsics.textPaint, i, truncateAt, androidParagraphIntrinsics.textDirectionHeuristic, false, i3, i5, i6, i7, i4, i2, androidParagraphIntrinsics.layoutIntrinsics);
    }

    public final float getHeight() {
        return this.layout.getHeight();
    }

    /* renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    public final long m507getRangeForRect86BmAI(Rect rect, int i, ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) {
        int i2;
        char c;
        int[] iArr;
        RectF androidRectF = ColorKt.toAndroidRectF(rect);
        int i3 = (!(i == 0) && i == 1) ? 1 : 0;
        NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(19, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0);
        int i4 = Build.VERSION.SDK_INT;
        TextLayout textLayout = this.layout;
        if (i4 >= 34) {
            textLayout.getClass();
            iArr = AndroidLayoutApi34.INSTANCE.getRangeForRect$ui_text_release(textLayout, androidRectF, i3, nodeCoordinator$drawBlock$1);
            c = 1;
        } else {
            Request.Builder layoutHelper = textLayout.getLayoutHelper();
            Layout layout = textLayout.layout;
            LoaderManagerImpl loaderManagerImpl = i3 == 1 ? new LoaderManagerImpl(layout.getText(), 17, textLayout.getWordIterator()) : new LoaderManagerImpl(layout.getText(), 16, textLayout.textPaint);
            int lineForVertical = layout.getLineForVertical((int) androidRectF.top);
            if (androidRectF.top <= textLayout.getLineBottom(lineForVertical) || (lineForVertical = lineForVertical + 1) < textLayout.lineCount) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) androidRectF.bottom);
                if (lineForVertical2 != 0 || androidRectF.bottom >= textLayout.getLineTop(0)) {
                    int startOrEndOffsetForRectWithinLine = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i5, androidRectF, loaderManagerImpl, nodeCoordinator$drawBlock$1, true);
                    while (true) {
                        i2 = i5;
                        if (startOrEndOffsetForRectWithinLine != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        startOrEndOffsetForRectWithinLine = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i5, androidRectF, loaderManagerImpl, nodeCoordinator$drawBlock$1, true);
                    }
                    if (startOrEndOffsetForRectWithinLine != -1) {
                        int i6 = i2;
                        int i7 = startOrEndOffsetForRectWithinLine;
                        int startOrEndOffsetForRectWithinLine2 = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, lineForVertical2, androidRectF, loaderManagerImpl, nodeCoordinator$drawBlock$1, false);
                        int i8 = lineForVertical2;
                        while (startOrEndOffsetForRectWithinLine2 == -1) {
                            int i9 = i6;
                            if (i9 >= i8) {
                                break;
                            }
                            int i10 = i8 - 1;
                            startOrEndOffsetForRectWithinLine2 = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i10, androidRectF, loaderManagerImpl, nodeCoordinator$drawBlock$1, false);
                            i6 = i9;
                            i8 = i10;
                        }
                        if (startOrEndOffsetForRectWithinLine2 == -1) {
                            iArr = null;
                            c = 1;
                        } else {
                            c = 1;
                            iArr = new int[]{loaderManagerImpl.previousStartBoundary(i7 + 1), loaderManagerImpl.nextEndBoundary(startOrEndOffsetForRectWithinLine2 - 1)};
                        }
                    }
                }
            }
            c = 1;
            iArr = null;
        }
        return iArr == null ? TextRange.Zero : TextRangeKt.TextRange(iArr[0], iArr[c]);
    }

    public final float getWidth() {
        return Constraints.m565getMaxWidthimpl(this.constraints);
    }

    public final void paint(Canvas canvas) {
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        TextLayout textLayout = this.layout;
        if (textLayout.didExceedMaxLines) {
            nativeCanvas.save();
            nativeCanvas.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        if (nativeCanvas.getClipBounds(textLayout.rect)) {
            int i = textLayout.topPadding;
            if (i != 0) {
                nativeCanvas.translate(0.0f, i);
            }
            TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.SharedTextAndroidCanvas;
            textAndroidCanvas.nativeCanvas = nativeCanvas;
            textLayout.layout.draw(textAndroidCanvas);
            if (i != 0) {
                nativeCanvas.translate(0.0f, (-1) * i);
            }
        }
        if (textLayout.didExceedMaxLines) {
            nativeCanvas.restore();
        }
    }

    /* renamed from: paint-LG529CI, reason: not valid java name */
    public final void m508paintLG529CI(Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i) {
        AndroidParagraphIntrinsics androidParagraphIntrinsics = this.paragraphIntrinsics;
        AndroidTextPaint androidTextPaint = androidParagraphIntrinsics.textPaint;
        int i2 = androidTextPaint.backingBlendMode;
        androidTextPaint.m550setColor8_81llA(j);
        androidTextPaint.setShadow(shadow);
        androidTextPaint.setTextDecoration(textDecoration);
        androidTextPaint.setDrawStyle(drawStyle);
        androidTextPaint.m548setBlendModes9anfk8(i);
        paint(canvas);
        androidParagraphIntrinsics.textPaint.m548setBlendModes9anfk8(i2);
    }

    /* renamed from: paint-hn5TExg, reason: not valid java name */
    public final void m509painthn5TExg(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i) {
        AndroidTextPaint androidTextPaint = this.paragraphIntrinsics.textPaint;
        int i2 = androidTextPaint.backingBlendMode;
        androidTextPaint.m549setBrush12SF9DM(brush, FragmentManager$FragmentIntentSenderContract.Size(getWidth(), getHeight()), f);
        androidTextPaint.setShadow(shadow);
        androidTextPaint.setTextDecoration(textDecoration);
        androidTextPaint.setDrawStyle(drawStyle);
        androidTextPaint.m548setBlendModes9anfk8(i);
        paint(canvas);
        androidTextPaint.m548setBlendModes9anfk8(i2);
    }
}
