package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ProgressIndicatorKt$IncreaseSemanticsBounds$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $paddingPx;
    public final /* synthetic */ Placeable $placeable;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProgressIndicatorKt$IncreaseSemanticsBounds$1$1(int i, int i2, Placeable placeable) {
        super(1);
        this.$r8$classId = i2;
        this.$placeable = placeable;
        this.$paddingPx = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, 0, -this.$paddingPx);
                break;
            default:
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, this.$placeable, -this.$paddingPx, 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
