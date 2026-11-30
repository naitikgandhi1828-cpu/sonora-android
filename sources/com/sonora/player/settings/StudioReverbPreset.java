package com.sonora.player.settings;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class StudioReverbPreset {
    public static final List all;
    public static final StudioReverbPreset chamber;
    public final double bassDecay;
    public final double decay;
    public final double diffusion;
    public final double early;
    public final double highCut;
    public final double lowCut;
    public final double mix;
    public final double modulation;
    public final String name;
    public final double preDelayMS;
    public final double size;
    public final double trebleDecay;
    public final double width;

    static {
        StudioReverbPreset studioReverbPreset = new StudioReverbPreset("Vocal Booth", 0.45d, 0.15d, 0.0d, 1.0d, 0.6d, 120.0d, 10000.0d, 0.6d, 0.1d, 0.6d, 0.7d, 0.18d);
        StudioReverbPreset studioReverbPreset2 = new StudioReverbPreset("Drum Room", 0.7d, 0.25d, 3.0d, 1.0d, 0.55d, 90.0d, 9000.0d, 0.7d, 0.15d, 0.7d, 0.9d, 0.25d);
        StudioReverbPreset studioReverbPreset3 = new StudioReverbPreset("Small Room", 0.9d, 0.3d, 5.0d, 1.1d, 0.5d, 80.0d, 8000.0d, 0.75d, 0.2d, 0.55d, 0.85d, 0.25d);
        StudioReverbPreset studioReverbPreset4 = new StudioReverbPreset("Ambience", 1.2d, 0.5d, 10.0d, 1.0d, 0.6d, 150.0d, 11000.0d, 0.85d, 0.5d, 0.2d, 1.0d, 0.2d);
        StudioReverbPreset studioReverbPreset5 = new StudioReverbPreset("Chamber", 1.6d, 0.45d, 15.0d, 1.2d, 0.55d, 70.0d, 9000.0d, 0.8d, 0.3d, 0.45d, 1.0d, 0.3d);
        chamber = studioReverbPreset5;
        all = CollectionsKt__CollectionsKt.listOf((Object[]) new StudioReverbPreset[]{studioReverbPreset, studioReverbPreset2, studioReverbPreset3, studioReverbPreset4, studioReverbPreset5, new StudioReverbPreset("Vocal Plate", 1.8d, 0.35d, 12.0d, 0.9d, 0.75d, 180.0d, 12000.0d, 0.9d, 0.3d, 0.15d, 1.0d, 0.28d), new StudioReverbPreset("Bright Plate", 2.2d, 0.4d, 8.0d, 0.8d, 0.9d, 250.0d, 16000.0d, 0.95d, 0.45d, 0.1d, 1.0d, 0.3d), new StudioReverbPreset("Concert Hall", 2.6d, 0.7d, 25.0d, 1.35d, 0.45d, 60.0d, 8000.0d, 0.85d, 0.35d, 0.4d, 1.0d, 0.32d), new StudioReverbPreset("Warm Hall", 3.2d, 0.75d, 30.0d, 1.6d, 0.3d, 50.0d, 6000.0d, 0.85d, 0.4d, 0.35d, 1.0d, 0.33d), new StudioReverbPreset("Arena", 4.5d, 1.0d, 70.0d, 1.3d, 0.4d, 60.0d, 7500.0d, 0.8d, 0.35d, 0.5d, 1.0d, 0.35d), new StudioReverbPreset("Cathedral", 6.5d, 0.95d, 45.0d, 1.5d, 0.35d, 40.0d, 7000.0d, 0.9d, 0.5d, 0.3d, 1.0d, 0.38d), new StudioReverbPreset("Dark Space", 8.0d, 0.9d, 60.0d, 1.8d, 0.2d, 40.0d, 4500.0d, 0.9d, 0.6d, 0.2d, 1.0d, 0.4d), new StudioReverbPreset("Infinite", 12.0d, 0.9d, 20.0d, 1.2d, 0.6d, 80.0d, 10000.0d, 1.0d, 0.7d, 0.1d, 1.0d, 0.4d)});
    }

    public StudioReverbPreset(String str, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12) {
        this.name = str;
        this.decay = d;
        this.size = d2;
        this.preDelayMS = d3;
        this.bassDecay = d4;
        this.trebleDecay = d5;
        this.lowCut = d6;
        this.highCut = d7;
        this.diffusion = d8;
        this.modulation = d9;
        this.early = d10;
        this.width = d11;
        this.mix = d12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StudioReverbPreset)) {
            return false;
        }
        StudioReverbPreset studioReverbPreset = (StudioReverbPreset) obj;
        return Intrinsics.areEqual(this.name, studioReverbPreset.name) && Double.compare(this.decay, studioReverbPreset.decay) == 0 && Double.compare(this.size, studioReverbPreset.size) == 0 && Double.compare(this.preDelayMS, studioReverbPreset.preDelayMS) == 0 && Double.compare(this.bassDecay, studioReverbPreset.bassDecay) == 0 && Double.compare(this.trebleDecay, studioReverbPreset.trebleDecay) == 0 && Double.compare(this.lowCut, studioReverbPreset.lowCut) == 0 && Double.compare(this.highCut, studioReverbPreset.highCut) == 0 && Double.compare(this.diffusion, studioReverbPreset.diffusion) == 0 && Double.compare(this.modulation, studioReverbPreset.modulation) == 0 && Double.compare(this.early, studioReverbPreset.early) == 0 && Double.compare(this.width, studioReverbPreset.width) == 0 && Double.compare(this.mix, studioReverbPreset.mix) == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return 0.5d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r9.equals("Warm Hall") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r9.equals("Ambience") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        if (r9.equals("Bright Plate") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001f, code lost:
    
        if (r9.equals("Concert Hall") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00b7, code lost:
    
        return 0.7d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r9.equals("Vocal Plate") == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double getPresence() {
        String str = this.name;
        switch (str.hashCode()) {
            case -1974575504:
                break;
            case -1919505131:
                if (str.equals("Drum Room")) {
                    return 0.45d;
                }
                return 0.6d;
            case -1891404930:
                if (str.equals("Chamber")) {
                    return 0.75d;
                }
                return 0.6d;
            case -1822047522:
                break;
            case -1420693540:
                if (str.equals("Dark Space")) {
                    return 0.75d;
                }
                return 0.6d;
            case -1130678124:
                if (str.equals("Small Room")) {
                    return 0.55d;
                }
                return 0.6d;
            case -641443092:
                if (str.equals("Cathedral")) {
                    return 0.85d;
                }
                return 0.6d;
            case 63525607:
                if (str.equals("Arena")) {
                    return 0.65d;
                }
                return 0.6d;
            case 167738612:
                break;
            case 237817396:
                str.equals("Infinite");
                return 0.6d;
            case 789007883:
                if (str.equals("Vocal Booth")) {
                    return 0.3d;
                }
                return 0.6d;
            case 801834347:
                break;
            case 853652915:
                break;
            default:
                return 0.6d;
        }
    }

    public final int hashCode() {
        return Double.hashCode(this.mix) + ErrorCode$EnumUnboxingLocalUtility.m(this.width, ErrorCode$EnumUnboxingLocalUtility.m(this.early, ErrorCode$EnumUnboxingLocalUtility.m(this.modulation, ErrorCode$EnumUnboxingLocalUtility.m(this.diffusion, ErrorCode$EnumUnboxingLocalUtility.m(this.highCut, ErrorCode$EnumUnboxingLocalUtility.m(this.lowCut, ErrorCode$EnumUnboxingLocalUtility.m(this.trebleDecay, ErrorCode$EnumUnboxingLocalUtility.m(this.bassDecay, ErrorCode$EnumUnboxingLocalUtility.m(this.preDelayMS, ErrorCode$EnumUnboxingLocalUtility.m(this.size, ErrorCode$EnumUnboxingLocalUtility.m(this.decay, this.name.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "StudioReverbPreset(name=" + this.name + ", decay=" + this.decay + ", size=" + this.size + ", preDelayMS=" + this.preDelayMS + ", bassDecay=" + this.bassDecay + ", trebleDecay=" + this.trebleDecay + ", lowCut=" + this.lowCut + ", highCut=" + this.highCut + ", diffusion=" + this.diffusion + ", modulation=" + this.modulation + ", early=" + this.early + ", width=" + this.width + ", mix=" + this.mix + ")";
    }
}
