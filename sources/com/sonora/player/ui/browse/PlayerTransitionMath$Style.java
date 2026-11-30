package com.sonora.player.ui.browse;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlayerTransitionMath$Style {
    public static final /* synthetic */ PlayerTransitionMath$Style[] $VALUES;
    public static final PlayerTransitionMath$Style fade;
    public static final PlayerTransitionMath$Style fly;
    public static final PlayerTransitionMath$Style instant;

    static {
        PlayerTransitionMath$Style playerTransitionMath$Style = new PlayerTransitionMath$Style("fly", 0);
        fly = playerTransitionMath$Style;
        PlayerTransitionMath$Style playerTransitionMath$Style2 = new PlayerTransitionMath$Style("fade", 1);
        fade = playerTransitionMath$Style2;
        PlayerTransitionMath$Style playerTransitionMath$Style3 = new PlayerTransitionMath$Style("instant", 2);
        instant = playerTransitionMath$Style3;
        $VALUES = new PlayerTransitionMath$Style[]{playerTransitionMath$Style, playerTransitionMath$Style2, playerTransitionMath$Style3};
    }

    public static PlayerTransitionMath$Style valueOf(String str) {
        return (PlayerTransitionMath$Style) Enum.valueOf(PlayerTransitionMath$Style.class, str);
    }

    public static PlayerTransitionMath$Style[] values() {
        return (PlayerTransitionMath$Style[]) $VALUES.clone();
    }
}
