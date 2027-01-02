package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class LookupHTTP$json$2 extends ContinuationImpl {
    public LookupHTTP L$0;
    public KSerializer L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LookupHTTP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookupHTTP$json$2(LookupHTTP lookupHTTP, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = lookupHTTP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.json(null, null, 0.0d, this);
    }
}
