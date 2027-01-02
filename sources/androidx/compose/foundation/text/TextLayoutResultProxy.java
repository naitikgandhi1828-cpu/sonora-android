package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public final class TextLayoutResultProxy {
    public LayoutCoordinates decorationBoxCoordinates;
    public LayoutCoordinates innerTextFieldCoordinates = null;
    public final TextLayoutResult value;

    public TextLayoutResultProxy(LayoutCoordinates layoutCoordinates, TextLayoutResult textLayoutResult) {
        this.value = textLayoutResult;
        this.decorationBoxCoordinates = layoutCoordinates;
    }

    /* renamed from: coercedInVisibleBoundsOfInputText-MK-Hz9U, reason: not valid java name */
    public final long m142coercedInVisibleBoundsOfInputTextMKHz9U(long j) {
        Rect rect;
        LayoutCoordinates layoutCoordinates = this.innerTextFieldCoordinates;
        Rect rect2 = Rect.Zero;
        if (layoutCoordinates != null) {
            if (layoutCoordinates.isAttached()) {
                LayoutCoordinates layoutCoordinates2 = this.decorationBoxCoordinates;
                rect = layoutCoordinates2 != null ? layoutCoordinates2.localBoundingBoxOf(layoutCoordinates, true) : null;
            } else {
                rect = rect2;
            }
            if (rect != null) {
                rect2 = rect;
            }
        }
        float m281getXimpl = Offset.m281getXimpl(j);
        float f = rect2.left;
        if (m281getXimpl >= f) {
            float m281getXimpl2 = Offset.m281getXimpl(j);
            f = rect2.right;
            if (m281getXimpl2 <= f) {
                f = Offset.m281getXimpl(j);
            }
        }
        float m282getYimpl = Offset.m282getYimpl(j);
        float f2 = rect2.top;
        if (m282getYimpl >= f2) {
            float m282getYimpl2 = Offset.m282getYimpl(j);
            f2 = rect2.bottom;
            if (m282getYimpl2 <= f2) {
                f2 = Offset.m282getYimpl(j);
            }
        }
        return TsUtil.Offset(f, f2);
    }

    /* renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public final int m143getOffsetForPosition3MmeM6k(long j, boolean z) {
        if (z) {
            j = m142coercedInVisibleBoundsOfInputTextMKHz9U(j);
        }
        return this.value.multiParagraph.m511getOffsetForPositionk4lQ0M(m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release(j));
    }

    /* renamed from: isPositionOnText-k-4lQ0M, reason: not valid java name */
    public final boolean m144isPositionOnTextk4lQ0M(long j) {
        long m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release = m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release(m142coercedInVisibleBoundsOfInputTextMKHz9U(j));
        float m282getYimpl = Offset.m282getYimpl(m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release);
        TextLayoutResult textLayoutResult = this.value;
        int lineForVerticalPosition = textLayoutResult.multiParagraph.getLineForVerticalPosition(m282getYimpl);
        return Offset.m281getXimpl(m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release) >= textLayoutResult.getLineLeft(lineForVerticalPosition) && Offset.m281getXimpl(m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release) <= textLayoutResult.getLineRight(lineForVerticalPosition);
    }

    /* renamed from: translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release(long j) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.innerTextFieldCoordinates;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.isAttached()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.decorationBoxCoordinates) != null) {
                LayoutCoordinates layoutCoordinates3 = layoutCoordinates.isAttached() ? layoutCoordinates : null;
                if (layoutCoordinates3 != null) {
                    return layoutCoordinates2.mo421localPositionOfR5De75A(layoutCoordinates3, j);
                }
            }
        }
        return j;
    }

    /* renamed from: translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release(long j) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.innerTextFieldCoordinates;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.isAttached()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.decorationBoxCoordinates) != null) {
                LayoutCoordinates layoutCoordinates3 = layoutCoordinates.isAttached() ? layoutCoordinates : null;
                if (layoutCoordinates3 != null) {
                    return layoutCoordinates3.mo421localPositionOfR5De75A(layoutCoordinates2, j);
                }
            }
        }
        return j;
    }
}
