package androidx.compose.material3;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$2 extends Lambda implements Function1 {
    public final /* synthetic */ Function0 $onDismissRequest;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SheetState $sheetState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$2(SheetState sheetState, Function0 function0, int i) {
        super(1);
        this.$r8$classId = i;
        this.$sheetState = sheetState;
        this.$onDismissRequest = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (!this.$sheetState.isVisible()) {
                    this.$onDismissRequest.invoke();
                }
                break;
            default:
                if (!this.$sheetState.isVisible()) {
                    this.$onDismissRequest.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
