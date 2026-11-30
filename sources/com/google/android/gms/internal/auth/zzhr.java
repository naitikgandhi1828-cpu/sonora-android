package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public final class zzhr implements Cloneable {
    public zzev zza;
    public final zzhs zzb;

    public zzhr() {
        zzhs zzhsVar;
        zzhsVar = zzhs.zzb;
        this.zzb = zzhsVar;
        if (zzhsVar.zzm()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = zzhsVar.zzc();
    }

    public final Object clone() {
        zzhr zzhrVar = (zzhr) this.zzb.zzn(5);
        zzhrVar.zza = zzc();
        return zzhrVar;
    }

    public final zzev zzc() {
        if (!this.zza.zzm()) {
            return this.zza;
        }
        zzev zzevVar = this.zza;
        zzevVar.getClass();
        zzgf.zza.zzb(zzevVar.getClass()).zze(zzevVar);
        zzevVar.zzj();
        return this.zza;
    }
}
