package androidx.compose.runtime;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;

/* loaded from: classes.dex */
public final class NeverEqualPolicy implements CoroutineContext.Key, SnapshotMutationPolicy {
    public static final /* synthetic */ NeverEqualPolicy $$INSTANCE = new NeverEqualPolicy(1);
    public static final NeverEqualPolicy INSTANCE = new NeverEqualPolicy(0);
    public static final NeverEqualPolicy INSTANCE$1 = new NeverEqualPolicy(2);
    public static final NeverEqualPolicy INSTANCE$2 = new NeverEqualPolicy(3);
    public static final NeverEqualPolicy INSTANCE$3 = new NeverEqualPolicy(4);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NeverEqualPolicy(int i) {
        this.$r8$classId = i;
    }

    public static final void access$removeRunning(NeverEqualPolicy neverEqualPolicy) {
        StateFlowImpl stateFlowImpl;
        Object obj;
        PersistentOrderedSet persistentOrderedSet;
        StateFlowImpl stateFlowImpl2 = Recomposer._runningRecomposers;
        do {
            stateFlowImpl = Recomposer._runningRecomposers;
            obj = (PersistentSet) stateFlowImpl.getValue();
            persistentOrderedSet = (PersistentOrderedSet) obj;
            PersistentHashMap persistentHashMap = persistentOrderedSet.hashMap;
            Links links = (Links) persistentHashMap.get(neverEqualPolicy);
            if (links != null) {
                int hashCode = neverEqualPolicy != null ? neverEqualPolicy.hashCode() : 0;
                TrieNode trieNode = persistentHashMap.node;
                TrieNode remove = trieNode.remove(hashCode, neverEqualPolicy, 0);
                if (trieNode != remove) {
                    persistentHashMap = remove == null ? PersistentHashMap.EMPTY : new PersistentHashMap(remove, persistentHashMap.size - 1);
                }
                EndOfChain endOfChain = EndOfChain.INSTANCE;
                Object obj2 = links.previous;
                boolean z = obj2 != endOfChain;
                Object obj3 = links.next;
                if (z) {
                    Object obj4 = persistentHashMap.get(obj2);
                    Intrinsics.checkNotNull(obj4);
                    persistentHashMap = persistentHashMap.put(obj2, new Links(((Links) obj4).previous, obj3));
                }
                if (obj3 != endOfChain) {
                    Object obj5 = persistentHashMap.get(obj3);
                    Intrinsics.checkNotNull(obj5);
                    persistentHashMap = persistentHashMap.put(obj3, new Links(obj2, ((Links) obj5).next));
                }
                Object obj6 = obj2 != endOfChain ? persistentOrderedSet.firstElement : obj3;
                if (obj3 != endOfChain) {
                    obj2 = persistentOrderedSet.lastElement;
                }
                persistentOrderedSet = new PersistentOrderedSet(obj6, obj2, persistentHashMap);
            }
            if (obj == persistentOrderedSet) {
                return;
            }
            Object obj7 = ChannelFlowKt.NULL;
            if (obj == null) {
                obj = obj7;
            }
        } while (!stateFlowImpl.updateState(obj, persistentOrderedSet));
    }

    @Override // androidx.compose.runtime.SnapshotMutationPolicy
    public boolean equivalent(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return false;
            case 1:
            default:
                return Intrinsics.areEqual(obj, obj2);
            case 2:
                return obj == obj2;
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "NeverEqualPolicy";
            case 1:
            case 3:
            default:
                return super.toString();
            case 2:
                return "ReferentialEqualityPolicy";
            case 4:
                return "StructuralEqualityPolicy";
            case OffsetKt.Right /* 5 */:
                return "Empty";
        }
    }
}
