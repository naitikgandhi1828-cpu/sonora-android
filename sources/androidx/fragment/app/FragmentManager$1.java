package androidx.fragment.app;

import androidx.activity.OnBackPressedCallback;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FragmentManager$1 extends OnBackPressedCallback {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentManager$1(Function1 function1, boolean z) {
        super(z);
        this.this$0 = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.activity.OnBackPressedCallback
    public final void handleOnBackPressed() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.this$0;
                fragmentManagerImpl.execPendingActions(true);
                if (!fragmentManagerImpl.mOnBackPressedCallback.isEnabled) {
                    fragmentManagerImpl.mOnBackPressedDispatcher.onBackPressed();
                    break;
                } else {
                    fragmentManagerImpl.popBackStackImmediate();
                    break;
                }
            default:
                ((Lambda) this.this$0).invoke(this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentManager$1(FragmentManagerImpl fragmentManagerImpl) {
        super(false);
        this.this$0 = fragmentManagerImpl;
    }
}
