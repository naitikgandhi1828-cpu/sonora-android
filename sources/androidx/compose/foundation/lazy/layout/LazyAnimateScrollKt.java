package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.LazyListAnimateScrollScope;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public abstract class LazyAnimateScrollKt {
    public static final float TargetDistance = 2500;
    public static final float BoundDistance = 1500;
    public static final float MinimumDistance = 50;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    public static final boolean isItemVisible(LazyListAnimateScrollScope lazyListAnimateScrollScope, int i) {
        int firstVisibleItemIndex = lazyListAnimateScrollScope.getFirstVisibleItemIndex();
        LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) CollectionsKt.lastOrNull(lazyListAnimateScrollScope.state.getLayoutInfo().visibleItemsInfo);
        return i <= (lazyListMeasuredItem != null ? lazyListMeasuredItem.index : 0) && firstVisibleItemIndex <= i;
    }
}
