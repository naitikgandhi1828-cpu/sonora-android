package com.sonora.player.audio;

/* loaded from: classes.dex */
public final class CrossfadeTiming$Plan {
    public final boolean alongside;
    public final long cueAt;
    public final long rollAt;
    public final long swapAt;

    public CrossfadeTiming$Plan(long j, long j2, long j3, boolean z) {
        this.rollAt = j;
        this.cueAt = j2;
        this.swapAt = j3;
        this.alongside = z;
    }
}
