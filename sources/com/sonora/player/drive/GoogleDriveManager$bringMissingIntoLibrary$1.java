package com.sonora.player.drive;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final class GoogleDriveManager$bringMissingIntoLibrary$1 extends ContinuationImpl {
    public Object L$0;
    public MutexImpl L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$bringMissingIntoLibrary$1(GoogleDriveManager googleDriveManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.bringMissingIntoLibrary(this);
    }
}
