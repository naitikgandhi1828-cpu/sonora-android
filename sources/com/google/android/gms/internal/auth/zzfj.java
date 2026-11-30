package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public final class zzfj extends zzfl {
    @Override // com.google.android.gms.internal.auth.zzfl
    public final void zza(long j, Object obj) {
        zzdr zzdrVar = (zzdr) ((zzez) zzhj.zzf(j, obj));
        if (zzdrVar.zza) {
            zzdrVar.zza = false;
        }
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    public final void zzb(long j, Object obj, Object obj2) {
        zzez zzezVar = (zzez) zzhj.zzf(j, obj);
        zzez zzezVar2 = (zzez) zzhj.zzf(j, obj2);
        int size = zzezVar.size();
        int size2 = zzezVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((zzdr) zzezVar).zza) {
                zzezVar = zzezVar.zzd(size2 + size);
            }
            zzezVar.addAll(zzezVar2);
        }
        if (size > 0) {
            zzezVar2 = zzezVar;
        }
        zzhj.zzp(j, obj, zzezVar2);
    }
}
