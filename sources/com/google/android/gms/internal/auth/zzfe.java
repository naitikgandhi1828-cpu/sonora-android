package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zzfe extends zzdr implements RandomAccess, zzff {
    public final List zzc;

    static {
        new zzfe();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfe(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.zzc = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        zza();
        this.zzc.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        zza();
        if (collection instanceof zzff) {
            collection = ((zzff) collection).zzg();
        }
        boolean addAll = this.zzc.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        String str;
        zza();
        Object remove = this.zzc.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof zzec) {
            zzec zzecVar = (zzec) remove;
            Charset charset = zzfa.zzb;
            if (zzecVar.zzd() != 0) {
                return new String(zzecVar.zza, 0, zzecVar.zzd(), charset);
            }
            str = "";
        } else {
            str = new String((byte[]) remove, zzfa.zzb);
        }
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        zza();
        Object obj2 = this.zzc.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof zzec)) {
            return new String((byte[]) obj2, zzfa.zzb);
        }
        zzec zzecVar = (zzec) obj2;
        Charset charset = zzfa.zzb;
        if (zzecVar.zzd() == 0) {
            return "";
        }
        return new String(zzecVar.zza, 0, zzecVar.zzd(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.auth.zzez
    public final zzez zzd(int i) {
        List list = this.zzc;
        if (i < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new zzfe(arrayList);
    }

    @Override // com.google.android.gms.internal.auth.zzff
    public final zzff zze() {
        return this.zza ? new zzhe(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.zzc;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof zzec)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, zzfa.zzb);
            zzdl zzdlVar = zzhn.zzb;
            int length = bArr.length;
            zzhn.zzb.getClass();
            if (zzdl.zzb(bArr, 0, length)) {
                list.set(i, str2);
            }
            return str2;
        }
        zzec zzecVar = (zzec) obj;
        Charset charset = zzfa.zzb;
        if (zzecVar.zzd() == 0) {
            str = "";
        } else {
            str = new String(zzecVar.zza, 0, zzecVar.zzd(), charset);
        }
        int zzd = zzecVar.zzd();
        zzhn.zzb.getClass();
        if (zzdl.zzb(zzecVar.zza, 0, zzd)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // com.google.android.gms.internal.auth.zzff
    public final List zzg() {
        return Collections.unmodifiableList(this.zzc);
    }

    public zzfe(ArrayList arrayList) {
        super(true);
        this.zzc = arrayList;
    }

    public zzfe() {
        super(false);
        this.zzc = Collections.emptyList();
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.zzc.size(), collection);
    }
}
