package okhttp3.internal.connection;

import coil.request.RequestService;
import coil.size.Dimension;
import com.sonora.player.tags.ID3v1;
import com.sonora.player.tags.MP4TagWriter$Children;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes.dex */
public final class ExchangeFinder {
    public final Address address;
    public final RealCall call;
    public final RealConnectionPool connectionPool;
    public int connectionShutdownCount;
    public Route nextRouteToTry;
    public int otherFailureCount;
    public int refusedStreamCount;
    public MP4TagWriter$Children routeSelection;
    public ID3v1 routeSelector;

    public ExchangeFinder(RealConnectionPool connectionPool, Address address, RealCall call) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(call, "call");
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RealConnection findHealthyConnection(int i, int i2, int i3, boolean z, boolean z2) {
        ArrayList arrayList;
        String hostName;
        int i4;
        List list;
        boolean contains;
        RequestService requestService;
        Socket releaseConnectionNoEvents$okhttp;
        while (!this.call.canceled) {
            RealConnection realConnection = this.call.connection;
            if (realConnection != null) {
                synchronized (realConnection) {
                    try {
                        if (!realConnection.noNewExchanges && sameHostAndPort(realConnection.route.address.url)) {
                            releaseConnectionNoEvents$okhttp = null;
                        }
                        releaseConnectionNoEvents$okhttp = this.call.releaseConnectionNoEvents$okhttp();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.call.connection != null) {
                    if (releaseConnectionNoEvents$okhttp != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!realConnection.isHealthy(z2)) {
                        return realConnection;
                    }
                    realConnection.noNewExchanges$okhttp();
                    if (this.nextRouteToTry == null) {
                        MP4TagWriter$Children mP4TagWriter$Children = this.routeSelection;
                        if (mP4TagWriter$Children != null ? mP4TagWriter$Children.hasNext() : true) {
                            continue;
                        } else {
                            ID3v1 iD3v1 = this.routeSelector;
                            if (!(iD3v1 != null ? iD3v1.hasNext() : true)) {
                                throw new IOException("exhausted all routes");
                            }
                        }
                    }
                } else {
                    if (releaseConnectionNoEvents$okhttp != null) {
                        Util.closeQuietly(releaseConnectionNoEvents$okhttp);
                    }
                    RealCall call = this.call;
                    Intrinsics.checkNotNullParameter(call, "call");
                }
            }
            this.refusedStreamCount = 0;
            this.connectionShutdownCount = 0;
            this.otherFailureCount = 0;
            if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, null, false)) {
                realConnection = this.call.connection;
                Intrinsics.checkNotNull(realConnection);
                RealCall call2 = this.call;
                Intrinsics.checkNotNullParameter(call2, "call");
            } else {
                Route route = this.nextRouteToTry;
                try {
                    if (route != null) {
                        this.nextRouteToTry = null;
                    } else {
                        MP4TagWriter$Children mP4TagWriter$Children2 = this.routeSelection;
                        if (mP4TagWriter$Children2 == null || !mP4TagWriter$Children2.hasNext()) {
                            ID3v1 iD3v12 = this.routeSelector;
                            if (iD3v12 == null) {
                                Address address = this.address;
                                RealCall realCall = this.call;
                                iD3v12 = new ID3v1(address, realCall.client.routeDatabase, realCall);
                                this.routeSelector = iD3v12;
                            }
                            if (!iD3v12.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            arrayList = new ArrayList();
                            while (iD3v12.genre < ((List) iD3v12.year).size()) {
                                boolean z3 = iD3v12.genre < ((List) iD3v12.year).size();
                                Address address2 = (Address) iD3v12.title;
                                if (!z3) {
                                    throw new SocketException("No route to " + address2.url.host + "; exhausted proxy configurations: " + ((List) iD3v12.year));
                                }
                                List list2 = (List) iD3v12.year;
                                int i5 = iD3v12.genre;
                                iD3v12.genre = i5 + 1;
                                Proxy proxy = (Proxy) list2.get(i5);
                                ArrayList arrayList2 = new ArrayList();
                                iD3v12.comment = arrayList2;
                                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                    HttpUrl httpUrl = address2.url;
                                    hostName = httpUrl.host;
                                    i4 = httpUrl.port;
                                } else {
                                    SocketAddress proxyAddress = proxy.address();
                                    if (!(proxyAddress instanceof InetSocketAddress)) {
                                        throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
                                    }
                                    Intrinsics.checkNotNullExpressionValue(proxyAddress, "proxyAddress");
                                    InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
                                    Intrinsics.checkNotNullParameter(inetSocketAddress, "<this>");
                                    InetAddress address3 = inetSocketAddress.getAddress();
                                    if (address3 == null) {
                                        hostName = inetSocketAddress.getHostName();
                                        Intrinsics.checkNotNullExpressionValue(hostName, "hostName");
                                    } else {
                                        hostName = address3.getHostAddress();
                                        Intrinsics.checkNotNullExpressionValue(hostName, "address.hostAddress");
                                    }
                                    i4 = inetSocketAddress.getPort();
                                }
                                if (1 > i4 || i4 >= 65536) {
                                    throw new SocketException("No route to " + hostName + ':' + i4 + "; port is out of range");
                                }
                                if (proxy.type() == Proxy.Type.SOCKS) {
                                    arrayList2.add(InetSocketAddress.createUnresolved(hostName, i4));
                                } else {
                                    byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                                    Intrinsics.checkNotNullParameter(hostName, "<this>");
                                    if (Util.VERIFY_AS_IP_ADDRESS.matches(hostName)) {
                                        list = Dimension.listOf(InetAddress.getByName(hostName));
                                    } else {
                                        RealCall call3 = (RealCall) iD3v12.album;
                                        Intrinsics.checkNotNullParameter(call3, "call");
                                        List lookup = address2.dns.lookup(hostName);
                                        if (lookup.isEmpty()) {
                                            throw new UnknownHostException(address2.dns + " returned no addresses for " + hostName);
                                        }
                                        list = lookup;
                                    }
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(new InetSocketAddress((InetAddress) it.next(), i4));
                                    }
                                }
                                Iterator it2 = iD3v12.comment.iterator();
                                while (it2.hasNext()) {
                                    Route route2 = new Route((Address) iD3v12.title, proxy, (InetSocketAddress) it2.next());
                                    RequestService requestService2 = (RequestService) iD3v12.artist;
                                    synchronized (requestService2) {
                                        contains = ((LinkedHashSet) requestService2.systemCallbacks).contains(route2);
                                    }
                                    if (contains) {
                                        ((ArrayList) iD3v12.track).add(route2);
                                    } else {
                                        arrayList.add(route2);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    break;
                                }
                            }
                            if (arrayList.isEmpty()) {
                                CollectionsKt__MutableCollectionsKt.addAll(arrayList, (ArrayList) iD3v12.track);
                                ((ArrayList) iD3v12.track).clear();
                            }
                            MP4TagWriter$Children mP4TagWriter$Children3 = new MP4TagWriter$Children(arrayList);
                            this.routeSelection = mP4TagWriter$Children3;
                            if (this.call.canceled) {
                                throw new IOException("Canceled");
                            }
                            if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, arrayList, false)) {
                                realConnection = this.call.connection;
                                Intrinsics.checkNotNull(realConnection);
                                RealCall call4 = this.call;
                                Intrinsics.checkNotNullParameter(call4, "call");
                            } else {
                                if (!mP4TagWriter$Children3.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                int i6 = mP4TagWriter$Children3.tailStart;
                                mP4TagWriter$Children3.tailStart = i6 + 1;
                                route = (Route) arrayList.get(i6);
                                realConnection = new RealConnection(this.connectionPool, route);
                                this.call.connectionToCancel = realConnection;
                                realConnection.connect(i, i2, i3, z, this.call);
                                this.call.connectionToCancel = null;
                                requestService = this.call.client.routeDatabase;
                                synchronized (requestService) {
                                    ((LinkedHashSet) requestService.systemCallbacks).remove(route);
                                }
                                if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, arrayList, true)) {
                                    RealConnection realConnection2 = this.call.connection;
                                    Intrinsics.checkNotNull(realConnection2);
                                    this.nextRouteToTry = route;
                                    Socket socket = realConnection.socket;
                                    Intrinsics.checkNotNull(socket);
                                    Util.closeQuietly(socket);
                                    RealCall call5 = this.call;
                                    Intrinsics.checkNotNullParameter(call5, "call");
                                    realConnection = realConnection2;
                                } else {
                                    synchronized (realConnection) {
                                        RealConnectionPool realConnectionPool = this.connectionPool;
                                        realConnectionPool.getClass();
                                        byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                                        realConnectionPool.connections.add(realConnection);
                                        realConnectionPool.cleanupQueue.schedule(realConnectionPool.cleanupTask, 0L);
                                        this.call.acquireConnectionNoEvents(realConnection);
                                    }
                                    RealCall call6 = this.call;
                                    Intrinsics.checkNotNullParameter(call6, "call");
                                }
                            }
                        } else {
                            MP4TagWriter$Children mP4TagWriter$Children4 = this.routeSelection;
                            Intrinsics.checkNotNull(mP4TagWriter$Children4);
                            if (!mP4TagWriter$Children4.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            int i7 = mP4TagWriter$Children4.tailStart;
                            mP4TagWriter$Children4.tailStart = i7 + 1;
                            route = (Route) mP4TagWriter$Children4.list.get(i7);
                        }
                    }
                    realConnection.connect(i, i2, i3, z, this.call);
                    this.call.connectionToCancel = null;
                    requestService = this.call.client.routeDatabase;
                    synchronized (requestService) {
                    }
                } catch (Throwable th2) {
                    this.call.connectionToCancel = null;
                    throw th2;
                }
                arrayList = null;
                realConnection = new RealConnection(this.connectionPool, route);
                this.call.connectionToCancel = realConnection;
            }
            if (!realConnection.isHealthy(z2)) {
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean sameHostAndPort(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = this.address.url;
        return url.port == httpUrl.port && Intrinsics.areEqual(url.host, httpUrl.host);
    }

    public final void trackFailure(IOException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.nextRouteToTry = null;
        if ((e instanceof StreamResetException) && ((StreamResetException) e).errorCode == 8) {
            this.refusedStreamCount++;
        } else if (e instanceof ConnectionShutdownException) {
            this.connectionShutdownCount++;
        } else {
            this.otherFailureCount++;
        }
    }
}
