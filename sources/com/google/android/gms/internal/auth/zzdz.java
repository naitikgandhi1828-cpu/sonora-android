package com.google.android.gms.internal.auth;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class zzdz extends zzec {
    public final int zzc;

    public zzdz(int i, byte[] bArr) {
        super(bArr);
        zzec.zzi(0, i, bArr.length);
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.auth.zzec
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m("Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m(i, i2, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.auth.zzec
    public final byte zzb(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.auth.zzec
    public final int zzd() {
        return this.zzc;
    }
}
