package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlinx.coroutines.StandaloneCoroutine;

/* loaded from: classes.dex */
public final class LyricsModel {
    public final ParcelableSnapshotMutableState found$delegate;
    public final ParcelableSnapshotMutableState foundForTrackID$delegate;
    public final ParcelableSnapshotMutableState isSaving$delegate;
    public final ParcelableSnapshotMutableState isSearching$delegate;
    public StandaloneCoroutine job;
    public final ParcelableSnapshotMutableState message$delegate;

    public LyricsModel() {
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.found$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.foundForTrackID$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        Boolean bool = Boolean.FALSE;
        this.isSearching$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.isSaving$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.message$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
    }

    public final boolean isSaving() {
        return ((Boolean) this.isSaving$delegate.getValue()).booleanValue();
    }

    public final void setMessage(String str) {
        this.message$delegate.setValue(str);
    }
}
