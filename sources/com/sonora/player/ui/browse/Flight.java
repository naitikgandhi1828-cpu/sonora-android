package com.sonora.player.ui.browse;

import com.sonora.player.ui.common.ArtworkAnchor;

/* loaded from: classes.dex */
public final class Flight {
    public final float[] bigBox;
    public final float bigCorner;
    public final long origin;
    public final ArtworkAnchor small;
    public final float[] smallBox;
    public final float smallCorner;
    public final float smallScrim;
    public final boolean vinyl;

    public Flight(ArtworkAnchor artworkAnchor, float[] fArr, float[] fArr2, float f, float f2, float f3, boolean z, long j) {
        this.small = artworkAnchor;
        this.smallBox = fArr;
        this.bigBox = fArr2;
        this.smallCorner = f;
        this.smallScrim = f2;
        this.bigCorner = f3;
        this.vinyl = z;
        this.origin = j;
    }
}
