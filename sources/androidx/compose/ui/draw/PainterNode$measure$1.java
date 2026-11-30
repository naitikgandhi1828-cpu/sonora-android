package androidx.compose.ui.draw;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class PainterNode$measure$1 extends Lambda implements Function1 {
    public final /* synthetic */ Placeable $placeable;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PainterNode$measure$1(Placeable placeable, int i) {
        super(1);
        this.$r8$classId = i;
        this.$placeable = placeable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 1:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 2:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 3:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 4:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case OffsetKt.Right /* 5 */:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case OffsetKt.End /* 6 */:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                LayoutDirection parentLayoutDirection = placementScope.getParentLayoutDirection();
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                Placeable placeable = this.$placeable;
                if (parentLayoutDirection == layoutDirection || placementScope.getParentWidth() == 0) {
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(0L, placeable.apparentToRealOffset), 0.0f, (Function1) null);
                } else {
                    int i = (int) 0;
                    long IntOffset = TsUtil.IntOffset((placementScope.getParentWidth() - placeable.width) - i, i);
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, (Function1) null);
                }
                break;
            case 7:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 8:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case OffsetKt.Start /* 9 */:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case OffsetKt.Left /* 10 */:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 11:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            case 12:
                Placeable.PlacementScope.placeRelativeWithLayer$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
            default:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.$placeable, 0, 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
