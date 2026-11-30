package androidx.compose.material3.internal;

import androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1 extends Lambda implements Function3 {
    public static final AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1 INSTANCE = new AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1(3);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        long j = ((Constraints) obj3).value;
        int mo53roundToPx0680j_4 = measureScope.mo53roundToPx0680j_4(AccessibilityUtilKt.HorizontalSemanticsBoundsPadding);
        int i = mo53roundToPx0680j_4 * 2;
        Placeable mo415measureBRTryo0 = ((Measurable) obj2).mo415measureBRTryo0(MathKt.m722offsetNN6EwU(i, 0, j));
        int i2 = mo415measureBRTryo0.height;
        return measureScope.layout$1(mo415measureBRTryo0.width - i, i2, EmptyMap.INSTANCE, new ProgressIndicatorKt$IncreaseSemanticsBounds$1$1(mo53roundToPx0680j_4, 1, mo415measureBRTryo0));
    }
}
