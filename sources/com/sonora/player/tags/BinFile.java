package com.sonora.player.tags;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BinFile implements ByteSrc, Closeable {
    public final byte[] buffer;
    public int bufferLength;
    public long bufferStart;
    public final long length;
    public long position;
    public final RandomAccessFile raf;

    public final class Slice implements ByteSrc {
        public final long limit;
        public long position;
        public final long start;

        public Slice(long j, long j2) {
            this.start = j;
            this.limit = j2;
            this.position = j;
        }

        @Override // com.sonora.player.tags.ByteSrc
        public final long getLimit() {
            return this.limit;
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
                long j2 = this.position;
                if (j <= this.limit - j2) {
                    BinFile binFile = BinFile.this;
                    binFile.seek(j2);
                    byte[] read = binFile.read(i);
                    this.position += j;
                    return read;
                }
            }
            throw new EOFException("read past the end of the block");
        }

        @Override // com.sonora.player.tags.ByteSrc
        public final void seek(long j) {
            if (j < this.start || j > this.limit) {
                throw new EOFException("seek outside the block");
            }
            this.position = j;
        }

        @Override // com.sonora.player.tags.ForwardSrc
        public final void skip(long j) {
            seek(getPosition() + j);
        }
    }

    public BinFile(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        this.raf = randomAccessFile;
        this.length = randomAccessFile.length();
        this.buffer = new byte[16384];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.raf.close();
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final long getLimit() {
        return this.length;
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final long getPosition() {
        return this.position;
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final long getRemaining() {
        return getLimit() - getPosition();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if ((r4 + r2) <= (r11 + r19.bufferLength)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        java.lang.System.arraycopy(r13, (int) (r19.position - r19.bufferStart), r8, 0, r20);
     */
    @Override // com.sonora.player.tags.ForwardSrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] read(int i) {
        long j;
        if (i >= 0) {
            long j2 = i;
            long j3 = this.position;
            long j4 = this.length;
            if (j2 <= j4 - j3) {
                byte[] bArr = new byte[i];
                if (i == 0) {
                    return bArr;
                }
                RandomAccessFile randomAccessFile = this.raf;
                if (i <= 16384) {
                    long j5 = this.bufferStart;
                    byte[] bArr2 = this.buffer;
                    if (j3 >= j5) {
                        j = j2;
                    } else {
                        j = j2;
                    }
                    randomAccessFile.seek(j3);
                    long j6 = this.position;
                    this.bufferStart = j6;
                    this.bufferLength = 0;
                    int min = (int) Math.min(16384L, j4 - j6);
                    while (true) {
                        int i2 = this.bufferLength;
                        if (i2 >= min) {
                            break;
                        }
                        int read = randomAccessFile.read(bArr2, i2, min - i2);
                        if (read < 0) {
                            throw new EOFException("file ended early");
                        }
                        this.bufferLength += read;
                    }
                } else {
                    randomAccessFile.seek(j3);
                    randomAccessFile.readFully(bArr);
                    j = j2;
                }
                this.position += j;
                return bArr;
            }
        }
        throw new EOFException("read past the end of the file");
    }

    @Override // com.sonora.player.tags.ByteSrc
    public final void seek(long j) {
        if (j < 0 || j > this.length) {
            throw new EOFException("seek outside the file");
        }
        this.position = j;
    }

    @Override // com.sonora.player.tags.ForwardSrc
    public final void skip(long j) {
        seek(getPosition() + j);
    }

    public final Slice slice(long j, long j2) {
        if (j < 0 || j2 < j || j2 > this.length) {
            throw new EOFException("slice outside the file");
        }
        return new Slice(j, j2);
    }
}
