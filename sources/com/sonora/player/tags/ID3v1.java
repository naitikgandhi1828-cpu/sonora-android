package com.sonora.player.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.request.RequestService;
import coil.util.Bitmaps;
import com.google.common.base.Splitter;
import com.sonora.player.tags.ID3v1;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Address;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http1.HeadersReader;
import okhttp3.internal.http1.Http1ExchangeCodec$AbstractSource;
import okhttp3.internal.http1.Http1ExchangeCodec$FixedLengthSource;
import okhttp3.internal.http1.Http1ExchangeCodec$UnknownLengthSource;
import okio.Buffer;
import okio.ForwardingTimeout;
import okio.RealBufferedSink;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* loaded from: classes.dex */
public final class ID3v1 implements ExchangeCodec {
    public final Object album;
    public final Object artist;
    public Object comment;
    public int genre;
    public final Object title;
    public Object track;
    public final Object year;

    public ID3v1(Address address, RequestService routeDatabase, RealCall call) {
        List immutableListOf;
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        this.title = address;
        this.artist = routeDatabase;
        this.album = call;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.year = emptyList;
        this.comment = emptyList;
        this.track = new ArrayList();
        HttpUrl url = address.url;
        Intrinsics.checkNotNullParameter(url, "url");
        URI uri = url.uri();
        if (uri.getHost() == null) {
            immutableListOf = Util.immutableListOf(Proxy.NO_PROXY);
        } else {
            List<Proxy> select = address.proxySelector.select(uri);
            immutableListOf = (select == null || select.isEmpty()) ? Util.immutableListOf(Proxy.NO_PROXY) : Util.toImmutableList(select);
        }
        this.year = immutableListOf;
        this.genre = 0;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        Socket socket = ((RealConnection) this.artist).rawSocket;
        if (socket != null) {
            Util.closeQuietly(socket);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Sink createRequestBody(Request request, long j) {
        Intrinsics.checkNotNullParameter(request, "request");
        if ("chunked".equalsIgnoreCase(((Headers) request.headers).get("Transfer-Encoding"))) {
            if (this.genre == 1) {
                this.genre = 2;
                return new Sink() { // from class: okhttp3.internal.http1.Http1ExchangeCodec$ChunkedSink
                    public boolean closed;
                    public final ForwardingTimeout timeout;

                    {
                        this.timeout = new ForwardingTimeout(((RealBufferedSink) ID3v1.this.year).sink.timeout());
                    }

                    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                    public final synchronized void close() {
                        if (this.closed) {
                            return;
                        }
                        this.closed = true;
                        ((RealBufferedSink) ID3v1.this.year).writeUtf8("0\r\n\r\n");
                        ID3v1 iD3v1 = ID3v1.this;
                        ForwardingTimeout forwardingTimeout = this.timeout;
                        iD3v1.getClass();
                        Timeout timeout = forwardingTimeout.delegate;
                        forwardingTimeout.delegate = Timeout.NONE;
                        timeout.clearDeadline();
                        timeout.clearTimeout();
                        ID3v1.this.genre = 3;
                    }

                    @Override // okio.Sink, java.io.Flushable
                    public final synchronized void flush() {
                        if (this.closed) {
                            return;
                        }
                        ((RealBufferedSink) ID3v1.this.year).flush();
                    }

                    @Override // okio.Sink
                    public final Timeout timeout() {
                        return this.timeout;
                    }

                    @Override // okio.Sink
                    public final void write(Buffer source, long j2) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        if (this.closed) {
                            throw new IllegalStateException("closed");
                        }
                        if (j2 == 0) {
                            return;
                        }
                        ID3v1 iD3v1 = ID3v1.this;
                        RealBufferedSink realBufferedSink = (RealBufferedSink) iD3v1.year;
                        if (realBufferedSink.closed) {
                            throw new IllegalStateException("closed");
                        }
                        realBufferedSink.bufferField.writeHexadecimalUnsignedLong(j2);
                        realBufferedSink.emitCompleteSegments();
                        RealBufferedSink realBufferedSink2 = (RealBufferedSink) iD3v1.year;
                        realBufferedSink2.writeUtf8("\r\n");
                        realBufferedSink2.write(source, j2);
                        realBufferedSink2.writeUtf8("\r\n");
                    }
                };
            }
            throw new IllegalStateException(("state: " + this.genre).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.genre == 1) {
            this.genre = 2;
            return new Sink() { // from class: okhttp3.internal.http1.Http1ExchangeCodec$KnownLengthSink
                public boolean closed;
                public final ForwardingTimeout timeout;

                {
                    this.timeout = new ForwardingTimeout(((RealBufferedSink) ID3v1.this.year).sink.timeout());
                }

                @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    ID3v1 iD3v1 = ID3v1.this;
                    iD3v1.getClass();
                    ForwardingTimeout forwardingTimeout = this.timeout;
                    Timeout timeout = forwardingTimeout.delegate;
                    forwardingTimeout.delegate = Timeout.NONE;
                    timeout.clearDeadline();
                    timeout.clearTimeout();
                    iD3v1.genre = 3;
                }

                @Override // okio.Sink, java.io.Flushable
                public final void flush() {
                    if (this.closed) {
                        return;
                    }
                    ((RealBufferedSink) ID3v1.this.year).flush();
                }

                @Override // okio.Sink
                public final Timeout timeout() {
                    return this.timeout;
                }

                @Override // okio.Sink
                public final void write(Buffer source, long j2) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    if (this.closed) {
                        throw new IllegalStateException("closed");
                    }
                    Util.checkOffsetAndCount(source.size, 0L, j2);
                    ((RealBufferedSink) ID3v1.this.year).write(source, j2);
                }
            };
        }
        throw new IllegalStateException(("state: " + this.genre).toString());
    }

