package com.sonora.player.audio;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class SnapshotPump$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;

    private final void run$com$sonora$player$drive$DriveIndexStore$$ExternalSyntheticLambda1() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                boolean z = false;
                SnapshotPump.scheduled.set(false);
                synchronized (SnapshotKt.lock) {
                    MutableScatterSet mutableScatterSet = ((GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get()).modified;
                    if (mutableScatterSet != null) {
                        if (mutableScatterSet.isNotEmpty()) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE$1);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
