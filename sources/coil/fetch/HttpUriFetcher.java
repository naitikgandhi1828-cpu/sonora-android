package coil.fetch;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import coil.ImageLoaders;
import coil.decode.DataSource;
import coil.decode.FileImageSource;
import coil.decode.SourceImageSource;
import coil.disk.DiskLruCache;
import coil.disk.RealDiskCache;
import coil.fetch.Fetcher;
import coil.network.CacheResponse;
import coil.network.CacheStrategy;
import coil.network.HttpException;
import coil.request.CachePolicy;
import coil.request.Options;
import coil.request.RequestService;
import coil.util.ContinuationCallback;
import coil.util.Utils;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.CacheControl;
import okhttp3.Call$Factory;
import okhttp3.Dispatcher;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.ByteString;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSink;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final class HttpUriFetcher implements Fetcher {
    public static final CacheControl CACHE_CONTROL_FORCE_NETWORK_NO_CACHE = new CacheControl(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    public static final CacheControl CACHE_CONTROL_NO_NETWORK_NO_CACHE = new CacheControl(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);
    public final SynchronizedLazyImpl callFactory;
    public final SynchronizedLazyImpl diskCache;
    public final Options options;
    public final boolean respectCacheHeaders;
    public final String url;

    public final class Factory implements Fetcher.Factory {
        public final SynchronizedLazyImpl callFactory;
        public final SynchronizedLazyImpl diskCache;
        public final boolean respectCacheHeaders;

        public Factory(SynchronizedLazyImpl synchronizedLazyImpl, SynchronizedLazyImpl synchronizedLazyImpl2, boolean z) {
            this.callFactory = synchronizedLazyImpl;
            this.diskCache = synchronizedLazyImpl2;
            this.respectCacheHeaders = z;
        }

        @Override // coil.fetch.Fetcher.Factory
        public final Fetcher create(Object obj, Options options) {
            Uri uri = (Uri) obj;
            if (Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) {
                return new HttpUriFetcher(uri.toString(), options, this.callFactory, this.diskCache, this.respectCacheHeaders);
            }
            return null;
        }
    }

    public HttpUriFetcher(String str, Options options, SynchronizedLazyImpl synchronizedLazyImpl, SynchronizedLazyImpl synchronizedLazyImpl2, boolean z) {
        this.url = str;
        this.options = options;
        this.callFactory = synchronizedLazyImpl;
        this.diskCache = synchronizedLazyImpl2;
        this.respectCacheHeaders = z;
    }

    public static String getMimeType$coil_base_release(String str, MediaType mediaType) {
        String mimeTypeFromUrl;
        String str2 = mediaType != null ? mediaType.mediaType : null;
        if ((str2 == null || StringsKt__StringsJVMKt.startsWith(str2, "text/plain", false)) && (mimeTypeFromUrl = Utils.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), str)) != null) {
            return mimeTypeFromUrl;
        }
        if (str2 != null) {
            return StringsKt.substringBefore$default(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeNetworkRequest(Request request, ContinuationImpl continuationImpl) {
        HttpUriFetcher$executeNetworkRequest$1 httpUriFetcher$executeNetworkRequest$1;
        int i;
        Response responseWithInterceptorChain$okhttp;
        int i2;
        ResponseBody responseBody;
        int i3 = 0;
        if (continuationImpl instanceof HttpUriFetcher$executeNetworkRequest$1) {
            httpUriFetcher$executeNetworkRequest$1 = (HttpUriFetcher$executeNetworkRequest$1) continuationImpl;
            int i4 = httpUriFetcher$executeNetworkRequest$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$executeNetworkRequest$1.label = i4 - Integer.MIN_VALUE;
                Object obj = httpUriFetcher$executeNetworkRequest$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = httpUriFetcher$executeNetworkRequest$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                    if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        if (this.options.networkCachePolicy.readEnabled) {
                            throw new NetworkOnMainThreadException();
                        }
                        RealCall newCall = ((OkHttpClient) ((Call$Factory) this.callFactory.getValue())).newCall(request);
                        if (!newCall.executed.compareAndSet(false, true)) {
                            throw new IllegalStateException("Already Executed");
                        }
                        newCall.timeout.enter();
                        Platform platform = Platform.platform;
                        newCall.callStackTrace = Platform.platform.getStackTraceForCloseable();
                        try {
                            Dispatcher dispatcher = newCall.client.dispatcher;
                            synchronized (dispatcher) {
                                ((ArrayDeque) dispatcher.runningSyncCalls).add(newCall);
                            }
                            responseWithInterceptorChain$okhttp = newCall.getResponseWithInterceptorChain$okhttp();
                            i2 = responseWithInterceptorChain$okhttp.code;
                            if ((200 > i2 && i2 < 300) || i2 == 304) {
                                return responseWithInterceptorChain$okhttp;
                            }
                            responseBody = responseWithInterceptorChain$okhttp.body;
                            if (responseBody != null) {
                                Utils.closeQuietly(responseBody);
                            }
                            throw new HttpException("HTTP " + responseWithInterceptorChain$okhttp.code + ": " + responseWithInterceptorChain$okhttp.message);
                        } finally {
                            Dispatcher dispatcher2 = newCall.client.dispatcher;
                            dispatcher2.finished((ArrayDeque) dispatcher2.runningSyncCalls, newCall);
                        }
                    }
                    RealCall newCall2 = ((OkHttpClient) ((Call$Factory) this.callFactory.getValue())).newCall(request);
                    httpUriFetcher$executeNetworkRequest$1.label = 1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(httpUriFetcher$executeNetworkRequest$1));
                    cancellableContinuationImpl.initCancellability();
                    ContinuationCallback continuationCallback = new ContinuationCallback(newCall2, i3, cancellableContinuationImpl);
                    newCall2.enqueue(continuationCallback);
                    cancellableContinuationImpl.invokeOnCancellation(continuationCallback);
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                responseWithInterceptorChain$okhttp = (Response) obj;
                i2 = responseWithInterceptorChain$okhttp.code;
                if (200 > i2) {
                }
                responseBody = responseWithInterceptorChain$okhttp.body;
                if (responseBody != null) {
                }
                throw new HttpException("HTTP " + responseWithInterceptorChain$okhttp.code + ": " + responseWithInterceptorChain$okhttp.message);
            }
        }
        httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
        Object obj2 = httpUriFetcher$executeNetworkRequest$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = httpUriFetcher$executeNetworkRequest$1.label;
        if (i != 0) {
        }
        responseWithInterceptorChain$okhttp = (Response) obj2;
        i2 = responseWithInterceptorChain$okhttp.code;
        if (200 > i2) {
        }
        responseBody = responseWithInterceptorChain$okhttp.body;
        if (responseBody != null) {
        }
        throw new HttpException("HTTP " + responseWithInterceptorChain$okhttp.code + ": " + responseWithInterceptorChain$okhttp.message);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012d A[Catch: Exception -> 0x005f, TryCatch #0 {Exception -> 0x005f, blocks: (B:29:0x0200, B:30:0x0203, B:36:0x0054, B:38:0x014e, B:40:0x0204, B:41:0x0209, B:77:0x009f, B:79:0x00a9, B:82:0x00d5, B:84:0x00d9, B:88:0x00f2, B:90:0x013a, B:93:0x0108, B:95:0x0114, B:96:0x011d, B:98:0x00bd, B:100:0x00c7, B:102:0x0125, B:103:0x012c, B:104:0x012d), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01d1 A[Catch: Exception -> 0x01f7, TryCatch #1 {Exception -> 0x01f7, blocks: (B:16:0x01cb, B:18:0x01d1, B:21:0x01f3, B:25:0x01fa, B:26:0x01ff), top: B:15:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01fa A[Catch: Exception -> 0x01f7, TryCatch #1 {Exception -> 0x01f7, blocks: (B:16:0x01cb, B:18:0x01d1, B:21:0x01f3, B:25:0x01fa, B:26:0x01ff), top: B:15:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0204 A[Catch: Exception -> 0x005f, TryCatch #0 {Exception -> 0x005f, blocks: (B:29:0x0200, B:30:0x0203, B:36:0x0054, B:38:0x014e, B:40:0x0204, B:41:0x0209, B:77:0x009f, B:79:0x00a9, B:82:0x00d5, B:84:0x00d9, B:88:0x00f2, B:90:0x013a, B:93:0x0108, B:95:0x0114, B:96:0x011d, B:98:0x00bd, B:100:0x00c7, B:102:0x0125, B:103:0x012c, B:104:0x012d), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009f A[Catch: Exception -> 0x005f, TRY_ENTER, TryCatch #0 {Exception -> 0x005f, blocks: (B:29:0x0200, B:30:0x0203, B:36:0x0054, B:38:0x014e, B:40:0x0204, B:41:0x0209, B:77:0x009f, B:79:0x00a9, B:82:0x00d5, B:84:0x00d9, B:88:0x00f2, B:90:0x013a, B:93:0x0108, B:95:0x0114, B:96:0x011d, B:98:0x00bd, B:100:0x00c7, B:102:0x0125, B:103:0x012c, B:104:0x012d), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // coil.fetch.Fetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetch(Continuation continuation) {
        HttpUriFetcher$fetch$1 httpUriFetcher$fetch$1;
        ?? r4;
        RealDiskCache.RealSnapshot realSnapshot;
        CacheStrategy compute;
        Object executeNetworkRequest;
        CacheResponse cacheResponse;
        RealDiskCache realDiskCache;
        ResponseBody responseBody;
        Response response;
        Response response2;
        ResponseBody responseBody2;
        HttpUriFetcher httpUriFetcher = this;
        try {
            if (continuation instanceof HttpUriFetcher$fetch$1) {
                httpUriFetcher$fetch$1 = (HttpUriFetcher$fetch$1) continuation;
                int i = httpUriFetcher$fetch$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    httpUriFetcher$fetch$1.label = i - Integer.MIN_VALUE;
                    Object obj = httpUriFetcher$fetch$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    r4 = httpUriFetcher$fetch$1.label;
                    DataSource dataSource = DataSource.NETWORK;
                    DataSource dataSource2 = DataSource.DISK;
                    if (r4 != 0) {
                        ResultKt.throwOnFailure(obj);
                        Options options = httpUriFetcher.options;
                        boolean z = options.diskCachePolicy.readEnabled;
                        String str = httpUriFetcher.url;
                        if (z && (realDiskCache = (RealDiskCache) httpUriFetcher.diskCache.getValue()) != null) {
                            String str2 = options.diskCacheKey;
                            if (str2 == null) {
                                str2 = str;
                            }
                            ByteString byteString = ByteString.EMPTY;
                            DiskLruCache.Snapshot snapshot = realDiskCache.cache.get(Path.Companion.encodeUtf8(str2).digest$okio("SHA-256").hex());
                            if (snapshot != null) {
                                realSnapshot = new RealDiskCache.RealSnapshot(snapshot);
                                if (realSnapshot == null) {
                                    FileSystem fileSystem = getFileSystem();
                                    DiskLruCache.Snapshot snapshot2 = realSnapshot.snapshot;
                                    if (snapshot2.closed) {
                                        throw new IllegalStateException("snapshot is closed");
                                    }
                                    Long l = fileSystem.metadata((Path) snapshot2.entry.cleanFiles.get(0)).size;
                                    if (l != null && l.longValue() == 0) {
                                        return new SourceResult(httpUriFetcher.toImageSource(realSnapshot), getMimeType$coil_base_release(str, null), dataSource2);
                                    }
                                    if (!httpUriFetcher.respectCacheHeaders) {
                                        FileImageSource imageSource = httpUriFetcher.toImageSource(realSnapshot);
                                        CacheResponse cacheResponse2 = httpUriFetcher.toCacheResponse(realSnapshot);
                                        return new SourceResult(imageSource, getMimeType$coil_base_release(str, cacheResponse2 != null ? (MediaType) cacheResponse2.contentType$delegate.getValue() : null), dataSource2);
                                    }
                                    compute = new CacheStrategy.Factory(newRequest(), httpUriFetcher.toCacheResponse(realSnapshot)).compute();
                                    if (compute.networkRequest == null && (cacheResponse = compute.cacheResponse) != null) {
                                        return new SourceResult(httpUriFetcher.toImageSource(realSnapshot), getMimeType$coil_base_release(str, (MediaType) cacheResponse.contentType$delegate.getValue()), dataSource2);
                                    }
                                } else {
                                    compute = new CacheStrategy.Factory(newRequest(), null).compute();
                                }
                                Request request = compute.networkRequest;
                                Intrinsics.checkNotNull(request);
                                httpUriFetcher$fetch$1.L$0 = httpUriFetcher;
                                httpUriFetcher$fetch$1.L$1 = realSnapshot;
                                httpUriFetcher$fetch$1.L$2 = compute;
                                httpUriFetcher$fetch$1.label = 1;
                                executeNetworkRequest = httpUriFetcher.executeNetworkRequest(request, httpUriFetcher$fetch$1);
                                if (executeNetworkRequest == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        }
                        realSnapshot = null;
                        if (realSnapshot == null) {
                        }
                        Request request2 = compute.networkRequest;
                        Intrinsics.checkNotNull(request2);
                        httpUriFetcher$fetch$1.L$0 = httpUriFetcher;
                        httpUriFetcher$fetch$1.L$1 = realSnapshot;
                        httpUriFetcher$fetch$1.L$2 = compute;
                        httpUriFetcher$fetch$1.label = 1;
                        executeNetworkRequest = httpUriFetcher.executeNetworkRequest(request2, httpUriFetcher$fetch$1);
                        if (executeNetworkRequest == coroutineSingletons) {
                        }
                    } else {
                        if (r4 != 1) {
                            if (r4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            response = (Response) httpUriFetcher$fetch$1.L$2;
                            RealDiskCache.RealSnapshot realSnapshot2 = httpUriFetcher$fetch$1.L$1;
                            httpUriFetcher = httpUriFetcher$fetch$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                response2 = (Response) obj;
                                try {
                                    Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                                    responseBody2 = response2.body;
                                    if (responseBody2 != null) {
                                        throw new IllegalStateException("response body == null");
                                    }
                                    httpUriFetcher.getClass();
                                    BufferedSource source = responseBody2.source();
                                    Context context = httpUriFetcher.options.context;
                                    SourceImageSource sourceImageSource = new SourceImageSource(source, null);
                                    String mimeType$coil_base_release = getMimeType$coil_base_release(httpUriFetcher.url, responseBody2.contentType());
                                    if (response2.networkResponse == null) {
                                        dataSource = dataSource2;
                                    }
                                    return new SourceResult(sourceImageSource, mimeType$coil_base_release, dataSource);
                                } catch (Exception e) {
                                    e = e;
                                    response = response2;
                                    Utils.closeQuietly(response);
                                    throw e;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                Utils.closeQuietly(response);
                                throw e;
                            }
                        }
                        CacheStrategy cacheStrategy = (CacheStrategy) httpUriFetcher$fetch$1.L$2;
                        realSnapshot = httpUriFetcher$fetch$1.L$1;
                        HttpUriFetcher httpUriFetcher2 = httpUriFetcher$fetch$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        compute = cacheStrategy;
                        httpUriFetcher = httpUriFetcher2;
                        executeNetworkRequest = obj;
                    }
                    Response response3 = (Response) executeNetworkRequest;
                    Bitmap.Config config2 = Utils.DEFAULT_BITMAP_CONFIG;
                    responseBody = response3.body;
                    if (responseBody != null) {
                        throw new IllegalStateException("response body == null");
                    }
                    try {
                        RealDiskCache.RealSnapshot writeToDiskCache = httpUriFetcher.writeToDiskCache(realSnapshot, compute.networkRequest, response3, compute.cacheResponse);
                        String str3 = httpUriFetcher.url;
                        if (writeToDiskCache != null) {
                            FileImageSource imageSource2 = httpUriFetcher.toImageSource(writeToDiskCache);
                            CacheResponse cacheResponse3 = httpUriFetcher.toCacheResponse(writeToDiskCache);
                            return new SourceResult(imageSource2, getMimeType$coil_base_release(str3, cacheResponse3 != null ? (MediaType) cacheResponse3.contentType$delegate.getValue() : null), dataSource);
                        }
                        if (responseBody.source().request(1L)) {
                            BufferedSource source2 = responseBody.source();
                            Context context2 = httpUriFetcher.options.context;
                            SourceImageSource sourceImageSource2 = new SourceImageSource(source2, null);
                            String mimeType$coil_base_release2 = getMimeType$coil_base_release(str3, responseBody.contentType());
                            if (response3.networkResponse == null) {
                                dataSource = dataSource2;
                            }
                            return new SourceResult(sourceImageSource2, mimeType$coil_base_release2, dataSource);
                        }
                        Utils.closeQuietly(response3);
                        Request newRequest = httpUriFetcher.newRequest();
                        httpUriFetcher$fetch$1.L$0 = httpUriFetcher;
                        httpUriFetcher$fetch$1.L$1 = writeToDiskCache;
                        httpUriFetcher$fetch$1.L$2 = response3;
                        httpUriFetcher$fetch$1.label = 2;
                        obj = httpUriFetcher.executeNetworkRequest(newRequest, httpUriFetcher$fetch$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        response = response3;
                        response2 = (Response) obj;
                        Bitmap.Config config3 = Utils.DEFAULT_BITMAP_CONFIG;
                        responseBody2 = response2.body;
                        if (responseBody2 != null) {
                        }
                    } catch (Exception e3) {
                        e = e3;
                        response = response3;
                        Utils.closeQuietly(response);
                        throw e;
                    }
                }
            }
            if (r4 != 0) {
            }
            Response response32 = (Response) executeNetworkRequest;
            Bitmap.Config config22 = Utils.DEFAULT_BITMAP_CONFIG;
            responseBody = response32.body;
            if (responseBody != null) {
            }
        } catch (Exception e4) {
            if (r4 != 0) {
                Utils.closeQuietly(r4);
            }
            throw e4;
        }
        httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(httpUriFetcher, (ContinuationImpl) continuation);
        Object obj2 = httpUriFetcher$fetch$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        r4 = httpUriFetcher$fetch$1.label;
        DataSource dataSource3 = DataSource.NETWORK;
        DataSource dataSource22 = DataSource.DISK;
    }

    public final FileSystem getFileSystem() {
        Object value = this.diskCache.getValue();
        Intrinsics.checkNotNull(value);
        return ((RealDiskCache) value).fileSystem;
    }

    public final Request newRequest() {
        Request.Builder builder = new Request.Builder();
        builder.url(this.url);
        Options options = this.options;
        Headers headers = options.headers;
        Intrinsics.checkNotNullParameter(headers, "headers");
        builder.headers = headers.newBuilder();
        for (Map.Entry entry : options.tags.tags.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            Class cls = (Class) key;
            Object value = entry.getValue();
            if (value == null) {
                ((LinkedHashMap) builder.tags).remove(cls);
            } else {
                if (((LinkedHashMap) builder.tags).isEmpty()) {
                    builder.tags = new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) builder.tags;
                Object cast = cls.cast(value);
                Intrinsics.checkNotNull(cast);
                linkedHashMap.put(cls, cast);
            }
        }
        CachePolicy cachePolicy = options.diskCachePolicy;
        boolean z = cachePolicy.readEnabled;
        boolean z2 = options.networkCachePolicy.readEnabled;
        if (!z2 && z) {
            builder.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!z2 || z) {
            if (!z2 && !z) {
                builder.cacheControl(CACHE_CONTROL_NO_NETWORK_NO_CACHE);
            }
        } else if (cachePolicy.writeEnabled) {
            builder.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            builder.cacheControl(CACHE_CONTROL_FORCE_NETWORK_NO_CACHE);
        }
        return builder.build();
    }

    public final CacheResponse toCacheResponse(RealDiskCache.RealSnapshot realSnapshot) {
        Throwable th;
        CacheResponse cacheResponse;
        try {
            FileSystem fileSystem = getFileSystem();
            DiskLruCache.Snapshot snapshot = realSnapshot.snapshot;
            if (snapshot.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            RealBufferedSource buffer = Okio.buffer(fileSystem.source((Path) snapshot.entry.cleanFiles.get(0)));
            try {
                cacheResponse = new CacheResponse(buffer);
                try {
                    buffer.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    buffer.close();
                } catch (Throwable th4) {
                    ResultKt.addSuppressed(th3, th4);
                }
                th = th3;
                cacheResponse = null;
            }
            if (th == null) {
                return cacheResponse;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    public final FileImageSource toImageSource(RealDiskCache.RealSnapshot realSnapshot) {
        DiskLruCache.Snapshot snapshot = realSnapshot.snapshot;
        if (snapshot.closed) {
            throw new IllegalStateException("snapshot is closed");
        }
        Path path = (Path) snapshot.entry.cleanFiles.get(1);
        FileSystem fileSystem = getFileSystem();
        String str = this.options.diskCacheKey;
        if (str == null) {
            str = this.url;
        }
        return new FileImageSource(path, fileSystem, str, realSnapshot);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.headers.get("Vary"), "*") == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RealDiskCache.RealSnapshot writeToDiskCache(RealDiskCache.RealSnapshot realSnapshot, Request request, Response response, CacheResponse cacheResponse) {
        RequestService requestService;
        Throwable th;
        DiskLruCache.Editor edit;
        Throwable th2 = null;
        if (this.options.diskCachePolicy.writeEnabled) {
            if (this.respectCacheHeaders) {
                if (!request.cacheControl().noStore) {
                    CacheControl cacheControl = response.lazyCacheControl;
                    if (cacheControl == null) {
                        CacheControl cacheControl2 = CacheControl.FORCE_NETWORK;
                        cacheControl = CloseableKt.parse(response.headers);
                        response.lazyCacheControl = cacheControl;
                    }
                    if (!cacheControl.noStore) {
                    }
                }
            }
            if (realSnapshot != null) {
                DiskLruCache.Snapshot snapshot = realSnapshot.snapshot;
                DiskLruCache diskLruCache = DiskLruCache.this;
                synchronized (diskLruCache) {
                    snapshot.close();
                    edit = diskLruCache.edit(snapshot.entry.key);
                }
                if (edit != null) {
                    requestService = new RequestService(edit);
                }
                requestService = null;
            } else {
                RealDiskCache realDiskCache = (RealDiskCache) this.diskCache.getValue();
                if (realDiskCache != null) {
                    String str = this.options.diskCacheKey;
                    if (str == null) {
                        str = this.url;
                    }
                    DiskLruCache diskLruCache2 = realDiskCache.cache;
                    ByteString byteString = ByteString.EMPTY;
                    DiskLruCache.Editor edit2 = diskLruCache2.edit(Path.Companion.encodeUtf8(str).digest$okio("SHA-256").hex());
                    if (edit2 != null) {
                        requestService = new RequestService(edit2);
                    }
                }
                requestService = null;
            }
            if (requestService == null) {
                return null;
            }
            try {
                try {
                    if (response.code != 304 || cacheResponse == null) {
                        RealBufferedSink buffer = Okio.buffer(getFileSystem().sink(((DiskLruCache.Editor) requestService.systemCallbacks).file(0)));
                        try {
                            new CacheResponse(response).writeTo(buffer);
                            try {
                                buffer.close();
                                th = null;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            try {
                                buffer.close();
                            } catch (Throwable th5) {
                                ResultKt.addSuppressed(th4, th5);
                            }
                            th = th4;
                        }
                        if (th != null) {
                            throw th;
                        }
                        RealBufferedSink buffer2 = Okio.buffer(getFileSystem().sink(((DiskLruCache.Editor) requestService.systemCallbacks).file(1)));
                        try {
                            ResponseBody responseBody = response.body;
                            Intrinsics.checkNotNull(responseBody);
                            responseBody.source().readAll(buffer2);
                            try {
                                buffer2.close();
                            } catch (Throwable th6) {
                                th2 = th6;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                            try {
                                buffer2.close();
                            } catch (Throwable th8) {
                                ResultKt.addSuppressed(th2, th8);
                            }
                        }
                        if (th2 != null) {
                            throw th2;
                        }
                    } else {
                        Response.Builder newBuilder = response.newBuilder();
                        newBuilder.headers = CloseableKt.combineHeaders(cacheResponse.responseHeaders, response.headers).newBuilder();
                        Response build = newBuilder.build();
                        RealBufferedSink buffer3 = Okio.buffer(getFileSystem().sink(((DiskLruCache.Editor) requestService.systemCallbacks).file(0)));
                        try {
                            new CacheResponse(build).writeTo(buffer3);
                            try {
                                buffer3.close();
                            } catch (Throwable th9) {
                                th2 = th9;
                            }
                        } catch (Throwable th10) {
                            th2 = th10;
                            try {
                                buffer3.close();
                            } catch (Throwable th11) {
                                ResultKt.addSuppressed(th2, th11);
                            }
                        }
                        if (th2 != null) {
                            throw th2;
                        }
                    }
                    RealDiskCache.RealSnapshot commitAndOpenSnapshot$1 = requestService.commitAndOpenSnapshot$1();
                    Utils.closeQuietly(response);
                    return commitAndOpenSnapshot$1;
                } catch (Exception e) {
                    Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                    try {
                        ((DiskLruCache.Editor) requestService.systemCallbacks).complete(false);
                    } catch (Exception unused) {
                    }
                    throw e;
                }
            } catch (Throwable th12) {
                Utils.closeQuietly(response);
                throw th12;
            }
        }
        if (realSnapshot != null) {
            Utils.closeQuietly(realSnapshot);
        }
        return null;
    }
}
