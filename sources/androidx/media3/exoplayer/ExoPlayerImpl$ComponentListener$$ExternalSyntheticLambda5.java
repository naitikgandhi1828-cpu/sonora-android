package androidx.media3.exoplayer;

import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5 implements ListenerSet.Event {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ VideoSize f$0;

    public /* synthetic */ ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5(VideoSize videoSize) {
        this.f$0 = videoSize;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Player.Listener) obj).onVideoSizeChanged(this.f$0);
                break;
            default:
                MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
                LoaderManagerImpl loaderManagerImpl = mediaMetricsListener.pendingVideoFormat;
                VideoSize videoSize = this.f$0;
                if (loaderManagerImpl != null) {
                    Format format = (Format) loaderManagerImpl.mLifecycleOwner;
                    if (format.height == -1) {
                        Format.Builder buildUpon = format.buildUpon();
                        buildUpon.width = videoSize.width;
                        buildUpon.height = videoSize.height;
                        mediaMetricsListener.pendingVideoFormat = new LoaderManagerImpl(new Format(buildUpon), 28, (String) loaderManagerImpl.mLoaderViewModel);
                    }
                }
                int i = videoSize.width;
                break;
        }
    }

    public /* synthetic */ ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5(AnalyticsListener$EventTime analyticsListener$EventTime, VideoSize videoSize) {
        this.f$0 = videoSize;
    }
}
