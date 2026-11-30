package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class zzgf {
    public static final zzgf zza = new zzgf();
    public final ConcurrentHashMap zzc = new ConcurrentHashMap();
    public final zzt zzb = new zzt();

    public final zzgi zzb(Class cls) {
        zzga zzj;
        zzgb zzgbVar;
        Class cls2;
        Charset charset = zzfa.zzb;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.zzc;
        zzgi zzgiVar = (zzgi) concurrentHashMap.get(cls);
        if (zzgiVar == null) {
            zzt zztVar = this.zzb;
            zztVar.getClass();
            Class cls3 = zzgk.zzb;
            if (!zzev.class.isAssignableFrom(cls) && (cls2 = zzgk.zzb) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
            zzgh zzb = ((zzfo) zztVar.zzb).zzb(cls);
            if ((zzb.zzd & 2) == 2) {
                boolean isAssignableFrom = zzev.class.isAssignableFrom(cls);
                zzhs zzhsVar = zzb.zza;
                if (isAssignableFrom) {
                    zzgbVar = new zzgb(zzgk.zzd, zzeo.zza, zzhsVar);
                } else {
                    zzhb zzhbVar = zzgk.zzc;
                    zzen zzenVar = zzeo.zzb;
                    if (zzenVar == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    zzgbVar = new zzgb(zzhbVar, zzenVar, zzhsVar);
                }
                zzgiVar = zzgbVar;
            } else {
                if (zzev.class.isAssignableFrom(cls)) {
                    if (zzb.zzc() - 1 != 1) {
                        int i = zzgd.$r8$clinit;
                        zzfj zzfjVar = zzfl.zzb;
                        zzhb zzhbVar2 = zzgk.zzd;
                        zzen zzenVar2 = zzeo.zza;
                        int i2 = zzft.$r8$clinit;
                        zzj = zzga.zzj(zzb, zzfjVar, zzhbVar2);
                    } else {
                        int i3 = zzgd.$r8$clinit;
                        zzfj zzfjVar2 = zzfl.zzb;
                        zzhb zzhbVar3 = zzgk.zzd;
                        int i4 = zzft.$r8$clinit;
                        zzj = zzga.zzj(zzb, zzfjVar2, zzhbVar3);
                    }
                } else if (zzb.zzc() - 1 != 1) {
                    int i5 = zzgd.$r8$clinit;
                    zzfh zzfhVar = zzfl.zza;
                    zzhb zzhbVar4 = zzgk.zzc;
                    if (zzeo.zzb == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    int i6 = zzft.$r8$clinit;
                    zzj = zzga.zzj(zzb, zzfhVar, zzhbVar4);
                } else {
                    int i7 = zzgd.$r8$clinit;
                    zzfh zzfhVar2 = zzfl.zza;
                    zzhb zzhbVar5 = zzgk.zzc;
                    int i8 = zzft.$r8$clinit;
                    zzj = zzga.zzj(zzb, zzfhVar2, zzhbVar5);
                }
                zzgiVar = zzj;
            }
            zzgi zzgiVar2 = (zzgi) concurrentHashMap.putIfAbsent(cls, zzgiVar);
            if (zzgiVar2 != null) {
                return zzgiVar2;
            }
        }
        return zzgiVar;
    }
}
