package com.google.android.gms.internal.auth;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class zzcb {
    public static final Uri zza = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Pattern zzc;
    public static final Pattern zzd;
    public static HashMap zze;
    public static final HashMap zzf;
    public static final HashMap zzg;
    public static final HashMap zzh;
    public static final HashMap zzi;
    public static final String[] zzk;
    public static final AtomicBoolean zzl;
    public static Object zzm;

    static {
        Uri.parse("content://com.google.android.gsf.gservices/prefix");
        zzc = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        zzd = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        zzl = new AtomicBoolean();
        zzf = new HashMap(16, 1.0f);
        zzg = new HashMap(16, 1.0f);
        zzh = new HashMap(16, 1.0f);
        zzi = new HashMap(16, 1.0f);
        zzk = new String[0];
    }
}
