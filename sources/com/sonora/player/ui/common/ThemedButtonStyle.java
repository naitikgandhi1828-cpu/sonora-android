package com.sonora.player.ui.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ThemedButtonStyle {
    public static final /* synthetic */ ThemedButtonStyle[] $VALUES;
    public static final ThemedButtonStyle filled;
    public static final ThemedButtonStyle plain;
    public static final ThemedButtonStyle tinted;

    static {
        ThemedButtonStyle themedButtonStyle = new ThemedButtonStyle("filled", 0);
        filled = themedButtonStyle;
        ThemedButtonStyle themedButtonStyle2 = new ThemedButtonStyle("tinted", 1);
        tinted = themedButtonStyle2;
        ThemedButtonStyle themedButtonStyle3 = new ThemedButtonStyle("plain", 2);
        plain = themedButtonStyle3;
        $VALUES = new ThemedButtonStyle[]{themedButtonStyle, themedButtonStyle2, themedButtonStyle3};
    }

    public static ThemedButtonStyle valueOf(String str) {
        return (ThemedButtonStyle) Enum.valueOf(ThemedButtonStyle.class, str);
    }

    public static ThemedButtonStyle[] values() {
        return (ThemedButtonStyle[]) $VALUES.clone();
    }
}
