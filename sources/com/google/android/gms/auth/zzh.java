package com.google.android.gms.auth;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzc;
import com.google.android.gms.internal.auth.zzd;
import com.google.android.gms.internal.auth.zzf;
import java.io.IOException;

/* loaded from: classes.dex */
public final class zzh {
    public final String zza;
    public final Bundle zzb;

    public zzh(String str, int i, Bundle bundle) {
        switch (i) {
            case 1:
                if (str == null) {
                    throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
                }
                this.zza = str;
                this.zzb = bundle;
                return;
            default:
                this.zza = str;
                this.zzb = bundle;
                return;
        }
    }

    public void zza(IBinder iBinder) {
        IInterface zzdVar;
        int i = com.google.android.gms.internal.auth.zze.$r8$clinit;
        if (iBinder == null) {
            zzdVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
            zzdVar = queryLocalInterface instanceof zzf ? (zzf) queryLocalInterface : new zzd(iBinder, "com.google.android.auth.IAuthManagerService", 0);
        }
        zzd zzdVar2 = (zzd) zzdVar;
        zzdVar2.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(zzdVar2.zzb);
        obtain.writeString(this.zza);
        Bundle bundle = this.zzb;
        int i2 = zzc.$r8$clinit;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain = Parcel.obtain();
        try {
            zzdVar2.zza.transact(2, obtain, obtain, 0);
            obtain.readException();
            obtain.recycle();
            Bundle bundle2 = (Bundle) (obtain.readInt() != 0 ? (Parcelable) Bundle.CREATOR.createFromParcel(obtain) : null);
            if (bundle2 == null) {
                GoogleAuthUtil.zzd.w("Service call returned null.", new Object[0]);
                throw new IOException("Service unavailable.");
            }
            String string = bundle2.getString("Error");
            if (!bundle2.getBoolean("booleanResult")) {
                throw new GoogleAuthException(string);
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            obtain.recycle();
        }
    }
}
