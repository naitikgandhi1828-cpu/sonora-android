package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import coil.compose.AsyncImagePainter;
import coil.compose.AsyncImagePainter$updateRequest$2$1;
import coil.decode.BitmapFactoryDecoder;
import coil.fetch.FileFetcher;
import coil.fetch.HttpUriFetcher;
import coil.intercept.EngineInterceptor;
import coil.key.FileKeyer;
import coil.key.UriKeyer;
import coil.map.StringMapper;
import coil.memory.RealMemoryCache;
import coil.network.HttpException;
import coil.request.BaseRequestDelegate;
import coil.request.DefaultRequestOptions;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.NullRequestData;
import coil.request.NullRequestDataException;
import coil.request.RequestService;
import coil.request.SuccessResult;
import coil.size.Size;
import coil.size.SizeResolver;
import coil.util.Collections;
import coil.util.ImageLoaderOptions;
import coil.util.Lifecycles;
import coil.util.Requests;
import coil.util.SystemCallbacks;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class RealImageLoader {
    public final ComponentRegistry components;
    public final Context context;
    public final DefaultRequestOptions defaults;
    public final ArrayList interceptors;
    public final SynchronizedLazyImpl memoryCacheLazy;
    public final ImageLoaderOptions options;
    public final RequestService requestService;

    public RealImageLoader(Context context, DefaultRequestOptions defaultRequestOptions, SynchronizedLazyImpl synchronizedLazyImpl, SynchronizedLazyImpl synchronizedLazyImpl2, SynchronizedLazyImpl synchronizedLazyImpl3, ComponentRegistry componentRegistry, ImageLoaderOptions imageLoaderOptions) {
        int i = 1;
        int i2 = 4;
        int i3 = 5;
        int i4 = 0;
        this.context = context;
        this.defaults = defaultRequestOptions;
        this.memoryCacheLazy = synchronizedLazyImpl;
        this.options = imageLoaderOptions;
        SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate).plus(new RealImageLoader$special$$inlined$CoroutineExceptionHandler$1(this)));
        SystemCallbacks systemCallbacks = new SystemCallbacks(this);
        RequestService requestService = new RequestService(this, systemCallbacks);
        this.requestService = requestService;
        Request.Builder builder = new Request.Builder();
        builder.url = CollectionsKt.toMutableList((Collection) componentRegistry.interceptors);
        builder.method = CollectionsKt.toMutableList((Collection) componentRegistry.mappers);
        builder.headers = CollectionsKt.toMutableList((Collection) componentRegistry.keyers);
        builder.body = CollectionsKt.toMutableList((Collection) componentRegistry.fetcherFactories);
        builder.tags = CollectionsKt.toMutableList((Collection) componentRegistry.decoderFactories);
        builder.add(new StringMapper(3), HttpUrl.class);
        builder.add(new StringMapper(i4), String.class);
        builder.add(new StringMapper(2), Uri.class);
        builder.add(new StringMapper(i3), Uri.class);
        builder.add(new StringMapper(i2), Integer.class);
        builder.add(new StringMapper(i), byte[].class);
        UriKeyer uriKeyer = new UriKeyer();
        ArrayList arrayList = (ArrayList) builder.headers;
        arrayList.add(new Pair(uriKeyer, Uri.class));
        arrayList.add(new Pair(new FileKeyer(imageLoaderOptions.addLastModifiedToFileCacheKey), File.class));
        builder.add(new HttpUriFetcher.Factory(synchronizedLazyImpl3, synchronizedLazyImpl2, imageLoaderOptions.respectCacheHeaders), Uri.class);
        builder.add(new FileFetcher.Factory(i4), File.class);
        builder.add(new FileFetcher.Factory(i), Uri.class);
        builder.add(new FileFetcher.Factory(i2), Uri.class);
        builder.add(new FileFetcher.Factory(6), Uri.class);
        builder.add(new FileFetcher.Factory(i3), Drawable.class);
        builder.add(new FileFetcher.Factory(2), Bitmap.class);
        builder.add(new FileFetcher.Factory(3), ByteBuffer.class);
        BitmapFactoryDecoder.Factory factory = new BitmapFactoryDecoder.Factory(imageLoaderOptions.bitmapFactoryMaxParallelism, imageLoaderOptions.bitmapFactoryExifOrientationPolicy);
        ArrayList arrayList2 = (ArrayList) builder.tags;
        arrayList2.add(factory);
        List immutableList = Collections.toImmutableList((ArrayList) builder.url);
        this.components = new ComponentRegistry(immutableList, Collections.toImmutableList((ArrayList) builder.method), Collections.toImmutableList(arrayList), Collections.toImmutableList((ArrayList) builder.body), Collections.toImmutableList(arrayList2));
        this.interceptors = CollectionsKt.plus(new EngineInterceptor(this, systemCallbacks, requestService), immutableList);
        new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|(5:(1:(1:(10:11|12|13|14|15|16|(1:18)(2:23|(1:25)(2:26|27))|19|20|21)(2:45|46))(7:47|48|49|50|51|52|(1:55)(7:54|15|16|(0)(0)|19|20|21)))(4:63|64|65|66)|62|32|33|(4:35|36|20|21)(2:37|38))(4:88|89|90|(3:92|(2:94|(1:96))|97)(2:98|99))|67|68|(1:70)|71|(3:73|(1:75)(1:77)|76)|78|(1:81)(4:80|51|52|(0)(0))))|102|6|(0)(0)|67|68|(0)|71|(0)|78|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0175, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00d4, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x013f A[Catch: all -> 0x0152, TryCatch #2 {all -> 0x0152, blocks: (B:16:0x0139, B:18:0x013f, B:23:0x0154, B:25:0x0158, B:26:0x016a, B:27:0x016f), top: B:15:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0154 A[Catch: all -> 0x0152, TryCatch #2 {all -> 0x0152, blocks: (B:16:0x0139, B:18:0x013f, B:23:0x0154, B:25:0x0158, B:26:0x016a, B:27:0x016f), top: B:15:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0184 A[Catch: all -> 0x0199, TRY_LEAVE, TryCatch #5 {all -> 0x0199, blocks: (B:33:0x0180, B:35:0x0184, B:37:0x019b, B:38:0x01a4), top: B:32:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019b A[Catch: all -> 0x0199, TRY_ENTER, TryCatch #5 {all -> 0x0199, blocks: (B:33:0x0180, B:35:0x0184, B:37:0x019b, B:38:0x01a4), top: B:32:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0 A[Catch: all -> 0x0175, TryCatch #4 {all -> 0x0175, blocks: (B:68:0x00c6, B:70:0x00d0, B:71:0x00d8, B:73:0x00e2, B:75:0x00e8, B:76:0x00ee, B:78:0x00f4), top: B:67:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2 A[Catch: all -> 0x0175, TryCatch #4 {all -> 0x0175, blocks: (B:68:0x00c6, B:70:0x00d0, B:71:0x00d8, B:73:0x00e2, B:75:0x00e8, B:76:0x00ee, B:78:0x00f4), top: B:67:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$executeMain(RealImageLoader realImageLoader, ImageRequest imageRequest, int i, ContinuationImpl continuationImpl) {
        RealImageLoader$executeMain$1 realImageLoader$executeMain$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i2;
        ImageRequest build;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$1;
        ImageRequest imageRequest2;
        BaseRequestDelegate baseRequestDelegate;
        BaseRequestDelegate baseRequestDelegate2;
        AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$1;
        ImageRequest imageRequest3;
        Bitmap bitmap;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$12;
        Object obj2;
        RealImageLoader realImageLoader2;
        RealImageLoader realImageLoader3 = realImageLoader;
        if (continuationImpl instanceof RealImageLoader$executeMain$1) {
            realImageLoader$executeMain$1 = (RealImageLoader$executeMain$1) continuationImpl;
            int i3 = realImageLoader$executeMain$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                realImageLoader$executeMain$1.label = i3 - Integer.MIN_VALUE;
                obj = realImageLoader$executeMain$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = realImageLoader$executeMain$1.label;
                if (i2 == 0) {
                    try {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                EventListener$Companion$NONE$1 eventListener$Companion$NONE$13 = realImageLoader$executeMain$1.L$3;
                                imageRequest2 = realImageLoader$executeMain$1.L$2;
                                baseRequestDelegate = realImageLoader$executeMain$1.L$1;
                                RealImageLoader realImageLoader4 = realImageLoader$executeMain$1.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    baseRequestDelegate2 = baseRequestDelegate;
                                    eventListener$Companion$NONE$12 = eventListener$Companion$NONE$13;
                                    realImageLoader3 = realImageLoader4;
                                    try {
                                        obj2 = (ImageResult) obj;
                                        if (!(obj2 instanceof SuccessResult)) {
                                            AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$12 = imageRequest2.target;
                                            realImageLoader3.getClass();
                                            ImageRequest imageRequest4 = ((SuccessResult) obj2).request;
                                            eventListener$Companion$NONE$12.getClass();
                                            imageRequest4.getClass();
                                        } else {
                                            if (!(obj2 instanceof ErrorResult)) {
                                                throw new HttpException();
                                            }
                                            AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$13 = imageRequest2.target;
                                            realImageLoader3.getClass();
                                            onError((ErrorResult) obj2, asyncImagePainter$updateRequest$2$13, eventListener$Companion$NONE$12);
                                        }
                                        baseRequestDelegate2.lifecycle.removeObserver(baseRequestDelegate2);
                                        Object obj3 = obj2;
                                    } catch (Throwable th) {
                                        th = th;
                                        eventListener$Companion$NONE$1 = eventListener$Companion$NONE$12;
                                        baseRequestDelegate = baseRequestDelegate2;
                                        if (th instanceof CancellationException) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    eventListener$Companion$NONE$1 = eventListener$Companion$NONE$13;
                                    realImageLoader3 = realImageLoader4;
                                }
                                return obj3;
                            }
                            Bitmap bitmap2 = realImageLoader$executeMain$1.L$4;
                            eventListener$Companion$NONE$12 = realImageLoader$executeMain$1.L$3;
                            imageRequest3 = realImageLoader$executeMain$1.L$2;
                            baseRequestDelegate2 = realImageLoader$executeMain$1.L$1;
                            realImageLoader2 = realImageLoader$executeMain$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                bitmap = bitmap2;
                                realImageLoader3 = realImageLoader2;
                                try {
                                    Size size = (Size) obj;
                                    eventListener$Companion$NONE$12.getClass();
                                    CoroutineDispatcher coroutineDispatcher = imageRequest3.interceptorDispatcher;
                                    RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$1 = new RealImageLoader$executeMain$result$1(imageRequest3, realImageLoader3, size, eventListener$Companion$NONE$12, bitmap, null);
                                    realImageLoader$executeMain$1.L$0 = realImageLoader3;
                                    realImageLoader$executeMain$1.L$1 = baseRequestDelegate2;
                                    realImageLoader$executeMain$1.L$2 = imageRequest3;
                                    realImageLoader$executeMain$1.L$3 = eventListener$Companion$NONE$12;
                                    realImageLoader$executeMain$1.L$4 = null;
                                    realImageLoader$executeMain$1.label = 3;
                                    obj = JobKt.withContext(coroutineDispatcher, realImageLoader$executeMain$result$1, realImageLoader$executeMain$1);
                                } catch (Throwable th3) {
                                    th = th3;
                                    eventListener$Companion$NONE$1 = eventListener$Companion$NONE$12;
                                    imageRequest2 = imageRequest3;
                                    baseRequestDelegate = baseRequestDelegate2;
                                    if (th instanceof CancellationException) {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                eventListener$Companion$NONE$1 = eventListener$Companion$NONE$12;
                                imageRequest2 = imageRequest3;
                            }
                            if (obj != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            imageRequest2 = imageRequest3;
                            obj2 = (ImageResult) obj;
                            if (!(obj2 instanceof SuccessResult)) {
                            }
                            baseRequestDelegate2.lifecycle.removeObserver(baseRequestDelegate2);
                            Object obj32 = obj2;
                            return obj32;
                        }
                        EventListener$Companion$NONE$1 eventListener$Companion$NONE$14 = realImageLoader$executeMain$1.L$3;
                        build = realImageLoader$executeMain$1.L$2;
                        baseRequestDelegate2 = realImageLoader$executeMain$1.L$1;
                        realImageLoader2 = realImageLoader$executeMain$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            eventListener$Companion$NONE$1 = eventListener$Companion$NONE$14;
                            realImageLoader3 = realImageLoader2;
                        } catch (Throwable th5) {
                            th = th5;
                            eventListener$Companion$NONE$1 = eventListener$Companion$NONE$14;
                            imageRequest2 = build;
                        }
                        if (th instanceof CancellationException) {
                            realImageLoader3.requestService.getClass();
                            ErrorResult errorResult = RequestService.errorResult(imageRequest2, th);
                            onError(errorResult, imageRequest2.target, eventListener$Companion$NONE$1);
                            return obj32;
                        }
                        realImageLoader3.getClass();
                        eventListener$Companion$NONE$1.getClass();
                        imageRequest2.getClass();
                        throw th;
                    } finally {
                        baseRequestDelegate.lifecycle.removeObserver(baseRequestDelegate);
                    }
                    baseRequestDelegate = baseRequestDelegate2;
                    realImageLoader3 = realImageLoader2;
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext coroutineContext = realImageLoader$executeMain$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    Job job = JobKt.getJob(coroutineContext);
                    realImageLoader3.requestService.getClass();
                    Lifecycle lifecycle = imageRequest.lifecycle;
                    BaseRequestDelegate baseRequestDelegate3 = new BaseRequestDelegate(lifecycle, job);
                    ImageRequest.Builder newBuilder$default = ImageRequest.newBuilder$default(imageRequest);
                    newBuilder$default.defaults = realImageLoader3.defaults;
                    newBuilder$default.resolvedScale = null;
                    build = newBuilder$default.build();
                    eventListener$Companion$NONE$1 = EventListener$Companion$NONE$1.NONE;
                    try {
                        if (build.data == NullRequestData.INSTANCE) {
                            throw new NullRequestDataException("The request's data is null.");
                        }
                        lifecycle.addObserver(baseRequestDelegate3);
                        if (i == 0) {
                            Lifecycle lifecycle2 = build.lifecycle;
                            realImageLoader$executeMain$1.L$0 = realImageLoader3;
                            realImageLoader$executeMain$1.L$1 = baseRequestDelegate3;
                            realImageLoader$executeMain$1.L$2 = build;
                            realImageLoader$executeMain$1.L$3 = eventListener$Companion$NONE$1;
                            realImageLoader$executeMain$1.label = 1;
                            if (Lifecycles.awaitStarted(lifecycle2, realImageLoader$executeMain$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        baseRequestDelegate2 = baseRequestDelegate3;
                    } catch (Throwable th6) {
                        th = th6;
                        imageRequest2 = build;
                        baseRequestDelegate = baseRequestDelegate3;
                    }
                }
                if (((RealMemoryCache) realImageLoader3.memoryCacheLazy.getValue()) != null) {
                    build.getClass();
                }
                Drawable drawable = build.defaults.placeholder;
                DefaultRequestOptions defaultRequestOptions = Requests.DEFAULT_REQUEST_OPTIONS;
                asyncImagePainter$updateRequest$2$1 = build.target;
                if (asyncImagePainter$updateRequest$2$1 != null) {
                    AsyncImagePainter asyncImagePainter = asyncImagePainter$updateRequest$2$1.this$0;
                    asyncImagePainter.updateState(new AsyncImagePainter.State.Loading(drawable != null ? asyncImagePainter.toPainter(drawable) : null));
                }
                eventListener$Companion$NONE$1.getClass();
                SizeResolver sizeResolver = build.sizeResolver;
                realImageLoader$executeMain$1.L$0 = realImageLoader3;
                realImageLoader$executeMain$1.L$1 = baseRequestDelegate2;
                realImageLoader$executeMain$1.L$2 = build;
                realImageLoader$executeMain$1.L$3 = eventListener$Companion$NONE$1;
                realImageLoader$executeMain$1.L$4 = null;
                realImageLoader$executeMain$1.label = 2;
                obj = sizeResolver.size(realImageLoader$executeMain$1);
                if (obj != coroutineSingletons) {
                    return coroutineSingletons;
                }
                imageRequest3 = build;
                bitmap = null;
                eventListener$Companion$NONE$12 = eventListener$Companion$NONE$1;
                Size size2 = (Size) obj;
                eventListener$Companion$NONE$12.getClass();
                CoroutineDispatcher coroutineDispatcher2 = imageRequest3.interceptorDispatcher;
                RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$12 = new RealImageLoader$executeMain$result$1(imageRequest3, realImageLoader3, size2, eventListener$Companion$NONE$12, bitmap, null);
                realImageLoader$executeMain$1.L$0 = realImageLoader3;
                realImageLoader$executeMain$1.L$1 = baseRequestDelegate2;
                realImageLoader$executeMain$1.L$2 = imageRequest3;
                realImageLoader$executeMain$1.L$3 = eventListener$Companion$NONE$12;
                realImageLoader$executeMain$1.L$4 = null;
                realImageLoader$executeMain$1.label = 3;
                obj = JobKt.withContext(coroutineDispatcher2, realImageLoader$executeMain$result$12, realImageLoader$executeMain$1);
                if (obj != coroutineSingletons) {
                }
            }
        }
        realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(realImageLoader3, continuationImpl);
        obj = realImageLoader$executeMain$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = realImageLoader$executeMain$1.label;
        if (i2 == 0) {
        }
        if (((RealMemoryCache) realImageLoader3.memoryCacheLazy.getValue()) != null) {
        }
        Drawable drawable2 = build.defaults.placeholder;
        DefaultRequestOptions defaultRequestOptions2 = Requests.DEFAULT_REQUEST_OPTIONS;
        asyncImagePainter$updateRequest$2$1 = build.target;
        if (asyncImagePainter$updateRequest$2$1 != null) {
        }
        eventListener$Companion$NONE$1.getClass();
        SizeResolver sizeResolver2 = build.sizeResolver;
        realImageLoader$executeMain$1.L$0 = realImageLoader3;
        realImageLoader$executeMain$1.L$1 = baseRequestDelegate2;
        realImageLoader$executeMain$1.L$2 = build;
        realImageLoader$executeMain$1.L$3 = eventListener$Companion$NONE$1;
        realImageLoader$executeMain$1.L$4 = null;
        realImageLoader$executeMain$1.label = 2;
        obj = sizeResolver2.size(realImageLoader$executeMain$1);
        if (obj != coroutineSingletons) {
        }
    }

    public static void onError(ErrorResult errorResult, AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$1, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1) {
        ImageRequest imageRequest = errorResult.request;
        eventListener$Companion$NONE$1.getClass();
        imageRequest.getClass();
    }
}
