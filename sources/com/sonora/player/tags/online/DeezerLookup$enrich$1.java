package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class DeezerLookup$enrich$1 extends ContinuationImpl {
    public Ref$ObjectRef L$0;
    public Ref$ObjectRef L$1;
    public Ref$ObjectRef L$2;
    public Ref$ObjectRef L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DeezerLookup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeezerLookup$enrich$1(DeezerLookup deezerLookup, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = deezerLookup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.enrich(null, this);
    }
}
