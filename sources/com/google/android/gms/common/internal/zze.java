package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class zze implements ServiceConnection {
    public final /* synthetic */ GmsClient zza;
    public final int zzb;

    public zze(GmsClient gmsClient, int i) {
        this.zza = gmsClient;
        this.zzb = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        int i2;
        if (iBinder == null) {
            GmsClient gmsClient = this.zza;
            synchronized (gmsClient.zzp) {
                i = gmsClient.zzv;
            }
            if (i == 3) {
                gmsClient.zzC = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            zzb zzbVar = gmsClient.zzb;
            zzbVar.sendMessage(zzbVar.obtainMessage(i2, gmsClient.zzd.get(), 16));
            return;
        }
        synchronized (this.zza.zzq) {
            try {
                GmsClient gmsClient2 = this.zza;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                gmsClient2.zzr = (queryLocalInterface == null || !(queryLocalInterface instanceof zzad)) ? new zzad(iBinder) : (zzad) queryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        GmsClient gmsClient3 = this.zza;
        int i3 = this.zzb;
        gmsClient3.getClass();
        zzg zzgVar = new zzg(gmsClient3, 0);
        zzb zzbVar2 = gmsClient3.zzb;
        zzbVar2.sendMessage(zzbVar2.obtainMessage(7, i3, -1, zzgVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        GmsClient gmsClient;
        synchronized (this.zza.zzq) {
            gmsClient = this.zza;
            gmsClient.zzr = null;
        }
        int i = this.zzb;
        zzb zzbVar = gmsClient.zzb;
        zzbVar.sendMessage(zzbVar.obtainMessage(6, i, 1));
    }
}
