package sh.calvin.reorderable;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class Scroller$stop$1 extends ContinuationImpl {
    public Scroller L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Scroller this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scroller$stop$1(Scroller scroller, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = scroller;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.stop$reorderable_release(this);
    }
}
