package okhttp3.internal.http1;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.tags.ID3v1;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;

/* loaded from: classes.dex */
public final class Http1ExchangeCodec$FixedLengthSource extends Http1ExchangeCodec$AbstractSource {
    public long bytesRemaining;
    public final /* synthetic */ ID3v1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http1ExchangeCodec$FixedLengthSource(ID3v1 iD3v1, long j) {
        super(iD3v1);
        this.this$0 = iD3v1;
        this.bytesRemaining = j;
        if (j == 0) {
            responseBodyComplete();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.closed) {
            return;
        }
        if (this.bytesRemaining != 0 && !Util.discard(this, TimeUnit.MILLISECONDS)) {
            ((RealConnection) this.this$0.artist).noNewExchanges$okhttp();
            responseBodyComplete();
        }
        this.closed = true;
    }

    @Override // okhttp3.internal.http1.Http1ExchangeCodec$AbstractSource, okio.Source
    public final long read(Buffer sink, long j) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "byteCount < 0: ").toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        long j2 = this.bytesRemaining;
        if (j2 == 0) {
            return -1L;
        }
        long read = super.read(sink, Math.min(j2, j));
        if (read == -1) {
            ((RealConnection) this.this$0.artist).noNewExchanges$okhttp();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw protocolException;
        }
        long j3 = this.bytesRemaining - read;
        this.bytesRemaining = j3;
        if (j3 == 0) {
            responseBodyComplete();
        }
        return read;
    }
}
