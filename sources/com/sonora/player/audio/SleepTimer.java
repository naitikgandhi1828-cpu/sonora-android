package com.sonora.player.audio;

import android.os.Handler;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.memory.RealStrongMemoryCache;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class SleepTimer {
    public static final List presets = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(5.0d), Double.valueOf(10.0d), Double.valueOf(15.0d), Double.valueOf(20.0d), Double.valueOf(30.0d), Double.valueOf(45.0d), Double.valueOf(60.0d), Double.valueOf(90.0d), Double.valueOf(120.0d)});
    public Long endAt;
    public double fadeSeconds;
    public final ParcelableSnapshotMutableState finishTrackFirst$delegate;
    public final ParcelableSnapshotMutableState isActive$delegate;
    public final App$$ExternalSyntheticLambda3 now;
    public RootViewKt$$ExternalSyntheticLambda4 onExpire;
    public PlayerController$$ExternalSyntheticLambda0 onFade;
    public final ParcelableSnapshotMutableDoubleState remaining$delegate;
    public final RealStrongMemoryCache ticker;
    public double timerInterval;
    public final ParcelableSnapshotMutableDoubleState totalDuration$delegate;

    public SleepTimer() {
        App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = new App$$ExternalSyntheticLambda3(5);
        RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(24, (byte) 0);
        this.now = app$$ExternalSyntheticLambda3;
        this.ticker = realStrongMemoryCache;
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.isActive$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.remaining$delegate = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
        this.totalDuration$delegate = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
        this.finishTrackFirst$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.timerInterval = 1.0d;
    }

    public final void cancel() {
        RealStrongMemoryCache realStrongMemoryCache = this.ticker;
        MainThreadTicker$start$r$1 mainThreadTicker$start$r$1 = (MainThreadTicker$start$r$1) realStrongMemoryCache.cache;
        if (mainThreadTicker$start$r$1 != null) {
            ((Handler) realStrongMemoryCache.weakMemoryCache).removeCallbacks(mainThreadTicker$start$r$1);
        }
        realStrongMemoryCache.cache = null;
        this.endAt = null;
        this.isActive$delegate.setValue(Boolean.FALSE);
        this.remaining$delegate.setDoubleValue(0.0d);
        PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = this.onFade;
        if (playerController$$ExternalSyntheticLambda0 != null) {
            playerController$$ExternalSyntheticLambda0.invoke(Double.valueOf(1.0d));
        }
    }

    public final String getFormattedRemaining() {
        int roundToInt = MathKt.roundToInt(this.remaining$delegate.getDoubleValue());
        int i = roundToInt / 3600;
        int i2 = (roundToInt % 3600) / 60;
        int i3 = roundToInt % 60;
        return i > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
    }

    public final void schedule(double d) {
        this.timerInterval = d;
        final SleepTimer$$ExternalSyntheticLambda1 sleepTimer$$ExternalSyntheticLambda1 = new SleepTimer$$ExternalSyntheticLambda1(this, 0);
        final RealStrongMemoryCache realStrongMemoryCache = this.ticker;
        realStrongMemoryCache.getClass();
        MainThreadTicker$start$r$1 mainThreadTicker$start$r$1 = (MainThreadTicker$start$r$1) realStrongMemoryCache.cache;
        Handler handler = (Handler) realStrongMemoryCache.weakMemoryCache;
        if (mainThreadTicker$start$r$1 != null) {
            handler.removeCallbacks(mainThreadTicker$start$r$1);
        }
        final long j = (long) (d * 1000);
        Runnable runnable = new Runnable() { // from class: com.sonora.player.audio.MainThreadTicker$start$r$1
            @Override // java.lang.Runnable
            public final void run() {
                RealStrongMemoryCache realStrongMemoryCache2 = RealStrongMemoryCache.this;
                if (((MainThreadTicker$start$r$1) realStrongMemoryCache2.cache) != this) {
                    return;
                }
                sleepTimer$$ExternalSyntheticLambda1.invoke();
                if (((MainThreadTicker$start$r$1) realStrongMemoryCache2.cache) == this) {
                    ((Handler) realStrongMemoryCache2.weakMemoryCache).postDelayed(this, j);
                }
            }
        };
        realStrongMemoryCache.cache = runnable;
        handler.postDelayed(runnable, j);
    }
}
