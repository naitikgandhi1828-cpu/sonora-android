package com.sonora.player.library;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import coil.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$regroup$1$groups$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AbstractPersistentList $snapshot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$regroup$1$groups$1(AbstractPersistentList abstractPersistentList, Continuation continuation) {
        super(2, continuation);
        this.$snapshot = abstractPersistentList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$regroup$1$groups$1(this.$snapshot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$regroup$1$groups$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        return Collections.build(this.$snapshot);
    }
}
