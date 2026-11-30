package kotlinx.coroutines.flow;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.audio.EQRouteMemory$start$4;
import com.sonora.player.audio.PlaybackService$onCreate$1;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.MatcherMatchResult;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.flow.internal.NopCollector;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.Symbol;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public abstract class FlowKt {
    public static final Symbol NO_VALUE = new Symbol("NO_VALUE", 0);
    public static final Symbol NONE = new Symbol("NONE", 0);
    public static final Symbol PENDING = new Symbol("PENDING", 0);

    public static SharedFlowImpl MutableSharedFlow$default(int i, int i2, BufferOverflow bufferOverflow, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if (i < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("replay cannot be negative, but was ", i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("extraBufferCapacity cannot be negative, but was ", i2).toString());
        }
        if (i <= 0 && i2 <= 0 && bufferOverflow != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
        }
        int i4 = i2 + i;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        return new SharedFlowImpl(i, i4, bufferOverflow);
    }

    public static final StateFlowImpl MutableStateFlow(Object obj) {
        if (obj == null) {
            obj = ChannelFlowKt.NULL;
        }
        return new StateFlowImpl(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void access$emitAbort$FlowKt__LimitKt(FlowCollector flowCollector, Object obj, Object obj2, ContinuationImpl continuationImpl) {
        FlowKt__LimitKt$emitAbort$1 flowKt__LimitKt$emitAbort$1;
        int i;
        if (continuationImpl instanceof FlowKt__LimitKt$emitAbort$1) {
            flowKt__LimitKt$emitAbort$1 = (FlowKt__LimitKt$emitAbort$1) continuationImpl;
            int i2 = flowKt__LimitKt$emitAbort$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$emitAbort$1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = flowKt__LimitKt$emitAbort$1.result;
                Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = flowKt__LimitKt$emitAbort$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    flowKt__LimitKt$emitAbort$1.L$0 = obj2;
                    flowKt__LimitKt$emitAbort$1.label = 1;
                    if (flowCollector.emit(obj, flowKt__LimitKt$emitAbort$1) == obj4) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = flowKt__LimitKt$emitAbort$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                }
                throw new AbortFlowException(obj2);
            }
        }
        flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(continuationImpl);
        Object obj32 = flowKt__LimitKt$emitAbort$1.result;
        Object obj42 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = flowKt__LimitKt$emitAbort$1.label;
        if (i != 0) {
        }
        throw new AbortFlowException(obj2);
    }

    public static final void access$setBufferAt(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static Flow buffer$default(Flow flow, int i) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i).toString());
        }
        if (i == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i = 0;
        }
        boolean z = flow instanceof FusibleFlow;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        return z ? ((FusibleFlow) flow).fuse(emptyCoroutineContext, i, bufferOverflow) : new ChannelFlowOperatorImpl(flow, emptyCoroutineContext, i, bufferOverflow);
    }

    public static final Object collectLatest(Flow flow, Function2 function2, SuspendLambda suspendLambda) {
        int i = FlowKt__MergeKt.$r8$clinit;
        Object collect = buffer$default(new ChannelFlowTransformLatest(new FlowKt__MergeKt$mapLatest$1(function2, null), flow, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), 0).collect(NopCollector.INSTANCE, suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (collect != coroutineSingletons) {
            collect = unit;
        }
        return collect == coroutineSingletons ? collect : unit;
    }

    public static final Flow distinctUntilChanged(Flow flow) {
        if (flow instanceof StateFlow) {
            return flow;
        }
        if (!(flow instanceof DistinctFlowImpl)) {
            return new DistinctFlowImpl(flow);
        }
        ((DistinctFlowImpl) flow).getClass();
        return flow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0052, B:19:0x0067, B:21:0x006f, B:32:0x0047, B:34:0x004e), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r8v5, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r8v7, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0081 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object emitAllImpl$FlowKt__ChannelsKt(FlowCollector flowCollector, ProducerCoroutine producerCoroutine, boolean z, ContinuationImpl continuationImpl) {
        FlowKt__ChannelsKt$emitAllImpl$1 flowKt__ChannelsKt$emitAllImpl$1;
        int i;
        BufferedChannel.BufferedChannelIterator it;
        ProducerCoroutine producerCoroutine2;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
        FlowCollector flowCollector2;
        Object hasNext;
        try {
            if (continuationImpl instanceof FlowKt__ChannelsKt$emitAllImpl$1) {
                flowKt__ChannelsKt$emitAllImpl$1 = (FlowKt__ChannelsKt$emitAllImpl$1) continuationImpl;
                int i2 = flowKt__ChannelsKt$emitAllImpl$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    flowKt__ChannelsKt$emitAllImpl$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = flowKt__ChannelsKt$emitAllImpl$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = flowKt__ChannelsKt$emitAllImpl$1.label;
                    CancellationException cancellationException = null;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        it = producerCoroutine.iterator();
                        producerCoroutine = producerCoroutine;
                        flowKt__ChannelsKt$emitAllImpl$1.L$0 = flowCollector;
                        flowKt__ChannelsKt$emitAllImpl$1.L$1 = producerCoroutine;
                        flowKt__ChannelsKt$emitAllImpl$1.L$2 = it;
                        flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z;
                        flowKt__ChannelsKt$emitAllImpl$1.label = 1;
                        hasNext = it.hasNext(flowKt__ChannelsKt$emitAllImpl$1);
                        if (hasNext == coroutineSingletons) {
                        }
                    } else if (i == 1) {
                        z = flowKt__ChannelsKt$emitAllImpl$1.Z$0;
                        bufferedChannelIterator = flowKt__ChannelsKt$emitAllImpl$1.L$2;
                        ?? r8 = flowKt__ChannelsKt$emitAllImpl$1.L$1;
                        flowCollector2 = flowKt__ChannelsKt$emitAllImpl$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        producerCoroutine2 = r8;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = flowKt__ChannelsKt$emitAllImpl$1.Z$0;
                        bufferedChannelIterator = flowKt__ChannelsKt$emitAllImpl$1.L$2;
                        ?? r82 = flowKt__ChannelsKt$emitAllImpl$1.L$1;
                        flowCollector2 = flowKt__ChannelsKt$emitAllImpl$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        ProducerCoroutine producerCoroutine3 = r82;
                        it = bufferedChannelIterator;
                        flowCollector = flowCollector2;
                        producerCoroutine = producerCoroutine3;
                        flowKt__ChannelsKt$emitAllImpl$1.L$0 = flowCollector;
                        flowKt__ChannelsKt$emitAllImpl$1.L$1 = producerCoroutine;
                        flowKt__ChannelsKt$emitAllImpl$1.L$2 = it;
                        flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z;
                        flowKt__ChannelsKt$emitAllImpl$1.label = 1;
                        hasNext = it.hasNext(flowKt__ChannelsKt$emitAllImpl$1);
                        if (hasNext == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        flowCollector2 = flowCollector;
                        bufferedChannelIterator = it;
                        obj = hasNext;
                        producerCoroutine2 = producerCoroutine;
                        if (((Boolean) obj).booleanValue()) {
                            if (z) {
                                producerCoroutine2.cancel(null);
                            }
                            return Unit.INSTANCE;
                        }
                        Object next = bufferedChannelIterator.next();
                        flowKt__ChannelsKt$emitAllImpl$1.L$0 = flowCollector2;
                        flowKt__ChannelsKt$emitAllImpl$1.L$1 = producerCoroutine2;
                        flowKt__ChannelsKt$emitAllImpl$1.L$2 = bufferedChannelIterator;
                        flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z;
                        flowKt__ChannelsKt$emitAllImpl$1.label = 2;
                        producerCoroutine3 = producerCoroutine2;
                        if (flowCollector2.emit(next, flowKt__ChannelsKt$emitAllImpl$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        it = bufferedChannelIterator;
                        flowCollector = flowCollector2;
                        producerCoroutine = producerCoroutine3;
                        flowKt__ChannelsKt$emitAllImpl$1.L$0 = flowCollector;
                        flowKt__ChannelsKt$emitAllImpl$1.L$1 = producerCoroutine;
                        flowKt__ChannelsKt$emitAllImpl$1.L$2 = it;
                        flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z;
                        flowKt__ChannelsKt$emitAllImpl$1.label = 1;
                        hasNext = it.hasNext(flowKt__ChannelsKt$emitAllImpl$1);
                        if (hasNext == coroutineSingletons) {
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        flowKt__ChannelsKt$emitAllImpl$1 = new FlowKt__ChannelsKt$emitAllImpl$1(continuationImpl);
        Object obj2 = flowKt__ChannelsKt$emitAllImpl$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = flowKt__ChannelsKt$emitAllImpl$1.label;
        CancellationException cancellationException2 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object first(Flow flow, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Object obj;
        int i;
        Object obj2;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        PlaybackService$onCreate$1.AnonymousClass2 anonymousClass2;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) continuationImpl;
            int i2 = flowKt__ReduceKt$first$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = flowKt__ReduceKt$first$1.result;
                obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = flowKt__ReduceKt$first$1.label;
                obj2 = ChannelFlowKt.NULL;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    ref$ObjectRef2.element = obj2;
                    PlaybackService$onCreate$1.AnonymousClass2 anonymousClass22 = new PlaybackService$onCreate$1.AnonymousClass2(5, ref$ObjectRef2);
                    try {
                        flowKt__ReduceKt$first$1.L$0 = ref$ObjectRef2;
                        flowKt__ReduceKt$first$1.L$1 = anonymousClass22;
                        flowKt__ReduceKt$first$1.label = 1;
                        if (flow.collect(anonymousClass22, flowKt__ReduceKt$first$1) != obj) {
                            ref$ObjectRef = ref$ObjectRef2;
                        }
                    } catch (AbortFlowException e2) {
                        ref$ObjectRef = ref$ObjectRef2;
                        e = e2;
                        anonymousClass2 = anonymousClass22;
                        if (e.owner != anonymousClass2) {
                        }
                        obj = ref$ObjectRef.element;
                        if (obj == obj2) {
                        }
                        return obj;
                    }
                    return obj;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                anonymousClass2 = flowKt__ReduceKt$first$1.L$1;
                ref$ObjectRef = flowKt__ReduceKt$first$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                } catch (AbortFlowException e3) {
                    e = e3;
                    if (e.owner != anonymousClass2) {
                        throw e;
                    }
                    obj = ref$ObjectRef.element;
                    if (obj == obj2) {
                    }
                    return obj;
                }
                obj = ref$ObjectRef.element;
                if (obj == obj2) {
                    throw new NoSuchElementException("Expected at least one element");
                }
                return obj;
            }
        }
        flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuationImpl);
        Object obj32 = flowKt__ReduceKt$first$1.result;
        obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = flowKt__ReduceKt$first$1.label;
        obj2 = ChannelFlowKt.NULL;
        if (i != 0) {
        }
        obj = ref$ObjectRef.element;
        if (obj == obj2) {
        }
        return obj;
    }

    public static final ReadonlyStateFlow stateIn(ConnectionPool connectionPool, ContextScope contextScope, StartedWhileSubscribed startedWhileSubscribed, Float f) {
        Channel.Factory.getClass();
        Channel.Factory factory = Channel.Factory.$$INSTANCE;
        MatcherMatchResult matcherMatchResult = new MatcherMatchResult(connectionPool, EmptyCoroutineContext.INSTANCE);
        StateFlowImpl MutableStateFlow = MutableStateFlow(f);
        JobKt.launch(contextScope, (CoroutineContext) matcherMatchResult.input, startedWhileSubscribed.equals(SharingStarted$Companion.Eagerly) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(startedWhileSubscribed, (Flow) matcherMatchResult.matcher, MutableStateFlow, f, null));
        return new ReadonlyStateFlow(MutableStateFlow);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object first(Flow flow, Function2 function2, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Object obj;
        int i;
        Object obj2;
        Function2 function22;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        EQRouteMemory$start$4.AnonymousClass2 anonymousClass2;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuationImpl;
            int i2 = flowKt__ReduceKt$first$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i2 - Integer.MIN_VALUE;
                Object obj3 = flowKt__ReduceKt$first$3.result;
                obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = flowKt__ReduceKt$first$3.label;
                obj2 = ChannelFlowKt.NULL;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    ref$ObjectRef2.element = obj2;
                    EQRouteMemory$start$4.AnonymousClass2 anonymousClass22 = new EQRouteMemory$start$4.AnonymousClass2(function2, ref$ObjectRef2);
                    try {
                        flowKt__ReduceKt$first$3.L$0 = function2;
                        flowKt__ReduceKt$first$3.L$1 = ref$ObjectRef2;
                        flowKt__ReduceKt$first$3.L$2 = anonymousClass22;
                        flowKt__ReduceKt$first$3.label = 1;
                        if (flow.collect(anonymousClass22, flowKt__ReduceKt$first$3) != obj) {
                            function22 = function2;
                            ref$ObjectRef = ref$ObjectRef2;
                        }
                    } catch (AbortFlowException e2) {
                        function22 = function2;
                        ref$ObjectRef = ref$ObjectRef2;
                        e = e2;
                        anonymousClass2 = anonymousClass22;
                        if (e.owner != anonymousClass2) {
                        }
                        obj = ref$ObjectRef.element;
                        if (obj == obj2) {
                        }
                        return obj;
                    }
                    return obj;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                anonymousClass2 = flowKt__ReduceKt$first$3.L$2;
                ref$ObjectRef = flowKt__ReduceKt$first$3.L$1;
                function22 = flowKt__ReduceKt$first$3.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                } catch (AbortFlowException e3) {
                    e = e3;
                    if (e.owner != anonymousClass2) {
                        throw e;
                    }
                    obj = ref$ObjectRef.element;
                    if (obj == obj2) {
                    }
                    return obj;
                }
                obj = ref$ObjectRef.element;
                if (obj == obj2) {
                    throw new NoSuchElementException("Expected at least one element matching the predicate " + function22);
                }
                return obj;
            }
        }
        flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
        Object obj32 = flowKt__ReduceKt$first$3.result;
        obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = flowKt__ReduceKt$first$3.label;
        obj2 = ChannelFlowKt.NULL;
        if (i != 0) {
        }
        obj = ref$ObjectRef.element;
        if (obj == obj2) {
        }
        return obj;
    }
}
