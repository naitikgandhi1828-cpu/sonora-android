package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.network.HttpException;
import com.sonora.player.App;
import com.sonora.player.tags.online.LookupHint;
import com.sonora.player.tags.online.LookupImages;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.LookupText;
import com.sonora.player.tags.online.TagLookupError;
import com.sonora.player.ui.tags.LookupPhase;
import java.util.ArrayList;
import java.util.List;
import kotlin.UIntArray;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* loaded from: classes.dex */
public final class AutoTagModel {
    public final ParcelableSnapshotMutableState applyingID$delegate;
    public final ParcelableSnapshotMutableState filterRaw$delegate;
    public final LookupHint hint;
    public final String initialQuery;
    public final ParcelableSnapshotMutableState outcome$delegate;
    public final ParcelableSnapshotMutableState phase$delegate;
    public final ParcelableSnapshotMutableState query$delegate;
    public StandaloneCoroutine searchJob;
    public final ParcelableSnapshotMutableState useDeezer$delegate;
    public final ParcelableSnapshotMutableState useITunes$delegate;
    public final ParcelableSnapshotMutableState useMusicBrainz$delegate;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (com.sonora.player.tags.online.LookupText.clean(r6.album).length() == 0) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AutoTagModel(String initialQuery, LookupHint lookupHint) {
        Intrinsics.checkNotNullParameter(initialQuery, "initialQuery");
        this.initialQuery = initialQuery;
        if (lookupHint != null) {
            List list = LookupText.trailingBrackets;
            if (LookupText.clean(lookupHint.artist).length() == 0) {
                if (LookupText.clean(lookupHint.title).length() == 0) {
                }
            }
            this.hint = lookupHint;
            Boolean valueOf = Boolean.valueOf(LookupSource.itunes.isEnabled());
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            this.useITunes$delegate = AnchoredGroupPath.mutableStateOf(valueOf, neverEqualPolicy);
            this.useDeezer$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(LookupSource.deezer.isEnabled()), neverEqualPolicy);
            this.useMusicBrainz$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(LookupSource.musicbrainz.isEnabled()), neverEqualPolicy);
            this.filterRaw$delegate = AnchoredGroupPath.mutableStateOf(App.isReady() ? App.getSettings().getString("lookup.autofill.filter", "all") : "all", neverEqualPolicy);
            this.query$delegate = AnchoredGroupPath.mutableStateOf(initialQuery, neverEqualPolicy);
            this.outcome$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
            this.phase$delegate = AnchoredGroupPath.mutableStateOf(LookupPhase.Idle.INSTANCE, neverEqualPolicy);
            this.applyingID$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        }
        lookupHint = null;
        this.hint = lookupHint;
        Boolean valueOf2 = Boolean.valueOf(LookupSource.itunes.isEnabled());
        NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
        this.useITunes$delegate = AnchoredGroupPath.mutableStateOf(valueOf2, neverEqualPolicy2);
        this.useDeezer$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(LookupSource.deezer.isEnabled()), neverEqualPolicy2);
        this.useMusicBrainz$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(LookupSource.musicbrainz.isEnabled()), neverEqualPolicy2);
        this.filterRaw$delegate = AnchoredGroupPath.mutableStateOf(App.isReady() ? App.getSettings().getString("lookup.autofill.filter", "all") : "all", neverEqualPolicy2);
        this.query$delegate = AnchoredGroupPath.mutableStateOf(initialQuery, neverEqualPolicy2);
        this.outcome$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy2);
        this.phase$delegate = AnchoredGroupPath.mutableStateOf(LookupPhase.Idle.INSTANCE, neverEqualPolicy2);
        this.applyingID$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy2);
    }

    public final ArrayList getEnabledSources() {
        EnumEntriesList enumEntriesList = LookupSource.$ENTRIES;
        ArrayList arrayList = new ArrayList();
        enumEntriesList.getClass();
        UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
        while (iterator.hasNext()) {
            Object next = iterator.next();
            if (isOn((LookupSource) next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final String getTrimmedQuery() {
        return StringsKt.trim((String) this.query$delegate.getValue()).toString();
    }

    public final boolean isOn(LookupSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int ordinal = source.ordinal();
        if (ordinal == 0) {
            return ((Boolean) this.useITunes$delegate.getValue()).booleanValue();
        }
        if (ordinal == 1) {
            return ((Boolean) this.useDeezer$delegate.getValue()).booleanValue();
        }
        if (ordinal == 2) {
            return ((Boolean) this.useMusicBrainz$delegate.getValue()).booleanValue();
        }
        throw new HttpException();
    }

    public final void runSearch(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        String trimmedQuery = getTrimmedQuery();
        StandaloneCoroutine standaloneCoroutine = this.searchJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        int length = trimmedQuery.length();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.outcome$delegate;
        if (length == 0) {
            parcelableSnapshotMutableState.setValue(null);
            int i = TagLookupError.$r8$clinit;
            setPhase(new LookupPhase.Failed(LookupImages.getEmptyQuery().kind.errorDescription));
            return;
        }
        ArrayList enabledSources = getEnabledSources();
        if (enabledSources.isEmpty()) {
            parcelableSnapshotMutableState.setValue(null);
            setPhase(new LookupPhase.Failed("Every catalogue is switched off. Turn one on in Sources."));
        } else {
            LookupHint lookupHint = trimmedQuery.equals(StringsKt.trim(this.initialQuery).toString()) ? this.hint : null;
            setPhase(LookupPhase.Searching.INSTANCE);
            this.searchJob = JobKt.launch$default(scope, null, null, new AutoTagModel$runSearch$1(this, trimmedQuery, lookupHint, enabledSources, null), 3);
        }
    }

    public final void setPhase(LookupPhase lookupPhase) {
        this.phase$delegate.setValue(lookupPhase);
    }
}
