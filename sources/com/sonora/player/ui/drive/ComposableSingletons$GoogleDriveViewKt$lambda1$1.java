package com.sonora.player.ui.drive;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.sonora.player.ui.drive.ComposableSingletons$GoogleDriveViewKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$GoogleDriveViewKt$lambda1$1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposableSingletons$GoogleDriveViewKt$lambda1$1 INSTANCE$1 = new ComposableSingletons$GoogleDriveViewKt$lambda1$1(1);
    public static final ComposableSingletons$GoogleDriveViewKt$lambda1$1 INSTANCE = new ComposableSingletons$GoogleDriveViewKt$lambda1$1(0);

    public /* synthetic */ ComposableSingletons$GoogleDriveViewKt$lambda1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance ThemedScaffold = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ImageLoaders.DriveProgressBanner(0, composerImpl);
                }
                break;
            default:
                ColumnScopeInstance ThemedScaffold2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold2, "$this$ThemedScaffold");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ImageLoaders.DriveProgressBanner(0, composerImpl2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
