package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class IntrinsicWidthNode extends Modifier.Node implements LayoutModifierNode {
    public boolean enforceIncoming;
    public int width;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return measurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return this.width == 1 ? measurable.minIntrinsicWidth(i) : measurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int minIntrinsicWidth = this.width == 1 ? measurable.minIntrinsicWidth(Constraints.m564getMaxHeightimpl(j)) : measurable.maxIntrinsicWidth(Constraints.m564getMaxHeightimpl(j));
        if (minIntrinsicWidth < 0) {
            minIntrinsicWidth = 0;
        }
        if (minIntrinsicWidth >= 0) {
            long createConstraints = MathKt.createConstraints(minIntrinsicWidth, minIntrinsicWidth, 0, Integer.MAX_VALUE);
            if (this.enforceIncoming) {
                createConstraints = MathKt.m716constrainN9IONVI(j, createConstraints);
            }
            Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(createConstraints);
            return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 6));
        }
        TextRangeKt.throwIllegalArgumentException("width(" + minIntrinsicWidth + ") must be >= 0");
        throw null;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return this.width == 1 ? measurable.minIntrinsicWidth(i) : measurable.maxIntrinsicWidth(i);
    }
}
