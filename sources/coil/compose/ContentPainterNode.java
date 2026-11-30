package coil.compose;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.size.RealSizeResolver;
import coil.util.Collections;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class ContentPainterNode extends Modifier.Node implements DrawModifierNode, LayoutModifierNode {
    public Alignment alignment;
    public float alpha;
    public BlendModeColorFilter colorFilter;
    public ContentScale contentScale;
    public AsyncImagePainter painter;

    /* renamed from: calculateScaledSize-E7KxVPU$1, reason: not valid java name */
    public final long m654calculateScaledSizeE7KxVPU$1(long j) {
        if (Size.m295isEmptyimpl(j)) {
            return 0L;
        }
        long mo394getIntrinsicSizeNHjbRc = this.painter.mo394getIntrinsicSizeNHjbRc();
        if (mo394getIntrinsicSizeNHjbRc == 9205357640488583168L) {
            return j;
        }
        float m294getWidthimpl = Size.m294getWidthimpl(mo394getIntrinsicSizeNHjbRc);
        if (Float.isInfinite(m294getWidthimpl) || Float.isNaN(m294getWidthimpl)) {
            m294getWidthimpl = Size.m294getWidthimpl(j);
        }
        float m292getHeightimpl = Size.m292getHeightimpl(mo394getIntrinsicSizeNHjbRc);
        if (Float.isInfinite(m292getHeightimpl) || Float.isNaN(m292getHeightimpl)) {
            m292getHeightimpl = Size.m292getHeightimpl(j);
        }
        long Size = FragmentManager$FragmentIntentSenderContract.Size(m294getWidthimpl, m292getHeightimpl);
        long mo414computeScaleFactorH7hwNQA = this.contentScale.mo414computeScaleFactorH7hwNQA(Size, j);
        long j2 = ScaleFactor.Unspecified;
        if (mo414computeScaleFactorH7hwNQA == j2) {
            TsUtil.throwIllegalStateException("ScaleFactor is unspecified");
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (mo414computeScaleFactorH7hwNQA >> 32));
        if (!Float.isInfinite(intBitsToFloat) && !Float.isNaN(intBitsToFloat)) {
            if (mo414computeScaleFactorH7hwNQA == j2) {
                TsUtil.throwIllegalStateException("ScaleFactor is unspecified");
                throw null;
            }
            float intBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & mo414computeScaleFactorH7hwNQA));
            if (!Float.isInfinite(intBitsToFloat2) && !Float.isNaN(intBitsToFloat2)) {
                return LayoutIdKt.m429timesUQTWf7w(Size, mo414computeScaleFactorH7hwNQA);
            }
        }
        return j;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        long m654calculateScaledSizeE7KxVPU$1 = m654calculateScaledSizeE7KxVPU$1(canvasDrawScope.mo391getSizeNHjbRc());
        Alignment alignment = this.alignment;
        RealSizeResolver realSizeResolver = UtilsKt.OriginalSizeResolver;
        long IntSize = IntSizeKt.IntSize(MathKt.roundToInt(Size.m294getWidthimpl(m654calculateScaledSizeE7KxVPU$1)), MathKt.roundToInt(Size.m292getHeightimpl(m654calculateScaledSizeE7KxVPU$1)));
        long mo391getSizeNHjbRc = canvasDrawScope.mo391getSizeNHjbRc();
        long mo243alignKFBX0sM = alignment.mo243alignKFBX0sM(IntSize, IntSizeKt.IntSize(MathKt.roundToInt(Size.m294getWidthimpl(mo391getSizeNHjbRc)), MathKt.roundToInt(Size.m292getHeightimpl(mo391getSizeNHjbRc))), layoutNodeDrawScope.getLayoutDirection());
        float f = (int) (mo243alignKFBX0sM >> 32);
        float f2 = (int) (mo243alignKFBX0sM & 4294967295L);
        ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(f, f2);
        this.painter.m395drawx_KDEd0(layoutNodeDrawScope, m654calculateScaledSizeE7KxVPU$1, this.alpha, this.colorFilter);
        ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(-f, -f2);
        layoutNodeDrawScope.drawContent();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (this.painter.mo394getIntrinsicSizeNHjbRc() == 9205357640488583168L) {
            return measurable.maxIntrinsicHeight(i);
        }
        int maxIntrinsicHeight = measurable.maxIntrinsicHeight(Constraints.m565getMaxWidthimpl(m655modifyConstraintsZezNO4M$1(MathKt.Constraints$default(i, 0, 13))));
        return Math.max(MathKt.roundToInt(Size.m292getHeightimpl(m654calculateScaledSizeE7KxVPU$1(FragmentManager$FragmentIntentSenderContract.Size(i, maxIntrinsicHeight)))), maxIntrinsicHeight);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (this.painter.mo394getIntrinsicSizeNHjbRc() == 9205357640488583168L) {
            return measurable.maxIntrinsicWidth(i);
        }
        int maxIntrinsicWidth = measurable.maxIntrinsicWidth(Constraints.m564getMaxHeightimpl(m655modifyConstraintsZezNO4M$1(MathKt.Constraints$default(0, i, 7))));
        return Math.max(MathKt.roundToInt(Size.m294getWidthimpl(m654calculateScaledSizeE7KxVPU$1(FragmentManager$FragmentIntentSenderContract.Size(maxIntrinsicWidth, i)))), maxIntrinsicWidth);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(m655modifyConstraintsZezNO4M$1(j));
        return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new ContentPainterNode$$ExternalSyntheticLambda0(mo415measureBRTryo0, 0));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (this.painter.mo394getIntrinsicSizeNHjbRc() == 9205357640488583168L) {
            return measurable.minIntrinsicHeight(i);
        }
        int minIntrinsicHeight = measurable.minIntrinsicHeight(Constraints.m565getMaxWidthimpl(m655modifyConstraintsZezNO4M$1(MathKt.Constraints$default(i, 0, 13))));
        return Math.max(MathKt.roundToInt(Size.m292getHeightimpl(m654calculateScaledSizeE7KxVPU$1(FragmentManager$FragmentIntentSenderContract.Size(i, minIntrinsicHeight)))), minIntrinsicHeight);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (this.painter.mo394getIntrinsicSizeNHjbRc() == 9205357640488583168L) {
            return measurable.minIntrinsicWidth(i);
        }
        int minIntrinsicWidth = measurable.minIntrinsicWidth(Constraints.m564getMaxHeightimpl(m655modifyConstraintsZezNO4M$1(MathKt.Constraints$default(0, i, 7))));
        return Math.max(MathKt.roundToInt(Size.m294getWidthimpl(m654calculateScaledSizeE7KxVPU$1(FragmentManager$FragmentIntentSenderContract.Size(minIntrinsicWidth, i)))), minIntrinsicWidth);
    }

    /* renamed from: modifyConstraints-ZezNO4M$1, reason: not valid java name */
    public final long m655modifyConstraintsZezNO4M$1(long j) {
        float m567getMinWidthimpl;
        int m566getMinHeightimpl;
        float coerceIn;
        boolean m563getHasFixedWidthimpl = Constraints.m563getHasFixedWidthimpl(j);
        boolean m562getHasFixedHeightimpl = Constraints.m562getHasFixedHeightimpl(j);
        if (m563getHasFixedWidthimpl && m562getHasFixedHeightimpl) {
            return j;
        }
        boolean z = Constraints.m561getHasBoundedWidthimpl(j) && Constraints.m560getHasBoundedHeightimpl(j);
        long mo394getIntrinsicSizeNHjbRc = this.painter.mo394getIntrinsicSizeNHjbRc();
        if (mo394getIntrinsicSizeNHjbRc == 9205357640488583168L) {
            return z ? Constraints.m558copyZbe2FdA$default(j, Constraints.m565getMaxWidthimpl(j), 0, Constraints.m564getMaxHeightimpl(j), 0, 10) : j;
        }
        if (z && (m563getHasFixedWidthimpl || m562getHasFixedHeightimpl)) {
            m567getMinWidthimpl = Constraints.m565getMaxWidthimpl(j);
            m566getMinHeightimpl = Constraints.m564getMaxHeightimpl(j);
        } else {
            float m294getWidthimpl = Size.m294getWidthimpl(mo394getIntrinsicSizeNHjbRc);
            float m292getHeightimpl = Size.m292getHeightimpl(mo394getIntrinsicSizeNHjbRc);
            if (Float.isInfinite(m294getWidthimpl) || Float.isNaN(m294getWidthimpl)) {
                m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
            } else {
                RealSizeResolver realSizeResolver = UtilsKt.OriginalSizeResolver;
                m567getMinWidthimpl = Collections.coerceIn(m294getWidthimpl, Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j));
            }
            if (!Float.isInfinite(m292getHeightimpl) && !Float.isNaN(m292getHeightimpl)) {
                RealSizeResolver realSizeResolver2 = UtilsKt.OriginalSizeResolver;
                coerceIn = Collections.coerceIn(m292getHeightimpl, Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j));
                long m654calculateScaledSizeE7KxVPU$1 = m654calculateScaledSizeE7KxVPU$1(FragmentManager$FragmentIntentSenderContract.Size(m567getMinWidthimpl, coerceIn));
                return Constraints.m558copyZbe2FdA$default(j, MathKt.m718constrainWidthK40F9xA(j, MathKt.roundToInt(Size.m294getWidthimpl(m654calculateScaledSizeE7KxVPU$1))), 0, MathKt.m717constrainHeightK40F9xA(j, MathKt.roundToInt(Size.m292getHeightimpl(m654calculateScaledSizeE7KxVPU$1))), 0, 10);
            }
            m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
        }
        coerceIn = m566getMinHeightimpl;
        long m654calculateScaledSizeE7KxVPU$12 = m654calculateScaledSizeE7KxVPU$1(FragmentManager$FragmentIntentSenderContract.Size(m567getMinWidthimpl, coerceIn));
        return Constraints.m558copyZbe2FdA$default(j, MathKt.m718constrainWidthK40F9xA(j, MathKt.roundToInt(Size.m294getWidthimpl(m654calculateScaledSizeE7KxVPU$12))), 0, MathKt.m717constrainHeightK40F9xA(j, MathKt.roundToInt(Size.m292getHeightimpl(m654calculateScaledSizeE7KxVPU$12))), 0, 10);
    }
}
