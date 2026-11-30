package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RepeatMode {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ RepeatMode[] $VALUES;
    public static final RepeatMode all;
    public static final RepeatMode off;
    public static final RepeatMode one;
    public static final RepeatMode stopAfterCurrent;
    public final String label;
    public final int rawValue;

    static {
        RepeatMode repeatMode = new RepeatMode(0, 0, "off", "Repeat off");
        off = repeatMode;
        RepeatMode repeatMode2 = new RepeatMode(1, 1, "all", "Repeat all");
        all = repeatMode2;
        RepeatMode repeatMode3 = new RepeatMode(2, 2, "one", "Repeat one");
        one = repeatMode3;
        RepeatMode repeatMode4 = new RepeatMode(3, 3, "stopAfterCurrent", "Stop after track");
        stopAfterCurrent = repeatMode4;
        RepeatMode[] repeatModeArr = {repeatMode, repeatMode2, repeatMode3, repeatMode4};
        $VALUES = repeatModeArr;
        $ENTRIES = new EnumEntriesList(repeatModeArr);
    }

    public RepeatMode(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static RepeatMode valueOf(String str) {
        return (RepeatMode) Enum.valueOf(RepeatMode.class, str);
    }

    public static RepeatMode[] values() {
        return (RepeatMode[]) $VALUES.clone();
    }
}
