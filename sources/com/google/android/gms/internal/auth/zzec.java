package com.google.android.gms.internal.auth;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.ImageLoaders;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class zzec implements Iterable, Serializable {
    public static final zzec zzb = new zzec(zzfa.zzd);
    public final byte[] zza;
    public int zzc = 0;

    static {
        int i = zzds.$r8$clinit;
    }

    public zzec(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    public static int zzi(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m(i, "Beginning index: ", " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m(i, i2, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m(i2, i3, "End index: ", " >= "));
    }

    public static zzec zzk(byte[] bArr, int i, int i2) {
        zzi(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzec(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzec) || zzd() != ((zzec) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzec)) {
            return obj.equals(this);
        }
        zzec zzecVar = (zzec) obj;
        int i = this.zzc;
        int i2 = zzecVar.zzc;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int zzd = zzd();
        if (zzd > zzecVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + zzd + zzd());
        }
        if (zzd > zzecVar.zzd()) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(zzd, zzecVar.zzd(), "Ran off end of other: 0, ", ", "));
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < zzd) {
            if (this.zza[i3] != zzecVar.zza[i4]) {
                return false;
            }
            i3++;
            i4++;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.zzc;
        if (i != 0) {
            return i;
        }
        int zzd = zzd();
        int i2 = zzd;
        for (int i3 = 0; i3 < zzd; i3++) {
            i2 = (i2 * 31) + this.zza[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.zzc = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzdw(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int zzd = zzd();
        if (zzd() <= 50) {
            concat = ImageLoaders.zza(this);
        } else {
            int zzi = zzi(0, 47, zzd());
            concat = ImageLoaders.zza(zzi == 0 ? zzb : new zzdz(zzi, this.zza)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(zzd);
        sb.append(" contents=\"");
        return Scale$$ExternalSyntheticOutline0.m(sb, concat, "\">");
    }

    public byte zza(int i) {
        return this.zza[i];
    }

    public byte zzb(int i) {
        return this.zza[i];
    }

    public int zzd() {
        return this.zza.length;
    }
}
