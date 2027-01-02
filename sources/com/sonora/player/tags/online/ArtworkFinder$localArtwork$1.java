package com.sonora.player.tags.online;

import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class ArtworkFinder$localArtwork$1 extends ContinuationImpl {
    public ArtworkFinder L$0;
    public Object L$1;
    public Object L$2;
    public File L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ArtworkFinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkFinder$localArtwork$1(ArtworkFinder artworkFinder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = artworkFinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.localArtwork(null, null, this);
    }
}
