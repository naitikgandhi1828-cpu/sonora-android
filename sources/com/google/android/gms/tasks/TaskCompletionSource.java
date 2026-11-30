package com.google.android.gms.tasks;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.zzah;

/* loaded from: classes.dex */
public final class TaskCompletionSource {
    public final zzw zza;

    public TaskCompletionSource() {
        zzw zzwVar = new zzw();
        zzwVar.zza = new Object();
        zzwVar.zzb = new zzr(0);
        this.zza = zzwVar;
    }

    public final void setException(ApiException apiException) {
        zzw zzwVar = this.zza;
        zzwVar.getClass();
        synchronized (zzwVar.zza) {
            zzwVar.zzh();
            zzwVar.zzc = true;
            zzwVar.zzf = apiException;
        }
        ((zzr) zzwVar.zzb).zzb(zzwVar);
    }

    public final void setResult(Object obj) {
        zzw zzwVar = this.zza;
        synchronized (zzwVar.zza) {
            zzwVar.zzh();
            zzwVar.zzc = true;
            zzwVar.zze = obj;
        }
        ((zzr) zzwVar.zzb).zzb(zzwVar);
    }

    public final boolean trySetException(Exception exc) {
        zzw zzwVar = this.zza;
        zzwVar.getClass();
        zzah.checkNotNull(exc, "Exception must not be null");
        synchronized (zzwVar.zza) {
            try {
                if (zzwVar.zzc) {
                    return false;
                }
                zzwVar.zzc = true;
                zzwVar.zzf = exc;
                ((zzr) zzwVar.zzb).zzb(zzwVar);
                return true;
            } finally {
            }
        }
    }

    public final boolean trySetResult(Boolean bool) {
        zzw zzwVar = this.zza;
        synchronized (zzwVar.zza) {
            try {
                if (zzwVar.zzc) {
                    return false;
                }
                zzwVar.zzc = true;
                zzwVar.zze = bool;
                ((zzr) zzwVar.zzb).zzb(zzwVar);
                return true;
            } finally {
            }
        }
    }
}
