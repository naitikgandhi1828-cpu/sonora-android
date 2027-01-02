package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.extractor.ts.TsUtil;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class LazyListMeasureResult implements MeasureResult {
    public final /* synthetic */ MeasureResult $$delegate_0;
    public final int afterContentPadding;
    public boolean canScrollForward;
    public final long childConstraints;
    public float consumedScroll;
    public final ContextScope coroutineScope;
    public final Density density;
    public final LazyListMeasuredItem firstVisibleItem;
    public int firstVisibleItemScrollOffset;
    public final int mainAxisItemSpacing;
    public final Orientation orientation;
    public final boolean remeasureNeeded;
    public final boolean reverseLayout;
    public final float scrollBackAmount;
    public final int totalItemsCount;
    public final int viewportEndOffset;
    public final int viewportStartOffset;
    public final Object visibleItemsInfo;

    public LazyListMeasureResult(LazyListMeasuredItem lazyListMeasuredItem, int i, boolean z, float f, MeasureResult measureResult, float f2, boolean z2, ContextScope contextScope, Density density, long j, List list, int i2, int i3, int i4, boolean z3, Orientation orientation, int i5, int i6) {
        this.firstVisibleItem = lazyListMeasuredItem;
        this.firstVisibleItemScrollOffset = i;
        this.canScrollForward = z;
        this.consumedScroll = f;
        this.scrollBackAmount = f2;
        this.remeasureNeeded = z2;
        this.coroutineScope = contextScope;
        this.density = density;
        this.childConstraints = j;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i2;
        this.viewportEndOffset = i3;
        this.totalItemsCount = i4;
        this.reverseLayout = z3;
        this.orientation = orientation;
        this.afterContentPadding = i5;
        this.mainAxisItemSpacing = i6;
        this.$$delegate_0 = measureResult;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map getAlignmentLines() {
        return this.$$delegate_0.getAlignmentLines();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int getHeight() {
        return this.$$delegate_0.getHeight();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Function1 getRulers() {
        return this.$$delegate_0.getRulers();
    }

    /* renamed from: getViewportSize-YbymL2g, reason: not valid java name */
    public final long m112getViewportSizeYbymL2g() {
        MeasureResult measureResult = this.$$delegate_0;
        return IntSizeKt.IntSize(measureResult.getWidth(), measureResult.getHeight());
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int getWidth() {
        return this.$$delegate_0.getWidth();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void placeChildren() {
        this.$$delegate_0.placeChildren();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    public final boolean tryToApplyScrollWithoutRemeasure(int i, boolean z) {
        LazyListMeasuredItem lazyListMeasuredItem;
        int i2;
        boolean z2;
        if (this.remeasureNeeded) {
            return false;
        }
        ?? r2 = this.visibleItemsInfo;
        if (r2.isEmpty() || (lazyListMeasuredItem = this.firstVisibleItem) == null || (i2 = this.firstVisibleItemScrollOffset - i) < 0 || i2 >= lazyListMeasuredItem.mainAxisSizeWithSpacings) {
            return false;
        }
        LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) CollectionsKt.first((List) r2);
        LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) CollectionsKt.last(r2);
        if (lazyListMeasuredItem2.nonScrollableItem || lazyListMeasuredItem3.nonScrollableItem) {
            return false;
        }
        int i3 = this.viewportEndOffset;
        int i4 = this.viewportStartOffset;
        if (i < 0) {
            if (Math.min((lazyListMeasuredItem2.offset + lazyListMeasuredItem2.mainAxisSizeWithSpacings) - i4, (lazyListMeasuredItem3.offset + lazyListMeasuredItem3.mainAxisSizeWithSpacings) - i3) <= (-i)) {
                return false;
            }
        } else if (Math.min(i4 - lazyListMeasuredItem2.offset, i3 - lazyListMeasuredItem3.offset) <= i) {
            return false;
        }
        this.firstVisibleItemScrollOffset -= i;
        int size = r2.size();
        for (int i5 = 0; i5 < size; i5++) {
            LazyListMeasuredItem lazyListMeasuredItem4 = (LazyListMeasuredItem) r2.get(i5);
            if (!lazyListMeasuredItem4.nonScrollableItem) {
                lazyListMeasuredItem4.offset += i;
                int[] iArr = lazyListMeasuredItem4.placeableOffsets;
                int length = iArr.length;
                int i6 = 0;
                while (true) {
                    z2 = lazyListMeasuredItem4.isVertical;
                    if (i6 >= length) {
                        break;
                    }
                    if ((z2 && i6 % 2 == 1) || (!z2 && i6 % 2 == 0)) {
                        iArr[i6] = iArr[i6] + i;
                    }
                    i6++;
                }
                if (z) {
                    int size2 = lazyListMeasuredItem4.placeables.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        LazyLayoutItemAnimation animation = lazyListMeasuredItem4.animator.getAnimation(i7, lazyListMeasuredItem4.key);
                        if (animation != null) {
                            long j = animation.rawOffset;
                            animation.rawOffset = TsUtil.IntOffset(z2 ? (int) (j >> 32) : ((int) (j >> 32)) + i, z2 ? ((int) (j & 4294967295L)) + i : (int) (j & 4294967295L));
                        }
                    }
                }
            }
        }
        this.consumedScroll = i;
        if (!this.canScrollForward && i > 0) {
            this.canScrollForward = true;
        }
        return true;
    }
}
