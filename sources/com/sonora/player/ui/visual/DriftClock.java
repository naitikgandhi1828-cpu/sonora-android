package com.sonora.player.ui.visual;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;

/* loaded from: classes.dex */
public final class DriftClock {
    public final ParcelableSnapshotMutableDoubleState seconds = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
    public double lastTick = Double.NaN;
}
