package okhttp3.internal.connection;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import coil.request.RequestService;
import coil.size.Dimension;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.sonora.player.tags.ID3v1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.serialization.json.internal.JsonTreeReader;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionSpec;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue$execute$1;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec$FixedLengthSource;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.Buffer;
import okio.ByteString;
import okio.Okio;
import okio.RealBufferedSink;
import okio.RealBufferedSource;
import okio.Segment;
import okio.Timeout;

/* loaded from: classes.dex */
public final class RealConnection extends Http2Connection.Listener {
    public int allocationLimit;
    public final ArrayList calls;
    public Handshake handshake;
    public Http2Connection http2Connection;
    public long idleAtNs;
    public boolean noCoalescedConnections;
    public boolean noNewExchanges;
    public Protocol protocol;
    public Socket rawSocket;
    public int refusedStreamCount;
    public final Route route;
    public int routeFailureCount;
    public RealBufferedSink sink;
    public Socket socket;
    public RealBufferedSource source;
    public int successCount;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RealConnection(RealConnectionPool connectionPool, Route route) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        this.route = route;
        this.allocationLimit = 1;
        this.calls = new ArrayList();
        this.idleAtNs = Long.MAX_VALUE;
    }

    public static void connectFailed$okhttp(OkHttpClient client, Route failedRoute, IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.proxy.type() != Proxy.Type.DIRECT) {
            Address address = failedRoute.address;
            address.proxySelector.connectFailed(address.url.uri(), failedRoute.proxy.address(), failure);
        }
        RequestService requestService = client.routeDatabase;
        synchronized (requestService) {
            ((LinkedHashSet) requestService.systemCallbacks).add(failedRoute);
        }
    }

    public final void connect(int i, int i2, int i3, boolean z, RealCall call) {
        Route route;
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.protocol != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.route.address.connectionSpecs;
        JsonTreeReader jsonTreeReader = new JsonTreeReader(list);
        Address address = this.route.address;
        if (address.sslSocketFactory == null) {
            if (!list.contains(ConnectionSpec.CLEARTEXT)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.route.address.url.host;
            Platform platform = Platform.platform;
            if (!Platform.platform.isCleartextTrafficPermitted(str)) {
                throw new RouteException(new UnknownServiceException(Scale$$ExternalSyntheticOutline0.m("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (address.protocols.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        do {
            try {
                Route route2 = this.route;
                if (route2.address.sslSocketFactory != null && route2.proxy.type() == Proxy.Type.HTTP) {
                    connectTunnel(i, i2, i3, call);
                    if (this.rawSocket == null) {
                        route = this.route;
                        if (route.address.sslSocketFactory == null && route.proxy.type() == Proxy.Type.HTTP && this.rawSocket == null) {
                            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.idleAtNs = System.nanoTime();
                        return;
                    }
                } else {
                    connectSocket(i, i2, call);
                }
                establishProtocol(jsonTreeReader, call);
                InetSocketAddress inetSocketAddress = this.route.socketAddress;
                Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
                route = this.route;
                if (route.address.sslSocketFactory == null) {
                }
                this.idleAtNs = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.socket;
                if (socket != null) {
                    Util.closeQuietly(socket);
                }
                Socket socket2 = this.rawSocket;
                if (socket2 != null) {
                    Util.closeQuietly(socket2);
                }
                this.socket = null;
                this.rawSocket = null;
                this.source = null;
                this.sink = null;
                this.handshake = null;
                this.protocol = null;
                this.http2Connection = null;
                this.allocationLimit = 1;
                InetSocketAddress inetSocketAddress2 = this.route.socketAddress;
                Intrinsics.checkNotNullParameter(inetSocketAddress2, "inetSocketAddress");
                if (routeException == null) {
                    routeException = new RouteException(e);
                } else {
                    ResultKt.addSuppressed(routeException.firstConnectException, e);
                    routeException.lastConnectException = e;
                }
                if (!z) {
                    throw routeException;
                }
                jsonTreeReader.trailingCommaAllowed = true;
                if (!jsonTreeReader.isLenient) {
                    throw routeException;
                }
                if (e instanceof ProtocolException) {
                    throw routeException;
                }
                if (e instanceof InterruptedIOException) {
                    throw routeException;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw routeException;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw routeException;
                }
            }
        } while (e instanceof SSLException);
        throw routeException;
    }

    public final void connectSocket(int i, int i2, RealCall call) {
        Socket createSocket;
        Route route = this.route;
        Proxy proxy = route.proxy;
        Address address = route.address;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            createSocket = address.socketFactory.createSocket();
            Intrinsics.checkNotNull(createSocket);
        } else {
            createSocket = new Socket(proxy);
        }
        this.rawSocket = createSocket;
        InetSocketAddress inetSocketAddress = this.route.socketAddress;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        createSocket.setSoTimeout(i2);
        try {
            Platform platform = Platform.platform;
            Platform.platform.connectSocket(createSocket, this.route.socketAddress, i);
            try {
                this.source = Okio.buffer(Okio.source(createSocket));
                this.sink = Okio.buffer(Okio.sink(createSocket));
            } catch (NullPointerException e) {
                if (Intrinsics.areEqual(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.route.socketAddress);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void connectTunnel(int i, int i2, int i3, RealCall realCall) {
        Request.Builder builder = new Request.Builder();
        Route route = this.route;
        HttpUrl url = route.address.url;
        Intrinsics.checkNotNullParameter(url, "url");
        builder.url = url;
        builder.method("CONNECT", null);
        Address address = route.address;
        builder.header("Host", Util.toHostHeader(address.url, true));
        builder.header("Proxy-Connection", "Keep-Alive");
        builder.header("User-Agent", "okhttp/4.12.0");
        Request build = builder.build();
        Headers.Builder builder2 = new Headers.Builder(0);
        Contexts.checkName("Proxy-Authenticate");
        Contexts.checkValue("OkHttp-Preemptive", "Proxy-Authenticate");
        builder2.removeAll("Proxy-Authenticate");
        builder2.addLenient$okhttp("Proxy-Authenticate", "OkHttp-Preemptive");
        builder2.build();
        address.proxyAuthenticator.getClass();
        connectSocket(i, i2, realCall);
        String str = "CONNECT " + Util.toHostHeader((HttpUrl) build.url, true) + " HTTP/1.1";
        RealBufferedSource realBufferedSource = this.source;
        Intrinsics.checkNotNull(realBufferedSource);
        RealBufferedSink realBufferedSink = this.sink;
        Intrinsics.checkNotNull(realBufferedSink);
        ID3v1 iD3v1 = new ID3v1(null, this, realBufferedSource, realBufferedSink);
        Timeout timeout = realBufferedSource.source.timeout();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(j, timeUnit);
        realBufferedSink.sink.timeout().timeout(i3, timeUnit);
        iD3v1.writeRequest((Headers) build.headers, str);
        iD3v1.finishRequest();
        Response.Builder readResponseHeaders = iD3v1.readResponseHeaders(false);
        Intrinsics.checkNotNull(readResponseHeaders);
        readResponseHeaders.request = build;
        Response build2 = readResponseHeaders.build();
        long headersContentLength = Util.headersContentLength(build2);
        if (headersContentLength != -1) {
            Http1ExchangeCodec$FixedLengthSource newFixedLengthSource = iD3v1.newFixedLengthSource(headersContentLength);
            Util.skipAll(newFixedLengthSource, Integer.MAX_VALUE, timeUnit);
            newFixedLengthSource.close();
        }
        int i4 = build2.code;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(Scale$$ExternalSyntheticOutline0.m("Unexpected response code for CONNECT: ", i4));
            }
            address.proxyAuthenticator.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!realBufferedSource.bufferField.exhausted() || !realBufferedSink.bufferField.exhausted()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void establishProtocol(JsonTreeReader jsonTreeReader, RealCall call) {
        SSLSocket sSLSocket;
        Address address = this.route.address;
        SSLSocketFactory sSLSocketFactory = address.sslSocketFactory;
        Protocol protocol = Protocol.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = address.protocols;
            Protocol protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(protocol2)) {
                this.socket = this.rawSocket;
                this.protocol = protocol;
                return;
            } else {
                this.socket = this.rawSocket;
                this.protocol = protocol2;
                startHttp2();
                return;
            }
        }
        Intrinsics.checkNotNullParameter(call, "call");
        Address address2 = this.route.address;
        SSLSocketFactory sSLSocketFactory2 = address2.sslSocketFactory;
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            Intrinsics.checkNotNull(sSLSocketFactory2);
            Socket socket = this.rawSocket;
            HttpUrl httpUrl = address2.url;
            Socket createSocket = sSLSocketFactory2.createSocket(socket, httpUrl.host, httpUrl.port, true);
            Intrinsics.checkNotNull(createSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            sSLSocket = (SSLSocket) createSocket;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ConnectionSpec configureSecureSocket = jsonTreeReader.configureSecureSocket(sSLSocket);
            if (configureSecureSocket.supportsTlsExtensions) {
                Platform platform = Platform.platform;
                Platform.platform.configureTlsExtensions(sSLSocket, address2.url.host, address2.protocols);
            }
            sSLSocket.startHandshake();
            SSLSession sslSocketSession = sSLSocket.getSession();
            Intrinsics.checkNotNullExpressionValue(sslSocketSession, "sslSocketSession");
            Handshake handshake = Collections.get(sslSocketSession);
            HostnameVerifier hostnameVerifier = address2.hostnameVerifier;
            Intrinsics.checkNotNull(hostnameVerifier);
            if (!hostnameVerifier.verify(address2.url.host, sslSocketSession)) {
                List peerCertificates = handshake.peerCertificates();
                if (peerCertificates.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + address2.url.host + " not verified (no certificates)");
                }
                Object obj = peerCertificates.get(0);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(address2.url.host);
                sb.append(" not verified:\n              |    certificate: ");
                CertificatePinner certificatePinner = CertificatePinner.DEFAULT;
                sb.append(Dimension.pin(x509Certificate));
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(CollectionsKt.plus((Collection) OkHostnameVerifier.getSubjectAltNames(x509Certificate, 7), (Iterable) OkHostnameVerifier.getSubjectAltNames(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(StringsKt__IndentKt.trimMargin$default(sb.toString()));
            }
            CertificatePinner certificatePinner2 = address2.certificatePinner;
            Intrinsics.checkNotNull(certificatePinner2);
            this.handshake = new Handshake(handshake.tlsVersion, handshake.cipherSuite, handshake.localCertificates, new NodeCoordinator$drawBlock$1.AnonymousClass1(certificatePinner2, handshake, address2, 10));
            String hostname = address2.url.host;
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            Iterator it = certificatePinner2.pins.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            if (configureSecureSocket.supportsTlsExtensions) {
                Platform platform2 = Platform.platform;
                str = Platform.platform.getSelectedProtocol(sSLSocket);
            }
            this.socket = sSLSocket;
            this.source = Okio.buffer(Okio.source(sSLSocket));
            this.sink = Okio.buffer(Okio.sink(sSLSocket));
            if (str != null) {
                protocol = Lifecycles.get(str);
            }
            this.protocol = protocol;
            Platform platform3 = Platform.platform;
            Platform.platform.afterHandshake(sSLSocket);
            if (this.protocol == Protocol.HTTP_2) {
                startHttp2();
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                Platform platform4 = Platform.platform;
                Platform.platform.afterHandshake(sSLSocket2);
            }
            if (sSLSocket2 != null) {
                Util.closeQuietly((Socket) sSLSocket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ab, code lost:
    
        if (okhttp3.internal.tls.OkHostnameVerifier.verify(r1, (java.security.cert.X509Certificate) r11) != false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isEligible$okhttp(Address address, ArrayList arrayList) {
        Handshake handshake;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        if (this.calls.size() < this.allocationLimit && !this.noNewExchanges) {
            Route route = this.route;
            if (!route.address.equalsNonHost$okhttp(address)) {
                return false;
            }
            HttpUrl httpUrl = address.url;
            String str = httpUrl.host;
            Address address2 = route.address;
            if (Intrinsics.areEqual(str, address2.url.host)) {
                return true;
            }
            if (this.http2Connection != null && arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Route route2 = (Route) it.next();
                    Proxy.Type type = route2.proxy.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && route.proxy.type() == type2) {
                        if (Intrinsics.areEqual(route.socketAddress, route2.socketAddress)) {
                            if (address.hostnameVerifier != OkHostnameVerifier.INSTANCE) {
                                return false;
                            }
                            byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                            HttpUrl httpUrl2 = address2.url;
                            if (httpUrl.port == httpUrl2.port) {
                                String str2 = httpUrl2.host;
                                String hostname = httpUrl.host;
                                if (!Intrinsics.areEqual(hostname, str2)) {
                                    if (!this.noCoalescedConnections && (handshake = this.handshake) != null) {
                                        List peerCertificates = handshake.peerCertificates();
                                        if (!peerCertificates.isEmpty()) {
                                            Object obj = peerCertificates.get(0);
                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                        }
                                    }
                                }
                                try {
                                    CertificatePinner certificatePinner = address.certificatePinner;
                                    Intrinsics.checkNotNull(certificatePinner);
                                    Handshake handshake2 = this.handshake;
                                    Intrinsics.checkNotNull(handshake2);
                                    List peerCertificates2 = handshake2.peerCertificates();
                                    Intrinsics.checkNotNullParameter(hostname, "hostname");
                                    Intrinsics.checkNotNullParameter(peerCertificates2, "peerCertificates");
                                    Iterator it2 = certificatePinner.pins.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    it2.next().getClass();
                                    throw new ClassCastException();
                                } catch (SSLPeerUnverifiedException unused) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean isHealthy(boolean z) {
        long j;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        long nanoTime = System.nanoTime();
        Socket socket = this.rawSocket;
        Intrinsics.checkNotNull(socket);
        Socket socket2 = this.socket;
        Intrinsics.checkNotNull(socket2);
        RealBufferedSource realBufferedSource = this.source;
        Intrinsics.checkNotNull(realBufferedSource);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            synchronized (http2Connection) {
                if (http2Connection.isShutdown) {
                    return false;
                }
                if (http2Connection.degradedPongsReceived < http2Connection.degradedPingsSent) {
                    if (nanoTime >= http2Connection.degradedPongDeadlineNs) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = nanoTime - this.idleAtNs;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z2 = !realBufferedSource.exhausted();
                socket2.setSoTimeout(soTimeout);
                return z2;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final ExchangeCodec newCodec$okhttp(OkHttpClient client, RealInterceptorChain realInterceptorChain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Socket socket = this.socket;
        Intrinsics.checkNotNull(socket);
        RealBufferedSource realBufferedSource = this.source;
        Intrinsics.checkNotNull(realBufferedSource);
        RealBufferedSink realBufferedSink = this.sink;
        Intrinsics.checkNotNull(realBufferedSink);
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(client, this, realInterceptorChain, http2Connection);
        }
        int i = realInterceptorChain.readTimeoutMillis;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        realBufferedSource.source.timeout().timeout(i, timeUnit);
        realBufferedSink.sink.timeout().timeout(realInterceptorChain.writeTimeoutMillis, timeUnit);
        return new ID3v1(client, this, realBufferedSource, realBufferedSink);
    }

    public final synchronized void noNewExchanges$okhttp() {
        this.noNewExchanges = true;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final synchronized void onSettings(Http2Connection connection, Settings settings) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.allocationLimit = (settings.set & 16) != 0 ? settings.values[4] : Integer.MAX_VALUE;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void onStream(Http2Stream http2Stream) {
        http2Stream.close(8, null);
    }

    public final void startHttp2() {
        Socket socket = this.socket;
        Intrinsics.checkNotNull(socket);
        RealBufferedSource realBufferedSource = this.source;
        Intrinsics.checkNotNull(realBufferedSource);
        RealBufferedSink realBufferedSink = this.sink;
        Intrinsics.checkNotNull(realBufferedSink);
        socket.setSoTimeout(0);
        TaskRunner taskRunner = TaskRunner.INSTANCE;
        Request request = new Request(taskRunner);
        String peerName = this.route.address.url.host;
        Intrinsics.checkNotNullParameter(peerName, "peerName");
        request.headers = socket;
        String str = Util.okHttpName + ' ' + peerName;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        request.method = str;
        request.body = realBufferedSource;
        request.tags = realBufferedSink;
        request.lazyCacheControl = this;
        Http2Connection http2Connection = new Http2Connection(request);
        this.http2Connection = http2Connection;
        Settings settings = Http2Connection.DEFAULT_SETTINGS;
        this.allocationLimit = (settings.set & 16) != 0 ? settings.values[4] : Integer.MAX_VALUE;
        Http2Writer http2Writer = http2Connection.writer;
        synchronized (http2Writer) {
            try {
                if (http2Writer.closed) {
                    throw new IOException("closed");
                }
                Logger logger = Http2Writer.logger;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Util.format(">> CONNECTION " + Http2.CONNECTION_PREFACE.hex(), new Object[0]));
                }
                RealBufferedSink realBufferedSink2 = http2Writer.sink;
                ByteString byteString = Http2.CONNECTION_PREFACE;
                realBufferedSink2.getClass();
                Intrinsics.checkNotNullParameter(byteString, "byteString");
                if (realBufferedSink2.closed) {
                    throw new IllegalStateException("closed");
                }
                realBufferedSink2.bufferField.write(byteString);
                realBufferedSink2.emitCompleteSegments();
                http2Writer.sink.flush();
            } finally {
            }
        }
        Http2Writer http2Writer2 = http2Connection.writer;
        Settings settings2 = http2Connection.okHttpSettings;
        synchronized (http2Writer2) {
            try {
                Intrinsics.checkNotNullParameter(settings2, "settings");
                if (http2Writer2.closed) {
                    throw new IOException("closed");
                }
                http2Writer2.frameHeader(0, Integer.bitCount(settings2.set) * 6, 4, 0);
                int i = 0;
                while (i < 10) {
                    boolean z = true;
                    if (((1 << i) & settings2.set) == 0) {
                        z = false;
                    }
                    if (z) {
                        int i2 = i != 4 ? i != 7 ? i : 4 : 3;
                        RealBufferedSink realBufferedSink3 = http2Writer2.sink;
                        if (realBufferedSink3.closed) {
                            throw new IllegalStateException("closed");
                        }
                        Buffer buffer = realBufferedSink3.bufferField;
                        Segment writableSegment$okio = buffer.writableSegment$okio(2);
                        int i3 = writableSegment$okio.limit;
                        byte[] bArr = writableSegment$okio.data;
                        bArr[i3] = (byte) ((i2 >>> 8) & 255);
                        bArr[i3 + 1] = (byte) (i2 & 255);
                        writableSegment$okio.limit = i3 + 2;
                        buffer.size += 2;
                        realBufferedSink3.emitCompleteSegments();
                        http2Writer2.sink.writeInt(settings2.values[i]);
                    }
                    i++;
                }
                http2Writer2.sink.flush();
            } finally {
            }
        }
        if (http2Connection.okHttpSettings.getInitialWindowSize() != 65535) {
            http2Connection.writer.windowUpdate(r15 - 65535, 0);
        }
        taskRunner.newQueue().schedule(new TaskQueue$execute$1(http2Connection.connectionName, http2Connection.readerRunnable, 0), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        Route route = this.route;
        sb.append(route.address.url.host);
        sb.append(':');
        sb.append(route.address.url.port);
        sb.append(", proxy=");
        sb.append(route.proxy);
        sb.append(" hostAddress=");
        sb.append(route.socketAddress);
        sb.append(" cipherSuite=");
        Handshake handshake = this.handshake;
        if (handshake == null || (obj = handshake.cipherSuite) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }
}
