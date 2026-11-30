package com.sonora.player.drive;

import com.sonora.player.drive.GoogleDriveManager;
import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class GoogleDriveManager$run$1 extends ContinuationImpl {
    public GoogleDriveManager L$0;
    public DriveJob L$1;
    public File L$2;
    public GoogleDriveManager.Outcome.Failure L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$run$1(GoogleDriveManager googleDriveManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.run(null, this);
    }
}
