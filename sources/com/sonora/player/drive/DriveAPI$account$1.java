package com.sonora.player.drive;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class DriveAPI$account$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DriveAPI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAPI$account$1(DriveAPI driveAPI, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = driveAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.account(this);
    }
}
