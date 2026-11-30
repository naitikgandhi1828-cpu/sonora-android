package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ParcelableSnapshotMutableLongState extends StateObjectImpl implements Parcelable, SnapshotMutableState, MutableState, State {
    public static final Parcelable.Creator<ParcelableSnapshotMutableLongState> CREATOR = new ParcelableSnapshotMutableIntState$Companion$CREATOR$1(3);
    public SnapshotMutableLongStateImpl$LongStateStateRecord next;

    public ParcelableSnapshotMutableLongState(long j) {
        SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord = new SnapshotMutableLongStateImpl$LongStateStateRecord(j);
        if (SnapshotKt.threadSnapshot.get() != null) {
            SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord2 = new SnapshotMutableLongStateImpl$LongStateStateRecord(j);
            snapshotMutableLongStateImpl$LongStateStateRecord2.snapshotId = 1;
            snapshotMutableLongStateImpl$LongStateStateRecord.next = snapshotMutableLongStateImpl$LongStateStateRecord2;
        }
        this.next = snapshotMutableLongStateImpl$LongStateStateRecord;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.next;
    }

    public final long getLongValue() {
        return ((SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.readable(this.next, this)).value;
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public final SnapshotMutationPolicy getPolicy() {
        return NeverEqualPolicy.INSTANCE$3;
    }

    @Override // androidx.compose.runtime.State
    public Object getValue() {
        return Long.valueOf(getLongValue());
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord mergeRecords(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        if (((SnapshotMutableLongStateImpl$LongStateStateRecord) stateRecord2).value == ((SnapshotMutableLongStateImpl$LongStateStateRecord) stateRecord3).value) {
            return stateRecord2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        Intrinsics.checkNotNull(stateRecord, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.next = (SnapshotMutableLongStateImpl$LongStateStateRecord) stateRecord;
    }

    public final void setLongValue(long j) {
        Snapshot currentSnapshot;
        SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord = (SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.current(this.next);
        if (snapshotMutableLongStateImpl$LongStateStateRecord.value != j) {
            SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord2 = this.next;
            synchronized (SnapshotKt.lock) {
                currentSnapshot = SnapshotKt.currentSnapshot();
                ((SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.overwritableRecord(snapshotMutableLongStateImpl$LongStateStateRecord2, this, currentSnapshot, snapshotMutableLongStateImpl$LongStateStateRecord)).value = j;
            }
            SnapshotKt.notifyWrite(currentSnapshot, this);
        }
    }

    @Override // androidx.compose.runtime.MutableState
    public void setValue(Object obj) {
        setLongValue(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.current(this.next)).value + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(getLongValue());
    }
}
