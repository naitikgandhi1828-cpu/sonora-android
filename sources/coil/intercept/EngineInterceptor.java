package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.ComponentRegistry;
import coil.EventListener$Companion$NONE$1;
import coil.RealImageLoader;
import coil.decode.BitmapFactoryDecoder;
import coil.decode.DataSource;
import coil.decode.DecodeResult;
import coil.decode.FileImageSource;
import coil.fetch.DrawableResult;
import coil.fetch.FetchResult;
import coil.fetch.Fetcher;
import coil.fetch.SourceResult;
import coil.map.StringMapper;
import coil.memory.MemoryCache$Key;
import coil.memory.MemoryCache$Value;
import coil.network.HttpException;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.RequestService;
import coil.size.Scale;
import coil.size.Size;
import coil.util.SystemCallbacks;
import coil.util.Utils;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.JobKt;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class EngineInterceptor {
    public final RealImageLoader imageLoader;
    public final RequestService memoryCacheService;
    public final RequestService requestService;
    public final SystemCallbacks systemCallbacks;

    public final class ExecuteResult {
        public final DataSource dataSource;
        public final String diskCacheKey;
        public final Drawable drawable;
        public final boolean isSampled;

        public ExecuteResult(Drawable drawable, boolean z, DataSource dataSource, String str) {
            this.drawable = drawable;
            this.isSampled = z;
            this.dataSource = dataSource;
            this.diskCacheKey = str;
        }
    }

    public EngineInterceptor(RealImageLoader realImageLoader, SystemCallbacks systemCallbacks, RequestService requestService) {
        this.imageLoader = realImageLoader;
        this.systemCallbacks = systemCallbacks;
        this.requestService = requestService;
        this.memoryCacheService = new RequestService(realImageLoader, requestService);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c1 -> B:10:0x00c8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$decode(EngineInterceptor engineInterceptor, SourceResult sourceResult, ComponentRegistry componentRegistry, ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, ContinuationImpl continuationImpl) {
        EngineInterceptor$decode$1 engineInterceptor$decode$1;
        EngineInterceptor engineInterceptor2;
        int i;
        ImageRequest imageRequest2;
        Object obj2;
        Options options2;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$12;
        int i2;
        EngineInterceptor$decode$1 engineInterceptor$decode$12;
        SourceResult sourceResult2;
        ComponentRegistry componentRegistry2;
        List list;
        Pair pair;
        engineInterceptor.getClass();
        if (continuationImpl instanceof EngineInterceptor$decode$1) {
            engineInterceptor$decode$1 = (EngineInterceptor$decode$1) continuationImpl;
            int i3 = engineInterceptor$decode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$decode$1.label = i3 - Integer.MIN_VALUE;
                engineInterceptor2 = engineInterceptor;
                Object obj3 = engineInterceptor$decode$1.result;
                Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = engineInterceptor$decode$1.label;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = engineInterceptor$decode$1.I$0;
                    EventListener$Companion$NONE$1 eventListener$Companion$NONE$13 = engineInterceptor$decode$1.L$6;
                    Options options3 = engineInterceptor$decode$1.L$5;
                    Object obj5 = engineInterceptor$decode$1.L$4;
                    ImageRequest imageRequest3 = engineInterceptor$decode$1.L$3;
                    ComponentRegistry componentRegistry3 = engineInterceptor$decode$1.L$2;
                    SourceResult sourceResult3 = engineInterceptor$decode$1.L$1;
                    EngineInterceptor engineInterceptor3 = engineInterceptor$decode$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    EngineInterceptor$decode$1 engineInterceptor$decode$13 = engineInterceptor$decode$1;
                    componentRegistry2 = componentRegistry3;
                    i2 = i4;
                    engineInterceptor2 = engineInterceptor3;
                    eventListener$Companion$NONE$12 = eventListener$Companion$NONE$13;
                    imageRequest2 = imageRequest3;
                    options2 = options3;
                    obj2 = obj5;
                    DecodeResult decodeResult = (DecodeResult) obj3;
                    eventListener$Companion$NONE$12.getClass();
                    if (decodeResult == null) {
                        DataSource dataSource = sourceResult3.dataSource;
                        ResponseBody responseBody = sourceResult3.source;
                        FileImageSource fileImageSource = responseBody instanceof FileImageSource ? (FileImageSource) responseBody : null;
                        obj4 = new ExecuteResult(decodeResult.drawable, decodeResult.isSampled, dataSource, fileImageSource != null ? fileImageSource.diskCacheKey : null);
                        return obj4;
                    }
                    sourceResult2 = sourceResult3;
                    engineInterceptor$decode$12 = engineInterceptor$decode$13;
                    RealImageLoader realImageLoader = engineInterceptor2.imageLoader;
                    list = componentRegistry2.decoderFactories;
                    if (i2 >= list.size()) {
                        BitmapFactoryDecoder.Factory factory = (BitmapFactoryDecoder.Factory) list.get(i2);
                        factory.getClass();
                        pair = new Pair(new BitmapFactoryDecoder(sourceResult2.source, options2, factory.parallelismLock, factory.exifOrientationPolicy), Integer.valueOf(i2));
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        throw new IllegalStateException(("Unable to create a decoder that supports: " + obj2).toString());
                    }
                    BitmapFactoryDecoder bitmapFactoryDecoder = (BitmapFactoryDecoder) pair.first;
                    int intValue = ((Number) pair.second).intValue() + 1;
                    eventListener$Companion$NONE$12.getClass();
                    engineInterceptor$decode$12.L$0 = engineInterceptor2;
                    engineInterceptor$decode$12.L$1 = sourceResult2;
                    engineInterceptor$decode$12.L$2 = componentRegistry2;
                    engineInterceptor$decode$12.L$3 = imageRequest2;
                    engineInterceptor$decode$12.L$4 = obj2;
                    engineInterceptor$decode$12.L$5 = options2;
                    engineInterceptor$decode$12.L$6 = eventListener$Companion$NONE$12;
                    engineInterceptor$decode$12.I$0 = intValue;
                    engineInterceptor$decode$12.label = 1;
                    Object decode = bitmapFactoryDecoder.decode(engineInterceptor$decode$12);
                    if (decode != obj4) {
                        EngineInterceptor$decode$1 engineInterceptor$decode$14 = engineInterceptor$decode$12;
                        sourceResult3 = sourceResult2;
                        obj3 = decode;
                        i2 = intValue;
                        engineInterceptor$decode$13 = engineInterceptor$decode$14;
                        DecodeResult decodeResult2 = (DecodeResult) obj3;
                        eventListener$Companion$NONE$12.getClass();
                        if (decodeResult2 == null) {
                        }
                    }
                    return obj4;
                }
                ResultKt.throwOnFailure(obj3);
                imageRequest2 = imageRequest;
                obj2 = obj;
                options2 = options;
                eventListener$Companion$NONE$12 = eventListener$Companion$NONE$1;
                i2 = 0;
                engineInterceptor$decode$12 = engineInterceptor$decode$1;
                sourceResult2 = sourceResult;
                componentRegistry2 = componentRegistry;
                RealImageLoader realImageLoader2 = engineInterceptor2.imageLoader;
                list = componentRegistry2.decoderFactories;
                if (i2 >= list.size()) {
                }
                if (pair != null) {
                }
            }
        }
        engineInterceptor2 = engineInterceptor;
        engineInterceptor$decode$1 = new EngineInterceptor$decode$1(engineInterceptor2, continuationImpl);
        Object obj32 = engineInterceptor$decode$1.result;
        Object obj42 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = engineInterceptor$decode$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0164, code lost:
    
        if (r1 == r9) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:26:0x004e, B:27:0x0118, B:37:0x0068, B:39:0x00db, B:41:0x00e6, B:45:0x011e, B:47:0x0122, B:48:0x017f, B:49:0x0184), top: B:8:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:26:0x004e, B:27:0x0118, B:37:0x0068, B:39:0x00db, B:41:0x00e6, B:45:0x011e, B:47:0x0122, B:48:0x017f, B:49:0x0184), top: B:8:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0071  */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r9v3, types: [coil.intercept.EngineInterceptor$ExecuteResult] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$execute(EngineInterceptor engineInterceptor, ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, ContinuationImpl continuationImpl) {
        EngineInterceptor$execute$1 engineInterceptor$execute$1;
        Ref$ObjectRef ref$ObjectRef;
        ImageRequest imageRequest2;
        Object obj2;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$12;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        EngineInterceptor engineInterceptor2;
        Ref$ObjectRef ref$ObjectRef5;
        FetchResult fetchResult;
        Ref$ObjectRef ref$ObjectRef6;
        ImageRequest imageRequest3;
        EngineInterceptor engineInterceptor3;
        SourceResult sourceResult;
        Bitmap bitmap;
        engineInterceptor.getClass();
        try {
            if (continuationImpl instanceof EngineInterceptor$execute$1) {
                engineInterceptor$execute$1 = (EngineInterceptor$execute$1) continuationImpl;
                int i = engineInterceptor$execute$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    engineInterceptor$execute$1.label = i - Integer.MIN_VALUE;
                    EngineInterceptor$execute$1 engineInterceptor$execute$12 = engineInterceptor$execute$1;
                    Object obj3 = engineInterceptor$execute$12.result;
                    Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ref$ObjectRef = engineInterceptor$execute$12.label;
                    if (ref$ObjectRef != 0) {
                        ResultKt.throwOnFailure(obj3);
                        Ref$ObjectRef ref$ObjectRef7 = new Ref$ObjectRef();
                        ref$ObjectRef7.element = options;
                        Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
                        ref$ObjectRef8.element = engineInterceptor.imageLoader.components;
                        Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
                        try {
                            ref$ObjectRef7.element = engineInterceptor.requestService.updateOptionsOnWorkerThread((Options) ref$ObjectRef7.element);
                            imageRequest.getClass();
                            ComponentRegistry componentRegistry = (ComponentRegistry) ref$ObjectRef8.element;
                            Options options2 = (Options) ref$ObjectRef7.element;
                            engineInterceptor$execute$12.L$0 = engineInterceptor;
                            engineInterceptor$execute$12.L$1 = imageRequest;
                            engineInterceptor$execute$12.L$2 = obj;
                            engineInterceptor$execute$12.L$3 = eventListener$Companion$NONE$1;
                            engineInterceptor$execute$12.L$4 = ref$ObjectRef7;
                            engineInterceptor$execute$12.L$5 = ref$ObjectRef8;
                            engineInterceptor$execute$12.L$6 = ref$ObjectRef9;
                            engineInterceptor$execute$12.L$7 = ref$ObjectRef9;
                            engineInterceptor$execute$12.label = 1;
                            obj3 = engineInterceptor.fetch(componentRegistry, imageRequest, obj, options2, eventListener$Companion$NONE$1, engineInterceptor$execute$12);
                            if (obj3 != obj4) {
                                imageRequest2 = imageRequest;
                                obj2 = obj;
                                eventListener$Companion$NONE$12 = eventListener$Companion$NONE$1;
                                ref$ObjectRef2 = ref$ObjectRef7;
                                ref$ObjectRef3 = ref$ObjectRef8;
                                ref$ObjectRef4 = ref$ObjectRef9;
                                engineInterceptor2 = engineInterceptor;
                                ref$ObjectRef5 = ref$ObjectRef4;
                            }
                            return obj4;
                        } catch (Throwable th) {
                            th = th;
                            ref$ObjectRef = ref$ObjectRef9;
                            Object obj5 = ref$ObjectRef.element;
                            SourceResult sourceResult2 = obj5 instanceof SourceResult ? (SourceResult) obj5 : null;
                            if (sourceResult2 != null) {
                                Utils.closeQuietly(sourceResult2.source);
                            }
                            throw th;
                        }
                    }
                    if (ref$ObjectRef == 1) {
                        ref$ObjectRef5 = engineInterceptor$execute$12.L$7;
                        ref$ObjectRef4 = engineInterceptor$execute$12.L$6;
                        Ref$ObjectRef ref$ObjectRef10 = engineInterceptor$execute$12.L$5;
                        ref$ObjectRef2 = engineInterceptor$execute$12.L$4;
                        eventListener$Companion$NONE$12 = (EventListener$Companion$NONE$1) engineInterceptor$execute$12.L$3;
                        Object obj6 = engineInterceptor$execute$12.L$2;
                        imageRequest2 = engineInterceptor$execute$12.L$1;
                        engineInterceptor2 = engineInterceptor$execute$12.L$0;
                        ResultKt.throwOnFailure(obj3);
                        ref$ObjectRef3 = ref$ObjectRef10;
                        obj2 = obj6;
                    } else {
                        if (ref$ObjectRef != 2) {
                            if (ref$ObjectRef != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj3);
                            obj4 = (ExecuteResult) obj3;
                            Drawable drawable = obj4.drawable;
                            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                                bitmap.prepareToDraw();
                            }
                            return obj4;
                        }
                        ref$ObjectRef4 = engineInterceptor$execute$12.L$4;
                        ref$ObjectRef6 = (Ref$ObjectRef) engineInterceptor$execute$12.L$3;
                        imageRequest3 = engineInterceptor$execute$12.L$1;
                        engineInterceptor3 = engineInterceptor$execute$12.L$0;
                        ResultKt.throwOnFailure(obj3);
                        obj3 = (ExecuteResult) obj3;
                        imageRequest2 = imageRequest3;
                        engineInterceptor2 = engineInterceptor3;
                        ref$ObjectRef2 = ref$ObjectRef6;
                        Object obj7 = ref$ObjectRef4.element;
                        sourceResult = obj7 instanceof SourceResult ? (SourceResult) obj7 : null;
                        if (sourceResult != null) {
                            Utils.closeQuietly(sourceResult.source);
                        }
                        engineInterceptor$execute$12.L$0 = null;
                        engineInterceptor$execute$12.L$1 = null;
                        engineInterceptor$execute$12.L$2 = null;
                        engineInterceptor$execute$12.L$3 = null;
                        engineInterceptor$execute$12.L$4 = null;
                        engineInterceptor$execute$12.L$5 = null;
                        engineInterceptor$execute$12.L$6 = null;
                        engineInterceptor$execute$12.L$7 = null;
                        engineInterceptor$execute$12.label = 3;
                        engineInterceptor2.getClass();
                        imageRequest2.transformations.getClass();
                    }
                    ref$ObjectRef5.element = obj3;
                    Object obj8 = ref$ObjectRef4.element;
                    fetchResult = (FetchResult) obj8;
                    if (!(fetchResult instanceof SourceResult)) {
                        CoroutineDispatcher coroutineDispatcher = imageRequest2.decoderDispatcher;
                        EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$1 = new EngineInterceptor$execute$executeResult$1(engineInterceptor2, ref$ObjectRef4, ref$ObjectRef3, imageRequest2, obj2, ref$ObjectRef2, eventListener$Companion$NONE$12, null);
                        engineInterceptor$execute$12.L$0 = engineInterceptor2;
                        engineInterceptor$execute$12.L$1 = imageRequest2;
                        engineInterceptor$execute$12.L$2 = eventListener$Companion$NONE$12;
                        engineInterceptor$execute$12.L$3 = ref$ObjectRef2;
                        engineInterceptor$execute$12.L$4 = ref$ObjectRef4;
                        engineInterceptor$execute$12.L$5 = null;
                        engineInterceptor$execute$12.L$6 = null;
                        engineInterceptor$execute$12.L$7 = null;
                        engineInterceptor$execute$12.label = 2;
                        obj3 = JobKt.withContext(coroutineDispatcher, engineInterceptor$execute$executeResult$1, engineInterceptor$execute$12);
                        if (obj3 == obj4) {
                            return obj4;
                        }
                        ref$ObjectRef6 = ref$ObjectRef2;
                        imageRequest3 = imageRequest2;
                        engineInterceptor3 = engineInterceptor2;
                        obj3 = (ExecuteResult) obj3;
                        imageRequest2 = imageRequest3;
                        engineInterceptor2 = engineInterceptor3;
                        ref$ObjectRef2 = ref$ObjectRef6;
                        Object obj72 = ref$ObjectRef4.element;
                        if (obj72 instanceof SourceResult) {
                        }
                        if (sourceResult != null) {
                        }
                        engineInterceptor$execute$12.L$0 = null;
                        engineInterceptor$execute$12.L$1 = null;
                        engineInterceptor$execute$12.L$2 = null;
                        engineInterceptor$execute$12.L$3 = null;
                        engineInterceptor$execute$12.L$4 = null;
                        engineInterceptor$execute$12.L$5 = null;
                        engineInterceptor$execute$12.L$6 = null;
                        engineInterceptor$execute$12.L$7 = null;
                        engineInterceptor$execute$12.label = 3;
                        engineInterceptor2.getClass();
                        imageRequest2.transformations.getClass();
                    } else {
                        if (!(fetchResult instanceof DrawableResult)) {
                            throw new HttpException();
                        }
                        obj3 = new ExecuteResult(((DrawableResult) obj8).drawable, ((DrawableResult) obj8).isSampled, ((DrawableResult) obj8).dataSource, null);
                        Object obj722 = ref$ObjectRef4.element;
                        if (obj722 instanceof SourceResult) {
                        }
                        if (sourceResult != null) {
                        }
                        engineInterceptor$execute$12.L$0 = null;
                        engineInterceptor$execute$12.L$1 = null;
                        engineInterceptor$execute$12.L$2 = null;
                        engineInterceptor$execute$12.L$3 = null;
                        engineInterceptor$execute$12.L$4 = null;
                        engineInterceptor$execute$12.L$5 = null;
                        engineInterceptor$execute$12.L$6 = null;
                        engineInterceptor$execute$12.L$7 = null;
                        engineInterceptor$execute$12.label = 3;
                        engineInterceptor2.getClass();
                        imageRequest2.transformations.getClass();
                    }
                }
            }
            if (ref$ObjectRef != 0) {
            }
            ref$ObjectRef5.element = obj3;
            Object obj82 = ref$ObjectRef4.element;
            fetchResult = (FetchResult) obj82;
            if (!(fetchResult instanceof SourceResult)) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        engineInterceptor$execute$1 = new EngineInterceptor$execute$1(engineInterceptor, continuationImpl);
        EngineInterceptor$execute$1 engineInterceptor$execute$122 = engineInterceptor$execute$1;
        Object obj32 = engineInterceptor$execute$122.result;
        Object obj42 = CoroutineSingletons.COROUTINE_SUSPENDED;
        ref$ObjectRef = engineInterceptor$execute$122.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c5 -> B:10:0x00cc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetch(ComponentRegistry componentRegistry, ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, ContinuationImpl continuationImpl) {
        EngineInterceptor$fetch$1 engineInterceptor$fetch$1;
        EngineInterceptor engineInterceptor;
        int i;
        Object obj2;
        Options options2;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$12;
        int i2;
        EngineInterceptor$fetch$1 engineInterceptor$fetch$12;
        ComponentRegistry componentRegistry2;
        ImageRequest imageRequest2;
        int size;
        Pair pair;
        if (continuationImpl instanceof EngineInterceptor$fetch$1) {
            engineInterceptor$fetch$1 = (EngineInterceptor$fetch$1) continuationImpl;
            int i3 = engineInterceptor$fetch$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$fetch$1.label = i3 - Integer.MIN_VALUE;
                engineInterceptor = this;
                Object obj3 = engineInterceptor$fetch$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = engineInterceptor$fetch$1.label;
                SourceResult sourceResult = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    obj2 = obj;
                    options2 = options;
                    eventListener$Companion$NONE$12 = eventListener$Companion$NONE$1;
                    i2 = 0;
                    engineInterceptor$fetch$12 = engineInterceptor$fetch$1;
                    componentRegistry2 = componentRegistry;
                    imageRequest2 = imageRequest;
                    RealImageLoader realImageLoader = engineInterceptor.imageLoader;
                    List list = componentRegistry2.fetcherFactories;
                    size = list.size();
                    while (true) {
                        if (i2 < size) {
                        }
                        i2++;
                    }
                    if (pair != null) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = engineInterceptor$fetch$1.I$0;
                    EventListener$Companion$NONE$1 eventListener$Companion$NONE$13 = engineInterceptor$fetch$1.L$5;
                    options2 = engineInterceptor$fetch$1.L$4;
                    Object obj4 = engineInterceptor$fetch$1.L$3;
                    ImageRequest imageRequest3 = engineInterceptor$fetch$1.L$2;
                    ComponentRegistry componentRegistry3 = engineInterceptor$fetch$1.L$1;
                    EngineInterceptor engineInterceptor2 = engineInterceptor$fetch$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    EngineInterceptor$fetch$1 engineInterceptor$fetch$13 = engineInterceptor$fetch$1;
                    imageRequest2 = imageRequest3;
                    i2 = i4;
                    engineInterceptor = engineInterceptor2;
                    eventListener$Companion$NONE$12 = eventListener$Companion$NONE$13;
                    obj2 = obj4;
                    FetchResult fetchResult = (FetchResult) obj3;
                    try {
                        eventListener$Companion$NONE$12.getClass();
                        if (fetchResult == null) {
                            return fetchResult;
                        }
                        componentRegistry2 = componentRegistry3;
                        engineInterceptor$fetch$12 = engineInterceptor$fetch$13;
                        RealImageLoader realImageLoader2 = engineInterceptor.imageLoader;
                        List list2 = componentRegistry2.fetcherFactories;
                        size = list2.size();
                        while (true) {
                            if (i2 < size) {
                                pair = null;
                                break;
                            }
                            Pair pair2 = (Pair) list2.get(i2);
                            Fetcher.Factory factory = (Fetcher.Factory) pair2.first;
                            if (((Class) pair2.second).isAssignableFrom(obj2.getClass())) {
                                Intrinsics.checkNotNull(factory, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                                Fetcher create = factory.create(obj2, options2);
                                if (create != null) {
                                    pair = new Pair(create, Integer.valueOf(i2));
                                    break;
                                }
                            }
                            i2++;
                        }
                        if (pair != null) {
                            throw new IllegalStateException(("Unable to create a fetcher that supports: " + obj2).toString());
                        }
                        Fetcher fetcher = (Fetcher) pair.first;
                        int intValue = ((Number) pair.second).intValue() + 1;
                        eventListener$Companion$NONE$12.getClass();
                        engineInterceptor$fetch$12.L$0 = engineInterceptor;
                        engineInterceptor$fetch$12.L$1 = componentRegistry2;
                        engineInterceptor$fetch$12.L$2 = imageRequest2;
                        engineInterceptor$fetch$12.L$3 = obj2;
                        engineInterceptor$fetch$12.L$4 = options2;
                        engineInterceptor$fetch$12.L$5 = eventListener$Companion$NONE$12;
                        engineInterceptor$fetch$12.I$0 = intValue;
                        engineInterceptor$fetch$12.label = 1;
                        Object fetch = fetcher.fetch(engineInterceptor$fetch$12);
                        if (fetch == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        EngineInterceptor$fetch$1 engineInterceptor$fetch$14 = engineInterceptor$fetch$12;
                        componentRegistry3 = componentRegistry2;
                        obj3 = fetch;
                        i2 = intValue;
                        engineInterceptor$fetch$13 = engineInterceptor$fetch$14;
                        FetchResult fetchResult2 = (FetchResult) obj3;
                        eventListener$Companion$NONE$12.getClass();
                        if (fetchResult2 == null) {
                        }
                    } finally {
                    }
                }
            }
        }
        engineInterceptor = this;
        engineInterceptor$fetch$1 = new EngineInterceptor$fetch$1(engineInterceptor, continuationImpl);
        Object obj32 = engineInterceptor$fetch$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = engineInterceptor$fetch$1.label;
        SourceResult sourceResult2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object intercept(RealInterceptorChain realInterceptorChain, ContinuationImpl continuationImpl) {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        int i;
        EngineInterceptor engineInterceptor = this;
        RealInterceptorChain realInterceptorChain2 = realInterceptorChain;
        RequestService requestService = engineInterceptor.memoryCacheService;
        if (continuationImpl instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuationImpl;
            int i2 = engineInterceptor$intercept$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.label = i2 - Integer.MIN_VALUE;
                EngineInterceptor$intercept$1 engineInterceptor$intercept$12 = engineInterceptor$intercept$1;
                Object obj = engineInterceptor$intercept$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = engineInterceptor$intercept$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ImageRequest imageRequest = realInterceptorChain2.request;
                        Object obj2 = imageRequest.data;
                        Size size = realInterceptorChain2.size;
                        Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                        EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = realInterceptorChain2.eventListener;
                        Options options = engineInterceptor.requestService.options(imageRequest, size);
                        Scale scale = options.scale;
                        List list = engineInterceptor.imageLoader.components.mappers;
                        int size2 = list.size();
                        Object obj3 = obj2;
                        int i3 = 0;
                        while (i3 < size2) {
                            Pair pair = (Pair) list.get(i3);
                            StringMapper stringMapper = (StringMapper) pair.first;
                            List list2 = list;
                            if (((Class) pair.second).isAssignableFrom(obj3.getClass())) {
                                Intrinsics.checkNotNull(stringMapper, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                                Object map = stringMapper.map(obj3, options);
                                if (map != null) {
                                    obj3 = map;
                                }
                            }
                            i3++;
                            list = list2;
                        }
                        MemoryCache$Key newCacheKey = requestService.newCacheKey(imageRequest, obj3, options, eventListener$Companion$NONE$1);
                        MemoryCache$Value cacheValue = newCacheKey != null ? requestService.getCacheValue(imageRequest, newCacheKey, size, scale) : null;
                        if (cacheValue != null) {
                            return RequestService.newResult(realInterceptorChain2, imageRequest, newCacheKey, cacheValue);
                        }
                        CoroutineDispatcher coroutineDispatcher = imageRequest.fetcherDispatcher;
                        EngineInterceptor$intercept$2 engineInterceptor$intercept$2 = new EngineInterceptor$intercept$2(this, imageRequest, obj3, options, eventListener$Companion$NONE$1, newCacheKey, realInterceptorChain, null);
                        engineInterceptor$intercept$12.L$0 = engineInterceptor;
                        engineInterceptor$intercept$12.L$1 = realInterceptorChain2;
                        engineInterceptor$intercept$12.label = 1;
                        obj = JobKt.withContext(coroutineDispatcher, engineInterceptor$intercept$2, engineInterceptor$intercept$12);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (!(th instanceof CancellationException)) {
                            throw th;
                        }
                        RequestService requestService2 = engineInterceptor.requestService;
                        return RequestService.errorResult(realInterceptorChain2.request, th);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    RealInterceptorChain realInterceptorChain3 = engineInterceptor$intercept$12.L$1;
                    EngineInterceptor engineInterceptor2 = engineInterceptor$intercept$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        realInterceptorChain2 = realInterceptorChain3;
                        engineInterceptor = engineInterceptor2;
                        if (!(th instanceof CancellationException)) {
                        }
                    }
                }
                return obj;
            }
        }
        engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(engineInterceptor, continuationImpl);
        EngineInterceptor$intercept$1 engineInterceptor$intercept$122 = engineInterceptor$intercept$1;
        Object obj4 = engineInterceptor$intercept$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = engineInterceptor$intercept$122.label;
        if (i != 0) {
        }
        return obj4;
    }
}
