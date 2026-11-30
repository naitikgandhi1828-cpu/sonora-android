package okio;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InflaterSource implements Source {
    public int bufferBytesHeldByInflater;
    public boolean closed;
    public final Inflater inflater;
    public final RealBufferedSource source;

    public InflaterSource(RealBufferedSource realBufferedSource, Inflater inflater) {
        this.source = realBufferedSource;
        this.inflater = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[SYNTHETIC] */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long read(Buffer sink, long j) {
        long j2;
        Intrinsics.checkNotNullParameter(sink, "sink");
        while (j >= 0) {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            RealBufferedSource realBufferedSource = this.source;
            Inflater inflater = this.inflater;
            if (j != 0) {
                try {
                    Segment writableSegment$okio = sink.writableSegment$okio(1);
                    int min = (int) Math.min(j, 8192 - writableSegment$okio.limit);
                    if (inflater.needsInput() && !realBufferedSource.exhausted()) {
                        Segment segment = realBufferedSource.bufferField.head;
                        Intrinsics.checkNotNull(segment);
                        int i = segment.limit;
                        int i2 = segment.pos;
                        int i3 = i - i2;
                        this.bufferBytesHeldByInflater = i3;
                        inflater.setInput(segment.data, i2, i3);
                    }
                    int inflate = inflater.inflate(writableSegment$okio.data, writableSegment$okio.limit, min);
                    int i4 = this.bufferBytesHeldByInflater;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.bufferBytesHeldByInflater -= remaining;
                        realBufferedSource.skip(remaining);
                    }
                    if (inflate > 0) {
                        writableSegment$okio.limit += inflate;
                        j2 = inflate;
                        sink.size += j2;
                        if (j2 <= 0) {
                            return j2;
                        }
                        if (inflater.finished() || inflater.needsDictionary()) {
                            return -1L;
                        }
                        if (realBufferedSource.exhausted()) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else if (writableSegment$okio.pos == writableSegment$okio.limit) {
                        sink.head = writableSegment$okio.pop();
                        SegmentPool.recycle(writableSegment$okio);
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            j2 = 0;
            if (j2 <= 0) {
            }
        }
        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "byteCount < 0: ").toString());
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.source.source.timeout();
    }
}
