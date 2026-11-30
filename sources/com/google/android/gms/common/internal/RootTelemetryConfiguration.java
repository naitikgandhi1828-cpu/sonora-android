package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import coil.size.Dimension;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new com.google.android.gms.common.zzb(9);
    public final int zza;
    public final boolean zzb;
    public final boolean zzc;
    public final int zzd;
    public final int zze;

    public RootTelemetryConfiguration(int i, int i2, int i3, boolean z, boolean z2) {
        this.zza = i;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = i2;
        this.zze = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        Dimension.zzc(parcel, 1, 4);
        parcel.writeInt(this.zza);
        Dimension.zzc(parcel, 2, 4);
        parcel.writeInt(this.zzb ? 1 : 0);
        Dimension.zzc(parcel, 3, 4);
        parcel.writeInt(this.zzc ? 1 : 0);
        Dimension.zzc(parcel, 4, 4);
        parcel.writeInt(this.zzd);
        Dimension.zzc(parcel, 5, 4);
        parcel.writeInt(this.zze);
        Dimension.zzb(parcel, zza);
    }
}
