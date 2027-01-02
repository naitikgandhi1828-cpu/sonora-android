package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SpatialPreset {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ SpatialPreset[] $VALUES;
    public static final SpatialPreset headphones;
    public final double amount;
    public final double crossfeed;
    public final double depth;
    public final double elevation;
    public final String label;
    public final double width;

    static {
        SpatialPreset spatialPreset = new SpatialPreset("subtle", 0, "Subtle", 35.0d, 1.1d, 35.0d, 20.0d, 15.0d);
        SpatialPreset spatialPreset2 = new SpatialPreset("headphones", 1, "Headphones", 55.0d, 1.15d, 55.0d, 30.0d, 25.0d);
        headphones = spatialPreset2;
        SpatialPreset[] spatialPresetArr = {spatialPreset, spatialPreset2, new SpatialPreset("wide", 2, "Wide", 70.0d, 1.6d, 40.0d, 45.0d, 35.0d), new SpatialPreset("concert", 3, "Concert Hall", 85.0d, 1.4d, 45.0d, 75.0d, 45.0d)};
        $VALUES = spatialPresetArr;
        $ENTRIES = new EnumEntriesList(spatialPresetArr);
    }

    public SpatialPreset(String str, int i, String str2, double d, double d2, double d3, double d4, double d5) {
        this.label = str2;
        this.amount = d;
        this.width = d2;
        this.crossfeed = d3;
        this.depth = d4;
        this.elevation = d5;
    }

    public static SpatialPreset valueOf(String str) {
        return (SpatialPreset) Enum.valueOf(SpatialPreset.class, str);
    }

    public static SpatialPreset[] values() {
        return (SpatialPreset[]) $VALUES.clone();
    }
}
