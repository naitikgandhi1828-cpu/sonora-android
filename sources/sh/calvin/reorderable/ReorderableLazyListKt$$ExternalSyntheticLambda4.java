package sh.calvin.reorderable;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final /* synthetic */ class ReorderableLazyListKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ReorderableLazyListState f$0;

    public /* synthetic */ ReorderableLazyListKt$$ExternalSyntheticLambda4(ReorderableLazyListState reorderableLazyListState, int i) {
        this.$r8$classId = i;
        this.f$0 = reorderableLazyListState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float f;
        long m112getViewportSizeYbymL2g;
        float f2;
        long j;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return this.f$0.getOrientation$reorderable_release();
            case 1:
                ReorderableLazyListState reorderableLazyListState = this.f$0;
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo = reorderableLazyListState.getDraggingItemLayoutInfo();
                if (draggingItemLayoutInfo != null) {
                    ConnectionPool layoutInfo = reorderableLazyListState.state.getLayoutInfo();
                    int ordinal = layoutInfo.getOrientation().ordinal();
                    LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) layoutInfo.delegate;
                    if (ordinal == 0) {
                        m112getViewportSizeYbymL2g = lazyListMeasureResult.m112getViewportSizeYbymL2g() & 4294967295L;
                    } else {
                        if (ordinal != 1) {
                            throw new HttpException();
                        }
                        m112getViewportSizeYbymL2g = lazyListMeasureResult.m112getViewportSizeYbymL2g() >> 32;
                    }
                    long m761getOffsetnOccac = draggingItemLayoutInfo.m761getOffsetnOccac();
                    f = (((int) m112getViewportSizeYbymL2g) - CloseableKt.m712getAxis3MmeM6k(TsUtil.Offset((int) (m761getOffsetnOccac >> 32), (int) (m761getOffsetnOccac & 4294967295L)), reorderableLazyListState.getOrientation$reorderable_release())) - 1.0f;
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(f);
            case 2:
                ReorderableLazyListState reorderableLazyListState2 = this.f$0;
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo2 = reorderableLazyListState2.getDraggingItemLayoutInfo();
                if (draggingItemLayoutInfo2 != null) {
                    long m761getOffsetnOccac2 = draggingItemLayoutInfo2.m761getOffsetnOccac();
                    float m712getAxis3MmeM6k = CloseableKt.m712getAxis3MmeM6k(TsUtil.Offset((int) (m761getOffsetnOccac2 >> 32), (int) (m761getOffsetnOccac2 & 4294967295L)), reorderableLazyListState2.getOrientation$reorderable_release());
                    long m762getSizeYbymL2g = draggingItemLayoutInfo2.m762getSizeYbymL2g();
                    Orientation orientation = reorderableLazyListState2.getOrientation$reorderable_release();
                    Intrinsics.checkNotNullParameter(orientation, "orientation");
                    int ordinal2 = orientation.ordinal();
                    if (ordinal2 == 0) {
                        j = m762getSizeYbymL2g & 4294967295L;
                    } else {
                        if (ordinal2 != 1) {
                            throw new HttpException();
                        }
                        j = m762getSizeYbymL2g >> 32;
                    }
                    f2 = (m712getAxis3MmeM6k + ((int) j)) - 1.0f;
                } else {
                    f2 = 0.0f;
                }
                return Float.valueOf(f2);
            case 3:
                return Boolean.valueOf(this.f$0.draggingItemKey$delegate.getValue() != null);
            default:
                return this.f$0.state.getLayoutInfo();
        }
    }
}
