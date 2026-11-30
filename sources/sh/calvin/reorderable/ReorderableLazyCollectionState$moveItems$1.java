package sh.calvin.reorderable;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class ReorderableLazyCollectionState$moveItems$1 extends ContinuationImpl {
    public ReorderableLazyListState L$0;
    public Object L$1;
    public ReorderableLazyListKt$toLazyCollectionItemInfo$1 L$2;
    public Mutex L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ReorderableLazyListState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableLazyCollectionState$moveItems$1(ReorderableLazyListState reorderableLazyListState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = reorderableLazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ReorderableLazyListState.access$moveItems(this.this$0, null, null, this);
    }
}
