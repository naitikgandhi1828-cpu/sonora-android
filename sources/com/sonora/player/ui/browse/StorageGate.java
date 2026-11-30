package com.sonora.player.ui.browse;

import android.os.Environment;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.App;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.drive.GoogleDriveManager$connect$2;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$importDocumentsFolder$2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class StorageGate {
    public static final StorageGate INSTANCE = new StorageGate();
    public static final ParcelableSnapshotMutableState granted$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(check()), NeverEqualPolicy.INSTANCE$3);

    public static boolean check() {
        Object createFailure;
        boolean isExternalStorageManager;
        try {
            isExternalStorageManager = Environment.isExternalStorageManager();
            createFailure = Boolean.valueOf(isExternalStorageManager);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj;
        }
        return ((Boolean) createFailure).booleanValue();
    }

    public static boolean getGranted() {
        return ((Boolean) granted$delegate.getValue()).booleanValue();
    }

    public static void refresh() {
        boolean check = check();
        boolean granted = getGranted();
        granted$delegate.setValue(Boolean.valueOf(check));
        if (!check || granted) {
            return;
        }
        JobKt.launch$default(App.scope, null, null, new StorageGate$refresh$1(2, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncSonoraFolder(ContinuationImpl continuationImpl) {
        StorageGate$syncSonoraFolder$1 storageGate$syncSonoraFolder$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Unit unit;
        MediaLibrary library;
        Object onMain;
        if (continuationImpl instanceof StorageGate$syncSonoraFolder$1) {
            storageGate$syncSonoraFolder$1 = (StorageGate$syncSonoraFolder$1) continuationImpl;
            int i2 = storageGate$syncSonoraFolder$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                storageGate$syncSonoraFolder$1.label = i2 - Integer.MIN_VALUE;
                Object obj = storageGate$syncSonoraFolder$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = storageGate$syncSonoraFolder$1.label;
                unit = Unit.INSTANCE;
                Continuation continuation = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!check()) {
                        return unit;
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    StorageGate$syncSonoraFolder$2 storageGate$syncSonoraFolder$2 = new StorageGate$syncSonoraFolder$2(2, null);
                    storageGate$syncSonoraFolder$1.label = 1;
                    if (JobKt.withContext(defaultIoScheduler, storageGate$syncSonoraFolder$2, storageGate$syncSonoraFolder$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ResultKt.throwOnFailure(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        GoogleDriveManager drive = App.getDrive();
                        storageGate$syncSonoraFolder$1.label = 3;
                        onMain = drive.onMain(new GoogleDriveManager$connect$2(drive, continuation, 4), storageGate$syncSonoraFolder$1);
                        if (onMain != coroutineSingletons) {
                            onMain = unit;
                        }
                        return onMain == coroutineSingletons ? coroutineSingletons : unit;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                library = App.getLibrary();
                storageGate$syncSonoraFolder$1.label = 2;
                if (JobKt.withContext(library.env.main, new MediaLibrary$importDocumentsFolder$2(library, null), storageGate$syncSonoraFolder$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                GoogleDriveManager drive2 = App.getDrive();
                storageGate$syncSonoraFolder$1.label = 3;
                onMain = drive2.onMain(new GoogleDriveManager$connect$2(drive2, continuation, 4), storageGate$syncSonoraFolder$1);
                if (onMain != coroutineSingletons) {
                }
                if (onMain == coroutineSingletons) {
                }
            }
        }
        storageGate$syncSonoraFolder$1 = new StorageGate$syncSonoraFolder$1(this, continuationImpl);
        Object obj2 = storageGate$syncSonoraFolder$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = storageGate$syncSonoraFolder$1.label;
        unit = Unit.INSTANCE;
        Continuation continuation2 = null;
        if (i != 0) {
        }
        library = App.getLibrary();
        storageGate$syncSonoraFolder$1.label = 2;
        if (JobKt.withContext(library.env.main, new MediaLibrary$importDocumentsFolder$2(library, null), storageGate$syncSonoraFolder$1) == coroutineSingletons) {
        }
        GoogleDriveManager drive22 = App.getDrive();
        storageGate$syncSonoraFolder$1.label = 3;
        onMain = drive22.onMain(new GoogleDriveManager$connect$2(drive22, continuation2, 4), storageGate$syncSonoraFolder$1);
        if (onMain != coroutineSingletons) {
        }
        if (onMain == coroutineSingletons) {
        }
    }
}
