package com.google.android.gms.auth.api;

import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.api.Api$ApiOptions;
import com.google.android.gms.common.internal.zzah;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zbd implements Api$ApiOptions {
    public static final zbd zba;
    public final boolean zbc;
    public final String zbd;

    static {
        RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(16, (char) 0);
        realStrongMemoryCache.weakMemoryCache = Boolean.FALSE;
        zba = new zbd(realStrongMemoryCache);
    }

    public zbd(RealStrongMemoryCache realStrongMemoryCache) {
        this.zbc = ((Boolean) realStrongMemoryCache.weakMemoryCache).booleanValue();
        this.zbd = (String) realStrongMemoryCache.cache;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zbd)) {
            return false;
        }
        zbd zbdVar = (zbd) obj;
        zbdVar.getClass();
        return zzah.equal(null, null) && this.zbc == zbdVar.zbc && zzah.equal(this.zbd, zbdVar.zbd);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.zbc), this.zbd});
    }
}
