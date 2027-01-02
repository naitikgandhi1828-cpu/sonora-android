package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class zzgk {
    public static final Class zzb;
    public static final zzhb zzc;
    public static final zzhb zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zzhb zzhbVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzhbVar = (zzhb) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzhbVar;
        zzd = new zzhb();
    }

    public static void zzd(zzhb zzhbVar, Object obj, Object obj2) {
        zzhbVar.getClass();
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        zzha zzhaVar2 = ((zzev) obj2).zzc;
        zzha zzhaVar3 = zzha.zza;
        if (!zzhaVar3.equals(zzhaVar2)) {
            if (zzhaVar3.equals(zzhaVar)) {
                int i = zzhaVar.zzb + zzhaVar2.zzb;
                int[] copyOf = Arrays.copyOf(zzhaVar.zzc, i);
                System.arraycopy(zzhaVar2.zzc, 0, copyOf, zzhaVar.zzb, zzhaVar2.zzb);
                Object[] copyOf2 = Arrays.copyOf(zzhaVar.zzd, i);
                System.arraycopy(zzhaVar2.zzd, 0, copyOf2, zzhaVar.zzb, zzhaVar2.zzb);
                zzhaVar = new zzha(i, copyOf, copyOf2, true);
            } else {
                zzhaVar.getClass();
                if (!zzhaVar2.equals(zzhaVar3)) {
                    if (!zzhaVar.zze) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = zzhaVar.zzb + zzhaVar2.zzb;
                    zzhaVar.zzi(i2);
                    System.arraycopy(zzhaVar2.zzc, 0, zzhaVar.zzc, zzhaVar.zzb, zzhaVar2.zzb);
                    System.arraycopy(zzhaVar2.zzd, 0, zzhaVar.zzd, zzhaVar.zzb, zzhaVar2.zzb);
                    zzhaVar.zzb = i2;
                }
            }
        }
        zzevVar.zzc = zzhaVar;
    }

    public static boolean zzf(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
