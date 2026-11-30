package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class ITunesTagLookup$searchCovers$1 extends ContinuationImpl {
    public DeezerLookup L$0;
    public String L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DeezerLookup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ITunesTagLookup$searchCovers$1(DeezerLookup deezerLookup, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = deezerLookup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.searchCovers(null, null, null, this);
    }
}
