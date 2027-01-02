package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.base.zau;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class zzs {
    public static HandlerThread zza;
    public static final Object zzb$1 = new Object();
    public static zzs zzc$1;
    public final HashMap zzb = new HashMap();
    public final Context zzc;
    public volatile zau zzd;
    public final ConnectionTracker zzf;
    public final long zzg;
    public final long zzh;

    public zzs(Context context, Looper looper) {
        zzr zzrVar = new zzr(this);
        this.zzc = context.getApplicationContext();
        zau zauVar = new zau(looper, zzrVar);
        Looper.getMainLooper();
        this.zzd = zauVar;
        if (ConnectionTracker.zzc == null) {
            synchronized (ConnectionTracker.zzb) {
                try {
                    if (ConnectionTracker.zzc == null) {
                        ConnectionTracker connectionTracker = new ConnectionTracker();
                        new ConcurrentHashMap();
                        ConnectionTracker.zzc = connectionTracker;
                    }
                } finally {
                }
            }
        }
        ConnectionTracker connectionTracker2 = ConnectionTracker.zzc;
        zzah.checkNotNull(connectionTracker2);
        this.zzf = connectionTracker2;
        this.zzg = 5000L;
        this.zzh = 300000L;
    }

    public static zzs getInstance(Context context) {
        synchronized (zzb$1) {
            try {
                if (zzc$1 == null) {
                    zzc$1 = new zzs(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzc$1;
    }

    public final void zza(zzo zzoVar, ServiceConnection serviceConnection) {
        zzah.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzb) {
            try {
                zzp zzpVar = (zzp) this.zzb.get(zzoVar);
                if (zzpVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + zzoVar.toString());
                }
                if (!zzpVar.zzb.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + zzoVar.toString());
                }
                zzpVar.zzb.remove(serviceConnection);
                if (zzpVar.zzb.isEmpty()) {
                    this.zzd.sendMessageDelayed(this.zzd.obtainMessage(0, zzoVar), this.zzg);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(zzo zzoVar, ServiceConnection serviceConnection, String str) {
        boolean z;
        synchronized (this.zzb) {
            try {
                zzp zzpVar = (zzp) this.zzb.get(zzoVar);
                if (zzpVar == null) {
                    zzpVar = new zzp(this, zzoVar);
                    zzpVar.zzb.put(serviceConnection, serviceConnection);
                    zzpVar.zze(str, null);
                    this.zzb.put(zzoVar, zzpVar);
                } else {
                    this.zzd.removeMessages(0, zzoVar);
                    if (zzpVar.zzb.containsKey(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + zzoVar.toString());
                    }
                    zzpVar.zzb.put(serviceConnection, serviceConnection);
                    int i = zzpVar.zzc;
                    if (i == 1) {
                        serviceConnection.onServiceConnected(zzpVar.zzg, zzpVar.zze);
                    } else if (i == 2) {
                        zzpVar.zze(str, null);
                    }
                }
                z = zzpVar.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
