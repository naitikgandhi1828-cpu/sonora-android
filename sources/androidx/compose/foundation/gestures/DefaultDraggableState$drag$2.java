package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.MutatorMutex$mutateWith$2;
import androidx.compose.material3.SliderState$dragScope$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class DefaultDraggableState$drag$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ DraggableNode$drag$2 $block;
    public int label;
    public final /* synthetic */ DefaultDraggableState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDraggableState$drag$2(DefaultDraggableState defaultDraggableState, DraggableNode$drag$2 draggableNode$drag$2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultDraggableState;
        this.$block = draggableNode$drag$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultDraggableState$drag$2(this.this$0, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultDraggableState$drag$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultDraggableState defaultDraggableState = this.this$0;
            MutatorMutex mutatorMutex = defaultDraggableState.scrollMutex;
            SliderState$dragScope$1 sliderState$dragScope$1 = defaultDraggableState.dragScope;
            this.label = 1;
            MutatePriority mutatePriority = MutatePriority.UserInput;
            DraggableNode$drag$2 draggableNode$drag$2 = this.$block;
            mutatorMutex.getClass();
            if (JobKt.coroutineScope(new MutatorMutex$mutateWith$2(mutatePriority, mutatorMutex, draggableNode$drag$2, sliderState$dragScope$1, null), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
