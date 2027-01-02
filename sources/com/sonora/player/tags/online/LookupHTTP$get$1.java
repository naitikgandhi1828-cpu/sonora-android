package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class LookupHTTP$get$1 extends ContinuationImpl {
    public LookupHTTP L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LookupHTTP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookupHTTP$get$1(LookupHTTP lookupHTTP, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = lookupHTTP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.get(null, 0.0d, null, this);
    }
}
