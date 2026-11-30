package sh.calvin.reorderable;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ReorderableLazyListKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ReorderableLazyListState f$0;

    public /* synthetic */ ReorderableLazyListKt$$ExternalSyntheticLambda5(ReorderableLazyListState reorderableLazyListState, int i) {
        this.$r8$classId = i;
        this.f$0 = reorderableLazyListState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.setTranslationY(Offset.m282getYimpl(this.f$0.m763getDraggingItemOffsetF1C5BW0$reorderable_release()));
                break;
            case 1:
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 item = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
                Intrinsics.checkNotNullParameter(item, "item");
                ReorderableLazyListState reorderableLazyListState = this.f$0;
                break;
            case 2:
                ReusableGraphicsLayerScope graphicsLayer2 = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer2, "$this$graphicsLayer");
                graphicsLayer2.setTranslationX(Offset.m281getXimpl(this.f$0.m763getDraggingItemOffsetF1C5BW0$reorderable_release()));
                break;
            case 3:
                ReusableGraphicsLayerScope graphicsLayer3 = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer3, "$this$graphicsLayer");
                graphicsLayer3.setTranslationY(Offset.m282getYimpl(((Offset) this.f$0.previousDraggingItemOffset.getValue()).packedValue));
                break;
            default:
                ReusableGraphicsLayerScope graphicsLayer4 = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer4, "$this$graphicsLayer");
                graphicsLayer4.setTranslationX(Offset.m281getXimpl(((Offset) this.f$0.previousDraggingItemOffset.getValue()).packedValue));
                break;
        }
        return Unit.INSTANCE;
    }
}
