package com.sonora.player.ui.dsp;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class EqualizerViewKt$EQBandSlider$2$1$1$decided$1 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ PointerInputChange $down;
    public final /* synthetic */ Ref$ObjectRef $last;
    public final /* synthetic */ boolean $onTrack;
    public final /* synthetic */ float $slop;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EqualizerViewKt$EQBandSlider$2$1$1$decided$1(Ref$ObjectRef ref$ObjectRef, PointerInputChange pointerInputChange, float f, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$last = ref$ObjectRef;
        this.$down = pointerInputChange;
        this.$slop = f;
        this.$onTrack = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EqualizerViewKt$EQBandSlider$2$1$1$decided$1 equalizerViewKt$EQBandSlider$2$1$1$decided$1 = new EqualizerViewKt$EQBandSlider$2$1$1$decided$1(this.$last, this.$down, this.$slop, this.$onTrack, continuation);
        equalizerViewKt$EQBandSlider$2$1$1$decided$1.L$0 = obj;
        return equalizerViewKt$EQBandSlider$2$1$1$decided$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EqualizerViewKt$EQBandSlider$2$1$1$decided$1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            PointerInputChange pointerInputChange = this.$down;
            Ref$ObjectRef ref$ObjectRef2 = this.$last;
            this.L$0 = ref$ObjectRef2;
            this.label = 1;
            obj = DspEntryKt.m704access$awaitLiftOrMoveyWg3dCc(pointerEventHandlerCoroutine, pointerInputChange.id, pointerInputChange.position, this.$slop, this.$onTrack, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ref$ObjectRef.element = obj;
        return Boolean.TRUE;
    }
}
