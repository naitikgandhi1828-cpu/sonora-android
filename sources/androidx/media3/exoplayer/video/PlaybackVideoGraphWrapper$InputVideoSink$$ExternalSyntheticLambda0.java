package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class PlaybackVideoGraphWrapper$InputVideoSink$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ VideoSink$Listener f$1;

    public /* synthetic */ PlaybackVideoGraphWrapper$InputVideoSink$$ExternalSyntheticLambda0(PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink, VideoSink$Listener videoSink$Listener, int i) {
        this.$r8$classId = i;
        this.f$1 = videoSink$Listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$1.getClass();
                break;
            case 1:
                this.f$1.onFirstFrameRendered();
                break;
            default:
                this.f$1.onFrameDropped();
                break;
        }
    }

    public /* synthetic */ PlaybackVideoGraphWrapper$InputVideoSink$$ExternalSyntheticLambda0(PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink, VideoSink$Listener videoSink$Listener, VideoSize videoSize) {
        this.$r8$classId = 0;
        this.f$1 = videoSink$Listener;
    }
}
