package coil.intercept;

import android.content.Context;
import coil.EventListener$Companion$NONE$1;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.NullRequestData;
import coil.size.Size;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class RealInterceptorChain {
    public final EventListener$Companion$NONE$1 eventListener;
    public final int index;
    public final ImageRequest initialRequest;
    public final ArrayList interceptors;
    public final boolean isPlaceholderCached;
    public final ImageRequest request;
    public final Size size;

    public RealInterceptorChain(ImageRequest imageRequest, ArrayList arrayList, int i, ImageRequest imageRequest2, Size size, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, boolean z) {
        this.initialRequest = imageRequest;
        this.interceptors = arrayList;
        this.index = i;
        this.request = imageRequest2;
        this.size = size;
        this.eventListener = eventListener$Companion$NONE$1;
        this.isPlaceholderCached = z;
    }

    public final void checkRequest(ImageRequest imageRequest, EngineInterceptor engineInterceptor) {
        Context context = imageRequest.context;
        ImageRequest imageRequest2 = this.initialRequest;
        if (context != imageRequest2.context) {
            throw new IllegalStateException(("Interceptor '" + engineInterceptor + "' cannot modify the request's context.").toString());
        }
        if (imageRequest.data == NullRequestData.INSTANCE) {
            throw new IllegalStateException(("Interceptor '" + engineInterceptor + "' cannot set the request's data to null.").toString());
        }
        if (imageRequest.target != imageRequest2.target) {
            throw new IllegalStateException(("Interceptor '" + engineInterceptor + "' cannot modify the request's target.").toString());
        }
        if (imageRequest.lifecycle != imageRequest2.lifecycle) {
            throw new IllegalStateException(("Interceptor '" + engineInterceptor + "' cannot modify the request's lifecycle.").toString());
        }
        if (imageRequest.sizeResolver == imageRequest2.sizeResolver) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + engineInterceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object proceed(ImageRequest imageRequest, ContinuationImpl continuationImpl) {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        int i;
        EngineInterceptor engineInterceptor;
        if (continuationImpl instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuationImpl;
            int i2 = realInterceptorChain$proceed$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.label = i2 - Integer.MIN_VALUE;
                Object obj = realInterceptorChain$proceed$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = realInterceptorChain$proceed$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = this.interceptors;
                    int i3 = this.index;
                    if (i3 > 0) {
                        checkRequest(imageRequest, (EngineInterceptor) arrayList.get(i3 - 1));
                    }
                    engineInterceptor = (EngineInterceptor) arrayList.get(i3);
                    RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.initialRequest, arrayList, i3 + 1, imageRequest, this.size, this.eventListener, this.isPlaceholderCached);
                    realInterceptorChain$proceed$1.L$0 = this;
                    realInterceptorChain$proceed$1.L$1 = engineInterceptor;
                    realInterceptorChain$proceed$1.label = 1;
                    obj = engineInterceptor.intercept(realInterceptorChain, realInterceptorChain$proceed$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    EngineInterceptor engineInterceptor2 = realInterceptorChain$proceed$1.L$1;
                    RealInterceptorChain realInterceptorChain2 = realInterceptorChain$proceed$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    engineInterceptor = engineInterceptor2;
                    this = realInterceptorChain2;
                }
                ImageResult imageResult = (ImageResult) obj;
                this.checkRequest(imageResult.getRequest(), engineInterceptor);
                return imageResult;
            }
        }
        realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
        Object obj2 = realInterceptorChain$proceed$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = realInterceptorChain$proceed$1.label;
        if (i != 0) {
        }
        ImageResult imageResult2 = (ImageResult) obj2;
        this.checkRequest(imageResult2.getRequest(), engineInterceptor);
        return imageResult2;
    }
}
