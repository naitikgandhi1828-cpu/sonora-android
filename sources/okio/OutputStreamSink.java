package okio;

import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OutputStreamSink implements Sink {
    public final /* synthetic */ int $r8$classId;
    public final Object out;
    public final Object timeout;

    public /* synthetic */ OutputStreamSink(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.out = obj;
        this.timeout = obj2;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((OutputStream) this.out).close();
                return;
            default:
                OutputStreamSink outputStreamSink = (OutputStreamSink) this.timeout;
                SocketAsyncTimeout socketAsyncTimeout = (SocketAsyncTimeout) this.out;
                socketAsyncTimeout.enter();
                try {
                    outputStreamSink.close();
                    if (socketAsyncTimeout.exit()) {
                        throw socketAsyncTimeout.newTimeoutException(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!socketAsyncTimeout.exit()) {
                        throw e;
                    }
                    throw socketAsyncTimeout.newTimeoutException(e);
                } finally {
                    socketAsyncTimeout.exit();
                }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((OutputStream) this.out).flush();
                return;
            default:
                OutputStreamSink outputStreamSink = (OutputStreamSink) this.timeout;
                SocketAsyncTimeout socketAsyncTimeout = (SocketAsyncTimeout) this.out;
                socketAsyncTimeout.enter();
                try {
                    outputStreamSink.flush();
                    if (socketAsyncTimeout.exit()) {
                        throw socketAsyncTimeout.newTimeoutException(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!socketAsyncTimeout.exit()) {
                        throw e;
                    }
                    throw socketAsyncTimeout.newTimeoutException(e);
                } finally {
                    socketAsyncTimeout.exit();
                }
        }
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return (Timeout) this.timeout;
            default:
                return (SocketAsyncTimeout) this.out;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "sink(" + ((OutputStream) this.out) + ')';
            default:
                return "AsyncTimeout.sink(" + ((OutputStreamSink) this.timeout) + ')';
        }
    }

    @Override // okio.Sink
    public final void write(Buffer source, long j) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(source, "source");
                Contexts.checkOffsetAndCount(source.size, 0L, j);
                while (j > 0) {
                    ((Timeout) this.timeout).throwIfReached();
                    Segment segment = source.head;
                    Intrinsics.checkNotNull(segment);
                    int min = (int) Math.min(j, segment.limit - segment.pos);
                    ((OutputStream) this.out).write(segment.data, segment.pos, min);
                    int i = segment.pos + min;
                    segment.pos = i;
                    long j2 = min;
                    j -= j2;
                    source.size -= j2;
                    if (i == segment.limit) {
                        source.head = segment.pop();
                        SegmentPool.recycle(segment);
                    }
                }
                return;
            default:
                Intrinsics.checkNotNullParameter(source, "source");
                Contexts.checkOffsetAndCount(source.size, 0L, j);
                while (true) {
                    long j3 = 0;
                    if (j <= 0) {
                        return;
                    }
                    Segment segment2 = source.head;
                    Intrinsics.checkNotNull(segment2);
                    while (true) {
                        if (j3 < 65536) {
                            j3 += segment2.limit - segment2.pos;
                            if (j3 >= j) {
                                j3 = j;
                            } else {
                                segment2 = segment2.next;
                                Intrinsics.checkNotNull(segment2);
                            }
                        }
                    }
                    OutputStreamSink outputStreamSink = (OutputStreamSink) this.timeout;
                    SocketAsyncTimeout socketAsyncTimeout = (SocketAsyncTimeout) this.out;
                    socketAsyncTimeout.enter();
                    try {
                        outputStreamSink.write(source, j3);
                        if (socketAsyncTimeout.exit()) {
                            throw socketAsyncTimeout.newTimeoutException(null);
                        }
                        j -= j3;
                    } catch (IOException e) {
                        if (!socketAsyncTimeout.exit()) {
                            throw e;
                        }
                        throw socketAsyncTimeout.newTimeoutException(e);
                    } finally {
                        socketAsyncTimeout.exit();
                    }
                }
        }
    }
}
