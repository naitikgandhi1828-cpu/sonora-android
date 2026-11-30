package coil.decode;

import coil.util.Utils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.FileSystem;
import okio.JvmSystemFileSystem;

/* loaded from: classes.dex */
public final class SourceImageSource extends ResponseBody {
    public boolean isClosed;
    public final DurationKt metadata;
    public final BufferedSource source;

    public SourceImageSource(BufferedSource bufferedSource, DurationKt durationKt) {
        this.metadata = durationKt;
        this.source = bufferedSource;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.isClosed = true;
        BufferedSource bufferedSource = this.source;
        if (bufferedSource != null) {
            Utils.closeQuietly(bufferedSource);
        }
    }

    @Override // okhttp3.ResponseBody
    public final DurationKt getMetadata() {
        return this.metadata;
    }

    @Override // okhttp3.ResponseBody
    public final synchronized BufferedSource source() {
        BufferedSource bufferedSource;
        try {
            if (this.isClosed) {
                throw new IllegalStateException("closed");
            }
            bufferedSource = this.source;
            if (bufferedSource == null) {
                JvmSystemFileSystem jvmSystemFileSystem = FileSystem.SYSTEM;
                Intrinsics.checkNotNull(null);
                jvmSystemFileSystem.source(null);
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bufferedSource;
    }
}
