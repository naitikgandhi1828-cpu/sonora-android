package com.sonora.player.drive;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class GoogleDriveManager$bringMissingNow$1 extends ContinuationImpl {
    public GoogleDriveManager L$0;
    public List L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$bringMissingNow$1(GoogleDriveManager googleDriveManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.bringMissingNow(this);
    }
}
