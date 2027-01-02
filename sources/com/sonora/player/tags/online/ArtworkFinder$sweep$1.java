package com.sonora.player.tags.online;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class ArtworkFinder$sweep$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public ArtworkFinder L$0;
    public List L$1;
    public Iterator L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ArtworkFinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkFinder$sweep$1(ArtworkFinder artworkFinder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = artworkFinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ArtworkFinder.access$sweep(this.this$0, this);
    }
}
