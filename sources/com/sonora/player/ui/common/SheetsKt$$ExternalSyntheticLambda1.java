package com.sonora.player.ui.common;

import android.os.Environment;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.Color;
import coil.size.Dimension;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.drive.DriveItemState$NotDownloaded;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.drive.GoogleDriveManager$download$1;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.settings.EQBandType;
import com.sonora.player.ui.browse.LibraryHomeViewKt$LibraryHomeView$1$1$1$5$1$1;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.browse.StorageGate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class SheetsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ SheetsKt$$ExternalSyntheticLambda1(MutableState mutableState, MutableState mutableState2, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState3) {
        this.$r8$classId = 7;
        this.f$3 = mutableState;
        this.f$0 = mutableState2;
        this.f$1 = managedActivityResultLauncher;
        this.f$2 = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean isExternalStorageManager;
        Object createFailure;
        Object obj = this.f$2;
        Object obj2 = this.f$0;
        Object obj3 = this.f$3;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.f$1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                boolean[] zArr = (boolean[]) obj2;
                zArr[0] = true;
                SheetState sheetState = (SheetState) obj;
                JobKt.launch$default((ContextScope) obj4, null, null, new SheetsKt$ThemedSheet$dismiss$1$1$1(sheetState, zArr, null), 3).invokeOnCompletion(new QueueModel$$ExternalSyntheticLambda2(sheetState, 11, (MutableState) obj3));
                break;
            case 1:
                StorageGate storageGate = StorageGate.INSTANCE;
                StorageGate.refresh();
                if (!StorageGate.getGranted()) {
                    Dimension.LibraryHomeView$lambda$11((MutableState) obj, true);
                    break;
                } else {
                    JobKt.launch$default((ContextScope) obj4, null, null, new LibraryHomeViewKt$LibraryHomeView$1$1$1$5$1$1((MediaLibrary) obj2, (MutableState) obj3, null), 3);
                    break;
                }
            case 2:
                SongSelection songSelection = (SongSelection) obj;
                ArrayList SelectionBar$chosen = SongSelectionKt.SelectionBar$chosen(songSelection, (Function0) obj3);
                if (!SelectionBar$chosen.isEmpty()) {
                    PlayerController.play$default(2, (PlayerController) obj2, (String) obj4, SelectionBar$chosen);
                    Haptics.perform(1);
                    songSelection.end();
                    break;
                }
                break;
            case 3:
                SongSelection songSelection2 = (SongSelection) obj;
                ArrayList SelectionBar$chosen2 = SongSelectionKt.SelectionBar$chosen(songSelection2, (Function0) obj3);
                Playlist playlist = (Playlist) obj4;
                ((MediaLibrary) obj2).addToPlaylist(playlist.id, SelectionBar$chosen2);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                Toasts.show(2500L, "Added " + SelectionBar$chosen2.size() + " song" + (SelectionBar$chosen2.size() == 1 ? "" : "s") + " to “" + playlist.name + "”", "text.badge.plus");
                songSelection2.end();
                break;
            case 4:
                int i = Color.$r8$clinit;
                ((Function1) obj2).invoke(new Color(Contexts.hsb$default(((ParcelableSnapshotMutableFloatState) obj4).getFloatValue(), ((ParcelableSnapshotMutableFloatState) obj).getFloatValue(), ((ParcelableSnapshotMutableFloatState) obj3).getFloatValue())));
                break;
            case OffsetKt.Right /* 5 */:
                if (((Contexts) obj2).equals(DriveItemState$NotDownloaded.INSTANCE)) {
                    GoogleDriveManager googleDriveManager = (GoogleDriveManager) obj4;
                    DriveItem item = (DriveItem) obj;
                    Intrinsics.checkNotNullParameter(item, "item");
                    DriveFolderRef folder = (DriveFolderRef) obj3;
                    Intrinsics.checkNotNullParameter(folder, "folder");
                    if (!item.isFolder) {
                        googleDriveManager.prepareForNewAction();
                        googleDriveManager.look(new GoogleDriveManager$download$1(googleDriveManager, item, folder, null));
                    }
                    Haptics.perform(1);
                    break;
                }
                break;
            case OffsetKt.End /* 6 */:
                int intValue = ((Integer) obj4).intValue();
                AppSettings appSettings = (AppSettings) obj2;
                List eqBands = appSettings.getEqBands();
                if (intValue >= 0 && intValue < eqBands.size()) {
                    EQBand it = (EQBand) eqBands.get(intValue);
                    Intrinsics.checkNotNullParameter(it, "it");
                    EQBand copy$default = EQBand.copy$default(it, 0.0f, 0.0f, 0.0f, (EQBandType) obj3, false, 47);
                    if (!copy$default.equals(eqBands.get(intValue))) {
                        ArrayList mutableList = CollectionsKt.toMutableList((Collection) eqBands);
                        mutableList.set(intValue, copy$default);
                        appSettings.setEqBands(mutableList);
                    }
                }
                ((Function0) obj).invoke();
                break;
            default:
                ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) obj4;
                isExternalStorageManager = Environment.isExternalStorageManager();
                if (!isExternalStorageManager) {
                    ((MutableState) obj3).setValue(Boolean.FALSE);
                    ((MutableState) obj2).setValue(Boolean.TRUE);
                    break;
                } else {
                    try {
                        managedActivityResultLauncher.launch(null);
                        createFailure = unit;
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                    if (Result.m708exceptionOrNullimpl(createFailure) != null) {
                        ((MutableState) obj).setValue("This phone has no folder picker Sonora can open.");
                        break;
                    }
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ SheetsKt$$ExternalSyntheticLambda1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
    }

    public /* synthetic */ SheetsKt$$ExternalSyntheticLambda1(ContextScope contextScope, MediaLibrary mediaLibrary, MutableState mutableState, MutableState mutableState2) {
        this.$r8$classId = 1;
        this.f$1 = contextScope;
        this.f$0 = mediaLibrary;
        this.f$3 = mutableState;
        this.f$2 = mutableState2;
    }
}
