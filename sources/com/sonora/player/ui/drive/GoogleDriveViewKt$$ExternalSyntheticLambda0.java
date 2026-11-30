package com.sonora.player.ui.drive;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class GoogleDriveViewKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ GoogleDriveManager f$0;

    public /* synthetic */ GoogleDriveViewKt$$ExternalSyntheticLambda0(GoogleDriveManager googleDriveManager, int i) {
        this.$r8$classId = i;
        this.f$0 = googleDriveManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            case 1:
                this.f$0.failures$delegate.setValue(EmptyList.INSTANCE);
                break;
            case 2:
                this.f$0.cancelAll();
                Haptics.perform(1);
                break;
            case 3:
                this.f$0.notice$delegate.setValue(null);
                break;
            case 4:
                this.f$0.syncNow(false, false);
                Haptics.perform(1);
                break;
            case OffsetKt.Right /* 5 */:
                JobKt.launch$default(App.scope, null, null, new GoogleDriveViewKt$GoogleDriveScreen$4$1$1(this.f$0, null), 3);
                break;
            case OffsetKt.End /* 6 */:
                JobKt.launch$default(App.scope, null, null, new GoogleDriveViewKt$GoogleDriveScreen$6$1$1(this.f$0, null), 3);
                break;
            default:
                Haptics.perform(1);
                JobKt.launch$default(App.scope, null, null, new GoogleDriveViewKt$ConnectRows$2$1$1(this.f$0, null), 3);
                break;
        }
        return Unit.INSTANCE;
    }
}
