package com.sonora.player.tags;

import java.io.EOFException;
import kotlin.collections.ArraysKt;

/* loaded from: classes.dex */
public final class MemSrc implements ByteSrc {
    public final int base;
    public final byte[] bytes;
    public long position;
    public final int size;

    public MemSrc(byte[] bArr) {
        int length = bArr.length;
        this.bytes = bArr;
        this.base = 0;
        this.size = length;
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final long getLimit() {
        return this.size;
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final long getPosition() {
        return this.position;
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final long getRemaining() {
        return getLimit() - getPosition();
    }

    @Override // com.sonora.player.tags.ForwardSrc
    public final byte[] read(int i) {
        if (i >= 0) {
            long j = i;
            long j2 = this.size;
            long j3 = this.position;
            if (j <= j2 - j3) {
                int i2 = this.base + ((int) j3);
                this.position = j3 + j;
                return ArraysKt.copyOfRange(this.bytes, i2, i + i2);
            }
        }
        throw new EOFException("read past the end of the data");
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final void seek(long j) {
        if (j < 0 || j > this.size) {
            throw new EOFException("seek outside the data");
        }
        this.position = j;
    }

    @Override // com.sonora.player.tags.ForwardSrc
    public final void skip(long j) {
        seek(getPosition() + j);
    }
}
