package com.sonora.player.ui.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SheetDetents {
    public static final /* synthetic */ SheetDetents[] $VALUES;
    public static final SheetDetents large;
    public static final SheetDetents medium;
    public static final SheetDetents mediumLarge;

    static {
        SheetDetents sheetDetents = new SheetDetents("large", 0);
        large = sheetDetents;
        SheetDetents sheetDetents2 = new SheetDetents("mediumLarge", 1);
        mediumLarge = sheetDetents2;
        SheetDetents sheetDetents3 = new SheetDetents("medium", 2);
        medium = sheetDetents3;
        $VALUES = new SheetDetents[]{sheetDetents, sheetDetents2, sheetDetents3, new SheetDetents("fitContent", 3)};
    }

    public static SheetDetents valueOf(String str) {
        return (SheetDetents) Enum.valueOf(SheetDetents.class, str);
    }

    public static SheetDetents[] values() {
        return (SheetDetents[]) $VALUES.clone();
    }
}
