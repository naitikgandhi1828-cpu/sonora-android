package com.sonora.player.audio;

import coil.memory.RealStrongMemoryCache;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EQRouteBook {
    public final /* synthetic */ int $r8$classId = 1;
    public String currentKey;
    public Object persist;
    public Object snapshots;

    public /* synthetic */ EQRouteBook() {
    }

    public void store(EQRouteSnapshot eQRouteSnapshot, String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.snapshots;
        if (Intrinsics.areEqual(linkedHashMap.get(str), eQRouteSnapshot)) {
            return;
        }
        linkedHashMap.put(str, eQRouteSnapshot);
        ((EQRouteMemory$$ExternalSyntheticLambda0) this.persist).invoke(MapsKt__MapsKt.toMap(linkedHashMap));
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append(this.currentKey);
                sb.append('{');
                RealStrongMemoryCache realStrongMemoryCache = (RealStrongMemoryCache) ((RealStrongMemoryCache) this.persist).cache;
                String str = "";
                while (realStrongMemoryCache != null) {
                    Object obj = realStrongMemoryCache.weakMemoryCache;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    realStrongMemoryCache = (RealStrongMemoryCache) realStrongMemoryCache.cache;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public EQRouteBook(Map initial, EQRouteMemory$$ExternalSyntheticLambda0 eQRouteMemory$$ExternalSyntheticLambda0) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.persist = eQRouteMemory$$ExternalSyntheticLambda0;
        this.snapshots = MapsKt__MapsKt.toMutableMap(initial);
        this.currentKey = "";
    }

    public EQRouteBook(String str) {
        RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(23, (char) 0);
        this.persist = realStrongMemoryCache;
        this.snapshots = realStrongMemoryCache;
        this.currentKey = str;
    }
}
