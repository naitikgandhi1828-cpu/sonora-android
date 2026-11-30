package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    public boolean enforceIncoming;
    public float maxHeight;
    public float maxWidth;
    public float minHeight;
    public float minWidth;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r5 != Integer.MAX_VALUE) goto L24;
     */
    /* renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m109getTargetConstraintsOenEA2s(IntrinsicMeasureScope intrinsicMeasureScope) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (Dp.m572equalsimpl0(this.maxWidth, Float.NaN)) {
            i = Integer.MAX_VALUE;
        } else {
            i = intrinsicMeasureScope.mo53roundToPx0680j_4(this.maxWidth);
            if (i < 0) {
                i = 0;
            }
        }
        if (Dp.m572equalsimpl0(this.maxHeight, Float.NaN)) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = intrinsicMeasureScope.mo53roundToPx0680j_4(this.maxHeight);
            if (i2 < 0) {
                i2 = 0;
            }
        }
        if (!Dp.m572equalsimpl0(this.minWidth, Float.NaN)) {
            i3 = intrinsicMeasureScope.mo53roundToPx0680j_4(this.minWidth);
            if (i3 > i) {
                i3 = i;
            }
            if (i3 < 0) {
                i3 = 0;
            }
        }
        i3 = 0;
        if (!Dp.m572equalsimpl0(this.minHeight, Float.NaN)) {
            int mo53roundToPx0680j_4 = intrinsicMeasureScope.mo53roundToPx0680j_4(this.minHeight);
            if (mo53roundToPx0680j_4 > i2) {
                mo53roundToPx0680j_4 = i2;
            }
            if (mo53roundToPx0680j_4 < 0) {
                mo53roundToPx0680j_4 = 0;
            }
            if (mo53roundToPx0680j_4 != Integer.MAX_VALUE) {
                i4 = mo53roundToPx0680j_4;
            }
        }
        return MathKt.Constraints(i3, i, i4, i2);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long m109getTargetConstraintsOenEA2s = m109getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        return Constraints.m562getHasFixedHeightimpl(m109getTargetConstraintsOenEA2s) ? Constraints.m564getMaxHeightimpl(m109getTargetConstraintsOenEA2s) : MathKt.m717constrainHeightK40F9xA(m109getTargetConstraintsOenEA2s, measurable.maxIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long m109getTargetConstraintsOenEA2s = m109getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        return Constraints.m563getHasFixedWidthimpl(m109getTargetConstraintsOenEA2s) ? Constraints.m565getMaxWidthimpl(m109getTargetConstraintsOenEA2s) : MathKt.m718constrainWidthK40F9xA(m109getTargetConstraintsOenEA2s, measurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int m567getMinWidthimpl;
        int m565getMaxWidthimpl;
        int m566getMinHeightimpl;
        int m564getMaxHeightimpl;
        long Constraints;
        long m109getTargetConstraintsOenEA2s = m109getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            Constraints = MathKt.m716constrainN9IONVI(j, m109getTargetConstraintsOenEA2s);
        } else {
            if (Dp.m572equalsimpl0(this.minWidth, Float.NaN)) {
                m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
                int m565getMaxWidthimpl2 = Constraints.m565getMaxWidthimpl(m109getTargetConstraintsOenEA2s);
                if (m567getMinWidthimpl > m565getMaxWidthimpl2) {
                    m567getMinWidthimpl = m565getMaxWidthimpl2;
                }
            } else {
                m567getMinWidthimpl = Constraints.m567getMinWidthimpl(m109getTargetConstraintsOenEA2s);
            }
            if (Dp.m572equalsimpl0(this.maxWidth, Float.NaN)) {
                m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
                int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(m109getTargetConstraintsOenEA2s);
                if (m565getMaxWidthimpl < m567getMinWidthimpl2) {
                    m565getMaxWidthimpl = m567getMinWidthimpl2;
                }
            } else {
                m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m109getTargetConstraintsOenEA2s);
            }
            if (Dp.m572equalsimpl0(this.minHeight, Float.NaN)) {
                m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
                int m564getMaxHeightimpl2 = Constraints.m564getMaxHeightimpl(m109getTargetConstraintsOenEA2s);
                if (m566getMinHeightimpl > m564getMaxHeightimpl2) {
                    m566getMinHeightimpl = m564getMaxHeightimpl2;
                }
            } else {
                m566getMinHeightimpl = Constraints.m566getMinHeightimpl(m109getTargetConstraintsOenEA2s);
            }
            if (Dp.m572equalsimpl0(this.maxHeight, Float.NaN)) {
                m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
                int m566getMinHeightimpl2 = Constraints.m566getMinHeightimpl(m109getTargetConstraintsOenEA2s);
                if (m564getMaxHeightimpl < m566getMinHeightimpl2) {
                    m564getMaxHeightimpl = m566getMinHeightimpl2;
                }
            } else {
                m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(m109getTargetConstraintsOenEA2s);
            }
            Constraints = MathKt.Constraints(m567getMinWidthimpl, m565getMaxWidthimpl, m566getMinHeightimpl, m564getMaxHeightimpl);
        }
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(Constraints);
        return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 7));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long m109getTargetConstraintsOenEA2s = m109getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        return Constraints.m562getHasFixedHeightimpl(m109getTargetConstraintsOenEA2s) ? Constraints.m564getMaxHeightimpl(m109getTargetConstraintsOenEA2s) : MathKt.m717constrainHeightK40F9xA(m109getTargetConstraintsOenEA2s, measurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long m109getTargetConstraintsOenEA2s = m109getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        return Constraints.m563getHasFixedWidthimpl(m109getTargetConstraintsOenEA2s) ? Constraints.m565getMaxWidthimpl(m109getTargetConstraintsOenEA2s) : MathKt.m718constrainWidthK40F9xA(m109getTargetConstraintsOenEA2s, measurable.minIntrinsicWidth(i));
    }
}
