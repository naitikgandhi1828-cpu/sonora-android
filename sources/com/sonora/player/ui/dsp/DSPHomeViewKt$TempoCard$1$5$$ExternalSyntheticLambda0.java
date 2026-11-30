package com.sonora.player.ui.dsp;

import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.SleepTimer;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$TempoCard$1$5$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ double f$1;

    public /* synthetic */ DSPHomeViewKt$TempoCard$1$5$$ExternalSyntheticLambda0(Object obj, double d, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((AppSettings) this.f$0).setPlaybackRate(this.f$1);
                Haptics.perform(4);
                break;
            default:
                SleepTimer sleepTimer = (SleepTimer) this.f$0;
                Long l = sleepTimer.endAt;
                if (l != null) {
                    long longValue = l.longValue();
                    if (((Boolean) sleepTimer.isActive$delegate.getValue()).booleanValue()) {
                        double d = this.f$1 * 60;
                        sleepTimer.endAt = Long.valueOf(longValue + ((long) (1000 * d)));
                        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = sleepTimer.totalDuration$delegate;
                        parcelableSnapshotMutableDoubleState.setDoubleValue(parcelableSnapshotMutableDoubleState.getDoubleValue() + d);
                    }
                }
                Haptics.perform(1);
                break;
        }
        return Unit.INSTANCE;
    }
}
