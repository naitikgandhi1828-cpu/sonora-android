package com.sonora.player.tags;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import kotlin.io.FileSystemException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OggPackets implements ForwardSrc {
    public final BinFile file;
    public int segmentIndex;
    public int segmentLeft;
    public long serial = -1;
    public byte[] segments = new byte[0];
    public int segmentSize = 255;
    public long position = 0;

    public OggPackets(BinFile binFile) {
        this.file = binFile;
        if (!loadPage()) {
            throw new EOFException("empty Ogg file");
        }
    }

    public final boolean advance() {
        while (this.segmentLeft == 0) {
            if (this.segmentSize < 255) {
                return false;
            }
            int i = this.segmentIndex;
            byte[] bArr = this.segments;
            if (i < bArr.length) {
                this.segmentIndex = i + 1;
                int i2 = bArr[i] & 255;
                this.segmentSize = i2;
                this.segmentLeft = i2;
            } else if (!loadPage()) {
                throw new EOFException("Ogg file ends inside a packet");
            }
        }
        return true;
    }

    public final boolean loadPage() {
        while (true) {
            BinFile binFile = this.file;
            long j = binFile.length;
            long j2 = this.position;
            if (j - j2 < 27) {
                return false;
            }
            binFile.seek(j2);
            byte[] read = binFile.read(27);
            if (!BytesKt.hasAscii(0, "OggS", read)) {
                throw new FileSystemException("lost track of the Ogg pages");
            }
            long u32le = BytesKt.u32le(14, read);
            byte[] read2 = binFile.read(BytesKt.u8(26, read));
            long j3 = 0;
            for (byte b : read2) {
                j3 += b & 255;
            }
            long j4 = binFile.position;
            if (this.serial < 0) {
                this.serial = u32le;
            }
            if (u32le == this.serial) {
                this.segments = read2;
                this.segmentIndex = 0;
                this.position = j4;
                return true;
            }
            this.position = j4 + j3;
        }
    }

    public final void nextPacket() {
        while (advance()) {
            this.position += this.segmentLeft;
            this.segmentLeft = 0;
        }
        this.segmentSize = 255;
    }

    @Override // com.sonora.player.tags.ForwardSrc
    public final byte[] read(int i) {
        if (i > 1048576) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1048576);
            while (i > 0) {
                byte[] read = read(Math.min(i, 262144));
                byteArrayOutputStream.write(read);
                i -= read.length;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            if (!advance()) {
                throw new EOFException("read past the end of an Ogg packet");
            }
            int min = Math.min(i - i2, this.segmentLeft);
            long j = this.position;
            BinFile binFile = this.file;
            binFile.seek(j);
            System.arraycopy(binFile.read(min), 0, bArr, i2, min);
            this.position += min;
            this.segmentLeft -= min;
            i2 += min;
        }
        return bArr;
    }

    @Override // com.sonora.player.tags.ForwardSrc
    public final void skip(long j) {
        while (j > 0) {
            if (!advance()) {
                throw new EOFException("skip past the end of an Ogg packet");
            }
            int min = (int) Math.min(j, this.segmentLeft);
            long j2 = min;
            this.position += j2;
            this.segmentLeft -= min;
            j -= j2;
        }
    }
}
