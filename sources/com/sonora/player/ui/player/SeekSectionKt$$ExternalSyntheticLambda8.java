package com.sonora.player.ui.player;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SeekSectionKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;

    public /* synthetic */ SeekSectionKt$$ExternalSyntheticLambda8(PlayerController playerController, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.isScrubbing = true;
                return Unit.INSTANCE;
            case 1:
                return (float[]) ((ParcelableSnapshotMutableState) this.f$0.meters.delegate).getValue();
            case 2:
                return (String) this.f$0.errorMessage$delegate.getValue();
            default:
                return Integer.valueOf(this.f$0.currentIndex$delegate.getIntValue());
        }
    }
}
