package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import coil.ImageLoader$Builder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DerivedSnapshotState extends StateObjectImpl implements State {
    public final Function0 calculation;
    public ResultRecord first = new ResultRecord();
    public final SnapshotMutationPolicy policy;

    public final class ResultRecord extends StateRecord {
        public static final Object Unset = new Object();
        public MutableObjectIntMap dependencies;
        public Object result;
        public int resultHash;
        public int validSnapshotId;
        public int validSnapshotWriteCount;

        public ResultRecord() {
            MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
            Intrinsics.checkNotNull(mutableObjectIntMap, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.dependencies = mutableObjectIntMap;
            this.result = Unset;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void assign(StateRecord stateRecord) {
            Intrinsics.checkNotNull(stateRecord, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            ResultRecord resultRecord = (ResultRecord) stateRecord;
            this.dependencies = resultRecord.dependencies;
            this.result = resultRecord.result;
            this.resultHash = resultRecord.resultHash;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord create() {
            return new ResultRecord();
        }

        public final boolean isValid(DerivedSnapshotState derivedSnapshotState, Snapshot snapshot) {
            boolean z;
            boolean z2;
            Object obj = SnapshotKt.lock;
            synchronized (obj) {
                z = true;
                if (this.validSnapshotId == snapshot.getId()) {
                    if (this.validSnapshotWriteCount == snapshot.getWriteCount$runtime_release()) {
                        z2 = false;
                    }
                }
                z2 = true;
            }
            if (this.result == Unset || (z2 && this.resultHash != readableHash(derivedSnapshotState, snapshot))) {
                z = false;
            }
            if (z && z2) {
                synchronized (obj) {
                    this.validSnapshotId = snapshot.getId();
                    this.validSnapshotWriteCount = snapshot.getWriteCount$runtime_release();
                }
            }
            return z;
        }

        public final int readableHash(DerivedSnapshotState derivedSnapshotState, Snapshot snapshot) {
            MutableObjectIntMap mutableObjectIntMap;
            int i;
            int i2;
            StateRecord current;
            synchronized (SnapshotKt.lock) {
                mutableObjectIntMap = this.dependencies;
            }
            char c = 7;
            if (mutableObjectIntMap._size == 0) {
                return 7;
            }
            MutableVector derivedStateObservers = AnchoredGroupPath.derivedStateObservers();
            int i3 = derivedStateObservers.size;
            int i4 = 1;
            int i5 = 0;
            if (i3 > 0) {
                Object[] objArr = derivedStateObservers.content;
                int i6 = 0;
                do {
                    ((ComposerImpl$derivedStateObserver$1) objArr[i6]).start();
                    i6++;
                } while (i6 < i3);
            }
            try {
                Object[] objArr2 = mutableObjectIntMap.keys;
                int[] iArr = mutableObjectIntMap.values;
                long[] jArr = mutableObjectIntMap.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i7 = 7;
                    int i8 = 0;
                    while (true) {
                        long j = jArr[i8];
                        if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8;
                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                            int i11 = 0;
                            while (i11 < i10) {
                                if ((j & 255) < 128) {
                                    int i12 = (i8 << 3) + i11;
                                    StateObject stateObject = (StateObject) objArr2[i12];
                                    if (iArr[i12] == i4) {
                                        if (stateObject instanceof DerivedSnapshotState) {
                                            DerivedSnapshotState derivedSnapshotState2 = (DerivedSnapshotState) stateObject;
                                            current = derivedSnapshotState2.currentRecord((ResultRecord) SnapshotKt.current(derivedSnapshotState2.first, snapshot), snapshot, false, derivedSnapshotState2.calculation);
                                        } else {
                                            current = SnapshotKt.current(stateObject.getFirstStateRecord(), snapshot);
                                        }
                                        i7 = (((i7 * 31) + System.identityHashCode(current)) * 31) + current.snapshotId;
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = i9;
                                }
                                j >>= i2;
                                i11++;
                                i9 = i2;
                                i4 = 1;
                            }
                            if (i10 != i9) {
                                break;
                            }
                        }
                        if (i8 == length) {
                            break;
                        }
                        i8++;
                        c = 7;
                        i4 = 1;
                    }
                    i = i7;
                } else {
                    i = 7;
                }
                int i13 = derivedStateObservers.size;
                if (i13 <= 0) {
                    return i;
                }
                Object[] objArr3 = derivedStateObservers.content;
                do {
                    ((ComposerImpl$derivedStateObserver$1) objArr3[i5]).done();
                    i5++;
                } while (i5 < i13);
                return i;
            } catch (Throwable th) {
                int i14 = derivedStateObservers.size;
                if (i14 > 0) {
                    Object[] objArr4 = derivedStateObservers.content;
                    do {
                        ((ComposerImpl$derivedStateObserver$1) objArr4[i5]).done();
                        i5++;
                    } while (i5 < i14);
                }
                throw th;
            }
        }
    }

    public DerivedSnapshotState(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        this.calculation = function0;
        this.policy = snapshotMutationPolicy;
    }

    /* JADX WARN: Finally extract failed */
    public final ResultRecord currentRecord(ResultRecord resultRecord, Snapshot snapshot, boolean z, Function0 function0) {
        int i;
        SnapshotMutationPolicy snapshotMutationPolicy;
        int i2;
        ResultRecord resultRecord2 = resultRecord;
        int i3 = 0;
        if (resultRecord2.isValid(this, snapshot)) {
            if (z) {
                MutableVector derivedStateObservers = AnchoredGroupPath.derivedStateObservers();
                int i4 = derivedStateObservers.size;
                if (i4 > 0) {
                    Object[] objArr = derivedStateObservers.content;
                    int i5 = 0;
                    do {
                        ((ComposerImpl$derivedStateObserver$1) objArr[i5]).start();
                        i5++;
                    } while (i5 < i4);
                }
                try {
                    MutableObjectIntMap mutableObjectIntMap = resultRecord2.dependencies;
                    ImageLoader$Builder imageLoader$Builder = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                    IntRef intRef = (IntRef) imageLoader$Builder.get();
                    if (intRef == null) {
                        intRef = new IntRef(0);
                        imageLoader$Builder.set(intRef);
                    }
                    int i6 = intRef.element;
                    Object[] objArr2 = mutableObjectIntMap.keys;
                    int[] iArr = mutableObjectIntMap.values;
                    long[] jArr = mutableObjectIntMap.metadata;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j = jArr[i7];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8;
                                int i9 = 8 - ((~(i7 - length)) >>> 31);
                                while (i3 < i9) {
                                    if ((j & 255) < 128) {
                                        int i10 = (i7 << 3) + i3;
                                        StateObject stateObject = (StateObject) objArr2[i10];
                                        intRef.element = i6 + iArr[i10];
                                        Function1 readObserver = snapshot.getReadObserver();
                                        if (readObserver != null) {
                                            readObserver.invoke(stateObject);
                                        }
                                        i2 = 8;
                                    } else {
                                        i2 = i8;
                                    }
                                    j >>= i2;
                                    i3++;
                                    i8 = i2;
                                }
                                if (i9 != i8) {
                                    break;
                                }
                            }
                            if (i7 == length) {
                                break;
                            }
                            i7++;
                            i3 = 0;
                        }
                    }
                    intRef.element = i6;
                    int i11 = derivedStateObservers.size;
                    if (i11 > 0) {
                        Object[] objArr3 = derivedStateObservers.content;
                        int i12 = 0;
                        do {
                            ((ComposerImpl$derivedStateObserver$1) objArr3[i12]).done();
                            i12++;
                        } while (i12 < i11);
                    }
                } catch (Throwable th) {
                    int i13 = derivedStateObservers.size;
                    if (i13 > 0) {
                        Object[] objArr4 = derivedStateObservers.content;
                        int i14 = 0;
                        do {
                            ((ComposerImpl$derivedStateObserver$1) objArr4[i14]).done();
                            i14++;
                        } while (i14 < i13);
                    }
                    throw th;
                }
            }
            return resultRecord2;
        }
        MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap();
        ImageLoader$Builder imageLoader$Builder2 = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
        IntRef intRef2 = (IntRef) imageLoader$Builder2.get();
        if (intRef2 == null) {
            i = 0;
            intRef2 = new IntRef(0);
            imageLoader$Builder2.set(intRef2);
        } else {
            i = 0;
        }
        int i15 = intRef2.element;
        MutableVector derivedStateObservers2 = AnchoredGroupPath.derivedStateObservers();
        int i16 = derivedStateObservers2.size;
        if (i16 > 0) {
            Object[] objArr5 = derivedStateObservers2.content;
            int i17 = i;
            do {
                ((ComposerImpl$derivedStateObserver$1) objArr5[i17]).start();
                i17++;
            } while (i17 < i16);
        }
        try {
            intRef2.element = i15 + 1;
            Object observe = SnapshotIdSetKt.observe(function0, new AlertDialogKt$AlertDialogFlowRow$1$1.AnonymousClass2(this, intRef2, mutableObjectIntMap2, i15));
            intRef2.element = i15;
            int i18 = derivedStateObservers2.size;
            if (i18 > 0) {
                Object[] objArr6 = derivedStateObservers2.content;
                do {
                    ((ComposerImpl$derivedStateObserver$1) objArr6[i]).done();
                    i++;
                } while (i < i18);
            }
            Object obj = SnapshotKt.lock;
            synchronized (obj) {
                try {
                    Snapshot currentSnapshot = SnapshotKt.currentSnapshot();
                    Object obj2 = resultRecord2.result;
                    if (obj2 == ResultRecord.Unset || (snapshotMutationPolicy = this.policy) == null || !snapshotMutationPolicy.equivalent(observe, obj2)) {
                        ResultRecord resultRecord3 = this.first;
                        synchronized (obj) {
                            StateRecord newOverwritableRecordLocked = SnapshotKt.newOverwritableRecordLocked(resultRecord3, this);
                            newOverwritableRecordLocked.assign(resultRecord3);
                            newOverwritableRecordLocked.snapshotId = currentSnapshot.getId();
                            resultRecord2 = (ResultRecord) newOverwritableRecordLocked;
                            resultRecord2.dependencies = mutableObjectIntMap2;
                            resultRecord2.resultHash = resultRecord2.readableHash(this, currentSnapshot);
                            resultRecord2.result = observe;
                        }
                        return resultRecord2;
                    }
                    resultRecord2.dependencies = mutableObjectIntMap2;
                    resultRecord2.resultHash = resultRecord2.readableHash(this, currentSnapshot);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            IntRef intRef3 = (IntRef) SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.get();
            if (intRef3 != null && intRef3.element == 0) {
                SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime_release();
                synchronized (obj) {
                    Snapshot currentSnapshot2 = SnapshotKt.currentSnapshot();
                    resultRecord2.validSnapshotId = currentSnapshot2.getId();
                    resultRecord2.validSnapshotWriteCount = currentSnapshot2.getWriteCount$runtime_release();
                }
            }
            return resultRecord2;
        } catch (Throwable th3) {
            int i19 = derivedStateObservers2.size;
            if (i19 > 0) {
                Object[] objArr7 = derivedStateObservers2.content;
                do {
                    ((ComposerImpl$derivedStateObserver$1) objArr7[i]).done();
                    i++;
                } while (i < i19);
            }
            throw th3;
        }
    }

    public final ResultRecord getCurrentRecord() {
        Snapshot currentSnapshot = SnapshotKt.currentSnapshot();
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, currentSnapshot), currentSnapshot, false, this.calculation);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        Function1 readObserver = SnapshotKt.currentSnapshot().getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(this);
        }
        Snapshot currentSnapshot = SnapshotKt.currentSnapshot();
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, currentSnapshot), currentSnapshot, true, this.calculation).result;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        Intrinsics.checkNotNull(stateRecord, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.first = (ResultRecord) stateRecord;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.current(this.first);
        sb.append(resultRecord.isValid(this, SnapshotKt.currentSnapshot()) ? String.valueOf(resultRecord.result) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
