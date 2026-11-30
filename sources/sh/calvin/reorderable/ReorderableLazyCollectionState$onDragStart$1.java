package sh.calvin.reorderable;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class ReorderableLazyCollectionState$onDragStart$1 extends ContinuationImpl {
    public long J$0;
    public ReorderableLazyListState L$0;
    public Long L$1;
    public ReorderableLazyListKt$toLazyCollectionItemInfo$1 L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ReorderableLazyListState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableLazyCollectionState$onDragStart$1(ReorderableLazyListState reorderableLazyListState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = reorderableLazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m764onDragStartd4ec7I$reorderable_release(null, 0L, this);
    }
}
