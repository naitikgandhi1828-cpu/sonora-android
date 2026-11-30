package okio;

import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Buffer$inputStream$1 extends InputStream {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ BufferedSource this$0;

    public /* synthetic */ Buffer$inputStream$1(BufferedSource bufferedSource, int i) {
        this.$r8$classId = i;
        this.this$0 = bufferedSource;
    }

    private final void close$okio$Buffer$inputStream$1() {
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return (int) Math.min(((Buffer) this.this$0).size, Integer.MAX_VALUE);
            default:
                RealBufferedSource realBufferedSource = (RealBufferedSource) this.this$0;
                if (realBufferedSource.closed) {
                    throw new IOException("closed");
                }
                return (int) Math.min(realBufferedSource.bufferField.size, Integer.MAX_VALUE);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            default:
                ((RealBufferedSource) this.this$0).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Buffer buffer = (Buffer) this.this$0;
                if (buffer.size > 0) {
                    return buffer.readByte() & 255;
                }
                return -1;
            default:
                RealBufferedSource realBufferedSource = (RealBufferedSource) this.this$0;
                if (realBufferedSource.closed) {
                    throw new IOException("closed");
                }
                Buffer buffer2 = realBufferedSource.bufferField;
                if (buffer2.size == 0 && realBufferedSource.source.read(buffer2, 8192L) == -1) {
                    return -1;
                }
                return buffer2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((Buffer) this.this$0) + ".inputStream()";
            default:
                return ((RealBufferedSource) this.this$0) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] sink, int i, int i2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(sink, "sink");
                return ((Buffer) this.this$0).read(sink, i, i2);
            default:
                Intrinsics.checkNotNullParameter(sink, "data");
                RealBufferedSource realBufferedSource = (RealBufferedSource) this.this$0;
                if (!realBufferedSource.closed) {
                    Contexts.checkOffsetAndCount(sink.length, i, i2);
                    Buffer buffer = realBufferedSource.bufferField;
                    if (buffer.size == 0 && realBufferedSource.source.read(buffer, 8192L) == -1) {
                        return -1;
                    }
                    return buffer.read(sink, i, i2);
                }
                throw new IOException("closed");
        }
    }
}
