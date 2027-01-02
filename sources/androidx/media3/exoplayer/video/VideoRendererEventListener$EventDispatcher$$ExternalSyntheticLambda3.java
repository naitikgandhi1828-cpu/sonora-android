package androidx.media3.exoplayer.video;

import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;

/* loaded from: classes.dex */
public final /* synthetic */ class VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ AudioRendererEventListener$EventDispatcher f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ long f$2;

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, Object obj, long j) {
        this.f$0 = audioRendererEventListener$EventDispatcher;
        this.f$1 = obj;
        this.f$2 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.f$0;
        audioRendererEventListener$EventDispatcher.getClass();
        int i = Util.SDK_INT;
        ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
        DefaultAnalyticsCollector defaultAnalyticsCollector = exoPlayerImpl.analyticsCollector;
        AnalyticsListener$EventTime generateReadingMediaPeriodEventTime = defaultAnalyticsCollector.generateReadingMediaPeriodEventTime();
        long j = this.f$2;
        Object obj = this.f$1;
        defaultAnalyticsCollector.sendEvent(generateReadingMediaPeriodEventTime, 26, new Snapshot$Companion$$ExternalSyntheticLambda0(generateReadingMediaPeriodEventTime, obj, j));
        if (exoPlayerImpl.videoOutput == obj) {
            exoPlayerImpl.listeners.sendEvent(26, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(20));
        }
    }
}
