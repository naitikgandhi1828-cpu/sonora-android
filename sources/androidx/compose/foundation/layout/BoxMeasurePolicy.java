package androidx.compose.foundation.layout;

import androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class BoxMeasurePolicy implements MeasurePolicy {
    public final Alignment alignment;
    public final boolean propagateMinConstraints;

    public BoxMeasurePolicy(Alignment alignment, boolean z) {
        this.alignment = alignment;
        this.propagateMinConstraints = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) obj;
        return Intrinsics.areEqual(this.alignment, boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.propagateMinConstraints) + (this.alignment.hashCode() * 31);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(final MeasureScope measureScope, List list, long j) {
        int m567getMinWidthimpl;
        int m566getMinHeightimpl;
        Placeable mo415measureBRTryo0;
        boolean isEmpty = list.isEmpty();
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (isEmpty) {
            return measureScope.layout$1(Constraints.m567getMinWidthimpl(j), Constraints.m566getMinHeightimpl(j), emptyMap, BoxMeasurePolicy$measure$1.INSTANCE);
        }
        long m558copyZbe2FdA$default = this.propagateMinConstraints ? j : Constraints.m558copyZbe2FdA$default(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            final Measurable measurable = (Measurable) list.get(0);
            Object parentData = measurable.getParentData();
            BoxChildDataNode boxChildDataNode = parentData instanceof BoxChildDataNode ? (BoxChildDataNode) parentData : null;
            if (boxChildDataNode != null ? boxChildDataNode.matchParentSize : false) {
                m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
                m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
                int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j);
                int m566getMinHeightimpl2 = Constraints.m566getMinHeightimpl(j);
                if (!(m567getMinWidthimpl2 >= 0 && m566getMinHeightimpl2 >= 0)) {
                    TextRangeKt.throwIllegalArgumentException("width(" + m567getMinWidthimpl2 + ") and height(" + m566getMinHeightimpl2 + ") must be >= 0");
                    throw null;
                }
                mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.createConstraints(m567getMinWidthimpl2, m567getMinWidthimpl2, m566getMinHeightimpl2, m566getMinHeightimpl2));
            } else {
                mo415measureBRTryo0 = measurable.mo415measureBRTryo0(m558copyZbe2FdA$default);
                m567getMinWidthimpl = Math.max(Constraints.m567getMinWidthimpl(j), mo415measureBRTryo0.width);
                m566getMinHeightimpl = Math.max(Constraints.m566getMinHeightimpl(j), mo415measureBRTryo0.height);
            }
            final int i = m567getMinWidthimpl;
            final int i2 = m566getMinHeightimpl;
            final Placeable placeable = mo415measureBRTryo0;
            return measureScope.layout$1(i, i2, emptyMap, new Function1() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                    Alignment alignment = this.alignment;
                    BoxKt.access$placeInBox((Placeable.PlacementScope) obj, Placeable.this, measurable, layoutDirection, i, i2, alignment);
                    return Unit.INSTANCE;
                }
            });
        }
        Placeable[] placeableArr = new Placeable[list.size()];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = Constraints.m567getMinWidthimpl(j);
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = Constraints.m566getMinHeightimpl(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            Measurable measurable2 = (Measurable) list.get(i3);
            Object parentData2 = measurable2.getParentData();
            BoxChildDataNode boxChildDataNode2 = parentData2 instanceof BoxChildDataNode ? (BoxChildDataNode) parentData2 : null;
            if (boxChildDataNode2 != null ? boxChildDataNode2.matchParentSize : false) {
                z = true;
            } else {
                Placeable mo415measureBRTryo02 = measurable2.mo415measureBRTryo0(m558copyZbe2FdA$default);
                placeableArr[i3] = mo415measureBRTryo02;
                ref$IntRef.element = Math.max(ref$IntRef.element, mo415measureBRTryo02.width);
                ref$IntRef2.element = Math.max(ref$IntRef2.element, mo415measureBRTryo02.height);
            }
        }
        if (z) {
            int i4 = ref$IntRef.element;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = ref$IntRef2.element;
            long Constraints = MathKt.Constraints(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Measurable measurable3 = (Measurable) list.get(i7);
                Object parentData3 = measurable3.getParentData();
                BoxChildDataNode boxChildDataNode3 = parentData3 instanceof BoxChildDataNode ? (BoxChildDataNode) parentData3 : null;
                if (boxChildDataNode3 != null ? boxChildDataNode3.matchParentSize : false) {
                    placeableArr[i7] = measurable3.mo415measureBRTryo0(Constraints);
                }
            }
        }
        return measureScope.layout$1(ref$IntRef.element, ref$IntRef2.element, emptyMap, new CheckboxKt$CheckboxImpl$1$1(placeableArr, list, measureScope, ref$IntRef, ref$IntRef2, this, 1));
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.alignment + ", propagateMinConstraints=" + this.propagateMinConstraints + ')';
    }
}
