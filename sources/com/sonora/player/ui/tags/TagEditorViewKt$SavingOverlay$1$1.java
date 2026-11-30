package com.sonora.player.ui.tags;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class TagEditorViewKt$SavingOverlay$1$1 extends SuspendLambda implements Function2 {
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorViewKt$SavingOverlay$1$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TagEditorViewKt$SavingOverlay$1$1 tagEditorViewKt$SavingOverlay$1$1 = (TagEditorViewKt$SavingOverlay$1$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        tagEditorViewKt$SavingOverlay$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }
}
