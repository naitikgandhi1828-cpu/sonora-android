package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.text.MultiParagraph$getPathForRange$2;
import androidx.compose.ui.unit.Dp;
import coil.util.Collections;
import kotlin.collections.EmptyMap;

/* loaded from: classes.dex */
public final class MinimumInteractiveModifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float f = 0;
        float coerceAtLeast = Collections.coerceAtLeast(((Dp) Snake.currentValueOf(this, InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize)).value, f);
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(j);
        boolean z = this.isAttached && !Float.isNaN(coerceAtLeast) && Float.compare(coerceAtLeast, f) > 0;
        int mo53roundToPx0680j_4 = Float.isNaN(coerceAtLeast) ? 0 : measureScope.mo53roundToPx0680j_4(coerceAtLeast);
        int max = z ? Math.max(mo415measureBRTryo0.width, mo53roundToPx0680j_4) : mo415measureBRTryo0.width;
        int max2 = z ? Math.max(mo415measureBRTryo0.height, mo53roundToPx0680j_4) : mo415measureBRTryo0.height;
        return measureScope.layout$1(max, max2, EmptyMap.INSTANCE, new MultiParagraph$getPathForRange$2(max, max2, mo415measureBRTryo0));
    }
}
