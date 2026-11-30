package com.sonora.player.ui.common;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class DialogsKt$ToastHost$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ToastMessage $message;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogsKt$ToastHost$1$1(ToastMessage toastMessage, Continuation continuation) {
        super(2, continuation);
        this.$message = toastMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DialogsKt$ToastHost$1$1(this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DialogsKt$ToastHost$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        ToastMessage toastMessage = this.$message;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (toastMessage != null) {
                this.label = 1;
                if (JobKt.delay(toastMessage.durationMillis, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
        long j = toastMessage.id;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = Toasts.current$delegate;
        ToastMessage toastMessage2 = (ToastMessage) parcelableSnapshotMutableState2.getValue();
        if (toastMessage2 != null && toastMessage2.id == j) {
            parcelableSnapshotMutableState2.setValue(null);
        }
        return Unit.INSTANCE;
    }
}
