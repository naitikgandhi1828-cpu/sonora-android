package coil.intercept;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.EventListener$Companion$NONE$1;
import coil.RealImageLoader;
import coil.decode.DataSource;
import coil.intercept.EngineInterceptor;
import coil.memory.MemoryCache$Key;
import coil.memory.RealMemoryCache;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.RequestService;
import coil.request.SuccessResult;
import coil.util.Collections;
import coil.util.SystemCallbacks;
import coil.util.Utils;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MemoryCache$Key $cacheKey;
    public final /* synthetic */ RealInterceptorChain $chain;
    public final /* synthetic */ EventListener$Companion$NONE$1 $eventListener;
    public final /* synthetic */ Object $mappedData;
    public final /* synthetic */ Options $options;
    public final /* synthetic */ ImageRequest $request;
    public int label;
    public final /* synthetic */ EngineInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(EngineInterceptor engineInterceptor, ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, MemoryCache$Key memoryCache$Key, RealInterceptorChain realInterceptorChain, Continuation continuation) {
        super(2, continuation);
        this.this$0 = engineInterceptor;
        this.$request = imageRequest;
        this.$mappedData = obj;
        this.$options = options;
        this.$eventListener = eventListener$Companion$NONE$1;
        this.$cacheKey = memoryCache$Key;
        this.$chain = realInterceptorChain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EngineInterceptor$intercept$2(this.this$0, this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$intercept$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        RealMemoryCache realMemoryCache;
        Bitmap bitmap;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EngineInterceptor engineInterceptor = this.this$0;
            ImageRequest imageRequest = this.$request;
            Object obj2 = this.$mappedData;
            Options options = this.$options;
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = this.$eventListener;
            this.label = 1;
            obj = EngineInterceptor.access$execute(engineInterceptor, imageRequest, obj2, options, eventListener$Companion$NONE$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        EngineInterceptor.ExecuteResult executeResult = (EngineInterceptor.ExecuteResult) obj;
        SystemCallbacks systemCallbacks = this.this$0.systemCallbacks;
        synchronized (systemCallbacks) {
            try {
                RealImageLoader realImageLoader = (RealImageLoader) systemCallbacks.imageLoader.get();
                if (realImageLoader == null) {
                    systemCallbacks.shutdown();
                } else if (systemCallbacks.application == null) {
                    Context context = realImageLoader.context;
                    systemCallbacks.application = context;
                    context.registerComponentCallbacks(systemCallbacks);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        RequestService requestService = this.this$0.memoryCacheService;
        MemoryCache$Key memoryCache$Key = this.$cacheKey;
        if (this.$request.memoryCachePolicy.writeEnabled && (realMemoryCache = (RealMemoryCache) ((RealImageLoader) requestService.systemCallbacks).memoryCacheLazy.getValue()) != null && memoryCache$Key != null) {
            Drawable drawable = executeResult.drawable;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(executeResult.isSampled));
                String str = executeResult.diskCacheKey;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                realMemoryCache.strongMemoryCache.set(new MemoryCache$Key(memoryCache$Key.key, Collections.toImmutableMap(memoryCache$Key.extras)), bitmap, Collections.toImmutableMap(linkedHashMap));
                z = true;
                Drawable drawable2 = executeResult.drawable;
                ImageRequest imageRequest2 = this.$request;
                DataSource dataSource = executeResult.dataSource;
                MemoryCache$Key memoryCache$Key2 = !z ? this.$cacheKey : null;
                String str2 = executeResult.diskCacheKey;
                boolean z2 = executeResult.isSampled;
                RealInterceptorChain realInterceptorChain = this.$chain;
                Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                return new SuccessResult(drawable2, imageRequest2, dataSource, memoryCache$Key2, str2, z2, realInterceptorChain == null && realInterceptorChain.isPlaceholderCached);
            }
        }
        z = false;
        Drawable drawable22 = executeResult.drawable;
        ImageRequest imageRequest22 = this.$request;
        DataSource dataSource2 = executeResult.dataSource;
        if (!z) {
        }
        String str22 = executeResult.diskCacheKey;
        boolean z22 = executeResult.isSampled;
        RealInterceptorChain realInterceptorChain2 = this.$chain;
        Bitmap.Config config2 = Utils.DEFAULT_BITMAP_CONFIG;
        return new SuccessResult(drawable22, imageRequest22, dataSource2, memoryCache$Key2, str22, z22, realInterceptorChain2 == null && realInterceptorChain2.isPlaceholderCached);
    }
}
