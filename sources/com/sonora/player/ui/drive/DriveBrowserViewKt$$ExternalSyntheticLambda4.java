package com.sonora.player.ui.drive;

import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.drive.GoogleDriveManager$startLooking$1;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class DriveBrowserViewKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ GoogleDriveManager f$0;
    public final /* synthetic */ DriveFolderRef f$1;

    public /* synthetic */ DriveBrowserViewKt$$ExternalSyntheticLambda4(GoogleDriveManager googleDriveManager, DriveFolderRef driveFolderRef, int i) {
        this.$r8$classId = i;
        this.f$0 = googleDriveManager;
        this.f$1 = driveFolderRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                GoogleDriveManager googleDriveManager = this.f$0;
                DriveFolderRef folder = this.f$1;
                Intrinsics.checkNotNullParameter(folder, "folder");
                if (folder.kind == DriveFolderRef.Kind.folder) {
                    googleDriveManager.prepareForNewAction();
                    googleDriveManager.look(new GoogleDriveManager$startLooking$1(Dimension.listOf(folder), googleDriveManager, false, false, null));
                }
                Haptics.perform(1);
                break;
            default:
                this.f$0.setSynced(this.f$1, !r0.isSynced(r7));
                Haptics.perform(4);
                break;
        }
        return Unit.INSTANCE;
    }
}
