package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import coil.size.Dimension;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new com.google.android.gms.common.zzb(8);
    public final int zaa;
    public final IBinder zab;
    public final ConnectionResult zac;
    public final boolean zad;
    public final boolean zae;

    public zav(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.zaa = i;
        this.zab = iBinder;
        this.zac = connectionResult;
        this.zad = z;
        this.zae = z2;
    }

    public final boolean equals(Object obj) {
        Object zzwVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        if (this.zac.equals(zavVar.zac)) {
            Object obj2 = null;
            IBinder iBinder = this.zab;
            if (iBinder == null) {
                zzwVar = null;
            } else {
                int i = AccountAccessor.$r8$clinit;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                zzwVar = queryLocalInterface instanceof IAccountAccessor ? (IAccountAccessor) queryLocalInterface : new zzw(iBinder);
            }
            IBinder iBinder2 = zavVar.zab;
            if (iBinder2 != null) {
                int i2 = AccountAccessor.$r8$clinit;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                obj2 = queryLocalInterface2 instanceof IAccountAccessor ? (IAccountAccessor) queryLocalInterface2 : new zzw(iBinder2);
            }
            if (zzah.equal(zzwVar, obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        Dimension.zzc(parcel, 1, 4);
        parcel.writeInt(this.zaa);
        IBinder iBinder = this.zab;
        if (iBinder != null) {
            int zza2 = Dimension.zza(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            Dimension.zzb(parcel, zza2);
        }
        Dimension.writeParcelable(parcel, 3, this.zac, i);
        Dimension.zzc(parcel, 4, 4);
        parcel.writeInt(this.zad ? 1 : 0);
        Dimension.zzc(parcel, 5, 4);
        parcel.writeInt(this.zae ? 1 : 0);
        Dimension.zzb(parcel, zza);
    }
}
