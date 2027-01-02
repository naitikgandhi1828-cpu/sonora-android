package okhttp3.internal.http1;

import com.sonora.player.tags.ID3v1;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;
import okio.ForwardingTimeout;
import okio.RealBufferedSource;
import okio.Source;
import okio.Timeout;

/* loaded from: classes.dex */
public abstract class Http1ExchangeCodec$AbstractSource implements Source {
    public boolean closed;
    public final /* synthetic */ ID3v1 this$0;
    public final ForwardingTimeout timeout;

    public Http1ExchangeCodec$AbstractSource(ID3v1 iD3v1) {
        this.this$0 = iD3v1;
        this.timeout = new ForwardingTimeout(((RealBufferedSource) iD3v1.album).source.timeout());
    }

    @Override // okio.Source
    public long read(Buffer sink, long j) {
        ID3v1 iD3v1 = this.this$0;
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            return ((RealBufferedSource) iD3v1.album).read(sink, j);
        } catch (IOException e) {
            ((RealConnection) iD3v1.artist).noNewExchanges$okhttp();
            this.responseBodyComplete();
            throw e;
        }
    }

    public final void responseBodyComplete() {
        ID3v1 iD3v1 = this.this$0;
        int i = iD3v1.genre;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + iD3v1.genre);
        }
        ForwardingTimeout forwardingTimeout = this.timeout;
        Timeout timeout = forwardingTimeout.delegate;
        forwardingTimeout.delegate = Timeout.NONE;
        timeout.clearDeadline();
        timeout.clearTimeout();
        iD3v1.genre = 6;
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.timeout;
    }
}
