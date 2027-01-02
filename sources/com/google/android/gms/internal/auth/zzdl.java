package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public final /* synthetic */ class zzdl implements zzdj {
    public static final /* synthetic */ zzdl zza = new zzdl();

    public static boolean zzb(byte[] bArr, int i, int i2) {
        int i3;
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i < i2) {
            while (i < i2) {
                int i4 = i + 1;
                i3 = bArr[i];
                if (i3 < 0) {
                    if (i3 >= -32) {
                        if (i3 >= -16) {
                            if (i4 < i2 - 2) {
                                int i5 = i + 2;
                                int i6 = bArr[i4];
                                if (i6 <= -65) {
                                    if ((((i6 + 112) + (i3 << 28)) >> 30) == 0) {
                                        int i7 = i + 3;
                                        if (bArr[i5] <= 65471) {
                                            i += 4;
                                            if (bArr[i7] > 65471) {
                                            }
                                        }
                                    }
                                }
                                i3 = -1;
                                break;
                            }
                            i3 = zzhn.zza(bArr, i4, i2);
                            break;
                        }
                        if (i4 < i2 - 1) {
                            int i8 = i + 2;
                            char c = bArr[i4];
                            if (c <= 65471 && ((i3 != -32 || c >= 65440) && (i3 != -19 || c < 65440))) {
                                i += 3;
                                if (bArr[i8] > 65471) {
                                }
                            }
                            i3 = -1;
                            break;
                        }
                        i3 = zzhn.zza(bArr, i4, i2);
                        break;
                    }
                    if (i4 >= i2) {
                        break;
                    }
                    if (i3 >= -62) {
                        i += 2;
                        if (bArr[i4] > 65471) {
                        }
                    }
                    i3 = -1;
                    break;
                }
                i = i4;
            }
        }
        i3 = 0;
        return i3 == 0;
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public Object zza() {
        throw new IllegalStateException();
    }
}
