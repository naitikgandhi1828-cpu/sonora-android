package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ArtworkShape {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ ArtworkShape[] $VALUES;
    public static final ArtworkShape rounded;
    public static final ArtworkShape square;
    public static final ArtworkShape vinyl;
    public final String label;
    public final int rawValue;

    static {
        ArtworkShape artworkShape = new ArtworkShape(0, 0, "rounded", "Rounded");
        rounded = artworkShape;
        ArtworkShape artworkShape2 = new ArtworkShape(1, 1, "square", "Square");
        square = artworkShape2;
        ArtworkShape artworkShape3 = new ArtworkShape(2, 2, "circle", "Circle");
        ArtworkShape artworkShape4 = new ArtworkShape(3, 3, "vinyl", "Vinyl Record");
        vinyl = artworkShape4;
        ArtworkShape[] artworkShapeArr = {artworkShape, artworkShape2, artworkShape3, artworkShape4};
        $VALUES = artworkShapeArr;
        $ENTRIES = new EnumEntriesList(artworkShapeArr);
    }

    public ArtworkShape(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static ArtworkShape valueOf(String str) {
        return (ArtworkShape) Enum.valueOf(ArtworkShape.class, str);
    }

    public static ArtworkShape[] values() {
        return (ArtworkShape[]) $VALUES.clone();
    }
}
