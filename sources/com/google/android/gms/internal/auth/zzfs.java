package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public final class zzfs {
    public static final zzfr zza(Object obj, Object obj2) {
        zzfr zzfrVar = (zzfr) obj;
        zzfr zzfrVar2 = (zzfr) obj2;
        if (!zzfrVar2.isEmpty()) {
            if (!zzfrVar.zzb) {
                zzfrVar = zzfrVar.zzb();
            }
            zzfrVar.zzg();
            if (!zzfrVar2.isEmpty()) {
                zzfrVar.putAll(zzfrVar2);
            }
        }
        return zzfrVar;
    }
}
