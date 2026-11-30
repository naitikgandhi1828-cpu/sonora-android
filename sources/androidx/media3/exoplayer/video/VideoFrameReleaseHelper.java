package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.FixedFrameRateEstimator;

/* loaded from: classes.dex */
public final class VideoFrameReleaseHelper {
    public int changeFrameRateStrategy;
    public final DisplayHelper displayHelper;
    public float formatFrameRate;
    public long frameIndex;
    public final FixedFrameRateEstimator frameRateEstimator;
    public long lastAdjustedFrameIndex;
    public long lastAdjustedReleaseTimeNs;
    public long pendingLastAdjustedFrameIndex;
    public long pendingLastAdjustedReleaseTimeNs;
    public float playbackSpeed;
    public boolean started;
    public Surface surface;
    public float surfaceMediaFrameRate;
    public float surfacePlaybackFrameRate;
    public long vsyncDurationNs;
    public long vsyncOffsetNs;
    public final VSyncSampler vsyncSampler;

    public final class DisplayHelper implements DisplayManager.DisplayListener {
        public final DisplayManager displayManager;

        public DisplayHelper(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseHelper.access$000(VideoFrameReleaseHelper.this, this.displayManager.getDisplay(0));
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    public final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {
        public static final VSyncSampler INSTANCE = new VSyncSampler();
        public Choreographer choreographer;
        public final Handler handler;
        public int observerCount;
        public volatile long sampledVsyncTimeNs = -9223372036854775807L;

        public VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            int i = Util.SDK_INT;
            Handler handler = new Handler(looper, this);
            this.handler = handler;
            handler.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            this.sampledVsyncTimeNs = j;
            Choreographer choreographer = this.choreographer;
            choreographer.getClass();
            choreographer.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                try {
                    this.choreographer = Choreographer.getInstance();
                } catch (RuntimeException e) {
                    Log.w("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
                return true;
            }
            if (i == 2) {
                Choreographer choreographer = this.choreographer;
                if (choreographer != null) {
                    int i2 = this.observerCount + 1;
                    this.observerCount = i2;
                    if (i2 == 1) {
                        choreographer.postFrameCallback(this);
                    }
                }
                return true;
            }
            if (i != 3) {
                return false;
            }
            Choreographer choreographer2 = this.choreographer;
            if (choreographer2 != null) {
                int i3 = this.observerCount - 1;
                this.observerCount = i3;
                if (i3 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.sampledVsyncTimeNs = -9223372036854775807L;
                }
            }
            return true;
        }
    }

    public VideoFrameReleaseHelper(Context context) {
        DisplayManager displayManager;
        FixedFrameRateEstimator fixedFrameRateEstimator = new FixedFrameRateEstimator();
        fixedFrameRateEstimator.currentMatcher = new FixedFrameRateEstimator.Matcher();
        fixedFrameRateEstimator.candidateMatcher = new FixedFrameRateEstimator.Matcher();
        fixedFrameRateEstimator.lastFramePresentationTimeNs = -9223372036854775807L;
        this.frameRateEstimator = fixedFrameRateEstimator;
        DisplayHelper displayHelper = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new DisplayHelper(displayManager);
        this.displayHelper = displayHelper;
        this.vsyncSampler = displayHelper != null ? VSyncSampler.INSTANCE : null;
        this.vsyncDurationNs = -9223372036854775807L;
        this.vsyncOffsetNs = -9223372036854775807L;
        this.formatFrameRate = -1.0f;
        this.playbackSpeed = 1.0f;
        this.changeFrameRateStrategy = 0;
    }

    public static void access$000(VideoFrameReleaseHelper videoFrameReleaseHelper, Display display) {
        videoFrameReleaseHelper.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            videoFrameReleaseHelper.vsyncDurationNs = refreshRate;
            videoFrameReleaseHelper.vsyncOffsetNs = (refreshRate * 80) / 100;
        } else {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            videoFrameReleaseHelper.vsyncDurationNs = -9223372036854775807L;
            videoFrameReleaseHelper.vsyncOffsetNs = -9223372036854775807L;
        }
    }

    public final void clearSurfaceFrameRate() {
        Surface surface;
        if (Util.SDK_INT < 30 || (surface = this.surface) == null || this.changeFrameRateStrategy == Integer.MIN_VALUE || this.surfacePlaybackFrameRate == 0.0f) {
            return;
        }
        this.surfacePlaybackFrameRate = 0.0f;
        try {
            surface.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e) {
            Log.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSurfaceMediaFrameRate() {
        float f;
        float f2;
        if (Util.SDK_INT < 30 || this.surface == null) {
            return;
        }
        FixedFrameRateEstimator fixedFrameRateEstimator = this.frameRateEstimator;
        if (!fixedFrameRateEstimator.currentMatcher.isSynced()) {
            f = this.formatFrameRate;
        } else if (fixedFrameRateEstimator.currentMatcher.isSynced()) {
            f = (float) (1.0E9d / (fixedFrameRateEstimator.currentMatcher.matchingFrameCount != 0 ? r2.matchingFrameDurationSumNs / r4 : 0L));
        } else {
            f = -1.0f;
        }
        float f3 = this.surfaceMediaFrameRate;
        if (f == f3) {
            return;
        }
        if (f != -1.0f && f3 != -1.0f) {
            if (fixedFrameRateEstimator.currentMatcher.isSynced()) {
                if ((fixedFrameRateEstimator.currentMatcher.isSynced() ? fixedFrameRateEstimator.currentMatcher.matchingFrameDurationSumNs : -9223372036854775807L) >= 5000000000L) {
                    f2 = 0.02f;
                    if (Math.abs(f - this.surfaceMediaFrameRate) < f2) {
                        return;
                    }
                }
            }
            f2 = 1.0f;
            if (Math.abs(f - this.surfaceMediaFrameRate) < f2) {
            }
        } else if (f == -1.0f && fixedFrameRateEstimator.framesWithoutSyncCount < 30) {
            return;
        }
        this.surfaceMediaFrameRate = f;
        updateSurfacePlaybackFrameRate(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSurfacePlaybackFrameRate(boolean z) {
        Surface surface;
        float f;
        if (Util.SDK_INT < 30 || (surface = this.surface) == null || this.changeFrameRateStrategy == Integer.MIN_VALUE) {
            return;
        }
        try {
            if (this.started) {
                float f2 = this.surfaceMediaFrameRate;
                if (f2 != -1.0f) {
                    f = f2 * this.playbackSpeed;
                    if (z && this.surfacePlaybackFrameRate == f) {
                        return;
                    }
                    this.surfacePlaybackFrameRate = f;
                    surface.setFrameRate(f, f != 0.0f ? 0 : 1);
                    return;
                }
            }
            surface.setFrameRate(f, f != 0.0f ? 0 : 1);
            return;
        } catch (IllegalStateException e) {
            Log.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            return;
        }
        f = 0.0f;
        if (z) {
        }
        this.surfacePlaybackFrameRate = f;
    }
}
