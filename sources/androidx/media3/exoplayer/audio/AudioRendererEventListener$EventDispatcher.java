package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlayerImpl;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;

/* loaded from: classes.dex */
public final class AudioRendererEventListener$EventDispatcher {
    public final Handler handler;
    public final ExoPlayerImpl.ComponentListener listener;

    public /* synthetic */ AudioRendererEventListener$EventDispatcher(Handler handler, ExoPlayerImpl.ComponentListener componentListener) {
        this.handler = handler;
        this.listener = componentListener;
    }

    public void disabled(DecoderCounters decoderCounters) {
        synchronized (decoderCounters) {
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new MediaLibrary$$ExternalSyntheticLambda5(this, 7, decoderCounters));
        }
    }

    public void videoSizeChanged(VideoSize videoSize) {
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new MediaLibrary$$ExternalSyntheticLambda5(this, 12, videoSize));
        }
    }
}
