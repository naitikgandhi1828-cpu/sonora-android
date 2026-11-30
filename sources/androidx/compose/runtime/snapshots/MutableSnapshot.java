package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class MutableSnapshot extends Snapshot {
    public static final int[] EmptyIntArray = new int[0];
    public boolean applied;
    public ArrayList merged;
    public MutableScatterSet modified;
    public SnapshotIdSet previousIds;
    public int[] previousPinnedSnapshots;
    public final Function1 readObserver;
    public int snapshots;
    public int writeCount;
    public final Function1 writeObserver;

    public MutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function12) {
        super(i, snapshotIdSet);
        this.readObserver = function1;
        this.writeObserver = function12;
        this.previousIds = SnapshotIdSet.EMPTY;
        this.previousPinnedSnapshots = EmptyIntArray;
        this.snapshots = 1;
    }

    public final void advance$runtime_release() {
        recordPrevious$runtime_release(getId());
        if (this.applied || this.disposed) {
            return;
        }
        int id = getId();
        synchronized (SnapshotKt.lock) {
            int i = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = i + 1;
            setId$runtime_release(i);
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getId());
        }
        setInvalid$runtime_release(SnapshotKt.addRange(getInvalid$runtime_release(), id + 1, getId()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf A[LOOP:1: B:31:0x00bd->B:32:0x00bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SnapshotIdSetKt apply() {
        HashMap hashMap;
        MutableScatterSet mutableScatterSet;
        EmptyList emptyList;
        int size;
        int i;
        MutableScatterSet modified$runtime_release = getModified$runtime_release();
        if (modified$runtime_release != null) {
            AtomicReference atomicReference = SnapshotKt.currentGlobalSnapshot;
            hashMap = SnapshotKt.access$optimisticMerges((MutableSnapshot) atomicReference.get(), this, SnapshotKt.openSnapshots.clear(((GlobalSnapshot) atomicReference.get()).id));
        } else {
            hashMap = null;
        }
        EmptyList emptyList2 = EmptyList.INSTANCE;
        synchronized (SnapshotKt.lock) {
            try {
                SnapshotKt.access$validateOpen(this);
                if (modified$runtime_release != null && modified$runtime_release._size != 0) {
                    GlobalSnapshot globalSnapshot = (GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get();
                    SnapshotIdSetKt innerApplyLocked$runtime_release = innerApplyLocked$runtime_release(SnapshotKt.nextSnapshotId, hashMap, SnapshotKt.openSnapshots.clear(globalSnapshot.id));
                    if (!innerApplyLocked$runtime_release.equals(SnapshotApplyResult$Success.INSTANCE)) {
                        return innerApplyLocked$runtime_release;
                    }
                    closeLocked$runtime_release();
                    SnapshotKt.takeNewGlobalSnapshot(globalSnapshot, SnapshotKt$emptyLambda$1.INSTANCE);
                    mutableScatterSet = globalSnapshot.modified;
                    setModified(null);
                    globalSnapshot.modified = null;
                    emptyList = SnapshotKt.applyObservers;
                    this.applied = true;
                    if (mutableScatterSet != null) {
                        ScatterSetWrapper scatterSetWrapper = new ScatterSetWrapper(mutableScatterSet);
                        if (!mutableScatterSet.isEmpty()) {
                            int size2 = emptyList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((Function2) emptyList.get(i2)).invoke(scatterSetWrapper, this);
                            }
                        }
                    }
                    if (modified$runtime_release != null && modified$runtime_release.isNotEmpty()) {
                        ScatterSetWrapper scatterSetWrapper2 = new ScatterSetWrapper(modified$runtime_release);
                        size = emptyList.size();
                        for (i = 0; i < size; i++) {
                            ((Function2) emptyList.get(i)).invoke(scatterSetWrapper2, this);
                        }
                    }
                    synchronized (SnapshotKt.lock) {
                        try {
                            releasePinnedSnapshotsForCloseLocked$runtime_release();
                            SnapshotKt.checkAndOverwriteUnusedRecordsLocked();
                            if (mutableScatterSet != null) {
                                Object[] objArr = mutableScatterSet.elements;
                                long[] jArr = mutableScatterSet.metadata;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        long j = jArr[i3];
                                        long[] jArr2 = jArr;
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                                            for (int i5 = 0; i5 < i4; i5++) {
                                                if ((j & 255) < 128) {
                                                    SnapshotKt.processForUnusedRecordsLocked((StateObject) objArr[(i3 << 3) + i5]);
                                                }
                                                j >>= 8;
                                            }
                                            if (i4 != 8) {
                                                break;
                                            }
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i3++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                            if (modified$runtime_release != null) {
                                Object[] objArr2 = modified$runtime_release.elements;
                                long[] jArr3 = modified$runtime_release.metadata;
                                int length2 = jArr3.length - 2;
                                if (length2 >= 0) {
                                    int i6 = 0;
                                    while (true) {
                                        long j2 = jArr3[i6];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                            for (int i8 = 0; i8 < i7; i8++) {
                                                if ((j2 & 255) < 128) {
                                                    SnapshotKt.processForUnusedRecordsLocked((StateObject) objArr2[(i6 << 3) + i8]);
                                                }
                                                j2 >>= 8;
                                            }
                                            if (i7 != 8) {
                                                break;
                                            }
                                        }
                                        if (i6 == length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                            ArrayList arrayList = this.merged;
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i9 = 0; i9 < size3; i9++) {
                                    SnapshotKt.processForUnusedRecordsLocked((StateObject) arrayList.get(i9));
                                }
                            }
                            this.merged = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return SnapshotApplyResult$Success.INSTANCE;
                }
                closeLocked$runtime_release();
                GlobalSnapshot globalSnapshot2 = (GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get();
                SnapshotKt.takeNewGlobalSnapshot(globalSnapshot2, SnapshotKt$emptyLambda$1.INSTANCE);
                mutableScatterSet = globalSnapshot2.modified;
                if (mutableScatterSet == null || !mutableScatterSet.isNotEmpty()) {
                    mutableScatterSet = null;
                    emptyList = emptyList2;
                } else {
                    emptyList = SnapshotKt.applyObservers;
                }
                this.applied = true;
                if (mutableScatterSet != null) {
                }
                if (modified$runtime_release != null) {
                    ScatterSetWrapper scatterSetWrapper22 = new ScatterSetWrapper(modified$runtime_release);
                    size = emptyList.size();
                    while (i < size) {
                    }
                }
                synchronized (SnapshotKt.lock) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void closeLocked$runtime_release() {
        SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.clear(getId()).andNot(this.previousIds);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        synchronized (SnapshotKt.lock) {
            int i = this.pinningTrackingHandle;
            if (i >= 0) {
                SnapshotKt.releasePinningLocked(i);
                this.pinningTrackingHandle = -1;
            }
        }
        nestedDeactivated$runtime_release();
    }

    public MutableScatterSet getModified$runtime_release() {
        return this.modified;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: getReadObserver$runtime_release, reason: merged with bridge method [inline-methods] */
    public Function1 getReadObserver() {
        return this.readObserver;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean getReadOnly() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public int getWriteCount$runtime_release() {
        return this.writeCount;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Function1 getWriteObserver$runtime_release() {
        return this.writeObserver;
    }

    public final SnapshotIdSetKt innerApplyLocked$runtime_release(int i, HashMap hashMap, SnapshotIdSet snapshotIdSet) {
        MutableScatterSet mutableScatterSet;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        SnapshotIdSet snapshotIdSet2;
        Object[] objArr;
        long[] jArr;
        SnapshotIdSet snapshotIdSet3;
        MutableScatterSet mutableScatterSet2;
        Object[] objArr2;
        long[] jArr2;
        int i2;
        StateRecord readable;
        StateRecord mergeRecords;
        SnapshotIdSet or = getInvalid$runtime_release().set(getId()).or(this.previousIds);
        MutableScatterSet modified$runtime_release = getModified$runtime_release();
        Intrinsics.checkNotNull(modified$runtime_release);
        Object[] objArr3 = modified$runtime_release.elements;
        long[] jArr3 = modified$runtime_release.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i3 = 0;
            arrayList4 = null;
            arrayList3 = null;
            while (true) {
                long j = jArr3[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j & 255) < 128) {
                            StateObject stateObject = (StateObject) objArr3[(i3 << 3) + i6];
                            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
                            mutableScatterSet2 = modified$runtime_release;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            StateRecord readable2 = SnapshotKt.readable(firstStateRecord, i, snapshotIdSet);
                            if (readable2 == null || (readable = SnapshotKt.readable(firstStateRecord, getId(), or)) == null) {
                                snapshotIdSet3 = or;
                            } else {
                                snapshotIdSet3 = or;
                                if (readable.snapshotId != 1 && !readable2.equals(readable)) {
                                    StateRecord readable3 = SnapshotKt.readable(firstStateRecord, getId(), getInvalid$runtime_release());
                                    if (readable3 == null) {
                                        SnapshotKt.readError();
                                        throw null;
                                    }
                                    if (hashMap == null || (mergeRecords = (StateRecord) hashMap.get(readable2)) == null) {
                                        mergeRecords = stateObject.mergeRecords(readable, readable2, readable3);
                                    }
                                    if (mergeRecords == null) {
                                        return new SnapshotApplyResult$Failure(this);
                                    }
                                    if (!mergeRecords.equals(readable3)) {
                                        if (mergeRecords.equals(readable2)) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(new Pair(stateObject, readable2.create()));
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(stateObject);
                                        } else {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(!mergeRecords.equals(readable) ? new Pair(stateObject, mergeRecords) : new Pair(stateObject, readable.create()));
                                        }
                                    }
                                }
                            }
                            i2 = 8;
                        } else {
                            snapshotIdSet3 = or;
                            mutableScatterSet2 = modified$runtime_release;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i2 = i4;
                        }
                        j >>= i2;
                        i6++;
                        i4 = i2;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        modified$runtime_release = mutableScatterSet2;
                        or = snapshotIdSet3;
                    }
                    snapshotIdSet2 = or;
                    mutableScatterSet = modified$runtime_release;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i5 != i4) {
                        break;
                    }
                } else {
                    snapshotIdSet2 = or;
                    mutableScatterSet = modified$runtime_release;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i3 == length) {
                    arrayList2 = arrayList4;
                    arrayList = arrayList3;
                    break;
                }
                i3++;
                objArr3 = objArr;
                jArr3 = jArr;
                modified$runtime_release = mutableScatterSet;
                or = snapshotIdSet2;
            }
        } else {
            mutableScatterSet = modified$runtime_release;
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        arrayList4 = arrayList2;
        if (arrayList4 != null) {
            advance$runtime_release();
            int size = arrayList4.size();
            for (int i7 = 0; i7 < size; i7++) {
                Pair pair = (Pair) arrayList4.get(i7);
                StateObject stateObject2 = (StateObject) pair.first;
                StateRecord stateRecord = (StateRecord) pair.second;
                stateRecord.snapshotId = getId();
                synchronized (SnapshotKt.lock) {
                    stateRecord.next = stateObject2.getFirstStateRecord();
                    stateObject2.prependStateRecord(stateRecord);
                }
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i8 = 0; i8 < size2; i8++) {
                mutableScatterSet.remove((StateObject) arrayList3.get(i8));
            }
            ArrayList arrayList5 = this.merged;
            if (arrayList5 != null) {
                arrayList3 = CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList3);
            }
            this.merged = arrayList3;
        }
        return SnapshotApplyResult$Success.INSTANCE;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void nestedActivated$runtime_release() {
        this.snapshots++;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void nestedDeactivated$runtime_release() {
        int i = this.snapshots;
        if (!(i > 0)) {
            AnchoredGroupPath.throwIllegalArgumentException("no pending nested snapshots");
            throw null;
        }
        int i2 = i - 1;
        this.snapshots = i2;
        if (i2 != 0 || this.applied) {
            return;
        }
        MutableScatterSet modified$runtime_release = getModified$runtime_release();
        if (modified$runtime_release != null) {
            if (this.applied) {
                AnchoredGroupPath.throwIllegalStateException("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            setModified(null);
            int id = getId();
            Object[] objArr = modified$runtime_release.elements;
            long[] jArr = modified$runtime_release.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                for (StateRecord firstStateRecord = ((StateObject) objArr[(i3 << 3) + i5]).getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.next) {
                                    int i6 = firstStateRecord.snapshotId;
                                    if (i6 == id || CollectionsKt.contains(this.previousIds, Integer.valueOf(i6))) {
                                        firstStateRecord.snapshotId = 0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        }
                    }
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        closeAndReleasePinning$runtime_release();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime_release() {
        if (this.applied || this.disposed) {
            return;
        }
        advance$runtime_release();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void recordModified$runtime_release(StateObject stateObject) {
        MutableScatterSet modified$runtime_release = getModified$runtime_release();
        if (modified$runtime_release == null) {
            int i = ScatterSetKt.$r8$clinit;
            modified$runtime_release = new MutableScatterSet();
            setModified(modified$runtime_release);
        }
        modified$runtime_release.add(stateObject);
    }

    public final void recordPrevious$runtime_release(int i) {
        synchronized (SnapshotKt.lock) {
            this.previousIds = this.previousIds.set(i);
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void releasePinnedSnapshotsForCloseLocked$runtime_release() {
        int length = this.previousPinnedSnapshots.length;
        for (int i = 0; i < length; i++) {
            SnapshotKt.releasePinningLocked(this.previousPinnedSnapshots[i]);
        }
        int i2 = this.pinningTrackingHandle;
        if (i2 >= 0) {
            SnapshotKt.releasePinningLocked(i2);
            this.pinningTrackingHandle = -1;
        }
    }

    public void setModified(MutableScatterSet mutableScatterSet) {
        this.modified = mutableScatterSet;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void setWriteCount$runtime_release(int i) {
        this.writeCount = i;
    }

    public MutableSnapshot takeNestedMutableSnapshot(Function1 function1, Function1 function12) {
        NestedMutableSnapshot nestedMutableSnapshot;
        if (this.disposed) {
            AnchoredGroupPath.throwIllegalArgumentException("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.applied && this.pinningTrackingHandle < 0) {
            AnchoredGroupPath.throwIllegalStateException("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        recordPrevious$runtime_release(getId());
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            int i = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = i + 1;
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(i);
            SnapshotIdSet invalid$runtime_release = getInvalid$runtime_release();
            setInvalid$runtime_release(invalid$runtime_release.set(i));
            nestedMutableSnapshot = new NestedMutableSnapshot(i, SnapshotKt.addRange(invalid$runtime_release, getId() + 1, i), SnapshotKt.mergedReadObserver(function1, getReadObserver(), true), SnapshotKt.access$mergedWriteObserver(function12, getWriteObserver$runtime_release()), this);
        }
        if (!this.applied && !this.disposed) {
            int id = getId();
            synchronized (obj) {
                int i2 = SnapshotKt.nextSnapshotId;
                SnapshotKt.nextSnapshotId = i2 + 1;
                setId$runtime_release(i2);
                SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getId());
            }
            setInvalid$runtime_release(SnapshotKt.addRange(getInvalid$runtime_release(), id + 1, getId()));
        }
        return nestedMutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Snapshot takeNestedSnapshot(Function1 function1) {
        NestedReadonlySnapshot nestedReadonlySnapshot;
        if (this.disposed) {
            AnchoredGroupPath.throwIllegalArgumentException("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.applied && this.pinningTrackingHandle < 0) {
            AnchoredGroupPath.throwIllegalStateException("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int id = getId();
        recordPrevious$runtime_release(getId());
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            int i = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = i + 1;
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(i);
            nestedReadonlySnapshot = new NestedReadonlySnapshot(i, SnapshotKt.addRange(getInvalid$runtime_release(), id + 1, i), SnapshotKt.mergedReadObserver(function1, getReadObserver(), true), this);
        }
        if (!this.applied && !this.disposed) {
            int id2 = getId();
            synchronized (obj) {
                int i2 = SnapshotKt.nextSnapshotId;
                SnapshotKt.nextSnapshotId = i2 + 1;
                setId$runtime_release(i2);
                SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getId());
            }
            setInvalid$runtime_release(SnapshotKt.addRange(getInvalid$runtime_release(), id2 + 1, getId()));
        }
        return nestedReadonlySnapshot;
    }
}
