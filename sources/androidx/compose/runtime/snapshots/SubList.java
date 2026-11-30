package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import coil.util.Collections;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.ReversedList$listIterator$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.ranges.IntProgressionIterator;

/* loaded from: classes.dex */
public final class SubList implements List, KMutableList {
    public final int offset;
    public final SnapshotStateList parentList;
    public int size;
    public int structure;

    public SubList(SnapshotStateList snapshotStateList, int i, int i2) {
        this.parentList = snapshotStateList;
        this.offset = i;
        this.structure = snapshotStateList.getStructure$runtime_release();
        this.size = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        validateModification$1();
        int i = this.offset + this.size;
        SnapshotStateList snapshotStateList = this.parentList;
        snapshotStateList.add(i, obj);
        this.size++;
        this.structure = snapshotStateList.getStructure$runtime_release();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.size, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        AbstractPersistentList abstractPersistentList;
        Snapshot currentSnapshot;
        boolean z;
        if (this.size > 0) {
            validateModification$1();
            SnapshotStateList snapshotStateList = this.parentList;
            int i2 = this.offset;
            int i3 = this.size + i2;
            snapshotStateList.getClass();
            do {
                Object obj = SnapshotIdSetKt.sync;
                synchronized (obj) {
                    SnapshotStateList.StateListStateRecord stateListStateRecord = snapshotStateList.firstStateRecord;
                    Intrinsics.checkNotNull(stateListStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    SnapshotStateList.StateListStateRecord stateListStateRecord2 = (SnapshotStateList.StateListStateRecord) SnapshotKt.current(stateListStateRecord);
                    i = stateListStateRecord2.modification;
                    abstractPersistentList = stateListStateRecord2.list;
                }
                Intrinsics.checkNotNull(abstractPersistentList);
                PersistentVectorBuilder builder = abstractPersistentList.builder();
                builder.subList(i2, i3).clear();
                AbstractPersistentList build = builder.build();
                if (Intrinsics.areEqual(build, abstractPersistentList)) {
                    break;
                }
                SnapshotStateList.StateListStateRecord stateListStateRecord3 = snapshotStateList.firstStateRecord;
                Intrinsics.checkNotNull(stateListStateRecord3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (SnapshotKt.lock) {
                    currentSnapshot = SnapshotKt.currentSnapshot();
                    SnapshotStateList.StateListStateRecord stateListStateRecord4 = (SnapshotStateList.StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord3, snapshotStateList, currentSnapshot);
                    synchronized (obj) {
                        int i4 = stateListStateRecord4.modification;
                        if (i4 == i) {
                            stateListStateRecord4.list = build;
                            stateListStateRecord4.modification = i4 + 1;
                            z = true;
                            stateListStateRecord4.structuralChange++;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.notifyWrite(currentSnapshot, snapshotStateList);
            } while (!z);
            this.size = 0;
            this.structure = this.parentList.getStructure$runtime_release();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        validateModification$1();
        SnapshotIdSetKt.access$validateRange(i, this.size);
        return this.parentList.get(this.offset + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        validateModification$1();
        int i = this.size;
        int i2 = this.offset;
        Iterator it = Collections.until(i2, i + i2).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntProgressionIterator) it).nextInt();
            if (Intrinsics.areEqual(obj, this.parentList.get(nextInt))) {
                return nextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        validateModification$1();
        int i = this.size;
        int i2 = this.offset;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (Intrinsics.areEqual(obj, this.parentList.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        AbstractPersistentList abstractPersistentList;
        Snapshot currentSnapshot;
        boolean z;
        validateModification$1();
        SnapshotStateList snapshotStateList = this.parentList;
        int i2 = this.offset;
        int i3 = this.size + i2;
        int size = snapshotStateList.size();
        do {
            Object obj = SnapshotIdSetKt.sync;
            synchronized (obj) {
                SnapshotStateList.StateListStateRecord stateListStateRecord = snapshotStateList.firstStateRecord;
                Intrinsics.checkNotNull(stateListStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                SnapshotStateList.StateListStateRecord stateListStateRecord2 = (SnapshotStateList.StateListStateRecord) SnapshotKt.current(stateListStateRecord);
                i = stateListStateRecord2.modification;
                abstractPersistentList = stateListStateRecord2.list;
            }
            Intrinsics.checkNotNull(abstractPersistentList);
            PersistentVectorBuilder builder = abstractPersistentList.builder();
            builder.subList(i2, i3).retainAll(collection);
            AbstractPersistentList build = builder.build();
            if (Intrinsics.areEqual(build, abstractPersistentList)) {
                break;
            }
            SnapshotStateList.StateListStateRecord stateListStateRecord3 = snapshotStateList.firstStateRecord;
            Intrinsics.checkNotNull(stateListStateRecord3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.lock) {
                currentSnapshot = SnapshotKt.currentSnapshot();
                SnapshotStateList.StateListStateRecord stateListStateRecord4 = (SnapshotStateList.StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord3, snapshotStateList, currentSnapshot);
                synchronized (obj) {
                    int i4 = stateListStateRecord4.modification;
                    if (i4 == i) {
                        stateListStateRecord4.list = build;
                        stateListStateRecord4.modification = i4 + 1;
                        stateListStateRecord4.structuralChange++;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(currentSnapshot, snapshotStateList);
        } while (!z);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.structure = this.parentList.getStructure$runtime_release();
            this.size -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        SnapshotIdSetKt.access$validateRange(i, this.size);
        validateModification$1();
        int i2 = i + this.offset;
        SnapshotStateList snapshotStateList = this.parentList;
        Object obj2 = snapshotStateList.set(i2, obj);
        this.structure = snapshotStateList.getStructure$runtime_release();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.size;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= this.size)) {
            AnchoredGroupPath.throwIllegalArgumentException("fromIndex or toIndex are out of bounds");
            throw null;
        }
        validateModification$1();
        int i3 = this.offset;
        return new SubList(this.parentList, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return Intrinsics.Kotlin.toArray(this);
    }

    public final void validateModification$1() {
        if (this.parentList.getStructure$runtime_release() != this.structure) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        validateModification$1();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i - 1;
        return new ReversedList$listIterator$1(ref$IntRef, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return Intrinsics.Kotlin.toArray(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        validateModification$1();
        int i2 = i + this.offset;
        SnapshotStateList snapshotStateList = this.parentList;
        boolean addAll = snapshotStateList.addAll(i2, collection);
        if (addAll) {
            this.size = collection.size() + this.size;
            this.structure = snapshotStateList.getStructure$runtime_release();
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        validateModification$1();
        int i2 = this.offset + i;
        SnapshotStateList snapshotStateList = this.parentList;
        Object remove = snapshotStateList.remove(i2);
        this.size--;
        this.structure = snapshotStateList.getStructure$runtime_release();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        validateModification$1();
        int i2 = this.offset + i;
        SnapshotStateList snapshotStateList = this.parentList;
        snapshotStateList.add(i2, obj);
        this.size++;
        this.structure = snapshotStateList.getStructure$runtime_release();
    }
}
