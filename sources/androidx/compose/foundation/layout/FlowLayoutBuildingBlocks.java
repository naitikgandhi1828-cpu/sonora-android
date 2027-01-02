package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.ConsumedData;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.unit.Constraints;
import coil.network.HttpException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FlowLayoutBuildingBlocks {
    public final long constraints;
    public final int crossAxisSpacing;
    public final int mainAxisSpacing;
    public final int maxItemsInMainAxis;
    public final int maxLines;
    public final Object overflow;

    public final class WrapEllipsisInfo {
        public final Measurable ellipsis;
        public final long ellipsisSize;
        public boolean placeEllipsisOnLastContentLine = true;
        public final Placeable placeable;

        public WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j) {
            this.ellipsis = measurable;
            this.placeable = placeable;
            this.ellipsisSize = j;
        }
    }

    public FlowLayoutBuildingBlocks(int i, FlowLayoutOverflowState flowLayoutOverflowState, long j, int i2, int i3, int i4) {
        this.maxItemsInMainAxis = i;
        this.overflow = flowLayoutOverflowState;
        this.constraints = j;
        this.maxLines = i2;
        this.mainAxisSpacing = i3;
        this.crossAxisSpacing = i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WrapEllipsisInfo getWrapEllipsisInfo(ConsumedData consumedData, boolean z, int i, int i2, int i3, int i4) {
        WrapEllipsisInfo wrapEllipsisInfo;
        Measurable measurable;
        IntIntPair intIntPair;
        Placeable placeable;
        if (!consumedData.downChange) {
            return null;
        }
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) this.overflow;
        flowLayoutOverflowState.getClass();
        int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(2);
        boolean z2 = true;
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal != 2 && ordinal != 3) {
                throw new HttpException();
            }
            if (z) {
                measurable = flowLayoutOverflowState.seeMoreMeasurable;
                intIntPair = flowLayoutOverflowState.seeMoreSize;
                placeable = flowLayoutOverflowState.seeMorePlaceable;
            } else {
                measurable = (i < flowLayoutOverflowState.minLinesToShowCollapse - 1 || i2 < flowLayoutOverflowState.minCrossAxisSizeToShowCollapse) ? null : flowLayoutOverflowState.collapseMeasurable;
                intIntPair = flowLayoutOverflowState.collapseSize;
                placeable = flowLayoutOverflowState.collapsePlaceable;
            }
            if (measurable != null) {
                Intrinsics.checkNotNull(intIntPair);
                wrapEllipsisInfo = new WrapEllipsisInfo(measurable, placeable, intIntPair.packedValue);
                if (wrapEllipsisInfo != null) {
                    return null;
                }
                if (i < 0 || (i4 != 0 && (i3 - ((int) (wrapEllipsisInfo.ellipsisSize >> 32)) < 0 || i4 >= this.maxItemsInMainAxis))) {
                    z2 = false;
                }
                wrapEllipsisInfo.placeEllipsisOnLastContentLine = z2;
                return wrapEllipsisInfo;
            }
        }
        wrapEllipsisInfo = null;
        if (wrapEllipsisInfo != null) {
        }
    }

    /* renamed from: getWrapInfo-OpUlnko, reason: not valid java name */
    public ConsumedData m78getWrapInfoOpUlnko(boolean z, int i, long j, IntIntPair intIntPair, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5;
        long j2;
        int i6 = i3 + i4;
        if (intIntPair == null) {
            return new ConsumedData(true, true);
        }
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) this.overflow;
        flowLayoutOverflowState.getClass();
        if (i2 < this.maxLines) {
            int i7 = (int) (j & 4294967295L);
            long j3 = intIntPair.packedValue;
            if (i7 - ((int) (j3 & 4294967295L)) >= 0) {
                int i8 = this.mainAxisSpacing;
                int i9 = this.crossAxisSpacing;
                long j4 = this.constraints;
                int i10 = this.maxItemsInMainAxis;
                if (i != 0) {
                    if (i < i10) {
                        i5 = i10;
                        if (((int) (j >> 32)) - ((int) (j3 >> 32)) >= 0) {
                            j2 = 4294967295L;
                        }
                    }
                    return z2 ? new ConsumedData(true, true) : new ConsumedData(true, m78getWrapInfoOpUlnko(z, 0, IntIntPair.m4constructorimpl(Constraints.m565getMaxWidthimpl(j4), (((int) (j & 4294967295L)) - i9) - i4), new IntIntPair(IntIntPair.m4constructorimpl(((int) (j3 >> 32)) - i8, (int) (4294967295L & j3))), i2 + 1, i6, 0, true, false).downChange);
                }
                j2 = 4294967295L;
                i5 = i10;
                int i11 = (int) (j3 & j2);
                int max = Math.max(i4, i11) + i3;
                IntIntPair m80ellipsisSizeF35zmw$foundation_layout_release = z3 ? null : flowLayoutOverflowState.m80ellipsisSizeF35zmw$foundation_layout_release(i2, max, z);
                if (m80ellipsisSizeF35zmw$foundation_layout_release == null || (i + 1 < i5 && ((((int) (j >> 32)) - ((int) (j3 >> 32))) - i8) - ((int) (m80ellipsisSizeF35zmw$foundation_layout_release.packedValue >> 32)) >= 0)) {
                    return new ConsumedData(false, false);
                }
                if (z3) {
                    return new ConsumedData(true, true);
                }
                boolean z4 = m78getWrapInfoOpUlnko(false, 0, IntIntPair.m4constructorimpl(Constraints.m565getMaxWidthimpl(j4), (((int) (j & 4294967295L)) - i9) - Math.max(i4, i11)), m80ellipsisSizeF35zmw$foundation_layout_release, i2 + 1, max, 0, true, true).downChange;
                return new ConsumedData(z4, z4);
            }
        }
        return new ConsumedData(true, true);
    }

    public FlowLayoutBuildingBlocks(SemanticsNode semanticsNode, int i, int i2, int i3, int i4, long j) {
        this.overflow = semanticsNode;
        this.maxItemsInMainAxis = i;
        this.maxLines = i2;
        this.mainAxisSpacing = i3;
        this.crossAxisSpacing = i4;
        this.constraints = j;
    }
}
