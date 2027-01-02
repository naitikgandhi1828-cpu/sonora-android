package com.sonora.player.drive;

import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class GoogleDriveManager$collect$1 extends ContinuationImpl {
    public GoogleDriveManager L$0;
    public DriveFolderRef L$1;
    public ArrayList L$2;
    public ArrayDeque L$3;
    public HashSet L$4;
    public DriveFolderRef L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$collect$1(GoogleDriveManager googleDriveManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GoogleDriveManager.access$collect(this.this$0, null, this);
    }
}
