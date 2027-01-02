package com.google.android.gms.internal.auth;

import androidx.collection.ArrayMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class zzdd {
    public static final ArrayMap zza = new ArrayMap(0);

    public static synchronized void zzc() {
        synchronized (zzdd.class) {
            ArrayMap arrayMap = zza;
            Iterator it = ((ArrayMap.ValueCollection) arrayMap.values()).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
            arrayMap.clear();
        }
    }
}
