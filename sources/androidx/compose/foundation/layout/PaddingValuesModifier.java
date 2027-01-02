package androidx.compose.foundation.layout;

import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class PaddingValuesModifier extends Modifier.Node implements LayoutModifierNode {
    public PaddingValues paddingValues;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float f = 0;
        if (Float.compare(this.paddingValues.mo83calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()), f) < 0 || Float.compare(this.paddingValues.mo85calculateTopPaddingD9Ej5fM(), f) < 0 || Float.compare(this.paddingValues.mo84calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection()), f) < 0 || Float.compare(this.paddingValues.mo82calculateBottomPaddingD9Ej5fM(), f) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int mo53roundToPx0680j_4 = measureScope.mo53roundToPx0680j_4(this.paddingValues.mo84calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo53roundToPx0680j_4(this.paddingValues.mo83calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
        int mo53roundToPx0680j_42 = measureScope.mo53roundToPx0680j_4(this.paddingValues.mo82calculateBottomPaddingD9Ej5fM()) + measureScope.mo53roundToPx0680j_4(this.paddingValues.mo85calculateTopPaddingD9Ej5fM());
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.m722offsetNN6EwU(-mo53roundToPx0680j_4, -mo53roundToPx0680j_42, j));
        return measureScope.layout$1(MathKt.m718constrainWidthK40F9xA(j, mo415measureBRTryo0.width + mo53roundToPx0680j_4), MathKt.m717constrainHeightK40F9xA(j, mo415measureBRTryo0.height + mo53roundToPx0680j_42), EmptyMap.INSTANCE, new AppBarKt$settleAppBar$2(mo415measureBRTryo0, measureScope, this, 9));
    }
}
