package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.StateRecord;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SnapshotMutableDoubleStateImpl$DoubleStateStateRecord extends StateRecord {
    public double value;

    public SnapshotMutableDoubleStateImpl$DoubleStateStateRecord(double d) {
        this.value = d;
    }

    @Override // androidx.compose.runtime.snapshots.StateRecord
    public final void assign(StateRecord stateRecord) {
        Intrinsics.checkNotNull(stateRecord, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        this.value = ((SnapshotMutableDoubleStateImpl$DoubleStateStateRecord) stateRecord).value;
    }

    @Override // androidx.compose.runtime.snapshots.StateRecord
    public final StateRecord create() {
        return new SnapshotMutableDoubleStateImpl$DoubleStateStateRecord(this.value);
    }
}
