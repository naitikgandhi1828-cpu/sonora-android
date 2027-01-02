package okhttp3.internal.http;

import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.zzw;
import com.sonora.player.tags.ID3v1;
import com.sonora.player.tags.MP4TagWriter$Children;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.GzipSource;
import okio.Okio;

/* loaded from: classes.dex */
public final class BridgeInterceptor implements Interceptor {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object cookieJar;

    public BridgeInterceptor(HttpUrl.Companion cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    public static int retryAfter(Response response, int i) {
        String header$default = Response.header$default("Retry-After", response);
        if (header$default == null) {
            return i;
        }
        Pattern compile = Pattern.compile("\\d+");
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        if (!compile.matcher(header$default).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(header$default);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(header)");
        return valueOf.intValue();
    }

    public Request followUpRequest(Response response, zzw zzwVar) {
        String header$default;
        HttpUrl.Builder builder;
        RealConnection realConnection;
        Route route = (zzwVar == null || (realConnection = (RealConnection) zzwVar.zzf) == null) ? null : realConnection.route;
        int i = response.code;
        String str = (String) response.request.method;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((OkHttpClient) this.cookieJar).authenticator.getClass();
                return null;
            }
            if (i == 421) {
                if (zzwVar == null || Intrinsics.areEqual(((ExchangeFinder) zzwVar.zze).address.url.host, ((RealConnection) zzwVar.zzf).route.address.url.host)) {
                    return null;
                }
                RealConnection realConnection2 = (RealConnection) zzwVar.zzf;
                synchronized (realConnection2) {
                    realConnection2.noCoalescedConnections = true;
                }
                return response.request;
            }
            if (i == 503) {
                Response response2 = response.priorResponse;
                if ((response2 == null || response2.code != 503) && retryAfter(response, Integer.MAX_VALUE) == 0) {
                    return response.request;
                }
                return null;
            }
            if (i == 407) {
                Intrinsics.checkNotNull(route);
                if (route.proxy.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((OkHttpClient) this.cookieJar).proxyAuthenticator.getClass();
                return null;
            }
            if (i == 408) {
                if (!((OkHttpClient) this.cookieJar).retryOnConnectionFailure) {
                    return null;
                }
                Response response3 = response.priorResponse;
                if ((response3 == null || response3.code != 408) && retryAfter(response, 0) <= 0) {
                    return response.request;
                }
                return null;
            }
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        OkHttpClient okHttpClient = (OkHttpClient) this.cookieJar;
        if (!okHttpClient.followRedirects || (header$default = Response.header$default("Location", response)) == null) {
            return null;
        }
        Request request = response.request;
        HttpUrl httpUrl = (HttpUrl) request.url;
        httpUrl.getClass();
        try {
            builder = new HttpUrl.Builder();
            builder.parse$okhttp(httpUrl, header$default);
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        HttpUrl build = builder != null ? builder.build() : null;
        if (build == null) {
            return null;
        }
        if (!Intrinsics.areEqual(build.scheme, ((HttpUrl) request.url).scheme) && !okHttpClient.followSslRedirects) {
            return null;
        }
        Request.Builder newBuilder = request.newBuilder();
        if (Dimension.permitsRequestBody(str)) {
            boolean equals = str.equals("PROPFIND");
            int i2 = response.code;
            boolean z = equals || i2 == 308 || i2 == 307;
            if (str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                newBuilder.method(str, z ? (ImageLoaders) request.body : null);
            } else {
                newBuilder.method("GET", null);
            }
            if (!z) {
                ((Headers.Builder) newBuilder.headers).removeAll("Transfer-Encoding");
                ((Headers.Builder) newBuilder.headers).removeAll("Content-Length");
                ((Headers.Builder) newBuilder.headers).removeAll("Content-Type");
            }
        }
        if (!Util.canReuseConnectionFor((HttpUrl) request.url, build)) {
            ((Headers.Builder) newBuilder.headers).removeAll("Authorization");
        }
        newBuilder.url = build;
        return newBuilder.build();
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(RealInterceptorChain realInterceptorChain) {
        ResponseBody responseBody;
        List list;
        int i;
        SSLSocketFactory sSLSocketFactory;
        OkHostnameVerifier okHostnameVerifier;
        CertificatePinner certificatePinner;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Request request = (Request) realInterceptorChain.request;
                Request.Builder newBuilder = request.newBuilder();
                long j = -1;
                ImageLoaders imageLoaders = (ImageLoaders) request.body;
                if (imageLoaders != null) {
                    MediaType contentType = imageLoaders.contentType();
                    if (contentType != null) {
                        newBuilder.header("Content-Type", contentType.mediaType);
                    }
                    long contentLength = imageLoaders.contentLength();
                    if (contentLength != -1) {
                        newBuilder.header("Content-Length", String.valueOf(contentLength));
                        ((Headers.Builder) newBuilder.headers).removeAll("Transfer-Encoding");
                    } else {
                        newBuilder.header("Transfer-Encoding", "chunked");
                        ((Headers.Builder) newBuilder.headers).removeAll("Content-Length");
                    }
                }
                Headers headers = (Headers) request.headers;
                String str = headers.get("Host");
                boolean z = false;
                HttpUrl url = (HttpUrl) request.url;
                if (str == null) {
                    newBuilder.header("Host", Util.toHostHeader(url, false));
                }
                if (headers.get("Connection") == null) {
                    newBuilder.header("Connection", "Keep-Alive");
                }
                if (headers.get("Accept-Encoding") == null && headers.get("Range") == null) {
                    newBuilder.header("Accept-Encoding", "gzip");
                    z = true;
                }
                HttpUrl.Companion companion = (HttpUrl.Companion) this.cookieJar;
                companion.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                if (headers.get("User-Agent") == null) {
                    newBuilder.header("User-Agent", "okhttp/4.12.0");
                }
                Response proceed = realInterceptorChain.proceed(newBuilder.build());
                Headers headers2 = proceed.headers;
                HttpHeaders.receiveHeaders(companion, url, headers2);
                Response.Builder newBuilder2 = proceed.newBuilder();
                newBuilder2.request = request;
                if (z && "gzip".equalsIgnoreCase(Response.header$default("Content-Encoding", proceed)) && HttpHeaders.promisesBody(proceed) && (responseBody = proceed.body) != null) {
                    GzipSource gzipSource = new GzipSource(responseBody.source());
                    Headers.Builder newBuilder3 = headers2.newBuilder();
                    newBuilder3.removeAll("Content-Encoding");
                    newBuilder3.removeAll("Content-Length");
                    newBuilder2.headers = newBuilder3.build().newBuilder();
                    newBuilder2.body = new RealResponseBody(Response.header$default("Content-Type", proceed), j, Okio.buffer(gzipSource), 0);
                }
                return newBuilder2.build();
            default:
                Request request2 = (Request) realInterceptorChain.request;
                RealCall realCall = (RealCall) realInterceptorChain.call;
                List list2 = EmptyList.INSTANCE;
                Response response = null;
                int i2 = 0;
                Request request3 = request2;
                while (true) {
                    boolean z2 = true;
                    while (true) {
                        realCall.getClass();
                        Intrinsics.checkNotNullParameter(request3, "request");
                        if (realCall.interceptorScopedExchange != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (realCall) {
                            try {
                                if (realCall.responseBodyOpen) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (realCall.requestBodyOpen) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z2) {
                            RealConnectionPool realConnectionPool = realCall.connectionPool;
                            HttpUrl httpUrl = (HttpUrl) request3.url;
                            boolean z3 = httpUrl.isHttps;
                            OkHttpClient okHttpClient = realCall.client;
                            if (z3) {
                                SSLSocketFactory sSLSocketFactory2 = okHttpClient.sslSocketFactoryOrNull;
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                                OkHostnameVerifier okHostnameVerifier2 = okHttpClient.hostnameVerifier;
                                certificatePinner = okHttpClient.certificatePinner;
                                sSLSocketFactory = sSLSocketFactory2;
                                okHostnameVerifier = okHostnameVerifier2;
                            } else {
                                sSLSocketFactory = null;
                                okHostnameVerifier = null;
                                certificatePinner = null;
                            }
                            list = list2;
                            i = i2;
                            realCall.exchangeFinder = new ExchangeFinder(realConnectionPool, new Address(httpUrl.host, httpUrl.port, okHttpClient.dns, okHttpClient.socketFactory, sSLSocketFactory, okHostnameVerifier, certificatePinner, okHttpClient.proxyAuthenticator, okHttpClient.protocols, okHttpClient.connectionSpecs, okHttpClient.proxySelector), realCall);
                        } else {
                            list = list2;
                            i = i2;
                        }
                        try {
                            if (realCall.canceled) {
                                throw new IOException("Canceled");
                            }
                            try {
                                Response proceed2 = realInterceptorChain.proceed(request3);
                                if (response != null) {
                                    Response.Builder newBuilder4 = proceed2.newBuilder();
                                    Response.Builder newBuilder5 = response.newBuilder();
                                    newBuilder5.body = null;
                                    Response build = newBuilder5.build();
                                    if (build.body != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    newBuilder4.priorResponse = build;
                                    proceed2 = newBuilder4.build();
                                }
                                response = proceed2;
                                request3 = followUpRequest(response, realCall.interceptorScopedExchange);
                                if (request3 == null) {
                                    realCall.exitNetworkInterceptorExchange$okhttp(false);
                                    return response;
                                }
                                ResponseBody responseBody2 = response.body;
                                if (responseBody2 != null) {
                                    Util.closeQuietly(responseBody2);
                                }
                                i2 = i + 1;
                                if (i2 > 20) {
                                    throw new ProtocolException("Too many follow-up requests: " + i2);
                                }
                                realCall.exitNetworkInterceptorExchange$okhttp(true);
                                list2 = list;
                            } catch (IOException e) {
                                if (!recover(e, realCall, request3, !(e instanceof ConnectionShutdownException))) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        ResultKt.addSuppressed(e, (Exception) it.next());
                                    }
                                    throw e;
                                }
                                list2 = CollectionsKt.plus(e, list);
                                realCall.exitNetworkInterceptorExchange$okhttp(true);
                                i2 = i;
                                z2 = false;
                            } catch (RouteException e2) {
                                List list3 = list;
                                if (!recover(e2.lastConnectException, realCall, request3, false)) {
                                    IOException iOException = e2.firstConnectException;
                                    Intrinsics.checkNotNullParameter(iOException, "<this>");
                                    Iterator it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        ResultKt.addSuppressed(iOException, (Exception) it2.next());
                                    }
                                    throw iOException;
                                }
                                list2 = CollectionsKt.plus(e2.firstConnectException, list3);
                                realCall.exitNetworkInterceptorExchange$okhttp(true);
                                z2 = false;
                                i2 = i;
                            }
                        } catch (Throwable th2) {
                            realCall.exitNetworkInterceptorExchange$okhttp(true);
                            throw th2;
                        }
                    }
                }
        }
    }

    public boolean recover(IOException iOException, RealCall realCall, Request request, boolean z) {
        ID3v1 iD3v1;
        boolean hasNext;
        RealConnection realConnection;
        if (!((OkHttpClient) this.cookieJar).retryOnConnectionFailure) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        ExchangeFinder exchangeFinder = realCall.exchangeFinder;
        Intrinsics.checkNotNull(exchangeFinder);
        int i = exchangeFinder.refusedStreamCount;
        if (i == 0 && exchangeFinder.connectionShutdownCount == 0 && exchangeFinder.otherFailureCount == 0) {
            hasNext = false;
        } else {
            if (exchangeFinder.nextRouteToTry == null) {
                Route route = null;
                if (i <= 1 && exchangeFinder.connectionShutdownCount <= 1 && exchangeFinder.otherFailureCount <= 0 && (realConnection = exchangeFinder.call.connection) != null) {
                    synchronized (realConnection) {
                        if (realConnection.routeFailureCount == 0) {
                            if (Util.canReuseConnectionFor(realConnection.route.address.url, exchangeFinder.address.url)) {
                                route = realConnection.route;
                            }
                        }
                    }
                }
                if (route != null) {
                    exchangeFinder.nextRouteToTry = route;
                } else {
                    MP4TagWriter$Children mP4TagWriter$Children = exchangeFinder.routeSelection;
                    if ((mP4TagWriter$Children == null || !mP4TagWriter$Children.hasNext()) && (iD3v1 = exchangeFinder.routeSelector) != null) {
                        hasNext = iD3v1.hasNext();
                    }
                }
            }
            hasNext = true;
        }
        return hasNext;
    }

    public BridgeInterceptor(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.cookieJar = client;
    }
}
