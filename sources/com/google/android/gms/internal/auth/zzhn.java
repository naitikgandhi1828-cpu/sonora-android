package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public abstract class zzhn {
    public static final zzdl zzb;

    static {
        if (zzhj.zzg && zzhj.zzf) {
            int i = zzds.$r8$clinit;
        }
        zzb = new zzdl();
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        byte b = bArr[i - 1];
        if (i3 != 0) {
            if (i3 == 1) {
                byte b2 = bArr[i];
                if (b <= -12 && b2 <= -65) {
                    return b ^ (b2 << 8);
                }
            } else {
                if (i3 != 2) {
                    throw new AssertionError();
                }
                byte b3 = bArr[i];
                byte b4 = bArr[i + 1];
                if (b <= -12 && b3 <= -65 && b4 <= -65) {
                    return ((b3 << 8) ^ b) ^ (b4 << 16);
                }
            }
        } else if (b <= -12) {
            return b;
        }
        return -1;
    }

    public static boolean zzc(byte[] bArr, int i, int i2) {
        zzb.getClass();
        return zzdl.zzb(bArr, i, i2);
    }
}
