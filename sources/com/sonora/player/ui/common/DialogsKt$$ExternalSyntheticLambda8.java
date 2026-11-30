package com.sonora.player.ui.common;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridInterval;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1;
import androidx.compose.material3.SheetState;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.DuplicateAnswer;
import com.sonora.player.library.DuplicateMemory;
import com.sonora.player.library.DuplicateQuestion;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.LibraryIndexer;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.online.LookupPrefs;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.OnlineTagLookup;
import com.sonora.player.ui.browse.BrowseViewsKt$PlaylistsView$2$2$1$2$$ExternalSyntheticLambda0;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.TabLifecycleOwner;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda50;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.LookupPhase;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorModel$loadPhoto$1;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.internal.ArrayListSerializer;
import sh.calvin.reorderable.ReorderableLazyListKt$toLazyCollectionItemInfo$1;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda8(Playlist playlist, MutableState mutableState, MediaLibrary mediaLibrary) {
        this.$r8$classId = 5;
        this.f$0 = playlist;
        this.f$2 = mutableState;
        this.f$1 = mediaLibrary;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String hasArtwork;
        int i = 18;
        int i2 = 2;
        boolean z = false;
        r6 = false;
        r6 = false;
        boolean z2 = false;
        z = false;
        int i3 = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AlertButton button = (AlertButton) obj;
                Intrinsics.checkNotNullParameter(button, "button");
                button.onClick.invoke();
                JobKt.launch$default((ContextScope) this.f$0, null, null, new DialogsKt$ThemedConfirmationDialog$press$1$1$1((SheetState) this.f$1, null), 3).invokeOnCompletion(new DialogsKt$$ExternalSyntheticLambda11((MutableState) this.f$2, z ? 1 : 0));
                return Unit.INSTANCE;
            case 1:
                Track t = (Track) obj;
                Intrinsics.checkNotNullParameter(t, "t");
                if (((HashMap) this.f$0).get(t.getAlbumKey()) == null) {
                    String albumKey = t.getAlbumKey();
                    HashMap hashMap = (HashMap) this.f$1;
                    if (hashMap.containsKey(albumKey)) {
                        hasArtwork = (String) hashMap.get(albumKey);
                    } else {
                        hasArtwork = ((LibraryIndexer) this.f$2).artwork.hasArtwork(albumKey);
                        hashMap.put(albumKey, hasArtwork);
                    }
                    if (hasArtwork == null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                AppSettings appSettings = (AppSettings) this.f$0;
                appSettings.prefs.edit().putString((String) this.f$1, appSettings.jsonFormat.encodeToString((ArrayListSerializer) this.f$2, obj)).apply();
                return Unit.INSTANCE;
            case 3:
                ((AppSettings) this.f$0).prefs.edit().putInt((String) this.f$1, ((Number) ((Function1) this.f$2).invoke(obj)).intValue()).apply();
                return Unit.INSTANCE;
            case 4:
                LazyGridIntervalContent LazyVerticalGrid = (LazyGridIntervalContent) obj;
                Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
                List list = (List) ((State) this.f$0).getValue();
                LazyVerticalGrid.intervals.addInterval(list.size(), new LazyGridInterval(new Latch$await$2$2(new ID3TagWriter$$ExternalSyntheticLambda3(15), 17, list), LazyGridState$Companion$Saver$1.INSTANCE$1, new Latch$await$2$2(new ID3TagWriter$$ExternalSyntheticLambda3(16), i, list), new ComposableLambdaImpl(699646206, new ListsKt$sectionItems$$inlined$itemsIndexed$3(list, (Navigator) this.f$1, (Theme) this.f$2, i3), true)));
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                MenuBuilder LinkRow = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(LinkRow, "$this$LinkRow");
                MutableState mutableState = (MutableState) this.f$2;
                Playlist playlist = (Playlist) this.f$0;
                MenuBuilder.item$default(LinkRow, "Rename…", "pencil", false, false, false, new MenusKt$$ExternalSyntheticLambda0(playlist, 10, mutableState), 28);
                MenuBuilder.item$default(LinkRow, "Delete Playlist", "trash", true, false, false, new BrowseViewsKt$PlaylistsView$2$2$1$2$$ExternalSyntheticLambda0((MediaLibrary) this.f$1, playlist, i3), 24);
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                ((PlayerController) this.f$2).play(((Integer) obj).intValue(), "Possible Duplicates", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{((Track) this.f$0).id, ((Track) this.f$1).id}));
                Haptics.perform(1);
                return Unit.INSTANCE;
            case 7:
                DuplicateAnswer it = (DuplicateAnswer) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                MutableState mutableState2 = (MutableState) this.f$2;
                boolean booleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                MediaLibrary mediaLibrary = (MediaLibrary) this.f$1;
                DuplicateQuestion duplicateQuestion = (DuplicateQuestion) this.f$0;
                DuplicateMemory duplicateMemory = mediaLibrary.getDuplicateMemory();
                DuplicateMemory copy$default = DuplicateMemory.copy$default(duplicateMemory, false, MapsKt__MapsKt.plus(duplicateMemory.pairs, new Pair(duplicateQuestion.id, it)), null, null, null, 29);
                if (booleanValue) {
                    copy$default = DuplicateMemory.copy$default(copy$default, false, null, MapsKt__MapsKt.plus(copy$default.rules, new Pair(duplicateQuestion.doubt.name(), it)), null, null, 27);
                }
                mediaLibrary.setDuplicateMemory(copy$default);
                mediaLibrary.saveDuplicates();
                mediaLibrary.reconcileDuplicates();
                mediaLibrary.save();
                mutableState2.setValue(Boolean.FALSE);
                Haptics.perform(4);
                return Unit.INSTANCE;
            case 8:
                LazyListIntervalContent LazyRow = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
                List list2 = (List) ((State) this.f$0).getValue();
                LazyRow.items(list2.size(), new Latch$await$2$2(new ID3TagWriter$$ExternalSyntheticLambda3(i), 20, list2), new Latch$await$2$2(new ID3TagWriter$$ExternalSyntheticLambda3(19), 21, list2), new ComposableLambdaImpl(-632812321, new ListsKt$sectionItems$$inlined$itemsIndexed$3(list2, (PlayerController) this.f$1, (Theme) this.f$2, i2), true));
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                final MutableState mutableState3 = (MutableState) this.f$2;
                final TabLifecycleOwner tabLifecycleOwner = (TabLifecycleOwner) this.f$1;
                final LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f$0;
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda17
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        TabLifecycleOwner.this.follow(lifecycleOwner.getLifecycle().getCurrentState(), ((Boolean) mutableState3.getValue()).booleanValue());
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(lifecycleOwner, 0, lifecycleEventObserver);
            case OffsetKt.Left /* 10 */:
                String typed = (String) obj;
                Intrinsics.checkNotNullParameter(typed, "typed");
                String obj2 = StringsKt.trim(typed).toString();
                if (obj2.length() > 0) {
                    MediaLibrary mediaLibrary2 = (MediaLibrary) this.f$0;
                    List list3 = (List) this.f$1;
                    mediaLibrary2.createPlaylist(obj2, list3);
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                    Toasts.show(2500L, "Added " + list3.size() + " song" + (list3.size() == 1 ? "" : "s") + " to “" + obj2 + "”", "text.badge.plus");
                    ((SongSelection) this.f$2).end();
                }
                return Unit.INSTANCE;
            case 11:
                MenuBuilder MenuButton = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                MediaLibrary mediaLibrary3 = (MediaLibrary) this.f$0;
                FolderRoot folderRoot = (FolderRoot) this.f$1;
                MenuBuilder.item$default(MenuButton, "Rescan", "arrow.clockwise", false, false, false, new ScrollerKt$$ExternalSyntheticLambda0(mediaLibrary3, i2, folderRoot), 28);
                MenuBuilder.item$default(MenuButton, "Remove from Library", "trash", true, false, false, new SettingsEntryKt$$ExternalSyntheticLambda50((Function1) this.f$2, folderRoot, 2), 24);
                return Unit.INSTANCE;
            case 12:
                AutoTagModel autoTagModel = (AutoTagModel) this.f$1;
                ContextScope contextScope = (ContextScope) this.f$0;
                LookupSource lookupSource = (LookupSource) this.f$2;
                Boolean bool = (Boolean) obj;
                boolean booleanValue2 = bool.booleanValue();
                autoTagModel.getClass();
                if (autoTagModel.isOn(lookupSource) != booleanValue2) {
                    int ordinal = lookupSource.ordinal();
                    if (ordinal == 0) {
                        autoTagModel.useITunes$delegate.setValue(bool);
                    } else if (ordinal == 1) {
                        autoTagModel.useDeezer$delegate.setValue(bool);
                    } else {
                        if (ordinal != 2) {
                            throw new HttpException();
                        }
                        autoTagModel.useMusicBrainz$delegate.setValue(bool);
                    }
                    CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = LookupPrefs.read;
                    String key = "lookup.source." + lookupSource.name();
                    Intrinsics.checkNotNullParameter(key, "key");
                    LookupPrefs.write.invoke(key, bool);
                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = LookupPrefs.changes;
                    parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                    if ((((OnlineTagLookup.SongResults) autoTagModel.outcome$delegate.getValue()) != null || Intrinsics.areEqual((LookupPhase) autoTagModel.phase$delegate.getValue(), LookupPhase.Searching.INSTANCE)) && autoTagModel.getTrimmedQuery().length() > 0) {
                        autoTagModel.runSearch(contextScope);
                    }
                }
                return Unit.INSTANCE;
            case 13:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    Context context = (Context) this.f$2;
                    Intrinsics.checkNotNull(context);
                    TagEditorModel tagEditorModel = (TagEditorModel) this.f$1;
                    tagEditorModel.getClass();
                    ContextScope contextScope2 = (ContextScope) this.f$0;
                    tagEditorModel.isLoadingCover$delegate.setValue(Boolean.TRUE);
                    tagEditorModel.setCoverMessage(null);
                    JobKt.launch$default(contextScope2, null, null, new TagEditorModel$loadPhoto$1(context, uri, tagEditorModel, null), 3);
                }
                return Unit.INSTANCE;
            case 14:
                long longValue = ((Long) obj).longValue();
                Ref$LongRef ref$LongRef = (Ref$LongRef) this.f$0;
                long j = longValue - ref$LongRef.element;
                if (j >= 15000000) {
                    long min = Math.min(j, 100000000L);
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) this.f$1;
                    parcelableSnapshotMutableFloatState.setFloatValue((((min / 1.0E9f) * 36.0f) + parcelableSnapshotMutableFloatState.getFloatValue()) % 360.0f);
                    ArtworkAnchor artworkAnchor = (ArtworkAnchor) this.f$2;
                    if (artworkAnchor != null) {
                        artworkAnchor.rotation = parcelableSnapshotMutableFloatState.getFloatValue();
                    }
                    ref$LongRef.element = longValue;
                }
                return Unit.INSTANCE;
            default:
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 item = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
                Intrinsics.checkNotNullParameter(item, "item");
                long m761getOffsetnOccac = item.m761getOffsetnOccac();
                Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(TsUtil.Offset((int) (m761getOffsetnOccac >> 32), (int) (m761getOffsetnOccac & 4294967295L)), IntSizeKt.m587toSizeozmzZPI(item.m762getSizeYbymL2g()));
                ReorderableLazyListState reorderableLazyListState = (ReorderableLazyListState) this.f$0;
                if (((Boolean) reorderableLazyListState.shouldItemMove.invoke((Rect) this.f$1, m585Recttz77jQw)).booleanValue() && reorderableLazyListState.reorderableKeys.contains(item.$this_toLazyCollectionItemInfo.key) && ((Boolean) ((Function1) this.f$2).invoke(item)).booleanValue()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
        }
    }

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda8(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda8(Object obj, ContextScope contextScope, Object obj2, int i) {
        this.$r8$classId = i;
        this.f$1 = obj;
        this.f$0 = contextScope;
        this.f$2 = obj2;
    }
}
