package com.google.common.collect;

import com.google.common.collect.RegularImmutableMap;

/* loaded from: classes.dex */
public final class RegularImmutableBiMap extends ImmutableBiMap {
    public static final RegularImmutableBiMap EMPTY = new RegularImmutableBiMap();
    public final transient Object[] alternatingKeysAndValues;
    public final transient RegularImmutableBiMap inverse;
    public final transient Object keyHashTable;
    public final transient int keyOffset;
    public final transient int size;

    public RegularImmutableBiMap() {
        this.keyHashTable = null;
        this.alternatingKeysAndValues = new Object[0];
        this.keyOffset = 0;
        this.size = 0;
        this.inverse = this;
    }

    @Override // com.google.common.collect.ImmutableMap
    public final RegularImmutableMap.EntrySet createEntrySet() {
        return new RegularImmutableMap.EntrySet(this, this.alternatingKeysAndValues, this.keyOffset, this.size);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final RegularImmutableMap.KeySet createKeySet() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, this.keyOffset, this.size));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2 = RegularImmutableMap.get(this.keyHashTable, this.alternatingKeysAndValues, this.size, this.keyOffset, obj);
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    public RegularImmutableBiMap(int i, Object[] objArr) {
        this.alternatingKeysAndValues = objArr;
        this.size = i;
        this.keyOffset = 0;
        int chooseTableSize = i >= 2 ? ImmutableSet.chooseTableSize(i) : 0;
        Object createHashTable = RegularImmutableMap.createHashTable(objArr, i, chooseTableSize, 0);
        if (!(createHashTable instanceof Object[])) {
            this.keyHashTable = createHashTable;
            Object createHashTable2 = RegularImmutableMap.createHashTable(objArr, i, chooseTableSize, 1);
            if (!(createHashTable2 instanceof Object[])) {
                this.inverse = new RegularImmutableBiMap(createHashTable2, objArr, i, this);
                return;
            }
            throw ((ImmutableMap$Builder$DuplicateKey) ((Object[]) createHashTable2)[2]).exception();
        }
        throw ((ImmutableMap$Builder$DuplicateKey) ((Object[]) createHashTable)[2]).exception();
    }

    public RegularImmutableBiMap(Object obj, Object[] objArr, int i, RegularImmutableBiMap regularImmutableBiMap) {
        this.keyHashTable = obj;
        this.alternatingKeysAndValues = objArr;
        this.keyOffset = 1;
        this.size = i;
        this.inverse = regularImmutableBiMap;
    }
}
