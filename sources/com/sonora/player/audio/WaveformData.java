package com.sonora.player.audio;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.FloatSerializer;

/* loaded from: classes.dex */
public final class WaveformData {
    public static final KSerializer[] $childSerializers;
    public static final Companion Companion = new Companion();
    public final int bucketCount;
    public final List peaks;
    public final List rms;

    public final class Companion {
        public final KSerializer serializer() {
            return WaveformData$$serializer.INSTANCE;
        }
    }

    static {
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        $childSerializers = new KSerializer[]{new ArrayListSerializer(floatSerializer), new ArrayListSerializer(floatSerializer), null};
    }

    public /* synthetic */ WaveformData(int i, List list, List list2, int i2) {
        if (7 != (i & 7)) {
            EnumsKt.throwMissingFieldException(i, 7, WaveformData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.peaks = list;
        this.rms = list2;
        this.bucketCount = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WaveformData)) {
            return false;
        }
        WaveformData waveformData = (WaveformData) obj;
        return Intrinsics.areEqual(this.peaks, waveformData.peaks) && Intrinsics.areEqual(this.rms, waveformData.rms) && this.bucketCount == waveformData.bucketCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bucketCount) + ((this.rms.hashCode() + (this.peaks.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WaveformData(peaks=" + this.peaks + ", rms=" + this.rms + ", bucketCount=" + this.bucketCount + ")";
    }

    public WaveformData(ArrayList arrayList, ArrayList rms, int i) {
        Intrinsics.checkNotNullParameter(rms, "rms");
        this.peaks = arrayList;
        this.rms = rms;
        this.bucketCount = i;
    }
}
