package androidx.compose.ui.platform;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AndroidComposeView$focusSearch$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final AndroidComposeView$focusSearch$1 INSTANCE$1 = new AndroidComposeView$focusSearch$1(1, 1);
    public static final AndroidComposeView$focusSearch$1 INSTANCE = new AndroidComposeView$focusSearch$1(1, 0);
    public static final AndroidComposeView$focusSearch$1 INSTANCE$2 = new AndroidComposeView$focusSearch$1(1, 2);
    public static final AndroidComposeView$focusSearch$1 INSTANCE$3 = new AndroidComposeView$focusSearch$1(1, 3);
    public static final AndroidComposeView$focusSearch$1 INSTANCE$4 = new AndroidComposeView$focusSearch$1(1, 4);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidComposeView$focusSearch$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r1.props.containsKey(androidx.compose.ui.semantics.SemanticsProperties.EditableText) != false) goto L14;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Boolean.TRUE;
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Boolean.FALSE;
            case 3:
                SemanticsConfiguration collapsedSemantics$ui_release = ((LayoutNode) obj).getCollapsedSemantics$ui_release();
                if (collapsedSemantics$ui_release != null) {
                    z = true;
                    if (collapsedSemantics$ui_release.isMergingSemanticsOfDescendants) {
                        break;
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            default:
                return Boolean.valueOf(InvertMatrixKt.canBeSavedToBundle(obj));
        }
    }
}
