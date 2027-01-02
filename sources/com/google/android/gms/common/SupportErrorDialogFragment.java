package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity$HostCallbacks;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.internal.zzah;

/* loaded from: classes.dex */
public class SupportErrorDialogFragment extends DialogFragment {
    public AlertDialog zaa;
    public DialogInterface.OnCancelListener zab;
    public AlertDialog zac;

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.zab;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog() {
        AlertDialog alertDialog = this.zaa;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.mShowsDialog = false;
        if (this.zac == null) {
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = this.mHost;
            SignInHubActivity signInHubActivity = fragmentActivity$HostCallbacks == null ? null : fragmentActivity$HostCallbacks.mContext;
            zzah.checkNotNull(signInHubActivity);
            this.zac = new AlertDialog.Builder(signInHubActivity).create();
        }
        return this.zac;
    }
}
