package com.google.android.gms.internal.auth;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzhs extends zzev {
    private static final zzhs zzb;
    private zzez zzd = zzgg.zza;

    static {
        zzhs zzhsVar = new zzhs();
        zzb = zzhsVar;
        zzev.zzk(zzhsVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0045, code lost:
    
        if (r9 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzhs zzp(byte[] bArr) {
        zzhs zzhsVar = zzb;
        int length = bArr.length;
        zzel zzelVar = zzel.zza;
        zzev zzc = zzhsVar.zzc();
        try {
            zzgf zzgfVar = zzgf.zza;
            zzgi zzb2 = zzgfVar.zzb(zzc.getClass());
            zzdt zzdtVar = new zzdt();
            zzelVar.getClass();
            zzb2.zzg(zzc, bArr, 0, length, zzdtVar);
            zzb2.zze(zzc);
            byte byteValue = ((Byte) zzc.zzn(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue != 0) {
                    boolean zzi = zzgfVar.zzb(zzc.getClass()).zzi(zzc);
                    zzc.zzn(2);
                }
                throw new zzfb(new zzgy("Message was missing required fields.  (Lite runtime could not determine which fields were missing).").getMessage());
            }
            return (zzhs) zzc;
        } catch (zzfb e) {
            throw e;
        } catch (zzgy e2) {
            throw new zzfb(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzfb) {
                throw ((zzfb) e3.getCause());
            }
            throw new zzfb(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw zzfb.zzf();
        }
    }

    @Override // com.google.android.gms.internal.auth.zzev
    public final Object zzn(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zzgh(zzb, new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzhs();
        }
        if (i2 == 4) {
            return new zzhr();
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzez zzq() {
        return this.zzd;
    }
}
