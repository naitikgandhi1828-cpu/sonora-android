package com.sonora.player.library;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class MediaLibrary$indexFilesNow$1 extends ContinuationImpl {
    public MediaLibrary L$0;
    public String L$1;
    public List L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$indexFilesNow$1(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.indexFilesNow(null, null, this);
    }
}
