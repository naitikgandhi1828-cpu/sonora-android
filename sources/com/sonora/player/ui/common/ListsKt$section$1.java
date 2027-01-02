package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import coil.network.HttpException;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.OnlineTagLookup;
import com.sonora.player.tags.online.TagLookupCandidate;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.browse.StorageGate;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$4;
import com.sonora.player.ui.common.MenusKt$MenuEntries$1$1;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.LookupPhase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.internal.ContextScope;
import okio.Okio;
import sh.calvin.reorderable.DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1;

/* loaded from: classes.dex */
public final class ListsKt$section$1 implements Function3 {
    public final /* synthetic */ boolean $card;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ Object $footer;
    public final /* synthetic */ Object $header;
    public final /* synthetic */ int $r8$classId = 2;

    public ListsKt$section$1(AutoTagModel autoTagModel, ContextScope contextScope, boolean z, Function2 function2) {
        this.$header = autoTagModel;
        this.$footer = contextScope;
        this.$card = z;
        this.$content = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.runtime.ComposerImpl] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ?? r0;
        ?? r1;
        Unit unit;
        LookupSource lookupSource;
        Object obj4;
        Object obj5;
        Modifier weight;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Object obj6 = Composer$Companion.Empty;
        Unit unit2 = Unit.INSTANCE;
        boolean z = this.$card;
        Object obj7 = this.$footer;
        Object obj8 = this.$content;
        Object obj9 = this.$header;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyItemScopeImpl item = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ListsKt.ThemedSection(OffsetKt.m94paddingqDBjuR0$default(OffsetKt.m92paddingVpY3zN4$default(companion, z ? ListsKt.ListHorizontalInset : 0, 0.0f, 2), 0.0f, 0.0f, 0.0f, 22, 7), (String) obj9, (String) obj7, this.$card, (Function2) obj8, composerImpl, 0);
                }
                return unit2;
            case 1:
                ColumnScopeInstance ThemedScrollColumn = (ColumnScopeInstance) obj;
                ?? r3 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn, "$this$ThemedScrollColumn");
                if ((intValue2 & 17) == 16 && r3.getSkipping()) {
                    r3.skipToGroupEnd();
                } else {
                    r3.startReplaceGroup(621945755);
                    StorageGate storageGate = StorageGate.INSTANCE;
                    if (StorageGate.getGranted()) {
                        r0 = 0;
                    } else {
                        r0 = 0;
                        Okio.StorageAccessCard((Function0) obj9, null, r3, 0, 2);
                    }
                    r3.end(r0);
                    r3.startReplaceGroup(621948311);
                    if (z) {
                        Dimension.ScanBanner(r0, r3);
                    }
                    r3.end(r0);
                    int size = ((MediaLibrary) obj7).getDuplicateQuestions().size();
                    r3.startReplaceGroup(621951895);
                    if (size > 0) {
                        r3.startReplaceGroup(621954233);
                        Object rememberedValue = r3.rememberedValue();
                        if (rememberedValue == obj6) {
                            rememberedValue = new ListsKt$$ExternalSyntheticLambda14((MutableState) obj8, 22);
                            r3.updateRememberedValue(rememberedValue);
                        }
                        r1 = 0;
                        r3.end(false);
                        DurationKt.DuplicateBanner(size, (Function0) rememberedValue, r3, 48);
                    } else {
                        r1 = 0;
                    }
                    r3.end(r1);
                    Dimension.QuickActions(r1, r3);
                    Dimension.RecentSection(r1, r3);
                    Dimension.BrowseGrid(r1, r3);
                    Dimension.StatsFooter(r1, r3);
                }
                return unit2;
            default:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= composerImpl2.changed(ThemedSheet) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                    return unit2;
                }
                final Function0 function0 = (Function0) composerImpl2.consume(SonoraThemeKt.LocalDismiss);
                final Theme theme = (Theme) composerImpl2.consume(SonoraThemeKt.LocalTheme);
                final SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) composerImpl2.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
                AutoTagModel autoTagModel = (AutoTagModel) obj9;
                final OnlineTagLookup.SongResults songResults = (OnlineTagLookup.SongResults) autoTagModel.outcome$delegate.getValue();
                Iterator it = LookupSource.$ENTRIES.iterator();
                while (true) {
                    if (it.hasNext()) {
                        lookupSource = it.next();
                        unit = unit2;
                        if (!Intrinsics.areEqual(((LookupSource) lookupSource).name(), (String) autoTagModel.filterRaw$delegate.getValue())) {
                            unit2 = unit;
                        }
                    } else {
                        unit = unit2;
                        lookupSource = 0;
                    }
                }
                LookupSource lookupSource2 = lookupSource;
                if (lookupSource2 == null || !autoTagModel.isOn(lookupSource2)) {
                    lookupSource2 = null;
                }
                final ArrayList enabledSources = autoTagModel.getEnabledSources();
                composerImpl2.startReplaceGroup(-852877407);
                boolean changed = composerImpl2.changed(songResults) | composerImpl2.changed(lookupSource2);
                Object rememberedValue2 = composerImpl2.rememberedValue();
                if (changed || rememberedValue2 == obj6) {
                    rememberedValue2 = songResults != null ? songResults.results(lookupSource2) : EmptyList.INSTANCE;
                    composerImpl2.updateRememberedValue(rememberedValue2);
                }
                final List list = (List) rememberedValue2;
                composerImpl2.end(false);
                composerImpl2.startReplaceGroup(-852871910);
                boolean changed2 = composerImpl2.changed(songResults);
                Object rememberedValue3 = composerImpl2.rememberedValue();
                if (changed2 || rememberedValue3 == obj6) {
                    EnumEntriesList enumEntriesList = LookupSource.$ENTRIES;
                    obj4 = obj6;
                    int mapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(enumEntriesList, 10));
                    obj5 = obj8;
                    if (mapCapacity < 16) {
                        mapCapacity = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(mapCapacity);
                    Iterator it2 = enumEntriesList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        linkedHashMap.put(next, Integer.valueOf(songResults != null ? songResults.results((LookupSource) next).size() : 0));
                    }
                    composerImpl2.updateRememberedValue(linkedHashMap);
                    rememberedValue3 = linkedHashMap;
                } else {
                    obj4 = obj6;
                    obj5 = obj8;
                }
                final Map map = (Map) rememberedValue3;
                composerImpl2.end(false);
                final LookupPhase lookupPhase = (LookupPhase) autoTagModel.phase$delegate.getValue();
                final String str = (String) autoTagModel.applyingID$delegate.getValue();
                weight = ThemedSheet.weight(companion, true);
                Modifier imePadding = OffsetKt.imePadding(weight);
                composerImpl2.startReplaceGroup(-852857815);
                boolean changedInstance = composerImpl2.changedInstance(enabledSources) | composerImpl2.changed(theme) | composerImpl2.changedInstance(autoTagModel);
                final ContextScope contextScope = (ContextScope) obj7;
                boolean changedInstance2 = changedInstance | composerImpl2.changedInstance(contextScope) | composerImpl2.changed(lookupPhase) | composerImpl2.changed(softwareKeyboardController) | composerImpl2.changedInstance(songResults) | composerImpl2.changed(lookupSource2) | composerImpl2.changedInstance(map) | composerImpl2.changedInstance(list) | composerImpl2.changed(z) | composerImpl2.changed(str) | composerImpl2.changed((Function2) obj5) | composerImpl2.changed(function0);
                Object rememberedValue4 = composerImpl2.rememberedValue();
                if (changedInstance2 || rememberedValue4 == obj4) {
                    final AutoTagModel autoTagModel2 = (AutoTagModel) obj9;
                    final boolean z2 = this.$card;
                    final Function2 function2 = (Function2) obj5;
                    final LookupSource lookupSource3 = lookupSource2;
                    rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$$ExternalSyntheticLambda1
                        /* JADX WARN: Removed duplicated region for block: B:23:0x01a6  */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x01da  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x01dd  */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x01aa  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj10) {
                            String str2;
                            String m;
                            boolean z3;
                            ContextScope contextScope2;
                            LinkedHashMap linkedHashMap2;
                            ContextScope contextScope3;
                            OnlineTagLookup.SongResults songResults2;
                            LinkedHashMap linkedHashMap3;
                            boolean z4;
                            AutoTagModel autoTagModel3;
                            boolean z5;
                            LinkedHashMap linkedHashMap4;
                            LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj10;
                            Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                            ArrayList arrayList = enabledSources;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(((LookupSource) it3.next()).getDisplayName());
                            }
                            if (arrayList2.isEmpty()) {
                                m = "Every catalogue is switched off. Turn one on in Sources.";
                            } else {
                                int size2 = arrayList2.size();
                                if (size2 == 0) {
                                    str2 = "";
                                } else if (size2 == 1) {
                                    str2 = (String) arrayList2.get(0);
                                } else if (size2 != 2) {
                                    str2 = CollectionsKt.joinToString$default(CollectionsKt.dropLast(arrayList2), ", ", null, null, null, 62) + ", and " + CollectionsKt.last(arrayList2);
                                } else {
                                    str2 = arrayList2.get(0) + " and " + arrayList2.get(1);
                                }
                                m = Scale$$ExternalSyntheticOutline0.m("Searches ", str2, ". Only the text above is sent.");
                            }
                            String str3 = m;
                            ContextScope contextScope4 = contextScope;
                            SoftwareKeyboardController softwareKeyboardController2 = softwareKeyboardController;
                            Theme theme2 = theme;
                            AutoTagModel autoTagModel4 = autoTagModel2;
                            LookupPhase lookupPhase2 = lookupPhase;
                            ListsKt.section$default(ThemedList, null, str3, "search", new ComposableLambdaImpl(1308979723, new ListsKt$ChoiceDialog$4(theme2, autoTagModel4, contextScope4, lookupPhase2, arrayList, softwareKeyboardController2), true), 9);
                            OnlineTagLookup.SongResults songResults3 = songResults;
                            LookupSource lookupSource4 = lookupSource3;
                            if (songResults3 == null || arrayList.size() <= 1) {
                                z3 = true;
                                contextScope2 = contextScope4;
                                linkedHashMap2 = null;
                            } else {
                                z3 = true;
                                contextScope2 = contextScope4;
                                linkedHashMap2 = null;
                                LazyListIntervalContent.item$default(ThemedList, "filter", null, new ComposableLambdaImpl(-116559067, new BrowseViewsKt$AlbumsView$3(arrayList, lookupSource4, autoTagModel4, map, 8), true), 2);
                            }
                            boolean areEqual = Intrinsics.areEqual(lookupPhase2, LookupPhase.Idle.INSTANCE);
                            List list2 = list;
                            if (!areEqual) {
                                contextScope3 = contextScope2;
                                songResults2 = songResults3;
                                linkedHashMap3 = linkedHashMap2;
                                z4 = z3;
                                if (Intrinsics.areEqual(lookupPhase2, LookupPhase.Searching.INSTANCE)) {
                                    ListsKt.section$default(ThemedList, null, null, "status", new ComposableLambdaImpl(-78068598, new MenusKt$ThemedMenu$1.AnonymousClass1(arrayList, 11, theme2), z4), 11);
                                } else {
                                    if (!Intrinsics.areEqual(lookupPhase2, LookupPhase.Loaded.INSTANCE)) {
                                        if (!(lookupPhase2 instanceof LookupPhase.Failed)) {
                                            throw new HttpException();
                                        }
                                        autoTagModel3 = autoTagModel4;
                                        ListsKt.section$default(ThemedList, null, null, "status", new ComposableLambdaImpl(274587916, new DSPHomeViewKt$SleepPresetGrid$1(lookupPhase2, autoTagModel3, contextScope3, 5), z4), 11);
                                        String str4 = !z2 ? "Tapping a match fills in the album details and cover for every selected song." : "Tapping a match fills in the tags and cover. Nothing is saved until you tap Save.";
                                        CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(23);
                                        final Function2 function22 = function2;
                                        final Function0 function02 = function0;
                                        final String str5 = str;
                                        z5 = z4;
                                        OnlineTagLookup.SongResults songResults4 = songResults2;
                                        final AutoTagModel autoTagModel5 = autoTagModel3;
                                        final ContextScope contextScope5 = contextScope3;
                                        ListsKt.sectionItems(ThemedList, list2, "Matches", str4, coroutineContextKt$$ExternalSyntheticLambda0, new ComposableLambdaImpl(107606241, new Function4() { // from class: com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$1$1$8
                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj11, Object obj12, Object obj13, Object obj14) {
                                                ((Number) obj11).intValue();
                                                TagLookupCandidate item2 = (TagLookupCandidate) obj12;
                                                ComposerImpl composerImpl3 = (ComposerImpl) obj13;
                                                int intValue4 = ((Number) obj14).intValue();
                                                Intrinsics.checkNotNullParameter(item2, "item");
                                                String str6 = str5;
                                                boolean areEqual2 = Intrinsics.areEqual(str6, item2.id);
                                                boolean z6 = str6 == null;
                                                composerImpl3.startReplaceGroup(-1682958491);
                                                boolean changedInstance3 = composerImpl3.changedInstance(autoTagModel5);
                                                ContextScope contextScope6 = contextScope5;
                                                boolean changedInstance4 = changedInstance3 | composerImpl3.changedInstance(contextScope6) | composerImpl3.changedInstance(item2) | composerImpl3.changed(function22) | composerImpl3.changed(function02);
                                                Object rememberedValue5 = composerImpl3.rememberedValue();
                                                if (changedInstance4 || rememberedValue5 == Composer$Companion.Empty) {
                                                    DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 = new DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1(autoTagModel5, contextScope6, item2, function22, function02);
                                                    composerImpl3.updateRememberedValue(draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1);
                                                    rememberedValue5 = draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1;
                                                }
                                                composerImpl3.end(false);
                                                DurationKt.MatchRow(item2, areEqual2, z6, (Function0) rememberedValue5, composerImpl3, (intValue4 >> 3) & 14);
                                                return Unit.INSTANCE;
                                            }
                                        }, z5));
                                        linkedHashMap4 = songResults4 == null ? songResults4.failures : linkedHashMap3;
                                        if (linkedHashMap4 != null && !linkedHashMap4.isEmpty()) {
                                            ListsKt.section$default(ThemedList, "Not answering", null, "failures", new ComposableLambdaImpl(1345279993, new MenusKt$MenuEntries$1$1(7, linkedHashMap4), z5), 10);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    if (list2.isEmpty()) {
                                        ListsKt.section$default(ThemedList, null, null, "status", new ComposableLambdaImpl(1332597072, new MenusKt$MenuEntries$1$1(6, lookupSource4), z4), 11);
                                    }
                                }
                            } else if (autoTagModel4.getTrimmedQuery().length() == 0) {
                                contextScope3 = contextScope2;
                                songResults2 = songResults3;
                                linkedHashMap3 = linkedHashMap2;
                                z4 = z3;
                                ListsKt.section$default(ThemedList, null, null, "status", ComposableSingletons$AutoTagViewKt.f62lambda1, 11);
                            } else {
                                contextScope3 = contextScope2;
                                songResults2 = songResults3;
                                linkedHashMap3 = linkedHashMap2;
                                z4 = z3;
                            }
                            autoTagModel3 = autoTagModel4;
                            String str42 = !z2 ? "Tapping a match fills in the album details and cover for every selected song." : "Tapping a match fills in the tags and cover. Nothing is saved until you tap Save.";
                            CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda02 = new CoroutineContextKt$$ExternalSyntheticLambda0(23);
                            final Function2 function222 = function2;
                            final Function0 function022 = function0;
                            final String str52 = str;
                            z5 = z4;
                            OnlineTagLookup.SongResults songResults42 = songResults2;
                            final AutoTagModel autoTagModel52 = autoTagModel3;
                            final ContextScope contextScope52 = contextScope3;
                            ListsKt.sectionItems(ThemedList, list2, "Matches", str42, coroutineContextKt$$ExternalSyntheticLambda02, new ComposableLambdaImpl(107606241, new Function4() { // from class: com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$1$1$8
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj11, Object obj12, Object obj13, Object obj14) {
                                    ((Number) obj11).intValue();
                                    TagLookupCandidate item2 = (TagLookupCandidate) obj12;
                                    ComposerImpl composerImpl3 = (ComposerImpl) obj13;
                                    int intValue4 = ((Number) obj14).intValue();
                                    Intrinsics.checkNotNullParameter(item2, "item");
                                    String str6 = str52;
                                    boolean areEqual2 = Intrinsics.areEqual(str6, item2.id);
                                    boolean z6 = str6 == null;
                                    composerImpl3.startReplaceGroup(-1682958491);
                                    boolean changedInstance3 = composerImpl3.changedInstance(autoTagModel52);
                                    ContextScope contextScope6 = contextScope52;
                                    boolean changedInstance4 = changedInstance3 | composerImpl3.changedInstance(contextScope6) | composerImpl3.changedInstance(item2) | composerImpl3.changed(function222) | composerImpl3.changed(function022);
                                    Object rememberedValue5 = composerImpl3.rememberedValue();
                                    if (changedInstance4 || rememberedValue5 == Composer$Companion.Empty) {
                                        DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 = new DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1(autoTagModel52, contextScope6, item2, function222, function022);
                                        composerImpl3.updateRememberedValue(draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1);
                                        rememberedValue5 = draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1;
                                    }
                                    composerImpl3.end(false);
                                    DurationKt.MatchRow(item2, areEqual2, z6, (Function0) rememberedValue5, composerImpl3, (intValue4 >> 3) & 14);
                                    return Unit.INSTANCE;
                                }
                            }, z5));
                            if (songResults42 == null) {
                            }
                            if (linkedHashMap4 != null) {
                                ListsKt.section$default(ThemedList, "Not answering", null, "failures", new ComposableLambdaImpl(1345279993, new MenusKt$MenuEntries$1$1(7, linkedHashMap4), z5), 10);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl2.updateRememberedValue(rememberedValue4);
                }
                composerImpl2.end(false);
                ListsKt.ThemedList(imePadding, null, null, false, null, (Function1) rememberedValue4, composerImpl2, 3072, 22);
                return unit;
        }
    }

    public ListsKt$section$1(Function0 function0, boolean z, MediaLibrary mediaLibrary, MutableState mutableState) {
        this.$header = function0;
        this.$card = z;
        this.$footer = mediaLibrary;
        this.$content = mutableState;
    }

    public ListsKt$section$1(boolean z, String str, String str2, Function2 function2) {
        this.$card = z;
        this.$header = str;
        this.$footer = str2;
        this.$content = function2;
    }
}
