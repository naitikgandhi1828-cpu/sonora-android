package com.google.common.collect;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.size.Dimension;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates$AndPredicate;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.CompactHashMap;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public abstract class Maps {
    public final /* synthetic */ int $r8$classId;

    /* renamed from: com.google.common.collect.Maps$2, reason: invalid class name */
    public final class AnonymousClass2 extends TransformedIterator {
        @Override // com.google.common.collect.TransformedIterator
        public final Object transform(Object obj) {
            return ((Map.Entry) obj).getValue();
        }
    }

    public final class Values extends AbstractCollection {
        public final /* synthetic */ int $r8$classId;
        public final Object map;

        public /* synthetic */ Values(int i, Serializable serializable) {
            this.$r8$classId = i;
            this.map = serializable;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ((AbstractMapBasedMultimap.AsMap) this.map).clear();
                    break;
                case 1:
                    ((AbstractMapBasedMultimap) this.map).clear();
                    break;
                default:
                    ((CompactHashMap) this.map).clear();
                    break;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return ((AbstractMapBasedMultimap.AsMap) this.map).containsValue(obj);
                case 1:
                    Iterator it = ((AbstractMapBasedMultimap) this.map).asMap().values().iterator();
                    while (it.hasNext()) {
                        if (((Collection) it.next()).contains(obj)) {
                            return true;
                        }
                    }
                    return false;
                default:
                    return super.contains(obj);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return ((AbstractMapBasedMultimap.AsMap) this.map).isEmpty();
                default:
                    return super.isEmpty();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return new AnonymousClass2(((AbstractMapBasedMultimap.AsMap) this.map).entrySet().iterator());
                case 1:
                    final AbstractMapBasedMultimap abstractMapBasedMultimap = (AbstractMapBasedMultimap) this.map;
                    return new Iterator() { // from class: com.google.common.collect.AbstractMapBasedMultimap.1
                        public final Iterator keyIterator;
                        public Object key = null;
                        public Collection collection = null;
                        public Iterator valueIterator = Iterators$EmptyModifiableIterator.INSTANCE;

                        public AnonymousClass1() {
                            this.keyIterator = AbstractMapBasedMultimap.this.map.entrySet().iterator();
                        }

                        @Override // java.util.Iterator
                        public final boolean hasNext() {
                            return this.keyIterator.hasNext() || this.valueIterator.hasNext();
                        }

                        @Override // java.util.Iterator
                        public final Object next() {
                            if (!this.valueIterator.hasNext()) {
                                Map.Entry entry = (Map.Entry) this.keyIterator.next();
                                this.key = entry.getKey();
                                Collection collection = (Collection) entry.getValue();
                                this.collection = collection;
                                this.valueIterator = collection.iterator();
                            }
                            return this.valueIterator.next();
                        }

                        @Override // java.util.Iterator
                        public final void remove() {
                            this.valueIterator.remove();
                            Collection collection = this.collection;
                            Objects.requireNonNull(collection);
                            if (collection.isEmpty()) {
                                this.keyIterator.remove();
                            }
                            AbstractMapBasedMultimap abstractMapBasedMultimap2 = AbstractMapBasedMultimap.this;
                            abstractMapBasedMultimap2.totalSize--;
                        }
                    };
                default:
                    CompactHashMap compactHashMap = (CompactHashMap) this.map;
                    Map delegateOrNull = compactHashMap.delegateOrNull();
                    return delegateOrNull != null ? delegateOrNull.values().iterator() : new CompactHashMap.AnonymousClass1(compactHashMap, 2);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    try {
                        return super.remove(obj);
                    } catch (UnsupportedOperationException unused) {
                        AbstractMapBasedMultimap.AsMap asMap = (AbstractMapBasedMultimap.AsMap) this.map;
                        for (Map.Entry entry : asMap.entrySet()) {
                            if (Dimension.equal(obj, entry.getValue())) {
                                asMap.remove(entry.getKey());
                                return true;
                            }
                        }
                        return false;
                    }
                default:
                    return super.remove(obj);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    try {
                        collection.getClass();
                        return super.removeAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet();
                        AbstractMapBasedMultimap.AsMap asMap = (AbstractMapBasedMultimap.AsMap) this.map;
                        for (Map.Entry entry : asMap.entrySet()) {
                            if (collection.contains(entry.getValue())) {
                                hashSet.add(entry.getKey());
                            }
                        }
                        return asMap.keySet().removeAll(hashSet);
                    }
                default:
                    return super.removeAll(collection);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    try {
                        collection.getClass();
                        return super.retainAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet();
                        AbstractMapBasedMultimap.AsMap asMap = (AbstractMapBasedMultimap.AsMap) this.map;
                        for (Map.Entry entry : asMap.entrySet()) {
                            if (collection.contains(entry.getValue())) {
                                hashSet.add(entry.getKey());
                            }
                        }
                        return asMap.keySet().retainAll(hashSet);
                    }
                default:
                    return super.retainAll(collection);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return ((AbstractMapBasedMultimap.AsMap) this.map).submap.size();
                case 1:
                    return ((AbstractMapBasedMultimap) this.map).totalSize;
                default:
                    return ((CompactHashMap) this.map).size();
            }
        }

        public Values(AbstractMapBasedMultimap.AsMap asMap) {
            this.$r8$classId = 0;
            this.map = asMap;
        }
    }

    public /* synthetic */ Maps(int i) {
        this.$r8$classId = i;
    }

    public static void checkElementsNotNull(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(Scale$$ExternalSyntheticOutline0.m("at index ", i2));
            }
        }
    }

    public static void checkNonnegative(String str, int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static Object createTable(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("must be power of 2 between 2^1 and 2^30: ", i));
        }
        return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
    }

    public static boolean equalsImpl(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static Sets$FilteredSet filter(Set set, Predicate predicate) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof Sets$FilteredSet)) {
                set.getClass();
                return new Sets$FilteredSet(set, predicate);
            }
            Sets$FilteredSet sets$FilteredSet = (Sets$FilteredSet) set;
            Predicate predicate2 = sets$FilteredSet.predicate;
            predicate2.getClass();
            return new Sets$FilteredSet(sets$FilteredSet.unfiltered, new Predicates$AndPredicate(Arrays.asList(predicate2, predicate)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof Sets$FilteredSet)) {
            set2.getClass();
            return new Sets$FilteredSortedSet(set2, predicate);
        }
        Sets$FilteredSet sets$FilteredSet2 = (Sets$FilteredSet) set2;
        Predicate predicate3 = sets$FilteredSet2.predicate;
        predicate3.getClass();
        return new Sets$FilteredSortedSet((SortedSet) sets$FilteredSet2.unfiltered, new Predicates$AndPredicate(Arrays.asList(predicate3, predicate)));
    }

    public static Object getLast(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static int hashCodeImpl(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static Sets$2 intersection(ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        Bitmaps.checkNotNull(immutableSet, "set1");
        Bitmaps.checkNotNull(immutableSet2, "set2");
        return new Sets$2(immutableSet, immutableSet2);
    }

    public static int maskCombine(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static ArrayList newArrayList(Iterator it) {
        ArrayList arrayList = new ArrayList();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static int newCapacity(int i) {
        return (i + 1) * (i < 32 ? 4 : 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r9 = r6 & r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r5 != (-1)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        tableSet(r1, r9, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        r13[r5] = maskCombine(r13[r5], r9, r11);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int remove(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int smearedHash = smearedHash(obj);
        int i2 = smearedHash & i;
        int tableGet = tableGet(i2, obj3);
        if (tableGet == 0) {
            return -1;
        }
        int i3 = ~i;
        int i4 = smearedHash & i3;
        int i5 = -1;
        while (true) {
            int i6 = tableGet - 1;
            int i7 = iArr[i6];
            if ((i7 & i3) != i4 || !Dimension.equal(obj, objArr[i6]) || (objArr2 != null && !Dimension.equal(obj2, objArr2[i6]))) {
                int i8 = i7 & i;
                if (i8 == 0) {
                    return -1;
                }
                i5 = i6;
                tableGet = i8;
            }
        }
    }

    public static boolean removeAllImpl(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).elementSet();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= set.remove(it.next());
            }
            return z;
        }
        Iterator it2 = set.iterator();
        collection.getClass();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public static void slowRemoveIfForRemainingElements(List list, Predicate predicate, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static int smear(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static int smearedHash(Object obj) {
        return smear(obj == null ? 0 : obj.hashCode());
    }

    public static int tableGet(int i, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & 255 : obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    public static void tableSet(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static int tableSize(int i) {
        int max = Math.max(i + 1, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max > ((int) (1.0d * highestOneBit))) {
            int i2 = highestOneBit << 1;
            if (i2 <= 0) {
                i2 = 1073741824;
            }
            highestOneBit = i2;
        }
        return Math.max(4, highestOneBit);
    }

    public static AbstractList transform(Function function, List list) {
        return list instanceof RandomAccess ? new Lists$TransformingRandomAccessList(function, list) : new Lists$TransformingSequentialList(function, list);
    }

    public ConnectionPool arrayListValues() {
        checkNonnegative("expectedValuesPerKey", 2);
        return new ConnectionPool(7, this);
    }

    public abstract Map createMap();

    public abstract Object delegate();

    public String toString() {
        switch (this.$r8$classId) {
            case 3:
                return delegate().toString();
            default:
                return super.toString();
        }
    }

    public static boolean equalsImpl(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }
}
