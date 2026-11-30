package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedFloatRange;

/* loaded from: classes.dex */
public final class ModalBottomSheetKt$ModalBottomSheet$2$1$4 extends Lambda implements Function1 {
    public final /* synthetic */ Function0 $onDismissRequest;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ModalBottomSheetKt$ModalBottomSheet$2$1$4(Function0 function0, int i) {
        super(1);
        this.$r8$classId = i;
        this.$onDismissRequest = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$onDismissRequest.invoke();
                break;
            case 1:
                this.$onDismissRequest.invoke();
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                long j = ((Offset) obj).packedValue;
                this.$onDismissRequest.invoke();
                break;
            default:
                SemanticsPropertiesKt.setProgressBarRangeInfo((SemanticsConfiguration) obj, new ProgressBarRangeInfo(((Number) this.$onDismissRequest.invoke()).floatValue(), new ClosedFloatRange(0.0f, 1.0f), 0));
                break;
        }
        return Unit.INSTANCE;
    }
}
