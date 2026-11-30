package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$4;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SelectionManager_androidKt$selectionMagnifier$1$2$1 extends Lambda implements Function1 {
    public final /* synthetic */ Density $density;
    public final /* synthetic */ MutableState $magnifierSize$delegate;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectionManager_androidKt$selectionMagnifier$1$2$1(Density density, MutableState mutableState, int i) {
        super(1);
        this.$r8$classId = i;
        this.$density = density;
        this.$magnifierSize$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Magnifier_androidKt.m42magnifierjPUL71Q$default(new ModalBottomSheetKt$ModalBottomSheet$2$1$4((Function0) obj, 2), new SelectionManager_androidKt$selectionMagnifier$1$2$1(this.$density, this.$magnifierSize$delegate, 1));
            case 1:
                long j = ((DpSize) obj).packedValue;
                float m576getWidthD9Ej5fM = DpSize.m576getWidthD9Ej5fM(j);
                Density density = this.$density;
                this.$magnifierSize$delegate.setValue(new IntSize(IntSizeKt.IntSize(density.mo53roundToPx0680j_4(m576getWidthD9Ej5fM), density.mo53roundToPx0680j_4(DpSize.m575getHeightD9Ej5fM(j)))));
                return Unit.INSTANCE;
            case 2:
                long j2 = ((DpSize) obj).packedValue;
                float m576getWidthD9Ej5fM2 = DpSize.m576getWidthD9Ej5fM(j2);
                Density density2 = this.$density;
                this.$magnifierSize$delegate.setValue(new IntSize(IntSizeKt.IntSize(density2.mo53roundToPx0680j_4(m576getWidthD9Ej5fM2), density2.mo53roundToPx0680j_4(DpSize.m575getHeightD9Ej5fM(j2)))));
                return Unit.INSTANCE;
            default:
                return Magnifier_androidKt.m42magnifierjPUL71Q$default(new ModalBottomSheetKt$ModalBottomSheet$2$1$4((Function0) obj, 3), new SelectionManager_androidKt$selectionMagnifier$1$2$1(this.$density, this.$magnifierSize$delegate, 2));
        }
    }
}
