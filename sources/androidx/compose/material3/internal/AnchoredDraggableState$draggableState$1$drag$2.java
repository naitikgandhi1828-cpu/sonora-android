package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.DraggableNode$drag$2;
import androidx.compose.material3.SliderState$dragScope$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public final class AnchoredDraggableState$draggableState$1$drag$2 extends SuspendLambda implements Function3 {
    public final /* synthetic */ DraggableNode$drag$2 $block;
    public int label;
    public final /* synthetic */ AnchoredDraggableState$draggableState$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$draggableState$1$drag$2(AnchoredDraggableState$draggableState$1 anchoredDraggableState$draggableState$1, DraggableNode$drag$2 draggableNode$drag$2, Continuation continuation) {
        super(3, continuation);
        this.this$0 = anchoredDraggableState$draggableState$1;
        this.$block = draggableNode$drag$2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DraggableNode$drag$2 draggableNode$drag$2 = this.$block;
        return new AnchoredDraggableState$draggableState$1$drag$2(this.this$0, draggableNode$drag$2, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SliderState$dragScope$1 sliderState$dragScope$1 = this.this$0.dragScope;
            this.label = 1;
            if (this.$block.invoke(sliderState$dragScope$1, this) == coroutineSingletons) {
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
