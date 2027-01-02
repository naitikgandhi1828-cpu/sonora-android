package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.Set;
import kotlin.collections.EmptySet;

/* loaded from: classes.dex */
public final class SongSelection {
    public final ParcelableSnapshotMutableState active$delegate;
    public final ParcelableSnapshotMutableState selected$delegate;

    public SongSelection() {
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.active$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.selected$delegate = AnchoredGroupPath.mutableStateOf(EmptySet.INSTANCE, neverEqualPolicy);
    }

    public final void end() {
        this.active$delegate.setValue(Boolean.FALSE);
        this.selected$delegate.setValue(EmptySet.INSTANCE);
    }

    public final Set getSelected() {
        return (Set) this.selected$delegate.getValue();
    }
}
