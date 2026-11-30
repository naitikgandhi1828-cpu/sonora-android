package com.sonora.player.tags;

/* loaded from: classes.dex */
public final class ID3TagWriter$Frame {
    public final byte[] body;
    public final int flag1;
    public final int flag2;
    public final String id;

    public ID3TagWriter$Frame(String str, byte[] bArr, int i, int i2) {
        this.id = str;
        this.body = bArr;
        this.flag1 = i;
        this.flag2 = i2;
    }
}
