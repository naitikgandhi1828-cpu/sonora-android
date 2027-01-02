package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public abstract class zzeo {
    public static final zzen zza = new zzen();
    public static final zzen zzb;

    static {
        zzen zzenVar = null;
        try {
            zzenVar = (zzen) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zzb = zzenVar;
    }
}
