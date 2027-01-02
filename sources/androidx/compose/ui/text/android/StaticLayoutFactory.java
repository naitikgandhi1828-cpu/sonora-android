package androidx.compose.ui.text.android;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.scrollcapture.RelativeScroller;
import androidx.compose.ui.text.android.selection.SegmentFinder;
import java.text.Bidi;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import okhttp3.Request;

/* loaded from: classes.dex */
public abstract class StaticLayoutFactory {
    public static final StaticLayoutFactory23 delegate = new StaticLayoutFactory23();

    public static final Rect getCharSequenceBounds(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i < i2) {
                    int nextSpanTransition = spanned.nextSpanTransition(i, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    Paint29.getTextBounds(textPaint2, charSequence, i, nextSpanTransition, rect2);
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        Paint29.getTextBounds(textPaint, charSequence, i, i2, rect3);
        return rect3;
    }

    public static final float getCharacterRightBounds(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    public static final int getLineForOffset(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        return (lineStart == i || layout.getLineEnd(lineForOffset) == i) ? lineStart == i ? z ? lineForOffset - 1 : lineForOffset : z ? lineForOffset : lineForOffset + 1 : lineForOffset;
    }

    public static final int getStartOrEndOffsetForRectWithinLine(TextLayout textLayout, Layout layout, Request.Builder builder, int i, RectF rectF, SegmentFinder segmentFinder, NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, boolean z) {
        LayoutHelper$BidiRun[] layoutHelper$BidiRunArr;
        int i2;
        LayoutHelper$BidiRun[] layoutHelper$BidiRunArr2;
        int i3;
        int i4;
        int nextEndBoundary;
        int i5;
        int previousStartBoundary;
        Bidi createLineBidi;
        boolean z2;
        float f;
        float f2;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i6 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i6];
        Layout layout2 = textLayout.layout;
        int lineStart2 = layout2.getLineStart(i);
        int lineEnd2 = textLayout.getLineEnd(i);
        if (i6 < (lineEnd2 - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        RelativeScroller relativeScroller = new RelativeScroller(textLayout);
        boolean z3 = false;
        boolean z4 = layout2.getParagraphDirection(i) == 1;
        int i7 = 0;
        while (lineStart2 < lineEnd2) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z4 && !isRtlCharAt) {
                f = relativeScroller.get(lineStart2, z3, z3, true);
                f2 = relativeScroller.get(lineStart2 + 1, true, true, true);
                z2 = z4;
            } else if (z4 && isRtlCharAt) {
                z2 = z4;
                f2 = relativeScroller.get(lineStart2, false, false, false);
                f = relativeScroller.get(lineStart2 + 1, true, true, false);
            } else {
                z2 = z4;
                if (isRtlCharAt) {
                    float f3 = relativeScroller.get(lineStart2, false, false, true);
                    f = relativeScroller.get(lineStart2 + 1, true, true, true);
                    f2 = f3;
                } else {
                    f = relativeScroller.get(lineStart2, false, false, false);
                    f2 = relativeScroller.get(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i7] = f;
            fArr[i7 + 1] = f2;
            i7 += 2;
            lineStart2++;
            z4 = z2;
            z3 = false;
        }
        Layout layout3 = (Layout) builder.url;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd3 = layout3.getLineEnd(i);
        int paragraphForOffset = builder.getParagraphForOffset(lineStart3, false);
        int paragraphStart = builder.getParagraphStart(paragraphForOffset);
        int i8 = lineStart3 - paragraphStart;
        int i9 = lineEnd3 - paragraphStart;
        Bidi analyzeBidi = builder.analyzeBidi(paragraphForOffset);
        if (analyzeBidi == null || (createLineBidi = analyzeBidi.createLineBidi(i8, i9)) == null) {
            layoutHelper$BidiRunArr = new LayoutHelper$BidiRun[]{new LayoutHelper$BidiRun(lineStart3, lineEnd3, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = createLineBidi.getRunCount();
            layoutHelper$BidiRunArr = new LayoutHelper$BidiRun[runCount];
            int i10 = 0;
            while (i10 < runCount) {
                int i11 = runCount;
                layoutHelper$BidiRunArr[i10] = new LayoutHelper$BidiRun(createLineBidi.getRunStart(i10) + lineStart3, createLineBidi.getRunLimit(i10) + lineStart3, createLineBidi.getRunLevel(i10) % 2 == 1);
                i10++;
                runCount = i11;
            }
        }
        IntProgression intRange = z ? new IntRange(0, layoutHelper$BidiRunArr.length - 1, 1) : new IntProgression(layoutHelper$BidiRunArr.length - 1, 0, -1);
        int i12 = intRange.first;
        int i13 = intRange.last;
        int i14 = intRange.step;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return -1;
        }
        while (true) {
            LayoutHelper$BidiRun layoutHelper$BidiRun = layoutHelper$BidiRunArr[i12];
            boolean z5 = layoutHelper$BidiRun.isRtl;
            int i15 = layoutHelper$BidiRun.start;
            int i16 = layoutHelper$BidiRun.end;
            float f4 = z5 ? fArr[((i16 - 1) - lineStart) * 2] : fArr[(i15 - lineStart) * 2];
            float characterRightBounds = z5 ? getCharacterRightBounds(i15, lineStart, fArr) : getCharacterRightBounds(i16 - 1, lineStart, fArr);
            boolean z6 = layoutHelper$BidiRun.isRtl;
            if (z) {
                float f5 = rectF.left;
                if (characterRightBounds >= f5) {
                    layoutHelper$BidiRunArr2 = layoutHelper$BidiRunArr;
                    float f6 = rectF.right;
                    if (f4 <= f6) {
                        if ((z6 || f5 > f4) && (!z6 || f6 < characterRightBounds)) {
                            int i17 = i15;
                            i5 = i16;
                            while (true) {
                                i2 = i14;
                                if (i5 - i17 <= 1) {
                                    break;
                                }
                                int i18 = (i5 + i17) / 2;
                                float f7 = fArr[(i18 - lineStart) * 2];
                                if ((z6 || f7 <= rectF.left) && (!z6 || f7 >= rectF.right)) {
                                    i17 = i18;
                                } else {
                                    i5 = i18;
                                }
                                i14 = i2;
                            }
                            if (!z6) {
                                i5 = i17;
                            }
                        } else {
                            i2 = i14;
                            i5 = i15;
                        }
                        int nextEndBoundary2 = segmentFinder.nextEndBoundary(i5);
                        if (nextEndBoundary2 != -1 && (previousStartBoundary = segmentFinder.previousStartBoundary(nextEndBoundary2)) < i16) {
                            if (previousStartBoundary >= i15) {
                                i15 = previousStartBoundary;
                            }
                            if (nextEndBoundary2 > i16) {
                                nextEndBoundary2 = i16;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i19 = nextEndBoundary2;
                            while (true) {
                                rectF2.left = z6 ? fArr[((i19 - 1) - lineStart) * 2] : fArr[(i15 - lineStart) * 2];
                                rectF2.right = z6 ? getCharacterRightBounds(i15, lineStart, fArr) : getCharacterRightBounds(i19 - 1, lineStart, fArr);
                                if (!((Boolean) nodeCoordinator$drawBlock$1.invoke(rectF2, rectF)).booleanValue()) {
                                    i15 = segmentFinder.nextStartBoundary(i15);
                                    if (i15 == -1 || i15 >= i16) {
                                        break;
                                    }
                                    i19 = segmentFinder.nextEndBoundary(i15);
                                    if (i19 > i16) {
                                        i19 = i16;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    } else {
                        i2 = i14;
                    }
                } else {
                    i2 = i14;
                    layoutHelper$BidiRunArr2 = layoutHelper$BidiRunArr;
                }
                i15 = -1;
            } else {
                i2 = i14;
                layoutHelper$BidiRunArr2 = layoutHelper$BidiRunArr;
                float f8 = rectF.left;
                if (characterRightBounds >= f8) {
                    float f9 = rectF.right;
                    if (f4 <= f9) {
                        if ((z6 || f9 < characterRightBounds) && (!z6 || f8 > f4)) {
                            int i20 = i15;
                            int i21 = i16;
                            while (i21 - i20 > 1) {
                                int i22 = (i21 + i20) / 2;
                                float f10 = fArr[(i22 - lineStart) * 2];
                                int i23 = i21;
                                if ((z6 || f10 <= rectF.right) && (!z6 || f10 >= rectF.left)) {
                                    i21 = i23;
                                    i20 = i22;
                                } else {
                                    i21 = i22;
                                }
                            }
                            i4 = z6 ? i21 : i20;
                        } else {
                            i4 = i16 - 1;
                        }
                        int previousStartBoundary2 = segmentFinder.previousStartBoundary(i4 + 1);
                        if (previousStartBoundary2 != -1 && (nextEndBoundary = segmentFinder.nextEndBoundary(previousStartBoundary2)) > i15) {
                            if (previousStartBoundary2 < i15) {
                                previousStartBoundary2 = i15;
                            }
                            if (nextEndBoundary <= i16) {
                                i16 = nextEndBoundary;
                            }
                            RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i24 = previousStartBoundary2;
                            while (true) {
                                rectF3.left = z6 ? fArr[((i16 - 1) - lineStart) * 2] : fArr[(i24 - lineStart) * 2];
                                rectF3.right = z6 ? getCharacterRightBounds(i24, lineStart, fArr) : getCharacterRightBounds(i16 - 1, lineStart, fArr);
                                if (!((Boolean) nodeCoordinator$drawBlock$1.invoke(rectF3, rectF)).booleanValue()) {
                                    i16 = segmentFinder.previousEndBoundary(i16);
                                    if (i16 == -1 || i16 <= i15) {
                                        break;
                                    }
                                    i24 = segmentFinder.previousStartBoundary(i16);
                                    if (i24 < i15) {
                                        i24 = i15;
                                    }
                                } else {
                                    i3 = i16;
                                    break;
                                }
                            }
                        }
                    }
                }
                i3 = -1;
                i15 = i3;
            }
            if (i15 >= 0) {
                return i15;
            }
            if (i12 == i13) {
                return -1;
            }
            i12 += i2;
            layoutHelper$BidiRunArr = layoutHelper$BidiRunArr2;
            i14 = i2;
        }
    }

    public static final boolean hasSpan(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
