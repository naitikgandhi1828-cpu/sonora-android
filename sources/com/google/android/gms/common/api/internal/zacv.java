package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.zzah;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class zacv {
    public Object zaa;
    public Serializable zaa$1;
    public boolean zab;
    public int zac;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.common.Feature[], java.io.Serializable] */
    public zacv build() {
        zzah.checkArgument("execute parameter required", ((RemoteCall) this.zaa) != null);
        ?? r1 = (Feature[]) this.zaa$1;
        boolean z = this.zab;
        int i = this.zac;
        zacv zacvVar = new zacv();
        zacvVar.zaa = this;
        zacvVar.zaa$1 = r1;
        boolean z2 = false;
        if (r1 != 0 && z) {
            z2 = true;
        }
        zacvVar.zab = z2;
        zacvVar.zac = i;
        return zacvVar;
    }
}
