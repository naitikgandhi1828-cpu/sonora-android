package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import coil.size.Dimension;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class zzbw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbw> CREATOR = new zzbx();
    public final int zza;
    public String zzb;

    public zzbw() {
        this.zza = 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        Dimension.zzc(parcel, 1, 4);
        parcel.writeInt(this.zza);
        Dimension.writeString(parcel, 2, this.zzb);
        Dimension.zzb(parcel, zza);
    }

    public zzbw(String str, int i) {
        this.zza = i;
        this.zzb = str;
    }
}
