package com.sonora.player.ui.browse;

import com.sonora.player.ui.common.ThemeManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ThemeManager $themes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootViewKt$RootView$2$1(ThemeManager themeManager, Continuation continuation) {
        super(2, continuation);
        this.$themes = themeManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RootViewKt$RootView$2$1(this.$themes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RootViewKt$RootView$2$1 rootViewKt$RootView$2$1 = (RootViewKt$RootView$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        rootViewKt$RootView$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        this.$themes.recomputeArtworkColours();
        return Unit.INSTANCE;
    }
}
