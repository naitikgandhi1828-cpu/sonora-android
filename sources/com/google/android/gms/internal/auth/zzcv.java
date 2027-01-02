package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import androidx.compose.ui.text.TextRangeKt;
import androidx.media3.common.FlagSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zzcv {
    public static final Object zza = new Object();
    public static volatile zzcd zze;
    public static final AtomicInteger zzi;
    public final /* synthetic */ int $r8$classId;
    public final FlagSet.Builder zzb;
    public final String zzc;
    public final Object zzj;
    public volatile int zzk = -1;
    public volatile Object zzl;

    static {
        new AtomicReference();
        zzi = new AtomicInteger();
    }

    public /* synthetic */ zzcv(FlagSet.Builder builder, String str, Object obj, int i) {
        this.$r8$classId = i;
        if (((Uri) builder.flags) == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zzb = builder;
        this.zzc = str;
        this.zzj = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        android.util.Log.e("PhenotypeFlag", "Invalid double value for " + r2.zzc + ": " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        android.util.Log.e("PhenotypeFlag", "Invalid long value for " + r2.zzc + ": " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        android.util.Log.e("PhenotypeFlag", "Invalid byte[] value for " + r2.zzc + ": " + r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str) {
        switch (this.$r8$classId) {
            case 1:
                if (!zzcb.zzc.matcher(str).matches()) {
                    if (!zzcb.zzd.matcher(str).matches()) {
                        Log.e("PhenotypeFlag", "Invalid boolean value for " + this.zzc + ": " + str);
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: all -> 0x0055, TryCatch #2 {all -> 0x0055, all -> 0x00ca, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0037, B:16:0x0048, B:19:0x005d, B:21:0x0065, B:23:0x006d, B:24:0x007d, B:31:0x009b, B:33:0x00a3, B:35:0x00ad, B:37:0x00b3, B:38:0x00b7, B:49:0x00d6, B:52:0x00e0, B:54:0x00e6, B:55:0x00de, B:60:0x00ec, B:63:0x00ef, B:65:0x00f3, B:68:0x00fb, B:69:0x00fe, B:70:0x0102, B:84:0x0097, B:86:0x0107, B:87:0x0109, B:88:0x010a, B:89:0x010f, B:92:0x0110, B:26:0x007e, B:74:0x0088, B:77:0x008d, B:28:0x0094, B:40:0x00b8, B:42:0x00bc, B:44:0x00c4, B:45:0x00d1, B:46:0x00cc, B:47:0x00d3, B:48:0x00d5), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a A[Catch: all -> 0x0055, TryCatch #2 {all -> 0x0055, all -> 0x00ca, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0037, B:16:0x0048, B:19:0x005d, B:21:0x0065, B:23:0x006d, B:24:0x007d, B:31:0x009b, B:33:0x00a3, B:35:0x00ad, B:37:0x00b3, B:38:0x00b7, B:49:0x00d6, B:52:0x00e0, B:54:0x00e6, B:55:0x00de, B:60:0x00ec, B:63:0x00ef, B:65:0x00f3, B:68:0x00fb, B:69:0x00fe, B:70:0x0102, B:84:0x0097, B:86:0x0107, B:87:0x0109, B:88:0x010a, B:89:0x010f, B:92:0x0110, B:26:0x007e, B:74:0x0088, B:77:0x008d, B:28:0x0094, B:40:0x00b8, B:42:0x00bc, B:44:0x00c4, B:45:0x00d1, B:46:0x00cc, B:47:0x00d3, B:48:0x00d5), top: B:4:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb() {
        String str;
        zzcg zzcgVar;
        zzco zzcoVar;
        Object zzb;
        int i = zzi.get();
        if (this.zzk < i) {
            synchronized (this) {
                try {
                    if (this.zzk < i) {
                        zzcd zzcdVar = zze;
                        zzdh zzdhVar = zzdf.zza;
                        Object obj = null;
                        if (zzcdVar != null) {
                            zzdhVar = (zzdh) zzcdVar.zzb.zza();
                            if (zzdhVar.zzb()) {
                                zzci zzciVar = (zzci) zzdhVar.zza();
                                Uri uri = (Uri) this.zzb.flags;
                                String str2 = this.zzc;
                                zzciVar.getClass();
                                SimpleArrayMap simpleArrayMap = uri != null ? (SimpleArrayMap) zzciVar.zza.get(uri.toString()) : null;
                                if (simpleArrayMap != null) {
                                    str = (String) simpleArrayMap.get("".concat(str2));
                                    if (zzcdVar != null) {
                                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                                    }
                                    Uri uri2 = (Uri) this.zzb.flags;
                                    if (uri2 == null) {
                                        ArrayMap arrayMap = zzdd.zza;
                                        throw null;
                                    }
                                    if (zzcq.zza(zzcdVar.zza, uri2)) {
                                        ContentResolver contentResolver = zzcdVar.zza.getContentResolver();
                                        Uri uri3 = (Uri) this.zzb.flags;
                                        ArrayMap arrayMap2 = zzcg.zzb;
                                        synchronized (zzcg.class) {
                                            ArrayMap arrayMap3 = zzcg.zzb;
                                            zzcgVar = (zzcg) arrayMap3.get(uri3);
                                            if (zzcgVar == null) {
                                                try {
                                                    zzcg zzcgVar2 = new zzcg(contentResolver, uri3);
                                                    try {
                                                        arrayMap3.put(uri3, zzcgVar2);
                                                    } catch (SecurityException unused) {
                                                    }
                                                    zzcgVar = zzcgVar2;
                                                } catch (SecurityException unused2) {
                                                }
                                            }
                                        }
                                    } else {
                                        zzcgVar = null;
                                    }
                                    Object zza2 = (zzcgVar == null || (zzb = zzcgVar.zzb(this.zzc)) == null) ? null : zza((String) zzb);
                                    if (zza2 == null) {
                                        if (!this.zzb.buildCalled) {
                                            Context context = zzcdVar.zza;
                                            synchronized (zzco.class) {
                                                if (zzco.zza == null) {
                                                    zzco.zza = TextRangeKt.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzco(context) : new zzco();
                                                }
                                                zzcoVar = zzco.zza;
                                            }
                                            String zzc = zzcoVar.zzc(this.zzb.buildCalled ? null : this.zzc);
                                            if (zzc != null) {
                                                obj = zza(zzc);
                                            }
                                        }
                                        zza2 = obj == null ? this.zzj : obj;
                                    }
                                    if (zzdhVar.zzb()) {
                                        zza2 = str == null ? this.zzj : zza(str);
                                    }
                                    this.zzl = zza2;
                                    this.zzk = i;
                                }
                            }
                        }
                        str = null;
                        if (zzcdVar != null) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
        return this.zzl;
    }
}
