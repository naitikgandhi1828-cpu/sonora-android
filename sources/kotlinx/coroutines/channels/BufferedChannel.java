package kotlinx.coroutines.channels;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.IllegalSeekPositionException;
import coil.ImageLoaders;
import coil.network.HttpException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public class BufferedChannel implements Channel {
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    public final int capacity;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final Function1 onUndeliveredElement;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public static final /* synthetic */ AtomicLongFieldUpdater sendersAndCloseStatus$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater receivers$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater bufferEnd$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater completedExpandBuffersAndPauseFlag$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater sendSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater receiveSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater bufferEndSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater _closeCause$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater closeHandler$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");

    public final class BufferedChannelIterator implements Waiter {
        public CancellableContinuationImpl continuation;
        public Object receiveResult = BufferedChannelKt.NO_RECEIVE_RESULT;

        public BufferedChannelIterator() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object hasNext(ContinuationImpl continuationImpl) {
            ChannelSegment channelSegment;
            Object obj;
            ChannelSegment channelSegment2;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object obj2 = this.receiveResult;
            if (obj2 == BufferedChannelKt.NO_RECEIVE_RESULT || obj2 == BufferedChannelKt.CHANNEL_CLOSED) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.receiveSegment$volatile$FU;
                BufferedChannel bufferedChannel = BufferedChannel.this;
                ChannelSegment channelSegment3 = (ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel);
                while (true) {
                    bufferedChannel.getClass();
                    if (bufferedChannel.isClosed(BufferedChannel.sendersAndCloseStatus$volatile$FU.get(bufferedChannel), true)) {
                        this.receiveResult = BufferedChannelKt.CHANNEL_CLOSED;
                        Throwable closeCause = bufferedChannel.getCloseCause();
                        if (closeCause != null) {
                            int i = StackTraceRecoveryKt.$r8$clinit;
                            throw closeCause;
                        }
                    } else {
                        long andIncrement = BufferedChannel.receivers$volatile$FU.getAndIncrement(bufferedChannel);
                        long j = BufferedChannelKt.SEGMENT_SIZE;
                        long j2 = andIncrement / j;
                        int i2 = (int) (andIncrement % j);
                        if (channelSegment3.id != j2) {
                            ChannelSegment findSegmentReceive = bufferedChannel.findSegmentReceive(j2, channelSegment3);
                            if (findSegmentReceive == null) {
                                continue;
                            } else {
                                channelSegment = findSegmentReceive;
                            }
                        } else {
                            channelSegment = channelSegment3;
                        }
                        Object updateCellReceive = bufferedChannel.updateCellReceive(channelSegment, i2, andIncrement, null);
                        Symbol symbol = BufferedChannelKt.SUSPEND;
                        if (updateCellReceive == symbol) {
                            throw new IllegalStateException("unreachable");
                        }
                        Symbol symbol2 = BufferedChannelKt.FAILED;
                        if (updateCellReceive == symbol2) {
                            if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                channelSegment.cleanPrev();
                            }
                            channelSegment3 = channelSegment;
                        } else {
                            if (updateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                BufferedChannel bufferedChannel2 = BufferedChannel.this;
                                CancellableContinuationImpl orCreateCancellableContinuation = JobKt.getOrCreateCancellableContinuation(ImageLoaders.intercepted(continuationImpl));
                                try {
                                    this.continuation = orCreateCancellableContinuation;
                                    ChannelSegment channelSegment4 = channelSegment;
                                    Object updateCellReceive2 = bufferedChannel2.updateCellReceive(channelSegment, i2, andIncrement, this);
                                    if (updateCellReceive2 == symbol) {
                                        invokeOnCancellation(channelSegment4, i2);
                                    } else {
                                        Function3 function3 = null;
                                        Function1 function1 = bufferedChannel2.onUndeliveredElement;
                                        if (updateCellReceive2 == symbol2) {
                                            if (andIncrement < bufferedChannel2.getSendersCounter$kotlinx_coroutines_core()) {
                                                channelSegment4.cleanPrev();
                                            }
                                            ChannelSegment channelSegment5 = (ChannelSegment) BufferedChannel.receiveSegment$volatile$FU.get(bufferedChannel2);
                                            while (true) {
                                                if (bufferedChannel2.isClosed(BufferedChannel.sendersAndCloseStatus$volatile$FU.get(bufferedChannel2), true)) {
                                                    CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
                                                    Intrinsics.checkNotNull(cancellableContinuationImpl);
                                                    this.continuation = null;
                                                    this.receiveResult = BufferedChannelKt.CHANNEL_CLOSED;
                                                    Throwable closeCause2 = bufferedChannel.getCloseCause();
                                                    if (closeCause2 == null) {
                                                        cancellableContinuationImpl.resumeWith(Boolean.FALSE);
                                                    } else {
                                                        cancellableContinuationImpl.resumeWith(ResultKt.createFailure(closeCause2));
                                                    }
                                                } else {
                                                    long andIncrement2 = BufferedChannel.receivers$volatile$FU.getAndIncrement(bufferedChannel2);
                                                    long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                                    long j4 = andIncrement2 / j3;
                                                    int i3 = (int) (andIncrement2 % j3);
                                                    if (channelSegment5.id != j4) {
                                                        ChannelSegment findSegmentReceive2 = bufferedChannel2.findSegmentReceive(j4, channelSegment5);
                                                        if (findSegmentReceive2 != null) {
                                                            channelSegment2 = findSegmentReceive2;
                                                        }
                                                    } else {
                                                        channelSegment2 = channelSegment5;
                                                    }
                                                    Object updateCellReceive3 = bufferedChannel2.updateCellReceive(channelSegment2, i3, andIncrement2, this);
                                                    if (updateCellReceive3 == BufferedChannelKt.SUSPEND) {
                                                        invokeOnCancellation(channelSegment2, i3);
                                                        break;
                                                    }
                                                    if (updateCellReceive3 == BufferedChannelKt.FAILED) {
                                                        if (andIncrement2 < bufferedChannel2.getSendersCounter$kotlinx_coroutines_core()) {
                                                            channelSegment2.cleanPrev();
                                                        }
                                                        channelSegment5 = channelSegment2;
                                                    } else {
                                                        if (updateCellReceive3 == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                                            throw new IllegalStateException("unexpected");
                                                        }
                                                        channelSegment2.cleanPrev();
                                                        this.receiveResult = updateCellReceive3;
                                                        this.continuation = null;
                                                        obj = Boolean.TRUE;
                                                        if (function1 != null) {
                                                            function3 = new BufferedChannel$$ExternalSyntheticLambda0(function1, objArr2 == true ? 1 : 0, updateCellReceive3);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            channelSegment4.cleanPrev();
                                            this.receiveResult = updateCellReceive2;
                                            this.continuation = null;
                                            obj = Boolean.TRUE;
                                            if (function1 != null) {
                                                function3 = new BufferedChannel$$ExternalSyntheticLambda0(function1, objArr == true ? 1 : 0, updateCellReceive2);
                                            }
                                        }
                                        orCreateCancellableContinuation.resume(obj, function3);
                                    }
                                    return orCreateCancellableContinuation.getResult();
                                } catch (Throwable th) {
                                    orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                                    throw th;
                                }
                            }
                            channelSegment.cleanPrev();
                            this.receiveResult = updateCellReceive;
                        }
                    }
                }
            }
            z = true;
            return Boolean.valueOf(z);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void invokeOnCancellation(Segment segment, int i) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.invokeOnCancellation(segment, i);
            }
        }

        public final Object next() {
            Object obj = this.receiveResult;
            Symbol symbol = BufferedChannelKt.NO_RECEIVE_RESULT;
            if (obj == symbol) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = symbol;
            if (obj != BufferedChannelKt.CHANNEL_CLOSED) {
                return obj;
            }
            Throwable receiveException = BufferedChannel.this.getReceiveException();
            int i = StackTraceRecoveryKt.$r8$clinit;
            throw receiveException;
        }
    }

    public BufferedChannel(int i, Function1 function1) {
        this.capacity = i;
        this.onUndeliveredElement = function1;
        if (i < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = bufferEnd$volatile$FU.get(this);
        ChannelSegment channelSegment2 = new ChannelSegment(0L, null, this, 3);
        this.sendSegment$volatile = channelSegment2;
        this.receiveSegment$volatile = channelSegment2;
        if (isRendezvousOrUnlimited()) {
            channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
            Intrinsics.checkNotNull(channelSegment2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = channelSegment2;
        this._closeCause$volatile = BufferedChannelKt.NO_CLOSE_CAUSE;
    }

    public static final ChannelSegment access$findSegmentSend(BufferedChannel bufferedChannel, long j, ChannelSegment channelSegment) {
        Object findSegmentInternal;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        bufferedChannel.getClass();
        ChannelSegment channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            findSegmentInternal = InlineList.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
            if (!InlineList.m746isClosedimpl(findSegmentInternal)) {
                Segment m745getSegmentimpl = InlineList.m745getSegmentimpl(findSegmentInternal);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sendSegment$volatile$FU;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(bufferedChannel);
                    if (segment.id >= m745getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!m745getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(bufferedChannel, segment, m745getSegmentimpl)) {
                        if (atomicReferenceFieldUpdater.get(bufferedChannel) != segment) {
                            if (m745getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                m745getSegmentimpl.remove();
                            }
                        }
                    }
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                }
            } else {
                break;
            }
        }
        boolean m746isClosedimpl = InlineList.m746isClosedimpl(findSegmentInternal);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = receivers$volatile$FU;
        if (m746isClosedimpl) {
            bufferedChannel.completeCloseOrCancel();
            if (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE >= atomicLongFieldUpdater2.get(bufferedChannel)) {
                return null;
            }
            channelSegment.cleanPrev();
            return null;
        }
        ChannelSegment channelSegment3 = (ChannelSegment) InlineList.m745getSegmentimpl(findSegmentInternal);
        long j4 = channelSegment3.id;
        if (j4 <= j) {
            return channelSegment3;
        }
        long j5 = BufferedChannelKt.SEGMENT_SIZE * j4;
        do {
            atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
            j2 = atomicLongFieldUpdater.get(bufferedChannel);
            j3 = 1152921504606846975L & j2;
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(bufferedChannel, j2, j3 + (((int) (j2 >> 60)) << 60)));
        if (j4 * BufferedChannelKt.SEGMENT_SIZE >= atomicLongFieldUpdater2.get(bufferedChannel)) {
            return null;
        }
        channelSegment3.cleanPrev();
        return null;
    }

    public static final void access$onClosedSendOnNoWaiterSuspend(BufferedChannel bufferedChannel, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
        Function1 function1 = bufferedChannel.onUndeliveredElement;
        if (function1 != null) {
            InlineList.callUndeliveredElement(function1, obj, cancellableContinuationImpl.context);
        }
        cancellableContinuationImpl.resumeWith(ResultKt.createFailure(bufferedChannel.getSendException()));
    }

    public static final int access$updateCellSend(BufferedChannel bufferedChannel, ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        bufferedChannel.getClass();
        channelSegment.setElementLazy(i, obj);
        if (z) {
            return bufferedChannel.updateCellSendSlow(channelSegment, i, obj, j, obj2, z);
        }
        Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
        if (state$kotlinx_coroutines_core == null) {
            if (bufferedChannel.bufferOrRendezvousSend(j)) {
                if (channelSegment.casState$kotlinx_coroutines_core(null, i, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (channelSegment.casState$kotlinx_coroutines_core(null, i, obj2)) {
                    return 2;
                }
            }
        } else if (state$kotlinx_coroutines_core instanceof Waiter) {
            channelSegment.setElementLazy(i, null);
            if (bufferedChannel.tryResumeReceiver(state$kotlinx_coroutines_core, obj)) {
                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.DONE_RCV);
                return 0;
            }
            Symbol symbol = BufferedChannelKt.INTERRUPTED_RCV;
            if (channelSegment.data.getAndSet((i * 2) + 1, symbol) != symbol) {
                channelSegment.onCancelledRequest(i, true);
            }
            return 5;
        }
        return bufferedChannel.updateCellSendSlow(channelSegment, i, obj, j, obj2, z);
    }

    public static void incCompletedExpandBufferAttempts$default(BufferedChannel bufferedChannel) {
        bufferedChannel.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = completedExpandBuffersAndPauseFlag$volatile$FU;
        if ((atomicLongFieldUpdater.addAndGet(bufferedChannel, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bufferedChannel) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean tryResumeSender(Object obj) {
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.tryResume0((CancellableContinuation) obj, Unit.INSTANCE, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final BufferedChannel$bindCancellationFun$2 bindCancellationFun() {
        return new BufferedChannel$bindCancellationFun$2(3, 0, BufferedChannel.class, this, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V");
    }

    public final boolean bufferOrRendezvousSend(long j) {
        return j < bufferEnd$volatile$FU.get(this) || j < receivers$volatile$FU.get(this) + ((long) this.capacity);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        closeOrCancelImpl(cancellationException, true);
    }

    public final boolean closeOrCancelImpl(Throwable th, boolean z) {
        boolean z2;
        long j;
        long j2;
        long j3;
        Object obj;
        long j4;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
        if (z) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (1 << 60) + (j5 & 1152921504606846975L)));
        }
        Symbol symbol = BufferedChannelKt.NO_CLOSE_CAUSE;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closeCause$volatile$FU;
            if (atomicReferenceFieldUpdater.compareAndSet(this, symbol, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != symbol) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, (3 << 60) + (j4 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(this);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = j & 1152921504606846975L;
                    j3 = 2;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = j & 1152921504606846975L;
                    j3 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j, (j3 << 60) + j2));
        }
        completeCloseOrCancel();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = closeHandler$volatile$FU;
                obj = atomicReferenceFieldUpdater2.get(this);
                Symbol symbol2 = obj == null ? BufferedChannelKt.CLOSE_HANDLER_CLOSED : BufferedChannelKt.CLOSE_HANDLER_INVOKED;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, symbol2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, obj);
                ((Function1) obj).invoke(getCloseCause());
            }
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
    
        r1 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.ConcurrentLinkedListNode) kotlinx.coroutines.internal.ConcurrentLinkedListNode._prev$volatile$FU.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ChannelSegment completeClose(long j) {
        Object obj;
        long j2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = bufferEndSegment$volatile$FU.get(this);
        ChannelSegment channelSegment = (ChannelSegment) sendSegment$volatile$FU.get(this);
        if (channelSegment.id > ((ChannelSegment) obj2).id) {
            obj2 = channelSegment;
        }
        ChannelSegment channelSegment2 = (ChannelSegment) receiveSegment$volatile$FU.get(this);
        if (channelSegment2.id > ((ChannelSegment) obj2).id) {
            obj2 = channelSegment2;
        }
        ConcurrentLinkedListNode concurrentLinkedListNode = (ConcurrentLinkedListNode) obj2;
        loop0: while (true) {
            concurrentLinkedListNode.getClass();
            Object obj3 = ConcurrentLinkedListNode._next$volatile$FU.get(concurrentLinkedListNode);
            Symbol symbol = InlineList.CLOSED;
            obj = null;
            if (obj3 == symbol) {
                break;
            }
            ConcurrentLinkedListNode concurrentLinkedListNode2 = (ConcurrentLinkedListNode) obj3;
            if (concurrentLinkedListNode2 == null) {
                do {
                    atomicReferenceFieldUpdater = ConcurrentLinkedListNode._next$volatile$FU;
                    if (atomicReferenceFieldUpdater.compareAndSet(concurrentLinkedListNode, null, symbol)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(concurrentLinkedListNode) == null);
            } else {
                concurrentLinkedListNode = concurrentLinkedListNode2;
            }
        }
        ChannelSegment channelSegment3 = (ChannelSegment) concurrentLinkedListNode;
        if (isConflatedDropOldest()) {
            ChannelSegment channelSegment4 = channelSegment3;
            loop2: do {
                int i = BufferedChannelKt.SEGMENT_SIZE - 1;
                while (true) {
                    if (-1 >= i) {
                        break;
                    }
                    j2 = (channelSegment4.id * BufferedChannelKt.SEGMENT_SIZE) + i;
                    if (j2 < receivers$volatile$FU.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object state$kotlinx_coroutines_core = channelSegment4.getState$kotlinx_coroutines_core(i);
                        if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.IN_BUFFER) {
                            if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED) {
                                break loop2;
                            }
                        } else {
                            if (channelSegment4.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.CHANNEL_CLOSED)) {
                                channelSegment4.onSlotCleaned();
                                break;
                            }
                        }
                    }
                    i--;
                }
            } while (channelSegment4 != null);
            j2 = -1;
            if (j2 != -1) {
                dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(j2);
            }
        }
        loop5: for (ChannelSegment channelSegment5 = channelSegment3; channelSegment5 != null; channelSegment5 = (ChannelSegment) ((ConcurrentLinkedListNode) ConcurrentLinkedListNode._prev$volatile$FU.get(channelSegment5))) {
            for (int i2 = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < i2; i2--) {
                if ((channelSegment5.id * BufferedChannelKt.SEGMENT_SIZE) + i2 < j) {
                    break loop5;
                }
                while (true) {
                    Object state$kotlinx_coroutines_core2 = channelSegment5.getState$kotlinx_coroutines_core(i2);
                    if (state$kotlinx_coroutines_core2 != null && state$kotlinx_coroutines_core2 != BufferedChannelKt.IN_BUFFER) {
                        if (!(state$kotlinx_coroutines_core2 instanceof WaiterEB)) {
                            if (!(state$kotlinx_coroutines_core2 instanceof Waiter)) {
                                break;
                            }
                            if (channelSegment5.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i2, BufferedChannelKt.CHANNEL_CLOSED)) {
                                obj = InlineList.m747plusFjFbRPM(obj, state$kotlinx_coroutines_core2);
                                channelSegment5.onCancelledRequest(i2, true);
                                break;
                            }
                        } else {
                            if (channelSegment5.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i2, BufferedChannelKt.CHANNEL_CLOSED)) {
                                obj = InlineList.m747plusFjFbRPM(obj, ((WaiterEB) state$kotlinx_coroutines_core2).waiter);
                                channelSegment5.onCancelledRequest(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (channelSegment5.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i2, BufferedChannelKt.CHANNEL_CLOSED)) {
                            channelSegment5.onSlotCleaned();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    resumeWaiterOnClosedChannel((Waiter) arrayList.get(size), true);
                }
            } else {
                resumeWaiterOnClosedChannel((Waiter) obj, true);
            }
        }
        return channelSegment3;
    }

    public final void completeCloseOrCancel() {
        isClosed(sendersAndCloseStatus$volatile$FU.get(this), false);
    }

    public final void dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(long j) {
        HttpException callUndeliveredElementCatchingException;
        ChannelSegment channelSegment = (ChannelSegment) receiveSegment$volatile$FU.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = receivers$volatile$FU;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.capacity + j2, bufferEnd$volatile$FU.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, j2 + 1)) {
                long j3 = BufferedChannelKt.SEGMENT_SIZE;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (channelSegment.id != j4) {
                    ChannelSegment findSegmentReceive = findSegmentReceive(j4, channelSegment);
                    if (findSegmentReceive == null) {
                        continue;
                    } else {
                        channelSegment = findSegmentReceive;
                    }
                }
                Object updateCellReceive = updateCellReceive(channelSegment, i, j2, null);
                if (updateCellReceive != BufferedChannelKt.FAILED) {
                    channelSegment.cleanPrev();
                    Function1 function1 = this.onUndeliveredElement;
                    if (function1 != null && (callUndeliveredElementCatchingException = InlineList.callUndeliveredElementCatchingException(function1, updateCellReceive, null)) != null) {
                        throw callUndeliveredElementCatchingException;
                    }
                } else if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
                    channelSegment.cleanPrev();
                }
            }
        }
    }

    public final void expandBuffer() {
        Object findSegmentInternal;
        if (isRendezvousOrUnlimited()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bufferEndSegment$volatile$FU;
        ChannelSegment channelSegment = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = bufferEnd$volatile$FU.getAndIncrement(this);
            long j = andIncrement / BufferedChannelKt.SEGMENT_SIZE;
            if (getSendersCounter$kotlinx_coroutines_core() <= andIncrement) {
                if (channelSegment.id < j && channelSegment.getNext() != null) {
                    moveSegmentBufferEndToSpecifiedOrLast(j, channelSegment);
                }
                incCompletedExpandBufferAttempts$default(this);
                return;
            }
            if (channelSegment.id != j) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                while (true) {
                    findSegmentInternal = InlineList.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
                    if (!InlineList.m746isClosedimpl(findSegmentInternal)) {
                        Segment m745getSegmentimpl = InlineList.m745getSegmentimpl(findSegmentInternal);
                        while (true) {
                            Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                            if (segment.id >= m745getSegmentimpl.id) {
                                break;
                            }
                            if (!m745getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, m745getSegmentimpl)) {
                                if (atomicReferenceFieldUpdater.get(this) != segment) {
                                    if (m745getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                        m745getSegmentimpl.remove();
                                    }
                                }
                            }
                            if (segment.decPointers$kotlinx_coroutines_core()) {
                                segment.remove();
                            }
                        }
                    } else {
                        break;
                    }
                }
                ChannelSegment channelSegment2 = null;
                if (InlineList.m746isClosedimpl(findSegmentInternal)) {
                    completeCloseOrCancel();
                    moveSegmentBufferEndToSpecifiedOrLast(j, channelSegment);
                    incCompletedExpandBufferAttempts$default(this);
                } else {
                    ChannelSegment channelSegment3 = (ChannelSegment) InlineList.m745getSegmentimpl(findSegmentInternal);
                    long j2 = channelSegment3.id;
                    if (j2 > j) {
                        long j3 = j2 * BufferedChannelKt.SEGMENT_SIZE;
                        if (bufferEnd$volatile$FU.compareAndSet(this, andIncrement + 1, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = completedExpandBuffersAndPauseFlag$volatile$FU;
                            if ((atomicLongFieldUpdater.addAndGet(this, j3 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            incCompletedExpandBufferAttempts$default(this);
                        }
                    } else {
                        channelSegment2 = channelSegment3;
                    }
                }
                if (channelSegment2 == null) {
                    continue;
                } else {
                    channelSegment = channelSegment2;
                }
            }
            int i = (int) (andIncrement % BufferedChannelKt.SEGMENT_SIZE);
            Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
            boolean z = state$kotlinx_coroutines_core instanceof Waiter;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = receivers$volatile$FU;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.RESUMING_BY_EB)) {
                while (true) {
                    Object state$kotlinx_coroutines_core2 = channelSegment.getState$kotlinx_coroutines_core(i);
                    if (!(state$kotlinx_coroutines_core2 instanceof Waiter)) {
                        if (state$kotlinx_coroutines_core2 != BufferedChannelKt.INTERRUPTED_SEND) {
                            if (state$kotlinx_coroutines_core2 != null) {
                                if (state$kotlinx_coroutines_core2 == BufferedChannelKt.BUFFERED || state$kotlinx_coroutines_core2 == BufferedChannelKt.POISONED || state$kotlinx_coroutines_core2 == BufferedChannelKt.DONE_RCV || state$kotlinx_coroutines_core2 == BufferedChannelKt.INTERRUPTED_RCV || state$kotlinx_coroutines_core2 == BufferedChannelKt.CHANNEL_CLOSED) {
                                    break loop0;
                                }
                                if (state$kotlinx_coroutines_core2 != BufferedChannelKt.RESUMING_BY_RCV) {
                                    throw new IllegalStateException(("Unexpected cell state: " + state$kotlinx_coroutines_core2).toString());
                                }
                            } else if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.IN_BUFFER)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, new WaiterEB((Waiter) state$kotlinx_coroutines_core2))) {
                            break loop0;
                        }
                    } else if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.RESUMING_BY_EB)) {
                        if (tryResumeSender(state$kotlinx_coroutines_core2)) {
                            channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.BUFFERED);
                            break;
                        } else {
                            channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.INTERRUPTED_SEND);
                            channelSegment.onSlotCleaned();
                        }
                    }
                }
            } else if (tryResumeSender(state$kotlinx_coroutines_core)) {
                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.BUFFERED);
                break;
            } else {
                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.INTERRUPTED_SEND);
                channelSegment.onSlotCleaned();
                incCompletedExpandBufferAttempts$default(this);
            }
        }
        incCompletedExpandBufferAttempts$default(this);
    }

    public final ChannelSegment findSegmentReceive(long j, ChannelSegment channelSegment) {
        Object findSegmentInternal;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        ChannelSegment channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            findSegmentInternal = InlineList.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
            if (!InlineList.m746isClosedimpl(findSegmentInternal)) {
                Segment m745getSegmentimpl = InlineList.m745getSegmentimpl(findSegmentInternal);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = receiveSegment$volatile$FU;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= m745getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!m745getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, m745getSegmentimpl)) {
                        if (atomicReferenceFieldUpdater.get(this) != segment) {
                            if (m745getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                m745getSegmentimpl.remove();
                            }
                        }
                    }
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (InlineList.m746isClosedimpl(findSegmentInternal)) {
            completeCloseOrCancel();
            if (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE >= getSendersCounter$kotlinx_coroutines_core()) {
                return null;
            }
            channelSegment.cleanPrev();
            return null;
        }
        ChannelSegment channelSegment3 = (ChannelSegment) InlineList.m745getSegmentimpl(findSegmentInternal);
        boolean isRendezvousOrUnlimited = isRendezvousOrUnlimited();
        long j3 = channelSegment3.id;
        if (!isRendezvousOrUnlimited && j <= bufferEnd$volatile$FU.get(this) / BufferedChannelKt.SEGMENT_SIZE) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = bufferEndSegment$volatile$FU;
                Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                if (segment2.id >= j3 || !channelSegment3.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, segment2, channelSegment3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != segment2) {
                        if (channelSegment3.decPointers$kotlinx_coroutines_core()) {
                            channelSegment3.remove();
                        }
                    }
                }
                if (segment2.decPointers$kotlinx_coroutines_core()) {
                    segment2.remove();
                }
            }
        }
        if (j3 <= j) {
            return channelSegment3;
        }
        long j4 = BufferedChannelKt.SEGMENT_SIZE * j3;
        do {
            atomicLongFieldUpdater = receivers$volatile$FU;
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j4) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j4));
        if (j3 * BufferedChannelKt.SEGMENT_SIZE >= getSendersCounter$kotlinx_coroutines_core()) {
            return null;
        }
        channelSegment3.cleanPrev();
        return null;
    }

    public final Throwable getCloseCause() {
        return (Throwable) _closeCause$volatile$FU.get(this);
    }

    public final Throwable getReceiveException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedReceiveChannelException("Channel was closed") : closeCause;
    }

    public final Throwable getSendException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new IllegalSeekPositionException("Channel was closed") : closeCause;
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        return sendersAndCloseStatus$volatile$FU.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c6, code lost:
    
        r0 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.ConcurrentLinkedListNode) kotlinx.coroutines.internal.ConcurrentLinkedListNode._prev$volatile$FU.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isClosed(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = receivers$volatile$FU;
        if (i == 2) {
            completeClose(j & 1152921504606846975L);
            if (z) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = receiveSegment$volatile$FU;
                    ChannelSegment channelSegment = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
                    long j2 = atomicLongFieldUpdater.get(this);
                    if (getSendersCounter$kotlinx_coroutines_core() <= j2) {
                        break;
                    }
                    long j3 = BufferedChannelKt.SEGMENT_SIZE;
                    long j4 = j2 / j3;
                    if (channelSegment.id != j4 && (channelSegment = findSegmentReceive(j4, channelSegment)) == null) {
                        if (((ChannelSegment) atomicReferenceFieldUpdater.get(this)).id < j4) {
                            break;
                        }
                    } else {
                        channelSegment.cleanPrev();
                        int i2 = (int) (j2 % j3);
                        while (true) {
                            Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i2);
                            if (state$kotlinx_coroutines_core == null || state$kotlinx_coroutines_core == BufferedChannelKt.IN_BUFFER) {
                                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i2, BufferedChannelKt.POISONED)) {
                                    expandBuffer();
                                    break;
                                }
                            } else {
                                if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED) {
                                    return false;
                                }
                                if (state$kotlinx_coroutines_core != BufferedChannelKt.INTERRUPTED_SEND && state$kotlinx_coroutines_core != BufferedChannelKt.CHANNEL_CLOSED && state$kotlinx_coroutines_core != BufferedChannelKt.DONE_RCV && state$kotlinx_coroutines_core != BufferedChannelKt.POISONED) {
                                    if (state$kotlinx_coroutines_core == BufferedChannelKt.RESUMING_BY_EB) {
                                        return false;
                                    }
                                    if (state$kotlinx_coroutines_core != BufferedChannelKt.RESUMING_BY_RCV && j2 == atomicLongFieldUpdater.get(this)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        receivers$volatile$FU.compareAndSet(this, j2, j2 + 1);
                    }
                }
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m("unexpected close status: ", i).toString());
            }
            ChannelSegment completeClose = completeClose(j & 1152921504606846975L);
            HttpException httpException = null;
            Object obj = null;
            loop0: do {
                int i3 = BufferedChannelKt.SEGMENT_SIZE - 1;
                while (true) {
                    if (-1 >= i3) {
                        break;
                    }
                    long j5 = (completeClose.id * BufferedChannelKt.SEGMENT_SIZE) + i3;
                    while (true) {
                        Object state$kotlinx_coroutines_core2 = completeClose.getState$kotlinx_coroutines_core(i3);
                        if (state$kotlinx_coroutines_core2 == BufferedChannelKt.DONE_RCV) {
                            break loop0;
                        }
                        Symbol symbol = BufferedChannelKt.BUFFERED;
                        AtomicReferenceArray atomicReferenceArray = completeClose.data;
                        Function1 function1 = this.onUndeliveredElement;
                        if (state$kotlinx_coroutines_core2 == symbol) {
                            if (j5 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (completeClose.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i3, BufferedChannelKt.CHANNEL_CLOSED)) {
                                if (function1 != null) {
                                    httpException = InlineList.callUndeliveredElementCatchingException(function1, atomicReferenceArray.get(i3 * 2), httpException);
                                }
                                completeClose.setElementLazy(i3, null);
                                completeClose.onSlotCleaned();
                            }
                        } else if (state$kotlinx_coroutines_core2 == BufferedChannelKt.IN_BUFFER || state$kotlinx_coroutines_core2 == null) {
                            if (completeClose.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i3, BufferedChannelKt.CHANNEL_CLOSED)) {
                                completeClose.onSlotCleaned();
                                break;
                            }
                        } else if (!(state$kotlinx_coroutines_core2 instanceof Waiter) && !(state$kotlinx_coroutines_core2 instanceof WaiterEB)) {
                            Symbol symbol2 = BufferedChannelKt.RESUMING_BY_EB;
                            if (state$kotlinx_coroutines_core2 == symbol2 || state$kotlinx_coroutines_core2 == BufferedChannelKt.RESUMING_BY_RCV) {
                                break loop0;
                            }
                            if (state$kotlinx_coroutines_core2 != symbol2) {
                                break;
                            }
                        } else {
                            if (j5 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            Waiter waiter = state$kotlinx_coroutines_core2 instanceof WaiterEB ? ((WaiterEB) state$kotlinx_coroutines_core2).waiter : (Waiter) state$kotlinx_coroutines_core2;
                            if (completeClose.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i3, BufferedChannelKt.CHANNEL_CLOSED)) {
                                if (function1 != null) {
                                    httpException = InlineList.callUndeliveredElementCatchingException(function1, atomicReferenceArray.get(i3 * 2), httpException);
                                }
                                obj = InlineList.m747plusFjFbRPM(obj, waiter);
                                completeClose.setElementLazy(i3, null);
                                completeClose.onSlotCleaned();
                            }
                        }
                    }
                    i3--;
                }
            } while (completeClose != null);
            if (obj != null) {
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        resumeWaiterOnClosedChannel((Waiter) arrayList.get(size), false);
                    }
                } else {
                    resumeWaiterOnClosedChannel((Waiter) obj, false);
                }
            }
            if (httpException != null) {
                throw httpException;
            }
        }
        return true;
    }

    public boolean isConflatedDropOldest() {
        return false;
    }

    public final boolean isRendezvousOrUnlimited() {
        long j = bufferEnd$volatile$FU.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final BufferedChannelIterator iterator() {
        return new BufferedChannelIterator();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void moveSegmentBufferEndToSpecifiedOrLast(long j, ChannelSegment channelSegment) {
        ChannelSegment channelSegment2;
        ChannelSegment channelSegment3;
        while (channelSegment.id < j && (channelSegment3 = (ChannelSegment) channelSegment.getNext()) != null) {
            channelSegment = channelSegment3;
        }
        while (true) {
            if (!channelSegment.isRemoved() || (channelSegment2 = (ChannelSegment) channelSegment.getNext()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bufferEndSegment$volatile$FU;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= channelSegment.id) {
                        return;
                    }
                    if (!channelSegment.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, channelSegment)) {
                        if (atomicReferenceFieldUpdater.get(this) != segment) {
                            if (channelSegment.decPointers$kotlinx_coroutines_core()) {
                                channelSegment.remove();
                            }
                        }
                    }
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                        return;
                    }
                    return;
                }
            }
            channelSegment = channelSegment2;
        }
    }

    public final Object onClosedSend(Object obj, Continuation continuation) {
        HttpException callUndeliveredElementCatchingException;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (callUndeliveredElementCatchingException = InlineList.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(getSendException()));
        } else {
            ResultKt.addSuppressed(callUndeliveredElementCatchingException, getSendException());
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(callUndeliveredElementCatchingException));
        }
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [kotlinx.coroutines.CancellableContinuationImpl] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, kotlinx.coroutines.channels.BufferedChannel] */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object receive(SuspendLambda suspendLambda) {
        ChannelSegment channelSegment;
        ?? r15;
        Object updateCellReceive;
        CancellableContinuationImpl cancellableContinuationImpl;
        ChannelSegment channelSegment2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = receiveSegment$volatile$FU;
        ChannelSegment channelSegment3 = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
            if (isClosed(atomicLongFieldUpdater.get(this), true)) {
                Throwable receiveException = getReceiveException();
                int i = StackTraceRecoveryKt.$r8$clinit;
                throw receiveException;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = receivers$volatile$FU;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (channelSegment3.id != j2) {
                ChannelSegment findSegmentReceive = findSegmentReceive(j2, channelSegment3);
                if (findSegmentReceive == null) {
                    continue;
                } else {
                    channelSegment = findSegmentReceive;
                }
            } else {
                channelSegment = channelSegment3;
            }
            Object updateCellReceive2 = updateCellReceive(channelSegment, i2, andIncrement, null);
            Symbol symbol = BufferedChannelKt.SUSPEND;
            if (updateCellReceive2 == symbol) {
                throw new IllegalStateException("unexpected");
            }
            Symbol symbol2 = BufferedChannelKt.FAILED;
            if (updateCellReceive2 != symbol2) {
                if (updateCellReceive2 != BufferedChannelKt.SUSPEND_NO_WAITER) {
                    channelSegment.cleanPrev();
                    return updateCellReceive2;
                }
                CancellableContinuationImpl orCreateCancellableContinuation = JobKt.getOrCreateCancellableContinuation(ImageLoaders.intercepted(suspendLambda));
                try {
                    updateCellReceive = updateCellReceive(channelSegment, i2, andIncrement, orCreateCancellableContinuation);
                } catch (Throwable th) {
                    th = th;
                    r15 = orCreateCancellableContinuation;
                }
                try {
                    if (updateCellReceive == symbol) {
                        cancellableContinuationImpl = orCreateCancellableContinuation;
                        cancellableContinuationImpl.invokeOnCancellation(channelSegment, i2);
                    } else {
                        cancellableContinuationImpl = orCreateCancellableContinuation;
                        BufferedChannel$bindCancellationFun$2 bufferedChannel$bindCancellationFun$2 = null;
                        Function1 function1 = this.onUndeliveredElement;
                        if (updateCellReceive == symbol2) {
                            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                                channelSegment.cleanPrev();
                            }
                            ChannelSegment channelSegment4 = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (isClosed(atomicLongFieldUpdater.get(this), true)) {
                                    cancellableContinuationImpl.resumeWith(ResultKt.createFailure(getReceiveException()));
                                    break;
                                }
                                long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                long j4 = andIncrement2 / j3;
                                int i3 = (int) (andIncrement2 % j3);
                                if (channelSegment4.id != j4) {
                                    ChannelSegment findSegmentReceive2 = findSegmentReceive(j4, channelSegment4);
                                    if (findSegmentReceive2 != null) {
                                        channelSegment2 = findSegmentReceive2;
                                    }
                                } else {
                                    channelSegment2 = channelSegment4;
                                }
                                Function1 function12 = function1;
                                updateCellReceive = updateCellReceive(channelSegment2, i3, andIncrement2, cancellableContinuationImpl);
                                if (updateCellReceive == BufferedChannelKt.SUSPEND) {
                                    cancellableContinuationImpl.invokeOnCancellation(channelSegment2, i3);
                                    break;
                                }
                                if (updateCellReceive == BufferedChannelKt.FAILED) {
                                    if (andIncrement2 < getSendersCounter$kotlinx_coroutines_core()) {
                                        channelSegment2.cleanPrev();
                                    }
                                    channelSegment4 = channelSegment2;
                                    function1 = function12;
                                } else {
                                    if (updateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    channelSegment2.cleanPrev();
                                    if (function12 != null) {
                                        bufferedChannel$bindCancellationFun$2 = bindCancellationFun();
                                    }
                                }
                            }
                        } else {
                            channelSegment.cleanPrev();
                            if (function1 != null) {
                                bufferedChannel$bindCancellationFun$2 = bindCancellationFun();
                            }
                        }
                        cancellableContinuationImpl.resume(updateCellReceive, bufferedChannel$bindCancellationFun$2);
                    }
                    return cancellableContinuationImpl.getResult();
                } catch (Throwable th2) {
                    th = th2;
                    r15 = symbol;
                    r15.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                    throw th;
                }
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                channelSegment.cleanPrev();
            }
            channelSegment3 = channelSegment;
        }
    }

    public final void resumeWaiterOnClosedChannel(Waiter waiter, boolean z) {
        if (waiter instanceof CancellableContinuation) {
            ((Continuation) waiter).resumeWith(ResultKt.createFailure(z ? getReceiveException() : getSendException()));
            return;
        }
        if (!(waiter instanceof BufferedChannelIterator)) {
            throw new IllegalStateException(("Unexpected waiter: " + waiter).toString());
        }
        BufferedChannelIterator bufferedChannelIterator = (BufferedChannelIterator) waiter;
        CancellableContinuationImpl cancellableContinuationImpl = bufferedChannelIterator.continuation;
        Intrinsics.checkNotNull(cancellableContinuationImpl);
        bufferedChannelIterator.continuation = null;
        bufferedChannelIterator.receiveResult = BufferedChannelKt.CHANNEL_CLOSED;
        Throwable closeCause = BufferedChannel.this.getCloseCause();
        if (closeCause == null) {
            cancellableContinuationImpl.resumeWith(Boolean.FALSE);
        } else {
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(closeCause));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01e4, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f1, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f5, code lost:
    
        access$onClosedSendOnNoWaiterSuspend(r26, r27, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f8, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fe, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ca, code lost:
    
        r3.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01cd, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x014f, code lost:
    
        if (r24 >= r5.get(r26)) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0151, code lost:
    
        r19.cleanPrev();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0154, code lost:
    
        r2 = r27;
        r3 = r28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [kotlinx.coroutines.CancellableContinuationImpl] */
    @Override // kotlinx.coroutines.channels.SendChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object send(Object obj, Continuation continuation) {
        ChannelSegment channelSegment;
        Unit unit;
        ?? r3;
        CancellableContinuationImpl cancellableContinuationImpl;
        Object result;
        CancellableContinuationImpl cancellableContinuationImpl2;
        ChannelSegment channelSegment2;
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sendSegment$volatile$FU;
        ChannelSegment channelSegment3 = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean isClosed = isClosed(andIncrement, false);
            int i = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = channelSegment3.id;
            Unit unit2 = Unit.INSTANCE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (j4 != j3) {
                ChannelSegment access$findSegmentSend = access$findSegmentSend(this, j3, channelSegment3);
                if (access$findSegmentSend != null) {
                    channelSegment = access$findSegmentSend;
                } else if (isClosed) {
                    Object onClosedSend = onClosedSend(obj, continuation);
                    if (onClosedSend == coroutineSingletons) {
                        return onClosedSend;
                    }
                    unit = unit2;
                }
            } else {
                channelSegment = channelSegment3;
            }
            int access$updateCellSend = access$updateCellSend(this, channelSegment, i2, obj, j, null, isClosed);
            if (access$updateCellSend == 0) {
                unit = unit2;
                channelSegment.cleanPrev();
                break;
            }
            if (access$updateCellSend == 1) {
                break;
            }
            if (access$updateCellSend != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = receivers$volatile$FU;
                if (access$updateCellSend == 3) {
                    CancellableContinuationImpl orCreateCancellableContinuation = JobKt.getOrCreateCancellableContinuation(ImageLoaders.intercepted(continuation));
                    int i3 = i2;
                    try {
                        int access$updateCellSend2 = access$updateCellSend(this, channelSegment, i3, obj, j, orCreateCancellableContinuation, false);
                        try {
                            if (access$updateCellSend2 != 0) {
                                if (access$updateCellSend2 != 1) {
                                    if (access$updateCellSend2 == 2) {
                                        cancellableContinuationImpl = orCreateCancellableContinuation;
                                        unit = unit2;
                                        cancellableContinuationImpl.invokeOnCancellation(channelSegment, i2 + i);
                                    } else if (access$updateCellSend2 == 4) {
                                        cancellableContinuationImpl = orCreateCancellableContinuation;
                                        unit = unit2;
                                        if (j < atomicLongFieldUpdater2.get(this)) {
                                            channelSegment.cleanPrev();
                                        }
                                        access$onClosedSendOnNoWaiterSuspend(this, obj, cancellableContinuationImpl);
                                    } else {
                                        if (access$updateCellSend2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        channelSegment.cleanPrev();
                                        ChannelSegment channelSegment4 = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean isClosed2 = isClosed(andIncrement2, false);
                                            int i4 = BufferedChannelKt.SEGMENT_SIZE;
                                            long j6 = i4;
                                            long j7 = j5 / j6;
                                            int i5 = (int) (j5 % j6);
                                            if (channelSegment4.id != j7) {
                                                try {
                                                    ChannelSegment access$findSegmentSend2 = access$findSegmentSend(this, j7, channelSegment4);
                                                    if (access$findSegmentSend2 != null) {
                                                        cancellableContinuationImpl2 = orCreateCancellableContinuation;
                                                        channelSegment2 = access$findSegmentSend2;
                                                    } else if (isClosed2) {
                                                        break;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    CancellableContinuationImpl cancellableContinuationImpl3 = orCreateCancellableContinuation;
                                                }
                                            } else {
                                                cancellableContinuationImpl2 = orCreateCancellableContinuation;
                                                channelSegment2 = channelSegment4;
                                            }
                                            orCreateCancellableContinuation = cancellableContinuationImpl2;
                                            ChannelSegment channelSegment5 = channelSegment2;
                                            int access$updateCellSend3 = access$updateCellSend(this, channelSegment2, i5, obj, j5, orCreateCancellableContinuation, isClosed2);
                                            if (access$updateCellSend3 == 0) {
                                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                                unit = unit2;
                                                channelSegment5.cleanPrev();
                                                break;
                                            }
                                            if (access$updateCellSend3 == 1) {
                                                break;
                                            }
                                            if (access$updateCellSend3 == 2) {
                                                obj2 = obj;
                                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                                if (isClosed2) {
                                                    channelSegment5.onSlotCleaned();
                                                } else {
                                                    cancellableContinuationImpl.invokeOnCancellation(channelSegment5, i5 + i4);
                                                }
                                            } else {
                                                if (access$updateCellSend3 == 3) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                if (access$updateCellSend3 == 4) {
                                                    break;
                                                }
                                                if (access$updateCellSend3 == 5) {
                                                    channelSegment5.cleanPrev();
                                                }
                                                channelSegment4 = channelSegment5;
                                            }
                                        }
                                        access$onClosedSendOnNoWaiterSuspend(this, obj2, cancellableContinuationImpl);
                                        unit = unit2;
                                    }
                                    result = cancellableContinuationImpl.getResult();
                                    if (result != coroutineSingletons) {
                                        result = unit;
                                    }
                                    if (result == coroutineSingletons) {
                                        return result;
                                    }
                                }
                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                unit = unit2;
                                cancellableContinuationImpl.resumeWith(unit);
                                result = cancellableContinuationImpl.getResult();
                                if (result != coroutineSingletons) {
                                }
                                if (result == coroutineSingletons) {
                                }
                            } else {
                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                unit = unit2;
                                channelSegment.cleanPrev();
                            }
                            cancellableContinuationImpl.resumeWith(unit);
                            result = cancellableContinuationImpl.getResult();
                            if (result != coroutineSingletons) {
                            }
                            if (result == coroutineSingletons) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r3 = i3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r3 = orCreateCancellableContinuation;
                    }
                } else if (access$updateCellSend != 4) {
                    if (access$updateCellSend == 5) {
                        channelSegment.cleanPrev();
                    }
                    channelSegment3 = channelSegment;
                } else {
                    if (j < atomicLongFieldUpdater2.get(this)) {
                        channelSegment.cleanPrev();
                    }
                    Object onClosedSend2 = onClosedSend(obj, continuation);
                    if (onClosedSend2 == coroutineSingletons) {
                        return onClosedSend2;
                    }
                }
            } else {
                unit = unit2;
                if (isClosed) {
                    channelSegment.onSlotCleaned();
                    Object onClosedSend3 = onClosedSend(obj, continuation);
                    if (onClosedSend3 == coroutineSingletons) {
                        return onClosedSend3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x018b, code lost:
    
        r3 = (kotlinx.coroutines.channels.ChannelSegment) r3.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0192, code lost:
    
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = (int) (sendersAndCloseStatus$volatile$FU.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.capacity + ',');
        sb.append("data=[");
        int i2 = 0;
        List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ChannelSegment[]{receiveSegment$volatile$FU.get(this), sendSegment$volatile$FU.get(this), bufferEndSegment$volatile$FU.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listOf) {
            if (((ChannelSegment) obj) != BufferedChannelKt.NULL_SEGMENT) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((ChannelSegment) next).id;
            do {
                Object next2 = it.next();
                long j2 = ((ChannelSegment) next2).id;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        long j3 = receivers$volatile$FU.get(this);
        long sendersCounter$kotlinx_coroutines_core = getSendersCounter$kotlinx_coroutines_core();
        loop2: while (true) {
            int i3 = BufferedChannelKt.SEGMENT_SIZE;
            int i4 = i2;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                long j4 = (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE) + i4;
                if (j4 >= sendersCounter$kotlinx_coroutines_core && j4 >= j3) {
                    break loop2;
                }
                Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i4);
                Object obj2 = channelSegment.data.get(i4 * 2);
                if (state$kotlinx_coroutines_core instanceof CancellableContinuation) {
                    str = (j4 >= j3 || j4 < sendersCounter$kotlinx_coroutines_core) ? (j4 >= sendersCounter$kotlinx_coroutines_core || j4 < j3) ? "cont" : "send" : "receive";
                } else if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                    str = "EB(" + state$kotlinx_coroutines_core + ')';
                } else if (Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.RESUMING_BY_RCV) || Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.RESUMING_BY_EB)) {
                    str = "resuming_sender";
                } else {
                    if (state$kotlinx_coroutines_core != null && !state$kotlinx_coroutines_core.equals(BufferedChannelKt.IN_BUFFER) && !state$kotlinx_coroutines_core.equals(BufferedChannelKt.DONE_RCV) && !state$kotlinx_coroutines_core.equals(BufferedChannelKt.POISONED) && !state$kotlinx_coroutines_core.equals(BufferedChannelKt.INTERRUPTED_RCV) && !state$kotlinx_coroutines_core.equals(BufferedChannelKt.INTERRUPTED_SEND) && !state$kotlinx_coroutines_core.equals(BufferedChannelKt.CHANNEL_CLOSED)) {
                        str = state$kotlinx_coroutines_core.toString();
                    }
                    i4++;
                }
                if (obj2 != null) {
                    sb.append("(" + str + ',' + obj2 + "),");
                } else {
                    sb.append(str + ',');
                }
                i4++;
            }
            i2 = 0;
        }
        if (StringsKt.last(sb) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: tryReceive-PtdJZtk, reason: not valid java name */
    public final Object mo742tryReceivePtdJZtk() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = receivers$volatile$FU;
        long j = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = sendersAndCloseStatus$volatile$FU;
        long j2 = atomicLongFieldUpdater2.get(this);
        if (isClosed(j2, true)) {
            return new ChannelResult$Closed(getCloseCause());
        }
        long j3 = j2 & 1152921504606846975L;
        Object obj = ChannelKt.failed;
        if (j >= j3) {
            return obj;
        }
        Object obj2 = BufferedChannelKt.INTERRUPTED_RCV;
        ChannelSegment channelSegment = (ChannelSegment) receiveSegment$volatile$FU.get(this);
        while (!isClosed(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = BufferedChannelKt.SEGMENT_SIZE;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (channelSegment.id != j5) {
                ChannelSegment findSegmentReceive = findSegmentReceive(j5, channelSegment);
                if (findSegmentReceive == null) {
                    continue;
                } else {
                    channelSegment = findSegmentReceive;
                }
            }
            Object updateCellReceive = updateCellReceive(channelSegment, i, andIncrement, obj2);
            if (updateCellReceive == BufferedChannelKt.SUSPEND) {
                Waiter waiter = obj2 instanceof Waiter ? (Waiter) obj2 : null;
                if (waiter != null) {
                    waiter.invokeOnCancellation(channelSegment, i);
                }
                waitExpandBufferCompletion$kotlinx_coroutines_core(andIncrement);
                channelSegment.onSlotCleaned();
            } else if (updateCellReceive == BufferedChannelKt.FAILED) {
                if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                    channelSegment.cleanPrev();
                }
            } else {
                if (updateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                    throw new IllegalStateException("unexpected");
                }
                channelSegment.cleanPrev();
                obj = updateCellReceive;
            }
            return obj;
        }
        return new ChannelResult$Closed(getCloseCause());
    }

    public final boolean tryResumeReceiver(Object obj, Object obj2) {
        if (!(obj instanceof BufferedChannelIterator)) {
            if (obj instanceof CancellableContinuation) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return BufferedChannelKt.tryResume0((CancellableContinuation) obj, obj2, this.onUndeliveredElement != null ? bindCancellationFun() : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        BufferedChannelIterator bufferedChannelIterator = (BufferedChannelIterator) obj;
        CancellableContinuationImpl cancellableContinuationImpl = bufferedChannelIterator.continuation;
        Intrinsics.checkNotNull(cancellableContinuationImpl);
        bufferedChannelIterator.continuation = null;
        bufferedChannelIterator.receiveResult = obj2;
        Boolean bool = Boolean.TRUE;
        Function1 function1 = BufferedChannel.this.onUndeliveredElement;
        return BufferedChannelKt.tryResume0(cancellableContinuationImpl, bool, function1 != null ? new BufferedChannel$$ExternalSyntheticLambda0(function1, 0, obj2) : null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return r1;
     */
    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo743trySendJP2dKIU(Object obj) {
        ChannelSegment channelSegment;
        ChannelSegment channelSegment2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
        boolean z = isClosed(atomicLongFieldUpdater.get(this), false) ? false : !bufferOrRendezvousSend(r0 & 1152921504606846975L);
        ChannelResult$Failed channelResult$Failed = ChannelKt.failed;
        if (!z) {
            Object obj2 = BufferedChannelKt.INTERRUPTED_SEND;
            ChannelSegment channelSegment3 = (ChannelSegment) sendSegment$volatile$FU.get(this);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j = andIncrement & 1152921504606846975L;
                boolean isClosed = isClosed(andIncrement, false);
                int i = BufferedChannelKt.SEGMENT_SIZE;
                long j2 = i;
                long j3 = j / j2;
                int i2 = (int) (j % j2);
                if (channelSegment3.id != j3) {
                    ChannelSegment access$findSegmentSend = access$findSegmentSend(this, j3, channelSegment3);
                    if (access$findSegmentSend != null) {
                        channelSegment = access$findSegmentSend;
                    } else if (isClosed) {
                        return new ChannelResult$Closed(getSendException());
                    }
                } else {
                    channelSegment = channelSegment3;
                }
                ChannelSegment channelSegment4 = channelSegment;
                int access$updateCellSend = access$updateCellSend(this, channelSegment, i2, obj, j, obj2, isClosed);
                Unit unit = Unit.INSTANCE;
                if (access$updateCellSend == 0) {
                    channelSegment4.cleanPrev();
                    break;
                }
                if (access$updateCellSend == 1) {
                    break;
                }
                if (access$updateCellSend == 2) {
                    if (isClosed) {
                        channelSegment4.onSlotCleaned();
                        return new ChannelResult$Closed(getSendException());
                    }
                    Waiter waiter = obj2 instanceof Waiter ? (Waiter) obj2 : null;
                    if (waiter != null) {
                        channelSegment2 = channelSegment4;
                        waiter.invokeOnCancellation(channelSegment2, i2 + i);
                    } else {
                        channelSegment2 = channelSegment4;
                    }
                    channelSegment2.onSlotCleaned();
                    return channelResult$Failed;
                }
                if (access$updateCellSend == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (access$updateCellSend == 4) {
                    if (j < receivers$volatile$FU.get(this)) {
                        channelSegment4.cleanPrev();
                    }
                    return new ChannelResult$Closed(getSendException());
                }
                if (access$updateCellSend == 5) {
                    channelSegment4.cleanPrev();
                }
                channelSegment3 = channelSegment4;
            }
        } else {
            return channelResult$Failed;
        }
    }

    public final Object updateCellReceive(ChannelSegment channelSegment, int i, long j, Object obj) {
        Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
        AtomicReferenceArray atomicReferenceArray = channelSegment.data;
        AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
        if (state$kotlinx_coroutines_core == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.SUSPEND_NO_WAITER;
                }
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, obj)) {
                    expandBuffer();
                    return BufferedChannelKt.SUSPEND;
                }
            }
        } else if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED && channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.DONE_RCV)) {
            expandBuffer();
            Object obj2 = atomicReferenceArray.get(i * 2);
            channelSegment.setElementLazy(i, null);
            return obj2;
        }
        while (true) {
            Object state$kotlinx_coroutines_core2 = channelSegment.getState$kotlinx_coroutines_core(i);
            if (state$kotlinx_coroutines_core2 == null || state$kotlinx_coroutines_core2 == BufferedChannelKt.IN_BUFFER) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.POISONED)) {
                        expandBuffer();
                        return BufferedChannelKt.FAILED;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.SUSPEND_NO_WAITER;
                    }
                    if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, obj)) {
                        expandBuffer();
                        return BufferedChannelKt.SUSPEND;
                    }
                }
            } else {
                if (state$kotlinx_coroutines_core2 != BufferedChannelKt.BUFFERED) {
                    Symbol symbol = BufferedChannelKt.INTERRUPTED_SEND;
                    if (state$kotlinx_coroutines_core2 != symbol && state$kotlinx_coroutines_core2 != BufferedChannelKt.POISONED) {
                        if (state$kotlinx_coroutines_core2 == BufferedChannelKt.CHANNEL_CLOSED) {
                            expandBuffer();
                            return BufferedChannelKt.FAILED;
                        }
                        if (state$kotlinx_coroutines_core2 != BufferedChannelKt.RESUMING_BY_EB && channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.RESUMING_BY_RCV)) {
                            boolean z = state$kotlinx_coroutines_core2 instanceof WaiterEB;
                            if (z) {
                                state$kotlinx_coroutines_core2 = ((WaiterEB) state$kotlinx_coroutines_core2).waiter;
                            }
                            if (tryResumeSender(state$kotlinx_coroutines_core2)) {
                                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.DONE_RCV);
                                expandBuffer();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                channelSegment.setElementLazy(i, null);
                                return obj3;
                            }
                            channelSegment.setState$kotlinx_coroutines_core(i, symbol);
                            channelSegment.onSlotCleaned();
                            if (z) {
                                expandBuffer();
                            }
                            return BufferedChannelKt.FAILED;
                        }
                    }
                    return BufferedChannelKt.FAILED;
                }
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.DONE_RCV)) {
                    expandBuffer();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    channelSegment.setElementLazy(i, null);
                    return obj4;
                }
            }
        }
    }

    public final int updateCellSendSlow(ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
            if (state$kotlinx_coroutines_core == null) {
                if (!bufferOrRendezvousSend(j) || z) {
                    if (z) {
                        if (channelSegment.casState$kotlinx_coroutines_core(null, i, BufferedChannelKt.INTERRUPTED_SEND)) {
                            channelSegment.onSlotCleaned();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (channelSegment.casState$kotlinx_coroutines_core(null, i, obj2)) {
                            return 2;
                        }
                    }
                } else if (channelSegment.casState$kotlinx_coroutines_core(null, i, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (state$kotlinx_coroutines_core != BufferedChannelKt.IN_BUFFER) {
                    Symbol symbol = BufferedChannelKt.INTERRUPTED_RCV;
                    if (state$kotlinx_coroutines_core == symbol) {
                        channelSegment.setElementLazy(i, null);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.POISONED) {
                        channelSegment.setElementLazy(i, null);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.CHANNEL_CLOSED) {
                        channelSegment.setElementLazy(i, null);
                        completeCloseOrCancel();
                        return 4;
                    }
                    channelSegment.setElementLazy(i, null);
                    if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                        state$kotlinx_coroutines_core = ((WaiterEB) state$kotlinx_coroutines_core).waiter;
                    }
                    if (tryResumeReceiver(state$kotlinx_coroutines_core, obj)) {
                        channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.DONE_RCV);
                        return 0;
                    }
                    if (channelSegment.data.getAndSet((i * 2) + 1, symbol) == symbol) {
                        return 5;
                    }
                    channelSegment.onCancelledRequest(i, true);
                    return 5;
                }
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            }
        }
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        if (isRendezvousOrUnlimited()) {
            return;
        }
        do {
            atomicLongFieldUpdater = bufferEnd$volatile$FU;
        } while (atomicLongFieldUpdater.get(this) <= j);
        int i = BufferedChannelKt.EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = completedExpandBuffersAndPauseFlag$volatile$FU;
            if (i2 >= i) {
                do {
                    j2 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(this);
                    long j5 = atomicLongFieldUpdater2.get(this);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j5, j6 + 4611686018427387904L);
                    }
                }
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, j3 & 4611686018427387903L));
                return;
            }
            long j7 = atomicLongFieldUpdater.get(this);
            if (j7 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j7 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i2++;
            }
        }
    }
}
