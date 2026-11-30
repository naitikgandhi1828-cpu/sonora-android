package com.sonora.player.tags.online;

import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class OnlineTagLookup$attempt$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
        Object m682access$attemptgIAlus = OnlineTagLookup.m682access$attemptgIAlus(null, this);
        return m682access$attemptgIAlus == CoroutineSingletons.COROUTINE_SUSPENDED ? m682access$attemptgIAlus : new Result(m682access$attemptgIAlus);
    }
}
