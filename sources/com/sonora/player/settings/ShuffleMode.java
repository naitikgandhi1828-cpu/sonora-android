package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ShuffleMode {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ ShuffleMode[] $VALUES;
    public static final ShuffleMode albums;
    public static final ShuffleMode off;
    public static final ShuffleMode tracks;
    public final String label;
    public final int rawValue;

    static {
        ShuffleMode shuffleMode = new ShuffleMode(0, 0, "off", "Shuffle off");
        off = shuffleMode;
        ShuffleMode shuffleMode2 = new ShuffleMode(1, 1, "tracks", "Shuffle tracks");
        tracks = shuffleMode2;
        ShuffleMode shuffleMode3 = new ShuffleMode(2, 2, "albums", "Shuffle albums");
        albums = shuffleMode3;
        ShuffleMode[] shuffleModeArr = {shuffleMode, shuffleMode2, shuffleMode3};
        $VALUES = shuffleModeArr;
        $ENTRIES = new EnumEntriesList(shuffleModeArr);
    }

    public ShuffleMode(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static ShuffleMode valueOf(String str) {
        return (ShuffleMode) Enum.valueOf(ShuffleMode.class, str);
    }

    public static ShuffleMode[] values() {
        return (ShuffleMode[]) $VALUES.clone();
    }
}
