package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.WindowCompat;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class zzt implements zzdj, RemoteCall {
    public static final zzes zza = new zzes(1);
    public final /* synthetic */ int $r8$classId;
    public final Object zzb;

    public /* synthetic */ zzt(int i, Object obj) {
        this.$r8$classId = i;
        this.zzb = obj;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        zzp zzpVar = (zzp) ((zzi) obj).getService();
        zzx zzxVar = new zzx((TaskCompletionSource) obj2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(zzpVar.zzb);
        int i = zzc.$r8$clinit;
        obtain.writeStrongBinder(zzxVar);
        zzbw zzbwVar = (zzbw) this.zzb;
        obtain.writeInt(1);
        zzbwVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            zzpVar.zza.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:8|(4:10|(1:12)|13|14)|15|(4:17|(1:19)|13|14)|20|(1:22)|23|24|25|26|27|28|(1:30)(1:80)|31|(6:33|34|35|36|37|(2:38|(3:40|(3:55|56|57)(7:42|43|(2:45|(1:48))|49|(1:51)|52|53)|54)(4:58|59|60|61)))(1:79)|62|14) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0072, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0073, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r4);
        r5 = com.google.android.gms.internal.auth.zzdf.zza;
     */
    @Override // com.google.android.gms.internal.auth.zzdj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object zza() {
        zzdh zzdhVar;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        zzdh zzdhVar2;
        switch (this.$r8$classId) {
            case 2:
                String[] strArr = zzcg.zza;
                zzcg zzcgVar = (zzcg) this.zzb;
                Cursor query = zzcgVar.zzc.query(zzcgVar.zzd, strArr, null, null, null);
                if (query == null) {
                    return Collections.emptyMap();
                }
                try {
                    int count = query.getCount();
                    if (count == 0) {
                        return Collections.emptyMap();
                    }
                    Map arrayMap = count <= 256 ? new ArrayMap(count) : new HashMap(count, 1.0f);
                    while (query.moveToNext()) {
                        arrayMap.put(query.getString(0), query.getString(1));
                    }
                    query.close();
                    return arrayMap;
                } finally {
                    query.close();
                }
            default:
                Context context = (Context) this.zzb;
                Object obj = zzcv.zza;
                synchronized (WindowCompat.class) {
                    try {
                        zzdhVar = WindowCompat.zza;
                        if (zzdhVar == null) {
                            String str = Build.TYPE;
                            String str2 = Build.TAGS;
                            if (!str.equals("eng")) {
                                if (str.equals("userdebug")) {
                                }
                                zzdhVar = zzdf.zza;
                                WindowCompat.zza = zzdhVar;
                            }
                            if (!str2.contains("dev-keys")) {
                                if (str2.contains("test-keys")) {
                                }
                                zzdhVar = zzdf.zza;
                                WindowCompat.zza = zzdhVar;
                            }
                            if (!context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            StrictMode.allowThreadDiskWrites();
                            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                            zzdh zzdhVar3 = file.exists() ? new zzdi(file) : zzdf.zza;
                            if (zzdhVar3.zzb()) {
                                Object zza2 = zzdhVar3.zza();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) zza2)));
                                    try {
                                        SimpleArrayMap simpleArrayMap = new SimpleArrayMap(0);
                                        HashMap hashMap = new HashMap();
                                        while (true) {
                                            String readLine = bufferedReader.readLine();
                                            if (readLine != null) {
                                                String[] split = readLine.split(" ", 3);
                                                if (split.length != 3) {
                                                    Log.e("HermeticFileOverrides", "Invalid: " + readLine);
                                                } else {
                                                    String str3 = new String(split[0]);
                                                    String decode = Uri.decode(new String(split[1]));
                                                    String str4 = (String) hashMap.get(split[2]);
                                                    if (str4 == null) {
                                                        String str5 = new String(split[2]);
                                                        str4 = Uri.decode(str5);
                                                        if (str4.length() < 1024 || str4 == str5) {
                                                            hashMap.put(str5, str4);
                                                        }
                                                    }
                                                    if (!simpleArrayMap.containsKey(str3)) {
                                                        simpleArrayMap.put(str3, new SimpleArrayMap(0));
                                                    }
                                                    ((SimpleArrayMap) simpleArrayMap.get(str3)).put(decode, str4);
                                                }
                                            } else {
                                                Log.w("HermeticFileOverrides", "Parsed " + zza2.toString() + " for Android package " + context.getPackageName());
                                                zzci zzciVar = new zzci(simpleArrayMap);
                                                bufferedReader.close();
                                                zzdhVar2 = new zzdi(zzciVar);
                                            }
                                        }
                                    } finally {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th) {
                                            try {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                                            } catch (Exception unused) {
                                            }
                                        }
                                    }
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            } else {
                                zzdhVar2 = zzdf.zza;
                            }
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            zzdhVar = zzdhVar2;
                            WindowCompat.zza = zzdhVar;
                        }
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th2;
                    } finally {
                    }
                }
                return zzdhVar;
        }
    }

    public /* synthetic */ zzt(zzab zzabVar, zzbw zzbwVar) {
        this.$r8$classId = 0;
        this.zzb = zzbwVar;
    }

    public zzt() {
        zzfv zzfvVar;
        this.$r8$classId = 1;
        try {
            zzfvVar = (zzfv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            zzfvVar = zza;
        }
        zzfo zzfoVar = new zzfo(zzes.zza, zzfvVar);
        Charset charset = zzfa.zzb;
        this.zzb = zzfoVar;
    }
}
