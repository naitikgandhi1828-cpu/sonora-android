package com.sonora.player.ui.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ArtworkAnchorKind {
    public static final /* synthetic */ ArtworkAnchorKind[] $VALUES;
    public static final ArtworkAnchorKind mini;
    public static final ArtworkAnchorKind player;
    public static final ArtworkAnchorKind row;

    static {
        ArtworkAnchorKind artworkAnchorKind = new ArtworkAnchorKind("player", 0);
        player = artworkAnchorKind;
        ArtworkAnchorKind artworkAnchorKind2 = new ArtworkAnchorKind("mini", 1);
        mini = artworkAnchorKind2;
        ArtworkAnchorKind artworkAnchorKind3 = new ArtworkAnchorKind("row", 2);
        row = artworkAnchorKind3;
        $VALUES = new ArtworkAnchorKind[]{artworkAnchorKind, artworkAnchorKind2, artworkAnchorKind3};
    }

    public static ArtworkAnchorKind valueOf(String str) {
        return (ArtworkAnchorKind) Enum.valueOf(ArtworkAnchorKind.class, str);
    }

    public static ArtworkAnchorKind[] values() {
        return (ArtworkAnchorKind[]) $VALUES.clone();
    }
}
