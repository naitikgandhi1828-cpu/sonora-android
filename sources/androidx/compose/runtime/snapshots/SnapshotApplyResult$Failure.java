package androidx.compose.runtime.snapshots;

import com.google.android.gms.auth.GoogleAuthException;

/* loaded from: classes.dex */
public final class SnapshotApplyResult$Failure extends SnapshotIdSetKt {
    public final MutableSnapshot snapshot;

    public SnapshotApplyResult$Failure(MutableSnapshot mutableSnapshot) {
        this.snapshot = mutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotIdSetKt
    public final void check() {
        this.snapshot.dispose();
        throw new GoogleAuthException();
    }
}
