package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class MusicBrainzLookup$searchCovers$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MusicBrainzLookup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBrainzLookup$searchCovers$1(MusicBrainzLookup musicBrainzLookup, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = musicBrainzLookup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.searchCovers(null, null, this);
    }
}
