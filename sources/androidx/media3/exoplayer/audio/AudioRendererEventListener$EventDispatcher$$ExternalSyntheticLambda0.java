package androidx.media3.exoplayer.audio;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda1;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AudioRendererEventListener$EventDispatcher f$0;

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, int i, long j, long j2) {
        this.$r8$classId = 3;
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
                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                exoPlayerImpl.getClass();
                DefaultAnalyticsCollector defaultAnalyticsCollector = exoPlayerImpl.analyticsCollector;
                defaultAnalyticsCollector.sendEvent(defaultAnalyticsCollector.generateReadingMediaPeriodEventTime(), 1007, new FrameworkMediaDrm$$ExternalSyntheticLambda0(20));
                break;
            case 1:
                int i3 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector2 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector2.sendEvent(defaultAnalyticsCollector2.generateReadingMediaPeriodEventTime(), 1010, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(4));
                break;
            case 2:
                int i4 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector3 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector3.sendEvent(defaultAnalyticsCollector3.generateReadingMediaPeriodEventTime(), 1032, new FrameworkMediaDrm$$ExternalSyntheticLambda0(14));
                break;
            case 3:
                int i5 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector4 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector4.sendEvent(defaultAnalyticsCollector4.generateReadingMediaPeriodEventTime(), 1011, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(29));
                break;
            case 4:
                int i6 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector5 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector5.sendEvent(defaultAnalyticsCollector5.generateReadingMediaPeriodEventTime(), 1031, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(22));
                break;
            case OffsetKt.Right /* 5 */:
                int i7 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector6 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector6.sendEvent(defaultAnalyticsCollector6.generateReadingMediaPeriodEventTime(), 1029, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(28));
                break;
            case OffsetKt.End /* 6 */:
                int i8 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector7 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector7.sendEvent(defaultAnalyticsCollector7.generateReadingMediaPeriodEventTime(), 1014, new FrameworkMediaDrm$$ExternalSyntheticLambda0(2));
                break;
            case 7:
                int i9 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector8 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector8.sendEvent(defaultAnalyticsCollector8.generateReadingMediaPeriodEventTime(), 1008, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(6));
                break;
            default:
                int i10 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector9 = ExoPlayerImpl.this.analyticsCollector;
                defaultAnalyticsCollector9.sendEvent(defaultAnalyticsCollector9.generateReadingMediaPeriodEventTime(), 1012, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(23));
                break;
        }
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, long j) {
        this.$r8$classId = 1;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, Object obj, int i) {
        this.$r8$classId = i;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, String str, long j, long j2) {
        this.$r8$classId = 7;
        this.f$0 = audioRendererEventListener$EventDispatcher;
    }
}
