package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$1;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import java.util.List;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class LazyListMeasuredItem implements LazyLayoutMeasuredItem {
    public final int afterContentPadding;
    public final LazyLayoutItemAnimator animator;
    public final int beforeContentPadding;
    public final long constraints;
    public final Object contentType;
    public final int crossAxisSize;
    public final Alignment.Horizontal horizontalAlignment;
    public final int index;
    public final boolean isVertical;
    public final Object key;
    public final LayoutDirection layoutDirection;
    public int mainAxisLayoutSize = Integer.MIN_VALUE;
    public final int mainAxisSizeWithSpacings;
    public int maxMainAxisOffset;
    public int minMainAxisOffset;
    public boolean nonScrollableItem;
    public int offset;
    public final int[] placeableOffsets;
    public final List placeables;
    public final boolean reverseLayout;
    public final int size;
    public final int spacing;
    public final BiasAlignment.Vertical verticalAlignment;
    public final long visualOffset;

    public LazyListMeasuredItem(int i, List list, boolean z, Alignment.Horizontal horizontal, BiasAlignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j2) {
        this.index = i;
        this.placeables = list;
        this.isVertical = z;
        this.horizontalAlignment = horizontal;
        this.verticalAlignment = vertical;
        this.layoutDirection = layoutDirection;
        this.reverseLayout = z2;
        this.beforeContentPadding = i2;
        this.afterContentPadding = i3;
        this.spacing = i4;
        this.visualOffset = j;
        this.key = obj;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j2;
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Placeable placeable = (Placeable) list.get(i7);
            boolean z3 = this.isVertical;
            i5 += z3 ? placeable.height : placeable.width;
            i6 = Math.max(i6, !z3 ? placeable.height : placeable.width);
        }
        this.size = i5;
        int i8 = i5 + this.spacing;
        this.mainAxisSizeWithSpacings = i8 >= 0 ? i8 : 0;
        this.crossAxisSize = i6;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long mo113getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getLane() {
        return 0;
    }

    /* renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    public final int m114getMainAxisgyyYBs(long j) {
        return (int) (this.isVertical ? j & 4294967295L : j >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getOffset-Bjo55l4, reason: not valid java name */
    public final long mo115getOffsetBjo55l4(int i) {
        int i2 = i * 2;
        int[] iArr = this.placeableOffsets;
        return TsUtil.IntOffset(iArr[i2], iArr[i2 + 1]);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final Object getParentData(int i) {
        return ((Placeable) this.placeables.get(i)).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getSpan() {
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final boolean isVertical() {
        return this.isVertical;
    }

    public final void place(Placeable.PlacementScope placementScope, boolean z) {
        List list;
        GraphicsLayer graphicsLayer;
        int i;
        int i2;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list2 = this.placeables;
        int size = list2.size();
        int i3 = 0;
        while (i3 < size) {
            Placeable placeable = (Placeable) list2.get(i3);
            int i4 = this.minMainAxisOffset;
            boolean z2 = this.isVertical;
            int i5 = i4 - (z2 ? placeable.height : placeable.width);
            int i6 = this.maxMainAxisOffset;
            long mo115getOffsetBjo55l4 = mo115getOffsetBjo55l4(i3);
            LazyLayoutItemAnimation animation = this.animator.getAnimation(i3, this.key);
            if (animation != null) {
                if (z) {
                    animation.lookaheadOffset = mo115getOffsetBjo55l4;
                    list = list2;
                } else {
                    list = list2;
                    if (!IntOffset.m578equalsimpl0(animation.lookaheadOffset, LazyLayoutItemAnimation.NotInitialized)) {
                        mo115getOffsetBjo55l4 = animation.lookaheadOffset;
                    }
                    long m580plusqkQi6aY = IntOffset.m580plusqkQi6aY(mo115getOffsetBjo55l4, ((IntOffset) animation.placementDelta$delegate.getValue()).packedValue);
                    if (((m114getMainAxisgyyYBs(mo115getOffsetBjo55l4) <= i5 && m114getMainAxisgyyYBs(m580plusqkQi6aY) <= i5) || (m114getMainAxisgyyYBs(mo115getOffsetBjo55l4) >= i6 && m114getMainAxisgyyYBs(m580plusqkQi6aY) >= i6)) && ((Boolean) animation.isPlacementAnimationInProgress$delegate.getValue()).booleanValue()) {
                        JobKt.launch$default(animation.coroutineScope, null, null, new LazyLayoutItemAnimation$cancelPlacementAnimation$1(animation, null), 3);
                    }
                    mo115getOffsetBjo55l4 = m580plusqkQi6aY;
                }
                graphicsLayer = animation.layer;
            } else {
                list = list2;
                graphicsLayer = null;
            }
            if (this.reverseLayout) {
                if (z2) {
                    i = (int) (mo115getOffsetBjo55l4 >> 32);
                } else {
                    i = (this.mainAxisLayoutSize - ((int) (mo115getOffsetBjo55l4 >> 32))) - (z2 ? placeable.height : placeable.width);
                }
                if (z2) {
                    i2 = (this.mainAxisLayoutSize - ((int) (mo115getOffsetBjo55l4 & 4294967295L))) - (z2 ? placeable.height : placeable.width);
                } else {
                    i2 = (int) (mo115getOffsetBjo55l4 & 4294967295L);
                }
                mo115getOffsetBjo55l4 = TsUtil.IntOffset(i, i2);
            }
            long m580plusqkQi6aY2 = IntOffset.m580plusqkQi6aY(mo115getOffsetBjo55l4, this.visualOffset);
            if (!z && animation != null) {
                animation.finalOffset = m580plusqkQi6aY2;
            }
            if (z2) {
                if (graphicsLayer != null) {
                    placementScope.getClass();
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo433placeAtf8xVGno(IntOffset.m580plusqkQi6aY(m580plusqkQi6aY2, placeable.apparentToRealOffset), 0.0f, graphicsLayer);
                } else {
                    Placeable.PlacementScope.m437placeWithLayeraW9wM$default(placementScope, placeable, m580plusqkQi6aY2);
                }
            } else if (graphicsLayer == null) {
                int i7 = PlaceableKt.$r8$clinit;
                RootMeasurePolicy$measure$1 rootMeasurePolicy$measure$1 = RootMeasurePolicy$measure$1.INSTANCE$1;
                if (placementScope.getParentLayoutDirection() == layoutDirection || placementScope.getParentWidth() == 0) {
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(m580plusqkQi6aY2, placeable.apparentToRealOffset), 0.0f, rootMeasurePolicy$measure$1);
                } else {
                    long IntOffset = TsUtil.IntOffset((placementScope.getParentWidth() - placeable.width) - ((int) (m580plusqkQi6aY2 >> 32)), (int) (m580plusqkQi6aY2 & 4294967295L));
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, rootMeasurePolicy$measure$1);
                }
                i3++;
                list2 = list;
            } else if (placementScope.getParentLayoutDirection() == layoutDirection || placementScope.getParentWidth() == 0) {
                Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo433placeAtf8xVGno(IntOffset.m580plusqkQi6aY(m580plusqkQi6aY2, placeable.apparentToRealOffset), 0.0f, graphicsLayer);
            } else {
                long IntOffset2 = TsUtil.IntOffset((placementScope.getParentWidth() - placeable.width) - ((int) (m580plusqkQi6aY2 >> 32)), (int) (m580plusqkQi6aY2 & 4294967295L));
                Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo433placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset2, placeable.apparentToRealOffset), 0.0f, graphicsLayer);
            }
            i3++;
            list2 = list;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final void position(int i, int i2, int i3, int i4) {
        position(i, i3, i4);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final void setNonScrollableItem() {
        this.nonScrollableItem = true;
    }

    public final void position(int i, int i2, int i3) {
        int i4;
        this.offset = i;
        boolean z = this.isVertical;
        this.mainAxisLayoutSize = z ? i3 : i2;
        List list = this.placeables;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Placeable placeable = (Placeable) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.placeableOffsets;
            if (z) {
                Alignment.Horizontal horizontal = this.horizontalAlignment;
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = horizontal.align(placeable.width, i2, this.layoutDirection);
                iArr[i6 + 1] = i;
                i4 = placeable.height;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                BiasAlignment.Vertical vertical = this.verticalAlignment;
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = vertical.align(placeable.height, i3);
                i4 = placeable.width;
            }
            i += i4;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }
}
