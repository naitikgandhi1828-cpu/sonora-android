package com.google.android.gms.internal.auth;

import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class zzes implements zzfv {
    public static final zzes zza = new zzes(0);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ zzes(int i) {
        this.$r8$classId = i;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public final zzgh zzb(Class cls) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (!zzev.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (zzgh) zzev.zzb(cls.asSubclass(zzev.class)).zzn(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public final boolean zzc(Class cls) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return zzev.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
