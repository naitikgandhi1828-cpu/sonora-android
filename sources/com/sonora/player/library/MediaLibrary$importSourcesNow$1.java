package com.sonora.player.library;

import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class MediaLibrary$importSourcesNow$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public MediaLibrary L$0;
    public Object L$1;
    public LinkedHashMap L$2;
    public Iterator L$3;
    public Object L$4;
    public File L$5;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importSourcesNow$1(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MediaLibrary.access$importSourcesNow(this.this$0, null, this);
    }
}
