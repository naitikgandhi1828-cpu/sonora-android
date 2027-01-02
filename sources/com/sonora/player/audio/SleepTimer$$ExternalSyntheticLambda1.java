package com.sonora.player.audio;

import android.os.Handler;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SleepTimer$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SleepTimer f$0;

    public /* synthetic */ SleepTimer$$ExternalSyntheticLambda1(SleepTimer sleepTimer, int i) {
        this.$r8$classId = i;
        this.f$0 = sleepTimer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SleepTimer sleepTimer = this.f$0;
                if (sleepTimer.endAt != null) {
                    double max = Math.max(0.0d, (r0.longValue() - ((Number) sleepTimer.now.invoke()).longValue()) / 1000.0d);
                    ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = sleepTimer.remaining$delegate;
                    parcelableSnapshotMutableDoubleState.setDoubleValue(max);
                    if (sleepTimer.fadeSeconds > 0.0d && parcelableSnapshotMutableDoubleState.getDoubleValue() <= sleepTimer.fadeSeconds) {
                        if (sleepTimer.timerInterval > 0.5d) {
                            sleepTimer.schedule(0.5d);
                        }
                        PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = sleepTimer.onFade;
                        if (playerController$$ExternalSyntheticLambda0 != null) {
                            playerController$$ExternalSyntheticLambda0.invoke(Double.valueOf(Math.max(0.0d, parcelableSnapshotMutableDoubleState.getDoubleValue() / sleepTimer.fadeSeconds)));
                        }
                    }
                    if (parcelableSnapshotMutableDoubleState.getDoubleValue() <= 0.0d) {
                        RealStrongMemoryCache realStrongMemoryCache = sleepTimer.ticker;
                        MainThreadTicker$start$r$1 mainThreadTicker$start$r$1 = (MainThreadTicker$start$r$1) realStrongMemoryCache.cache;
                        if (mainThreadTicker$start$r$1 != null) {
                            ((Handler) realStrongMemoryCache.weakMemoryCache).removeCallbacks(mainThreadTicker$start$r$1);
                        }
                        realStrongMemoryCache.cache = null;
                        sleepTimer.isActive$delegate.setValue(Boolean.FALSE);
                        sleepTimer.endAt = null;
                        RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = sleepTimer.onExpire;
                        if (rootViewKt$$ExternalSyntheticLambda4 != null) {
                            rootViewKt$$ExternalSyntheticLambda4.invoke();
                        }
                    }
                }
                break;
            default:
                this.f$0.cancel();
                Haptics.perform(1);
                break;
        }
        return Unit.INSTANCE;
    }
}
