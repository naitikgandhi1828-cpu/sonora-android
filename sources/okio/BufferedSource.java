package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;

/* loaded from: classes.dex */
public interface BufferedSource extends Source, ReadableByteChannel {
    Buffer getBuffer();

    InputStream inputStream();

    long readAll(RealBufferedSink realBufferedSink);

    byte[] readByteArray();

    boolean request(long j);
}
