package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.SafeCollector;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class AbstractFlow$collect$1 extends ContinuationImpl {
    public SafeCollector L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConnectionPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFlow$collect$1(ConnectionPool connectionPool, Continuation continuation) {
        super(continuation);
        this.this$0 = connectionPool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
