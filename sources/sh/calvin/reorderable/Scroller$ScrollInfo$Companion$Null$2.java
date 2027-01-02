package sh.calvin.reorderable;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Scroller$ScrollInfo$Companion$Null$2 extends SuspendLambda implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Scroller$ScrollInfo$Companion$Null$2 scroller$ScrollInfo$Companion$Null$2 = new Scroller$ScrollInfo$Companion$Null$2(1, (Continuation) obj);
        Unit unit = Unit.INSTANCE;
        scroller$ScrollInfo$Companion$Null$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }
}
