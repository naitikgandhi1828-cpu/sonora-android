package com.sonora.player.settings;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class EQPreset {
    public static final List builtIns;
    public final List bands;
    public final String id;
    public final boolean isBuiltIn;
    public final String name;
    public final float preampDB;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, null, null, null, new ArrayListSerializer(EQBand$$serializer.INSTANCE)};
    public static final List standardFrequencies = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(31.0f), Float.valueOf(62.0f), Float.valueOf(125.0f), Float.valueOf(250.0f), Float.valueOf(500.0f), Float.valueOf(1000.0f), Float.valueOf(2000.0f), Float.valueOf(4000.0f), Float.valueOf(8000.0f), Float.valueOf(16000.0f)});

    public final class Companion {
        public static final ArrayList access$g(Companion companion, double... dArr) {
            companion.getClass();
            ArrayList arrayList = new ArrayList(dArr.length);
            for (double d : dArr) {
                arrayList.add(Float.valueOf((float) d));
            }
            return arrayList;
        }

        public static ArrayList flatBands() {
            List list = EQPreset.standardFrequencies;
            int size = list.size() - 1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                arrayList.add(new EQBand(Lifecycles.newId(), ((Number) obj).floatValue(), 0.0f, 1.0f, i == 0 ? EQBandType.lowShelf : i == size ? EQBandType.highShelf : EQBandType.parametric, false));
                i = i2;
            }
            return arrayList;
        }

        public static EQPreset make(String str, ArrayList arrayList, float f) {
            ArrayList flatBands = flatBands();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(flatBands, 10));
            Iterator it = flatBands.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                EQBand eQBand = (EQBand) next;
                if (i < arrayList.size()) {
                    eQBand = EQBand.copy$default(eQBand, 0.0f, ((Number) arrayList.get(i)).floatValue(), 0.0f, null, false, 59);
                }
                arrayList2.add(eQBand);
                i = i2;
            }
            return new EQPreset(str, true, f, arrayList2);
        }

        public final KSerializer serializer() {
            return EQPreset$$serializer.INSTANCE;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(10);
        for (int i = 0; i < 10; i++) {
            arrayList.add(Float.valueOf(0.0f));
        }
        EQPreset make = Companion.make("Flat", arrayList, 0.0f);
        Companion companion = Companion;
        builtIns = CollectionsKt__CollectionsKt.listOf((Object[]) new EQPreset[]{make, Companion.make("Acoustic", Companion.access$g(companion, 4.0d, 4.0d, 3.0d, 1.0d, 1.5d, 1.5d, 3.0d, 3.5d, 3.0d, 2.0d), -2.0f), Companion.make("Bass Boost", Companion.access$g(companion, 7.0d, 6.0d, 5.0d, 3.0d, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d), -4.0f), Companion.make("Bass Cut", Companion.access$g(companion, -7.0d, -6.0d, -5.0d, -3.0d, -1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d), 1.0f), Companion.make("Classical", Companion.access$g(companion, 4.5d, 3.5d, 3.0d, 2.5d, -1.5d, -1.5d, 0.0d, 2.0d, 3.0d, 3.5d), -2.0f), Companion.make("Dance", Companion.access$g(companion, 6.0d, 5.5d, 3.0d, 0.0d, 1.5d, 3.5d, 5.0d, 4.5d, 3.5d, 0.0d), -4.0f), Companion.make("Deep", Companion.access$g(companion, 5.0d, 4.0d, 1.5d, 0.5d, 3.0d, 2.5d, 1.5d, -2.0d, -3.5d, -4.5d), -3.0f), Companion.make("Electronic", Companion.access$g(companion, 4.5d, 4.0d, 1.0d, 0.0d, -2.0d, 2.0d, 1.0d, 1.0d, 4.0d, 5.0d), -3.0f), Companion.make("Hip-Hop", Companion.access$g(companion, 6.0d, 5.0d, 1.5d, 3.0d, -1.0d, -1.0d, 1.5d, -1.0d, 2.0d, 3.0d), -4.0f), Companion.make("Jazz", Companion.access$g(companion, 4.0d, 3.0d, 1.5d, 2.5d, -1.5d, -1.5d, 0.0d, 1.5d, 3.0d, 4.0d), -2.0f), Companion.make("Latin", Companion.access$g(companion, 5.0d, 3.0d, 0.0d, 0.0d, -1.5d, -1.5d, -1.5d, 0.0d, 3.0d, 5.0d), -3.0f), Companion.make("Loudness", Companion.access$g(companion, 6.0d, 4.0d, 0.0d, 0.0d, -2.0d, 0.0d, -1.0d, -5.0d, 5.0d, 1.0d), -4.0f), Companion.make("Lounge", Companion.access$g(companion, -3.0d, -1.5d, -0.5d, 1.5d, 4.0d, 2.5d, 0.0d, -1.5d, 2.0d, 1.0d), -2.0f), Companion.make("Piano", Companion.access$g(companion, 3.0d, 2.0d, 0.0d, 2.5d, 3.0d, 1.5d, 3.5d, 4.5d, 3.0d, 3.5d), -2.0f), Companion.make("Pop", Companion.access$g(companion, -1.5d, -1.0d, 0.0d, 2.0d, 4.0d, 4.0d, 2.0d, 0.0d, -1.0d, -1.5d), -2.0f), Companion.make("R&B", Companion.access$g(companion, 3.0d, 6.5d, 5.5d, 1.5d, -2.5d, -1.5d, 2.5d, 3.0d, 3.5d, 4.0d), -4.0f), Companion.make("Rock", Companion.access$g(companion, 5.0d, 4.0d, 3.0d, 1.5d, -0.5d, -1.0d, 0.5d, 3.0d, 4.0d, 4.5d), -3.0f), Companion.make("Small Speakers", Companion.access$g(companion, 6.0d, 5.0d, 4.0d, 2.5d, 1.0d, 0.0d, -1.0d, -2.0d, -3.0d, -3.5d), -4.0f), Companion.make("Spoken Word", Companion.access$g(companion, -3.5d, -0.5d, 0.0d, 0.5d, 3.5d, 4.5d, 5.0d, 4.0d, 2.5d, 0.0d), -2.0f), Companion.make("Treble Boost", Companion.access$g(companion, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.5d, 3.0d, 4.5d, 6.0d, 7.0d), -4.0f), Companion.make("Treble Cut", Companion.access$g(companion, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, -1.5d, -3.0d, -4.5d, -6.0d, -7.0d), 1.0f), Companion.make("Vocal Boost", Companion.access$g(companion, -2.0d, -3.0d, -3.0d, 1.5d, 4.0d, 4.0d, 3.0d, 1.5d, 0.0d, -1.5d), -2.0f), Companion.make("V-Shape", Companion.access$g(companion, 6.0d, 4.5d, 2.0d, -1.0d, -3.0d, -3.0d, -1.0d, 2.0d, 4.5d, 6.0d), -4.0f)});
    }

    public /* synthetic */ EQPreset(int i, String str, String str2, boolean z, float f, List list) {
        if (18 != (i & 18)) {
            EnumsKt.throwMissingFieldException(i, 18, EQPreset$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = (i & 1) == 0 ? Lifecycles.newId() : str;
        this.name = str2;
        if ((i & 4) == 0) {
            this.isBuiltIn = false;
        } else {
            this.isBuiltIn = z;
        }
        if ((i & 8) == 0) {
            this.preampDB = 0.0f;
        } else {
            this.preampDB = f;
        }
        this.bands = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EQPreset)) {
            return false;
        }
        EQPreset eQPreset = (EQPreset) obj;
        return Intrinsics.areEqual(this.id, eQPreset.id) && Intrinsics.areEqual(this.name, eQPreset.name) && this.isBuiltIn == eQPreset.isBuiltIn && Float.compare(this.preampDB, eQPreset.preampDB) == 0 && Intrinsics.areEqual(this.bands, eQPreset.bands);
    }

    public final int hashCode() {
        return this.bands.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.preampDB, Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31, this.isBuiltIn), 31);
    }

    public final String toString() {
        return "EQPreset(id=" + this.id + ", name=" + this.name + ", isBuiltIn=" + this.isBuiltIn + ", preampDB=" + this.preampDB + ", bands=" + this.bands + ")";
    }

    public EQPreset(String str, boolean z, float f, List bands) {
        String newId = Lifecycles.newId();
        Intrinsics.checkNotNullParameter(bands, "bands");
        this.id = newId;
        this.name = str;
        this.isBuiltIn = z;
        this.preampDB = f;
        this.bands = bands;
    }
}
