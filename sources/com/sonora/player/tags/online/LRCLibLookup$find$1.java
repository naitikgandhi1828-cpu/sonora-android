package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class LRCLibLookup$find$1 extends ContinuationImpl {
    public LRCLibLookup L$0;
    public Double L$1;
    public String L$2;
    public String L$3;
    public Ref$ObjectRef L$4;
    public Ref$ObjectRef L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LRCLibLookup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LRCLibLookup$find$1(LRCLibLookup lRCLibLookup, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = lRCLibLookup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.find(null, null, null, null, this);
    }
}
