package com.sonora.player.ui.browse;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class StorageGate$syncSonoraFolder$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StorageGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageGate$syncSonoraFolder$1(StorageGate storageGate, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = storageGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.syncSonoraFolder(this);
    }
}
