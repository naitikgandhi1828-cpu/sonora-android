package com.google.common.collect;

import androidx.media3.common.TrackGroup;
import com.google.common.base.Splitter;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collection;

/* loaded from: classes.dex */
public abstract class ImmutableBiMap extends ImmutableMap {

    public final class Builder extends Splitter {
        @Override // com.google.common.base.Splitter
        public final Splitter put(Object obj, Object obj2) {
            super.put(obj, obj2);
            return this;
        }

        @Override // com.google.common.base.Splitter
        public final RegularImmutableBiMap buildOrThrow() {
            if (this.limit == 0) {
                return RegularImmutableBiMap.EMPTY;
            }
            return new RegularImmutableBiMap(this.limit, (Object[]) this.trimmer);
        }

        public final void put(TrackGroup trackGroup, String str) {
            super.put((Object) trackGroup, (Object) str);
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableCollection createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final ImmutableCollection values() {
        RegularImmutableBiMap regularImmutableBiMap = ((RegularImmutableBiMap) this).inverse;
        ImmutableSet immutableSet = regularImmutableBiMap.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        RegularImmutableMap.KeySet createKeySet = regularImmutableBiMap.createKeySet();
        regularImmutableBiMap.keySet = createKeySet;
        return createKeySet;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Collection values() {
        RegularImmutableBiMap regularImmutableBiMap = ((RegularImmutableBiMap) this).inverse;
        ImmutableSet immutableSet = regularImmutableBiMap.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        RegularImmutableMap.KeySet createKeySet = regularImmutableBiMap.createKeySet();
        regularImmutableBiMap.keySet = createKeySet;
        return createKeySet;
    }
}
