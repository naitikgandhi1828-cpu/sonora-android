package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SheetState$anchoredDraggableState$1 extends Lambda implements Function1 {
    public final /* synthetic */ Density $density;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SheetState$anchoredDraggableState$1(Density density, int i) {
        super(1);
        this.$r8$classId = i;
        this.$density = density;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj).floatValue();
                return Float.valueOf(this.$density.mo59toPx0680j_4(56));
            default:
                ((Number) obj).floatValue();
                return Float.valueOf(this.$density.mo59toPx0680j_4(56));
        }
    }
}
