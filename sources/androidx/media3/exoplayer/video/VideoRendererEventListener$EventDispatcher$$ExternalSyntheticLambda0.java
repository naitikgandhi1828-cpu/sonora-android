package androidx.media3.exoplayer.video;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda1;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AudioRendererEventListener$EventDispatcher f$0;

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, int i, long j) {
        this.$r8$classId = 1;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.f$0;
        int i = this.$r8$classId;
        audioRendererEventListener$EventDispatcher.getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i2 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector.sendEvent(defaultAnalyticsCollector.generateReadingMediaPeriodEventTime(), 1016, new FrameworkMediaDrm$$ExternalSyntheticLambda0(1));
                break;
            case 1:
                int i3 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector2 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector2.sendEvent(defaultAnalyticsCollector2.generateEventTime((MediaSource$MediaPeriodId) defaultAnalyticsCollector2.mediaPeriodQueueTracker.tags), 1018, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(9));
                break;
            case 2:
                int i4 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector3 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector3.sendEvent(defaultAnalyticsCollector3.generateEventTime((MediaSource$MediaPeriodId) defaultAnalyticsCollector3.mediaPeriodQueueTracker.tags), 1021, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(16));
                break;
            case 3:
                int i5 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector4 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector4.sendEvent(defaultAnalyticsCollector4.generateReadingMediaPeriodEventTime(), 1030, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(28));
                break;
            case 4:
                int i6 = Util.SDK_INT;
                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                exoPlayerImpl.getClass();
                DefaultAnalyticsCollector defaultAnalyticsCollector5 = exoPlayerImpl.analyticsCollector;
                defaultAnalyticsCollector5.sendEvent(defaultAnalyticsCollector5.generateReadingMediaPeriodEventTime(), 1015, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(26));
                break;
            case OffsetKt.Right /* 5 */:
                int i7 = Util.SDK_INT;
                ExoPlayerImpl exoPlayerImpl2 = ExoPlayerImpl.this;
                exoPlayerImpl2.getClass();
                DefaultAnalyticsCollector defaultAnalyticsCollector6 = exoPlayerImpl2.analyticsCollector;
                defaultAnalyticsCollector6.sendEvent(defaultAnalyticsCollector6.generateReadingMediaPeriodEventTime(), 1017, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(20));
                break;
            default:
                int i8 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector7 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector7.sendEvent(defaultAnalyticsCollector7.generateReadingMediaPeriodEventTime(), 1019, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(8));
                break;
        }
    }

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, long j, int i) {
        this.$r8$classId = 2;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        this.$r8$classId = 5;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, Object obj, int i) {
        this.$r8$classId = i;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, String str, long j, long j2) {
        this.$r8$classId = 0;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }
}
