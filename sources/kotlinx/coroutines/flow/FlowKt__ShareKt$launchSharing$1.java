package kotlinx.coroutines.flow;

import coil.network.HttpException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.MatcherMatchResult;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Float $initialValue;
    public final /* synthetic */ StateFlowImpl $shared;
    public final /* synthetic */ StartedWhileSubscribed $started;
    public final /* synthetic */ Flow $upstream;
    public int label;

    /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ int I$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(this.I$0 > 0);
        }
    }

    /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Float $initialValue;
        public final /* synthetic */ StateFlowImpl $shared;
        public final /* synthetic */ Flow $upstream;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow flow, StateFlowImpl stateFlowImpl, Float f, Continuation continuation) {
            super(2, continuation);
            this.$upstream = flow;
            this.$shared = stateFlowImpl;
            this.$initialValue = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((SharingCommand) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int ordinal = ((SharingCommand) this.L$0).ordinal();
                StateFlowImpl stateFlowImpl = this.$shared;
                if (ordinal == 0) {
                    this.label = 1;
                    if (this.$upstream.collect(stateFlowImpl, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new HttpException();
                    }
                    Symbol symbol = FlowKt.NO_VALUE;
                    Float f = this.$initialValue;
                    if (f == symbol) {
                        stateFlowImpl.getClass();
                        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                    }
                    stateFlowImpl.updateState(null, f);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharing$1(StartedWhileSubscribed startedWhileSubscribed, Flow flow, StateFlowImpl stateFlowImpl, Float f, Continuation continuation) {
        super(2, continuation);
        this.$started = startedWhileSubscribed;
        this.$upstream = flow;
        this.$shared = stateFlowImpl;
        this.$initialValue = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt__ShareKt$launchSharing$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Flow flow = this.$upstream;
        StateFlowImpl stateFlowImpl = this.$shared;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 3;
                    if (flow.collect(stateFlowImpl, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        StartedLazily startedLazily = SharingStarted$Companion.Eagerly;
        StartedWhileSubscribed startedWhileSubscribed = this.$started;
        if (startedWhileSubscribed == startedLazily) {
            this.label = 1;
            if (flow.collect(stateFlowImpl, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (startedWhileSubscribed == SharingStarted$Companion.Lazily) {
            SubscriptionCountStateFlow subscriptionCount = stateFlowImpl.getSubscriptionCount();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
            this.label = 2;
            if (FlowKt.first(subscriptionCount, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            this.label = 3;
            if (flow.collect(stateFlowImpl, this) == coroutineSingletons) {
            }
        } else {
            SubscriptionCountStateFlow subscriptionCount2 = stateFlowImpl.getSubscriptionCount();
            StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(startedWhileSubscribed, null);
            int i2 = FlowKt__MergeKt.$r8$clinit;
            Flow distinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.distinctUntilChanged(new MatcherMatchResult(new ChannelFlowTransformLatest(startedWhileSubscribed$command$1, subscriptionCount2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), new StartedWhileSubscribed$command$2(2, null))));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(flow, stateFlowImpl, this.$initialValue, null);
            this.label = 4;
            if (FlowKt.collectLatest(distinctUntilChanged, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }
}
