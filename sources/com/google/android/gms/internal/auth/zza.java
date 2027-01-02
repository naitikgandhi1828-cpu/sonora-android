package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class zza implements IInterface {
    public final /* synthetic */ int $r8$classId;
    public final IBinder zza;
    public final String zzb;

    public /* synthetic */ zza(IBinder iBinder, String str, int i) {
        this.$r8$classId = i;
        this.zza = iBinder;
        this.zzb = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.$r8$classId) {
        }
        return this.zza;
    }

    public void zbb(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            this.zza.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
