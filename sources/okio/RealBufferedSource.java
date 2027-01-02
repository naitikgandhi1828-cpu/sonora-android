package okio;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes.dex */
public final class RealBufferedSource implements BufferedSource {
    public final Buffer bufferField;
    public boolean closed;
    public final Source source;

    public RealBufferedSource(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.bufferField = new Buffer();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.clear();
    }

    public final boolean exhausted() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        Buffer buffer = this.bufferField;
        return buffer.exhausted() && this.source.read(buffer, 8192L) == -1;
    }

    @Override // okio.BufferedSource
    public final Buffer getBuffer() {
        return this.bufferField;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x012b, code lost:
    
        throw new java.lang.IllegalArgumentException(("size=" + r6.size + " fromIndex=" + r4 + " toIndex=" + r2).toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long indexOf(byte b, long j, long j2) {
        long j3;
        Segment segment;
        RealBufferedSource realBufferedSource = this;
        long j4 = j2;
        if (realBufferedSource.closed) {
            throw new IllegalStateException("closed");
        }
        long j5 = 0;
        if (0 > j4) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j4, "fromIndex=0 toIndex=").toString());
        }
        while (true) {
            if (j5 >= j4) {
                j3 = -1;
                break;
            }
            Buffer buffer = realBufferedSource.bufferField;
            buffer.getClass();
            long j6 = 0;
            if (0 > j5 || j5 > j4) {
                break;
            }
            long j7 = buffer.size;
            long j8 = j4 > j7 ? j7 : j4;
            long j9 = -1;
            if (j5 != j8 && (segment = buffer.head) != null) {
                if (j7 - j5 >= j5) {
                    while (true) {
                        long j10 = (segment.limit - segment.pos) + j6;
                        if (j10 > j5) {
                            break;
                        }
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j6 = j10;
                    }
                    long j11 = j5;
                    while (true) {
                        if (j6 >= j8) {
                            break;
                        }
                        int min = (int) Math.min(segment.limit, (segment.pos + j8) - j6);
                        for (int i = (int) ((segment.pos + j11) - j6); i < min; i++) {
                            if (segment.data[i] == b) {
                                j9 = (i - segment.pos) + j6;
                                break;
                            }
                        }
                        j11 = (segment.limit - segment.pos) + j6;
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j6 = j11;
                    }
                } else {
                    while (j7 > j5) {
                        segment = segment.prev;
                        Intrinsics.checkNotNull(segment);
                        j7 -= segment.limit - segment.pos;
                    }
                    long j12 = j5;
                    while (true) {
                        if (j7 >= j8) {
                            break;
                        }
                        int min2 = (int) Math.min(segment.limit, (segment.pos + j8) - j7);
                        for (int i2 = (int) ((segment.pos + j12) - j7); i2 < min2; i2++) {
                            if (segment.data[i2] == b) {
                                j9 = (i2 - segment.pos) + j7;
                                break;
                            }
                        }
                        j12 = j7 + (segment.limit - segment.pos);
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j7 = j12;
                    }
                }
            }
            j3 = -1;
            if (j9 != -1) {
                return j9;
            }
            long j13 = buffer.size;
            if (j13 >= j2) {
                break;
            }
            realBufferedSource = this;
            if (realBufferedSource.source.read(buffer, 8192L) == -1) {
                break;
            }
            j5 = Math.max(j5, j13);
            j4 = j2;
        }
        return j3;
    }

    @Override // okio.BufferedSource
    public final InputStream inputStream() {
        return new Buffer$inputStream$1(this, 1);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.closed;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Buffer buffer = this.bufferField;
        if (buffer.size == 0 && this.source.read(buffer, 8192L) == -1) {
            return -1;
        }
        return buffer.read(sink);
    }

    @Override // okio.BufferedSource
    public final long readAll(RealBufferedSink realBufferedSink) {
        Buffer buffer;
        long j = 0;
        while (true) {
            buffer = this.bufferField;
            if (this.source.read(buffer, 8192L) == -1) {
                break;
            }
            long completeSegmentByteCount = buffer.completeSegmentByteCount();
            if (completeSegmentByteCount > 0) {
                j += completeSegmentByteCount;
                realBufferedSink.write(buffer, completeSegmentByteCount);
            }
        }
        long j2 = buffer.size;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        realBufferedSink.write(buffer, j2);
        return j3;
    }

    public final byte readByte() {
        require(1L);
        return this.bufferField.readByte();
    }

    @Override // okio.BufferedSource
    public final byte[] readByteArray() {
        Buffer buffer = this.bufferField;
        buffer.writeAll(this.source);
        return buffer.readByteArray(buffer.size);
    }

    public final ByteString readByteString(long j) {
        require(j);
        return this.bufferField.readByteString(j);
    }

    public final int readInt() {
        require(4L);
        return this.bufferField.readInt();
    }

    public final int readIntLe() {
        require(4L);
        int readInt = this.bufferField.readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    public final long readLongLe() {
        long j;
        require(8L);
        Buffer buffer = this.bufferField;
        if (buffer.size < 8) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.checkNotNull(segment);
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 8) {
            j = ((buffer.readInt() & 4294967295L) << 32) | (4294967295L & buffer.readInt());
        } else {
            byte[] bArr = segment.data;
            int i3 = i + 7;
            long j2 = ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
            int i4 = i + 8;
            long j3 = j2 | (bArr[i3] & 255);
            buffer.size -= 8;
            if (i4 == i2) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i4;
            }
            j = j3;
        }
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public final short readShort() {
        require(2L);
        return this.bufferField.readShort();
    }

    public final short readShortLe() {
        require(2L);
        return this.bufferField.readShortLe();
    }

    public final String readUtf8(long j) {
        require(j);
        Buffer buffer = this.bufferField;
        buffer.getClass();
        return buffer.readString(j, Charsets.UTF_8);
    }

    public final String readUtf8LineStrict(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "limit < 0: ").toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long indexOf = indexOf((byte) 10, 0L, j2);
        Buffer buffer = this.bufferField;
        if (indexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(buffer, indexOf);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && buffer.getByte(j2 - 1) == 13 && request(1 + j2) && buffer.getByte(j2) == 10) {
            return okio.internal.Buffer.readUtf8Line(buffer, j2);
        }
        Buffer buffer2 = new Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size, j) + " content=" + buffer2.readByteString(buffer2.size).hex() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final boolean request(long j) {
        Buffer buffer;
        if (j < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "byteCount < 0: ").toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            buffer = this.bufferField;
            if (buffer.size >= j) {
                return true;
            }
        } while (this.source.read(buffer, 8192L) != -1);
        return false;
    }

    public final void require(long j) {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    public final void skip(long j) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            Buffer buffer = this.bufferField;
            if (buffer.size == 0 && this.source.read(buffer, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, buffer.size);
            buffer.skip(min);
            j -= min;
        }
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.source.timeout();
    }

    public final String toString() {
        return "buffer(" + this.source + ')';
    }

    @Override // okio.Source
    public final long read(Buffer sink, long j) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j >= 0) {
            if (!this.closed) {
                Buffer buffer = this.bufferField;
                if (buffer.size == 0 && this.source.read(buffer, 8192L) == -1) {
                    return -1L;
                }
                return buffer.read(sink, Math.min(j, buffer.size));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "byteCount < 0: ").toString());
    }
}