    public void fill(TagFields tagFields) {
        tagFields.title = TagFields.text(tagFields.title, (String) this.title);
        tagFields.artist = TagFields.text(tagFields.artist, (String) this.artist);
        tagFields.album = TagFields.text(tagFields.album, (String) this.album);
        tagFields.takeYear((String) this.year);
        tagFields.comment = TagFields.text(tagFields.comment, (String) this.comment);
        if (tagFields.trackNumber == null) {
            tagFields.trackNumber = (Integer) this.track;
        }
        tagFields.genre = TagFields.text(tagFields.genre, (String) CollectionsKt.getOrNull(this.genre, ID3.genres));
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        ((RealBufferedSink) this.year).flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() {
        ((RealBufferedSink) this.year).flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public RealConnection getConnection() {
        return (RealConnection) this.artist;
    }

    public boolean hasNext() {
        return this.genre < ((List) this.year).size() || !((ArrayList) this.track).isEmpty();
    }

    public Http1ExchangeCodec$FixedLengthSource newFixedLengthSource(long j) {
        if (this.genre == 4) {
            this.genre = 5;
            return new Http1ExchangeCodec$FixedLengthSource(this, j);
        }
        throw new IllegalStateException(("state: " + this.genre).toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Source openResponseBodySource(Response response) {
        if (!HttpHeaders.promisesBody(response)) {
            return newFixedLengthSource(0L);
        }
        if ("chunked".equalsIgnoreCase(Response.header$default("Transfer-Encoding", response))) {
            final HttpUrl httpUrl = (HttpUrl) response.request.url;
            if (this.genre == 4) {
                this.genre = 5;
                return new Http1ExchangeCodec$AbstractSource(this, httpUrl) { // from class: okhttp3.internal.http1.Http1ExchangeCodec$ChunkedSource
                    public long bytesRemainingInChunk;
                    public boolean hasMoreChunks;
                    public final /* synthetic */ ID3v1 this$0;
                    public final HttpUrl url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(httpUrl, "url");
                        this.this$0 = this;
                        this.url = httpUrl;
                        this.bytesRemainingInChunk = -1L;
                        this.hasMoreChunks = true;
                    }

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        if (this.closed) {
                            return;
                        }
                        if (this.hasMoreChunks && !Util.discard(this, TimeUnit.MILLISECONDS)) {
                            ((RealConnection) this.this$0.artist).noNewExchanges$okhttp();
                            responseBodyComplete();
                        }
                        this.closed = true;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:44:0x0076, code lost:
                    
                        if (r12 == 0) goto L37;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:61:0x0079, code lost:
                    
                        okio.Okio.checkRadix(16);
                        r1 = java.lang.Integer.toString(r7, 16);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:62:0x0092, code lost:
                    
                        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r1));
                     */
                    @Override // okhttp3.internal.http1.Http1ExchangeCodec$AbstractSource, okio.Source
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final long read(Buffer sink, long j) {
                        Buffer buffer;
                        long j2;
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        if (j < 0) {
                            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "byteCount < 0: ").toString());
                        }
                        if (this.closed) {
                            throw new IllegalStateException("closed");
                        }
                        if (!this.hasMoreChunks) {
                            return -1L;
                        }
                        long j3 = this.bytesRemainingInChunk;
                        ID3v1 iD3v1 = this.this$0;
                        if (j3 == 0 || j3 == -1) {
                            if (j3 != -1) {
                                ((RealBufferedSource) iD3v1.album).readUtf8LineStrict(Long.MAX_VALUE);
                            }
                            try {
                                RealBufferedSource realBufferedSource = (RealBufferedSource) iD3v1.album;
                                realBufferedSource.require(1L);
                                int i = 0;
                                while (true) {
                                    int i2 = i + 1;
                                    boolean request = realBufferedSource.request(i2);
                                    buffer = realBufferedSource.bufferField;
                                    if (!request) {
                                        break;
                                    }
                                    byte b = buffer.getByte(i);
                                    if ((b < 48 || b > 57) && ((b < 97 || b > 102) && (b < 65 || b > 70))) {
                                        break;
                                    }
                                    i = i2;
                                }
                                this.bytesRemainingInChunk = buffer.readHexadecimalUnsignedLong();
                                String obj = StringsKt.trim(((RealBufferedSource) iD3v1.album).readUtf8LineStrict(Long.MAX_VALUE)).toString();
                                if (this.bytesRemainingInChunk < 0 || (obj.length() > 0 && !StringsKt__StringsJVMKt.startsWith(obj, ";", false))) {
                                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + obj + '\"');
                                }
                                if (this.bytesRemainingInChunk == 0) {
                                    this.hasMoreChunks = false;
                                    iD3v1.track = ((HeadersReader) iD3v1.comment).readHeaders();
                                    OkHttpClient okHttpClient = (OkHttpClient) iD3v1.title;
                                    Intrinsics.checkNotNull(okHttpClient);
                                    Headers headers = (Headers) iD3v1.track;
                                    Intrinsics.checkNotNull(headers);
                                    HttpHeaders.receiveHeaders(okHttpClient.cookieJar, this.url, headers);
                                    responseBodyComplete();
                                }
                                if (!this.hasMoreChunks) {
                                    return -1L;
                                }
                                j2 = -1;
                            } catch (NumberFormatException e) {
                                throw new ProtocolException(e.getMessage());
                            }
                        } else {
                            j2 = -1;
                        }
                        long read = super.read(sink, Math.min(j, this.bytesRemainingInChunk));
                        if (read != j2) {
                            this.bytesRemainingInChunk -= read;
                            return read;
                        }
                        ((RealConnection) iD3v1.artist).noNewExchanges$okhttp();
                        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                        responseBodyComplete();
                        throw protocolException;
                    }
                };
            }
            throw new IllegalStateException(("state: " + this.genre).toString());
        }
        long headersContentLength = Util.headersContentLength(response);
        if (headersContentLength != -1) {
            return newFixedLengthSource(headersContentLength);
        }
        if (this.genre == 4) {
            this.genre = 5;
            ((RealConnection) this.artist).noNewExchanges$okhttp();
            return new Http1ExchangeCodec$UnknownLengthSource(this);
        }
        throw new IllegalStateException(("state: " + this.genre).toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Response.Builder readResponseHeaders(boolean z) {
        HeadersReader headersReader = (HeadersReader) this.comment;
        int i = this.genre;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.genre).toString());
        }
        try {
            String readUtf8LineStrict = ((RealBufferedSource) headersReader.source).readUtf8LineStrict(headersReader.headerLimit);
            headersReader.headerLimit -= readUtf8LineStrict.length();
            Splitter parse = Bitmaps.parse(readUtf8LineStrict);
            int i2 = parse.limit;
            Response.Builder builder = new Response.Builder();
            builder.protocol = (Protocol) parse.trimmer;
            builder.code = i2;
            builder.message = (String) parse.strategy;
            builder.headers = headersReader.readHeaders().newBuilder();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.genre = 3;
                return builder;
            }
            if (102 > i2 || i2 >= 200) {
                this.genre = 4;
                return builder;
            }
            this.genre = 3;
            return builder;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(((RealConnection) this.artist).route.address.url.redact()), e);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(Response response) {
        if (!HttpHeaders.promisesBody(response)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(Response.header$default("Transfer-Encoding", response))) {
            return -1L;
        }
        return Util.headersContentLength(response);
    }

    public void writeRequest(Headers headers, String requestLine) {
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        if (this.genre != 0) {
            throw new IllegalStateException(("state: " + this.genre).toString());
        }
        RealBufferedSink realBufferedSink = (RealBufferedSink) this.year;
        realBufferedSink.writeUtf8(requestLine);
        realBufferedSink.writeUtf8("\r\n");
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            realBufferedSink.writeUtf8(headers.name(i));
            realBufferedSink.writeUtf8(": ");
            realBufferedSink.writeUtf8(headers.value(i));
            realBufferedSink.writeUtf8("\r\n");
        }
        realBufferedSink.writeUtf8("\r\n");
        this.genre = 1;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Proxy.Type type = ((RealConnection) this.artist).route.proxy.type();
        Intrinsics.checkNotNullExpressionValue(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append((String) request.method);
        sb.append(' ');
        HttpUrl httpUrl = (HttpUrl) request.url;
        if (httpUrl.isHttps || type != Proxy.Type.HTTP) {
            String encodedPath = httpUrl.encodedPath();
            String encodedQuery = httpUrl.encodedQuery();
            if (encodedQuery != null) {
                encodedPath = encodedPath + '?' + encodedQuery;
            }
            sb.append(encodedPath);
        } else {
            sb.append(httpUrl);
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        writeRequest((Headers) request.headers, sb2);
    }

    public ID3v1(OkHttpClient okHttpClient, RealConnection connection, RealBufferedSource source, RealBufferedSink sink) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.title = okHttpClient;
        this.artist = connection;
        this.album = source;
        this.year = sink;
        this.comment = new HeadersReader(source);
    }

    public ID3v1(String title, String artist, String album, String year, String comment, Integer num, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(year, "year");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.year = year;
        this.comment = comment;
        this.track = num;
        this.genre = i;
    }
}
