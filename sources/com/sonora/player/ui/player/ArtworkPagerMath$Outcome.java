package com.sonora.player.ui.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ArtworkPagerMath$Outcome {
    public static final /* synthetic */ ArtworkPagerMath$Outcome[] $VALUES;
    public static final ArtworkPagerMath$Outcome next;
    public static final ArtworkPagerMath$Outcome previous;
    public static final ArtworkPagerMath$Outcome stay;

    static {
        ArtworkPagerMath$Outcome artworkPagerMath$Outcome = new ArtworkPagerMath$Outcome("next", 0);
        next = artworkPagerMath$Outcome;
        ArtworkPagerMath$Outcome artworkPagerMath$Outcome2 = new ArtworkPagerMath$Outcome("previous", 1);
        previous = artworkPagerMath$Outcome2;
        ArtworkPagerMath$Outcome artworkPagerMath$Outcome3 = new ArtworkPagerMath$Outcome("stay", 2);
        stay = artworkPagerMath$Outcome3;
        $VALUES = new ArtworkPagerMath$Outcome[]{artworkPagerMath$Outcome, artworkPagerMath$Outcome2, artworkPagerMath$Outcome3};
    }

    public static ArtworkPagerMath$Outcome valueOf(String str) {
        return (ArtworkPagerMath$Outcome) Enum.valueOf(ArtworkPagerMath$Outcome.class, str);
    }

    public static ArtworkPagerMath$Outcome[] values() {
        return (ArtworkPagerMath$Outcome[]) $VALUES.clone();
    }
}
