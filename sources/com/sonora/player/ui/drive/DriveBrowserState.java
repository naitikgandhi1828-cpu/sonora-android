package com.sonora.player.ui.drive;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.drive.GoogleDriveManager$listing$2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveBrowserState {
    public final GoogleDriveManager drive;
    public final DriveFolderRef folder;
    public final ParcelableSnapshotMutableState hasLoaded$delegate;
    public final ParcelableSnapshotMutableState isLoading$delegate;
    public final ParcelableSnapshotMutableState items$delegate;
    public final ParcelableSnapshotMutableState loadError$delegate;

    public DriveBrowserState(DriveFolderRef folder, GoogleDriveManager googleDriveManager) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        this.folder = folder;
        this.drive = googleDriveManager;
        List list = (List) googleDriveManager.listingCache.get(folder.id);
        List list2 = list == null ? EmptyList.INSTANCE : list;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.items$delegate = AnchoredGroupPath.mutableStateOf(list2, neverEqualPolicy);
        this.isLoading$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        this.hasLoaded$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(list != null), neverEqualPolicy);
        this.loadError$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(8:5|6|7|(1:(2:10|11)(2:18|19))(5:20|(2:22|(2:24|25))|26|27|(1:29))|12|13|14|15))|7|(0)(0)|12|13|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0031, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b9, code lost:
    
        throw r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x002f, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
    
        r10 = com.sonora.player.drive.DriveError.$r8$clinit;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
    
        if (coil.util.Bitmaps.isCancellation(r9) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        r8.loadError$delegate.setValue(coil.util.Bitmaps.message(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b3, code lost:
    
        r9 = java.lang.Boolean.FALSE;
        r8 = r8.isLoading$delegate;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object load(boolean z, ContinuationImpl continuationImpl) {
        DriveBrowserState$load$1 driveBrowserState$load$1;
        int i;
        try {
            if (continuationImpl instanceof DriveBrowserState$load$1) {
                driveBrowserState$load$1 = (DriveBrowserState$load$1) continuationImpl;
                int i2 = driveBrowserState$load$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    driveBrowserState$load$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = driveBrowserState$load$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = driveBrowserState$load$1.label;
                    Unit unit = Unit.INSTANCE;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        GoogleDriveManager googleDriveManager = this.drive;
                        DriveFolderRef folder = this.folder;
                        if (!z) {
                            Intrinsics.checkNotNullParameter(folder, "folder");
                            List list = (List) googleDriveManager.listingCache.get(folder.id);
                            if (list != null) {
                                this.items$delegate.setValue(list);
                                this.hasLoaded$delegate.setValue(Boolean.TRUE);
                                this.loadError$delegate.setValue(null);
                                return unit;
                            }
                        }
                        this.isLoading$delegate.setValue(Boolean.TRUE);
                        driveBrowserState$load$1.L$0 = this;
                        driveBrowserState$load$1.label = 1;
                        obj = googleDriveManager.onMain(new GoogleDriveManager$listing$2(z, googleDriveManager, folder, null), driveBrowserState$load$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = driveBrowserState$load$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    List list2 = (List) obj;
                    this.getClass();
                    Intrinsics.checkNotNullParameter(list2, "<set-?>");
                    this.items$delegate.setValue(list2);
                    this.hasLoaded$delegate.setValue(Boolean.TRUE);
                    this.loadError$delegate.setValue(null);
                    Boolean bool = Boolean.FALSE;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.isLoading$delegate;
                    parcelableSnapshotMutableState.setValue(bool);
                    return unit;
                }
            }
            if (i != 0) {
            }
            List list22 = (List) obj;
            this.getClass();
            Intrinsics.checkNotNullParameter(list22, "<set-?>");
            this.items$delegate.setValue(list22);
            this.hasLoaded$delegate.setValue(Boolean.TRUE);
            this.loadError$delegate.setValue(null);
            Boolean bool2 = Boolean.FALSE;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.isLoading$delegate;
            parcelableSnapshotMutableState2.setValue(bool2);
            return unit;
        } catch (Throwable th) {
            this.isLoading$delegate.setValue(Boolean.FALSE);
            throw th;
        }
        driveBrowserState$load$1 = new DriveBrowserState$load$1(this, continuationImpl);
        Object obj2 = driveBrowserState$load$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = driveBrowserState$load$1.label;
        Unit unit2 = Unit.INSTANCE;
    }
}
