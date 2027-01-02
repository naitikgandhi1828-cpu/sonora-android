package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import coil.util.Collections;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {
    public Lambda alignmentCallback;
    public int direction;
    public boolean unbounded;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.Constraints(this.direction != 1 ? 0 : Constraints.m567getMinWidthimpl(j), (this.direction == 1 || !this.unbounded) ? Constraints.m565getMaxWidthimpl(j) : Integer.MAX_VALUE, this.direction == 2 ? Constraints.m566getMinHeightimpl(j) : 0, (this.direction == 2 || !this.unbounded) ? Constraints.m564getMaxHeightimpl(j) : Integer.MAX_VALUE));
        final int coerceIn = Collections.coerceIn(mo415measureBRTryo0.width, Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j));
        final int coerceIn2 = Collections.coerceIn(mo415measureBRTryo0.height, Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j));
        return measureScope.layout$1(coerceIn, coerceIn2, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.foundation.layout.WrapContentNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ?? r0 = WrapContentNode.this.alignmentCallback;
                Placeable placeable = mo415measureBRTryo0;
                Placeable.PlacementScope.m436place70tqf50$default((Placeable.PlacementScope) obj, placeable, ((IntOffset) r0.invoke(new IntSize(IntSizeKt.IntSize(coerceIn - placeable.width, coerceIn2 - placeable.height)), measureScope.getLayoutDirection())).packedValue);
                return Unit.INSTANCE;
            }
        });
    }
}
