package kotlinx.coroutines.flow;

import coil.ImageLoaders;
import coil.network.HttpException;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.DisposeOnCancel;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public class SharedFlowImpl extends AbstractSharedFlow implements MutableSharedFlow, Flow, FusibleFlow {
    public Object[] buffer;
    public final int bufferCapacity;
    public int bufferSize;
    public long minCollectorIndex;
    public final BufferOverflow onBufferOverflow;
    public int queueSize;
    public final int replay;
    public long replayIndex;

    public final class Emitter implements DisposableHandle {
        public final CancellableContinuationImpl cont;
        public final SharedFlowImpl flow;
        public final long index;
        public final Object value;

        public Emitter(SharedFlowImpl sharedFlowImpl, long j, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
            this.flow = sharedFlowImpl;
            this.index = j;
            this.value = obj;
            this.cont = cancellableContinuationImpl;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            SharedFlowImpl sharedFlowImpl = this.flow;
            synchronized (sharedFlowImpl) {
                if (this.index < sharedFlowImpl.getHead()) {
                    return;
                }
                Object[] objArr = sharedFlowImpl.buffer;
                Intrinsics.checkNotNull(objArr);
                long j = this.index;
                if (objArr[((int) j) & (objArr.length - 1)] != this) {
                    return;
                }
                FlowKt.access$setBufferAt(objArr, j, FlowKt.NO_VALUE);
                sharedFlowImpl.cleanupTailLocked();
            }
        }
    }

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.replay = i;
        this.bufferCapacity = i2;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0031, B:18:0x007a, B:20:0x0082, B:28:0x0095, B:31:0x009c, B:32:0x00a0, B:34:0x00a1, B:40:0x004b), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.flow.internal.AbstractSharedFlow] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlinx.coroutines.flow.SharedFlowImpl] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlinx.coroutines.flow.SharedFlowSlot] */
    /* JADX WARN: Type inference failed for: r9v8, types: [kotlinx.coroutines.flow.SharedFlowSlot] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00af -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void collect$suspendImpl(SharedFlowImpl sharedFlowImpl, FlowCollector flowCollector, Continuation continuation) {
        SharedFlowImpl$collect$1 sharedFlowImpl$collect$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        ?? r5;
        FlowCollector flowCollector2;
        Job job;
        Job job2;
        FlowCollector flowCollector3;
        Object tryTakeValue;
        SharedFlowSlot sharedFlowSlot;
        try {
            try {
                if (continuation instanceof SharedFlowImpl$collect$1) {
                    sharedFlowImpl$collect$1 = (SharedFlowImpl$collect$1) continuation;
                    int i2 = sharedFlowImpl$collect$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        sharedFlowImpl$collect$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = sharedFlowImpl$collect$1.result;
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i = sharedFlowImpl$collect$1.label;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            flowCollector2 = flowCollector;
                            flowCollector = (SharedFlowSlot) sharedFlowImpl.allocateSlot();
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    job2 = sharedFlowImpl$collect$1.L$3;
                                    SharedFlowSlot sharedFlowSlot2 = sharedFlowImpl$collect$1.L$2;
                                    flowCollector3 = sharedFlowImpl$collect$1.L$1;
                                    SharedFlowImpl sharedFlowImpl2 = sharedFlowImpl$collect$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    r5 = sharedFlowImpl2;
                                    flowCollector = sharedFlowSlot2;
                                    do {
                                        tryTakeValue = r5.tryTakeValue(flowCollector);
                                        if (tryTakeValue == FlowKt.NO_VALUE) {
                                        }
                                    } while (r5.awaitValue(flowCollector, sharedFlowImpl$collect$1) != coroutineSingletons);
                                    return;
                                }
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                job2 = sharedFlowImpl$collect$1.L$3;
                                SharedFlowSlot sharedFlowSlot3 = sharedFlowImpl$collect$1.L$2;
                                flowCollector3 = sharedFlowImpl$collect$1.L$1;
                                SharedFlowImpl sharedFlowImpl3 = sharedFlowImpl$collect$1.L$0;
                                ResultKt.throwOnFailure(obj);
                                SharedFlowImpl sharedFlowImpl4 = sharedFlowImpl3;
                                SharedFlowSlot sharedFlowSlot4 = sharedFlowSlot3;
                                flowCollector2 = flowCollector3;
                                job = job2;
                                sharedFlowImpl = sharedFlowImpl4;
                                sharedFlowSlot = sharedFlowSlot4;
                                r5 = sharedFlowImpl;
                                job2 = job;
                                flowCollector3 = flowCollector2;
                                flowCollector = sharedFlowSlot;
                                do {
                                    tryTakeValue = r5.tryTakeValue(flowCollector);
                                    if (tryTakeValue == FlowKt.NO_VALUE) {
                                        if (job2 != null && !job2.isActive()) {
                                            throw job2.getCancellationException();
                                        }
                                        sharedFlowImpl$collect$1.L$0 = r5;
                                        sharedFlowImpl$collect$1.L$1 = flowCollector3;
                                        sharedFlowImpl$collect$1.L$2 = flowCollector;
                                        sharedFlowImpl$collect$1.L$3 = job2;
                                        sharedFlowImpl$collect$1.label = 3;
                                        sharedFlowImpl4 = r5;
                                        sharedFlowSlot4 = flowCollector;
                                        if (flowCollector3.emit(tryTakeValue, sharedFlowImpl$collect$1) == coroutineSingletons) {
                                            return;
                                        }
                                        flowCollector2 = flowCollector3;
                                        job = job2;
                                        sharedFlowImpl = sharedFlowImpl4;
                                        sharedFlowSlot = sharedFlowSlot4;
                                        r5 = sharedFlowImpl;
                                        job2 = job;
                                        flowCollector3 = flowCollector2;
                                        flowCollector = sharedFlowSlot;
                                        tryTakeValue = r5.tryTakeValue(flowCollector);
                                        if (tryTakeValue == FlowKt.NO_VALUE) {
                                            sharedFlowImpl$collect$1.L$0 = r5;
                                            sharedFlowImpl$collect$1.L$1 = flowCollector3;
                                            sharedFlowImpl$collect$1.L$2 = flowCollector;
                                            sharedFlowImpl$collect$1.L$3 = job2;
                                            sharedFlowImpl$collect$1.label = 2;
                                        }
                                    }
                                } while (r5.awaitValue(flowCollector, sharedFlowImpl$collect$1) != coroutineSingletons);
                                return;
                            }
                            flowCollector = sharedFlowImpl$collect$1.L$2;
                            FlowCollector flowCollector4 = sharedFlowImpl$collect$1.L$1;
                            SharedFlowImpl sharedFlowImpl5 = sharedFlowImpl$collect$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                flowCollector2 = flowCollector4;
                                sharedFlowImpl = sharedFlowImpl5;
                                flowCollector = flowCollector;
                            } catch (Throwable th) {
                                th = th;
                                r5 = sharedFlowImpl5;
                                r5.freeSlot(flowCollector);
                                throw th;
                            }
                        }
                        CoroutineContext coroutineContext = sharedFlowImpl$collect$1._context;
                        Intrinsics.checkNotNull(coroutineContext);
                        job = (Job) coroutineContext.get(Job.Key.$$INSTANCE);
                        sharedFlowSlot = flowCollector;
                        r5 = sharedFlowImpl;
                        job2 = job;
                        flowCollector3 = flowCollector2;
                        flowCollector = sharedFlowSlot;
                        do {
                            tryTakeValue = r5.tryTakeValue(flowCollector);
                            if (tryTakeValue == FlowKt.NO_VALUE) {
                            }
                        } while (r5.awaitValue(flowCollector, sharedFlowImpl$collect$1) != coroutineSingletons);
                        return;
                    }
                }
                CoroutineContext coroutineContext2 = sharedFlowImpl$collect$1._context;
                Intrinsics.checkNotNull(coroutineContext2);
                job = (Job) coroutineContext2.get(Job.Key.$$INSTANCE);
                sharedFlowSlot = flowCollector;
                r5 = sharedFlowImpl;
                job2 = job;
                flowCollector3 = flowCollector2;
                flowCollector = sharedFlowSlot;
                do {
                    tryTakeValue = r5.tryTakeValue(flowCollector);
                    if (tryTakeValue == FlowKt.NO_VALUE) {
                    }
                } while (r5.awaitValue(flowCollector, sharedFlowImpl$collect$1) != coroutineSingletons);
                return;
            } catch (Throwable th2) {
                r5 = sharedFlowImpl;
                th = th2;
                r5.freeSlot(flowCollector);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        sharedFlowImpl$collect$1 = new SharedFlowImpl$collect$1(sharedFlowImpl, continuation);
        Object obj2 = sharedFlowImpl$collect$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = sharedFlowImpl$collect$1.label;
    }

    public final Object awaitValue(SharedFlowSlot sharedFlowSlot, SharedFlowImpl$collect$1 sharedFlowImpl$collect$1) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(sharedFlowImpl$collect$1));
        cancellableContinuationImpl.initCancellability();
        synchronized (this) {
            if (tryPeekLocked(sharedFlowSlot) < 0) {
                sharedFlowSlot.cont = cancellableContinuationImpl;
            } else {
                cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }

    public final void cleanupTailLocked() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            while (this.queueSize > 0) {
                long head = getHead();
                int i = this.bufferSize;
                int i2 = this.queueSize;
                if (objArr[((int) ((head + (i + i2)) - 1)) & (objArr.length - 1)] != FlowKt.NO_VALUE) {
                    return;
                }
                this.queueSize = i2 - 1;
                FlowKt.access$setBufferAt(objArr, getHead() + this.bufferSize + this.queueSize, null);
            }
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        collect$suspendImpl(this, flowCollector, continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final AbstractSharedFlowSlot createSlot() {
        SharedFlowSlot sharedFlowSlot = new SharedFlowSlot();
        sharedFlowSlot.index = -1L;
        return sharedFlowSlot;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final AbstractSharedFlowSlot[] createSlotArray() {
        return new SharedFlowSlot[2];
    }

    public final void dropOldestLocked() {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        FlowKt.access$setBufferAt(objArr, getHead(), null);
        this.bufferSize--;
        long head = getHead() + 1;
        if (this.replayIndex < head) {
            this.replayIndex = head;
        }
        if (this.minCollectorIndex < head) {
            if (this.nCollectors != 0 && (abstractSharedFlowSlotArr = this.slots) != null) {
                for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                    if (abstractSharedFlowSlot != null) {
                        SharedFlowSlot sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot;
                        long j = sharedFlowSlot.index;
                        if (j >= 0 && j < head) {
                            sharedFlowSlot.index = head;
                        }
                    }
                }
            }
            this.minCollectorIndex = head;
        }
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Continuation[] continuationArr;
        Emitter emitter;
        if (tryEmit(obj)) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        Continuation[] continuationArr2 = ChannelFlowKt.EMPTY_RESUMES;
        synchronized (this) {
            try {
                if (tryEmitLocked(obj)) {
                    cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                    continuationArr = findSlotsToResumeLocked(continuationArr2);
                    emitter = null;
                } else {
                    Emitter emitter2 = new Emitter(this, this.bufferSize + this.queueSize + getHead(), obj, cancellableContinuationImpl);
                    enqueueLocked(emitter2);
                    this.queueSize++;
                    if (this.bufferCapacity == 0) {
                        continuationArr2 = findSlotsToResumeLocked(continuationArr2);
                    }
                    continuationArr = continuationArr2;
                    emitter = emitter2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (emitter != null) {
            cancellableContinuationImpl.invokeOnCancellationImpl(new DisposeOnCancel(0, emitter));
        }
        for (Continuation continuation2 : continuationArr) {
            if (continuation2 != null) {
                continuation2.resumeWith(Unit.INSTANCE);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (result != coroutineSingletons) {
            result = Unit.INSTANCE;
        }
        return result == coroutineSingletons ? result : Unit.INSTANCE;
    }

    public final void enqueueLocked(Object obj) {
        int i = this.bufferSize + this.queueSize;
        Object[] objArr = this.buffer;
        if (objArr == null) {
            objArr = growBuffer(null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = growBuffer(objArr, i, objArr.length * 2);
        }
        FlowKt.access$setBufferAt(objArr, getHead() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    public final Continuation[] findSlotsToResumeLocked(Continuation[] continuationArr) {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        SharedFlowSlot sharedFlowSlot;
        CancellableContinuationImpl cancellableContinuationImpl;
        int length = continuationArr.length;
        if (this.nCollectors != 0 && (abstractSharedFlowSlotArr = this.slots) != null) {
            int length2 = abstractSharedFlowSlotArr.length;
            int i = 0;
            continuationArr = continuationArr;
            while (i < length2) {
                AbstractSharedFlowSlot abstractSharedFlowSlot = abstractSharedFlowSlotArr[i];
                if (abstractSharedFlowSlot != null && (cancellableContinuationImpl = (sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot).cont) != null && tryPeekLocked(sharedFlowSlot) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                        continuationArr = copyOf;
                    }
                    continuationArr[length] = cancellableContinuationImpl;
                    sharedFlowSlot.cont = null;
                    length++;
                }
                i++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    public final Flow fuse(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return ((i == 0 || i == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? this : new ChannelFlowOperatorImpl(this, coroutineContext, i, bufferOverflow);
    }

    public final long getHead() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    public final Object[] growBuffer(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.buffer = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long head = getHead();
        for (int i3 = 0; i3 < i; i3++) {
            long j = i3 + head;
            FlowKt.access$setBufferAt(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean tryEmit(Object obj) {
        int i;
        boolean z;
        Continuation[] continuationArr = ChannelFlowKt.EMPTY_RESUMES;
        synchronized (this) {
            if (tryEmitLocked(obj)) {
                continuationArr = findSlotsToResumeLocked(continuationArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation continuation : continuationArr) {
            if (continuation != null) {
                continuation.resumeWith(Unit.INSTANCE);
            }
        }
        return z;
    }

    public final boolean tryEmitLocked(Object obj) {
        int i = this.nCollectors;
        int i2 = this.replay;
        if (i == 0) {
            if (i2 != 0) {
                enqueueLocked(obj);
                int i3 = this.bufferSize + 1;
                this.bufferSize = i3;
                if (i3 > i2) {
                    dropOldestLocked();
                }
                this.minCollectorIndex = getHead() + this.bufferSize;
            }
            return true;
        }
        int i4 = this.bufferSize;
        int i5 = this.bufferCapacity;
        if (i4 >= i5 && this.minCollectorIndex <= this.replayIndex) {
            int ordinal = this.onBufferOverflow.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return true;
                }
                throw new HttpException();
            }
        }
        enqueueLocked(obj);
        int i6 = this.bufferSize + 1;
        this.bufferSize = i6;
        if (i6 > i5) {
            dropOldestLocked();
        }
        long head = getHead() + this.bufferSize;
        long j = this.replayIndex;
        if (((int) (head - j)) > i2) {
            updateBufferLocked(1 + j, this.minCollectorIndex, getHead() + this.bufferSize, getHead() + this.bufferSize + this.queueSize);
        }
        return true;
    }

    public final long tryPeekLocked(SharedFlowSlot sharedFlowSlot) {
        long j = sharedFlowSlot.index;
        if (j < getHead() + this.bufferSize) {
            return j;
        }
        if (this.bufferCapacity <= 0 && j <= getHead() && this.queueSize != 0) {
            return j;
        }
        return -1L;
    }

    public final Object tryTakeValue(SharedFlowSlot sharedFlowSlot) {
        Object obj;
        Continuation[] continuationArr = ChannelFlowKt.EMPTY_RESUMES;
        synchronized (this) {
            try {
                long tryPeekLocked = tryPeekLocked(sharedFlowSlot);
                if (tryPeekLocked < 0) {
                    obj = FlowKt.NO_VALUE;
                } else {
                    long j = sharedFlowSlot.index;
                    Object[] objArr = this.buffer;
                    Intrinsics.checkNotNull(objArr);
                    Object obj2 = objArr[((int) tryPeekLocked) & (objArr.length - 1)];
                    if (obj2 instanceof Emitter) {
                        obj2 = ((Emitter) obj2).value;
                    }
                    sharedFlowSlot.index = tryPeekLocked + 1;
                    Object obj3 = obj2;
                    continuationArr = updateCollectorIndexLocked$kotlinx_coroutines_core(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArr) {
            if (continuation != null) {
                continuation.resumeWith(Unit.INSTANCE);
            }
        }
        return obj;
    }

    public final void updateBufferLocked(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long head = getHead(); head < min; head++) {
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            FlowKt.access$setBufferAt(objArr, head, null);
        }
        this.replayIndex = j;
        this.minCollectorIndex = j2;
        this.bufferSize = (int) (j3 - min);
        this.queueSize = (int) (j4 - j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Continuation[] updateCollectorIndexLocked$kotlinx_coroutines_core(long j) {
        long j2;
        long j3;
        Continuation[] continuationArr;
        long max;
        Object[] objArr;
        long j4;
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        long j5 = this.minCollectorIndex;
        Continuation[] continuationArr2 = ChannelFlowKt.EMPTY_RESUMES;
        if (j > j5) {
            return continuationArr2;
        }
        long head = getHead();
        long j6 = this.bufferSize + head;
        int i = this.bufferCapacity;
        if (i == 0 && this.queueSize > 0) {
            j6++;
        }
        if (this.nCollectors != 0 && (abstractSharedFlowSlotArr = this.slots) != null) {
            for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                if (abstractSharedFlowSlot != null) {
                    long j7 = ((SharedFlowSlot) abstractSharedFlowSlot).index;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.minCollectorIndex) {
            return continuationArr2;
        }
        long head2 = getHead() + this.bufferSize;
        int min = this.nCollectors > 0 ? Math.min(this.queueSize, i - ((int) (head2 - j6))) : this.queueSize;
        long j8 = this.queueSize + head2;
        Symbol symbol = FlowKt.NO_VALUE;
        if (min > 0) {
            continuationArr2 = new Continuation[min];
            Object[] objArr2 = this.buffer;
            Intrinsics.checkNotNull(objArr2);
            j2 = j6;
            long j9 = head2;
            long j10 = j9;
            int i2 = 0;
            while (j10 < j8) {
                j3 = j8;
                Object obj = objArr2[((int) j10) & (objArr2.length - 1)];
                if (obj != symbol) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    Emitter emitter = (Emitter) obj;
                    int i3 = i2 + 1;
                    continuationArr2[i2] = emitter.cont;
                    FlowKt.access$setBufferAt(objArr2, j10, symbol);
                    FlowKt.access$setBufferAt(objArr2, j9, emitter.value);
                    j4 = 1;
                    head2 = j9 + 1;
                    if (i3 < min) {
                        j9 = head2;
                        i2 = i3;
                    }
                } else {
                    j4 = 1;
                }
                j10 += j4;
                j8 = j3;
            }
            j3 = j8;
            continuationArr = continuationArr2;
            head2 = j9;
            int i4 = (int) (head2 - head);
            long j11 = this.nCollectors != 0 ? head2 : j2;
            max = Math.max(this.replayIndex, head2 - Math.min(this.replay, i4));
            if (i == 0 && max < j3) {
                objArr = this.buffer;
                Intrinsics.checkNotNull(objArr);
                if (Intrinsics.areEqual(objArr[((int) max) & (objArr.length - 1)], symbol)) {
                    head2++;
                    max++;
                }
            }
            updateBufferLocked(max, j11, head2, j3);
            cleanupTailLocked();
            return continuationArr.length != 0 ? continuationArr : findSlotsToResumeLocked(continuationArr);
        }
        j2 = j6;
        j3 = j8;
        continuationArr = continuationArr2;
        int i42 = (int) (head2 - head);
        if (this.nCollectors != 0) {
        }
        max = Math.max(this.replayIndex, head2 - Math.min(this.replay, i42));
        if (i == 0) {
            objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            if (Intrinsics.areEqual(objArr[((int) max) & (objArr.length - 1)], symbol)) {
            }
        }
        updateBufferLocked(max, j11, head2, j3);
        cleanupTailLocked();
        if (continuationArr.length != 0) {
        }
    }
}
