package androidx.compose.ui.focus;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FocusRequester$focus$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final FocusRequester$focus$1 INSTANCE$1 = new FocusRequester$focus$1(1, 1);
    public static final FocusRequester$focus$1 INSTANCE$2 = new FocusRequester$focus$1(1, 2);
    public static final FocusRequester$focus$1 INSTANCE$3 = new FocusRequester$focus$1(1, 3);
    public static final FocusRequester$focus$1 INSTANCE = new FocusRequester$focus$1(1, 0);
    public static final FocusRequester$focus$1 INSTANCE$4 = new FocusRequester$focus$1(1, 4);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FocusRequester$focus$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Boolean.valueOf(FocusTraversalKt.requestFocus((FocusTargetNode) obj));
            case 1:
                ((FocusProperties) obj).setCanFocus(false);
                return Unit.INSTANCE;
            case 2:
                int i = ((FocusDirection) obj).value;
                return FocusRequester.Default;
            case 3:
                int i2 = ((FocusDirection) obj).value;
                return FocusRequester.Default;
            default:
                return Boolean.valueOf(FocusTraversalKt.requestFocus((FocusTargetNode) obj));
        }
    }
}
