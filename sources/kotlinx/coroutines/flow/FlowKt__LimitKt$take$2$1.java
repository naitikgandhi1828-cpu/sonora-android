package kotlinx.coroutines.flow;

import androidx.compose.animation.core.Transition;
import androidx.compose.material3.internal.AnchoredDragFinishedSignal;
import androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2;
import androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$emit$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScopeImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;
import kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1;
import kotlinx.coroutines.internal.InlineList;

/* loaded from: classes.dex */
public final class FlowKt__LimitKt$take$2$1 implements FlowCollector {
    public final Object $consumed;
    public final Object $ownershipMarker;
    public final /* synthetic */ int $r8$classId;
    public final Object $this_flow;

    public /* synthetic */ FlowKt__LimitKt$take$2$1(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$consumed = obj;
        this.$this_flow = obj2;
        this.$ownershipMarker = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e4  */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$take$2$1$emit$1 flowKt__LimitKt$take$2$1$emit$1;
        int i;
        boolean z;
        AnchoredDraggableKt$restartable$2$1$emit$1 anchoredDraggableKt$restartable$2$1$emit$1;
        int i2;
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        int i3;
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        int i4;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (continuation instanceof FlowKt__LimitKt$take$2$1$emit$1) {
                    flowKt__LimitKt$take$2$1$emit$1 = (FlowKt__LimitKt$take$2$1$emit$1) continuation;
                    int i5 = flowKt__LimitKt$take$2$1$emit$1.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$take$2$1$emit$1.label = i5 - Integer.MIN_VALUE;
                        Object obj2 = flowKt__LimitKt$take$2$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i = flowKt__LimitKt$take$2$1$emit$1.label;
                        Unit unit = Unit.INSTANCE;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj2);
                            Ref$IntRef ref$IntRef = (Ref$IntRef) this.$consumed;
                            int i6 = ref$IntRef.element + 1;
                            ref$IntRef.element = i6;
                            FlowCollector flowCollector = (FlowCollector) this.$this_flow;
                            if (i6 >= 2) {
                                flowKt__LimitKt$take$2$1$emit$1.label = 2;
                                FlowKt.access$emitAbort$FlowKt__LimitKt(flowCollector, obj, this.$ownershipMarker, flowKt__LimitKt$take$2$1$emit$1);
                                return coroutineSingletons;
                            }
                            flowKt__LimitKt$take$2$1$emit$1.label = 1;
                            if (flowCollector.emit(obj, flowKt__LimitKt$take$2$1$emit$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i != 1 && i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return unit;
                    }
                }
                flowKt__LimitKt$take$2$1$emit$1 = new FlowKt__LimitKt$take$2$1$emit$1(this, continuation);
                Object obj22 = flowKt__LimitKt$take$2$1$emit$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = flowKt__LimitKt$take$2$1$emit$1.label;
                Unit unit2 = Unit.INSTANCE;
                if (i != 0) {
                }
                return unit2;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    Function2 function2 = (Function2) ((MutableState) this.$ownershipMarker).getValue();
                    Transition transition = (Transition) this.$this_flow;
                    z = ((Boolean) function2.invoke(transition.getCurrentState(), transition.targetState$delegate.getValue())).booleanValue();
                } else {
                    z = false;
                }
                ((ProduceStateScopeImpl) this.$consumed).setValue(Boolean.valueOf(z));
                return Unit.INSTANCE;
            case 2:
                if (continuation instanceof AnchoredDraggableKt$restartable$2$1$emit$1) {
                    anchoredDraggableKt$restartable$2$1$emit$1 = (AnchoredDraggableKt$restartable$2$1$emit$1) continuation;
                    int i7 = anchoredDraggableKt$restartable$2$1$emit$1.label;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        anchoredDraggableKt$restartable$2$1$emit$1.label = i7 - Integer.MIN_VALUE;
                        Object obj3 = anchoredDraggableKt$restartable$2$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i2 = anchoredDraggableKt$restartable$2$1$emit$1.label;
                        if (i2 != 0) {
                            ResultKt.throwOnFailure(obj3);
                            Job job = (Job) ((Ref$ObjectRef) this.$consumed).element;
                            if (job != null) {
                                job.cancel(new AnchoredDragFinishedSignal());
                                anchoredDraggableKt$restartable$2$1$emit$1.L$0 = this;
                                anchoredDraggableKt$restartable$2$1$emit$1.L$1 = obj;
                                anchoredDraggableKt$restartable$2$1$emit$1.label = 1;
                                if (job.join(anchoredDraggableKt$restartable$2$1$emit$1) == coroutineSingletons3) {
                                    return coroutineSingletons3;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = anchoredDraggableKt$restartable$2$1$emit$1.L$1;
                            this = anchoredDraggableKt$restartable$2$1$emit$1.L$0;
                            ResultKt.throwOnFailure(obj3);
                        }
                        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.$consumed;
                        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
                        ?? r2 = (SuspendLambda) this.$ownershipMarker;
                        CoroutineScope coroutineScope = (CoroutineScope) this.$this_flow;
                        ref$ObjectRef.element = JobKt.launch$default(coroutineScope, null, coroutineStart, new AnchoredDraggableKt$restartable$2$1$2(r2, obj, coroutineScope, null), 1);
                        return Unit.INSTANCE;
                    }
                }
                anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
                Object obj32 = anchoredDraggableKt$restartable$2$1$emit$1.result;
                CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = anchoredDraggableKt$restartable$2$1$emit$1.label;
                if (i2 != 0) {
                }
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.$consumed;
                CoroutineStart coroutineStart2 = CoroutineStart.UNDISPATCHED;
                ?? r22 = (SuspendLambda) this.$ownershipMarker;
                CoroutineScope coroutineScope2 = (CoroutineScope) this.$this_flow;
                ref$ObjectRef2.element = JobKt.launch$default(coroutineScope2, null, coroutineStart2, new AnchoredDraggableKt$restartable$2$1$2(r22, obj, coroutineScope2, null), 1);
                return Unit.INSTANCE;
            case 3:
                if (continuation instanceof DistinctFlowImpl$collect$2$emit$1) {
                    distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) continuation;
                    int i8 = distinctFlowImpl$collect$2$emit$1.label;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        distinctFlowImpl$collect$2$emit$1.label = i8 - Integer.MIN_VALUE;
                        Object obj4 = distinctFlowImpl$collect$2$emit$1.result;
                        CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i3 = distinctFlowImpl$collect$2$emit$1.label;
                        Unit unit3 = Unit.INSTANCE;
                        if (i3 != 0) {
                            ResultKt.throwOnFailure(obj4);
                            ((DistinctFlowImpl) this.$consumed).getClass();
                            Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.$ownershipMarker;
                            Object obj5 = ref$ObjectRef3.element;
                            if (obj5 == ChannelFlowKt.NULL || !Intrinsics.areEqual(obj5, obj)) {
                                ref$ObjectRef3.element = obj;
                                distinctFlowImpl$collect$2$emit$1.label = 1;
                                if (((FlowCollector) this.$this_flow).emit(obj, distinctFlowImpl$collect$2$emit$1) == coroutineSingletons4) {
                                    return coroutineSingletons4;
                                }
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj4);
                        }
                        return unit3;
                    }
                }
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
                Object obj42 = distinctFlowImpl$collect$2$emit$1.result;
                CoroutineSingletons coroutineSingletons42 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i3 = distinctFlowImpl$collect$2$emit$1.label;
                Unit unit32 = Unit.INSTANCE;
                if (i3 != 0) {
                }
                return unit32;
            case 4:
                if (continuation instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
                    flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) continuation;
                    int i9 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$dropWhile$1$1$emit$1.label = i9 - Integer.MIN_VALUE;
                        Object obj6 = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i4 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
                        Unit unit4 = Unit.INSTANCE;
                        if (i4 != 0) {
                            ResultKt.throwOnFailure(obj6);
                            if (((Ref$BooleanRef) this.$consumed).element) {
                                flowKt__LimitKt$dropWhile$1$1$emit$1.label = 1;
                                if (((FlowCollector) this.$this_flow).emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == coroutineSingletons5) {
                                    return coroutineSingletons5;
                                }
                                return unit4;
                            }
                            flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = this;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = obj;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 2;
                            obj6 = ((StartedWhileSubscribed$command$2) this.$ownershipMarker).invoke(obj, flowKt__LimitKt$dropWhile$1$1$emit$1);
                            if (obj6 == coroutineSingletons5) {
                                return coroutineSingletons5;
                            }
                            if (!((Boolean) obj6).booleanValue()) {
                            }
                            return unit4;
                        }
                        if (i4 != 1) {
                            if (i4 == 2) {
                                obj = flowKt__LimitKt$dropWhile$1$1$emit$1.L$1;
                                this = flowKt__LimitKt$dropWhile$1$1$emit$1.L$0;
                                ResultKt.throwOnFailure(obj6);
                                if (!((Boolean) obj6).booleanValue()) {
                                    ((Ref$BooleanRef) this.$consumed).element = true;
                                    flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
                                    flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
                                    flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
                                    if (((FlowCollector) this.$this_flow).emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == coroutineSingletons5) {
                                        return coroutineSingletons5;
                                    }
                                }
                                return unit4;
                            }
                            if (i4 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        ResultKt.throwOnFailure(obj6);
                        return unit4;
                    }
                }
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
                Object obj62 = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
                CoroutineSingletons coroutineSingletons52 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i4 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
                Unit unit42 = Unit.INSTANCE;
                if (i4 != 0) {
                }
            default:
                Object withContextUndispatched = ChannelFlowKt.withContextUndispatched((CoroutineContext) this.$consumed, obj, this.$ownershipMarker, (UndispatchedContextCollector$emitRef$1) this.$this_flow, continuation);
                return withContextUndispatched == CoroutineSingletons.COROUTINE_SUSPENDED ? withContextUndispatched : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$take$2$1(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, Function2 function2) {
        this.$r8$classId = 2;
        this.$consumed = ref$ObjectRef;
        this.$this_flow = coroutineScope;
        this.$ownershipMarker = (SuspendLambda) function2;
    }

    public FlowKt__LimitKt$take$2$1(DistinctFlowImpl distinctFlowImpl, Ref$ObjectRef ref$ObjectRef, FlowCollector flowCollector) {
        this.$r8$classId = 3;
        this.$consumed = distinctFlowImpl;
        this.$ownershipMarker = ref$ObjectRef;
        this.$this_flow = flowCollector;
    }

    public FlowKt__LimitKt$take$2$1(FlowCollector flowCollector, CoroutineContext coroutineContext) {
        this.$r8$classId = 5;
        this.$consumed = coroutineContext;
        this.$ownershipMarker = InlineList.threadContextElements(coroutineContext);
        this.$this_flow = new UndispatchedContextCollector$emitRef$1(flowCollector, null);
    }
}
