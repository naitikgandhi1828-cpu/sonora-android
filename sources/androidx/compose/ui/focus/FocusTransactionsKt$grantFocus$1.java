package androidx.compose.ui.focus;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FocusTransactionsKt$grantFocus$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FocusTargetNode $this_grantFocus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FocusTransactionsKt$grantFocus$1(FocusTargetNode focusTargetNode, int i) {
        super(0);
        this.$r8$classId = i;
        this.$this_grantFocus = focusTargetNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$this_grantFocus.fetchFocusProperties$ui_release();
                break;
            default:
                FocusTargetNode focusTargetNode = this.$this_grantFocus;
                if (focusTargetNode.node.isAttached) {
                    FocusTraversalKt.refreshFocusEventNodes(focusTargetNode);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
