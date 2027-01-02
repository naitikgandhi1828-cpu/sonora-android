package com.sonora.player.tags;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.graphics.Color;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.SongsDeleteInfo;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.settings.EQBandType;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.ui.browse.BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1;
import com.sonora.player.ui.browse.FileDeletion;
import com.sonora.player.ui.browse.RootViewKt;
import com.sonora.player.ui.browse.RootViewKt$RootView$6$1$1;
import com.sonora.player.ui.browse.SelectionDialogs;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt$$ExternalSyntheticLambda15;
import com.sonora.player.ui.browse.SongSelectionKt$SelectionDialogsHost$2$1$1$1;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenuBuilder$picker$1;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.dsp.DSPHomeViewKt$ReverbCard$2;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda9;
import com.sonora.player.ui.settings.ComposableSingletons$ThemePickerViewKt;
import java.io.File;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final /* synthetic */ class MP4TagWriter$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ MP4TagWriter$$ExternalSyntheticLambda0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        int i = 4;
        int i2 = 7;
        Object obj2 = null;
        int i3 = 1;
        int i4 = 0;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.f$0;
        Object obj4 = this.f$3;
        Object obj5 = this.f$2;
        Object obj6 = this.f$1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MP4TagWriter$Layout mP4TagWriter$Layout = (MP4TagWriter$Layout) obj6;
                ArrayList arrayList = (ArrayList) obj5;
                byte[] bArr = (byte[]) obj4;
                OutputStream out = (OutputStream) obj;
                Intrinsics.checkNotNullParameter(out, "out");
                RandomAccessFile randomAccessFile = new RandomAccessFile((File) obj3, "r");
                Atom atom = mP4TagWriter$Layout.moov;
                try {
                    BytesKt.copyPatched(randomAccessFile, 0L, atom.start, out, arrayList);
                    out.write(bArr);
                    BytesKt.copyPatched(randomAccessFile, atom.getEnd() + mP4TagWriter$Layout.freeAfterMoov, mP4TagWriter$Layout.fileLength, out, arrayList);
                    CloseableKt.closeFinally(randomAccessFile, null);
                    return unit;
                } finally {
                }
            case 1:
                MenuBuilder LinkRow = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(LinkRow, "$this$LinkRow");
                PlayerController playerController = (PlayerController) obj6;
                FolderNode folderNode = (FolderNode) obj3;
                MenuBuilder.item$default(LinkRow, "Play Folder", "play.fill", false, false, false, new BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1(playerController, folderNode, 3), 28);
                MenuBuilder.item$default(LinkRow, "Add to Queue", "text.append", false, false, false, new BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1(playerController, folderNode, i), 28);
                if (folderNode.path.length() <= 0 && (str = folderNode.rootId) != null) {
                    Iterator it = ((MediaLibrary) obj5).getRoots().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(((FolderRoot) next).id, str)) {
                                obj2 = next;
                            }
                        }
                    }
                    obj2 = (FolderRoot) obj2;
                }
                if (obj2 != null) {
                    LinkRow.divider();
                    MenuBuilder.item$default(LinkRow, "Remove from Library", "trash", true, false, false, new MenusKt$$ExternalSyntheticLambda0(obj2, i2, (MutableState) obj4), 24);
                }
                return unit;
            case 2:
                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) ((State) obj3).getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(11), new ComposableLambdaImpl(33427410, new DSPHomeViewKt$ReverbCard$2((MediaLibrary) obj6, (Navigator) obj5, (MutableState) obj4, i3), true));
                return unit;
            case 3:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                List list = RootViewKt.tabs;
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) obj5;
                if (intValue == parcelableSnapshotMutableIntState.getIntValue()) {
                    ((Navigator) ((List) obj3).get(intValue)).stack.clear();
                } else {
                    ((FocusOwnerImpl) ((FocusOwner) obj6)).m256clearFocusI7lrPNg(8, false, true);
                    MutableState mutableState = (MutableState) obj4;
                    if (!((List) mutableState.getValue()).contains(num)) {
                        mutableState.setValue(CollectionsKt.plus(num, (List) mutableState.getValue()));
                    }
                    parcelableSnapshotMutableIntState.setIntValue(intValue);
                }
                return unit;
            case 4:
                MenuBuilder MenuButton = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                MediaLibrary mediaLibrary = (MediaLibrary) obj3;
                SnapshotStateList snapshotStateList = mediaLibrary.playlists;
                Iterator it2 = CollectionsKt.toList(snapshotStateList).iterator();
                while (true) {
                    SongSelection songSelection = (SongSelection) obj6;
                    Function0 function0 = (Function0) obj5;
                    if (!it2.hasNext()) {
                        if (!snapshotStateList.isEmpty()) {
                            MenuButton.divider();
                        }
                        MenuBuilder.item$default(MenuButton, "New Playlist…", "plus", false, false, false, new SongSelectionKt$$ExternalSyntheticLambda15((SelectionDialogs) obj4, songSelection, function0, 2), 28);
                        return unit;
                    }
                    Playlist playlist = (Playlist) it2.next();
                    MenuBuilder.item$default(MenuButton, playlist.name, null, false, false, false, new SheetsKt$$ExternalSyntheticLambda1(mediaLibrary, playlist, songSelection, function0, 3), 30);
                }
            case OffsetKt.Right /* 5 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (((SongsDeleteInfo) obj3).fileCount > 0) {
                    ((SongSelection) obj6).end();
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = FileDeletion.running$delegate;
                    FileDeletion.start("Delete Songs", false, new SongSelectionKt$SelectionDialogsHost$2$1$1$1((MediaLibrary) obj5, (List) obj4, booleanValue, null));
                }
                return unit;
            case OffsetKt.End /* 6 */:
                MenuBuilder MenuPickerLabel = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuPickerLabel, "$this$MenuPickerLabel");
                EnumEntriesList enumEntriesList = EQBandType.$ENTRIES;
                enumEntriesList.getClass();
                UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                while (iterator.hasNext()) {
                    EQBandType eQBandType = (EQBandType) iterator.next();
                    MenuBuilder.item$default(MenuPickerLabel, eQBandType.label, null, false, false, eQBandType == ((EQBand) obj3).type, new SheetsKt$$ExternalSyntheticLambda1((AppSettings) obj6, (Integer) obj5, (Function0) obj4, eQBandType, 6), 14);
                }
                return unit;
            case 7:
                MenuBuilder MenuButton2 = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton2, "$this$MenuButton");
                PlayerController playerController2 = (PlayerController) obj6;
                MenuBuilder.item$default(MenuButton2, "Clear Queue", "trash", true, false, false, new QueueViewKt$$ExternalSyntheticLambda8(playerController2, (Function0) obj5, i4), 24);
                MenuBuilder.item$default(MenuButton2, "Save as Playlist", "text.badge.plus", false, false, false, new QueueViewKt$$ExternalSyntheticLambda9(playerController2, (MediaLibrary) obj4, i4), 28);
                MenuButton2.divider();
                EnumEntriesList enumEntriesList2 = ShuffleMode.$ENTRIES;
                AppSettings appSettings = (AppSettings) obj3;
                ShuffleMode shuffleMode = appSettings.getShuffleMode();
                JsonObject$$ExternalSyntheticLambda0 jsonObject$$ExternalSyntheticLambda0 = new JsonObject$$ExternalSyntheticLambda0(6);
                QueueViewKt$$ExternalSyntheticLambda11 queueViewKt$$ExternalSyntheticLambda11 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings, i4);
                MenuBuilder$picker$1 menuBuilder$picker$1 = MenuBuilder$picker$1.INSTANCE;
                MenuButton2.picker("Shuffle", enumEntriesList2, shuffleMode, false, null, menuBuilder$picker$1, jsonObject$$ExternalSyntheticLambda0, queueViewKt$$ExternalSyntheticLambda11);
                MenuButton2.picker("Repeat", RepeatMode.$ENTRIES, appSettings.getRepeatMode(), false, null, menuBuilder$picker$1, new JsonObject$$ExternalSyntheticLambda0(7), new QueueViewKt$$ExternalSyntheticLambda11(appSettings, 5));
                return unit;
            default:
                LazyListIntervalContent ThemedList2 = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(ThemedList2, "$this$ThemedList");
                ListsKt.section$default(ThemedList2, "Accent", "Replaces the theme's highlight colour everywhere. With \"Tint player from album art\" on, the Now Playing screen still follows the cover.", "accent", new ComposableLambdaImpl(-2100439314, new RootViewKt$RootView$6$1$1((Color) obj3, (ThemeManager) obj6, (MutableState) obj5, (MutableState) obj4), true), 8);
                ListsKt.section$default(ThemedList2, "Dark", null, "dark", ComposableSingletons$ThemePickerViewKt.f60lambda1, 10);
                ListsKt.section$default(ThemedList2, "Light", null, "light", ComposableSingletons$ThemePickerViewKt.f61lambda2, 10);
                return unit;
        }
    }
}
