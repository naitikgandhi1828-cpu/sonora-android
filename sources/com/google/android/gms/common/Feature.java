package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import coil.memory.RealStrongMemoryCache;
import coil.size.Dimension;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new zzb(13);
    public final String zza;
    public final int zzb;
    public final long zzc;

    public Feature(int i, long j, String str) {
        this.zza = str;
        this.zzb = i;
        this.zzc = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            String str = this.zza;
            if (((str != null && str.equals(feature.zza)) || (str == null && feature.zza == null)) && getVersion() == feature.getVersion()) {
                return true;
            }
        }
        return false;
    }

    public final long getVersion() {
        long j = this.zzc;
        return j == -1 ? this.zzb : j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, Long.valueOf(getVersion())});
    }

    public final String toString() {
        RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(this);
        realStrongMemoryCache.add(this.zza, "name");
        realStrongMemoryCache.add(Long.valueOf(getVersion()), "version");
        return realStrongMemoryCache.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        Dimension.writeString(parcel, 1, this.zza);
        Dimension.zzc(parcel, 2, 4);
        parcel.writeInt(this.zzb);
        long version = getVersion();
        Dimension.zzc(parcel, 3, 8);
        parcel.writeLong(version);
        Dimension.zzb(parcel, zza);
    }

    public Feature(long j, String str) {
        this.zza = str;
        this.zzc = j;
        this.zzb = -1;
    }
}
