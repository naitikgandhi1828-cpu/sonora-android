package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* loaded from: classes.dex */
public final class SelectionDialogs {
    public final ParcelableSnapshotMutableState confirmMerge$delegate;
    public final ParcelableSnapshotMutableState deleteMany$delegate;
    public final ParcelableSnapshotMutableState deleteOne$delegate;
    public final ParcelableSnapshotMutableState newPlaylistFor$delegate;

    public SelectionDialogs() {
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.confirmMerge$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.deleteMany$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.deleteOne$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.newPlaylistFor$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
    }
}
