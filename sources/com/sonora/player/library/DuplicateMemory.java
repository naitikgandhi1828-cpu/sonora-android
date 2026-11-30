package com.sonora.player.library;

import com.sonora.player.library.DuplicateAnswer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* loaded from: classes.dex */
public final class DuplicateMemory {
    public static final KSerializer[] $childSerializers;
    public static final Companion Companion = new Companion();
    public final boolean enabled;
    public final List manualGroups;
    public final Map pairs;
    public final List preferredKeepers;
    public final Map rules;

    public final class Companion {
        public final KSerializer serializer() {
            return DuplicateMemory$$serializer.INSTANCE;
        }
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        DuplicateAnswer.Companion companion = DuplicateAnswer.Companion;
        $childSerializers = new KSerializer[]{null, new LinkedHashMapSerializer(companion.serializer()), new LinkedHashMapSerializer(companion.serializer()), new ArrayListSerializer(new ArrayListSerializer(stringSerializer)), new ArrayListSerializer(stringSerializer)};
    }

    public /* synthetic */ DuplicateMemory(int i, boolean z, Map map, Map map2, List list, List list2) {
        this.enabled = (i & 1) == 0 ? true : z;
        int i2 = i & 2;
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (i2 == 0) {
            this.pairs = emptyMap;
        } else {
            this.pairs = map;
        }
        if ((i & 4) == 0) {
            this.rules = emptyMap;
        } else {
            this.rules = map2;
        }
        int i3 = i & 8;
        EmptyList emptyList = EmptyList.INSTANCE;
        if (i3 == 0) {
            this.manualGroups = emptyList;
        } else {
            this.manualGroups = list;
        }
        if ((i & 16) == 0) {
            this.preferredKeepers = emptyList;
        } else {
            this.preferredKeepers = list2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    public static DuplicateMemory copy$default(DuplicateMemory duplicateMemory, boolean z, Map map, Map map2, ArrayList arrayList, ArrayList arrayList2, int i) {
        if ((i & 1) != 0) {
            z = duplicateMemory.enabled;
        }
        boolean z2 = z;
        if ((i & 2) != 0) {
            map = duplicateMemory.pairs;
        }
        Map pairs = map;
        if ((i & 4) != 0) {
            map2 = duplicateMemory.rules;
        }
        Map rules = map2;
        ArrayList arrayList3 = arrayList;
        if ((i & 8) != 0) {
            arrayList3 = duplicateMemory.manualGroups;
        }
        ArrayList manualGroups = arrayList3;
        ArrayList arrayList4 = arrayList2;
        if ((i & 16) != 0) {
            arrayList4 = duplicateMemory.preferredKeepers;
        }
        ArrayList preferredKeepers = arrayList4;
        duplicateMemory.getClass();
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(manualGroups, "manualGroups");
        Intrinsics.checkNotNullParameter(preferredKeepers, "preferredKeepers");
        return new DuplicateMemory(z2, pairs, rules, manualGroups, preferredKeepers);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuplicateMemory)) {
            return false;
        }
        DuplicateMemory duplicateMemory = (DuplicateMemory) obj;
        return this.enabled == duplicateMemory.enabled && Intrinsics.areEqual(this.pairs, duplicateMemory.pairs) && Intrinsics.areEqual(this.rules, duplicateMemory.rules) && Intrinsics.areEqual(this.manualGroups, duplicateMemory.manualGroups) && Intrinsics.areEqual(this.preferredKeepers, duplicateMemory.preferredKeepers);
    }

    public final int hashCode() {
        return this.preferredKeepers.hashCode() + ((this.manualGroups.hashCode() + ((this.rules.hashCode() + ((this.pairs.hashCode() + (Boolean.hashCode(this.enabled) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DuplicateMemory(enabled=" + this.enabled + ", pairs=" + this.pairs + ", rules=" + this.rules + ", manualGroups=" + this.manualGroups + ", preferredKeepers=" + this.preferredKeepers + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DuplicateMemory() {
        this(true, r3, r3, r5, r5);
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        EmptyList emptyList = EmptyList.INSTANCE;
    }

    public DuplicateMemory(boolean z, Map pairs, Map rules, List manualGroups, List preferredKeepers) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(manualGroups, "manualGroups");
        Intrinsics.checkNotNullParameter(preferredKeepers, "preferredKeepers");
        this.enabled = z;
        this.pairs = pairs;
        this.rules = rules;
        this.manualGroups = manualGroups;
        this.preferredKeepers = preferredKeepers;
    }
}
