package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import coil.util.Collections;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class FillNode extends Modifier.Node implements LayoutModifierNode {
    public int direction;
    public float fraction;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int m567getMinWidthimpl;
        int m565getMaxWidthimpl;
        int m566getMinHeightimpl;
        int m564getMaxHeightimpl;
        if (!Constraints.m561getHasBoundedWidthimpl(j) || this.direction == 1) {
            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
            m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
        } else {
            m567getMinWidthimpl = Collections.coerceIn(Math.round(Constraints.m565getMaxWidthimpl(j) * this.fraction), Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j));
            m565getMaxWidthimpl = m567getMinWidthimpl;
        }
        if (!Constraints.m560getHasBoundedHeightimpl(j) || this.direction == 2) {
            m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
            m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
        } else {
            m566getMinHeightimpl = Collections.coerceIn(Math.round(Constraints.m564getMaxHeightimpl(j) * this.fraction), Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j));
            m564getMaxHeightimpl = m566getMinHeightimpl;
        }
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.Constraints(m567getMinWidthimpl, m565getMaxWidthimpl, m566getMinHeightimpl, m564getMaxHeightimpl));
        return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 5));
    }
}
