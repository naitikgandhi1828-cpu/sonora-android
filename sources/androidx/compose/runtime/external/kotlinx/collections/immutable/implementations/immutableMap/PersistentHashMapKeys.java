package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractSet;

/* loaded from: classes.dex */
public final class PersistentHashMapKeys extends AbstractSet implements ImmutableSet {
    public final /* synthetic */ int $r8$classId;
    public final PersistentHashMap map;

    public /* synthetic */ PersistentHashMapKeys(PersistentHashMap persistentHashMap, int i) {
        this.$r8$classId = i;
        this.map = persistentHashMap;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Map.Entry entry;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return this.map.containsKey(obj);
            default:
                if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
                    return false;
                }
                Object key = entry.getKey();
                PersistentHashMap persistentHashMap = this.map;
                Object obj2 = persistentHashMap.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && persistentHashMap.containsKey(entry.getKey());
        }
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PersistentHashMap persistentHashMap = this.map;
                persistentHashMap.getClass();
                return persistentHashMap.size;
            default:
                PersistentHashMap persistentHashMap2 = this.map;
                persistentHashMap2.getClass();
                return persistentHashMap2.size;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PersistentHashMap persistentHashMap = this.map;
                TrieNodeBaseIterator[] trieNodeBaseIteratorArr = new TrieNodeBaseIterator[8];
                for (int i = 0; i < 8; i++) {
                    trieNodeBaseIteratorArr[i] = new TrieNodeKeysIterator(0);
                }
                return new PersistentHashMapKeysIterator(persistentHashMap.node, trieNodeBaseIteratorArr);
            default:
                PersistentHashMap persistentHashMap2 = this.map;
                TrieNodeBaseIterator[] trieNodeBaseIteratorArr2 = new TrieNodeBaseIterator[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    trieNodeBaseIteratorArr2[i2] = new TrieNodeKeysIterator(1);
                }
                return new PersistentHashMapKeysIterator(persistentHashMap2.node, trieNodeBaseIteratorArr2);
        }
    }
}
