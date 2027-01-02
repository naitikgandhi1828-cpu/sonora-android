package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.tags.online.DeezerLookup;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.ui.tags.LookupPhase;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class CoverPickerModel {
    public final String album;
    public final String artist;
    public final ParcelableSnapshotMutableState covers$delegate;
    public final ParcelableSnapshotMutableState downloadError$delegate;
    public final ParcelableSnapshotMutableState downloadingID$delegate;
    public final ParcelableSnapshotMutableState failures$delegate;
    public final String fallbackTerm;
    public final ParcelableSnapshotMutableState phase$delegate;
    public StandaloneCoroutine searchJob;

    public CoverPickerModel(String artist, String album, String fallbackTerm) {
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(fallbackTerm, "fallbackTerm");
        this.artist = artist;
        this.album = album;
        this.fallbackTerm = fallbackTerm;
        EmptyList emptyList = EmptyList.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.covers$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.failures$delegate = AnchoredGroupPath.mutableStateOf(EmptyMap.INSTANCE, neverEqualPolicy);
        this.phase$delegate = AnchoredGroupPath.mutableStateOf(LookupPhase.Idle.INSTANCE, neverEqualPolicy);
        this.downloadingID$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.downloadError$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
    }

    public final void search(ContextScope contextScope) {
        StandaloneCoroutine standaloneCoroutine = this.searchJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        LookupSource.Companion.getClass();
        ArrayList enabledSources = DeezerLookup.getEnabledSources();
        boolean isEmpty = enabledSources.isEmpty();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.phase$delegate;
        if (isEmpty) {
            parcelableSnapshotMutableState.setValue(new LookupPhase.Failed("Every catalogue is switched off. Turn one on in Auto-fill → Sources."));
            return;
        }
        parcelableSnapshotMutableState.setValue(LookupPhase.Searching.INSTANCE);
        this.failures$delegate.setValue(EmptyMap.INSTANCE);
        this.downloadError$delegate.setValue(null);
        this.searchJob = JobKt.launch$default(contextScope, null, null, new CoverPickerModel$search$1(this, enabledSources, null), 3);
    }
}
