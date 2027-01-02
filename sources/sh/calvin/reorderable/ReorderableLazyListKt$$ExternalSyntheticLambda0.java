package sh.calvin.reorderable;

import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListState;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class ReorderableLazyListKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ LazyListState f$0;

    public /* synthetic */ ReorderableLazyListKt$$ExternalSyntheticLambda0(LazyListState lazyListState, int i) {
        this.$r8$classId = i;
        this.f$0 = lazyListState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long m112getViewportSizeYbymL2g;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyListMeasureResult layoutInfo = this.f$0.getLayoutInfo();
                int ordinal = layoutInfo.orientation.ordinal();
                if (ordinal == 0) {
                    m112getViewportSizeYbymL2g = layoutInfo.m112getViewportSizeYbymL2g() & 4294967295L;
                } else {
                    if (ordinal != 1) {
                        throw new HttpException();
                    }
                    m112getViewportSizeYbymL2g = layoutInfo.m112getViewportSizeYbymL2g() >> 32;
                }
                return Float.valueOf(((int) m112getViewportSizeYbymL2g) * 0.05f);
            case 1:
                return Integer.valueOf((int) (this.f$0.getLayoutInfo().m112getViewportSizeYbymL2g() & 4294967295L));
            default:
                return this.f$0.getLayoutInfo().orientation;
        }
    }
}
