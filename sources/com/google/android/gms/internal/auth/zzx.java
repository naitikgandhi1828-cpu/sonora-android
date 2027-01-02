package com.google.android.gms.internal.auth;

import android.os.Parcel;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class zzx extends zab {
    public final /* synthetic */ TaskCompletionSource zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzx(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Status status = (Status) zac.zaa(parcel, Status.CREATOR);
        zac.zab(parcel);
        RealStrongMemoryCache realStrongMemoryCache = zzab.zzc;
        boolean isSuccess = status.isSuccess();
        TaskCompletionSource taskCompletionSource = this.zza;
        if (!(isSuccess ? taskCompletionSource.trySetResult(null) : taskCompletionSource.trySetException(zzah.fromStatus(status)))) {
            zzab.zzd.w("The task is already complete.", new Object[0]);
        }
        return true;
    }
}
