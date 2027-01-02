package com.sonora.player.drive;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class DriveAPI$fetchPatiently$1 extends ContinuationImpl {
    public int I$0;
    public DriveAPI L$0;
    public Request L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DriveAPI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAPI$fetchPatiently$1(DriveAPI driveAPI, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = driveAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DriveAPI.access$fetchPatiently(this.this$0, null, this);
    }
}
