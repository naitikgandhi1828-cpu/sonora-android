package com.google.android.gms.internal.auth;

import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class zzga implements zzgi {
    public static final int[] zza = new int[0];
    public static final Unsafe zzb = zzhj.zzg();
    public final int[] zzc;
    public final Object[] zzd;
    public final int zze;
    public final int zzf;
    public final zzdq zzg;
    public final int[] zzh;
    public final int zzi;
    public final int zzj;
    public final zzfl zzk;
    public final zzhb zzl;

    public zzga(int[] iArr, Object[] objArr, int i, int i2, zzdq zzdqVar, int[] iArr2, int i3, int i4, zzfl zzflVar, zzhb zzhbVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzh = iArr2;
        this.zzi = i3;
        this.zzj = i4;
        this.zzk = zzflVar;
        this.zzl = zzhbVar;
        this.zzg = zzdqVar;
    }

    public static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzga zzj(zzgh zzghVar, zzfl zzflVar, zzhb zzhbVar) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char charAt3;
        int i8;
        char charAt4;
        int i9;
        char charAt5;
        int i10;
        char charAt6;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        char charAt9;
        int i14;
        char charAt10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        Field zzv;
        char charAt11;
        int i23;
        int i24;
        Object obj;
        Field zzv2;
        Object obj2;
        Field zzv3;
        int i25;
        char charAt12;
        int i26;
        char charAt13;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        if (!(zzghVar instanceof zzgh)) {
            ErrorCode$EnumUnboxingLocalUtility.m(zzghVar);
            throw null;
        }
        zzghVar.getClass();
        String str = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";
        char c = 55296;
        if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0) >= 55296) {
            int i29 = 1;
            while (true) {
                i = i29 + 1;
                if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i29) < 55296) {
                    break;
                }
                i29 = i;
            }
        } else {
            i = 1;
        }
        int i30 = i + 1;
        int charAt16 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i);
        if (charAt16 >= 55296) {
            int i31 = charAt16 & 8191;
            int i32 = 13;
            while (true) {
                i28 = i30 + 1;
                charAt15 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i30);
                if (charAt15 < 55296) {
                    break;
                }
                i31 |= (charAt15 & 8191) << i32;
                i32 += 13;
                i30 = i28;
            }
            charAt16 = i31 | (charAt15 << i32);
            i30 = i28;
        }
        if (charAt16 == 0) {
            i6 = 0;
            charAt = 0;
            charAt2 = 0;
            i5 = 0;
            i3 = 0;
            i2 = 0;
            iArr = zza;
            i4 = 0;
        } else {
            int i33 = i30 + 1;
            int charAt17 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i30);
            if (charAt17 >= 55296) {
                int i34 = charAt17 & 8191;
                int i35 = 13;
                while (true) {
                    i14 = i33 + 1;
                    charAt10 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i33);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i34 |= (charAt10 & 8191) << i35;
                    i35 += 13;
                    i33 = i14;
                }
                charAt17 = i34 | (charAt10 << i35);
                i33 = i14;
            }
            int i36 = i33 + 1;
            int charAt18 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i33);
            if (charAt18 >= 55296) {
                int i37 = charAt18 & 8191;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    charAt9 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i36);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i37 |= (charAt9 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                charAt18 = i37 | (charAt9 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int charAt19 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i36);
            if (charAt19 >= 55296) {
                int i40 = charAt19 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    charAt8 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i39);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i40 |= (charAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                charAt19 = i40 | (charAt8 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int charAt20 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i39);
            if (charAt20 >= 55296) {
                int i43 = charAt20 & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    charAt7 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i42);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i43 |= (charAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                charAt20 = i43 | (charAt7 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            charAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i42);
            if (charAt >= 55296) {
                int i46 = charAt & 8191;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    charAt6 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i46 |= (charAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                charAt = i46 | (charAt6 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            charAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
            if (charAt2 >= 55296) {
                int i49 = charAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    charAt5 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i48);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i49 |= (charAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                charAt2 = i49 | (charAt5 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            int charAt21 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i48);
            if (charAt21 >= 55296) {
                int i52 = charAt21 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    charAt4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i51);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i52 |= (charAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                charAt21 = i52 | (charAt4 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            int charAt22 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i51);
            if (charAt22 >= 55296) {
                int i55 = charAt22 & 8191;
                int i56 = 13;
                while (true) {
                    i7 = i54 + 1;
                    charAt3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i54);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i55 |= (charAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i7;
                }
                charAt22 = i55 | (charAt3 << i56);
                i54 = i7;
            }
            int i57 = charAt22 + charAt2 + charAt21;
            int i58 = charAt17 + charAt17 + charAt18;
            int[] iArr2 = new int[i57];
            i2 = charAt22;
            i3 = charAt20;
            i4 = charAt17;
            i30 = i54;
            iArr = iArr2;
            i5 = charAt19;
            i6 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzghVar.zze();
        Class<?> cls = zzghVar.zza().getClass();
        int i59 = i2 + charAt2;
        int i60 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[i60];
        int i61 = i2;
        int i62 = i59;
        int i63 = 0;
        int i64 = 0;
        while (i30 < 12) {
            int i65 = i30 + 1;
            int charAt23 = str.charAt(i30);
            if (charAt23 >= c) {
                int i66 = charAt23 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i27 = i67 + 1;
                    charAt14 = str.charAt(i67);
                    if (charAt14 < c) {
                        break;
                    }
                    i66 |= (charAt14 & 8191) << i68;
                    i68 += 13;
                    i67 = i27;
                }
                charAt23 = i66 | (charAt14 << i68);
                i15 = i27;
            } else {
                i15 = i65;
            }
            int i69 = i15 + 1;
            int charAt24 = str.charAt(i15);
            if (charAt24 >= c) {
                int i70 = charAt24 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i26 = i71 + 1;
                    charAt13 = str.charAt(i71);
                    if (charAt13 < c) {
                        break;
                    }
                    i70 |= (charAt13 & 8191) << i72;
                    i72 += 13;
                    i71 = i26;
                }
                charAt24 = i70 | (charAt13 << i72);
                i16 = i26;
            } else {
                i16 = i69;
            }
            if ((charAt24 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int i73 = charAt24 & 255;
            int i74 = i2;
            if (i73 >= 51) {
                int i75 = i16 + 1;
                int charAt25 = str.charAt(i16);
                char c2 = 55296;
                if (charAt25 >= 55296) {
                    int i76 = charAt25 & 8191;
                    int i77 = 13;
                    while (true) {
                        i25 = i75 + 1;
                        charAt12 = str.charAt(i75);
                        if (charAt12 < c2) {
                            break;
                        }
                        i76 |= (charAt12 & 8191) << i77;
                        i77 += 13;
                        i75 = i25;
                        c2 = 55296;
                    }
                    charAt25 = i76 | (charAt12 << i77);
                    i75 = i25;
                }
                int i78 = i73 - 51;
                int i79 = i75;
                if (i78 == 9 || i78 == 17) {
                    int i80 = i64 / 3;
                    i24 = i6 + 1;
                    objArr[i80 + i80 + 1] = zze[i6];
                } else {
                    if (i78 == 12 && (zzghVar.zzc() == 1 || (charAt24 & 2048) != 0)) {
                        int i81 = i64 / 3;
                        i24 = i6 + 1;
                        objArr[i81 + i81 + 1] = zze[i6];
                    }
                    int i82 = charAt25 + charAt25;
                    obj = zze[i82];
                    if (obj instanceof Field) {
                        zzv2 = zzv(cls, (String) obj);
                        zze[i82] = zzv2;
                    } else {
                        zzv2 = (Field) obj;
                    }
                    int i83 = i5;
                    i17 = i3;
                    i22 = (int) unsafe.objectFieldOffset(zzv2);
                    int i84 = i82 + 1;
                    obj2 = zze[i84];
                    if (obj2 instanceof Field) {
                        zzv3 = zzv(cls, (String) obj2);
                        zze[i84] = zzv3;
                    } else {
                        zzv3 = (Field) obj2;
                    }
                    i19 = (int) unsafe.objectFieldOffset(zzv3);
                    i18 = i83;
                    i20 = i79;
                    i21 = 0;
                }
                i6 = i24;
                int i822 = charAt25 + charAt25;
                obj = zze[i822];
                if (obj instanceof Field) {
                }
                int i832 = i5;
                i17 = i3;
                i22 = (int) unsafe.objectFieldOffset(zzv2);
                int i842 = i822 + 1;
                obj2 = zze[i842];
                if (obj2 instanceof Field) {
                }
                i19 = (int) unsafe.objectFieldOffset(zzv3);
                i18 = i832;
                i20 = i79;
                i21 = 0;
            } else {
                int i85 = i5;
                i17 = i3;
                int i86 = i6 + 1;
                Field zzv4 = zzv(cls, (String) zze[i6]);
                if (i73 == 9 || i73 == 17) {
                    i18 = i85;
                    int i87 = i64 / 3;
                    objArr[i87 + i87 + 1] = zzv4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i18 = i85;
                        int i88 = i64 / 3;
                        i23 = i6 + 2;
                        objArr[i88 + i88 + 1] = zze[i86];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i18 = i85;
                        if (zzghVar.zzc() == 1 || (charAt24 & 2048) != 0) {
                            int i89 = i64 / 3;
                            i23 = i6 + 2;
                            objArr[i89 + i89 + 1] = zze[i86];
                        }
                    } else {
                        if (i73 == 50) {
                            int i90 = i61 + 1;
                            iArr[i61] = i64;
                            int i91 = i64 / 3;
                            int i92 = i6 + 2;
                            int i93 = i91 + i91;
                            objArr[i93] = zze[i86];
                            if ((charAt24 & 2048) != 0) {
                                i86 = i6 + 3;
                                objArr[i93 + 1] = zze[i92];
                                i61 = i90;
                            } else {
                                i61 = i90;
                                i86 = i92;
                            }
                        }
                        i18 = i85;
                    }
                    i86 = i23;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(zzv4);
                i19 = 1048575;
                if ((charAt24 & 4096) == 0 || i73 > 17) {
                    i20 = i16;
                    i21 = 0;
                } else {
                    int i94 = i16 + 1;
                    int charAt26 = str.charAt(i16);
                    if (charAt26 >= 55296) {
                        int i95 = charAt26 & 8191;
                        int i96 = 13;
                        while (true) {
                            i20 = i94 + 1;
                            charAt11 = str.charAt(i94);
                            if (charAt11 < 55296) {
                                break;
                            }
                            i95 |= (charAt11 & 8191) << i96;
                            i96 += 13;
                            i94 = i20;
                        }
                        charAt26 = i95 | (charAt11 << i96);
                    } else {
                        i20 = i94;
                    }
                    int i97 = (charAt26 / 32) + i4 + i4;
                    Object obj3 = zze[i97];
                    if (obj3 instanceof Field) {
                        zzv = (Field) obj3;
                    } else {
                        zzv = zzv(cls, (String) obj3);
                        zze[i97] = zzv;
                    }
                    i21 = charAt26 % 32;
                    i19 = (int) unsafe.objectFieldOffset(zzv);
                }
                if (i73 >= 18 && i73 <= 49) {
                    iArr[i62] = objectFieldOffset;
                    i62++;
                }
                i6 = i86;
                i22 = objectFieldOffset;
            }
            int i98 = i64 + 1;
            iArr3[i64] = charAt23;
            int i99 = i64 + 2;
            String str2 = str;
            iArr3[i98] = i22 | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20);
            i64 += 3;
            iArr3[i99] = (i21 << 20) | i19;
            i30 = i20;
            i5 = i18;
            i2 = i74;
            str = str2;
            i3 = i17;
            c = 55296;
        }
        return new zzga(iArr3, objArr, i5, i3, zzghVar.zza(), iArr, i2, i59, zzflVar, zzhbVar);
    }

    public static int zzk(zzev zzevVar, long j) {
        return ((Integer) zzhj.zzf(j, zzevVar)).intValue();
    }

    public static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    public static Field zzv(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public final void zzB(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzo(i) & 1048575, obj2);
        zzz(i, obj);
    }

    public final void zzC(Object obj, int i, Object obj2, int i2) {
        zzb.putObject(obj, zzo(i2) & 1048575, obj2);
        zzhj.zzn(i, this.zzc[i2 + 2] & 1048575, obj);
    }

    public final boolean zzD(zzev zzevVar, Object obj, int i) {
        return zzE(i, zzevVar) == zzE(i, obj);
    }

    public final boolean zzE(int i, Object obj) {
        int i2 = this.zzc[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & zzhj.zzc(j, obj)) != 0;
        }
        int zzo = zzo(i);
        long j2 = zzo & 1048575;
        switch (zzn(zzo)) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Double.doubleToRawLongBits(zzhj.zze.zza(j2, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zze.zzb(j2, obj)) != 0;
            case 2:
                return zzhj.zzd(j2, obj) != 0;
            case 3:
                return zzhj.zzd(j2, obj) != 0;
            case 4:
                return zzhj.zzc(j2, obj) != 0;
            case OffsetKt.Right /* 5 */:
                return zzhj.zzd(j2, obj) != 0;
            case OffsetKt.End /* 6 */:
                return zzhj.zzc(j2, obj) != 0;
            case 7:
                return zzhj.zze.zzf(j2, obj);
            case 8:
                Object zzf = zzhj.zzf(j2, obj);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzec) {
                    return !zzec.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case OffsetKt.Start /* 9 */:
                return zzhj.zzf(j2, obj) != null;
            case OffsetKt.Left /* 10 */:
                return !zzec.zzb.equals(zzhj.zzf(j2, obj));
            case 11:
                return zzhj.zzc(j2, obj) != 0;
            case 12:
                return zzhj.zzc(j2, obj) != 0;
            case 13:
                return zzhj.zzc(j2, obj) != 0;
            case 14:
                return zzhj.zzd(j2, obj) != 0;
            case OffsetKt.Horizontal /* 15 */:
                return zzhj.zzc(j2, obj) != 0;
            case 16:
                return zzhj.zzd(j2, obj) != 0;
            case 17:
                return zzhj.zzf(j2, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean zzI(int i, int i2, Object obj) {
        return zzhj.zzc((long) (this.zzc[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0207, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e9, code lost:
    
        r3 = r8 + r3;
     */
    @Override // com.google.android.gms.internal.auth.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(zzev zzevVar) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int[] iArr = this.zzc;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int zzo = zzo(i5);
            int i6 = iArr[i5];
            long j = 1048575 & zzo;
            int i7 = 1237;
            int i8 = 37;
            switch (zzn(zzo)) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    i = i4 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzhj.zze.zza(j, zzevVar));
                    Charset charset = zzfa.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i4 * 53;
                    floatToIntBits = Float.floatToIntBits(zzhj.zze.zzb(j, zzevVar));
                    i4 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i4 * 53;
                    doubleToLongBits = zzhj.zzd(j, zzevVar);
                    Charset charset2 = zzfa.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i4 * 53;
                    doubleToLongBits = zzhj.zzd(j, zzevVar);
                    Charset charset3 = zzfa.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzc(j, zzevVar);
                    i4 = floatToIntBits + i2;
                    break;
                case OffsetKt.Right /* 5 */:
                    i = i4 * 53;
                    doubleToLongBits = zzhj.zzd(j, zzevVar);
                    Charset charset4 = zzfa.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case OffsetKt.End /* 6 */:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzc(j, zzevVar);
                    i4 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean zzf = zzhj.zze.zzf(j, zzevVar);
                    Charset charset5 = zzfa.zzb;
                    break;
                case 8:
                    i2 = i4 * 53;
                    floatToIntBits = ((String) zzhj.zzf(j, zzevVar)).hashCode();
                    i4 = floatToIntBits + i2;
                    break;
                case OffsetKt.Start /* 9 */:
                    Object zzf2 = zzhj.zzf(j, zzevVar);
                    if (zzf2 != null) {
                        i8 = zzf2.hashCode();
                    }
                    i4 = (i4 * 53) + i8;
                    break;
                case OffsetKt.Left /* 10 */:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzf(j, zzevVar).hashCode();
                    i4 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzc(j, zzevVar);
                    i4 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzc(j, zzevVar);
                    i4 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzc(j, zzevVar);
                    i4 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i4 * 53;
                    doubleToLongBits = zzhj.zzd(j, zzevVar);
                    Charset charset6 = zzfa.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case OffsetKt.Horizontal /* 15 */:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzc(j, zzevVar);
                    i4 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i4 * 53;
                    doubleToLongBits = zzhj.zzd(j, zzevVar);
                    Charset charset7 = zzfa.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object zzf3 = zzhj.zzf(j, zzevVar);
                    if (zzf3 != null) {
                        i8 = zzf3.hashCode();
                    }
                    i4 = (i4 * 53) + i8;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzf(j, zzevVar).hashCode();
                    i4 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    floatToIntBits = zzhj.zzf(j, zzevVar).hashCode();
                    i4 = floatToIntBits + i2;
                    break;
                case 51:
                    if (zzI(i6, i5, zzevVar)) {
                        i = i4 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(j, zzevVar)).doubleValue());
                        Charset charset8 = zzfa.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(j, zzevVar)).floatValue());
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzI(i6, i5, zzevVar)) {
                        i = i4 * 53;
                        doubleToLongBits = ((Long) zzhj.zzf(j, zzevVar)).longValue();
                        Charset charset9 = zzfa.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzI(i6, i5, zzevVar)) {
                        i = i4 * 53;
                        doubleToLongBits = ((Long) zzhj.zzf(j, zzevVar)).longValue();
                        Charset charset10 = zzfa.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzk(zzevVar, j);
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzI(i6, i5, zzevVar)) {
                        i = i4 * 53;
                        doubleToLongBits = ((Long) zzhj.zzf(j, zzevVar)).longValue();
                        Charset charset11 = zzfa.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzk(zzevVar, j);
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzI(i6, i5, zzevVar)) {
                        i3 = i4 * 53;
                        boolean booleanValue = ((Boolean) zzhj.zzf(j, zzevVar)).booleanValue();
                        Charset charset12 = zzfa.zzb;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = ((String) zzhj.zzf(j, zzevVar)).hashCode();
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzhj.zzf(j, zzevVar).hashCode();
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzhj.zzf(j, zzevVar).hashCode();
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzk(zzevVar, j);
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzk(zzevVar, j);
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzk(zzevVar, j);
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzI(i6, i5, zzevVar)) {
                        i = i4 * 53;
                        doubleToLongBits = ((Long) zzhj.zzf(j, zzevVar)).longValue();
                        Charset charset13 = zzfa.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzk(zzevVar, j);
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzI(i6, i5, zzevVar)) {
                        i = i4 * 53;
                        doubleToLongBits = ((Long) zzhj.zzf(j, zzevVar)).longValue();
                        Charset charset14 = zzfa.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzI(i6, i5, zzevVar)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzhj.zzf(j, zzevVar).hashCode();
                        i4 = floatToIntBits + i2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.zzl.getClass();
        return zzevVar.zzc.hashCode() + (i4 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0be4, code lost:
    
        r1 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0c24, code lost:
    
        if (r1 == 1048575) goto L496;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0c26, code lost:
    
        r37.putInt(r10, r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0c2c, code lost:
    
        r1 = r41.zzi;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0c30, code lost:
    
        if (r1 >= r41.zzj) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0c32, code lost:
    
        r2 = r41.zzh[r1];
        r3 = r20[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0c45, code lost:
    
        if (com.google.android.gms.internal.auth.zzhj.zzf(zzo(r2) & 1048575, r10) != null) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0c4d, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0c49, code lost:
    
        zzq(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0c4f, code lost:
    
        if (r9 != 0) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0c53, code lost:
    
        if (r8 != r45) goto L508;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0c5a, code lost:
    
        throw com.google.android.gms.internal.auth.zzfb.zzd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0c61, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0c5d, code lost:
    
        if (r8 > r45) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0c5f, code lost:
    
        if (r12 != r9) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0c66, code lost:
    
        throw com.google.android.gms.internal.auth.zzfb.zzd();
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0bc1  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0909 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x091d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:624:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0bf3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzb(Object obj, byte[] bArr, int i, int i2, int i3, zzdt zzdtVar) {
        int[] iArr;
        int i4;
        Object obj2;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        zzdt zzdtVar2;
        int i13;
        int i14;
        int i15;
        zzha zzhaVar;
        int i16;
        int i17;
        zzdt zzdtVar3;
        int i18;
        int i19;
        Unsafe unsafe2;
        boolean z;
        int i20;
        boolean z2;
        boolean z3;
        int i21;
        int i22;
        int zzm;
        int i23;
        int i24;
        Object obj3;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int zzk;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z4;
        int zzh;
        int i35;
        int i36;
        char c;
        int i37;
        int zzh2;
        Object obj4 = obj;
        int i38 = i2;
        int i39 = i3;
        zzdt zzdtVar4 = zzdtVar;
        int i40 = 3;
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        Unsafe unsafe3 = zzb;
        int i41 = i;
        int i42 = -1;
        int i43 = 0;
        int i44 = 1048575;
        int i45 = 0;
        int i46 = 0;
        while (true) {
            int[] iArr2 = this.zzc;
            if (i41 < i38) {
                int i47 = i41 + 1;
                int i48 = bArr[i41];
                if (i48 < 0) {
                    i47 = Okio.zzi(i48, bArr, i47, zzdtVar4);
                    i48 = zzdtVar4.zza;
                }
                int i49 = i48 >>> 3;
                int i50 = this.zzf;
                int i51 = this.zze;
                if (i49 > i42) {
                    i10 = (i49 < i51 || i49 > i50) ? -1 : zzm(i49, i43 / i40);
                    i8 = 0;
                } else if (i49 < i51 || i49 > i50) {
                    i8 = 0;
                    i9 = -1;
                    i10 = -1;
                    if (i10 != i9) {
                        iArr = iArr2;
                        i11 = i40;
                        i4 = i39;
                        i7 = i48;
                        unsafe = unsafe3;
                        i12 = i49;
                        i5 = i44;
                        obj2 = obj4;
                        zzdtVar2 = zzdtVar4;
                        i13 = i47;
                        i14 = i8;
                    } else {
                        int i52 = i48 & 7;
                        int i53 = iArr2[i10 + 1];
                        int zzn = zzn(i53);
                        long j = i53 & 1048575;
                        int i54 = i48;
                        if (zzn <= 17) {
                            int i55 = iArr2[i10 + 2];
                            int i56 = 1 << (i55 >>> 20);
                            iArr = iArr2;
                            int i57 = 1048575;
                            int i58 = i55 & 1048575;
                            int i59 = i44;
                            if (i58 != i59) {
                                if (i59 != 1048575) {
                                    unsafe3.putInt(obj4, i59, i45);
                                    i57 = 1048575;
                                }
                                i16 = i58 == i57 ? 0 : unsafe3.getInt(obj4, i58);
                                i17 = i58;
                            } else {
                                i16 = i45;
                                i17 = i59;
                            }
                            switch (zzn) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    z2 = true;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 == 1) {
                                        zzhj.zzl(obj4, j, Double.longBitsToDouble(Okio.zzn(i47, bArr)));
                                        i15 = i47 + 8;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i45 = i16 | i56;
                                        zzdtVar4 = zzdtVar3;
                                        i40 = i11;
                                        i41 = i15;
                                        break;
                                    }
                                    i7 = i54;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    i13 = i47;
                                    i14 = i19;
                                    i5 = i17;
                                    i45 = i16;
                                    obj2 = obj4;
                                    zzdtVar2 = zzdtVar3;
                                    i12 = i18;
                                    break;
                                case 1:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    z2 = true;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 == 5) {
                                        zzhj.zzm(obj4, j, Float.intBitsToFloat(Okio.zzb(i47, bArr)));
                                        i15 = i47 + 4;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i45 = i16 | i56;
                                        zzdtVar4 = zzdtVar3;
                                        i40 = i11;
                                        i41 = i15;
                                        break;
                                    }
                                    i7 = i54;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    i13 = i47;
                                    i14 = i19;
                                    i5 = i17;
                                    i45 = i16;
                                    obj2 = obj4;
                                    zzdtVar2 = zzdtVar3;
                                    i12 = i18;
                                    break;
                                case 2:
                                case 3:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    z3 = true;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 != 0) {
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        int zzk2 = Okio.zzk(bArr, i47, zzdtVar3);
                                        unsafe2.putLong(obj, j, zzdtVar3.zzb);
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        i41 = zzk2;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i40 = 3;
                                        i42 = i18;
                                        i45 = i16 | i56;
                                        break;
                                    }
                                case 4:
                                case 11:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    z3 = true;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 == 0) {
                                        i15 = Okio.zzh(bArr, i47, zzdtVar3);
                                        unsafe2.putInt(obj4, j, zzdtVar3.zza);
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i45 = i16 | i56;
                                        zzdtVar4 = zzdtVar3;
                                        i40 = i11;
                                        i41 = i15;
                                        break;
                                    }
                                    i7 = i54;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    i13 = i47;
                                    i14 = i19;
                                    i5 = i17;
                                    i45 = i16;
                                    obj2 = obj4;
                                    zzdtVar2 = zzdtVar3;
                                    i12 = i18;
                                    break;
                                case OffsetKt.Right /* 5 */:
                                case 14:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i21 = 1;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 != 1) {
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        unsafe2.putLong(obj, j, Okio.zzn(i47, bArr));
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i41 = i47 + 8;
                                        i45 = i16 | i56;
                                        i40 = 3;
                                        i42 = i18;
                                        break;
                                    }
                                case OffsetKt.End /* 6 */:
                                case 13:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i21 = 1;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 != 5) {
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, Okio.zzb(i47, bArr));
                                        i22 = i47 + 4;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = i22;
                                        i45 = i16 | i56;
                                        i40 = i11;
                                        break;
                                    }
                                case 7:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i21 = 1;
                                    z = false;
                                    i11 = 3;
                                    i19 = i10;
                                    if (i52 != 0) {
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        i22 = Okio.zzk(bArr, i47, zzdtVar3);
                                        zzhj.zzk(obj4, j, zzdtVar3.zzb != 0);
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = i22;
                                        i45 = i16 | i56;
                                        i40 = i11;
                                        break;
                                    }
                                case 8:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i19 = i10;
                                    if (i52 != 2) {
                                        z = false;
                                        i11 = 3;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        if ((i53 & 536870912) != 0) {
                                            i22 = Okio.zzh(bArr, i47, zzdtVar3);
                                            int i60 = zzdtVar3.zza;
                                            if (i60 < 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i60 == 0) {
                                                zzdtVar3.zzc = "";
                                                i21 = 1;
                                                i11 = 3;
                                            } else {
                                                zzdl zzdlVar = zzhn.zzb;
                                                int length = bArr.length;
                                                if ((((length - i22) - i60) | i22 | i60) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i22), Integer.valueOf(i60)));
                                                }
                                                int i61 = i22 + i60;
                                                char[] cArr = new char[i60];
                                                int i62 = 0;
                                                while (i22 < i61) {
                                                    byte b = bArr[i22];
                                                    if (zaa.zzd(b)) {
                                                        i22++;
                                                        cArr[i62] = (char) b;
                                                        i62++;
                                                    } else {
                                                        int i63 = 1;
                                                        while (i22 < i61) {
                                                            int i64 = i22 + 1;
                                                            byte b2 = bArr[i22];
                                                            if (zaa.zzd(b2)) {
                                                                cArr[i62] = (char) b2;
                                                                i62++;
                                                                i22 = i64;
                                                                while (i22 < i61) {
                                                                    byte b3 = bArr[i22];
                                                                    if (zaa.zzd(b3)) {
                                                                        i22 += i63;
                                                                        cArr[i62] = (char) b3;
                                                                        i62++;
                                                                    }
                                                                }
                                                            } else if (b2 < -32) {
                                                                if (i64 >= i61) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                i22 += 2;
                                                                zaa.zzc(b2, bArr[i64], cArr, i62);
                                                                i62++;
                                                                i63 = 1;
                                                            } else if (b2 < -16) {
                                                                if (i64 >= i61 - 1) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                int i65 = i22 + 2;
                                                                i22 += 3;
                                                                zaa.zzb(b2, bArr[i64], bArr[i65], cArr, i62);
                                                                i63 = 1;
                                                                i62++;
                                                            } else {
                                                                if (i64 >= i61 - 2) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                byte b4 = bArr[i64];
                                                                int i66 = i22 + 3;
                                                                byte b5 = bArr[i22 + 2];
                                                                i22 += 4;
                                                                zaa.zza(b2, b4, b5, bArr[i66], cArr, i62);
                                                                i62 += 2;
                                                                i63 = 1;
                                                            }
                                                        }
                                                        i11 = 3;
                                                        zzdtVar3.zzc = new String(cArr, 0, i62);
                                                        i22 = i61;
                                                        i21 = i63;
                                                    }
                                                }
                                                int i632 = 1;
                                                while (i22 < i61) {
                                                }
                                                i11 = 3;
                                                zzdtVar3.zzc = new String(cArr, 0, i62);
                                                i22 = i61;
                                                i21 = i632;
                                            }
                                        } else {
                                            i21 = 1;
                                            i11 = 3;
                                            i22 = Okio.zzh(bArr, i47, zzdtVar3);
                                            int i67 = zzdtVar3.zza;
                                            if (i67 < 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i67 == 0) {
                                                zzdtVar3.zzc = "";
                                            } else {
                                                zzdtVar3.zzc = new String(bArr, i22, i67, zzfa.zzb);
                                                i22 += i67;
                                            }
                                        }
                                        unsafe2.putObject(obj4, j, zzdtVar3.zzc);
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = i22;
                                        i45 = i16 | i56;
                                        i40 = i11;
                                        break;
                                    }
                                case OffsetKt.Start /* 9 */:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i19 = i10;
                                    if (i52 != 2) {
                                        z = false;
                                        i11 = 3;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        Object zzt = zzt(i19, obj4);
                                        i38 = i2;
                                        zzm = Okio.zzm(zzt, zzr(i19), bArr, i47, i38, zzdtVar);
                                        zzB(obj4, i19, zzt);
                                        i23 = i16 | i56;
                                        i46 = i54;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = zzm;
                                        i45 = i23;
                                        i40 = 3;
                                        break;
                                    }
                                case OffsetKt.Left /* 10 */:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i19 = i10;
                                    if (i52 != 2) {
                                        z = false;
                                        i11 = 3;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        zzm = Okio.zza(bArr, i47, zzdtVar3);
                                        unsafe2.putObject(obj4, j, zzdtVar3.zzc);
                                        i23 = i16 | i56;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = zzm;
                                        i45 = i23;
                                        i40 = 3;
                                        break;
                                    }
                                case 12:
                                    zzdtVar3 = zzdtVar;
                                    unsafe2 = unsafe3;
                                    i18 = i49;
                                    i19 = i10;
                                    if (i52 != 0) {
                                        z = false;
                                        i11 = 3;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        zzm = Okio.zzh(bArr, i47, zzdtVar3);
                                        int i68 = zzdtVar3.zza;
                                        zzq(i19);
                                        unsafe2.putInt(obj4, j, i68);
                                        i23 = i16 | i56;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = zzm;
                                        i45 = i23;
                                        i40 = 3;
                                        break;
                                    }
                                case OffsetKt.Horizontal /* 15 */:
                                    zzdtVar3 = zzdtVar;
                                    Unsafe unsafe4 = unsafe3;
                                    i18 = i49;
                                    i19 = i10;
                                    if (i52 != 0) {
                                        unsafe2 = unsafe4;
                                        z = false;
                                        i11 = 3;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        zzm = Okio.zzh(bArr, i47, zzdtVar3);
                                        unsafe2 = unsafe4;
                                        unsafe2.putInt(obj4, j, Lifecycles.zzb(zzdtVar3.zza));
                                        i23 = i16 | i56;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        unsafe3 = unsafe2;
                                        i43 = i19;
                                        i44 = i17;
                                        i42 = i18;
                                        i41 = zzm;
                                        i45 = i23;
                                        i40 = 3;
                                        break;
                                    }
                                case 16:
                                    int i69 = i10;
                                    Unsafe unsafe5 = unsafe3;
                                    zzdtVar3 = zzdtVar;
                                    if (i52 != 0) {
                                        i18 = i49;
                                        i19 = i69;
                                        i11 = 3;
                                        unsafe2 = unsafe5;
                                        z = false;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        int zzk3 = Okio.zzk(bArr, i47, zzdtVar3);
                                        unsafe5.putLong(obj, j, Lifecycles.zzc(zzdtVar3.zzb));
                                        i20 = i16 | i56;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        zzdtVar4 = zzdtVar3;
                                        i41 = zzk3;
                                        i43 = i69;
                                        unsafe3 = unsafe5;
                                        i44 = i17;
                                        i42 = i49;
                                        i40 = 3;
                                        i45 = i20;
                                        break;
                                    }
                                default:
                                    i40 = 3;
                                    if (i52 != 3) {
                                        zzdtVar3 = zzdtVar;
                                        i11 = 3;
                                        unsafe2 = unsafe3;
                                        i18 = i49;
                                        z = false;
                                        i19 = i10;
                                        i7 = i54;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        i13 = i47;
                                        i14 = i19;
                                        i5 = i17;
                                        i45 = i16;
                                        obj2 = obj4;
                                        zzdtVar2 = zzdtVar3;
                                        i12 = i18;
                                        break;
                                    } else {
                                        Object zzt2 = zzt(i10, obj4);
                                        int i70 = i10;
                                        i41 = Okio.zzl(zzt2, zzr(i10), bArr, i47, i2, (i49 << 3) | 4, zzdtVar);
                                        zzB(obj4, i70, zzt2);
                                        i20 = i16 | i56;
                                        i46 = i54;
                                        i38 = i2;
                                        i39 = i3;
                                        i42 = i49;
                                        i43 = i70;
                                        unsafe3 = unsafe3;
                                        i44 = i17;
                                        zzdtVar4 = zzdtVar;
                                        i45 = i20;
                                        break;
                                    }
                            }
                        } else {
                            iArr = iArr2;
                            zzdt zzdtVar5 = zzdtVar4;
                            Unsafe unsafe6 = unsafe3;
                            i18 = i49;
                            int i71 = i44;
                            int i72 = i10;
                            if (zzn != 27) {
                                i5 = i71;
                                if (zzn > 49) {
                                    zzdtVar2 = zzdtVar5;
                                    unsafe = unsafe6;
                                    i26 = 3;
                                    i25 = i47;
                                    i14 = i72;
                                    i24 = i54;
                                    if (zzn != 50) {
                                        Unsafe unsafe7 = zzb;
                                        long j2 = iArr[i14 + 2] & 1048575;
                                        switch (zzn) {
                                            case 51:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 1) {
                                                    unsafe7.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(Okio.zzn(i29, bArr))));
                                                    i15 = i29 + 8;
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    if (i15 == i29) {
                                                        i14 = i27;
                                                        i4 = i3;
                                                        i13 = i15;
                                                        i7 = i28;
                                                        break;
                                                    } else {
                                                        i38 = i2;
                                                        i39 = i3;
                                                        zzdtVar4 = zzdtVar2;
                                                        i42 = i12;
                                                        obj4 = obj2;
                                                        i40 = i11;
                                                        i44 = i5;
                                                        unsafe3 = unsafe;
                                                        i46 = i28;
                                                        i43 = i27;
                                                        i41 = i15;
                                                        break;
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                            case 52:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 5) {
                                                    unsafe7.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(Okio.zzb(i29, bArr))));
                                                    i15 = i29 + 4;
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 0) {
                                                    i15 = Okio.zzk(bArr, i29, zzdtVar2);
                                                    unsafe7.putObject(obj2, j, Long.valueOf(zzdtVar2.zzb));
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 0) {
                                                    i15 = Okio.zzh(bArr, i29, zzdtVar2);
                                                    unsafe7.putObject(obj2, j, Integer.valueOf(zzdtVar2.zza));
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 1) {
                                                    unsafe7.putObject(obj2, j, Long.valueOf(Okio.zzn(i29, bArr)));
                                                    i15 = i29 + 8;
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 5) {
                                                    unsafe7.putObject(obj2, j, Integer.valueOf(Okio.zzb(i29, bArr)));
                                                    i15 = i29 + 4;
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 58:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 0) {
                                                    zzk = Okio.zzk(bArr, i29, zzdtVar2);
                                                    unsafe7.putObject(obj2, j, Boolean.valueOf(zzdtVar2.zzb != 0));
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    i15 = zzk;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 59:
                                                obj2 = obj;
                                                i30 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                if (i52 == 2) {
                                                    int zzh3 = Okio.zzh(bArr, i29, zzdtVar2);
                                                    int i73 = zzdtVar2.zza;
                                                    if (i73 == 0) {
                                                        unsafe7.putObject(obj2, j, "");
                                                        i27 = i30;
                                                    } else {
                                                        if ((i53 & 536870912) != 0 && !zzhn.zzc(bArr, zzh3, zzh3 + i73)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        i27 = i30;
                                                        unsafe7.putObject(obj2, j, new String(bArr, zzh3, i73, zzfa.zzb));
                                                        zzh3 += i73;
                                                    }
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    i15 = zzh3;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i27 = i30;
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 60:
                                                obj2 = obj;
                                                i30 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                if (i52 == 2) {
                                                    Object zzu = zzu(i12, i30, obj2);
                                                    i29 = i25;
                                                    i15 = Okio.zzm(zzu, zzr(i30), bArr, i25, i2, zzdtVar);
                                                    zzC(obj2, i12, zzu, i30);
                                                    i27 = i30;
                                                    if (i15 == i29) {
                                                    }
                                                } else {
                                                    i29 = i25;
                                                    i27 = i30;
                                                    i15 = i29;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                obj2 = obj;
                                                i31 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                if (i52 == 2) {
                                                    zzk = Okio.zza(bArr, i25, zzdtVar2);
                                                    unsafe7.putObject(obj2, j, zzdtVar2.zzc);
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    i27 = i31;
                                                    i29 = i25;
                                                    i15 = zzk;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i27 = i31;
                                                i29 = i25;
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 63:
                                                obj2 = obj;
                                                i31 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                if (i52 == 0) {
                                                    zzk = Okio.zzh(bArr, i25, zzdtVar2);
                                                    int i74 = zzdtVar2.zza;
                                                    zzq(i31);
                                                    unsafe7.putObject(obj2, j, Integer.valueOf(i74));
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    i27 = i31;
                                                    i29 = i25;
                                                    i15 = zzk;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i27 = i31;
                                                i29 = i25;
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 66:
                                                obj2 = obj;
                                                i31 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                if (i52 == 0) {
                                                    zzk = Okio.zzh(bArr, i25, zzdtVar2);
                                                    unsafe7.putObject(obj2, j, Integer.valueOf(Lifecycles.zzb(zzdtVar2.zza)));
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    i27 = i31;
                                                    i29 = i25;
                                                    i15 = zzk;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i27 = i31;
                                                i29 = i25;
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 67:
                                                obj2 = obj;
                                                i31 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                if (i52 == 0) {
                                                    zzk = Okio.zzk(bArr, i25, zzdtVar2);
                                                    unsafe7.putObject(obj2, j, Long.valueOf(Lifecycles.zzc(zzdtVar2.zzb)));
                                                    unsafe7.putInt(obj2, j2, i12);
                                                    i27 = i31;
                                                    i29 = i25;
                                                    i15 = zzk;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                i27 = i31;
                                                i29 = i25;
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                            case 68:
                                                if (i52 == 3) {
                                                    Object zzu2 = zzu(i18, i14, obj);
                                                    zzgi zzr = zzr(i14);
                                                    i29 = i25;
                                                    i28 = i24;
                                                    i11 = 3;
                                                    int zzl = Okio.zzl(zzu2, zzr, bArr, i29, i2, (i24 & (-8)) | 4, zzdtVar);
                                                    zzC(obj, i18, zzu2, i14);
                                                    i27 = i14;
                                                    obj2 = obj;
                                                    i15 = zzl;
                                                    i12 = i18;
                                                    if (i15 == i29) {
                                                    }
                                                } else {
                                                    i28 = i24;
                                                    i11 = 3;
                                                    obj2 = obj;
                                                    i27 = i14;
                                                    i12 = i18;
                                                    i29 = i25;
                                                    i15 = i29;
                                                    if (i15 == i29) {
                                                    }
                                                }
                                                break;
                                            default:
                                                obj2 = obj;
                                                i27 = i14;
                                                i28 = i24;
                                                i12 = i18;
                                                i11 = 3;
                                                i29 = i25;
                                                i15 = i29;
                                                if (i15 == i29) {
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i52 == 2) {
                                            Unsafe unsafe8 = zzb;
                                            int i75 = i14 / 3;
                                            Object obj5 = this.zzd[i75 + i75];
                                            Object object = unsafe8.getObject(obj, j);
                                            if (!((zzfr) object).zze()) {
                                                zzfr zzb2 = zzfr.zza().zzb();
                                                zzfs.zza(zzb2, object);
                                                unsafe8.putObject(obj, j, zzb2);
                                            }
                                            ErrorCode$EnumUnboxingLocalUtility.m(obj5);
                                            throw null;
                                        }
                                        obj3 = obj;
                                        i4 = i3;
                                        i13 = i25;
                                        obj2 = obj3;
                                        i7 = i24;
                                        i11 = i26;
                                    }
                                } else {
                                    long j3 = i53;
                                    Unsafe unsafe9 = zzb;
                                    zzdr zzdrVar = (zzdr) ((zzez) unsafe9.getObject(obj4, j));
                                    if (!zzdrVar.zzc()) {
                                        int size = zzdrVar.size();
                                        zzez zzd = zzdrVar.zzd(size != 0 ? size + size : 10);
                                        unsafe9.putObject(obj4, j, zzd);
                                        zzdrVar = zzd;
                                    }
                                    switch (zzn) {
                                        case 18:
                                        case 35:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar2 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar2);
                                                i13 = Okio.zzh(bArr, i34, zzdtVar2);
                                                int i76 = zzdtVar2.zza + i13;
                                                if (i13 < i76) {
                                                    Double.longBitsToDouble(Okio.zzn(i13, bArr));
                                                    throw null;
                                                }
                                                if (i13 != i76) {
                                                    throw zzfb.zzf();
                                                }
                                                z4 = true;
                                                if (i13 != i34) {
                                                    obj2 = obj;
                                                    i4 = i3;
                                                    i7 = i32;
                                                    i12 = i18;
                                                    i11 = 3;
                                                    break;
                                                } else {
                                                    i39 = i3;
                                                    i38 = i33;
                                                    i43 = i14;
                                                    i46 = i32;
                                                    i44 = i5;
                                                    i42 = i18;
                                                    unsafe3 = unsafe;
                                                    i40 = 3;
                                                    i41 = i13;
                                                    zzdtVar4 = zzdtVar2;
                                                    obj4 = obj;
                                                    break;
                                                }
                                            } else {
                                                z4 = true;
                                                if (i52 == 1) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar2);
                                                    Double.longBitsToDouble(Okio.zzn(i34, bArr));
                                                    throw null;
                                                }
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                        case 19:
                                        case 36:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar3 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar3);
                                                i13 = Okio.zzh(bArr, i34, zzdtVar2);
                                                int i77 = zzdtVar2.zza + i13;
                                                if (i13 < i77) {
                                                    Float.intBitsToFloat(Okio.zzb(i13, bArr));
                                                    throw null;
                                                }
                                                if (i13 != i77) {
                                                    throw zzfb.zzf();
                                                }
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 5) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar3);
                                                    Float.intBitsToFloat(Okio.zzb(i34, bArr));
                                                    throw null;
                                                }
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar4 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar4);
                                                i13 = Okio.zzh(bArr, i34, zzdtVar2);
                                                int i78 = zzdtVar2.zza + i13;
                                                if (i13 < i78) {
                                                    Okio.zzk(bArr, i13, zzdtVar2);
                                                    throw null;
                                                }
                                                if (i13 != i78) {
                                                    throw zzfb.zzf();
                                                }
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar4);
                                                    Okio.zzk(bArr, i34, zzdtVar2);
                                                    throw null;
                                                }
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar5 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                i13 = Okio.zzf(bArr, i34, zzdrVar5, zzdtVar2);
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    Okio.zzj(bArr, i34, zzdrVar5, zzdtVar2);
                                                    throw null;
                                                }
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar6 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar6);
                                                i13 = Okio.zzh(bArr, i34, zzdtVar2);
                                                int i79 = zzdtVar2.zza + i13;
                                                if (i13 < i79) {
                                                    Okio.zzn(i13, bArr);
                                                    throw null;
                                                }
                                                if (i13 != i79) {
                                                    throw zzfb.zzf();
                                                }
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 1) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar6);
                                                    Okio.zzn(i34, bArr);
                                                    throw null;
                                                }
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar7 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar7);
                                                i13 = Okio.zzh(bArr, i34, zzdtVar2);
                                                int i80 = zzdtVar2.zza + i13;
                                                if (i13 < i80) {
                                                    Okio.zzb(i13, bArr);
                                                    throw null;
                                                }
                                                if (i13 != i80) {
                                                    throw zzfb.zzf();
                                                }
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 5) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar7);
                                                    Okio.zzb(i34, bArr);
                                                    throw null;
                                                }
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i32 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar8 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar8);
                                                i13 = Okio.zzh(bArr, i34, zzdtVar2);
                                                int i81 = zzdtVar2.zza + i13;
                                                if (i13 < i81) {
                                                    Okio.zzk(bArr, i13, zzdtVar2);
                                                    throw null;
                                                }
                                                if (i13 != i81) {
                                                    throw zzfb.zzf();
                                                }
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar8);
                                                    Okio.zzk(bArr, i34, zzdtVar2);
                                                    throw null;
                                                }
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 26:
                                            int i82 = i54;
                                            i33 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            zzdr zzdrVar9 = zzdrVar;
                                            i34 = i47;
                                            i14 = i72;
                                            if (i52 == 2) {
                                                if ((536870912 & j3) == 0) {
                                                    zzh = Okio.zzh(bArr, i34, zzdtVar2);
                                                    int i83 = zzdtVar2.zza;
                                                    if (i83 < 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i83 == 0) {
                                                        zzdrVar9.add("");
                                                    } else {
                                                        zzdrVar9.add(new String(bArr, zzh, i83, zzfa.zzb));
                                                        zzh += i83;
                                                    }
                                                    while (true) {
                                                        if (zzh < i33) {
                                                            int zzh4 = Okio.zzh(bArr, zzh, zzdtVar2);
                                                            i32 = i82;
                                                            if (i32 == zzdtVar2.zza) {
                                                                zzh = Okio.zzh(bArr, zzh4, zzdtVar2);
                                                                int i84 = zzdtVar2.zza;
                                                                if (i84 < 0) {
                                                                    throw zzfb.zzc();
                                                                }
                                                                if (i84 == 0) {
                                                                    zzdrVar9.add("");
                                                                } else {
                                                                    zzdrVar9.add(new String(bArr, zzh, i84, zzfa.zzb));
                                                                    zzh += i84;
                                                                }
                                                                i82 = i32;
                                                            }
                                                        } else {
                                                            i32 = i82;
                                                        }
                                                    }
                                                } else {
                                                    i32 = i82;
                                                    zzh = Okio.zzh(bArr, i34, zzdtVar2);
                                                    int i85 = zzdtVar2.zza;
                                                    if (i85 < 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i85 == 0) {
                                                        zzdrVar9.add("");
                                                    } else {
                                                        int i86 = zzh + i85;
                                                        if (!zzhn.zzc(bArr, zzh, i86)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        zzdrVar9.add(new String(bArr, zzh, i85, zzfa.zzb));
                                                        zzh = i86;
                                                    }
                                                    while (zzh < i33) {
                                                        int zzh5 = Okio.zzh(bArr, zzh, zzdtVar2);
                                                        if (i32 == zzdtVar2.zza) {
                                                            zzh = Okio.zzh(bArr, zzh5, zzdtVar2);
                                                            int i87 = zzdtVar2.zza;
                                                            if (i87 < 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i87 == 0) {
                                                                zzdrVar9.add("");
                                                            } else {
                                                                int i88 = zzh + i87;
                                                                if (!zzhn.zzc(bArr, zzh, i88)) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                zzdrVar9.add(new String(bArr, zzh, i87, zzfa.zzb));
                                                                zzh = i88;
                                                            }
                                                        }
                                                    }
                                                }
                                                i13 = zzh;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                i32 = i82;
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 27:
                                            i35 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            i36 = i72;
                                            c = 2;
                                            i37 = i54;
                                            if (i52 == 2) {
                                                i34 = i47;
                                                i33 = i35;
                                                int zze = Okio.zze(zzr(i36), i37, bArr, i47, i2, zzdrVar, zzdtVar);
                                                i14 = i36;
                                                i13 = zze;
                                                i32 = i37;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            }
                                            i34 = i47;
                                            i33 = i35;
                                            i14 = i36;
                                            i32 = i37;
                                            z4 = true;
                                            i13 = i34;
                                            if (i13 != i34) {
                                            }
                                            break;
                                        case 28:
                                            i35 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            i36 = i72;
                                            c = 2;
                                            i37 = i54;
                                            if (i52 == 2) {
                                                zzh2 = Okio.zzh(bArr, i47, zzdtVar2);
                                                int i89 = zzdtVar2.zza;
                                                if (i89 < 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i89 > bArr.length - zzh2) {
                                                    throw zzfb.zzf();
                                                }
                                                if (i89 == 0) {
                                                    zzdrVar.add(zzec.zzb);
                                                } else {
                                                    zzdrVar.add(zzec.zzk(bArr, zzh2, i89));
                                                    zzh2 += i89;
                                                }
                                                while (zzh2 < i35) {
                                                    int zzh6 = Okio.zzh(bArr, zzh2, zzdtVar2);
                                                    if (i37 == zzdtVar2.zza) {
                                                        zzh2 = Okio.zzh(bArr, zzh6, zzdtVar2);
                                                        int i90 = zzdtVar2.zza;
                                                        if (i90 < 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i90 > bArr.length - zzh2) {
                                                            throw zzfb.zzf();
                                                        }
                                                        if (i90 == 0) {
                                                            zzdrVar.add(zzec.zzb);
                                                        } else {
                                                            zzdrVar.add(zzec.zzk(bArr, zzh2, i90));
                                                            zzh2 += i90;
                                                        }
                                                    } else {
                                                        i13 = zzh2;
                                                        i34 = i47;
                                                        i33 = i35;
                                                        i14 = i36;
                                                        i32 = i37;
                                                        z4 = true;
                                                        if (i13 != i34) {
                                                        }
                                                    }
                                                }
                                                i13 = zzh2;
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            }
                                            i34 = i47;
                                            i33 = i35;
                                            i14 = i36;
                                            i32 = i37;
                                            z4 = true;
                                            i13 = i34;
                                            if (i13 != i34) {
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i35 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            i36 = i72;
                                            c = 2;
                                            i37 = i54;
                                            if (i52 == 2) {
                                                int zzf = Okio.zzf(bArr, i47, zzdrVar, zzdtVar2);
                                                zzq(i36);
                                                Class cls = zzgk.zzb;
                                                i13 = zzf;
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    Okio.zzj(bArr, i47, zzdrVar, zzdtVar2);
                                                    throw null;
                                                }
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i35 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            i36 = i72;
                                            i37 = i54;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar);
                                                zzh2 = Okio.zzh(bArr, i47, zzdtVar2);
                                                int i91 = zzdtVar2.zza + zzh2;
                                                if (zzh2 < i91) {
                                                    Okio.zzh(bArr, zzh2, zzdtVar2);
                                                    throw null;
                                                }
                                                if (zzh2 != i91) {
                                                    throw zzfb.zzf();
                                                }
                                                i13 = zzh2;
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar);
                                                    Okio.zzh(bArr, i47, zzdtVar2);
                                                    throw null;
                                                }
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            i35 = i2;
                                            zzdtVar2 = zzdtVar;
                                            unsafe = unsafe6;
                                            i36 = i72;
                                            i37 = i54;
                                            if (i52 == 2) {
                                                ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar);
                                                zzh2 = Okio.zzh(bArr, i47, zzdtVar2);
                                                int i92 = zzdtVar2.zza + zzh2;
                                                if (zzh2 < i92) {
                                                    Okio.zzk(bArr, zzh2, zzdtVar2);
                                                    throw null;
                                                }
                                                if (zzh2 != i92) {
                                                    throw zzfb.zzf();
                                                }
                                                i13 = zzh2;
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((zzez) zzdrVar);
                                                    Okio.zzk(bArr, i47, zzdtVar2);
                                                    throw null;
                                                }
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                        default:
                                            if (i52 == 3) {
                                                i36 = i72;
                                                zzgi zzr2 = zzr(i36);
                                                i37 = i54;
                                                int i93 = (i37 & (-8)) | 4;
                                                unsafe = unsafe6;
                                                zzdtVar2 = zzdtVar;
                                                zzh2 = Okio.zzc(zzr2, bArr, i47, i2, i93, zzdtVar);
                                                zzdrVar.add(zzdtVar2.zzc);
                                                int i94 = i2;
                                                while (zzh2 < i94) {
                                                    int zzh7 = Okio.zzh(bArr, zzh2, zzdtVar2);
                                                    if (i37 == zzdtVar2.zza) {
                                                        zzh2 = Okio.zzc(zzr2, bArr, zzh7, i2, i93, zzdtVar);
                                                        zzdrVar.add(zzdtVar2.zzc);
                                                        i94 = i94;
                                                        i93 = i93;
                                                    } else {
                                                        i35 = i94;
                                                        i13 = zzh2;
                                                        i34 = i47;
                                                        i33 = i35;
                                                        i14 = i36;
                                                        i32 = i37;
                                                        z4 = true;
                                                        if (i13 != i34) {
                                                        }
                                                    }
                                                }
                                                i35 = i94;
                                                i13 = zzh2;
                                                i34 = i47;
                                                i33 = i35;
                                                i14 = i36;
                                                i32 = i37;
                                                z4 = true;
                                                if (i13 != i34) {
                                                }
                                            } else {
                                                zzdtVar2 = zzdtVar;
                                                unsafe = unsafe6;
                                                i32 = i54;
                                                i33 = i2;
                                                i34 = i47;
                                                i14 = i72;
                                                z4 = true;
                                                i13 = i34;
                                                if (i13 != i34) {
                                                }
                                            }
                                            break;
                                    }
                                }
                            } else if (i52 == 2) {
                                zzdr zzdrVar10 = (zzdr) ((zzez) unsafe6.getObject(obj4, j));
                                boolean zzc = zzdrVar10.zzc();
                                zzez zzezVar = zzdrVar10;
                                if (!zzc) {
                                    int size2 = zzdrVar10.size();
                                    zzez zzd2 = zzdrVar10.zzd(size2 != 0 ? size2 + size2 : 10);
                                    unsafe6.putObject(obj4, j, zzd2);
                                    zzezVar = zzd2;
                                }
                                i41 = Okio.zze(zzr(i72), i54, bArr, i47, i2, zzezVar, zzdtVar);
                                i46 = i54;
                                i39 = i3;
                                unsafe3 = unsafe6;
                                i43 = i72;
                                i40 = 3;
                                i44 = i71;
                                i42 = i18;
                                i38 = i2;
                                zzdtVar4 = zzdtVar5;
                            } else {
                                i5 = i71;
                                i24 = i54;
                                obj3 = obj4;
                                i25 = i47;
                                i14 = i72;
                                i26 = 3;
                                unsafe = unsafe6;
                                zzdtVar2 = zzdtVar5;
                                i4 = i3;
                                i13 = i25;
                                obj2 = obj3;
                                i7 = i24;
                                i11 = i26;
                            }
                            i12 = i18;
                        }
                    }
                    if (i7 == i4 || i4 == 0) {
                        zzev zzevVar = (zzev) obj2;
                        zzhaVar = zzevVar.zzc;
                        if (zzhaVar == zzha.zza) {
                            zzhaVar = zzha.zzd();
                            zzevVar.zzc = zzhaVar;
                        }
                        i15 = Okio.zzg(i7, bArr, i13, i2, zzhaVar, zzdtVar);
                        i38 = i2;
                        zzdtVar4 = zzdtVar2;
                        i39 = i4;
                        obj4 = obj2;
                        i43 = i14;
                        i46 = i7;
                        i40 = i11;
                        i44 = i5;
                        unsafe3 = unsafe;
                        i42 = i12;
                        i41 = i15;
                    } else {
                        i41 = i13;
                        i6 = i45;
                    }
                } else {
                    i8 = 0;
                    i10 = zzm(i49, 0);
                }
                i9 = -1;
                if (i10 != i9) {
                }
                if (i7 == i4) {
                }
                zzev zzevVar2 = (zzev) obj2;
                zzhaVar = zzevVar2.zzc;
                if (zzhaVar == zzha.zza) {
                }
                i15 = Okio.zzg(i7, bArr, i13, i2, zzhaVar, zzdtVar);
                i38 = i2;
                zzdtVar4 = zzdtVar2;
                i39 = i4;
                obj4 = obj2;
                i43 = i14;
                i46 = i7;
                i40 = i11;
                i44 = i5;
                unsafe3 = unsafe;
                i42 = i12;
                i41 = i15;
            } else {
                iArr = iArr2;
                i4 = i39;
                obj2 = obj4;
                unsafe = unsafe3;
                i5 = i44;
                i6 = i45;
                i7 = i46;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final zzev zzd() {
        return ((zzev) this.zzg).zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl();
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int[] iArr = this.zzc;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int zzo = zzo(i);
                int i2 = 1048575 & zzo;
                int zzn = zzn(zzo);
                long j = i2;
                if (zzn != 9) {
                    if (zzn != 60 && zzn != 68) {
                        switch (zzn) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzk.zza(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzI(iArr[i], i, obj)) {
                        zzr(i).zze(zzb.getObject(obj, j));
                    }
                }
                if (zzE(i, obj)) {
                    zzr(i).zze(zzb.getObject(obj, j));
                }
            }
            this.zzl.getClass();
            zzhb.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzgk.zzd(this.zzl, obj, obj2);
                return;
            }
            int zzo = zzo(i);
            int i2 = iArr[i];
            long j = zzo & 1048575;
            switch (zzn(zzo)) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzl(obj, j, zzhj.zze.zza(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 1:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzm(obj, j, zzhj.zze.zzb(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 2:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzo(obj, j, zzhj.zzd(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 3:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzo(obj, j, zzhj.zzd(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 4:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzn(zzhj.zzc(j, obj2), j, obj);
                        zzz(i, obj);
                        break;
                    }
                case OffsetKt.Right /* 5 */:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzo(obj, j, zzhj.zzd(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case OffsetKt.End /* 6 */:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzn(zzhj.zzc(j, obj2), j, obj);
                        zzz(i, obj);
                        break;
                    }
                case 7:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzk(obj, j, zzhj.zze.zzf(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 8:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzp(j, obj, zzhj.zzf(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case OffsetKt.Start /* 9 */:
                    zzx(obj, i, obj2);
                    break;
                case OffsetKt.Left /* 10 */:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzp(j, obj, zzhj.zzf(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 11:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzn(zzhj.zzc(j, obj2), j, obj);
                        zzz(i, obj);
                        break;
                    }
                case 12:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzn(zzhj.zzc(j, obj2), j, obj);
                        zzz(i, obj);
                        break;
                    }
                case 13:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzn(zzhj.zzc(j, obj2), j, obj);
                        zzz(i, obj);
                        break;
                    }
                case 14:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzo(obj, j, zzhj.zzd(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case OffsetKt.Horizontal /* 15 */:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzn(zzhj.zzc(j, obj2), j, obj);
                        zzz(i, obj);
                        break;
                    }
                case 16:
                    if (!zzE(i, obj2)) {
                        break;
                    } else {
                        zzhj.zzo(obj, j, zzhj.zzd(j, obj2));
                        zzz(i, obj);
                        break;
                    }
                case 17:
                    zzx(obj, i, obj2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzk.zzb(j, obj, obj2);
                    break;
                case 50:
                    Class cls = zzgk.zzb;
                    zzhj.zzp(j, obj, zzfs.zza(zzhj.zzf(j, obj), zzhj.zzf(j, obj2)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!zzI(i2, i, obj2)) {
                        break;
                    } else {
                        zzhj.zzp(j, obj, zzhj.zzf(j, obj2));
                        zzhj.zzn(i2, iArr[i + 2] & 1048575, obj);
                        break;
                    }
                case 60:
                    zzy(obj, i, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzI(i2, i, obj2)) {
                        break;
                    } else {
                        zzhj.zzp(j, obj, zzhj.zzf(j, obj2));
                        zzhj.zzn(i2, iArr[i + 2] & 1048575, obj);
                        break;
                    }
                case 68:
                    zzy(obj, i, obj2);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzdt zzdtVar) {
        zzb(obj, bArr, i, i2, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(zzev zzevVar, Object obj) {
        boolean zzf;
        int[] iArr = this.zzc;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int zzo = zzo(i);
            long j = zzo & 1048575;
            switch (zzn(zzo)) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (zzD(zzevVar, obj, i)) {
                        zzhi zzhiVar = zzhj.zze;
                        if (Double.doubleToLongBits(zzhiVar.zza(j, zzevVar)) == Double.doubleToLongBits(zzhiVar.zza(j, obj))) {
                            continue;
                        }
                    }
                    return false;
                case 1:
                    if (zzD(zzevVar, obj, i)) {
                        zzhi zzhiVar2 = zzhj.zze;
                        if (Float.floatToIntBits(zzhiVar2.zzb(j, zzevVar)) == Float.floatToIntBits(zzhiVar2.zzb(j, obj))) {
                            continue;
                        }
                    }
                    return false;
                case 2:
                    if (zzD(zzevVar, obj, i) && zzhj.zzd(j, zzevVar) == zzhj.zzd(j, obj)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzD(zzevVar, obj, i) && zzhj.zzd(j, zzevVar) == zzhj.zzd(j, obj)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzD(zzevVar, obj, i) && zzhj.zzc(j, zzevVar) == zzhj.zzc(j, obj)) {
                        continue;
                    }
                    return false;
                case OffsetKt.Right /* 5 */:
                    if (zzD(zzevVar, obj, i) && zzhj.zzd(j, zzevVar) == zzhj.zzd(j, obj)) {
                        continue;
                    }
                    return false;
                case OffsetKt.End /* 6 */:
                    if (zzD(zzevVar, obj, i) && zzhj.zzc(j, zzevVar) == zzhj.zzc(j, obj)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzD(zzevVar, obj, i)) {
                        zzhi zzhiVar3 = zzhj.zze;
                        if (zzhiVar3.zzf(j, zzevVar) == zzhiVar3.zzf(j, obj)) {
                            continue;
                        }
                    }
                    return false;
                case 8:
                    if (zzD(zzevVar, obj, i) && zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj))) {
                        continue;
                    }
                    return false;
                case OffsetKt.Start /* 9 */:
                    if (zzD(zzevVar, obj, i) && zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj))) {
                        continue;
                    }
                    return false;
                case OffsetKt.Left /* 10 */:
                    if (zzD(zzevVar, obj, i) && zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzD(zzevVar, obj, i) && zzhj.zzc(j, zzevVar) == zzhj.zzc(j, obj)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzD(zzevVar, obj, i) && zzhj.zzc(j, zzevVar) == zzhj.zzc(j, obj)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzD(zzevVar, obj, i) && zzhj.zzc(j, zzevVar) == zzhj.zzc(j, obj)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzD(zzevVar, obj, i) && zzhj.zzd(j, zzevVar) == zzhj.zzd(j, obj)) {
                        continue;
                    }
                    return false;
                case OffsetKt.Horizontal /* 15 */:
                    if (zzD(zzevVar, obj, i) && zzhj.zzc(j, zzevVar) == zzhj.zzc(j, obj)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzD(zzevVar, obj, i) && zzhj.zzd(j, zzevVar) == zzhj.zzd(j, obj)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzD(zzevVar, obj, i) && zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzf = zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj));
                    break;
                case 50:
                    zzf = zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i + 2] & 1048575;
                    if (zzhj.zzc(j2, zzevVar) == zzhj.zzc(j2, obj) && zzgk.zzf(zzhj.zzf(j, zzevVar), zzhj.zzf(j, obj))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzf) {
                return false;
            }
        }
        this.zzl.getClass();
        return zzevVar.zzc.equals(((zzev) obj).zzc);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i = 0;
        int i2 = 0;
        int i3 = 1048575;
        while (true) {
            boolean z = true;
            if (i >= this.zzi) {
                return true;
            }
            int i4 = this.zzh[i];
            int[] iArr = this.zzc;
            int i5 = iArr[i4];
            int zzo = zzo(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i3) {
                if (i7 != 1048575) {
                    i2 = zzb.getInt(obj, i7);
                }
                i3 = i7;
            }
            if ((268435456 & zzo) != 0) {
                if (!(i3 == 1048575 ? zzE(i4, obj) : (i2 & i8) != 0)) {
                    return false;
                }
            }
            int zzn = zzn(zzo);
            if (zzn == 9 || zzn == 17) {
                if (i3 == 1048575) {
                    z = zzE(i4, obj);
                } else if ((i8 & i2) == 0) {
                    z = false;
                }
                if (z && !zzr(i4).zzi(zzhj.zzf(zzo & 1048575, obj))) {
                    return false;
                }
            } else {
                if (zzn != 27) {
                    if (zzn == 60 || zzn == 68) {
                        if (zzI(i5, i4, obj) && !zzr(i4).zzi(zzhj.zzf(zzo & 1048575, obj))) {
                            return false;
                        }
                    } else if (zzn != 49) {
                        if (zzn == 50 && !((zzfr) zzhj.zzf(zzo & 1048575, obj)).isEmpty()) {
                            int i9 = i4 / 3;
                            ErrorCode$EnumUnboxingLocalUtility.m(this.zzd[i9 + i9]);
                            throw null;
                        }
                    }
                }
                List list = (List) zzhj.zzf(zzo & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgi zzr = zzr(i4);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!zzr.zzi(list.get(i10))) {
                            return false;
                        }
                    }
                }
            }
            i++;
        }
    }

    public final int zzm(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int zzo(int i) {
        return this.zzc[i + 1];
    }

    public final void zzq(int i) {
        int i2 = i / 3;
        if (this.zzd[i2 + i2 + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final zzgi zzr(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.zzd;
        zzgi zzgiVar = (zzgi) objArr[i3];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzb2 = zzgf.zza.zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzb2;
        return zzb2;
    }

    public final Object zzt(int i, Object obj) {
        zzgi zzr = zzr(i);
        int zzo = zzo(i) & 1048575;
        if (!zzE(i, obj)) {
            return zzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo);
        if (zzH(object)) {
            return object;
        }
        zzev zzd = zzr.zzd();
        if (object != null) {
            zzr.zzf(zzd, object);
        }
        return zzd;
    }

    public final Object zzu(int i, int i2, Object obj) {
        zzgi zzr = zzr(i2);
        if (!zzI(i, i2, obj)) {
            return zzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i2) & 1048575);
        if (zzH(object)) {
            return object;
        }
        zzev zzd = zzr.zzd();
        if (object != null) {
            zzr.zzf(zzd, object);
        }
        return zzd;
    }

    public final void zzx(Object obj, int i, Object obj2) {
        if (zzE(i, obj2)) {
            int zzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzr = zzr(i);
            if (!zzE(i, obj)) {
                if (zzH(object)) {
                    zzev zzd = zzr.zzd();
                    zzr.zzf(zzd, object);
                    unsafe.putObject(obj, j, zzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzz(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                zzev zzd2 = zzr.zzd();
                zzr.zzf(zzd2, object2);
                unsafe.putObject(obj, j, zzd2);
                object2 = zzd2;
            }
            zzr.zzf(object2, object);
        }
    }

    public final void zzy(Object obj, int i, Object obj2) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzI(i2, i, obj2)) {
            int zzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzr = zzr(i);
            if (!zzI(i2, i, obj)) {
                if (zzH(object)) {
                    zzev zzd = zzr.zzd();
                    zzr.zzf(zzd, object);
                    unsafe.putObject(obj, j, zzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzhj.zzn(i2, iArr[i + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                zzev zzd2 = zzr.zzd();
                zzr.zzf(zzd2, object2);
                unsafe.putObject(obj, j, zzd2);
                object2 = zzd2;
            }
            zzr.zzf(object2, object);
        }
    }

    public final void zzz(int i, Object obj) {
        int i2 = this.zzc[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        zzhj.zzn((1 << (i2 >>> 20)) | zzhj.zzc(j, obj), j, obj);
    }
}
