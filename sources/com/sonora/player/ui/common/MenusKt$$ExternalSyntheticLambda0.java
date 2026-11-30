package com.sonora.player.ui.common;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.AndroidClipboardManager;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.text.AnnotatedString;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveIndex;
import com.sonora.player.drive.DriveSyncedFolder;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.DuplicateDoubt;
import com.sonora.player.library.DuplicateMemory;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.GenreGroup;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.settings.ReverbPreset;
import com.sonora.player.settings.SpatialPreset;
import com.sonora.player.settings.StudioReverbPreset;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.browse.BrowseLogic;
import com.sonora.player.ui.browse.BrowseViewsKt$GenresView$1$1$1$2$2;
import com.sonora.player.ui.browse.BrowseViewsKt$PlaylistsView$2$2$1$2$2$3;
import com.sonora.player.ui.browse.LibraryHomeViewKt$BrowseGrid$1$1$1$1$1;
import com.sonora.player.ui.browse.MergedGroup;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.TrackEntry;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.tags.TagEditTarget;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda0(AlertButton alertButton, Function0 function0) {
        this.$r8$classId = 17;
        this.f$1 = alertButton;
        this.f$0 = function0;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object createFailure;
        Object createFailure2;
        Object createFailure3;
        Function0 function0;
        int i = 0;
        int i2 = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Function0) this.f$0).invoke();
                ((MenuItem) this.f$1).onClick.invoke();
                return Unit.INSTANCE;
            case 1:
                try {
                    createFailure = ((Context) this.f$0).getContentResolver().openInputStream((Uri) this.f$1);
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                return (InputStream) (createFailure instanceof Result.Failure ? null : createFailure);
            case 2:
                return ((MediaLibrary) this.f$0).tracks(((FolderNode) this.f$1).trackIds);
            case 3:
                MediaLibrary mediaLibrary = (MediaLibrary) this.f$0;
                ArrayList tracks = mediaLibrary.tracks(((AlbumGroup) this.f$1).trackIds);
                ArrayList arrayList = new ArrayList();
                Iterator it = tracks.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String id = ((Track) next).id;
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (!mediaLibrary.keeperOfHidden.containsKey(id)) {
                        arrayList.add(next);
                    }
                }
                return BrowseLogic.sorted(arrayList, TrackSort.trackNumber, true, new ID3TagWriter$$ExternalSyntheticLambda3(14));
            case 4:
                List list = (List) ((State) this.f$0).getValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Track) it2.next()).id);
                }
                if (!arrayList2.isEmpty()) {
                    ((MutableState) this.f$1).setValue(new TagEditTarget(arrayList2));
                }
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                PlayerController playerController = (PlayerController) this.f$0;
                AlbumGroup album = (AlbumGroup) this.f$1;
                Intrinsics.checkNotNullParameter(album, "album");
                List sortedWith = CollectionsKt.sortedWith(playerController.library.tracks(album.trackIds), TrackSort.trackNumber.comparator(true));
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
                Iterator it3 = sortedWith.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Track) it3.next()).id);
                }
                playerController.play(0, album.title, arrayList3);
                Haptics.perform(1);
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                ((Navigator) this.f$0).push(new ComposableLambdaImpl(1979479334, new LibraryHomeViewKt$BrowseGrid$1$1$1$1$1((FolderNode) this.f$1, i2), true));
                return Unit.INSTANCE;
            case 7:
                ((MutableState) this.f$1).setValue((FolderRoot) this.f$0);
                return Unit.INSTANCE;
            case 8:
                ((Navigator) this.f$0).push(new ComposableLambdaImpl(-1482711309, new BrowseViewsKt$GenresView$1$1$1$2$2((GenreGroup) this.f$1, i2), true));
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                ((Navigator) this.f$0).push(new ComposableLambdaImpl(954374153, new BrowseViewsKt$PlaylistsView$2$2$1$2$2$3((Playlist) this.f$1, i2), true));
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                ((MutableState) this.f$1).setValue((Playlist) this.f$0);
                return Unit.INSTANCE;
            case 11:
                List list2 = (List) ((State) this.f$1).getValue();
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((TrackEntry) it4.next()).track.id);
                }
                ((PlayerController) this.f$0).enqueue(arrayList4, false);
                return Unit.INSTANCE;
            case 12:
                ((MutableState) this.f$1).setValue(((MergedGroup) this.f$0).keeper.id);
                return Unit.INSTANCE;
            case 13:
                MediaLibrary mediaLibrary2 = (MediaLibrary) this.f$0;
                DuplicateDoubt doubt = (DuplicateDoubt) this.f$1;
                Intrinsics.checkNotNullParameter(doubt, "doubt");
                if (mediaLibrary2.getDuplicateMemory().rules.get(doubt.name()) != null) {
                    mediaLibrary2.setDuplicateMemory(DuplicateMemory.copy$default(mediaLibrary2.getDuplicateMemory(), false, null, MapsKt__MapsKt.minus(doubt.name(), mediaLibrary2.getDuplicateMemory().rules), null, null, 27));
                    mediaLibrary2.saveDuplicates();
                    mediaLibrary2.reconcileDuplicates();
                    mediaLibrary2.save();
                }
                return Unit.INSTANCE;
            case 14:
                MediaLibrary mediaLibrary3 = (MediaLibrary) this.f$0;
                return new Triple(Boolean.valueOf(mediaLibrary3.getDuplicateQuestions().isEmpty()), Boolean.valueOf(mediaLibrary3.isScanning()), Boolean.valueOf(((PlayerTransition) this.f$1).isShown()));
            case OffsetKt.Horizontal /* 15 */:
                ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) this.f$0;
                Context context = (Context) this.f$1;
                Object obj = Unit.INSTANCE;
                try {
                    Intrinsics.checkNotNullParameter(context, "context");
                    managedActivityResultLauncher.launch(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + context.getPackageName())));
                    createFailure2 = obj;
                } catch (Throwable th2) {
                    createFailure2 = ResultKt.createFailure(th2);
                }
                if (createFailure2 instanceof Result.Failure) {
                    try {
                        managedActivityResultLauncher.launch(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
                        createFailure3 = obj;
                    } catch (Throwable th3) {
                        createFailure3 = ResultKt.createFailure(th3);
                    }
                    if (createFailure3 instanceof Result.Failure) {
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                        Toasts.show(6000L, "Open Android's Settings › Apps › Special app access › All files access and allow Sonora.", "exclamationmark.triangle");
                    }
                }
                return obj;
            case 16:
                MutableState mutableState = (MutableState) this.f$1;
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    Boolean bool = Boolean.FALSE;
                    mutableState.setValue(bool);
                    Function1 function1 = (Function1) this.f$0;
                    if (function1 != null) {
                        function1.invoke(bool);
                    }
                }
                return Unit.INSTANCE;
            case 17:
                AlertButton alertButton = (AlertButton) this.f$1;
                if (alertButton != null && (function0 = alertButton.onClick) != null) {
                    function0.invoke();
                }
                ((Function0) this.f$0).invoke();
                return Unit.INSTANCE;
            case 18:
                Haptics.perform(1);
                Function0 function02 = (Function0) this.f$0;
                if (function02 != null) {
                    function02.invoke();
                } else {
                    ((MutableState) this.f$1).setValue(Boolean.TRUE);
                }
                return Unit.INSTANCE;
            case 19:
                ((QueueModel$$ExternalSyntheticLambda2) this.f$0).invoke(((MenuSubmenu) this.f$1).label);
                return Unit.INSTANCE;
            case 20:
                MutableState mutableState2 = (MutableState) this.f$1;
                mutableState2.setValue(CollectionsKt.take((List) mutableState2.getValue(), ((Ref$IntRef) this.f$0).element - 1));
                return Unit.INSTANCE;
            case 21:
                Function0 function03 = (Function0) this.f$0;
                if (function03 != null) {
                    function03.invoke();
                }
                ((Function0) this.f$1).invoke();
                return Unit.INSTANCE;
            case 22:
                ((AndroidClipboardManager) ((ClipboardManager) this.f$0)).setText(new AnnotatedString((String) this.f$1, null, 6));
                Haptics.perform(4);
                if (Build.VERSION.SDK_INT < 33) {
                    Toasts.show(2500L, "Copied", "checkmark");
                }
                return Unit.INSTANCE;
            case 23:
                GoogleDriveManager googleDriveManager = (GoogleDriveManager) this.f$0;
                Iterator it5 = googleDriveManager.getSyncedFolders().iterator();
                int i3 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i3 = -1;
                    } else if (!Intrinsics.areEqual(((DriveSyncedFolder) it5.next()).id, ((DriveSyncedFolder) this.f$1).id)) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    List listOf = Dimension.listOf(Integer.valueOf(i3));
                    DriveIndex driveIndex = googleDriveManager.index;
                    driveIndex.getClass();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : listOf) {
                        int intValue = ((Number) obj2).intValue();
                        if (intValue >= 0 && intValue < driveIndex.syncedFolders.size()) {
                            arrayList5.add(obj2);
                        }
                    }
                    Set set = CollectionsKt.toSet(arrayList5);
                    if (!set.isEmpty()) {
                        List list3 = driveIndex.syncedFolders;
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : list3) {
                            int i4 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            if (!set.contains(Integer.valueOf(i))) {
                                arrayList6.add(obj3);
                            }
                            i = i4;
                        }
                        driveIndex.syncedFolders = arrayList6;
                        driveIndex.save();
                        googleDriveManager.publishIndex();
                    }
                }
                return Unit.INSTANCE;
            case 24:
                AppSettings appSettings = (AppSettings) this.f$0;
                appSettings.apply((ReverbPreset) this.f$1);
                appSettings.setReverbEnabled(true);
                Haptics.perform(4);
                return Unit.INSTANCE;
            case 25:
                ((AppSettings) this.f$0).replayGainMode$delegate.setValue(AppSettings.$$delegatedProperties[17], (ReplayGainMode) this.f$1);
                return Unit.INSTANCE;
            case 26:
                AppSettings appSettings2 = (AppSettings) this.f$0;
                appSettings2.applySpatialPreset((SpatialPreset) this.f$1);
                appSettings2.spatialEnabled$delegate.setValue(AppSettings.$$delegatedProperties[62], Boolean.TRUE);
                Haptics.perform(4);
                return Unit.INSTANCE;
            case 27:
                EQPreset eQPreset = (EQPreset) this.f$1;
                AppSettings appSettings3 = (AppSettings) this.f$0;
                String name = eQPreset.name;
                Intrinsics.checkNotNullParameter(name, "name");
                List userPresets = appSettings3.getUserPresets();
                ArrayList arrayList7 = new ArrayList();
                for (Object obj4 : userPresets) {
                    if (!Intrinsics.areEqual(((EQPreset) obj4).name, name)) {
                        arrayList7.add(obj4);
                    }
                }
                appSettings3.userPresets$delegate.setValue(AppSettings.$$delegatedProperties[28], arrayList7);
                if (Intrinsics.areEqual(appSettings3.getSelectedPresetName(), name)) {
                    appSettings3.setSelectedPresetName("Flat");
                }
                return Unit.INSTANCE;
            case 28:
                AppSettings appSettings4 = (AppSettings) this.f$0;
                appSettings4.apply((StudioReverbPreset) this.f$1);
                appSettings4.setReverbEnabled(true);
                Haptics.perform(4);
                return Unit.INSTANCE;
            default:
                ((MutableState) this.f$1).setValue(new TagEditTarget(Dimension.listOf(((Track) this.f$0).id)));
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }
}
