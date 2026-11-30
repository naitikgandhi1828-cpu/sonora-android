package com.sonora.player.library;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ScanStats {
    public final long dateAdded;
    public final String id;
    public final Long lastPlayed;
    public final int playCount;
    public final int rating;

    public ScanStats(int i, Long l, int i2, String id, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.playCount = i;
        this.lastPlayed = l;
        this.rating = i2;
        this.id = id;
        this.dateAdded = j;
    }
}
