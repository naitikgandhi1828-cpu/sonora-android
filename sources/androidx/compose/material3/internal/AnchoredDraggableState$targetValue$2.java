package androidx.compose.material3.internal;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AnchoredDraggableState$targetValue$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AnchoredDraggableState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AnchoredDraggableState$targetValue$2(AnchoredDraggableState anchoredDraggableState, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = anchoredDraggableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object closestAnchor;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AnchoredDraggableState anchoredDraggableState = this.this$0;
                Object value = anchoredDraggableState.dragTarget$delegate.getValue();
                if (value != null) {
                    return value;
                }
                float floatValue = anchoredDraggableState.offset$delegate.getFloatValue();
                boolean isNaN = Float.isNaN(floatValue);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = anchoredDraggableState.currentValue$delegate;
                return !isNaN ? anchoredDraggableState.computeTarget(floatValue, 0.0f, parcelableSnapshotMutableState.getValue()) : parcelableSnapshotMutableState.getValue();
            case 1:
                return this.this$0.getAnchors();
            case 2:
                AnchoredDraggableState anchoredDraggableState2 = this.this$0;
                return new Pair(anchoredDraggableState2.getAnchors(), anchoredDraggableState2.targetValue$delegate.getValue());
            default:
                AnchoredDraggableState anchoredDraggableState3 = this.this$0;
                Object value2 = anchoredDraggableState3.dragTarget$delegate.getValue();
                if (value2 != null) {
                    return value2;
                }
                float floatValue2 = anchoredDraggableState3.offset$delegate.getFloatValue();
                boolean isNaN2 = Float.isNaN(floatValue2);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = anchoredDraggableState3.currentValue$delegate;
                if (isNaN2) {
                    return parcelableSnapshotMutableState2.getValue();
                }
                Object value3 = parcelableSnapshotMutableState2.getValue();
                MapDraggableAnchors anchors = anchoredDraggableState3.getAnchors();
                float positionOf = anchors.positionOf(value3);
                if (positionOf != floatValue2 && !Float.isNaN(positionOf) && (positionOf >= floatValue2 ? (closestAnchor = anchors.closestAnchor(floatValue2, false)) != null : (closestAnchor = anchors.closestAnchor(floatValue2, true)) != null)) {
                    value3 = closestAnchor;
                }
                return value3;
        }
    }
}
