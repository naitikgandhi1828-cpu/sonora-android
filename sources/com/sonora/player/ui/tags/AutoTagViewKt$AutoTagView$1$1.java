package com.sonora.player.ui.tags;

import com.sonora.player.tags.online.OnlineTagLookup;
import com.sonora.player.ui.tags.LookupPhase;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class AutoTagViewKt$AutoTagView$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AutoTagModel $model;
    public final /* synthetic */ ContextScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTagViewKt$AutoTagView$1$1(AutoTagModel autoTagModel, ContextScope contextScope, Continuation continuation) {
        super(2, continuation);
        this.$model = autoTagModel;
        this.$scope = contextScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AutoTagViewKt$AutoTagView$1$1(this.$model, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AutoTagViewKt$AutoTagView$1$1 autoTagViewKt$AutoTagView$1$1 = (AutoTagViewKt$AutoTagView$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        autoTagViewKt$AutoTagView$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        AutoTagModel autoTagModel = this.$model;
        if (Intrinsics.areEqual((LookupPhase) autoTagModel.phase$delegate.getValue(), LookupPhase.Idle.INSTANCE) && ((OnlineTagLookup.SongResults) autoTagModel.outcome$delegate.getValue()) == null && autoTagModel.getTrimmedQuery().length() > 0) {
            autoTagModel.runSearch(this.$scope);
        }
        return Unit.INSTANCE;
    }
}
