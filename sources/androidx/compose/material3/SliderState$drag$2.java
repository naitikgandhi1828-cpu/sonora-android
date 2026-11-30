package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.MutatorMutex$mutateWith$2;
import androidx.compose.foundation.gestures.DraggableNode$drag$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class SliderState$drag$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ DraggableNode$drag$2 $block;
    public int label;
    public final /* synthetic */ SliderState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderState$drag$2(SliderState sliderState, DraggableNode$drag$2 draggableNode$drag$2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sliderState;
        this.$block = draggableNode$drag$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderState$drag$2(this.this$0, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderState$drag$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        SliderState sliderState = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sliderState.isDragging$delegate.setValue(Boolean.TRUE);
            this.label = 1;
            MutatePriority mutatePriority = MutatePriority.UserInput;
            DraggableNode$drag$2 draggableNode$drag$2 = this.$block;
            MutatorMutex mutatorMutex = sliderState.scrollMutex;
            mutatorMutex.getClass();
            if (JobKt.coroutineScope(new MutatorMutex$mutateWith$2(mutatePriority, mutatorMutex, draggableNode$drag$2, sliderState.dragScope, null), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        sliderState.isDragging$delegate.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
