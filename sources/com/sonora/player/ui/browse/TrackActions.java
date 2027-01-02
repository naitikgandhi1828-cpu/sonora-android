package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* loaded from: classes.dex */
public final class TrackActions {
    public final ParcelableSnapshotMutableState deleteRequest$delegate;
    public final ParcelableSnapshotMutableState editTarget$delegate;
    public final ParcelableSnapshotMutableState infoTrack$delegate;
    public final SongSelection selection;

    public TrackActions(SongSelection songSelection) {
        this.selection = songSelection;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.infoTrack$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.editTarget$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.deleteRequest$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
    }
}
