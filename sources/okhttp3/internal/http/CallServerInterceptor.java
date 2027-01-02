package okhttp3.internal.http;

import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.tasks.zzw;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Okio;
import okio.RealBufferedSink;
import okio.Sink;

/* loaded from: classes.dex */
public final class CallServerInterceptor implements Interceptor {
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0139 A[Catch: IOException -> 0x0151, TryCatch #2 {IOException -> 0x0151, blocks: (B:33:0x0115, B:36:0x0130, B:38:0x0139, B:39:0x013c, B:40:0x0154, B:42:0x0175, B:52:0x0192, B:55:0x019f, B:57:0x01b0, B:58:0x01ba, B:59:0x01c4, B:63:0x017f), top: B:32:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175 A[Catch: IOException -> 0x0151, TryCatch #2 {IOException -> 0x0151, blocks: (B:33:0x0115, B:36:0x0130, B:38:0x0139, B:39:0x013c, B:40:0x0154, B:42:0x0175, B:52:0x0192, B:55:0x019f, B:57:0x01b0, B:58:0x01ba, B:59:0x01c4, B:63:0x017f), top: B:32:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192 A[Catch: IOException -> 0x0151, TRY_ENTER, TryCatch #2 {IOException -> 0x0151, blocks: (B:33:0x0115, B:36:0x0130, B:38:0x0139, B:39:0x013c, B:40:0x0154, B:42:0x0175, B:52:0x0192, B:55:0x019f, B:57:0x01b0, B:58:0x01ba, B:59:0x01c4, B:63:0x017f), top: B:32:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019f A[Catch: IOException -> 0x0151, TryCatch #2 {IOException -> 0x0151, blocks: (B:33:0x0115, B:36:0x0130, B:38:0x0139, B:39:0x013c, B:40:0x0154, B:42:0x0175, B:52:0x0192, B:55:0x019f, B:57:0x01b0, B:58:0x01ba, B:59:0x01c4, B:63:0x017f), top: B:32:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cf  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(RealInterceptorChain realInterceptorChain) {
        Response.Builder builder;
        IOException iOException;
        Response.Builder builder2;
        IOException iOException2;
        int i;
        Response build;
        ResponseBody responseBody;
        IOException iOException3;
        Response.Builder builder3;
        boolean z;
        boolean z2;
        final long contentLength;
        final zzw zzwVar = (zzw) realInterceptorChain.exchange;
        Intrinsics.checkNotNull(zzwVar);
        RealCall call = (RealCall) zzwVar.zza;
        ExchangeCodec exchangeCodec = (ExchangeCodec) zzwVar.zzb;
        RealConnection realConnection = (RealConnection) zzwVar.zzf;
        Request request = (Request) realInterceptorChain.request;
        ImageLoaders imageLoaders = (ImageLoaders) request.body;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z3 = true;
        try {
            try {
                Intrinsics.checkNotNullParameter(call, "call");
                exchangeCodec.writeRequestHeaders(request);
            } catch (IOException e) {
                e = e;
            }
            try {
                if (!Dimension.permitsRequestBody((String) request.method) || imageLoaders == null) {
                    iOException3 = null;
                    call.messageDone$okhttp(zzwVar, true, false, null);
                    builder = null;
                } else {
                    try {
                        if ("100-continue".equalsIgnoreCase(((Headers) request.headers).get("Expect"))) {
                            try {
                                exchangeCodec.flushRequest();
                                Response.Builder readResponseHeaders = zzwVar.readResponseHeaders(true);
                                try {
                                    Intrinsics.checkNotNullParameter(call, "call");
                                    builder3 = readResponseHeaders;
                                    z = false;
                                } catch (IOException e2) {
                                    e = e2;
                                    builder = readResponseHeaders;
                                    if (e instanceof ConnectionShutdownException) {
                                    }
                                }
                            } catch (IOException e3) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                zzwVar.trackFailure(e3);
                                throw e3;
                            }
                        } else {
                            z = true;
                            builder3 = null;
                        }
                        try {
                            if (builder3 == null) {
                                try {
                                    ImageLoaders imageLoaders2 = (ImageLoaders) request.body;
                                    Intrinsics.checkNotNull(imageLoaders2);
                                    contentLength = imageLoaders2.contentLength();
                                    Intrinsics.checkNotNullParameter(call, "call");
                                    z2 = z;
                                } catch (IOException e4) {
                                    e = e4;
                                    z2 = z;
                                }
                                try {
                                    final Sink createRequestBody = exchangeCodec.createRequestBody(request, contentLength);
                                    builder = builder3;
                                    RealBufferedSink buffer = Okio.buffer(new ForwardingSink(zzwVar, createRequestBody, contentLength) { // from class: okhttp3.internal.connection.Exchange$RequestBodySink
                                        public long bytesReceived;
                                        public boolean closed;
                                        public boolean completed;
                                        public final long contentLength;
                                        public final /* synthetic */ zzw this$0;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(createRequestBody);
                                            Intrinsics.checkNotNullParameter(createRequestBody, "delegate");
                                            this.contentLength = contentLength;
                                        }

                                        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                                        public final void close() {
                                            if (this.closed) {
                                                return;
                                            }
                                            this.closed = true;
                                            long j = this.contentLength;
                                            if (j != -1 && this.bytesReceived != j) {
                                                throw new ProtocolException("unexpected end of stream");
                                            }
                                            try {
                                                super.close();
                                                complete$1(null);
                                            } catch (IOException e5) {
                                                throw complete$1(e5);
                                            }
                                        }

                                        public final IOException complete$1(IOException iOException4) {
                                            if (this.completed) {
                                                return iOException4;
                                            }
                                            this.completed = true;
                                            return this.this$0.bodyComplete(false, true, iOException4);
                                        }

                                        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
                                        public final void flush() {
                                            try {
                                                super.flush();
                                            } catch (IOException e5) {
                                                throw complete$1(e5);
                                            }
                                        }

                                        @Override // okio.ForwardingSink, okio.Sink
                                        public final void write(Buffer source, long j) {
                                            Intrinsics.checkNotNullParameter(source, "source");
                                            if (this.closed) {
                                                throw new IllegalStateException("closed");
                                            }
                                            long j2 = this.contentLength;
                                            if (j2 == -1 || this.bytesReceived + j <= j2) {
                                                try {
                                                    super.write(source, j);
                                                    this.bytesReceived += j;
                                                    return;
                                                } catch (IOException e5) {
                                                    throw complete$1(e5);
                                                }
                                            }
                                            throw new ProtocolException("expected " + j2 + " bytes but received " + (this.bytesReceived + j));
                                        }
                                    });
                                    imageLoaders.writeTo(buffer);
                                    buffer.close();
                                } catch (IOException e5) {
                                    e = e5;
                                    builder = builder3;
                                    z3 = z2;
                                    if (e instanceof ConnectionShutdownException) {
                                    }
                                }
                            } else {
                                z2 = z;
                                builder = builder3;
                                call.messageDone$okhttp(zzwVar, true, false, null);
                                if (realConnection.http2Connection == null) {
                                    z3 = false;
                                }
                                if (!z3) {
                                    exchangeCodec.getConnection().noNewExchanges$okhttp();
                                }
                            }
                            z3 = z2;
                            iOException3 = null;
                        } catch (IOException e6) {
                            e = e6;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        builder = null;
                        if (e instanceof ConnectionShutdownException) {
                        }
                    }
                }
                try {
                    exchangeCodec.finishRequest();
                    iOException = iOException3;
                } catch (IOException e8) {
                    try {
                        zzwVar.trackFailure(e8);
                        throw e8;
                    } catch (IOException e9) {
                        e = e9;
                        if (e instanceof ConnectionShutdownException) {
                            throw e;
                        }
                        if (!zzwVar.zzc) {
                            throw e;
                        }
                        iOException = e;
                        if (builder == null) {
                        }
                        builder2 = builder;
                        builder2.request = request;
                        builder2.handshake = realConnection.handshake;
                        builder2.sentRequestAtMillis = currentTimeMillis;
                        iOException2 = iOException;
                        builder2.receivedResponseAtMillis = System.currentTimeMillis();
                        Response build2 = builder2.build();
                        i = build2.code;
                        if (i != 100) {
                        }
                        Response.Builder readResponseHeaders2 = zzwVar.readResponseHeaders(false);
                        Intrinsics.checkNotNull(readResponseHeaders2);
                        if (z3) {
                        }
                        readResponseHeaders2.request = request;
                        readResponseHeaders2.handshake = realConnection.handshake;
                        readResponseHeaders2.sentRequestAtMillis = currentTimeMillis;
                        readResponseHeaders2.receivedResponseAtMillis = System.currentTimeMillis();
                        build2 = readResponseHeaders2.build();
                        i = build2.code;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Response.Builder newBuilder = build2.newBuilder();
                        newBuilder.body = zzwVar.openResponseBody(build2);
                        build = newBuilder.build();
                        if (!"close".equalsIgnoreCase(((Headers) build.request.headers).get("Connection"))) {
                        }
                        exchangeCodec.getConnection().noNewExchanges$okhttp();
                        if (i != 204) {
                        }
                        responseBody = build.body;
                        if ((responseBody == null ? responseBody.contentLength() : -1L) > 0) {
                        }
                        return build;
                    }
                }
            } catch (IOException e10) {
                e = e10;
                builder = null;
                if (e instanceof ConnectionShutdownException) {
                }
            }
            try {
                if (builder == null) {
                    try {
                        builder = zzwVar.readResponseHeaders(false);
                        Intrinsics.checkNotNull(builder);
                        if (z3) {
                            Intrinsics.checkNotNullParameter(call, "call");
                            builder2 = builder;
                            z3 = false;
                            builder2.request = request;
                            builder2.handshake = realConnection.handshake;
                            builder2.sentRequestAtMillis = currentTimeMillis;
                            iOException2 = iOException;
                            builder2.receivedResponseAtMillis = System.currentTimeMillis();
                            Response build22 = builder2.build();
                            i = build22.code;
                            if (i != 100) {
                                if (102 <= i && i < 200) {
                                }
                                Intrinsics.checkNotNullParameter(call, "call");
                                Response.Builder newBuilder2 = build22.newBuilder();
                                newBuilder2.body = zzwVar.openResponseBody(build22);
                                build = newBuilder2.build();
                                if (!"close".equalsIgnoreCase(((Headers) build.request.headers).get("Connection")) || "close".equalsIgnoreCase(Response.header$default("Connection", build))) {
                                    exchangeCodec.getConnection().noNewExchanges$okhttp();
                                }
                                if (i != 204 || i == 205) {
                                    responseBody = build.body;
                                    if ((responseBody == null ? responseBody.contentLength() : -1L) > 0) {
                                        StringBuilder sb = new StringBuilder("HTTP ");
                                        sb.append(i);
                                        sb.append(" had non-zero Content-Length: ");
                                        sb.append(responseBody != null ? Long.valueOf(responseBody.contentLength()) : null);
                                        throw new ProtocolException(sb.toString());
                                    }
                                }
                                return build;
                            }
                            Response.Builder readResponseHeaders22 = zzwVar.readResponseHeaders(false);
                            Intrinsics.checkNotNull(readResponseHeaders22);
                            if (z3) {
                                Intrinsics.checkNotNullParameter(call, "call");
                            }
                            readResponseHeaders22.request = request;
                            readResponseHeaders22.handshake = realConnection.handshake;
                            readResponseHeaders22.sentRequestAtMillis = currentTimeMillis;
                            readResponseHeaders22.receivedResponseAtMillis = System.currentTimeMillis();
                            build22 = readResponseHeaders22.build();
                            i = build22.code;
                            Intrinsics.checkNotNullParameter(call, "call");
                            Response.Builder newBuilder22 = build22.newBuilder();
                            newBuilder22.body = zzwVar.openResponseBody(build22);
                            build = newBuilder22.build();
                            if (!"close".equalsIgnoreCase(((Headers) build.request.headers).get("Connection"))) {
                            }
                            exchangeCodec.getConnection().noNewExchanges$okhttp();
                            if (i != 204) {
                            }
                            responseBody = build.body;
                            if ((responseBody == null ? responseBody.contentLength() : -1L) > 0) {
                            }
                            return build;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        iOException2 = iOException;
                        if (iOException2 != null) {
                        }
                    }
                }
                builder2.receivedResponseAtMillis = System.currentTimeMillis();
                Response build222 = builder2.build();
                i = build222.code;
                if (i != 100) {
                }
                Response.Builder readResponseHeaders222 = zzwVar.readResponseHeaders(false);
                Intrinsics.checkNotNull(readResponseHeaders222);
                if (z3) {
                }
                readResponseHeaders222.request = request;
                readResponseHeaders222.handshake = realConnection.handshake;
                readResponseHeaders222.sentRequestAtMillis = currentTimeMillis;
                readResponseHeaders222.receivedResponseAtMillis = System.currentTimeMillis();
                build222 = readResponseHeaders222.build();
                i = build222.code;
                Intrinsics.checkNotNullParameter(call, "call");
                Response.Builder newBuilder222 = build222.newBuilder();
                newBuilder222.body = zzwVar.openResponseBody(build222);
                build = newBuilder222.build();
                if (!"close".equalsIgnoreCase(((Headers) build.request.headers).get("Connection"))) {
                }
                exchangeCodec.getConnection().noNewExchanges$okhttp();
                if (i != 204) {
                }
                responseBody = build.body;
                if ((responseBody == null ? responseBody.contentLength() : -1L) > 0) {
                }
                return build;
            } catch (IOException e12) {
                e = e12;
                if (iOException2 != null) {
                    throw e;
                }
                IOException iOException4 = iOException2;
                ResultKt.addSuppressed(iOException4, e);
                throw iOException4;
            }
            builder2 = builder;
            builder2.request = request;
            builder2.handshake = realConnection.handshake;
            builder2.sentRequestAtMillis = currentTimeMillis;
            iOException2 = iOException;
        } catch (IOException e13) {
            Intrinsics.checkNotNullParameter(call, "call");
            zzwVar.trackFailure(e13);
            throw e13;
        }
    }
}
