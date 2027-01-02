package com.google.android.gms.internal.auth;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class zzgb implements zzgi {
    public final zzhs zza;
    public final zzhb zzb;

    public zzgb(zzhb zzhbVar, zzen zzenVar, zzhs zzhsVar) {
        this.zzb = zzhbVar;
        this.zza = zzhsVar;
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(zzev zzevVar) {
        this.zzb.getClass();
        return zzevVar.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final zzev zzd() {
        zzhs zzhsVar = this.zza;
        return zzhsVar != null ? zzhsVar.zzc() : ((zzhr) zzhsVar.zzn(5)).zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        this.zzb.getClass();
        zzhb.zze(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzgk.zzd(this.zzb, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzdt zzdtVar) {
        zzev zzevVar = (zzev) obj;
        if (zzevVar.zzc == zzha.zza) {
            zzevVar.zzc = zzha.zzd();
        }
        throw Transition$$ExternalSyntheticOutline0.m(obj);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(zzev zzevVar, Object obj) {
        this.zzb.getClass();
        return zzevVar.zzc.equals(((zzev) obj).zzc);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        throw Transition$$ExternalSyntheticOutline0.m(obj);
    }
}
