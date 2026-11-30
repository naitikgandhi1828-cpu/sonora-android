package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Player;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import com.sonora.player.audio.SonoraRenderersFactory;

/* loaded from: classes.dex */
public interface ExoPlayer extends Player {

    public final class Builder {
        public AudioAttributes audioAttributes;
        public final AudioFocusManager$$ExternalSyntheticLambda0 bandwidthMeterSupplier;
        public boolean buildCalled;
        public final SystemClock clock;
        public final Context context;
        public final long detachSurfaceTimeoutMs;
        public boolean handleAudioBecomingNoisy;
        public boolean handleAudioFocus;
        public final DefaultLivePlaybackSpeedControl livePlaybackSpeedControl;
        public final Looper looper;
        public final long maxSeekToPreviousPositionMs;
        public Supplier mediaSourceFactorySupplier;
        public final String playerName;
        public final int priority;
        public final long releaseTimeoutMs;
        public final ExoPlayer$Builder$$ExternalSyntheticLambda0 renderersFactorySupplier;
        public final long seekBackIncrementMs;
        public final long seekForwardIncrementMs;
        public final SeekParameters seekParameters;
        public final AudioFocusManager$$ExternalSyntheticLambda0 trackSelectorSupplier;
        public final boolean useLazyPreparation;
        public final boolean usePlatformDiagnostics;
        public final int videoScalingMode;
        public int wakeMode;

        public Builder(Context context, SonoraRenderersFactory sonoraRenderersFactory) {
            int i = 1;
            ExoPlayer$Builder$$ExternalSyntheticLambda0 exoPlayer$Builder$$ExternalSyntheticLambda0 = new ExoPlayer$Builder$$ExternalSyntheticLambda0(i, sonoraRenderersFactory);
            AudioFocusManager$$ExternalSyntheticLambda0 audioFocusManager$$ExternalSyntheticLambda0 = new AudioFocusManager$$ExternalSyntheticLambda0(context, i);
            AudioFocusManager$$ExternalSyntheticLambda0 audioFocusManager$$ExternalSyntheticLambda02 = new AudioFocusManager$$ExternalSyntheticLambda0(context, 2);
            AudioFocusManager$$ExternalSyntheticLambda0 audioFocusManager$$ExternalSyntheticLambda03 = new AudioFocusManager$$ExternalSyntheticLambda0(context, 3);
            context.getClass();
            this.context = context;
            this.renderersFactorySupplier = exoPlayer$Builder$$ExternalSyntheticLambda0;
            this.mediaSourceFactorySupplier = audioFocusManager$$ExternalSyntheticLambda0;
            this.trackSelectorSupplier = audioFocusManager$$ExternalSyntheticLambda02;
            this.bandwidthMeterSupplier = audioFocusManager$$ExternalSyntheticLambda03;
            int i2 = Util.SDK_INT;
            Looper myLooper = Looper.myLooper();
            this.looper = myLooper == null ? Looper.getMainLooper() : myLooper;
            this.audioAttributes = AudioAttributes.DEFAULT;
            this.wakeMode = 0;
            this.videoScalingMode = 1;
            this.useLazyPreparation = true;
            this.seekParameters = SeekParameters.DEFAULT;
            this.seekBackIncrementMs = 5000L;
            this.seekForwardIncrementMs = 15000L;
            this.maxSeekToPreviousPositionMs = 3000L;
            this.livePlaybackSpeedControl = new DefaultLivePlaybackSpeedControl(Util.msToUs(20L), Util.msToUs(500L));
            this.clock = SystemClock.DEFAULT;
            this.releaseTimeoutMs = 500L;
            this.detachSurfaceTimeoutMs = 2000L;
            this.usePlatformDiagnostics = true;
            this.playerName = "";
            this.priority = -1000;
        }
    }

    public final class PreloadConfiguration {
        public static final PreloadConfiguration DEFAULT = new PreloadConfiguration();
    }
}
