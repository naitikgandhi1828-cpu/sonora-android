package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Handler;
import android.os.UserManager;
import android.util.Log;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzco {
    public static zzco zza;
    public final Object zzb;
    public final Object zzc;

    public zzco() {
        this.zzb = null;
        this.zzc = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.String] */
    public Object zza() {
        int i = 0;
        zzco zzcoVar = (zzco) this.zzb;
        String str = (String) this.zzc;
        ContentResolver contentResolver = ((Context) zzcoVar.zzb).getContentResolver();
        Uri uri = zzcb.zza;
        synchronized (zzcb.class) {
            try {
                Handler handler = null;
                if (zzcb.zze == null) {
                    zzcb.zzl.set(false);
                    zzcb.zze = new HashMap(16, 1.0f);
                    zzcb.zzm = new Object();
                    contentResolver.registerContentObserver(zzcb.zza, true, new zzca(handler, i));
                } else if (zzcb.zzl.getAndSet(false)) {
                    zzcb.zze.clear();
                    zzcb.zzf.clear();
                    zzcb.zzg.clear();
                    zzcb.zzh.clear();
                    zzcb.zzi.clear();
                    zzcb.zzm = new Object();
                }
                Object obj = zzcb.zzm;
                if (zzcb.zze.containsKey(str)) {
                    ?? r10 = (String) zzcb.zze.get(str);
                    if (r10 != 0) {
                        handler = r10;
                    }
                    return handler;
                }
                int length = zzcb.zzk.length;
                Cursor query = contentResolver.query(zzcb.zza, null, null, new String[]{str}, null);
                if (query == null) {
                    return null;
                }
                try {
                    if (!query.moveToFirst()) {
                        synchronized (zzcb.class) {
                            try {
                                if (obj == zzcb.zzm) {
                                    zzcb.zze.put(str, null);
                                }
                            } finally {
                            }
                        }
                        return null;
                    }
                    String string = query.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    synchronized (zzcb.class) {
                        try {
                            if (obj == zzcb.zzm) {
                                zzcb.zze.put(str, string);
                            }
                        } finally {
                        }
                    }
                    if (string != null) {
                        return string;
                    }
                    return null;
                } finally {
                    query.close();
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r5.isUserRunning(android.os.Process.myUserHandle()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005a, code lost:
    
        if (r6 == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String zzc(String str) {
        Object zza2;
        int i;
        boolean z;
        Context context = (Context) this.zzb;
        if (context != null) {
            if (!FragmentManager$FragmentIntentSenderContract.zzb) {
                synchronized (FragmentManager$FragmentIntentSenderContract.class) {
                    try {
                        if (!FragmentManager$FragmentIntentSenderContract.zzb) {
                            i = 1;
                            while (true) {
                                z = false;
                                if (i <= 2) {
                                    if (FragmentManager$FragmentIntentSenderContract.zza == null) {
                                        FragmentManager$FragmentIntentSenderContract.zza = (UserManager) context.getSystemService(UserManager.class);
                                    }
                                    UserManager userManager = FragmentManager$FragmentIntentSenderContract.zza;
                                    if (userManager != null) {
                                        if (userManager.isUserUnlocked()) {
                                            break;
                                        }
                                    } else {
                                        z = true;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            if (z) {
                                FragmentManager$FragmentIntentSenderContract.zza = null;
                            }
                            if (z) {
                                FragmentManager$FragmentIntentSenderContract.zzb = true;
                            }
                        }
                    } catch (NullPointerException e) {
                        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                        FragmentManager$FragmentIntentSenderContract.zza = null;
                        i++;
                    } finally {
                    }
                }
            }
            try {
                zzco zzcoVar = new zzco(this, str);
                try {
                    zza2 = zzcoVar.zza();
                } catch (SecurityException unused) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        zza2 = zzcoVar.zza();
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                return (String) zza2;
            } catch (IllegalStateException | NullPointerException | SecurityException e2) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e2);
                return null;
            }
        }
        return null;
    }

    public /* synthetic */ zzco(zzco zzcoVar, String str) {
        this.zzb = zzcoVar;
        this.zzc = str;
    }

    public zzco(Context context) {
        this.zzb = context;
        zzca zzcaVar = new zzca(null, 1);
        this.zzc = zzcaVar;
        context.getContentResolver().registerContentObserver(zzcb.zza, true, zzcaVar);
    }
}
