package com.sonora.player.ui.browse;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class PlayerTransition$run$1 extends ContinuationImpl {
    public float F$0;
    public int I$0;
    public PlayerTransition L$0;
    public PlayerTransitionMath$Style L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayerTransition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerTransition$run$1(PlayerTransition playerTransition, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = playerTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return PlayerTransition.access$run(this.this$0, 0.0f, this);
    }
}
