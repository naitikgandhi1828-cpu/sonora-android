package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfh extends zzfl {
    public static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    @Override // com.google.android.gms.internal.auth.zzfl
    public final void zza(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) zzhj.zzf(j, obj);
        if (list instanceof zzff) {
            unmodifiableList = ((zzff) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            } else {
                unmodifiableList = Collections.unmodifiableList(list);
            }
        }
        zzhj.zzp(j, obj, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzfl
    public final void zzb(long j, Object obj, Object obj2) {
        zzfe zzfeVar;
        List list = (List) zzhj.zzf(j, obj2);
        int size = list.size();
        List list2 = (List) zzhj.zzf(j, obj);
        if (list2.isEmpty()) {
            list2 = list2 instanceof zzff ? new zzfe(size) : new ArrayList(size);
            zzhj.zzp(j, obj, list2);
        } else {
            if (zza.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                zzhj.zzp(j, obj, arrayList);
                zzfeVar = arrayList;
            } else if (list2 instanceof zzhe) {
                zzfe zzfeVar2 = new zzfe(list2.size() + size);
                zzfeVar2.addAll(zzfeVar2.zzc.size(), (zzhe) list2);
                zzhj.zzp(j, obj, zzfeVar2);
                zzfeVar = zzfeVar2;
            }
            list2 = zzfeVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        zzhj.zzp(j, obj, list);
    }
}
