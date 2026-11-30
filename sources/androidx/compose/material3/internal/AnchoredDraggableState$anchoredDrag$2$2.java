package androidx.compose.material3.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class AnchoredDraggableState$anchoredDrag$2$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AnchoredDraggableState$draggableState$1$drag$2 $block;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AnchoredDraggableState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$anchoredDrag$2$2(AnchoredDraggableState$draggableState$1$drag$2 anchoredDraggableState$draggableState$1$drag$2, AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(2, continuation);
        this.$block = anchoredDraggableState$draggableState$1$drag$2;
        this.this$0 = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AnchoredDraggableState$anchoredDrag$2$2 anchoredDraggableState$anchoredDrag$2$2 = new AnchoredDraggableState$anchoredDrag$2$2(this.$block, this.this$0, continuation);
        anchoredDraggableState$anchoredDrag$2$2.L$0 = obj;
        return anchoredDraggableState$anchoredDrag$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnchoredDraggableState$anchoredDrag$2$2) create((MapDraggableAnchors) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MapDraggableAnchors mapDraggableAnchors = (MapDraggableAnchors) this.L$0;
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
            this.label = 1;
            if (this.$block.invoke(anchoredDraggableState$anchoredDragScope$1, mapDraggableAnchors, this) == coroutineSingletons) {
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
