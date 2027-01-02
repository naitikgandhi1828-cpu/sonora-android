package com.sonora.player.ui.player;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class PullToDismiss$onPreFling$1 extends ContinuationImpl {
    public long J$0;
    public PullToDismiss L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PullToDismiss this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToDismiss$onPreFling$1(PullToDismiss pullToDismiss, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = pullToDismiss;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo222onPreFlingQWom1Mo(0L, this);
    }
}
