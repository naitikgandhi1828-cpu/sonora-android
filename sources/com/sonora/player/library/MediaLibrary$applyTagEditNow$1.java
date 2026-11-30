package com.sonora.player.library;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;

/* loaded from: classes.dex */
public final class MediaLibrary$applyTagEditNow$1 extends ContinuationImpl {
    public MediaLibrary L$0;
    public Object L$1;
    public Ref$IntRef L$2;
    public Serializable L$3;
    public AbstractCollection L$4;
    public Object L$5;
    public Object L$6;
    public ArrayList L$7;
    public Iterator L$8;
    public Track L$9;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$applyTagEditNow$1(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MediaLibrary.access$applyTagEditNow(this.this$0, null, null, null, false, this);
    }
}
