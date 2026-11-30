package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import coil.size.Dimension;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new com.google.android.gms.common.zzb(10);
    public Bundle zza;
    public Feature[] zzb;
    public int zzc;
    public ConnectionTelemetryConfiguration zzd;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        Dimension.writeBundle(parcel, 1, this.zza);
        Dimension.writeTypedArray(parcel, 2, this.zzb, i);
        Dimension.zzc(parcel, 3, 4);
        parcel.writeInt(this.zzc);
        Dimension.writeParcelable(parcel, 4, this.zzd, i);
        Dimension.zzb(parcel, zza);
    }
}
