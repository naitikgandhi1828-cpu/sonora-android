package sh.calvin.reorderable;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import sh.calvin.reorderable.Scroller;

/* loaded from: classes.dex */
public final class ReorderableLazyCollectionState$moveDraggingItemToEnd$1 extends ContinuationImpl {
    public ReorderableLazyListState L$0;
    public Scroller.Direction L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ReorderableLazyListState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableLazyCollectionState$moveDraggingItemToEnd$1(ReorderableLazyListState reorderableLazyListState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = reorderableLazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ReorderableLazyListState.access$moveDraggingItemToEnd(this.this$0, null, this);
    }
}
