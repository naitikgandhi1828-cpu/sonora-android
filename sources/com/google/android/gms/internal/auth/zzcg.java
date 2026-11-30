package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzcg {
    public final ContentResolver zzc;
    public final Uri zzd;
    public final zzcf zzf;
    public final Object zzg;
    public volatile Map zzh;
    public final ArrayList zzi;
    public static final ArrayMap zzb = new ArrayMap(0);
    public static final String[] zza = {"key", "value"};

    public zzcg(ContentResolver contentResolver, Uri uri) {
        zzcf zzcfVar = new zzcf(this);
        this.zzf = zzcfVar;
        this.zzg = new Object();
        this.zzi = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.zzc = contentResolver;
        this.zzd = uri;
        contentResolver.registerContentObserver(uri, false, zzcfVar);
    }

    public static synchronized void zzd() {
        synchronized (zzcg.class) {
            try {
                Iterator it = ((ArrayMap.ValueCollection) zzb.values()).iterator();
                while (it.hasNext()) {
                    zzcg zzcgVar = (zzcg) it.next();
                    zzcgVar.zzc.unregisterContentObserver(zzcgVar.zzf);
                }
                zzb.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.StrictMode$ThreadPolicy, java.util.Map] */
    public final Object zzb(String str) {
        Map map;
        Map map2;
        Object zza2;
        Map map3 = this.zzh;
        Map map4 = map3;
        if (map3 == null) {
            synchronized (this.zzg) {
                ?? r0 = this.zzh;
                if (r0 != 0) {
                    map2 = r0;
                } else {
                    try {
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            zzt zztVar = new zzt(2, this);
                            try {
                                zza2 = zztVar.zza();
                            } catch (SecurityException unused) {
                                long clearCallingIdentity = Binder.clearCallingIdentity();
                                try {
                                    zza2 = zztVar.zza();
                                } finally {
                                    Binder.restoreCallingIdentity(clearCallingIdentity);
                                }
                            }
                            map = (Map) zza2;
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            map = null;
                        }
                        this.zzh = map;
                        map2 = map;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(r0);
                        throw th;
                    }
                }
            }
            map4 = map2;
        }
        if (map4 == null) {
            map4 = Collections.emptyMap();
        }
        return (String) map4.get(str);
    }
}
