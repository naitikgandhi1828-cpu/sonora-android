package androidx.compose.material3;

import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AlertDialogKt$AlertDialogFlowRow$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ ComposableLambdaImpl $content;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogFlowRow$2(int i, int i2, ComposableLambdaImpl composableLambdaImpl) {
        super(2);
        this.$r8$classId = i2;
        switch (i2) {
            case 1:
                this.$content = composableLambdaImpl;
                this.$$changed = i;
                super(2);
                break;
            default:
                float f = AlertDialogKt.DialogMinWidth;
                float f2 = AlertDialogKt.DialogMinWidth;
                this.$content = composableLambdaImpl;
                this.$$changed = i;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        ComposableLambdaImpl composableLambdaImpl = this.$content;
        int i = this.$$changed;
        int i2 = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                float f = AlertDialogKt.DialogMinWidth;
                float f2 = AlertDialogKt.DialogMinWidth;
                AlertDialogKt.m196AlertDialogFlowRowixp7dh8(composableLambdaImpl, composerImpl, updateChangedFlags);
                break;
            default:
                LazyLayoutKt.LazySaveableStateHolderProvider(composableLambdaImpl, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
        }
        return unit;
    }
}
