package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.Color;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Theme;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class ThemeManager {
    public final ParcelableSnapshotMutableState artworkAccent$delegate;
    public final ParcelableSnapshotMutableState artworkPalette$delegate;
    public boolean hasArtwork;
    public WeakReference lastArtwork;
    public Color lastAverage;
    public List lastQuadrants;
    public final AppSettings settings;
    public final ParcelableSnapshotMutableState theme$delegate;

    public ThemeManager(AppSettings appSettings, ArtworkStore artworkStore) {
        this.settings = appSettings;
        Theme access$resolve = Theme.Companion.access$resolve(appSettings.getThemeID(), appSettings.getCustomAccentHex());
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.theme$delegate = AnchoredGroupPath.mutableStateOf(access$resolve, neverEqualPolicy);
        this.artworkAccent$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.artworkPalette$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.lastQuadrants = emptyList;
        this.lastArtwork = new WeakReference(null);
        SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate));
    }

    /* renamed from: getPlayerAccent-0d7_KjU, reason: not valid java name */
    public final long m698getPlayerAccent0d7_KjU() {
        Color color = (Color) this.artworkAccent$delegate.getValue();
        return (!this.settings.getUseAlbumArtColors() || color == null) ? getTheme().accent : color.value;
    }

    public final Theme getTheme() {
        return (Theme) this.theme$delegate.getValue();
    }

    /* renamed from: readable-l2rxGTc, reason: not valid java name */
    public final long m699readablel2rxGTc(long j) {
        float[] m668toHsb8_81llA = Contexts.m668toHsb8_81llA(j);
        float[] fArr = {m668toHsb8_81llA[0], Math.min(1.0f, Math.max(0.45f, m668toHsb8_81llA[1] * 1.5f)), getTheme().isDark ? Math.min(1.0f, Math.max(0.62f, m668toHsb8_81llA[2] * 1.35f)) : Math.min(0.7f, Math.max(0.35f, m668toHsb8_81llA[2] * 0.8f))};
        int i = Color.$r8$clinit;
        return Contexts.hsb$default(fArr[0], fArr[1], fArr[2]);
    }

    public final void recomputeArtworkColours() {
        boolean z = this.hasArtwork;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.artworkPalette$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.artworkAccent$delegate;
        Color color = null;
        if (!z) {
            if (((Color) parcelableSnapshotMutableState2.getValue()) != null) {
                parcelableSnapshotMutableState2.setValue(null);
            }
            if (((List) parcelableSnapshotMutableState.getValue()).isEmpty()) {
                return;
            }
            parcelableSnapshotMutableState.setValue(EmptyList.INSTANCE);
            return;
        }
        List list = this.lastQuadrants;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Color(m699readablel2rxGTc(((Color) it.next()).value)));
        }
        if (!arrayList.equals((List) parcelableSnapshotMutableState.getValue())) {
            parcelableSnapshotMutableState.setValue(arrayList);
        }
        Color color2 = this.lastAverage;
        if (this.settings.getUseAlbumArtColors() && color2 != null) {
            color = new Color(m699readablel2rxGTc(color2.value));
        }
        if (Intrinsics.areEqual(color, (Color) parcelableSnapshotMutableState2.getValue())) {
            return;
        }
        parcelableSnapshotMutableState2.setValue(color);
    }

    /* renamed from: setCustomAccent-Y2TPw74, reason: not valid java name */
    public final void m700setCustomAccentY2TPw74(Color color) {
        String m666getHexString8_81llA = color != null ? Contexts.m666getHexString8_81llA(color.value) : "";
        AppSettings appSettings = this.settings;
        appSettings.customAccentHex$delegate.setValue(AppSettings.$$delegatedProperties[90], m666getHexString8_81llA);
        this.theme$delegate.setValue(Theme.Companion.access$resolve(appSettings.getThemeID(), appSettings.getCustomAccentHex()));
    }
}
