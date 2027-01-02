package androidx.compose.ui.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxMeasurePolicy$measure$1;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowLayoutOverflowState;
import androidx.compose.foundation.layout.FlowMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.input.pointer.ConsumedData;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.NodeChainKt$fillVector$1;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.unit.Constraints;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;

/* loaded from: classes.dex */
public final class MultiContentMeasurePolicyImpl implements MeasurePolicy {
    public final FlowMeasurePolicy measurePolicy;

    public MultiContentMeasurePolicyImpl(FlowMeasurePolicy flowMeasurePolicy) {
        this.measurePolicy = flowMeasurePolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MultiContentMeasurePolicyImpl) && Intrinsics.areEqual(this.measurePolicy, ((MultiContentMeasurePolicyImpl) obj).measurePolicy);
    }

    public final int hashCode() {
        return this.measurePolicy.hashCode();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ArrayList childrenOfVirtualChildren = Snake.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        flowMeasurePolicy.getClass();
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowMeasurePolicy.overflow.m81setOverflowMeasurableshBUhpc$foundation_layout_release(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, MathKt.Constraints$default(i, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        return (int) (FlowLayoutKt.intrinsicCrossAxisSize(list4, flowMeasurePolicy.minMainAxisIntrinsicItemSize, flowMeasurePolicy.minCrossAxisIntrinsicItemSize, i, intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.mainAxisSpacing), intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.crossAxisArrangementSpacing), flowMeasurePolicy.maxItemsInMainAxis, flowMeasurePolicy.maxLines, flowMeasurePolicy.overflow) >> 32);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ArrayList childrenOfVirtualChildren = Snake.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        flowMeasurePolicy.getClass();
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowMeasurePolicy.overflow.m81setOverflowMeasurableshBUhpc$foundation_layout_release(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, MathKt.Constraints$default(0, i, 7));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        int mo53roundToPx0680j_4 = intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.mainAxisSpacing);
        ?? r0 = flowMeasurePolicy.maxMainAxisIntrinsicItemSize;
        int size = list4.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < size) {
            int intValue = ((Number) r0.invoke((Measurable) list4.get(i2), Integer.valueOf(i2), Integer.valueOf(i))).intValue() + mo53roundToPx0680j_4;
            int i6 = i2 + 1;
            if (i6 - i4 == flowMeasurePolicy.maxItemsInMainAxis || i6 == list4.size()) {
                i3 = Math.max(i3, (i5 + intValue) - mo53roundToPx0680j_4);
                i4 = i2;
                i5 = 0;
            } else {
                i5 += intValue;
            }
            i2 = i6;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026f  */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
        long Constraints;
        long Constraints2;
        Measurable measurable;
        int i;
        Measurable measurable2;
        EmptyMap emptyMap;
        Measurable measurable3;
        IntIntPair intIntPair;
        Placeable placeable;
        Measurable measurable4;
        Measurable measurable5;
        FlowLayoutOverflowState flowLayoutOverflowState;
        IntIntPair intIntPair2;
        Placeable placeable2;
        Iterator it;
        IntIntPair intIntPair3;
        ConsumedData m78getWrapInfoOpUlnko;
        Placeable placeable3;
        int i2;
        MutableIntList mutableIntList;
        int i3;
        MutableIntList mutableIntList2;
        int i4;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo;
        long m4constructorimpl;
        Placeable placeable4;
        long m4constructorimpl2;
        Placeable placeable5;
        final int i5 = 0;
        final int i6 = 1;
        ArrayList childrenOfVirtualChildren = Snake.getChildrenOfVirtualChildren(measureScope);
        final FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        int i7 = flowMeasurePolicy.maxLines;
        EmptyMap emptyMap2 = EmptyMap.INSTANCE;
        if (i7 != 0 && flowMeasurePolicy.maxItemsInMainAxis != 0 && !childrenOfVirtualChildren.isEmpty()) {
            int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
            final FlowLayoutOverflowState flowLayoutOverflowState2 = flowMeasurePolicy.overflow;
            if (m564getMaxHeightimpl != 0) {
                List list2 = (List) CollectionsKt.first((List) childrenOfVirtualChildren);
                if (list2.isEmpty()) {
                    return measureScope.layout$1(0, 0, emptyMap2, BoxMeasurePolicy$measure$1.INSTANCE$3);
                }
                List list3 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
                Measurable measurable6 = list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null;
                List list4 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
                Measurable measurable7 = list4 != null ? (Measurable) CollectionsKt.firstOrNull(list4) : null;
                list2.size();
                flowLayoutOverflowState2.getClass();
                Constraints = MathKt.Constraints(0, Constraints.m565getMaxWidthimpl(r7), (r4 & 4) != 0 ? Constraints.m566getMinHeightimpl(r7) : 0, Constraints.m564getMaxHeightimpl(OffsetKt.m87constructorimpl(j, 1)));
                long m95toBoxConstraintsOenEA2s = OffsetKt.m95toBoxConstraintsOenEA2s(Constraints);
                if (measurable6 != null) {
                    FlowLayoutKt.m79measureAndCacherqJ1uqs(measurable6, flowMeasurePolicy, m95toBoxConstraintsOenEA2s, new Function1() { // from class: androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i8;
                            int i9;
                            int i10;
                            int i11;
                            switch (i5) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    Placeable placeable6 = (Placeable) obj;
                                    if (placeable6 != null) {
                                        flowMeasurePolicy.getClass();
                                        i8 = placeable6.getMeasuredWidth();
                                        i9 = placeable6.getMeasuredHeight();
                                    } else {
                                        i8 = 0;
                                        i9 = 0;
                                    }
                                    IntIntPair intIntPair4 = new IntIntPair(IntIntPair.m4constructorimpl(i8, i9));
                                    FlowLayoutOverflowState flowLayoutOverflowState3 = flowLayoutOverflowState2;
                                    flowLayoutOverflowState3.seeMoreSize = intIntPair4;
                                    flowLayoutOverflowState3.seeMorePlaceable = placeable6;
                                    break;
                                default:
                                    Placeable placeable7 = (Placeable) obj;
                                    if (placeable7 != null) {
                                        flowMeasurePolicy.getClass();
                                        i10 = placeable7.getMeasuredWidth();
                                        i11 = placeable7.getMeasuredHeight();
                                    } else {
                                        i10 = 0;
                                        i11 = 0;
                                    }
                                    IntIntPair intIntPair5 = new IntIntPair(IntIntPair.m4constructorimpl(i10, i11));
                                    FlowLayoutOverflowState flowLayoutOverflowState4 = flowLayoutOverflowState2;
                                    flowLayoutOverflowState4.collapseSize = intIntPair5;
                                    flowLayoutOverflowState4.collapsePlaceable = placeable7;
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    flowLayoutOverflowState2.seeMoreMeasurable = measurable6;
                }
                if (measurable7 != null) {
                    FlowLayoutKt.m79measureAndCacherqJ1uqs(measurable7, flowMeasurePolicy, m95toBoxConstraintsOenEA2s, new Function1() { // from class: androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i8;
                            int i9;
                            int i10;
                            int i11;
                            switch (i6) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    Placeable placeable6 = (Placeable) obj;
                                    if (placeable6 != null) {
                                        flowMeasurePolicy.getClass();
                                        i8 = placeable6.getMeasuredWidth();
                                        i9 = placeable6.getMeasuredHeight();
                                    } else {
                                        i8 = 0;
                                        i9 = 0;
                                    }
                                    IntIntPair intIntPair4 = new IntIntPair(IntIntPair.m4constructorimpl(i8, i9));
                                    FlowLayoutOverflowState flowLayoutOverflowState3 = flowLayoutOverflowState2;
                                    flowLayoutOverflowState3.seeMoreSize = intIntPair4;
                                    flowLayoutOverflowState3.seeMorePlaceable = placeable6;
                                    break;
                                default:
                                    Placeable placeable7 = (Placeable) obj;
                                    if (placeable7 != null) {
                                        flowMeasurePolicy.getClass();
                                        i10 = placeable7.getMeasuredWidth();
                                        i11 = placeable7.getMeasuredHeight();
                                    } else {
                                        i10 = 0;
                                        i11 = 0;
                                    }
                                    IntIntPair intIntPair5 = new IntIntPair(IntIntPair.m4constructorimpl(i10, i11));
                                    FlowLayoutOverflowState flowLayoutOverflowState4 = flowLayoutOverflowState2;
                                    flowLayoutOverflowState4.collapseSize = intIntPair5;
                                    flowLayoutOverflowState4.collapsePlaceable = placeable7;
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    flowLayoutOverflowState2.collapseMeasurable = measurable7;
                }
                Iterator it2 = list2.iterator();
                long m87constructorimpl = OffsetKt.m87constructorimpl(j, 1);
                MutableVector mutableVector = new MutableVector(new MeasureResult[16]);
                int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m87constructorimpl);
                int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(m87constructorimpl);
                int m564getMaxHeightimpl2 = Constraints.m564getMaxHeightimpl(m87constructorimpl);
                MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
                MutableIntObjectMap mutableIntObjectMap2 = new MutableIntObjectMap();
                ArrayList arrayList = new ArrayList();
                int ceil = (int) Math.ceil(measureScope.mo59toPx0680j_4(flowMeasurePolicy.mainAxisSpacing));
                int ceil2 = (int) Math.ceil(measureScope.mo59toPx0680j_4(flowMeasurePolicy.crossAxisArrangementSpacing));
                long Constraints3 = MathKt.Constraints(0, m565getMaxWidthimpl, 0, m564getMaxHeightimpl2);
                Constraints2 = MathKt.Constraints(0, Constraints.m565getMaxWidthimpl(Constraints3), (r4 & 4) != 0 ? Constraints.m566getMinHeightimpl(Constraints3) : 0, Constraints.m564getMaxHeightimpl(Constraints3));
                long m95toBoxConstraintsOenEA2s2 = OffsetKt.m95toBoxConstraintsOenEA2s(Constraints2);
                if (it2.hasNext()) {
                    try {
                        measurable = (Measurable) it2.next();
                    } catch (IndexOutOfBoundsException unused) {
                        measurable = null;
                    }
                    i = m567getMinWidthimpl;
                    measurable2 = measurable;
                } else {
                    i = m567getMinWidthimpl;
                    measurable2 = null;
                }
                if (measurable2 != null) {
                    if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable2)) == 0.0f) {
                        OffsetKt.getRowColumnParentData(measurable2);
                        placeable5 = measurable2.mo415measureBRTryo0(m95toBoxConstraintsOenEA2s2);
                        emptyMap = emptyMap2;
                        measurable3 = measurable2;
                        m4constructorimpl2 = IntIntPair.m4constructorimpl(placeable5.getMeasuredWidth(), placeable5.getMeasuredHeight());
                    } else {
                        emptyMap = emptyMap2;
                        int minIntrinsicWidth = measurable2.minIntrinsicWidth(Integer.MAX_VALUE);
                        measurable3 = measurable2;
                        m4constructorimpl2 = IntIntPair.m4constructorimpl(minIntrinsicWidth, measurable2.minIntrinsicHeight(minIntrinsicWidth));
                        placeable5 = null;
                    }
                    intIntPair = new IntIntPair(m4constructorimpl2);
                    placeable = placeable5;
                } else {
                    emptyMap = emptyMap2;
                    measurable3 = measurable2;
                    intIntPair = null;
                    placeable = null;
                }
                Placeable placeable6 = placeable;
                Integer valueOf = intIntPair != null ? Integer.valueOf((int) (intIntPair.packedValue >> 32)) : null;
                Integer valueOf2 = intIntPair != null ? Integer.valueOf((int) (intIntPair.packedValue & 4294967295L)) : null;
                MutableIntList mutableIntList3 = new MutableIntList();
                MutableIntList mutableIntList4 = new MutableIntList();
                Integer num = valueOf2;
                int i8 = flowMeasurePolicy.maxItemsInMainAxis;
                long j2 = Constraints3;
                FlowLayoutOverflowState flowLayoutOverflowState3 = flowMeasurePolicy.overflow;
                FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i8, flowLayoutOverflowState3, m87constructorimpl, flowMeasurePolicy.maxLines, ceil, ceil2);
                ConsumedData m78getWrapInfoOpUlnko2 = flowLayoutBuildingBlocks.m78getWrapInfoOpUlnko(it2.hasNext(), 0, IntIntPair.m4constructorimpl(m565getMaxWidthimpl, m564getMaxHeightimpl2), intIntPair, 0, 0, 0, false, false);
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo2 = m78getWrapInfoOpUlnko2.downChange ? flowLayoutBuildingBlocks.getWrapEllipsisInfo(m78getWrapInfoOpUlnko2, intIntPair != null, -1, 0, m565getMaxWidthimpl, 0) : null;
                int i9 = m565getMaxWidthimpl;
                MutableIntList mutableIntList5 = mutableIntList4;
                Placeable placeable7 = placeable6;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = m564getMaxHeightimpl2;
                MutableIntList mutableIntList6 = mutableIntList3;
                Measurable measurable8 = measurable3;
                ConsumedData consumedData = m78getWrapInfoOpUlnko2;
                FlowMeasurePolicy flowMeasurePolicy2 = flowMeasurePolicy;
                int i15 = 0;
                int i16 = i;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo3 = wrapEllipsisInfo2;
                int i17 = 0;
                while (!consumedData.downChange && measurable8 != null) {
                    Intrinsics.checkNotNull(valueOf);
                    int intValue = valueOf.intValue();
                    Intrinsics.checkNotNull(num);
                    int i18 = m565getMaxWidthimpl;
                    int i19 = i17 + intValue;
                    int max = Math.max(i15, num.intValue());
                    int i20 = i9 - intValue;
                    int i21 = i10 + 1;
                    flowLayoutOverflowState3.getClass();
                    arrayList.add(measurable8);
                    mutableIntObjectMap2.set(i10, placeable7);
                    int i22 = i21 - i11;
                    if (it2.hasNext()) {
                        try {
                            measurable4 = (Measurable) it2.next();
                        } catch (IndexOutOfBoundsException unused2) {
                        }
                        if (measurable4 == null) {
                            if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable4)) == 0.0f) {
                                OffsetKt.getRowColumnParentData(measurable4);
                                Placeable mo415measureBRTryo0 = measurable4.mo415measureBRTryo0(m95toBoxConstraintsOenEA2s2);
                                measurable5 = measurable4;
                                placeable4 = mo415measureBRTryo0;
                                flowLayoutOverflowState = flowLayoutOverflowState3;
                                m4constructorimpl = IntIntPair.m4constructorimpl(mo415measureBRTryo0.getMeasuredWidth(), mo415measureBRTryo0.getMeasuredHeight());
                            } else {
                                int minIntrinsicWidth2 = measurable4.minIntrinsicWidth(Integer.MAX_VALUE);
                                measurable5 = measurable4;
                                flowLayoutOverflowState = flowLayoutOverflowState3;
                                m4constructorimpl = IntIntPair.m4constructorimpl(minIntrinsicWidth2, measurable4.minIntrinsicHeight(minIntrinsicWidth2));
                                placeable4 = null;
                            }
                            intIntPair2 = new IntIntPair(m4constructorimpl);
                            placeable2 = placeable4;
                        } else {
                            measurable5 = measurable4;
                            flowLayoutOverflowState = flowLayoutOverflowState3;
                            intIntPair2 = null;
                            placeable2 = null;
                        }
                        Placeable placeable8 = placeable2;
                        Integer valueOf3 = intIntPair2 == null ? Integer.valueOf(((int) (intIntPair2.packedValue >> 32)) + ceil) : null;
                        long j3 = m95toBoxConstraintsOenEA2s2;
                        Integer valueOf4 = intIntPair2 == null ? Integer.valueOf((int) (intIntPair2.packedValue & 4294967295L)) : null;
                        boolean hasNext = it2.hasNext();
                        long m4constructorimpl3 = IntIntPair.m4constructorimpl(i20, i14);
                        if (intIntPair2 != null) {
                            it = it2;
                            intIntPair3 = null;
                        } else {
                            Intrinsics.checkNotNull(valueOf3);
                            int intValue2 = valueOf3.intValue();
                            Intrinsics.checkNotNull(valueOf4);
                            it = it2;
                            intIntPair3 = new IntIntPair(IntIntPair.m4constructorimpl(intValue2, valueOf4.intValue()));
                        }
                        m78getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m78getWrapInfoOpUlnko(hasNext, i22, m4constructorimpl3, intIntPair3, i13, i12, max, false, false);
                        if (m78getWrapInfoOpUlnko.positionChange) {
                            placeable3 = placeable8;
                            i2 = i19;
                            mutableIntList = mutableIntList6;
                            i3 = i18;
                            mutableIntList2 = mutableIntList5;
                            valueOf = valueOf3;
                            i4 = i20;
                            i15 = max;
                            wrapEllipsisInfo = wrapEllipsisInfo3;
                        } else {
                            i3 = i18;
                            int min = Math.min(Math.max(i16, i19), i3);
                            int i23 = i12 + max;
                            FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo4 = flowLayoutBuildingBlocks.getWrapEllipsisInfo(m78getWrapInfoOpUlnko, intIntPair2 != null, i13, i23, i20, i22);
                            MutableIntList mutableIntList7 = mutableIntList5;
                            mutableIntList7.add(max);
                            i14 = (m564getMaxHeightimpl2 - i23) - ceil2;
                            MutableIntList mutableIntList8 = mutableIntList6;
                            mutableIntList8.add(i21);
                            i13++;
                            int i24 = i23 + ceil2;
                            i11 = i21;
                            valueOf = valueOf3 != null ? Integer.valueOf(valueOf3.intValue() - ceil) : null;
                            i4 = i3;
                            i12 = i24;
                            placeable3 = placeable8;
                            mutableIntList2 = mutableIntList7;
                            i16 = min;
                            i15 = 0;
                            i2 = 0;
                            mutableIntList = mutableIntList8;
                            wrapEllipsisInfo = wrapEllipsisInfo4;
                        }
                        wrapEllipsisInfo3 = wrapEllipsisInfo;
                        mutableIntList6 = mutableIntList;
                        i9 = i4;
                        m565getMaxWidthimpl = i3;
                        mutableIntList5 = mutableIntList2;
                        placeable7 = placeable3;
                        measurable8 = measurable5;
                        i10 = i21;
                        num = valueOf4;
                        i17 = i2;
                        flowLayoutOverflowState3 = flowLayoutOverflowState;
                        m95toBoxConstraintsOenEA2s2 = j3;
                        consumedData = m78getWrapInfoOpUlnko;
                        it2 = it;
                    }
                    measurable4 = null;
                    if (measurable4 == null) {
                    }
                    Placeable placeable82 = placeable2;
                    if (intIntPair2 == null) {
                    }
                    long j32 = m95toBoxConstraintsOenEA2s2;
                    if (intIntPair2 == null) {
                    }
                    boolean hasNext2 = it2.hasNext();
                    long m4constructorimpl32 = IntIntPair.m4constructorimpl(i20, i14);
                    if (intIntPair2 != null) {
                    }
                    m78getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m78getWrapInfoOpUlnko(hasNext2, i22, m4constructorimpl32, intIntPair3, i13, i12, max, false, false);
                    if (m78getWrapInfoOpUlnko.positionChange) {
                    }
                    wrapEllipsisInfo3 = wrapEllipsisInfo;
                    mutableIntList6 = mutableIntList;
                    i9 = i4;
                    m565getMaxWidthimpl = i3;
                    mutableIntList5 = mutableIntList2;
                    placeable7 = placeable3;
                    measurable8 = measurable5;
                    i10 = i21;
                    num = valueOf4;
                    i17 = i2;
                    flowLayoutOverflowState3 = flowLayoutOverflowState;
                    m95toBoxConstraintsOenEA2s2 = j32;
                    consumedData = m78getWrapInfoOpUlnko;
                    it2 = it;
                }
                MutableIntList mutableIntList9 = mutableIntList6;
                MutableIntList mutableIntList10 = mutableIntList5;
                if (wrapEllipsisInfo3 != null) {
                    FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo5 = wrapEllipsisInfo3;
                    arrayList.add(wrapEllipsisInfo5.ellipsis);
                    mutableIntObjectMap2.set(arrayList.size() - 1, wrapEllipsisInfo5.placeable);
                    int i25 = mutableIntList9._size - 1;
                    boolean z = wrapEllipsisInfo5.placeEllipsisOnLastContentLine;
                    long j4 = wrapEllipsisInfo5.ellipsisSize;
                    if (z) {
                        mutableIntList10.set(i25, Math.max(mutableIntList10.get(i25), (int) (j4 & 4294967295L)));
                        int i26 = mutableIntList9._size;
                        if (i26 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        mutableIntList9.set(i25, mutableIntList9.content[i26 - 1] + 1);
                    } else {
                        mutableIntList10.add((int) (j4 & 4294967295L));
                        int i27 = mutableIntList9._size;
                        if (i27 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        mutableIntList9.add(mutableIntList9.content[i27 - 1] + 1);
                    }
                }
                int size = arrayList.size();
                Placeable[] placeableArr = new Placeable[size];
                for (int i28 = 0; i28 < size; i28++) {
                    placeableArr[i28] = mutableIntObjectMap2.get(i28);
                }
                int i29 = mutableIntList9._size;
                int[] iArr = new int[i29];
                for (int i30 = 0; i30 < i29; i30++) {
                    iArr[i30] = 0;
                }
                int i31 = 0;
                int i32 = mutableIntList9._size;
                int[] iArr2 = new int[i32];
                int i33 = 0;
                while (i33 < i32) {
                    iArr2[i33] = i31;
                    i33++;
                    i31 = 0;
                }
                int[] iArr3 = mutableIntList9.content;
                int i34 = mutableIntList9._size;
                int i35 = i16;
                int i36 = 0;
                int i37 = 0;
                int i38 = 0;
                Placeable[] placeableArr2 = placeableArr;
                while (i36 < i34) {
                    int i39 = iArr3[i36];
                    int i40 = ceil;
                    int i41 = i34;
                    ArrayList arrayList2 = arrayList;
                    int i42 = ceil;
                    Placeable[] placeableArr3 = placeableArr2;
                    ArrayList arrayList3 = arrayList;
                    int i43 = i38;
                    Placeable[] placeableArr4 = placeableArr2;
                    EmptyMap emptyMap3 = emptyMap;
                    int[] iArr4 = iArr2;
                    int i44 = i36;
                    MeasureResult measure = OffsetKt.measure(flowMeasurePolicy2, i35, Constraints.m566getMinHeightimpl(j2), Constraints.m565getMaxWidthimpl(j2), mutableIntList10.get(i36), i40, measureScope, arrayList2, placeableArr3, i43, i39, iArr, i36);
                    int width = measure.getWidth();
                    int height = measure.getHeight();
                    iArr4[i44] = height;
                    i37 += height;
                    i35 = Math.max(i35, width);
                    mutableVector.add(measure);
                    i36 = i44 + 1;
                    iArr2 = iArr4;
                    flowMeasurePolicy2 = flowMeasurePolicy2;
                    placeableArr2 = placeableArr4;
                    i38 = i39;
                    j2 = j2;
                    i34 = i41;
                    ceil = i42;
                    arrayList = arrayList3;
                    iArr3 = iArr3;
                    iArr = iArr;
                    mutableIntList10 = mutableIntList10;
                    emptyMap = emptyMap3;
                }
                int i45 = i35;
                int[] iArr5 = iArr2;
                int[] iArr6 = iArr;
                EmptyMap emptyMap4 = emptyMap;
                FlowMeasurePolicy flowMeasurePolicy3 = flowMeasurePolicy2;
                if (mutableVector.isEmpty()) {
                    i45 = 0;
                    i37 = 0;
                }
                Arrangement.Vertical vertical = flowMeasurePolicy3.verticalArrangement;
                int coerceIn = Collections.coerceIn(((mutableVector.size - 1) * measureScope.mo53roundToPx0680j_4(vertical.mo71getSpacingD9Ej5fM())) + i37, Constraints.m566getMinHeightimpl(m87constructorimpl), Constraints.m564getMaxHeightimpl(m87constructorimpl));
                vertical.arrange(measureScope, coerceIn, iArr5, iArr6);
                return measureScope.layout$1(Collections.coerceIn(i45, Constraints.m567getMinWidthimpl(m87constructorimpl), Constraints.m565getMaxWidthimpl(m87constructorimpl)), coerceIn, emptyMap4, new NodeChainKt$fillVector$1(1, mutableVector));
            }
            flowLayoutOverflowState2.getClass();
        }
        return measureScope.layout$1(0, 0, emptyMap2, BoxMeasurePolicy$measure$1.INSTANCE$2);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ArrayList childrenOfVirtualChildren = Snake.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        flowMeasurePolicy.getClass();
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowMeasurePolicy.overflow.m81setOverflowMeasurableshBUhpc$foundation_layout_release(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, MathKt.Constraints$default(i, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        return (int) (FlowLayoutKt.intrinsicCrossAxisSize(list4, flowMeasurePolicy.minMainAxisIntrinsicItemSize, flowMeasurePolicy.minCrossAxisIntrinsicItemSize, i, intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.mainAxisSpacing), intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.crossAxisArrangementSpacing), flowMeasurePolicy.maxItemsInMainAxis, flowMeasurePolicy.maxLines, flowMeasurePolicy.overflow) >> 32);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ArrayList childrenOfVirtualChildren = Snake.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        flowMeasurePolicy.getClass();
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowMeasurePolicy.overflow.m81setOverflowMeasurableshBUhpc$foundation_layout_release(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, MathKt.Constraints$default(0, i, 7));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        int mo53roundToPx0680j_4 = intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.mainAxisSpacing);
        int mo53roundToPx0680j_42 = intrinsicMeasureScope.mo53roundToPx0680j_4(flowMeasurePolicy.crossAxisArrangementSpacing);
        ?? r6 = flowMeasurePolicy.minMainAxisIntrinsicItemSize;
        ?? r8 = flowMeasurePolicy.minCrossAxisIntrinsicItemSize;
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = 0;
        }
        int size2 = list4.size();
        final int[] iArr2 = new int[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            iArr2[i3] = 0;
        }
        int size3 = list4.size();
        for (int i4 = 0; i4 < size3; i4++) {
            Measurable measurable2 = (Measurable) list4.get(i4);
            int intValue = ((Number) r6.invoke(measurable2, Integer.valueOf(i4), Integer.valueOf(i))).intValue();
            iArr[i4] = intValue;
            iArr2[i4] = ((Number) r8.invoke(measurable2, Integer.valueOf(i4), Integer.valueOf(intValue))).intValue();
        }
        int i5 = flowMeasurePolicy.maxLines;
        int i6 = flowMeasurePolicy.maxItemsInMainAxis;
        int i7 = Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE && i6 != Integer.MAX_VALUE) {
            i7 = i6 * i5;
        }
        int size4 = list4.size();
        FlowLayoutOverflowState flowLayoutOverflowState = flowMeasurePolicy.overflow;
        if (i7 < size4) {
            flowLayoutOverflowState.getClass();
        }
        if (i7 >= list4.size()) {
            int i8 = flowLayoutOverflowState.minLinesToShowCollapse;
        }
        int min = Math.min(i7, list4.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr[i10];
        }
        int size5 = ((list4.size() - 1) * mo53roundToPx0680j_4) + i9;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr2[0];
        IntProgressionIterator it = new IntRange(1, size2 - 1, 1).iterator();
        while (it.hasNext) {
            int i12 = iArr2[it.nextInt()];
            if (i11 < i12) {
                i11 = i12;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i13 = iArr[0];
        IntProgressionIterator it2 = new IntRange(1, size - 1, 1).iterator();
        while (it2.hasNext) {
            int i14 = iArr[it2.nextInt()];
            if (i13 < i14) {
                i13 = i14;
            }
        }
        int i15 = size5;
        while (i13 <= size5 && i11 != i) {
            int i16 = (i13 + size5) / 2;
            final int i17 = 0;
            Function3 function3 = new Function3() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    switch (i17) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            int intValue2 = ((Number) obj2).intValue();
                            ((Number) obj3).intValue();
                            return Integer.valueOf(iArr[intValue2]);
                        default:
                            int intValue3 = ((Number) obj2).intValue();
                            ((Number) obj3).intValue();
                            return Integer.valueOf(iArr[intValue3]);
                    }
                }
            };
            final int i18 = 1;
            int[] iArr3 = iArr2;
            int[] iArr4 = iArr;
            long intrinsicCrossAxisSize = FlowLayoutKt.intrinsicCrossAxisSize(list4, function3, new Function3() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    switch (i18) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            int intValue2 = ((Number) obj2).intValue();
                            ((Number) obj3).intValue();
                            return Integer.valueOf(iArr2[intValue2]);
                        default:
                            int intValue3 = ((Number) obj2).intValue();
                            ((Number) obj3).intValue();
                            return Integer.valueOf(iArr2[intValue3]);
                    }
                }
            }, i16, mo53roundToPx0680j_4, mo53roundToPx0680j_42, i6, i5, flowLayoutOverflowState);
            i11 = (int) (intrinsicCrossAxisSize >> 32);
            int i19 = (int) (intrinsicCrossAxisSize & 4294967295L);
            if (i11 > i || i19 < min) {
                i13 = i16 + 1;
                if (i13 > size5) {
                    return i13;
                }
            } else {
                if (i11 >= i) {
                    return i16;
                }
                size5 = i16 - 1;
            }
            i15 = i16;
            iArr2 = iArr3;
            iArr = iArr4;
        }
        return i15;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.measurePolicy + ')';
    }
}
