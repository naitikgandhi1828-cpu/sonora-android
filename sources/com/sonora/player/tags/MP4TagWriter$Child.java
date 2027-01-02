package com.sonora.player.tags;

/* loaded from: classes.dex */
public final class MP4TagWriter$Child {
    public final int end;
    public final int headerSize;
    public final int start;
    public final String type;

    public MP4TagWriter$Child(String str, int i, int i2, int i3) {
        this.type = str;
        this.start = i;
        this.headerSize = i2;
        this.end = i3;
    }

    public final int getBodyStart() {
        return this.start + this.headerSize;
    }
}
