package androidx.activity.result;

import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;

/* loaded from: classes.dex */
public final class ActivityResultRegistry$CallbackAndContract {
    public final ActivityResultCallback callback;
    public final FragmentManager$FragmentIntentSenderContract contract;

    public ActivityResultRegistry$CallbackAndContract(ActivityResultCallback activityResultCallback, FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract) {
        this.callback = activityResultCallback;
        this.contract = fragmentManager$FragmentIntentSenderContract;
    }
}
