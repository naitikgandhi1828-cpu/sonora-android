package coil.compose;

import androidx.compose.ui.layout.Placeable;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ContentPainterNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Placeable f$0;

    public /* synthetic */ ContentPainterNode$$ExternalSyntheticLambda0(Placeable placeable, int i) {
        this.$r8$classId = i;
        this.f$0 = placeable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope layout = (Placeable.PlacementScope) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Placeable.PlacementScope.placeRelative$default(layout, this.f$0, 0, 0);
                break;
            case 1:
                Placeable.PlacementScope.place$default(layout, this.f$0, 0, 0);
                break;
            default:
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Placeable placeable = this.f$0;
                if (placeable != null) {
                    Placeable.PlacementScope.place$default(layout, placeable, 0, 0);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
