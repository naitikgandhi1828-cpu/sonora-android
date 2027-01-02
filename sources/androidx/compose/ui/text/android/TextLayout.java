package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.android.style.SkewXSpan;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.common.util.TimedValueQueue;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class TextLayout {
    public Request.Builder backingLayoutHelper;
    public TimedValueQueue backingWordIterator;
    public final int bottomPadding;
    public final boolean didExceedMaxLines;
    public final boolean includePadding;
    public final boolean isBoringLayout;
    public final int lastLineExtra;
    public final Paint.FontMetricsInt lastLineFontMetrics;
    public final Layout layout;
    public final float leftPadding;
    public final int lineCount;
    public final LineHeightStyleSpan[] lineHeightSpans;
    public final float rightPadding;
    public final TextPaint textPaint;
    public final int topPadding;
    public final boolean fallbackLineSpacing = true;
    public final Rect rect = new Rect();

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x026f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0326  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextLayout(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, LayoutIntrinsics layoutIntrinsics) {
        boolean z2;
        StaticLayoutFactory23 staticLayoutFactory23;
        Layout create;
        long j;
        LineHeightStyleSpan[] lineHeightStyleSpanArr;
        int i9;
        Layout layout;
        int i10;
        Paint.FontMetricsInt fontMetricsInt;
        StaticLayoutFactory23 staticLayoutFactory232;
        Layout create2;
        this.textPaint = textPaint;
        this.includePadding = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristic = TextLayout_androidKt.getTextDirectionHeuristic(i2);
        Layout.Alignment alignment = TextAlignmentAdapter.ALIGN_LEFT_FRAMEWORK;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : TextAlignmentAdapter.ALIGN_RIGHT_FRAMEWORK : TextAlignmentAdapter.ALIGN_LEFT_FRAMEWORK : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z3 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, SkewXSpan.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics boringMetrics = layoutIntrinsics.getBoringMetrics();
            double d = f;
            int ceil = (int) Math.ceil(d);
            StaticLayoutFactory23 staticLayoutFactory233 = StaticLayoutFactory.delegate;
            if (boringMetrics == null || layoutIntrinsics.getMaxIntrinsicWidth() > f || z3) {
                z2 = true;
                this.isBoringLayout = false;
                staticLayoutFactory23 = staticLayoutFactory233;
                create = staticLayoutFactory23.create(new StaticLayoutParams(charSequence, 0, charSequence.length(), textPaint, ceil, textDirectionHeuristic, alignment2, i3, truncateAt, (int) Math.ceil(d), 1.0f, 0.0f, i8, z, true, i4, i5, i6, i7, null, null));
            } else {
                this.isBoringLayout = true;
                if (ceil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (ceil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    staticLayoutFactory232 = staticLayoutFactory233;
                    z2 = true;
                    create2 = BoringLayoutFactory33.create(charSequence, textPaint, ceil, alignment2, 1.0f, 0.0f, boringMetrics, z, true, truncateAt, ceil);
                } else {
                    staticLayoutFactory232 = staticLayoutFactory233;
                    z2 = true;
                    create2 = BoringLayoutFactoryDefault.create(charSequence, textPaint, ceil, alignment2, 1.0f, 0.0f, boringMetrics, z, truncateAt, ceil);
                }
                create = create2;
                staticLayoutFactory23 = staticLayoutFactory232;
            }
            this.layout = create;
            Trace.endSection();
            int min = Math.min(create.getLineCount(), i3);
            this.lineCount = min;
            int i11 = min - 1;
            this.didExceedMaxLines = min >= i3 && (create.getEllipsisCount(i11) > 0 || create.getLineEnd(i11) != charSequence.length());
            long j2 = TextLayout_androidKt.ZeroVerticalPadding;
            if (!z) {
                if (!(this.isBoringLayout ? Build.VERSION.SDK_INT >= 33 ? BoringLayoutFactory33.isFallbackLineSpacingEnabled((BoringLayout) create) : false : Build.VERSION.SDK_INT >= 33 ? StaticLayoutFactory33.isFallbackLineSpacingEnabled((StaticLayout) create) : z2)) {
                    TextPaint paint = create.getPaint();
                    CharSequence text = create.getText();
                    Rect charSequenceBounds = StaticLayoutFactory.getCharSequenceBounds(paint, text, create.getLineStart(0), create.getLineEnd(0));
                    int lineAscent = create.getLineAscent(0);
                    int i12 = charSequenceBounds.top;
                    int topPadding = i12 < lineAscent ? lineAscent - i12 : create.getTopPadding();
                    charSequenceBounds = min != 1 ? StaticLayoutFactory.getCharSequenceBounds(paint, text, create.getLineStart(i11), create.getLineEnd(i11)) : charSequenceBounds;
                    int lineDescent = create.getLineDescent(i11);
                    int i13 = charSequenceBounds.bottom;
                    int bottomPadding = i13 > lineDescent ? i13 - lineDescent : create.getBottomPadding();
                    if (topPadding != 0 || bottomPadding != 0) {
                        j = (topPadding << 32) | (bottomPadding & 4294967295L);
                        if (create.getText() instanceof Spanned) {
                            CharSequence text2 = create.getText();
                            Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type android.text.Spanned");
                            if (StaticLayoutFactory.hasSpan((Spanned) text2, LineHeightStyleSpan.class) || create.getText().length() <= 0) {
                                CharSequence text3 = create.getText();
                                Intrinsics.checkNotNull(text3, "null cannot be cast to non-null type android.text.Spanned");
                                lineHeightStyleSpanArr = (LineHeightStyleSpan[]) ((Spanned) text3).getSpans(0, create.getText().length(), LineHeightStyleSpan.class);
                                this.lineHeightSpans = lineHeightStyleSpanArr;
                                if (lineHeightStyleSpanArr != null) {
                                    int i14 = 0;
                                    int i15 = 0;
                                    for (LineHeightStyleSpan lineHeightStyleSpan : lineHeightStyleSpanArr) {
                                        int i16 = lineHeightStyleSpan.firstAscentDiff;
                                        i14 = i16 < 0 ? Math.max(i14, Math.abs(i16)) : i14;
                                        int i17 = lineHeightStyleSpan.lastDescentDiff;
                                        if (i17 < 0) {
                                            i15 = Math.max(i14, Math.abs(i17));
                                        }
                                    }
                                    j2 = (i14 == 0 && i15 == 0) ? TextLayout_androidKt.ZeroVerticalPadding : (i14 << 32) | (i15 & 4294967295L);
                                }
                                this.topPadding = Math.max((int) (j >> 32), (int) (j2 >> 32));
                                this.bottomPadding = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
                                TextPaint textPaint2 = this.textPaint;
                                LineHeightStyleSpan[] lineHeightStyleSpanArr2 = this.lineHeightSpans;
                                i9 = this.lineCount - 1;
                                layout = this.layout;
                                if (layout.getLineStart(i9) == layout.getLineEnd(i9) || lineHeightStyleSpanArr2 == null || lineHeightStyleSpanArr2.length == 0) {
                                    i10 = 0;
                                    fontMetricsInt = null;
                                } else {
                                    SpannableString spannableString = new SpannableString("\u200b");
                                    if (lineHeightStyleSpanArr2.length == 0) {
                                        throw new NoSuchElementException("Array is empty.");
                                    }
                                    LineHeightStyleSpan lineHeightStyleSpan2 = lineHeightStyleSpanArr2[0];
                                    spannableString.setSpan(new LineHeightStyleSpan(lineHeightStyleSpan2.lineHeight, spannableString.length(), (i9 == 0 || !lineHeightStyleSpan2.trimLastLineBottom) ? lineHeightStyleSpan2.trimLastLineBottom : false, lineHeightStyleSpan2.trimLastLineBottom, lineHeightStyleSpan2.topRatio), 0, spannableString.length(), 33);
                                    i10 = 0;
                                    StaticLayout create3 = staticLayoutFactory23.create(new StaticLayoutParams(spannableString, 0, spannableString.length(), textPaint2, Integer.MAX_VALUE, textDirectionHeuristic, LayoutCompat.DEFAULT_LAYOUT_ALIGNMENT, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, this.includePadding, this.fallbackLineSpacing, 0, 0, 0, 0, null, null));
                                    fontMetricsInt = new Paint.FontMetricsInt();
                                    fontMetricsInt.ascent = create3.getLineAscent(0);
                                    fontMetricsInt.descent = create3.getLineDescent(0);
                                    fontMetricsInt.top = create3.getLineTop(0);
                                    fontMetricsInt.bottom = create3.getLineBottom(0);
                                }
                                this.lastLineExtra = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (getLineBottom(i11) - getLineTop(i11))) : i10;
                                this.lastLineFontMetrics = fontMetricsInt;
                                Layout layout2 = this.layout;
                                this.leftPadding = TextUnitKt.getEllipsizedLeftPadding(layout2, i11, layout2.getPaint());
                                Layout layout3 = this.layout;
                                this.rightPadding = TextUnitKt.getEllipsizedRightPadding(layout3, i11, layout3.getPaint());
                            }
                        }
                        lineHeightStyleSpanArr = null;
                        this.lineHeightSpans = lineHeightStyleSpanArr;
                        if (lineHeightStyleSpanArr != null) {
                        }
                        this.topPadding = Math.max((int) (j >> 32), (int) (j2 >> 32));
                        this.bottomPadding = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
                        TextPaint textPaint22 = this.textPaint;
                        LineHeightStyleSpan[] lineHeightStyleSpanArr22 = this.lineHeightSpans;
                        i9 = this.lineCount - 1;
                        layout = this.layout;
                        if (layout.getLineStart(i9) == layout.getLineEnd(i9)) {
                        }
                        i10 = 0;
                        fontMetricsInt = null;
                        this.lastLineExtra = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (getLineBottom(i11) - getLineTop(i11))) : i10;
                        this.lastLineFontMetrics = fontMetricsInt;
                        Layout layout22 = this.layout;
                        this.leftPadding = TextUnitKt.getEllipsizedLeftPadding(layout22, i11, layout22.getPaint());
                        Layout layout32 = this.layout;
                        this.rightPadding = TextUnitKt.getEllipsizedRightPadding(layout32, i11, layout32.getPaint());
                    }
                }
            }
            j = j2;
            if (create.getText() instanceof Spanned) {
            }
            lineHeightStyleSpanArr = null;
            this.lineHeightSpans = lineHeightStyleSpanArr;
            if (lineHeightStyleSpanArr != null) {
            }
            this.topPadding = Math.max((int) (j >> 32), (int) (j2 >> 32));
            this.bottomPadding = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
            TextPaint textPaint222 = this.textPaint;
            LineHeightStyleSpan[] lineHeightStyleSpanArr222 = this.lineHeightSpans;
            i9 = this.lineCount - 1;
            layout = this.layout;
            if (layout.getLineStart(i9) == layout.getLineEnd(i9)) {
            }
            i10 = 0;
            fontMetricsInt = null;
            this.lastLineExtra = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (getLineBottom(i11) - getLineTop(i11))) : i10;
            this.lastLineFontMetrics = fontMetricsInt;
            Layout layout222 = this.layout;
            this.leftPadding = TextUnitKt.getEllipsizedLeftPadding(layout222, i11, layout222.getPaint());
            Layout layout322 = this.layout;
            this.rightPadding = TextUnitKt.getEllipsizedRightPadding(layout322, i11, layout322.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int getHeight() {
        boolean z = this.didExceedMaxLines;
        Layout layout = this.layout;
        return (z ? layout.getLineBottom(this.lineCount - 1) : layout.getHeight()) + this.topPadding + this.bottomPadding + this.lastLineExtra;
    }

    public final float getHorizontalPadding(int i) {
        if (i == this.lineCount - 1) {
            return this.leftPadding + this.rightPadding;
        }
        return 0.0f;
    }

    public final Request.Builder getLayoutHelper() {
        Request.Builder builder = this.backingLayoutHelper;
        if (builder != null) {
            return builder;
        }
        Layout layout = this.layout;
        Request.Builder builder2 = new Request.Builder();
        builder2.url = layout;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int indexOf$default = StringsKt.indexOf$default(((Layout) builder2.url).getText(), '\n', i, false, 4);
            i = indexOf$default < 0 ? ((Layout) builder2.url).getText().length() : indexOf$default + 1;
            arrayList.add(Integer.valueOf(i));
        } while (i < ((Layout) builder2.url).getText().length());
        builder2.method = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        builder2.headers = arrayList2;
        builder2.body = new boolean[((ArrayList) builder2.method).size()];
        ((ArrayList) builder2.method).size();
        this.backingLayoutHelper = builder2;
        return builder2;
    }

    public final float getLineBaseline(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.topPadding + ((i != this.lineCount + (-1) || (fontMetricsInt = this.lastLineFontMetrics) == null) ? this.layout.getLineBaseline(i) : getLineTop(i) - fontMetricsInt.ascent);
    }

    public final float getLineBottom(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.lineCount;
        int i3 = i2 - 1;
        Layout layout = this.layout;
        if (i != i3 || (fontMetricsInt = this.lastLineFontMetrics) == null) {
            return this.topPadding + layout.getLineBottom(i) + (i == i2 + (-1) ? this.bottomPadding : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int getLineEnd(int i) {
        Layout layout = this.layout;
        return layout.getEllipsisStart(i) == 0 ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float getLineTop(int i) {
        return this.layout.getLineTop(i) + (i == 0 ? 0 : this.topPadding);
    }

    public final float getPrimaryHorizontal(int i, boolean z) {
        return getHorizontalPadding(this.layout.getLineForOffset(i)) + getLayoutHelper().getHorizontalPosition(i, true, z);
    }

    public final float getSecondaryHorizontal(int i, boolean z) {
        return getHorizontalPadding(this.layout.getLineForOffset(i)) + getLayoutHelper().getHorizontalPosition(i, false, z);
    }

    public final TimedValueQueue getWordIterator() {
        TimedValueQueue timedValueQueue = this.backingWordIterator;
        if (timedValueQueue != null) {
            return timedValueQueue;
        }
        Layout layout = this.layout;
        TimedValueQueue timedValueQueue2 = new TimedValueQueue(layout.getText(), layout.getText().length(), this.textPaint.getTextLocale());
        this.backingWordIterator = timedValueQueue2;
        return timedValueQueue2;
    }
}
