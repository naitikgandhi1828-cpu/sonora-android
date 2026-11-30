package com.sonora.player.ui.tags;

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
public final class CoverPickerViewKt$CoverPickerView$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ CoverPickerModel $model;
    public final /* synthetic */ ContextScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverPickerViewKt$CoverPickerView$1$1(CoverPickerModel coverPickerModel, ContextScope contextScope, Continuation continuation) {
        super(2, continuation);
        this.$model = coverPickerModel;
        this.$scope = contextScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoverPickerViewKt$CoverPickerView$1$1(this.$model, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoverPickerViewKt$CoverPickerView$1$1 coverPickerViewKt$CoverPickerView$1$1 = (CoverPickerViewKt$CoverPickerView$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        coverPickerViewKt$CoverPickerView$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        CoverPickerModel coverPickerModel = this.$model;
        if (Intrinsics.areEqual((LookupPhase) coverPickerModel.phase$delegate.getValue(), LookupPhase.Idle.INSTANCE)) {
            coverPickerModel.search(this.$scope);
        }
        return Unit.INSTANCE;
    }
}
