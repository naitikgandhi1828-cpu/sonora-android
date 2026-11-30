package com.sonora.player.settings;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ReverbPreset {
    public static final List all;
    public static final ReverbPreset scene;
    public final double damp;
    public final double fade;
    public final double filter;
    public final double mix;
    public final String name;
    public final double preDelay;
    public final double preDelayMix;
    public final double size;

    static {
        ReverbPreset reverbPreset = new ReverbPreset("Studio", 0.99d, 0.11d, 1.0d, 0.04d, 0.44d, 0.03d, 0.47d);
        ReverbPreset reverbPreset2 = new ReverbPreset("Small Room", 0.53d, 1.0d, 1.0d, 0.0d, 0.62d, 0.0d, 0.32d);
        ReverbPreset reverbPreset3 = new ReverbPreset("Light Reverb", 0.44d, 0.8d, 0.32d, 0.25d, 0.35d, 0.6d, 0.38d);
        ReverbPreset reverbPreset4 = new ReverbPreset("Scene", 0.41d, 0.7d, 0.5d, 0.12d, 0.43d, 0.24d, 0.45d);
        scene = reverbPreset4;
        all = CollectionsKt__CollectionsKt.listOf((Object[]) new ReverbPreset[]{reverbPreset, reverbPreset2, reverbPreset3, reverbPreset4, new ReverbPreset("Echo", 0.36d, 0.91d, 0.27d, 0.54d, 0.58d, 0.73d, 0.37d), new ReverbPreset("Auditorium", 0.9d, 0.7d, 0.81d, 0.0d, 0.0d, 0.0d, 0.5d), new ReverbPreset("Great Hall", 0.26d, 0.71d, 0.0d, 0.95d, 0.53d, 0.52d, 0.44d), new ReverbPreset("Stadium", 0.84d, 0.62d, 0.83d, 0.45d, 0.74d, 0.99d, 0.38d)});
    }

    public ReverbPreset(String str, double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.name = str;
        this.damp = d;
        this.filter = d2;
        this.fade = d3;
        this.preDelay = d4;
        this.preDelayMix = d5;
        this.size = d6;
        this.mix = d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReverbPreset)) {
            return false;
        }
        ReverbPreset reverbPreset = (ReverbPreset) obj;
        return Intrinsics.areEqual(this.name, reverbPreset.name) && Double.compare(this.damp, reverbPreset.damp) == 0 && Double.compare(this.filter, reverbPreset.filter) == 0 && Double.compare(this.fade, reverbPreset.fade) == 0 && Double.compare(this.preDelay, reverbPreset.preDelay) == 0 && Double.compare(this.preDelayMix, reverbPreset.preDelayMix) == 0 && Double.compare(this.size, reverbPreset.size) == 0 && Double.compare(this.mix, reverbPreset.mix) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.mix) + ErrorCode$EnumUnboxingLocalUtility.m(this.size, ErrorCode$EnumUnboxingLocalUtility.m(this.preDelayMix, ErrorCode$EnumUnboxingLocalUtility.m(this.preDelay, ErrorCode$EnumUnboxingLocalUtility.m(this.fade, ErrorCode$EnumUnboxingLocalUtility.m(this.filter, ErrorCode$EnumUnboxingLocalUtility.m(this.damp, this.name.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ReverbPreset(name=" + this.name + ", damp=" + this.damp + ", filter=" + this.filter + ", fade=" + this.fade + ", preDelay=" + this.preDelay + ", preDelayMix=" + this.preDelayMix + ", size=" + this.size + ", mix=" + this.mix + ")";
    }
}
