package kotlin.collections.builders;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractMutableSet;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MapBuilderKeys extends AbstractMutableSet {
    public final /* synthetic */ int $r8$classId;
    public final MapBuilder backing;

    public MapBuilderKeys(MapBuilder backing, int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(backing, "backing");
                this.backing = backing;
                break;
            default:
                Intrinsics.checkNotNullParameter(backing, "backing");
                this.backing = backing;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                throw new UnsupportedOperationException();
            default:
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(element, "element");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.backing.clear();
                break;
            default:
                this.backing.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return this.backing.containsKey(obj);
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(element, "element");
                return this.backing.containsEntry$kotlin_stdlib(element);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.$r8$classId) {
            case 1:
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.backing.containsAllEntries$kotlin_stdlib(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // kotlin.collections.AbstractMutableSet
    public final int getSize() {
        switch (this.$r8$classId) {
        }
        return this.backing.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.$r8$classId) {
        }
        return this.backing.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MapBuilder mapBuilder = this.backing;
                mapBuilder.getClass();
                return new MapBuilder.KeysItr(mapBuilder, 0);
            default:
                MapBuilder mapBuilder2 = this.backing;
                mapBuilder2.getClass();
                return new MapBuilder.KeysItr(mapBuilder2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MapBuilder mapBuilder = this.backing;
                mapBuilder.checkIsMutable$kotlin_stdlib();
                int findKey = mapBuilder.findKey(obj);
                if (findKey >= 0) {
                    mapBuilder.removeEntryAt(findKey);
                    break;
                }
                break;
            default:
                if (obj instanceof Map.Entry) {
                    Map.Entry element = (Map.Entry) obj;
                    Intrinsics.checkNotNullParameter(element, "element");
                    MapBuilder mapBuilder2 = this.backing;
                    mapBuilder2.getClass();
                    mapBuilder2.checkIsMutable$kotlin_stdlib();
                    int findKey2 = mapBuilder2.findKey(element.getKey());
                    if (findKey2 >= 0) {
                        Object[] objArr = mapBuilder2.valuesArray;
                        Intrinsics.checkNotNull(objArr);
                        if (Intrinsics.areEqual(objArr[findKey2], element.getValue())) {
                            mapBuilder2.removeEntryAt(findKey2);
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.backing.checkIsMutable$kotlin_stdlib();
                break;
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.backing.checkIsMutable$kotlin_stdlib();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.backing.checkIsMutable$kotlin_stdlib();
                break;
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.backing.checkIsMutable$kotlin_stdlib();
                break;
        }
        return super.retainAll(elements);
    }
}
