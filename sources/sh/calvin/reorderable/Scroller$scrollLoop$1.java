package sh.calvin.reorderable;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import sh.calvin.reorderable.Scroller;

/* loaded from: classes.dex */
public final class Scroller$scrollLoop$1 extends ContinuationImpl {
    public float F$0;
    public Scroller L$0;
    public Scroller.ScrollInfo L$1;
    public Scroller.Direction L$2;
    public Function0 L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Scroller this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scroller$scrollLoop$1(Scroller scroller, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = scroller;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return Scroller.access$scrollLoop(this.this$0, this);
    }
}
