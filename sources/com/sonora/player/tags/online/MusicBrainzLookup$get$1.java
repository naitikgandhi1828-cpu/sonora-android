package com.sonora.player.tags.online;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class MusicBrainzLookup$get$1 extends ContinuationImpl {
    public KSerializer L$0;
    public String L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MusicBrainzLookup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBrainzLookup$get$1(MusicBrainzLookup musicBrainzLookup, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = musicBrainzLookup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.get(null, null, null, this);
    }
}
