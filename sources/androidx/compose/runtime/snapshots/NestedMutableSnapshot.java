package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NestedMutableSnapshot extends MutableSnapshot {
    public boolean deactivated;
    public final MutableSnapshot parent;

    public NestedMutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function12, MutableSnapshot mutableSnapshot) {
        super(i, snapshotIdSet, function1, function12);
        this.parent = mutableSnapshot;
        mutableSnapshot.nestedActivated$runtime_release();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:31:0x00a9, B:34:0x00b2, B:35:0x00b3, B:44:0x00be, B:47:0x00d4, B:48:0x00c4, B:51:0x00e9, B:52:0x00ea, B:53:0x009f, B:54:0x0050, B:55:0x005b, B:33:0x00aa), top: B:10:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:31:0x00a9, B:34:0x00b2, B:35:0x00b3, B:44:0x00be, B:47:0x00d4, B:48:0x00c4, B:51:0x00e9, B:52:0x00ea, B:53:0x009f, B:54:0x0050, B:55:0x005b, B:33:0x00aa), top: B:10:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:31:0x00a9, B:34:0x00b2, B:35:0x00b3, B:44:0x00be, B:47:0x00d4, B:48:0x00c4, B:51:0x00e9, B:52:0x00ea, B:53:0x009f, B:54:0x0050, B:55:0x005b, B:33:0x00aa), top: B:10:0x0020, inners: #0 }] */
    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SnapshotIdSetKt apply() {
        int i;
        MutableSnapshot mutableSnapshot = this.parent;
        if (mutableSnapshot.applied || mutableSnapshot.disposed) {
            return new SnapshotApplyResult$Failure(this);
        }
        MutableScatterSet mutableScatterSet = this.modified;
        int i2 = this.id;
        HashMap access$optimisticMerges = mutableScatterSet != null ? SnapshotKt.access$optimisticMerges(mutableSnapshot, this, mutableSnapshot.getInvalid$runtime_release()) : null;
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            try {
                SnapshotKt.access$validateOpen(this);
                if (mutableScatterSet != null && mutableScatterSet._size != 0) {
                    SnapshotIdSetKt innerApplyLocked$runtime_release = innerApplyLocked$runtime_release(this.parent.getId(), access$optimisticMerges, this.parent.getInvalid$runtime_release());
                    if (!innerApplyLocked$runtime_release.equals(SnapshotApplyResult$Success.INSTANCE)) {
                        return innerApplyLocked$runtime_release;
                    }
                    MutableScatterSet modified$runtime_release = this.parent.getModified$runtime_release();
                    if (modified$runtime_release != null) {
                        modified$runtime_release.plusAssign(mutableScatterSet);
                    } else {
                        this.parent.setModified(mutableScatterSet);
                        this.modified = null;
                    }
                    if (this.parent.getId() < i2) {
                        this.parent.advance$runtime_release();
                    }
                    MutableSnapshot mutableSnapshot2 = this.parent;
                    mutableSnapshot2.setInvalid$runtime_release(mutableSnapshot2.getInvalid$runtime_release().clear(i2).andNot(this.previousIds));
                    this.parent.recordPrevious$runtime_release(i2);
                    MutableSnapshot mutableSnapshot3 = this.parent;
                    i = this.pinningTrackingHandle;
                    this.pinningTrackingHandle = -1;
                    if (i < 0) {
                        int[] iArr = mutableSnapshot3.previousPinnedSnapshots;
                        Intrinsics.checkNotNullParameter(iArr, "<this>");
                        int length = iArr.length;
                        int[] copyOf = Arrays.copyOf(iArr, length + 1);
                        copyOf[length] = i;
                        mutableSnapshot3.previousPinnedSnapshots = copyOf;
                    } else {
                        mutableSnapshot3.getClass();
                    }
                    MutableSnapshot mutableSnapshot4 = this.parent;
                    SnapshotIdSet snapshotIdSet = this.previousIds;
                    mutableSnapshot4.getClass();
                    synchronized (obj) {
                        mutableSnapshot4.previousIds = mutableSnapshot4.previousIds.or(snapshotIdSet);
                        MutableSnapshot mutableSnapshot5 = this.parent;
                        int[] iArr2 = this.previousPinnedSnapshots;
                        mutableSnapshot5.getClass();
                        if (iArr2.length != 0) {
                            int[] iArr3 = mutableSnapshot5.previousPinnedSnapshots;
                            if (iArr3.length != 0) {
                                int length2 = iArr3.length;
                                int length3 = iArr2.length;
                                int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                                System.arraycopy(iArr2, 0, copyOf2, length2, length3);
                                Intrinsics.checkNotNull(copyOf2);
                                iArr2 = copyOf2;
                            }
                            mutableSnapshot5.previousPinnedSnapshots = iArr2;
                        }
                    }
                    this.applied = true;
                    if (!this.deactivated) {
                        this.deactivated = true;
                        this.parent.nestedDeactivated$runtime_release();
                    }
                    return SnapshotApplyResult$Success.INSTANCE;
                }
                closeAndReleasePinning$runtime_release();
                if (this.parent.getId() < i2) {
                }
                MutableSnapshot mutableSnapshot22 = this.parent;
                mutableSnapshot22.setInvalid$runtime_release(mutableSnapshot22.getInvalid$runtime_release().clear(i2).andNot(this.previousIds));
                this.parent.recordPrevious$runtime_release(i2);
                MutableSnapshot mutableSnapshot32 = this.parent;
                i = this.pinningTrackingHandle;
                this.pinningTrackingHandle = -1;
                if (i < 0) {
                }
                MutableSnapshot mutableSnapshot42 = this.parent;
                SnapshotIdSet snapshotIdSet2 = this.previousIds;
                mutableSnapshot42.getClass();
                synchronized (obj) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void dispose() {
        if (this.disposed) {
            return;
        }
        super.dispose();
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.nestedDeactivated$runtime_release();
    }
}
