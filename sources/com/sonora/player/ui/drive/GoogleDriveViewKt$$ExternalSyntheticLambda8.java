package com.sonora.player.ui.drive;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class GoogleDriveViewKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ GoogleDriveManager f$0;

    public /* synthetic */ GoogleDriveViewKt$$ExternalSyntheticLambda8(GoogleDriveManager googleDriveManager, int i) {
        this.$r8$classId = i;
        this.f$0 = googleDriveManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                boolean booleanValue = bool.booleanValue();
                Haptics.perform(4);
                JobKt.launch$default(App.scope, null, null, new GoogleDriveViewKt$AccountRows$2$1$1(this.f$0, booleanValue, null), 3);
                break;
            default:
                bool.booleanValue();
                AppSettings appSettings = this.f$0.platform.settings;
                appSettings.driveSyncOnLaunch$delegate.setValue(AppSettings.$$delegatedProperties[83], bool);
                break;
        }
        return Unit.INSTANCE;
    }
}
