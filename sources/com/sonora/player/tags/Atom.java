package com.sonora.player.tags;

/* loaded from: classes.dex */
public final class Atom {
    public final int headerSize;
    public final long size;
    public final long start;
    public final String type;

    public Atom(String str, long j, int i, long j2) {
        this.type = str;
        this.start = j;
        this.headerSize = i;
        this.size = j2;
    }

    public final long getBodyStart() {
        return this.start + this.headerSize;
    }

    public final long getEnd() {
        return this.start + this.size;
    }
}
