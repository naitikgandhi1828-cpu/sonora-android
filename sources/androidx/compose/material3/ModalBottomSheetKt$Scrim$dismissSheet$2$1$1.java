package androidx.compose.material3;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ModalBottomSheetKt$Scrim$dismissSheet$2$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ Function0 $onDismissRequest;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ModalBottomSheetKt$Scrim$dismissSheet$2$1$1(Function0 function0, int i) {
        super(0);
        this.$r8$classId = i;
        this.$onDismissRequest = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$onDismissRequest.invoke();
                return Boolean.TRUE;
            case 1:
                this.$onDismissRequest.invoke();
                return Boolean.TRUE;
            default:
                return Float.valueOf(((Number) this.$onDismissRequest.invoke()).floatValue() < 1.0f ? 0.3f : 1.0f);
        }
    }
}
