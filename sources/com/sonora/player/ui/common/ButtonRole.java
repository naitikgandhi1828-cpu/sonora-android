package com.sonora.player.ui.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ButtonRole {
    public static final /* synthetic */ ButtonRole[] $VALUES;
    public static final ButtonRole cancel;
    public static final ButtonRole destructive;
    public static final ButtonRole normal;

    static {
        ButtonRole buttonRole = new ButtonRole("normal", 0);
        normal = buttonRole;
        ButtonRole buttonRole2 = new ButtonRole("destructive", 1);
        destructive = buttonRole2;
        ButtonRole buttonRole3 = new ButtonRole("cancel", 2);
        cancel = buttonRole3;
        $VALUES = new ButtonRole[]{buttonRole, buttonRole2, buttonRole3};
    }

    public static ButtonRole valueOf(String str) {
        return (ButtonRole) Enum.valueOf(ButtonRole.class, str);
    }

    public static ButtonRole[] values() {
        return (ButtonRole[]) $VALUES.clone();
    }
}
