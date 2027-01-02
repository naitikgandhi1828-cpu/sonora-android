package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.InlineList;

/* loaded from: classes.dex */
public final /* synthetic */ class BufferedChannel$bindCancellationFun$2 extends FunctionReferenceImpl implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function1 function1 = ((BufferedChannel) this.receiver).onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        InlineList.callUndeliveredElement(function1, obj2, (CoroutineContext) obj3);
        return Unit.INSTANCE;
    }
}
