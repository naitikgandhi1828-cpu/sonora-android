package com.sonora.player.settings;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class EQBand {
    public final float bandwidth;
    public final boolean bypass;
    public final float frequency;
    public final float gain;
    public final String id;
    public final EQBandType type;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, null, null, null, EQBandType.Companion.serializer(), null};

    public final class Companion {
        public final KSerializer serializer() {
            return EQBand$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EQBand(int i, String str, float f, float f2, float f3, EQBandType eQBandType, boolean z) {
        if (2 != (i & 2)) {
            EnumsKt.throwMissingFieldException(i, 2, EQBand$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = (i & 1) == 0 ? Lifecycles.newId() : str;
        this.frequency = f;
        if ((i & 4) == 0) {
            this.gain = 0.0f;
        } else {
            this.gain = f2;
        }
        if ((i & 8) == 0) {
            this.bandwidth = 0.5f;
        } else {
            this.bandwidth = f3;
        }
        if ((i & 16) == 0) {
            this.type = EQBandType.parametric;
        } else {
            this.type = eQBandType;
        }
        if ((i & 32) == 0) {
            this.bypass = false;
        } else {
            this.bypass = z;
        }
    }

    public static EQBand copy$default(EQBand eQBand, float f, float f2, float f3, EQBandType eQBandType, boolean z, int i) {
        String id = eQBand.id;
        if ((i & 2) != 0) {
            f = eQBand.frequency;
        }
        float f4 = f;
        if ((i & 4) != 0) {
            f2 = eQBand.gain;
        }
        float f5 = f2;
        if ((i & 8) != 0) {
            f3 = eQBand.bandwidth;
        }
        float f6 = f3;
        if ((i & 16) != 0) {
            eQBandType = eQBand.type;
        }
        EQBandType type = eQBandType;
        if ((i & 32) != 0) {
            z = eQBand.bypass;
        }
        eQBand.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new EQBand(id, f4, f5, f6, type, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EQBand)) {
            return false;
        }
        EQBand eQBand = (EQBand) obj;
        return Intrinsics.areEqual(this.id, eQBand.id) && Float.compare(this.frequency, eQBand.frequency) == 0 && Float.compare(this.gain, eQBand.gain) == 0 && Float.compare(this.bandwidth, eQBand.bandwidth) == 0 && this.type == eQBand.type && this.bypass == eQBand.bypass;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.bypass) + ((this.type.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.bandwidth, Scale$$ExternalSyntheticOutline0.m(this.gain, Scale$$ExternalSyntheticOutline0.m(this.frequency, this.id.hashCode() * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "EQBand(id=" + this.id + ", frequency=" + this.frequency + ", gain=" + this.gain + ", bandwidth=" + this.bandwidth + ", type=" + this.type + ", bypass=" + this.bypass + ")";
    }

    public EQBand(String id, float f, float f2, float f3, EQBandType type, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.frequency = f;
        this.gain = f2;
        this.bandwidth = f3;
        this.type = type;
        this.bypass = z;
    }
}
