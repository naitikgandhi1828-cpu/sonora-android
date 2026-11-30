package coil.decode;

import coil.util.Utils;
import java.io.Closeable;
import kotlin.time.DurationKt;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final class FileImageSource extends ResponseBody {
    public final Closeable closeable;
    public final String diskCacheKey;
    public final Path file;
    public final FileSystem fileSystem;
    public boolean isClosed;
    public RealBufferedSource source;

    public FileImageSource(Path path, FileSystem fileSystem, String str, Closeable closeable) {
        this.file = path;
        this.fileSystem = fileSystem;
        this.diskCacheKey = str;
        this.closeable = closeable;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.isClosed = true;
            RealBufferedSource realBufferedSource = this.source;
            if (realBufferedSource != null) {
                Utils.closeQuietly(realBufferedSource);
            }
            Closeable closeable = this.closeable;
            if (closeable != null) {
                Utils.closeQuietly(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.ResponseBody
    public final DurationKt getMetadata() {
        return null;
    }

    @Override // okhttp3.ResponseBody
    public final synchronized BufferedSource source() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
        RealBufferedSource realBufferedSource = this.source;
        if (realBufferedSource != null) {
            return realBufferedSource;
        }
        RealBufferedSource buffer = Okio.buffer(this.fileSystem.source(this.file));
        this.source = buffer;
        return buffer;
    }
}
