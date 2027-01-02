package kotlin.text;

import coil.util.Collections;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1;
import kotlinx.coroutines.flow.StartedWhileSubscribed$command$2;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* loaded from: classes.dex */
public final class MatcherMatchResult implements Flow {
    public final Object input;
    public final Object matcher;

    public /* synthetic */ MatcherMatchResult(Object obj, Object obj2) {
        this.matcher = obj;
        this.input = obj2;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object collect = ((ChannelFlowTransformLatest) this.matcher).collect(new FlowKt__LimitKt$take$2$1(new Ref$BooleanRef(), flowCollector, (StartedWhileSubscribed$command$2) this.input, 4), continuation);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }

    public IntRange getRange() {
        Matcher matcher = (Matcher) this.matcher;
        return Collections.until(matcher.start(), matcher.end());
    }

    public MatcherMatchResult(Matcher matcher, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.matcher = matcher;
        this.input = input;
    }
}
