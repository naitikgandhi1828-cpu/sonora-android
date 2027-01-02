package com.sonora.player.library;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class MediaLibrary$rescanNow$1 extends ContinuationImpl {
    public int I$0;
    public MediaLibrary L$0;
    public String L$1;
    public FolderRoot L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$rescanNow$1(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MediaLibrary.access$rescanNow(this.this$0, null, this);
    }
}
