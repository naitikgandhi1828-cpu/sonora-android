package com.sonora.player.drive;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class DriveAPI$withToken$1 extends ContinuationImpl {
    public Object L$0;
    public Function2 L$1;
    public String L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DriveAPI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAPI$withToken$1(DriveAPI driveAPI, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = driveAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.withToken(null, this);
    }
}
