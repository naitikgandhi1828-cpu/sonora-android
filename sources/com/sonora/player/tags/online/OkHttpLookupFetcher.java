package com.sonora.player.tags.online;

import coil.ImageLoaders;
import coil.memory.RealStrongMemoryCache;
import coil.util.Collections;
import com.sonora.player.drive.DriveAPI$fetch$2$1;
import com.sonora.player.tags.online.LookupNetworkError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class OkHttpLookupFetcher {
    public final ConcurrentHashMap clients;
    public final OkHttpClient lookupBase;
    public final OkHttpClient sharedBase;

    public OkHttpLookupFetcher() {
        OkHttpClient okHttpClient = new OkHttpClient();
        OkHttpClient.Builder newBuilder = okHttpClient.newBuilder();
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequestsPerHost(2);
        newBuilder.dispatcher = dispatcher;
        TimeUnit unit = TimeUnit.SECONDS;
        Intrinsics.checkNotNullParameter(unit, "unit");
        newBuilder.callTimeout = Util.checkDuration(15L, unit);
        newBuilder.retryOnConnectionFailure = false;
        this.lookupBase = new OkHttpClient(newBuilder);
        OkHttpClient.Builder newBuilder2 = okHttpClient.newBuilder();
        newBuilder2.retryOnConnectionFailure = false;
        this.sharedBase = new OkHttpClient(newBuilder2);
        this.clients = new ConcurrentHashMap();
    }

    public static final LookupNetworkError access$failure(OkHttpLookupFetcher okHttpLookupFetcher, IOException iOException) {
        okHttpLookupFetcher.getClass();
        return iOException instanceof InterruptedIOException ? new LookupNetworkError(LookupNetworkError.Reason.timedOut, iOException) : ((iOException instanceof UnknownHostException) || (iOException instanceof SocketException)) ? new LookupNetworkError(LookupNetworkError.Reason.offline, iOException) : new LookupNetworkError(LookupNetworkError.Reason.other, iOException);
    }

    public final Object fetch(LookupRequest lookupRequest, ContinuationImpl continuationImpl) {
        try {
            Request.Builder builder = new Request.Builder();
            builder.url(lookupRequest.url);
            for (Map.Entry entry : lookupRequest.headers.entrySet()) {
                builder.header((String) entry.getKey(), (String) entry.getValue());
            }
            Request build = builder.build();
            long coerceAtLeast = Collections.coerceAtLeast((long) (lookupRequest.timeout * 1000), 1L);
            ConcurrentHashMap concurrentHashMap = this.clients;
            StringBuilder sb = new StringBuilder();
            boolean z = lookupRequest.shared;
            sb.append(z);
            sb.append("/");
            sb.append(coerceAtLeast);
            String sb2 = sb.toString();
            Object obj = concurrentHashMap.get(sb2);
            if (obj == null) {
                OkHttpClient.Builder newBuilder = (z ? this.sharedBase : this.lookupBase).newBuilder();
                TimeUnit unit = TimeUnit.MILLISECONDS;
                Intrinsics.checkNotNullParameter(unit, "unit");
                newBuilder.connectTimeout = Util.checkDuration(coerceAtLeast, unit);
                newBuilder.readTimeout = Util.checkDuration(coerceAtLeast, unit);
                newBuilder.writeTimeout = Util.checkDuration(coerceAtLeast, unit);
                OkHttpClient okHttpClient = new OkHttpClient(newBuilder);
                Object putIfAbsent = concurrentHashMap.putIfAbsent(sb2, okHttpClient);
                obj = putIfAbsent == null ? okHttpClient : putIfAbsent;
            }
            RealCall newCall = ((OkHttpClient) obj).newCall(build);
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(continuationImpl));
            cancellableContinuationImpl.initCancellability();
            cancellableContinuationImpl.invokeOnCancellation(new DriveAPI$fetch$2$1(newCall, 3));
            newCall.enqueue(new RealStrongMemoryCache(cancellableContinuationImpl, 29, this));
            return cancellableContinuationImpl.getResult();
        } catch (IllegalArgumentException e) {
            throw new LookupNetworkError(LookupNetworkError.Reason.other, e);
        }
    }
}
