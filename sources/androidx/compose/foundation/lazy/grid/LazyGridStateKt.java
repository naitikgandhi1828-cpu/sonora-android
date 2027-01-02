package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListStateKt$EmptyLazyListMeasureResult$1;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public abstract class LazyGridStateKt {
    public static final LazyGridMeasureResult EmptyLazyGridLayoutInfo;

    static {
        LazyListStateKt$EmptyLazyListMeasureResult$1 lazyListStateKt$EmptyLazyListMeasureResult$1 = new LazyListStateKt$EmptyLazyListMeasureResult$1(1);
        EmptyList emptyList = EmptyList.INSTANCE;
        Orientation orientation = Orientation.Vertical;
        JobKt.CoroutineScope(EmptyCoroutineContext.INSTANCE);
        EmptyLazyGridLayoutInfo = new LazyGridMeasureResult(null, 0, false, 0.0f, lazyListStateKt$EmptyLazyListMeasureResult$1, false, 0, LazyGridState$Companion$Saver$2.INSTANCE$2, emptyList, 0, 0, 0, orientation, 0, 0);
    }
}
