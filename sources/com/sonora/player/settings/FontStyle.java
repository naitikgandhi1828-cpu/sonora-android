package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FontStyle {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ FontStyle[] $VALUES;
    public static final FontStyle standard;
    public final String label;
    public final int rawValue;

    static {
        FontStyle fontStyle = new FontStyle(0, 0, "standard", "Default");
        standard = fontStyle;
        FontStyle[] fontStyleArr = {fontStyle, new FontStyle(1, 1, "rounded", "Rounded"), new FontStyle(2, 2, "serif", "Serif"), new FontStyle(3, 3, "mono", "Mono")};
        $VALUES = fontStyleArr;
        $ENTRIES = new EnumEntriesList(fontStyleArr);
    }

    public FontStyle(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static FontStyle valueOf(String str) {
        return (FontStyle) Enum.valueOf(FontStyle.class, str);
    }

    public static FontStyle[] values() {
        return (FontStyle[]) $VALUES.clone();
    }
}
