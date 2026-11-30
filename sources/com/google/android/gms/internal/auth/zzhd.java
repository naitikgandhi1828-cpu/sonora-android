package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzhd implements Iterator {
    public final Iterator zza;

    public zzhd(zzhe zzheVar) {
        this.zza = zzheVar.zza.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
