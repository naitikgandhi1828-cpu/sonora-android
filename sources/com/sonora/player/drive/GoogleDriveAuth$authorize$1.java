package com.sonora.player.drive;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$authorize$1 extends ContinuationImpl {
    public GoogleDriveAuth L$0;
    public String L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$authorize$1(GoogleDriveAuth googleDriveAuth, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = googleDriveAuth;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.authorize(null, false, false, this);
    }
}
