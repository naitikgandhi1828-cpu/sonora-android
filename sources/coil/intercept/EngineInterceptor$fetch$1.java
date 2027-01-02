package coil.intercept;

import coil.ComponentRegistry;
import coil.EventListener$Companion$NONE$1;
import coil.request.ImageRequest;
import coil.request.Options;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class EngineInterceptor$fetch$1 extends ContinuationImpl {
    public int I$0;
    public EngineInterceptor L$0;
    public ComponentRegistry L$1;
    public ImageRequest L$2;
    public Object L$3;
    public Options L$4;
    public EventListener$Companion$NONE$1 L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EngineInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$fetch$1(EngineInterceptor engineInterceptor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetch(null, null, null, null, null, this);
    }
}
