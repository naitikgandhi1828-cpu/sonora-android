package sh.calvin.reorderable;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.ui.unit.IntSizeKt;
import coil.network.HttpException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ReorderableLazyListKt$toLazyCollectionItemInfo$1 {
    public final /* synthetic */ Orientation $orientation;
    public final /* synthetic */ LazyListMeasuredItem $this_toLazyCollectionItemInfo;

    public ReorderableLazyListKt$toLazyCollectionItemInfo$1(LazyListMeasuredItem lazyListMeasuredItem, Orientation orientation) {
        this.$this_toLazyCollectionItemInfo = lazyListMeasuredItem;
        this.$orientation = orientation;
    }

    public final int getIndex() {
        return this.$this_toLazyCollectionItemInfo.index;
    }

    /* renamed from: getOffset-nOcc-ac, reason: not valid java name */
    public final long m761getOffsetnOccac() {
        return CloseableKt.fromAxis(this.$orientation, this.$this_toLazyCollectionItemInfo.offset);
    }

    /* renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m762getSizeYbymL2g() {
        int i = this.$this_toLazyCollectionItemInfo.size;
        Orientation orientation = this.$orientation;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        int ordinal = orientation.ordinal();
        if (ordinal == 0) {
            return IntSizeKt.IntSize(0, i);
        }
        if (ordinal == 1) {
            return IntSizeKt.IntSize(i, 0);
        }
        throw new HttpException();
    }
}
