package com.sonora.player.tags.online;

import java.util.LinkedHashMap;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class OnlineTagLookup$searchCovers$1 extends ContinuationImpl {
    public String L$0;
    public String L$1;
    public LinkedHashMap L$2;
    public LinkedHashMap L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OnlineTagLookup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineTagLookup$searchCovers$1(OnlineTagLookup onlineTagLookup, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = onlineTagLookup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.searchCovers(null, null, null, null, this);
    }
}
