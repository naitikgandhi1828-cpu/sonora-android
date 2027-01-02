package com.google.android.gms.internal.auth;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzdn implements Serializable, zzdj {
    public final zzhz zza;

    public zzdn(zzhz zzhzVar) {
        this.zza = zzhzVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzdn)) {
            return false;
        }
        Object obj2 = ((zzdn) obj).zza;
        zzhz zzhzVar = this.zza;
        return zzhzVar == obj2 || zzhzVar.equals(obj2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    public final String toString() {
        return Scale$$ExternalSyntheticOutline0.m("Suppliers.ofInstance(", this.zza.toString(), ")");
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        return this.zza;
    }
}
