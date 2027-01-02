package com.sonora.player.ui.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MiniPlayerMath$Swipe {
    public static final /* synthetic */ MiniPlayerMath$Swipe[] $VALUES;
    public static final MiniPlayerMath$Swipe next;
    public static final MiniPlayerMath$Swipe none;
    public static final MiniPlayerMath$Swipe open;
    public static final MiniPlayerMath$Swipe previous;

    static {
        MiniPlayerMath$Swipe miniPlayerMath$Swipe = new MiniPlayerMath$Swipe("open", 0);
        open = miniPlayerMath$Swipe;
        MiniPlayerMath$Swipe miniPlayerMath$Swipe2 = new MiniPlayerMath$Swipe("next", 1);
        next = miniPlayerMath$Swipe2;
        MiniPlayerMath$Swipe miniPlayerMath$Swipe3 = new MiniPlayerMath$Swipe("previous", 2);
        previous = miniPlayerMath$Swipe3;
        MiniPlayerMath$Swipe miniPlayerMath$Swipe4 = new MiniPlayerMath$Swipe("none", 3);
        none = miniPlayerMath$Swipe4;
        $VALUES = new MiniPlayerMath$Swipe[]{miniPlayerMath$Swipe, miniPlayerMath$Swipe2, miniPlayerMath$Swipe3, miniPlayerMath$Swipe4};
    }

    public static MiniPlayerMath$Swipe valueOf(String str) {
        return (MiniPlayerMath$Swipe) Enum.valueOf(MiniPlayerMath$Swipe.class, str);
    }

    public static MiniPlayerMath$Swipe[] values() {
        return (MiniPlayerMath$Swipe[]) $VALUES.clone();
    }
}
