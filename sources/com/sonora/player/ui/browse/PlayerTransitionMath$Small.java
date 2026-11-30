package com.sonora.player.ui.browse;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlayerTransitionMath$Small {
    public static final /* synthetic */ PlayerTransitionMath$Small[] $VALUES;
    public static final PlayerTransitionMath$Small mini;
    public static final PlayerTransitionMath$Small none;
    public static final PlayerTransitionMath$Small row;

    static {
        PlayerTransitionMath$Small playerTransitionMath$Small = new PlayerTransitionMath$Small("row", 0);
        row = playerTransitionMath$Small;
        PlayerTransitionMath$Small playerTransitionMath$Small2 = new PlayerTransitionMath$Small("mini", 1);
        mini = playerTransitionMath$Small2;
        PlayerTransitionMath$Small playerTransitionMath$Small3 = new PlayerTransitionMath$Small("none", 2);
        none = playerTransitionMath$Small3;
        $VALUES = new PlayerTransitionMath$Small[]{playerTransitionMath$Small, playerTransitionMath$Small2, playerTransitionMath$Small3};
    }

    public static PlayerTransitionMath$Small valueOf(String str) {
        return (PlayerTransitionMath$Small) Enum.valueOf(PlayerTransitionMath$Small.class, str);
    }

    public static PlayerTransitionMath$Small[] values() {
        return (PlayerTransitionMath$Small[]) $VALUES.clone();
    }
}
