package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList$SubList;
import androidx.compose.runtime.snapshots.SnapshotStateList$retainAll$1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public abstract class AbstractPersistentList extends AbstractList implements List, Collection, KMappedMarker {
    @Override // java.util.List
    public abstract AbstractPersistentList add(int i, Object obj);

    @Override // java.util.Collection, java.util.List
    public abstract AbstractPersistentList add(Object obj);

    @Override // java.util.Collection, java.util.List
    public AbstractPersistentList addAll(Collection collection) {
        PersistentVectorBuilder builder = builder();
        builder.addAll(collection);
        return builder.build();
    }

    public abstract PersistentVectorBuilder builder();

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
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

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract AbstractPersistentList removeAll(SnapshotStateList$retainAll$1 snapshotStateList$retainAll$1);

    public abstract AbstractPersistentList removeAt(int i);

    @Override // kotlin.collections.AbstractList, java.util.List
    public abstract AbstractPersistentList set(int i, Object obj);

    @Override // kotlin.collections.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        return new ImmutableList$SubList(this, i, i2);
    }
}
