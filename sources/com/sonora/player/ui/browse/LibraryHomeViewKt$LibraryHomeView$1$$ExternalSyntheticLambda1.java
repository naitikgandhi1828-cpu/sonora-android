package com.sonora.player.ui.browse;

import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class LibraryHomeViewKt$LibraryHomeView$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ManagedActivityResultLauncher f$0;
    public final /* synthetic */ MutableState f$1;
    public final /* synthetic */ MutableState f$2;

    public /* synthetic */ LibraryHomeViewKt$LibraryHomeView$1$$ExternalSyntheticLambda1(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, int i) {
        this.$r8$classId = i;
        this.f$0 = managedActivityResultLauncher;
        this.f$1 = mutableState;
        this.f$2 = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object createFailure;
        Object obj = Unit.INSTANCE;
        MutableState mutableState = this.f$2;
        MutableState mutableState2 = this.f$1;
        ManagedActivityResultLauncher managedActivityResultLauncher = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Dimension.access$LibraryHomeView$showFolderPicker(managedActivityResultLauncher, mutableState2, mutableState);
                break;
            case 1:
                StorageGate storageGate = StorageGate.INSTANCE;
                StorageGate.refresh();
                if (!StorageGate.getGranted()) {
                    Dimension.LibraryHomeView$lambda$11(mutableState, true);
                    break;
                } else {
                    try {
                        managedActivityResultLauncher.launch(new String[]{"audio/*", "video/*", "application/ogg", "application/octet-stream"});
                        createFailure = obj;
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                    if (createFailure instanceof Result.Failure) {
                        mutableState2.setValue(new Pair("Add Files", "This phone has no file manager that can pick files."));
                        break;
                    }
                }
                break;
            default:
                Dimension.access$LibraryHomeView$showFolderPicker(managedActivityResultLauncher, mutableState2, mutableState);
                break;
        }
        return obj;
    }
}
