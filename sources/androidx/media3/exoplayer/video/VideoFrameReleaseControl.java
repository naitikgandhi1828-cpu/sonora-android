package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.video.FixedFrameRateEstimator;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.media3.exoplayer.video.VideoFrameReleaseHelper;
import okio.internal.EocdRecord;

/* loaded from: classes.dex */
public final class VideoFrameReleaseControl {
    public final VideoFrameReleaseHelper frameReleaseHelper;
    public final MediaCodecVideoRenderer frameTimingEvaluator;
    public boolean joiningRenderNextFrameImmediately;
    public long lastReleaseRealtimeUs;
    public boolean started;
    public int firstFrameState = 0;
    public long initialPositionUs = -9223372036854775807L;
    public long lastPresentationTimeUs = -9223372036854775807L;
    public long joiningDeadlineMs = -9223372036854775807L;
    public float playbackSpeed = 1.0f;
    public SystemClock clock = SystemClock.DEFAULT;

    public VideoFrameReleaseControl(Context context, MediaCodecVideoRenderer mediaCodecVideoRenderer) {
        this.frameTimingEvaluator = mediaCodecVideoRenderer;
        this.frameReleaseHelper = new VideoFrameReleaseHelper(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x010a, code lost:
    
        if (r13 > 100000) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0115, code lost:
    
        if (r25 >= r29) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if ((r13 == 0 ? false : r10.recentFrameOutlierFlags[(int) ((r13 - 1) % 15)]) != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getFrameReleaseAction(long j, long j2, long j3, long j4, boolean z, EocdRecord eocdRecord) {
        boolean z2;
        long j5;
        boolean z3;
        long j6;
        long j7;
        eocdRecord.entryCount = -9223372036854775807L;
        eocdRecord.centralDirectoryOffset = -9223372036854775807L;
        if (this.initialPositionUs == -9223372036854775807L) {
            this.initialPositionUs = j2;
        }
        boolean z4 = false;
        if (this.lastPresentationTimeUs != j) {
            VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
            long j8 = videoFrameReleaseHelper.pendingLastAdjustedFrameIndex;
            if (j8 != -1) {
                videoFrameReleaseHelper.lastAdjustedFrameIndex = j8;
                videoFrameReleaseHelper.lastAdjustedReleaseTimeNs = videoFrameReleaseHelper.pendingLastAdjustedReleaseTimeNs;
            }
            videoFrameReleaseHelper.frameIndex++;
            long j9 = j * 1000;
            FixedFrameRateEstimator fixedFrameRateEstimator = videoFrameReleaseHelper.frameRateEstimator;
            fixedFrameRateEstimator.currentMatcher.onNextFrame(j9);
            if (fixedFrameRateEstimator.currentMatcher.isSynced()) {
                fixedFrameRateEstimator.candidateMatcherActive = false;
            } else if (fixedFrameRateEstimator.lastFramePresentationTimeNs != -9223372036854775807L) {
                if (fixedFrameRateEstimator.candidateMatcherActive) {
                    FixedFrameRateEstimator.Matcher matcher = fixedFrameRateEstimator.candidateMatcher;
                    long j10 = matcher.frameCount;
                }
                fixedFrameRateEstimator.candidateMatcher.reset();
                fixedFrameRateEstimator.candidateMatcher.onNextFrame(fixedFrameRateEstimator.lastFramePresentationTimeNs);
                fixedFrameRateEstimator.candidateMatcherActive = true;
                fixedFrameRateEstimator.candidateMatcher.onNextFrame(j9);
            }
            if (fixedFrameRateEstimator.candidateMatcherActive && fixedFrameRateEstimator.candidateMatcher.isSynced()) {
                FixedFrameRateEstimator.Matcher matcher2 = fixedFrameRateEstimator.currentMatcher;
                fixedFrameRateEstimator.currentMatcher = fixedFrameRateEstimator.candidateMatcher;
                fixedFrameRateEstimator.candidateMatcher = matcher2;
                fixedFrameRateEstimator.candidateMatcherActive = false;
            }
            fixedFrameRateEstimator.lastFramePresentationTimeNs = j9;
            fixedFrameRateEstimator.framesWithoutSyncCount = fixedFrameRateEstimator.currentMatcher.isSynced() ? 0 : fixedFrameRateEstimator.framesWithoutSyncCount + 1;
            videoFrameReleaseHelper.updateSurfaceMediaFrameRate();
            this.lastPresentationTimeUs = j;
        }
        long j11 = (long) ((j - j2) / this.playbackSpeed);
        if (this.started) {
            this.clock.getClass();
            j11 -= Util.msToUs(android.os.SystemClock.elapsedRealtime()) - j3;
        }
        eocdRecord.entryCount = j11;
        if (this.joiningDeadlineMs == -9223372036854775807L || this.joiningRenderNextFrameImmediately) {
            int i = this.firstFrameState;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException();
                        }
                        this.clock.getClass();
                        long msToUs = Util.msToUs(android.os.SystemClock.elapsedRealtime()) - this.lastReleaseRealtimeUs;
                        if (this.started) {
                            if (j11 < -30000) {
                            }
                        }
                    }
                }
                z2 = true;
            } else {
                z2 = this.started;
            }
            if (!z2) {
                return 0;
            }
            if (!this.started || j2 == this.initialPositionUs) {
                return 5;
            }
            this.clock.getClass();
            long nanoTime = System.nanoTime();
            VideoFrameReleaseHelper videoFrameReleaseHelper2 = this.frameReleaseHelper;
            long j12 = (eocdRecord.entryCount * 1000) + nanoTime;
            if (videoFrameReleaseHelper2.lastAdjustedFrameIndex == -1 || !videoFrameReleaseHelper2.frameRateEstimator.currentMatcher.isSynced()) {
                j5 = nanoTime;
            } else {
                FixedFrameRateEstimator fixedFrameRateEstimator2 = videoFrameReleaseHelper2.frameRateEstimator;
                if (fixedFrameRateEstimator2.currentMatcher.isSynced()) {
                    FixedFrameRateEstimator.Matcher matcher3 = fixedFrameRateEstimator2.currentMatcher;
                    long j13 = matcher3.matchingFrameCount;
                    j7 = j13 == 0 ? 0L : matcher3.matchingFrameDurationSumNs / j13;
                } else {
                    j7 = -9223372036854775807L;
                }
                j5 = nanoTime;
                long j14 = videoFrameReleaseHelper2.lastAdjustedReleaseTimeNs + ((long) (((videoFrameReleaseHelper2.frameIndex - videoFrameReleaseHelper2.lastAdjustedFrameIndex) * j7) / videoFrameReleaseHelper2.playbackSpeed));
                if (Math.abs(j12 - j14) <= 20000000) {
                    j12 = j14;
                } else {
                    videoFrameReleaseHelper2.frameIndex = 0L;
                    videoFrameReleaseHelper2.lastAdjustedFrameIndex = -1L;
                    videoFrameReleaseHelper2.pendingLastAdjustedFrameIndex = -1L;
                }
            }
            videoFrameReleaseHelper2.pendingLastAdjustedFrameIndex = videoFrameReleaseHelper2.frameIndex;
            videoFrameReleaseHelper2.pendingLastAdjustedReleaseTimeNs = j12;
            VideoFrameReleaseHelper.VSyncSampler vSyncSampler = videoFrameReleaseHelper2.vsyncSampler;
            if (vSyncSampler != null && videoFrameReleaseHelper2.vsyncDurationNs != -9223372036854775807L) {
                long j15 = vSyncSampler.sampledVsyncTimeNs;
                if (j15 != -9223372036854775807L) {
                    long j16 = videoFrameReleaseHelper2.vsyncDurationNs;
                    long j17 = (((j12 - j15) / j16) * j16) + j15;
                    if (j12 <= j17) {
                        j6 = j17 - j16;
                    } else {
                        j6 = j17;
                        j17 = j16 + j17;
                    }
                    if (j17 - j12 >= j12 - j6) {
                        j17 = j6;
                    }
                    j12 = j17 - videoFrameReleaseHelper2.vsyncOffsetNs;
                }
            }
            eocdRecord.centralDirectoryOffset = j12;
            long j18 = (j12 - j5) / 1000;
            eocdRecord.entryCount = j18;
            boolean z5 = (this.joiningDeadlineMs == -9223372036854775807L || this.joiningRenderNextFrameImmediately) ? false : true;
            MediaCodecVideoRenderer mediaCodecVideoRenderer = this.frameTimingEvaluator;
            if (j18 < -500000 && !z) {
                SampleStream sampleStream = mediaCodecVideoRenderer.stream;
                sampleStream.getClass();
                int skipData = sampleStream.skipData(j2 - mediaCodecVideoRenderer.streamOffsetUs);
                if (skipData != 0) {
                    if (z5) {
                        DecoderCounters decoderCounters = mediaCodecVideoRenderer.decoderCounters;
                        decoderCounters.skippedInputBufferCount += skipData;
                        decoderCounters.skippedOutputBufferCount += mediaCodecVideoRenderer.buffersInCodecCount;
                    } else {
                        mediaCodecVideoRenderer.decoderCounters.droppedToKeyframeCount++;
                        mediaCodecVideoRenderer.updateDroppedBufferCounters(skipData, mediaCodecVideoRenderer.buffersInCodecCount);
                    }
                    if (mediaCodecVideoRenderer.flushOrReleaseCodec()) {
                        mediaCodecVideoRenderer.maybeInitCodecOrBypass();
                    }
                    PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = mediaCodecVideoRenderer.videoSink;
                    if (inputVideoSink != null) {
                        inputVideoSink.flush(false);
                    }
                    z3 = true;
                    if (!z3) {
                        return 4;
                    }
                    long j19 = eocdRecord.entryCount;
                    if (j19 < -30000 && !z) {
                        z4 = true;
                    }
                    return z4 ? z5 ? 3 : 2 : j19 > 50000 ? 5 : 1;
                }
            }
            z3 = false;
            if (!z3) {
            }
        }
        z2 = false;
        if (!z2) {
        }
    }

    public final boolean isReady(boolean z) {
        if (z && this.firstFrameState == 3) {
            this.joiningDeadlineMs = -9223372036854775807L;
            return true;
        }
        if (this.joiningDeadlineMs == -9223372036854775807L) {
            return false;
        }
        this.clock.getClass();
        if (android.os.SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
        }
        this.joiningDeadlineMs = -9223372036854775807L;
        return false;
    }

    public final void join(boolean z) {
        this.joiningRenderNextFrameImmediately = z;
        this.clock.getClass();
        this.joiningDeadlineMs = android.os.SystemClock.elapsedRealtime() + 5000;
    }

    public final void lowerFirstFrameState(int i) {
        this.firstFrameState = Math.min(this.firstFrameState, i);
    }

    public final void onStarted() {
        this.started = true;
        this.clock.getClass();
        this.lastReleaseRealtimeUs = Util.msToUs(android.os.SystemClock.elapsedRealtime());
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.started = true;
        videoFrameReleaseHelper.frameIndex = 0L;
        videoFrameReleaseHelper.lastAdjustedFrameIndex = -1L;
        videoFrameReleaseHelper.pendingLastAdjustedFrameIndex = -1L;
        VideoFrameReleaseHelper.DisplayHelper displayHelper = videoFrameReleaseHelper.displayHelper;
        if (displayHelper != null) {
            VideoFrameReleaseHelper.VSyncSampler vSyncSampler = videoFrameReleaseHelper.vsyncSampler;
            vSyncSampler.getClass();
            vSyncSampler.handler.sendEmptyMessage(2);
            Handler createHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(null);
            DisplayManager displayManager = displayHelper.displayManager;
            displayManager.registerDisplayListener(displayHelper, createHandlerForCurrentLooper);
            VideoFrameReleaseHelper.access$000(VideoFrameReleaseHelper.this, displayManager.getDisplay(0));
        }
        videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(false);
    }

    public final void onStopped() {
        this.started = false;
        this.joiningDeadlineMs = -9223372036854775807L;
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.started = false;
        VideoFrameReleaseHelper.DisplayHelper displayHelper = videoFrameReleaseHelper.displayHelper;
        if (displayHelper != null) {
            displayHelper.displayManager.unregisterDisplayListener(displayHelper);
            VideoFrameReleaseHelper.VSyncSampler vSyncSampler = videoFrameReleaseHelper.vsyncSampler;
            vSyncSampler.getClass();
            vSyncSampler.handler.sendEmptyMessage(3);
        }
        videoFrameReleaseHelper.clearSurfaceFrameRate();
    }

    public final void setFrameRate(float f) {
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.formatFrameRate = f;
        FixedFrameRateEstimator fixedFrameRateEstimator = videoFrameReleaseHelper.frameRateEstimator;
        fixedFrameRateEstimator.currentMatcher.reset();
        fixedFrameRateEstimator.candidateMatcher.reset();
        fixedFrameRateEstimator.candidateMatcherActive = false;
        fixedFrameRateEstimator.lastFramePresentationTimeNs = -9223372036854775807L;
        fixedFrameRateEstimator.framesWithoutSyncCount = 0;
        videoFrameReleaseHelper.updateSurfaceMediaFrameRate();
    }

    public final void setPlaybackSpeed(float f) {
        Log.checkArgument(f > 0.0f);
        if (f == this.playbackSpeed) {
            return;
        }
        this.playbackSpeed = f;
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.playbackSpeed = f;
        videoFrameReleaseHelper.frameIndex = 0L;
        videoFrameReleaseHelper.lastAdjustedFrameIndex = -1L;
        videoFrameReleaseHelper.pendingLastAdjustedFrameIndex = -1L;
        videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(false);
    }
}
