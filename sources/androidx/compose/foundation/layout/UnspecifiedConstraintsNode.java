package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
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
public final class UnspecifiedConstraintsNode extends Modifier.Node implements LayoutModifierNode {
    public float minHeight;
    public float minWidth;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int maxIntrinsicHeight = measurable.maxIntrinsicHeight(i);
        int mo53roundToPx0680j_4 = !Dp.m572equalsimpl0(this.minHeight, Float.NaN) ? lookaheadCapablePlaceable.mo53roundToPx0680j_4(this.minHeight) : 0;
        return maxIntrinsicHeight < mo53roundToPx0680j_4 ? mo53roundToPx0680j_4 : maxIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int maxIntrinsicWidth = measurable.maxIntrinsicWidth(i);
        int mo53roundToPx0680j_4 = !Dp.m572equalsimpl0(this.minWidth, Float.NaN) ? lookaheadCapablePlaceable.mo53roundToPx0680j_4(this.minWidth) : 0;
        return maxIntrinsicWidth < mo53roundToPx0680j_4 ? mo53roundToPx0680j_4 : maxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int m567getMinWidthimpl;
        int i = 0;
        if (Dp.m572equalsimpl0(this.minWidth, Float.NaN) || Constraints.m567getMinWidthimpl(j) != 0) {
            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
        } else {
            m567getMinWidthimpl = measureScope.mo53roundToPx0680j_4(this.minWidth);
            int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
            if (m567getMinWidthimpl > m565getMaxWidthimpl) {
                m567getMinWidthimpl = m565getMaxWidthimpl;
            }
            if (m567getMinWidthimpl < 0) {
                m567getMinWidthimpl = 0;
            }
        }
        int m565getMaxWidthimpl2 = Constraints.m565getMaxWidthimpl(j);
        if (Dp.m572equalsimpl0(this.minHeight, Float.NaN) || Constraints.m566getMinHeightimpl(j) != 0) {
            i = Constraints.m566getMinHeightimpl(j);
        } else {
            int mo53roundToPx0680j_4 = measureScope.mo53roundToPx0680j_4(this.minHeight);
            int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
            if (mo53roundToPx0680j_4 > m564getMaxHeightimpl) {
                mo53roundToPx0680j_4 = m564getMaxHeightimpl;
            }
            if (mo53roundToPx0680j_4 >= 0) {
                i = mo53roundToPx0680j_4;
            }
        }
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.Constraints(m567getMinWidthimpl, m565getMaxWidthimpl2, i, Constraints.m564getMaxHeightimpl(j)));
        return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 8));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int minIntrinsicHeight = measurable.minIntrinsicHeight(i);
        int mo53roundToPx0680j_4 = !Dp.m572equalsimpl0(this.minHeight, Float.NaN) ? lookaheadCapablePlaceable.mo53roundToPx0680j_4(this.minHeight) : 0;
        return minIntrinsicHeight < mo53roundToPx0680j_4 ? mo53roundToPx0680j_4 : minIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int minIntrinsicWidth = measurable.minIntrinsicWidth(i);
        int mo53roundToPx0680j_4 = !Dp.m572equalsimpl0(this.minWidth, Float.NaN) ? lookaheadCapablePlaceable.mo53roundToPx0680j_4(this.minWidth) : 0;
        return minIntrinsicWidth < mo53roundToPx0680j_4 ? mo53roundToPx0680j_4 : minIntrinsicWidth;
    }
}
