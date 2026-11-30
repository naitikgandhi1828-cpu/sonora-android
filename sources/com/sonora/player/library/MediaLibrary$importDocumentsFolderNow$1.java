package com.sonora.player.library;

import com.sonora.player.library.MediaLibrary;
import java.util.HashSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;

/* loaded from: classes.dex */
public final class MediaLibrary$importDocumentsFolderNow$1 extends ContinuationImpl {
    public MediaLibrary L$0;
    public Object L$1;
    public HashSet L$2;
    public Ref$BooleanRef L$3;
    public MediaLibrary.SonoraFolderResult L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importDocumentsFolderNow$1(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MediaLibrary.access$importDocumentsFolderNow(this.this$0, this);
    }
}
