package com.sonora.player.ui.drive;

import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* renamed from: com.sonora.player.ui.drive.ComposableSingletons$GoogleDriveViewKt$lambda-2$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$GoogleDriveViewKt$lambda2$1 implements Function2 {
    public static final ComposableSingletons$GoogleDriveViewKt$lambda2$1 INSTANCE = new ComposableSingletons$GoogleDriveViewKt$lambda2$1(0);
    public static final ComposableSingletons$GoogleDriveViewKt$lambda2$1 INSTANCE$1 = new ComposableSingletons$GoogleDriveViewKt$lambda2$1(1);
    public static final ComposableSingletons$GoogleDriveViewKt$lambda2$1 INSTANCE$2 = new ComposableSingletons$GoogleDriveViewKt$lambda2$1(2);
    public static final ComposableSingletons$GoogleDriveViewKt$lambda2$1 INSTANCE$3 = new ComposableSingletons$GoogleDriveViewKt$lambda2$1(3);
    public static final ComposableSingletons$GoogleDriveViewKt$lambda2$1 INSTANCE$4 = new ComposableSingletons$GoogleDriveViewKt$lambda2$1(4);
    public static final ComposableSingletons$GoogleDriveViewKt$lambda2$1 INSTANCE$5 = new ComposableSingletons$GoogleDriveViewKt$lambda2$1(5);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$GoogleDriveViewKt$lambda2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ImageLoaders.AccountRows(0, composerImpl);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    DriveFolderRef.Companion.getClass();
                    Okio.DriveBrowserView(DriveFolderRef.myDrive, composerImpl2, 0);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    DriveFolderRef.Companion.getClass();
                    Okio.DriveBrowserView(DriveFolderRef.sharedWithMe, composerImpl3, 0);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    ImageLoaders.SetupRows(0, composerImpl4);
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ImageLoaders.ConnectRows(0, composerImpl5);
                }
                break;
            default:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    ImageLoaders.ProblemRows(0, composerImpl6);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
