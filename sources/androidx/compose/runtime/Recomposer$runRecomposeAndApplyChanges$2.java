package androidx.compose.runtime;

import android.os.Trace;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import coil.ImageLoaders;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes.dex */
public final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements Function3 {
    public /* synthetic */ MonotonicFrameClock L$0;
    public List L$1;
    public List L$2;
    public List L$3;
    public MutableScatterSet L$4;
    public MutableScatterSet L$5;
    public MutableScatterSet L$6;
    public Set L$7;
    public MutableScatterSet L$8;
    public int label;
    public final /* synthetic */ Recomposer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(Recomposer recomposer, Continuation continuation) {
        super(3, continuation);
        this.this$0 = recomposer;
    }

    public static final void access$invokeSuspend$clearRecompositionState(Recomposer recomposer, List list, List list2, List list3, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2, MutableScatterSet mutableScatterSet3, MutableScatterSet mutableScatterSet4) {
        synchronized (recomposer.stateLock) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    CompositionImpl compositionImpl = (CompositionImpl) list3.get(i);
                    compositionImpl.abandonChanges();
                    recomposer.recordFailedCompositionLocked(compositionImpl);
                }
                list3.clear();
                Object[] objArr = mutableScatterSet.elements;
                long[] jArr = mutableScatterSet.metadata;
                int length = jArr.length - 2;
                long j = -9187201950435737472L;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        long[] jArr2 = jArr;
                        if ((((~j2) << 7) & j2 & j) != j) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j2 & 255) < 128) {
                                    CompositionImpl compositionImpl2 = (CompositionImpl) objArr[(i2 << 3) + i4];
                                    compositionImpl2.abandonChanges();
                                    recomposer.recordFailedCompositionLocked(compositionImpl2);
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                        jArr = jArr2;
                        j = -9187201950435737472L;
                    }
                }
                mutableScatterSet.clear();
                Object[] objArr2 = mutableScatterSet2.elements;
                long[] jArr3 = mutableScatterSet2.metadata;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j3 = jArr3[i5];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j3 & 255) < 128) {
                                    ((CompositionImpl) objArr2[(i5 << 3) + i7]).changesApplied();
                                }
                                j3 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                mutableScatterSet2.clear();
                mutableScatterSet3.clear();
                Object[] objArr3 = mutableScatterSet4.elements;
                long[] jArr4 = mutableScatterSet4.metadata;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j4 = jArr4[i8];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j4 & 255) < 128) {
                                    CompositionImpl compositionImpl3 = (CompositionImpl) objArr3[(i8 << 3) + i10];
                                    compositionImpl3.abandonChanges();
                                    recomposer.recordFailedCompositionLocked(compositionImpl3);
                                }
                                j4 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            }
                        }
                        if (i8 == length3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                mutableScatterSet4.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void access$invokeSuspend$fillToInsert(List list, Recomposer recomposer) {
        list.clear();
        synchronized (recomposer.stateLock) {
            try {
                ArrayList arrayList = recomposer.compositionValuesAwaitingInsert;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((MovableContentStateReference) arrayList.get(i));
                }
                recomposer.compositionValuesAwaitingInsert.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, (Continuation) obj3);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = (MonotonicFrameClock) obj2;
        recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0149 -> B:6:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01fd -> B:24:0x01f8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MonotonicFrameClock monotonicFrameClock;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        MutableScatterSet mutableScatterSet;
        MutableScatterSet mutableScatterSet2;
        MutableScatterSet mutableScatterSet3;
        ScatterSetWrapper scatterSetWrapper;
        MutableScatterSet mutableScatterSet4;
        ScatterSetWrapper scatterSetWrapper2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        MutableScatterSet mutableScatterSet5;
        MutableScatterSet mutableScatterSet6;
        ArrayList arrayList6;
        Object obj2;
        CancellableContinuationImpl cancellableContinuationImpl;
        ArrayList arrayList7;
        MutableScatterSet mutableScatterSet7;
        MonotonicFrameClock monotonicFrameClock2;
        EmptyList emptyList;
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = this;
        int i = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = recomposer$runRecomposeAndApplyChanges$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            monotonicFrameClock = recomposer$runRecomposeAndApplyChanges$2.L$0;
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            int i3 = ScatterSetKt.$r8$clinit;
            mutableScatterSet = new MutableScatterSet();
            mutableScatterSet2 = new MutableScatterSet();
            mutableScatterSet3 = new MutableScatterSet();
            scatterSetWrapper = new ScatterSetWrapper(mutableScatterSet3);
            mutableScatterSet4 = new MutableScatterSet();
            synchronized (recomposer$runRecomposeAndApplyChanges$2.this$0.stateLock) {
            }
        } else if (i2 == 1) {
            MutableScatterSet mutableScatterSet8 = recomposer$runRecomposeAndApplyChanges$2.L$8;
            Set set = recomposer$runRecomposeAndApplyChanges$2.L$7;
            MutableScatterSet mutableScatterSet9 = recomposer$runRecomposeAndApplyChanges$2.L$6;
            MutableScatterSet mutableScatterSet10 = recomposer$runRecomposeAndApplyChanges$2.L$5;
            mutableScatterSet = recomposer$runRecomposeAndApplyChanges$2.L$4;
            ?? r10 = recomposer$runRecomposeAndApplyChanges$2.L$3;
            ?? r11 = recomposer$runRecomposeAndApplyChanges$2.L$2;
            ?? r12 = recomposer$runRecomposeAndApplyChanges$2.L$1;
            MonotonicFrameClock monotonicFrameClock3 = recomposer$runRecomposeAndApplyChanges$2.L$0;
            ResultKt.throwOnFailure(obj);
            scatterSetWrapper2 = set;
            arrayList5 = r10;
            arrayList4 = r11;
            arrayList6 = r12;
            mutableScatterSet6 = mutableScatterSet8;
            mutableScatterSet3 = mutableScatterSet9;
            mutableScatterSet5 = mutableScatterSet10;
            monotonicFrameClock = monotonicFrameClock3;
            final MutableScatterSet mutableScatterSet11 = mutableScatterSet;
            if (Recomposer.access$recordComposerModifications(recomposer$runRecomposeAndApplyChanges$2.this$0)) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableScatterSet mutableScatterSet12 = recomposer$runRecomposeAndApplyChanges$2.L$8;
            Set set2 = recomposer$runRecomposeAndApplyChanges$2.L$7;
            MutableScatterSet mutableScatterSet13 = recomposer$runRecomposeAndApplyChanges$2.L$6;
            MutableScatterSet mutableScatterSet14 = recomposer$runRecomposeAndApplyChanges$2.L$5;
            mutableScatterSet = recomposer$runRecomposeAndApplyChanges$2.L$4;
            ?? r102 = recomposer$runRecomposeAndApplyChanges$2.L$3;
            ?? r112 = recomposer$runRecomposeAndApplyChanges$2.L$2;
            ?? r122 = recomposer$runRecomposeAndApplyChanges$2.L$1;
            MonotonicFrameClock monotonicFrameClock4 = recomposer$runRecomposeAndApplyChanges$2.L$0;
            ResultKt.throwOnFailure(obj);
            MutableScatterSet mutableScatterSet15 = mutableScatterSet14;
            arrayList3 = r102;
            arrayList6 = r122;
            CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
            scatterSetWrapper = set2;
            mutableScatterSet4 = mutableScatterSet12;
            monotonicFrameClock = monotonicFrameClock4;
            mutableScatterSet3 = mutableScatterSet13;
            arrayList2 = r112;
            Recomposer recomposer = recomposer$runRecomposeAndApplyChanges$2.this$0;
            synchronized (recomposer.stateLock) {
                try {
                    if (recomposer.compositionValuesRemoved.isEmpty()) {
                        arrayList7 = arrayList6;
                        mutableScatterSet7 = mutableScatterSet15;
                        monotonicFrameClock2 = monotonicFrameClock;
                        emptyList = EmptyList.INSTANCE;
                    } else {
                        Collection values = recomposer.compositionValuesRemoved.values();
                        Intrinsics.checkNotNullParameter(values, "<this>");
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it = values.iterator();
                        while (it.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList8, (Iterable) it.next());
                        }
                        recomposer.compositionValuesRemoved.clear();
                        ?? arrayList9 = new ArrayList(arrayList8.size());
                        int size = arrayList8.size();
                        int i4 = 0;
                        while (i4 < size) {
                            ArrayList arrayList10 = arrayList6;
                            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) arrayList8.get(i4);
                            arrayList9.add(new Pair(movableContentStateReference, recomposer.compositionValueStatesAvailable.get(movableContentStateReference)));
                            i4++;
                            mutableScatterSet15 = mutableScatterSet15;
                            arrayList6 = arrayList10;
                            monotonicFrameClock = monotonicFrameClock;
                        }
                        arrayList7 = arrayList6;
                        mutableScatterSet7 = mutableScatterSet15;
                        monotonicFrameClock2 = monotonicFrameClock;
                        recomposer.compositionValueStatesAvailable.clear();
                        emptyList = arrayList9;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size2 = emptyList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                Pair pair = (Pair) emptyList.get(i5);
            }
            recomposer$runRecomposeAndApplyChanges$2 = this;
            coroutineSingletons = coroutineSingletons2;
            mutableScatterSet2 = mutableScatterSet7;
            arrayList = arrayList7;
            monotonicFrameClock = monotonicFrameClock2;
            i = 1;
            synchronized (recomposer$runRecomposeAndApplyChanges$2.this$0.stateLock) {
            }
            Recomposer recomposer2 = recomposer$runRecomposeAndApplyChanges$2.this$0;
            recomposer$runRecomposeAndApplyChanges$2.L$0 = monotonicFrameClock;
            recomposer$runRecomposeAndApplyChanges$2.L$1 = arrayList;
            recomposer$runRecomposeAndApplyChanges$2.L$2 = arrayList2;
            recomposer$runRecomposeAndApplyChanges$2.L$3 = arrayList3;
            recomposer$runRecomposeAndApplyChanges$2.L$4 = mutableScatterSet;
            recomposer$runRecomposeAndApplyChanges$2.L$5 = mutableScatterSet2;
            recomposer$runRecomposeAndApplyChanges$2.L$6 = mutableScatterSet3;
            recomposer$runRecomposeAndApplyChanges$2.L$7 = scatterSetWrapper;
            recomposer$runRecomposeAndApplyChanges$2.L$8 = mutableScatterSet4;
            recomposer$runRecomposeAndApplyChanges$2.label = i;
            if (recomposer2.getHasSchedulingWork()) {
                obj2 = Unit.INSTANCE;
            } else {
                CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(i, ImageLoaders.intercepted(this));
                cancellableContinuationImpl2.initCancellability();
                synchronized (recomposer2.stateLock) {
                    if (recomposer2.getHasSchedulingWork()) {
                        cancellableContinuationImpl = cancellableContinuationImpl2;
                    } else {
                        recomposer2.workContinuation = cancellableContinuationImpl2;
                        cancellableContinuationImpl = null;
                    }
                }
                if (cancellableContinuationImpl != null) {
                    cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                }
                obj2 = cancellableContinuationImpl2.getResult();
                if (obj2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    obj2 = Unit.INSTANCE;
                }
            }
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList6 = arrayList;
            arrayList4 = arrayList2;
            arrayList5 = arrayList3;
            scatterSetWrapper2 = scatterSetWrapper;
            mutableScatterSet5 = mutableScatterSet2;
            mutableScatterSet6 = mutableScatterSet4;
            final MutableScatterSet mutableScatterSet112 = mutableScatterSet;
            if (Recomposer.access$recordComposerModifications(recomposer$runRecomposeAndApplyChanges$2.this$0)) {
                MutableScatterSet mutableScatterSet16 = mutableScatterSet5;
                mutableScatterSet4 = mutableScatterSet6;
                recomposer$runRecomposeAndApplyChanges$2 = this;
                mutableScatterSet = mutableScatterSet112;
                i = i;
                scatterSetWrapper = scatterSetWrapper2;
                arrayList = arrayList6;
                arrayList2 = arrayList4;
                coroutineSingletons = coroutineSingletons;
                mutableScatterSet2 = mutableScatterSet16;
                arrayList3 = arrayList5;
                synchronized (recomposer$runRecomposeAndApplyChanges$2.this$0.stateLock) {
                }
            } else {
                final Recomposer recomposer3 = recomposer$runRecomposeAndApplyChanges$2.this$0;
                final MutableScatterSet mutableScatterSet17 = mutableScatterSet3;
                final MutableScatterSet mutableScatterSet18 = mutableScatterSet6;
                MutableScatterSet mutableScatterSet19 = mutableScatterSet6;
                final ArrayList arrayList11 = arrayList6;
                CoroutineSingletons coroutineSingletons3 = coroutineSingletons;
                MutableScatterSet mutableScatterSet20 = mutableScatterSet3;
                final ArrayList arrayList12 = arrayList4;
                final MutableScatterSet mutableScatterSet21 = mutableScatterSet5;
                final ArrayList arrayList13 = arrayList5;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList4;
                final ScatterSetWrapper scatterSetWrapper3 = scatterSetWrapper2;
                Function1 function1 = new Function1() { // from class: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r10v1 */
                    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
                    /* JADX WARN: Type inference failed for: r10v31 */
                    /* JADX WARN: Type inference failed for: r10v32 */
                    /* JADX WARN: Type inference failed for: r10v33 */
                    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
                    /* JADX WARN: Type inference failed for: r11v1 */
                    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
                    /* JADX WARN: Type inference failed for: r11v3 */
                    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
                    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Collection, java.util.List] */
                    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Collection, java.util.List] */
                    /* JADX WARN: Type inference failed for: r5v1 */
                    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
                    /* JADX WARN: Type inference failed for: r5v3 */
                    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
                    /* JADX WARN: Type inference failed for: r5v7 */
                    /* JADX WARN: Type inference failed for: r5v8 */
                    /* JADX WARN: Type inference failed for: r7v22 */
                    /* JADX WARN: Type inference failed for: r7v4 */
                    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        boolean hasBroadcastFrameClockAwaitersLocked;
                        MutableScatterSet mutableScatterSet22;
                        MutableScatterSet mutableScatterSet23;
                        boolean z;
                        long longValue = ((Number) obj3).longValue();
                        Recomposer recomposer4 = Recomposer.this;
                        synchronized (recomposer4.stateLock) {
                            hasBroadcastFrameClockAwaitersLocked = recomposer4.getHasBroadcastFrameClockAwaitersLocked();
                        }
                        boolean z2 = false;
                        if (hasBroadcastFrameClockAwaitersLocked) {
                            Recomposer recomposer5 = Recomposer.this;
                            Trace.beginSection("Recomposer:animation");
                            try {
                                recomposer5.broadcastFrameClock.sendFrame(longValue);
                                synchronized (SnapshotKt.lock) {
                                    MutableScatterSet mutableScatterSet24 = ((GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get()).modified;
                                    if (mutableScatterSet24 != null) {
                                        z = mutableScatterSet24.isNotEmpty();
                                    }
                                }
                                if (z) {
                                    SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE$1);
                                }
                            } finally {
                            }
                        }
                        Recomposer recomposer6 = Recomposer.this;
                        MutableScatterSet mutableScatterSet25 = mutableScatterSet17;
                        MutableScatterSet mutableScatterSet26 = mutableScatterSet18;
                        ?? r2 = arrayList11;
                        List list = arrayList12;
                        MutableScatterSet mutableScatterSet27 = mutableScatterSet112;
                        ?? r14 = arrayList13;
                        MutableScatterSet mutableScatterSet28 = mutableScatterSet21;
                        Set set3 = scatterSetWrapper3;
                        Trace.beginSection("Recomposer:recompose");
                        try {
                            Recomposer.access$recordComposerModifications(recomposer6);
                            synchronized (recomposer6.stateLock) {
                                try {
                                    MutableVector mutableVector = recomposer6.compositionInvalidations;
                                    int i6 = mutableVector.size;
                                    if (i6 > 0) {
                                        Object[] objArr = mutableVector.content;
                                        int i7 = 0;
                                        do {
                                            r2.add((CompositionImpl) objArr[i7]);
                                            i7++;
                                        } while (i7 < i6);
                                    }
                                    recomposer6.compositionInvalidations.clear();
                                } finally {
                                }
                            }
                            mutableScatterSet25.clear();
                            mutableScatterSet26.clear();
                            while (true) {
                                if (r2.isEmpty() && list.isEmpty()) {
                                    break;
                                }
                                boolean z3 = z2;
                                MutableScatterSet mutableScatterSet29 = mutableScatterSet25;
                                try {
                                    try {
                                        int size3 = r2.size();
                                        for (?? r7 = z3; r7 < size3; r7++) {
                                            CompositionImpl compositionImpl = (CompositionImpl) r2.get(r7);
                                            mutableScatterSet22 = mutableScatterSet29;
                                            try {
                                                CompositionImpl access$performRecompose = Recomposer.access$performRecompose(recomposer6, compositionImpl, mutableScatterSet22);
                                                if (access$performRecompose != null) {
                                                    r14.add(access$performRecompose);
                                                }
                                                mutableScatterSet26.add(compositionImpl);
                                                mutableScatterSet29 = mutableScatterSet22;
                                            } catch (Exception e) {
                                                e = e;
                                                Recomposer.processCompositionError$default(recomposer6, e, true, 2);
                                                Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$clearRecompositionState(recomposer6, r2, list, r14, mutableScatterSet27, mutableScatterSet28, mutableScatterSet22, mutableScatterSet26);
                                                r2.clear();
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        mutableScatterSet25 = mutableScatterSet29;
                                        r2.clear();
                                        if (mutableScatterSet25.isNotEmpty() || recomposer6.compositionInvalidations.isNotEmpty()) {
                                            synchronized (recomposer6.stateLock) {
                                                try {
                                                    ?? knownCompositions = recomposer6.getKnownCompositions();
                                                    int size4 = knownCompositions.size();
                                                    for (?? r103 = z3; r103 < size4; r103++) {
                                                        CompositionImpl compositionImpl2 = (CompositionImpl) knownCompositions.get(r103);
                                                        if (!mutableScatterSet26.contains(compositionImpl2) && compositionImpl2.observesAnyOf(set3)) {
                                                            r2.add(compositionImpl2);
                                                        }
                                                    }
                                                    MutableVector mutableVector2 = recomposer6.compositionInvalidations;
                                                    int i8 = mutableVector2.size;
                                                    ?? r113 = z3;
                                                    for (?? r104 = r10; r104 < i8; r104++) {
                                                        CompositionImpl compositionImpl3 = (CompositionImpl) mutableVector2.content[r104];
                                                        if (!mutableScatterSet26.contains(compositionImpl3) && !r2.contains(compositionImpl3)) {
                                                            r2.add(compositionImpl3);
                                                            r113++;
                                                        } else if (r113 > 0) {
                                                            Object[] objArr2 = mutableVector2.content;
                                                            objArr2[r104 - r113] = objArr2[r104];
                                                        }
                                                    }
                                                    int i9 = i8 - r113;
                                                    ArraysKt.fill(mutableVector2.content, i9, i8);
                                                    mutableVector2.size = i9;
                                                } finally {
                                                }
                                            }
                                        }
                                        if (r2.isEmpty()) {
                                            try {
                                                Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$fillToInsert(list, recomposer6);
                                                while (!list.isEmpty()) {
                                                    List performInsertValues = recomposer6.performInsertValues(list, mutableScatterSet25);
                                                    mutableScatterSet27.getClass();
                                                    for (Object obj4 : performInsertValues) {
                                                        mutableScatterSet27.elements[mutableScatterSet27.findAbsoluteInsertIndex(obj4)] = obj4;
                                                    }
                                                    Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$fillToInsert(list, recomposer6);
                                                }
                                            } catch (Exception e2) {
                                                Recomposer.processCompositionError$default(recomposer6, e2, true, 2);
                                                Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$clearRecompositionState(recomposer6, r2, list, r14, mutableScatterSet27, mutableScatterSet28, mutableScatterSet25, mutableScatterSet26);
                                            }
                                        }
                                        z2 = false;
                                    } catch (Exception e3) {
                                        e = e3;
                                        mutableScatterSet22 = mutableScatterSet29;
                                    }
                                } finally {
                                    r2.clear();
                                }
                            }
                            if (!r14.isEmpty()) {
                                try {
                                    try {
                                        int size5 = r14.size();
                                        for (?? r5 = z2; r5 < size5; r5++) {
                                            mutableScatterSet28.add((CompositionImpl) r14.get(r5));
                                        }
                                        int size6 = r14.size();
                                        for (?? r52 = z2; r52 < size6; r52++) {
                                            ((CompositionImpl) r14.get(r52)).applyChanges();
                                        }
                                        r14.clear();
                                    } catch (Exception e4) {
                                        Recomposer.processCompositionError$default(recomposer6, e4, z2, 6);
                                        Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$clearRecompositionState(recomposer6, r2, list, r14, mutableScatterSet27, mutableScatterSet28, mutableScatterSet25, mutableScatterSet26);
                                        r14.clear();
                                    }
                                } finally {
                                    r14.clear();
                                }
                            }
                            if (mutableScatterSet27.isNotEmpty()) {
                                try {
                                    try {
                                        mutableScatterSet28.plusAssign(mutableScatterSet27);
                                        Object[] objArr3 = mutableScatterSet27.elements;
                                        long[] jArr = mutableScatterSet27.metadata;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i10 = 0;
                                            while (true) {
                                                long j = jArr[i10];
                                                mutableScatterSet23 = mutableScatterSet25;
                                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                                    long j2 = j;
                                                    for (int i12 = 0; i12 < i11; i12++) {
                                                        if ((j2 & 255) < 128) {
                                                            try {
                                                                ((CompositionImpl) objArr3[(i10 << 3) + i12]).applyLateChanges();
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                Recomposer.processCompositionError$default(recomposer6, e, false, 6);
                                                                Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$clearRecompositionState(recomposer6, r2, list, r14, mutableScatterSet27, mutableScatterSet28, mutableScatterSet23, mutableScatterSet26);
                                                                mutableScatterSet27.clear();
                                                                return Unit.INSTANCE;
                                                            }
                                                        }
                                                        j2 >>= 8;
                                                    }
                                                    if (i11 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i10 == length) {
                                                    break;
                                                }
                                                i10++;
                                                mutableScatterSet25 = mutableScatterSet23;
                                            }
                                        } else {
                                            mutableScatterSet23 = mutableScatterSet25;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        mutableScatterSet23 = mutableScatterSet25;
                                    }
                                } finally {
                                    mutableScatterSet27.clear();
                                }
                            } else {
                                mutableScatterSet23 = mutableScatterSet25;
                            }
                            if (mutableScatterSet28.isNotEmpty()) {
                                try {
                                    try {
                                        Object[] objArr4 = mutableScatterSet28.elements;
                                        long[] jArr2 = mutableScatterSet28.metadata;
                                        int length2 = jArr2.length - 2;
                                        if (length2 >= 0) {
                                            int i13 = 0;
                                            while (true) {
                                                long j3 = jArr2[i13];
                                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                    long j4 = j3;
                                                    for (int i15 = 0; i15 < i14; i15++) {
                                                        if ((j4 & 255) < 128) {
                                                            ((CompositionImpl) objArr4[(i13 << 3) + i15]).changesApplied();
                                                        }
                                                        j4 >>= 8;
                                                    }
                                                    if (i14 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i13 == length2) {
                                                    break;
                                                }
                                                i13++;
                                            }
                                        }
                                    } catch (Exception e7) {
                                        Recomposer.processCompositionError$default(recomposer6, e7, false, 6);
                                        Recomposer$runRecomposeAndApplyChanges$2.access$invokeSuspend$clearRecompositionState(recomposer6, r2, list, r14, mutableScatterSet27, mutableScatterSet28, mutableScatterSet23, mutableScatterSet26);
                                        mutableScatterSet28.clear();
                                    }
                                } finally {
                                    mutableScatterSet28.clear();
                                }
                            }
                            synchronized (recomposer6.stateLock) {
                                recomposer6.deriveStateLocked();
                            }
                            SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime_release();
                            mutableScatterSet26.clear();
                            mutableScatterSet23.clear();
                            recomposer6.compositionsRemoved = null;
                            return Unit.INSTANCE;
                        } finally {
                        }
                    }
                };
                recomposer$runRecomposeAndApplyChanges$2.L$0 = monotonicFrameClock;
                recomposer$runRecomposeAndApplyChanges$2.L$1 = arrayList6;
                recomposer$runRecomposeAndApplyChanges$2.L$2 = arrayList15;
                recomposer$runRecomposeAndApplyChanges$2.L$3 = arrayList14;
                recomposer$runRecomposeAndApplyChanges$2.L$4 = mutableScatterSet112;
                recomposer$runRecomposeAndApplyChanges$2.L$5 = mutableScatterSet21;
                recomposer$runRecomposeAndApplyChanges$2.L$6 = mutableScatterSet20;
                recomposer$runRecomposeAndApplyChanges$2.L$7 = scatterSetWrapper2;
                mutableScatterSet4 = mutableScatterSet19;
                recomposer$runRecomposeAndApplyChanges$2.L$8 = mutableScatterSet4;
                recomposer$runRecomposeAndApplyChanges$2.label = 2;
                coroutineSingletons2 = coroutineSingletons3;
                if (monotonicFrameClock.withFrameNanos(function1, recomposer$runRecomposeAndApplyChanges$2) == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
                mutableScatterSet = mutableScatterSet112;
                mutableScatterSet3 = mutableScatterSet20;
                mutableScatterSet15 = mutableScatterSet21;
                scatterSetWrapper = scatterSetWrapper2;
                arrayList2 = arrayList15;
                arrayList3 = arrayList14;
                Recomposer recomposer4 = recomposer$runRecomposeAndApplyChanges$2.this$0;
                synchronized (recomposer4.stateLock) {
                }
            }
        }
    }
}
