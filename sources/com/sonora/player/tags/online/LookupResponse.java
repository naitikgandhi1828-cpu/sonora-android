package com.sonora.player.tags.online;

/* loaded from: classes.dex */
public final class LookupResponse {
    public final byte[] body;
    public final int status;

    public LookupResponse(int i, byte[] bArr) {
        this.status = i;
        this.body = bArr;
    }
}
