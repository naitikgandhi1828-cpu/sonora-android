package com.google.android.gms.internal.auth;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class zzdm implements zzdj {
    public volatile zzdj zzb;
    public Object zzc;

    public final String toString() {
        Object obj = this.zzb;
        if (obj == zzdl.zza) {
            obj = Scale$$ExternalSyntheticOutline0.m("<supplier that returned ", String.valueOf(this.zzc), ">");
        }
        return Scale$$ExternalSyntheticOutline0.m("Suppliers.memoize(", String.valueOf(obj), ")");
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        zzdj zzdjVar = this.zzb;
        zzdl zzdlVar = zzdl.zza;
        if (zzdjVar != zzdlVar) {
            synchronized (this) {
                try {
                    if (this.zzb != zzdlVar) {
                        Object zza = this.zzb.zza();
                        this.zzc = zza;
                        this.zzb = zzdlVar;
                        return zza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
