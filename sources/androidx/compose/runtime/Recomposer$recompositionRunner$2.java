package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import coil.ImageLoader$Builder;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;

/* loaded from: classes.dex */
public final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Recomposer$runRecomposeAndApplyChanges$2 $block;
    public final /* synthetic */ MonotonicFrameClock $parentFrameClock;
    public /* synthetic */ Object L$0;
    public Snapshot$Companion$$ExternalSyntheticLambda0 L$1;
    public int label;
    public final /* synthetic */ Recomposer this$0;

    /* renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Recomposer$runRecomposeAndApplyChanges$2 $block;
        public final /* synthetic */ MonotonicFrameClock $parentFrameClock;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2, MonotonicFrameClock monotonicFrameClock, Continuation continuation) {
            super(2, continuation);
            this.$block = recomposer$runRecomposeAndApplyChanges$2;
            this.$parentFrameClock = monotonicFrameClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$parentFrameClock, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            this.label = 1;
            this.$block.invoke(coroutineScope, this.$parentFrameClock, this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2(Recomposer recomposer, Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2, MonotonicFrameClock monotonicFrameClock, Continuation continuation) {
        super(2, continuation);
        this.this$0 = recomposer;
        this.$block = recomposer$runRecomposeAndApplyChanges$2;
        this.$parentFrameClock = monotonicFrameClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.this$0, this.$block, this.$parentFrameClock, continuation);
        recomposer$recompositionRunner$2.L$0 = obj;
        return recomposer$recompositionRunner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Recomposer$recompositionRunner$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StateFlowImpl stateFlowImpl;
        Object obj2;
        PersistentOrderedSet persistentOrderedSet;
        Job job;
        Throwable th;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0;
        List knownCompositions;
        Recomposer recomposer;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job job2 = JobKt.getJob(((CoroutineScope) this.L$0).getCoroutineContext());
            Recomposer recomposer2 = this.this$0;
            synchronized (recomposer2.stateLock) {
                Throwable th2 = recomposer2.closeCause;
                if (th2 != null) {
                    throw th2;
                }
                if (((Recomposer.State) recomposer2._state.getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                    throw new IllegalStateException("Recomposer shut down");
                }
                if (recomposer2.runnerJob != null) {
                    throw new IllegalStateException("Recomposer already running");
                }
                recomposer2.runnerJob = job2;
                recomposer2.deriveStateLocked();
            }
            NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(12, this.this$0);
            ImageLoader$Builder imageLoader$Builder = SnapshotKt.threadSnapshot;
            SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE);
            synchronized (SnapshotKt.lock) {
                SnapshotKt.applyObservers = CollectionsKt.plus(nodeCoordinator$drawBlock$1, (Collection) SnapshotKt.applyObservers);
            }
            Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda02 = new Snapshot$Companion$$ExternalSyntheticLambda0(nodeCoordinator$drawBlock$1);
            StateFlowImpl stateFlowImpl2 = Recomposer._runningRecomposers;
            NeverEqualPolicy neverEqualPolicy = this.this$0.recomposerInfo;
            try {
                do {
                    stateFlowImpl = Recomposer._runningRecomposers;
                    obj2 = (PersistentSet) stateFlowImpl.getValue();
                    persistentOrderedSet = (PersistentOrderedSet) obj2;
                    PersistentHashMap persistentHashMap = persistentOrderedSet.hashMap;
                    if (!persistentHashMap.containsKey(neverEqualPolicy)) {
                        boolean isEmpty = persistentOrderedSet.isEmpty();
                        EndOfChain endOfChain = EndOfChain.INSTANCE;
                        if (isEmpty) {
                            persistentOrderedSet = new PersistentOrderedSet(neverEqualPolicy, neverEqualPolicy, persistentHashMap.put((Object) neverEqualPolicy, new Links(endOfChain, endOfChain)));
                        } else {
                            Object obj3 = persistentOrderedSet.lastElement;
                            Object obj4 = persistentHashMap.get(obj3);
                            Intrinsics.checkNotNull(obj4);
                            persistentOrderedSet = new PersistentOrderedSet(persistentOrderedSet.firstElement, neverEqualPolicy, persistentHashMap.put(obj3, new Links(((Links) obj4).previous, neverEqualPolicy)).put((Object) neverEqualPolicy, new Links(obj3, endOfChain)));
                        }
                    }
                    if (obj2 != persistentOrderedSet) {
                        Object obj5 = ChannelFlowKt.NULL;
                        if (obj2 == null) {
                            obj2 = obj5;
                        }
                    }
                    break;
                } while (!stateFlowImpl.updateState(obj2, persistentOrderedSet));
                break;
                Recomposer recomposer3 = this.this$0;
                synchronized (recomposer3.stateLock) {
                    knownCompositions = recomposer3.getKnownCompositions();
                }
                int size = knownCompositions.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((CompositionImpl) knownCompositions.get(i2)).invalidateAll();
                }
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$parentFrameClock, null);
                this.L$0 = job2;
                this.L$1 = snapshot$Companion$$ExternalSyntheticLambda02;
                this.label = 1;
                if (JobKt.coroutineScope(anonymousClass3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                job = job2;
                snapshot$Companion$$ExternalSyntheticLambda0 = snapshot$Companion$$ExternalSyntheticLambda02;
            } catch (Throwable th3) {
                job = job2;
                th = th3;
                snapshot$Companion$$ExternalSyntheticLambda0 = snapshot$Companion$$ExternalSyntheticLambda02;
                snapshot$Companion$$ExternalSyntheticLambda0.dispose();
                recomposer = this.this$0;
                synchronized (recomposer.stateLock) {
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            snapshot$Companion$$ExternalSyntheticLambda0 = this.L$1;
            job = (Job) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th4) {
                th = th4;
                snapshot$Companion$$ExternalSyntheticLambda0.dispose();
                recomposer = this.this$0;
                synchronized (recomposer.stateLock) {
                    try {
                        if (recomposer.runnerJob == job) {
                            recomposer.runnerJob = null;
                        }
                        recomposer.deriveStateLocked();
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                StateFlowImpl stateFlowImpl3 = Recomposer._runningRecomposers;
                NeverEqualPolicy.access$removeRunning(this.this$0.recomposerInfo);
                throw th;
            }
        }
        snapshot$Companion$$ExternalSyntheticLambda0.dispose();
        Recomposer recomposer4 = this.this$0;
        synchronized (recomposer4.stateLock) {
            try {
                if (recomposer4.runnerJob == job) {
                    recomposer4.runnerJob = null;
                }
                recomposer4.deriveStateLocked();
            } catch (Throwable th6) {
                throw th6;
            }
        }
        StateFlowImpl stateFlowImpl4 = Recomposer._runningRecomposers;
        NeverEqualPolicy.access$removeRunning(this.this$0.recomposerInfo);
        return Unit.INSTANCE;
    }
}
