package androidx.compose.ui.window;

import android.window.OnBackInvokedCallback;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class Api33Impl$$ExternalSyntheticLambda0 implements OnBackInvokedCallback {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ Api33Impl$$ExternalSyntheticLambda0(Function0 function0, int i) {
        this.$r8$classId = i;
        this.f$0 = function0;
    }

    public final void onBackInvoked() {
        int i = this.$r8$classId;
        Function0 onBackInvoked = this.f$0;
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (onBackInvoked != null) {
                    onBackInvoked.invoke();
                    break;
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(onBackInvoked, "$onBackInvoked");
                onBackInvoked.invoke();
                break;
            default:
                onBackInvoked.invoke();
                break;
        }
    }
}
