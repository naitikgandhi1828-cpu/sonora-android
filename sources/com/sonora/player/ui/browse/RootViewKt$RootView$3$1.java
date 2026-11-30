package com.sonora.player.ui.browse;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $errorMessage;
    public final /* synthetic */ MutableState $showErrorAlert$delegate;
    public final /* synthetic */ boolean $showFullPlayer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootViewKt$RootView$3$1(String str, boolean z, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$errorMessage = str;
        this.$showFullPlayer = z;
        this.$showErrorAlert$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RootViewKt$RootView$3$1(this.$errorMessage, this.$showFullPlayer, this.$showErrorAlert$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RootViewKt$RootView$3$1 rootViewKt$RootView$3$1 = (RootViewKt$RootView$3$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        rootViewKt$RootView$3$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        boolean z = (this.$errorMessage == null || this.$showFullPlayer) ? false : true;
        List list = RootViewKt.tabs;
        this.$showErrorAlert$delegate.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }
}
