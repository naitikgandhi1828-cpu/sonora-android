package com.sonora.player.ui.drive;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class DriveBrowserState$load$1 extends ContinuationImpl {
    public DriveBrowserState L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DriveBrowserState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveBrowserState$load$1(DriveBrowserState driveBrowserState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = driveBrowserState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.load(false, this);
    }
}
