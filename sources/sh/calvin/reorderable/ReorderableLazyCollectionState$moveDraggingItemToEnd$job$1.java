package sh.calvin.reorderable;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ReorderableLazyListKt$toLazyCollectionItemInfo$1 $draggingItem;
    public final /* synthetic */ ReorderableLazyListKt$toLazyCollectionItemInfo$1 $targetItem;
    public int label;
    public final /* synthetic */ ReorderableLazyListState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1(Continuation continuation, ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$1, ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$12, ReorderableLazyListState reorderableLazyListState) {
        super(2, continuation);
        this.$targetItem = reorderableLazyListKt$toLazyCollectionItemInfo$1;
        this.this$0 = reorderableLazyListState;
        this.$draggingItem = reorderableLazyListKt$toLazyCollectionItemInfo$12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReorderableLazyListState reorderableLazyListState = this.this$0;
        return new ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1(continuation, this.$targetItem, this.$draggingItem, reorderableLazyListState);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$1 = this.$targetItem;
            if (reorderableLazyListKt$toLazyCollectionItemInfo$1 != null) {
                this.label = 1;
                if (ReorderableLazyListState.access$moveItems(this.this$0, this.$draggingItem, reorderableLazyListKt$toLazyCollectionItemInfo$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
