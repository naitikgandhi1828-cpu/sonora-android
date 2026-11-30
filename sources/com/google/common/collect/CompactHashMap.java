package com.google.common.collect;

import androidx.collection.ArrayMap;
import coil.size.Dimension;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class CompactHashMap extends AbstractMap implements Serializable {
    public static final Object NOT_FOUND = new Object();
    public transient int[] entries;
    public transient ArrayMap.EntrySet entrySetView;
    public transient ArrayMap.EntrySet keySetView;
    public transient Object[] keys;
    public transient int metadata;
    public transient int size;
    public transient Object table;
    public transient Object[] values;
    public transient Maps.Values valuesView;

    /* renamed from: com.google.common.collect.CompactHashMap$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator {
        public final /* synthetic */ int $r8$classId;
        public int currentIndex;
        public int expectedMetadata;
        public int indexToRemove;
        public final /* synthetic */ CompactHashMap this$0;
        public final /* synthetic */ CompactHashMap this$0$1;

        public AnonymousClass1(CompactHashMap compactHashMap, int i) {
            this.$r8$classId = i;
            this.this$0 = compactHashMap;
            this.this$0$1 = compactHashMap;
            this.expectedMetadata = compactHashMap.metadata;
            this.currentIndex = compactHashMap.isEmpty() ? -1 : 0;
            this.indexToRemove = -1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.currentIndex >= 0;
        }

        @Override // java.util.Iterator
        public final Object next() {
            Object obj;
            CompactHashMap compactHashMap = this.this$0$1;
            if (compactHashMap.metadata != this.expectedMetadata) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.currentIndex;
            this.indexToRemove = i;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    obj = this.this$0.requireKeys()[i];
                    break;
                case 1:
                    obj = this.this$0.new MapEntry(i);
                    break;
                default:
                    obj = this.this$0.requireValues()[i];
                    break;
            }
            int i2 = this.currentIndex + 1;
            if (i2 >= compactHashMap.size) {
                i2 = -1;
            }
            this.currentIndex = i2;
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CompactHashMap compactHashMap = this.this$0$1;
            if (compactHashMap.metadata != this.expectedMetadata) {
                throw new ConcurrentModificationException();
            }
            Bitmaps.checkState("no calls to next() since the last call to remove()", this.indexToRemove >= 0);
            this.expectedMetadata += 32;
            compactHashMap.remove(compactHashMap.requireKeys()[this.indexToRemove]);
            this.currentIndex--;
            this.indexToRemove = -1;
        }
    }

    public final class MapEntry extends AbstractMapEntry {
        public final Object key;
        public int lastKnownIndex;

        public MapEntry(int i) {
            Object obj = CompactHashMap.NOT_FOUND;
            this.key = CompactHashMap.this.requireKeys()[i];
            this.lastKnownIndex = i;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map delegateOrNull = compactHashMap.delegateOrNull();
            if (delegateOrNull != null) {
                return delegateOrNull.get(this.key);
            }
            updateLastKnownIndex();
            int i = this.lastKnownIndex;
            if (i == -1) {
                return null;
            }
            return compactHashMap.requireValues()[i];
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map delegateOrNull = compactHashMap.delegateOrNull();
            Object obj2 = this.key;
            if (delegateOrNull != null) {
                return delegateOrNull.put(obj2, obj);
            }
            updateLastKnownIndex();
            int i = this.lastKnownIndex;
            if (i == -1) {
                compactHashMap.put(obj2, obj);
                return null;
            }
            Object obj3 = compactHashMap.requireValues()[i];
            compactHashMap.requireValues()[this.lastKnownIndex] = obj;
            return obj3;
        }

        public final void updateLastKnownIndex() {
            int i = this.lastKnownIndex;
            Object obj = this.key;
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (i != -1 && i < compactHashMap.size()) {
                if (Dimension.equal(obj, compactHashMap.requireKeys()[this.lastKnownIndex])) {
                    return;
                }
            }
            Object obj2 = CompactHashMap.NOT_FOUND;
            this.lastKnownIndex = compactHashMap.indexOf(obj);
        }
    }

    public static CompactHashMap createWithExpectedSize(int i) {
        CompactHashMap compactHashMap = new CompactHashMap();
        Bitmaps.checkArgument("Expected size must be >= 0", i >= 0);
        compactHashMap.metadata = DurationKt.constrainToRange(i, 1);
        return compactHashMap;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.metadata += 32;
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            this.metadata = DurationKt.constrainToRange(size(), 3);
            delegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.size, (Object) null);
        Arrays.fill(requireValues(), 0, this.size, (Object) null);
        Object obj = this.table;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.containsKey(obj) : indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.containsValue(obj);
        }
        for (int i = 0; i < this.size; i++) {
            if (Dimension.equal(obj, requireValues()[i])) {
                return true;
            }
        }
        return false;
    }

    public final Map delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ArrayMap.EntrySet entrySet = this.entrySetView;
        if (entrySet != null) {
            return entrySet;
        }
        ArrayMap.EntrySet entrySet2 = new ArrayMap.EntrySet(this, 1);
        this.entrySetView = entrySet2;
        return entrySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.get(obj);
        }
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return null;
        }
        return requireValues()[indexOf];
    }

    public final int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    public final int indexOf(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int smearedHash = Maps.smearedHash(obj);
        int hashTableMask = hashTableMask();
        Object obj2 = this.table;
        Objects.requireNonNull(obj2);
        int tableGet = Maps.tableGet(smearedHash & hashTableMask, obj2);
        if (tableGet == 0) {
            return -1;
        }
        int i = ~hashTableMask;
        int i2 = smearedHash & i;
        do {
            int i3 = tableGet - 1;
            int i4 = requireEntries()[i3];
            if ((i4 & i) == i2 && Dimension.equal(obj, requireKeys()[i3])) {
                return i3;
            }
            tableGet = i4 & hashTableMask;
        } while (tableGet != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        ArrayMap.EntrySet entrySet = this.keySetView;
        if (entrySet != null) {
            return entrySet;
        }
        ArrayMap.EntrySet entrySet2 = new ArrayMap.EntrySet(this, 2);
        this.keySetView = entrySet2;
        return entrySet2;
    }

    public final void moveLastEntry(int i, int i2) {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        int[] requireEntries = requireEntries();
        Object[] requireKeys = requireKeys();
        Object[] requireValues = requireValues();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            requireKeys[i] = null;
            requireValues[i] = null;
            requireEntries[i] = 0;
            return;
        }
        Object obj2 = requireKeys[i3];
        requireKeys[i] = obj2;
        requireValues[i] = requireValues[i3];
        requireKeys[i3] = null;
        requireValues[i3] = null;
        requireEntries[i] = requireEntries[i3];
        requireEntries[i3] = 0;
        int smearedHash = Maps.smearedHash(obj2) & i2;
        int tableGet = Maps.tableGet(smearedHash, obj);
        if (tableGet == size) {
            Maps.tableSet(smearedHash, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = tableGet - 1;
            int i5 = requireEntries[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                requireEntries[i4] = Maps.maskCombine(i5, i + 1, i2);
                return;
            }
            tableGet = i6;
        }
    }

    public final boolean needsAllocArrays() {
        return this.table == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d5 -> B:34:0x00bd). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object put(Object obj, Object obj2) {
        int i;
        int min;
        if (needsAllocArrays()) {
            Bitmaps.checkState("Arrays already allocated", needsAllocArrays());
            int i2 = this.metadata;
            int tableSize = Maps.tableSize(i2);
            this.table = Maps.createTable(tableSize);
            this.metadata = Maps.maskCombine(this.metadata, 32 - Integer.numberOfLeadingZeros(tableSize - 1), 31);
            this.entries = new int[i2];
            this.keys = new Object[i2];
            this.values = new Object[i2];
        }
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.put(obj, obj2);
        }
        int[] requireEntries = requireEntries();
        Object[] requireKeys = requireKeys();
        Object[] requireValues = requireValues();
        int i3 = this.size;
        int i4 = i3 + 1;
        int smearedHash = Maps.smearedHash(obj);
        int hashTableMask = hashTableMask();
        int i5 = smearedHash & hashTableMask;
        Object obj3 = this.table;
        Objects.requireNonNull(obj3);
        int tableGet = Maps.tableGet(i5, obj3);
        if (tableGet != 0) {
            int i6 = ~hashTableMask;
            int i7 = smearedHash & i6;
            int i8 = 0;
            while (true) {
                int i9 = tableGet - 1;
                int i10 = requireEntries[i9];
                if ((i10 & i6) == i7 && Dimension.equal(obj, requireKeys[i9])) {
                    Object obj4 = requireValues[i9];
                    requireValues[i9] = obj2;
                    return obj4;
                }
                int i11 = i10 & hashTableMask;
                Object[] objArr = requireKeys;
                int i12 = i8 + 1;
                if (i11 != 0) {
                    i8 = i12;
                    tableGet = i11;
                    requireKeys = objArr;
                } else {
                    if (i12 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(hashTableMask() + 1, 1.0f);
                        if (!isEmpty()) {
                            i = 0;
                            while (i >= 0) {
                                linkedHashMap.put(requireKeys()[i], requireValues()[i]);
                                i++;
                                if (i < this.size) {
                                }
                            }
                            this.table = linkedHashMap;
                            this.entries = null;
                            this.keys = null;
                            this.values = null;
                            this.metadata += 32;
                            return linkedHashMap.put(obj, obj2);
                        }
                        i = -1;
                        while (i >= 0) {
                        }
                        this.table = linkedHashMap;
                        this.entries = null;
                        this.keys = null;
                        this.values = null;
                        this.metadata += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i4 > hashTableMask) {
                        hashTableMask = resizeTable(hashTableMask, Maps.newCapacity(hashTableMask), smearedHash, i3);
                    } else {
                        requireEntries[i9] = Maps.maskCombine(i10, i4, hashTableMask);
                    }
                }
            }
        } else if (i4 > hashTableMask) {
            hashTableMask = resizeTable(hashTableMask, Maps.newCapacity(hashTableMask), smearedHash, i3);
        } else {
            Object obj5 = this.table;
            Objects.requireNonNull(obj5);
            Maps.tableSet(i5, i4, obj5);
        }
        int length = requireEntries().length;
        if (i4 > length && (min = Math.min(1073741823, 1 | (Math.max(1, length >>> 1) + length))) != length) {
            this.entries = Arrays.copyOf(requireEntries(), min);
            this.keys = Arrays.copyOf(requireKeys(), min);
            this.values = Arrays.copyOf(requireValues(), min);
        }
        requireEntries()[i3] = Maps.maskCombine(smearedHash, 0, hashTableMask);
        requireKeys()[i3] = obj;
        requireValues()[i3] = obj2;
        this.size = i4;
        this.metadata += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.remove(obj);
        }
        Object removeHelper = removeHelper(obj);
        if (removeHelper == NOT_FOUND) {
            return null;
        }
        return removeHelper;
    }

    public final Object removeHelper(Object obj) {
        boolean needsAllocArrays = needsAllocArrays();
        Object obj2 = NOT_FOUND;
        if (needsAllocArrays) {
            return obj2;
        }
        int hashTableMask = hashTableMask();
        Object obj3 = this.table;
        Objects.requireNonNull(obj3);
        int remove = Maps.remove(obj, null, hashTableMask, obj3, requireEntries(), requireKeys(), null);
        if (remove == -1) {
            return obj2;
        }
        Object obj4 = requireValues()[remove];
        moveLastEntry(remove, hashTableMask);
        this.size--;
        this.metadata += 32;
        return obj4;
    }

    public final int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] requireKeys() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] requireValues() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int resizeTable(int i, int i2, int i3, int i4) {
        Object createTable = Maps.createTable(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            Maps.tableSet(i3 & i5, i4 + 1, createTable);
        }
        Object obj = this.table;
        Objects.requireNonNull(obj);
        int[] requireEntries = requireEntries();
        for (int i6 = 0; i6 <= i; i6++) {
            int tableGet = Maps.tableGet(i6, obj);
            while (tableGet != 0) {
                int i7 = tableGet - 1;
                int i8 = requireEntries[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int tableGet2 = Maps.tableGet(i10, createTable);
                Maps.tableSet(i10, tableGet, createTable);
                requireEntries[i7] = Maps.maskCombine(i9, tableGet2, i5);
                tableGet = i8 & i;
            }
        }
        this.table = createTable;
        this.metadata = Maps.maskCombine(this.metadata, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.size() : this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Maps.Values values = this.valuesView;
        if (values != null) {
            return values;
        }
        Maps.Values values2 = new Maps.Values(2, this);
        this.valuesView = values2;
        return values2;
    }
}
