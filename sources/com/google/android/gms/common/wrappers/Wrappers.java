package com.google.android.gms.common.wrappers;

import android.content.Context;

/* loaded from: classes.dex */
public final class Wrappers {
    public static final Wrappers zza;
    public PackageManagerWrapper zzb;

    static {
        Wrappers wrappers = new Wrappers();
        wrappers.zzb = null;
        zza = wrappers;
    }

    public static PackageManagerWrapper packageManager(Context context) {
        PackageManagerWrapper packageManagerWrapper;
        Wrappers wrappers = zza;
        synchronized (wrappers) {
            try {
                if (wrappers.zzb == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    wrappers.zzb = new PackageManagerWrapper(context, false);
                }
                packageManagerWrapper = wrappers.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return packageManagerWrapper;
    }
}
