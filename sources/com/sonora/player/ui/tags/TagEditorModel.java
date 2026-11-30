package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.google.android.gms.tasks.zzr;
import com.sonora.player.App;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.tags.ArtworkChange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.UIntArray;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.StandaloneCoroutine;
import okio.Okio;

/* loaded from: classes.dex */
public final class TagEditorModel {
    public final ParcelableSnapshotMutableState artwork$delegate;
    public final ParcelableSnapshotMutableState artworkPreview$delegate;
    public final ParcelableSnapshotMutableState coverMessage$delegate;
    public final ParcelableSnapshotMutableState editPerSongFields$delegate;
    public final boolean isBatch;
    public final ParcelableSnapshotMutableState isFindingLyrics$delegate;
    public final ParcelableSnapshotMutableState isLoadingCover$delegate;
    public final ParcelableSnapshotMutableState isSaving$delegate;
    public StandaloneCoroutine lyricsJob;
    public final ParcelableSnapshotMutableState lyricsMessage$delegate;
    public final ParcelableSnapshotMutableState mixed$delegate;
    public final Object originals;
    public final ParcelableSnapshotMutableState previousLyrics$delegate;
    public final ParcelableSnapshotMutableState showAutoTag$delegate;
    public final ParcelableSnapshotMutableState showCoverPicker$delegate;
    public final ParcelableSnapshotMutableState summaryMessage$delegate;
    public final ParcelableSnapshotMutableState summaryTitle$delegate;
    public final List trackIds;
    public final ParcelableSnapshotMutableState validationMessage$delegate;
    public final SnapshotStateMap values = new SnapshotStateMap();
    public final ParcelableSnapshotMutableState writeToFiles$delegate;

    public TagEditorModel(List list) {
        this.trackIds = list;
        this.originals = EmptyMap.INSTANCE;
        EmptySet emptySet = EmptySet.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.mixed$delegate = AnchoredGroupPath.mutableStateOf(emptySet, neverEqualPolicy);
        Boolean bool = Boolean.FALSE;
        this.editPerSongFields$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.artwork$delegate = AnchoredGroupPath.mutableStateOf(ArtworkChange.Keep.INSTANCE, neverEqualPolicy);
        zzr zzrVar = null;
        this.artworkPreview$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.isLoadingCover$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.coverMessage$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.showCoverPicker$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.isFindingLyrics$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.lyricsMessage$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.previousLyrics$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.writeToFiles$delegate = AnchoredGroupPath.mutableStateOf(Boolean.TRUE, neverEqualPolicy);
        this.showAutoTag$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.isSaving$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.validationMessage$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.summaryTitle$delegate = AnchoredGroupPath.mutableStateOf("", neverEqualPolicy);
        this.summaryMessage$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        boolean z = false;
        this.isBatch = CollectionsKt.toSet(list).size() > 1;
        Regex regex = TagEditorLogic.plainInteger;
        ArrayList tracks = App.getLibrary().tracks(list);
        Track track = (Track) CollectionsKt.firstOrNull(tracks);
        if (track != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            EnumEntriesList enumEntriesList = TagEditorField.$ENTRIES;
            enumEntriesList.getClass();
            UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
            while (iterator.hasNext()) {
                TagEditorField tagEditorField = (TagEditorField) iterator.next();
                String value = tagEditorField.value(track);
                List drop = CollectionsKt.drop(1, tracks);
                if (!drop.isEmpty()) {
                    Iterator it = drop.iterator();
                    while (it.hasNext()) {
                        if (!Intrinsics.areEqual(tagEditorField.value((Track) it.next()), value)) {
                            linkedHashMap.put(tagEditorField, "");
                            linkedHashSet.add(tagEditorField);
                            break;
                        }
                    }
                }
                linkedHashMap.put(tagEditorField, value);
            }
            if (!tracks.isEmpty()) {
                Iterator it2 = tracks.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Track track2 = (Track) it2.next();
                    ExecutorService executorService = MediaLibrary.saveQueue;
                    if (Okio.canWriteTags(track2)) {
                        z = true;
                        break;
                    }
                }
            }
            zzrVar = new zzr(linkedHashMap, linkedHashSet, z);
        }
        if (zzrVar != null) {
            SnapshotStateMap snapshotStateMap = this.values;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) zzrVar.zza;
            snapshotStateMap.putAll(linkedHashMap2);
            this.originals = linkedHashMap2;
            this.mixed$delegate.setValue((LinkedHashSet) zzrVar.zzb);
            this.writeToFiles$delegate.setValue(Boolean.valueOf(zzrVar.zzc));
        }
    }

    public final ArtworkChange getArtwork() {
        return (ArtworkChange) this.artwork$delegate.getValue();
    }

    public final boolean getShowsPerSongFields() {
        return !this.isBatch || ((Boolean) this.editPerSongFields$delegate.getValue()).booleanValue();
    }

    public final boolean isSaving() {
        return ((Boolean) this.isSaving$delegate.getValue()).booleanValue();
    }

    public final void setCoverMessage(String str) {
        this.coverMessage$delegate.setValue(str);
    }

    public final void setLyricsMessage(String str) {
        this.lyricsMessage$delegate.setValue(str);
    }

    public final String value(TagEditorField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        String str = (String) this.values.get(field);
        return str == null ? "" : str;
    }
}
