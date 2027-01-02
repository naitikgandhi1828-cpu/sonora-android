package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Timeline;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda5;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import okhttp3.Request;
import okio.internal.EocdRecord;

/* loaded from: classes.dex */
public final class MediaCodecVideoRenderer extends MediaCodecRenderer {
    public static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean deviceNeedsSetOutputSurfaceWorkaround;
    public static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    public int buffersInCodecCount;
    public int changeFrameRateStrategy;
    public boolean codecHandlesHdr10PlusOutOfBandMetadata;
    public Ac4Util$SyncFrameInfo codecMaxValues;
    public boolean codecNeedsSetOutputSurfaceWorkaround;
    public int consecutiveDroppedFrameCount;
    public final Context context;
    public VideoSize decodedVideoSize;
    public final boolean deviceNeedsNoPostProcessWorkaround;
    public Surface displaySurface;
    public long droppedFrameAccumulationStartTimeMs;
    public int droppedFrames;
    public final AudioRendererEventListener$EventDispatcher eventDispatcher;
    public ExoPlayerImpl.FrameMetadataListener frameMetadataListener;
    public boolean hasSetVideoSink;
    public boolean haveReportedFirstFrameRenderedForCurrentSurface;
    public long lastFrameReleaseTimeNs;
    public final int maxDroppedFramesToNotify;
    public Size outputResolution;
    public final boolean ownsVideoSink;
    public boolean pendingVideoSinkInputStreamChange;
    public long periodDurationUs;
    public PlaceholderSurface placeholderSurface;
    public int rendererPriority;
    public VideoSize reportedVideoSize;
    public int scalingMode;
    public long startPositionUs;
    public long totalVideoFrameProcessingOffsetUs;
    public boolean tunneling;
    public int tunnelingAudioSessionId;
    public OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;
    public List videoEffects;
    public int videoFrameProcessingOffsetCount;
    public final VideoFrameReleaseControl videoFrameReleaseControl;
    public final EocdRecord videoFrameReleaseInfo;
    public PlaybackVideoGraphWrapper.InputVideoSink videoSink;

    public final class OnFrameRenderedListenerV23 implements Handler.Callback {
        public final Handler handler;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler createHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.handler = createHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, createHandlerForCurrentLooper);
        }

        public final void handleFrameRendered(long j) {
            Surface surface;
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.tunnelingOnFrameRenderedListener || mediaCodecVideoRenderer.codec == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                mediaCodecVideoRenderer.pendingOutputEndOfStream = true;
                return;
            }
            try {
                mediaCodecVideoRenderer.updateOutputFormatForTime(j);
                VideoSize videoSize = mediaCodecVideoRenderer.decodedVideoSize;
                boolean equals = videoSize.equals(VideoSize.UNKNOWN);
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = mediaCodecVideoRenderer.eventDispatcher;
                if (!equals && !videoSize.equals(mediaCodecVideoRenderer.reportedVideoSize)) {
                    mediaCodecVideoRenderer.reportedVideoSize = videoSize;
                    audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
                }
                mediaCodecVideoRenderer.decoderCounters.renderedOutputBufferCount++;
                VideoFrameReleaseControl videoFrameReleaseControl = mediaCodecVideoRenderer.videoFrameReleaseControl;
                boolean z = videoFrameReleaseControl.firstFrameState != 3;
                videoFrameReleaseControl.firstFrameState = 3;
                videoFrameReleaseControl.clock.getClass();
                videoFrameReleaseControl.lastReleaseRealtimeUs = Util.msToUs(SystemClock.elapsedRealtime());
                if (z && (surface = mediaCodecVideoRenderer.displaySurface) != null) {
                    Handler handler = audioRendererEventListener$EventDispatcher.handler;
                    if (handler != null) {
                        handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(audioRendererEventListener$EventDispatcher, surface, SystemClock.elapsedRealtime()));
                    }
                    mediaCodecVideoRenderer.haveReportedFirstFrameRenderedForCurrentSurface = true;
                }
                mediaCodecVideoRenderer.onProcessedOutputBuffer$1(j);
            } catch (ExoPlaybackException e) {
                mediaCodecVideoRenderer.pendingPlaybackException = e;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i = message.arg1;
            int i2 = message.arg2;
            int i3 = Util.SDK_INT;
            handleFrameRendered(((i & 4294967295L) << 32) | (4294967295L & i2));
            return true;
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, boolean z, Handler handler, ExoPlayerImpl.ComponentListener componentListener) {
        super(2, factory, z, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.maxDroppedFramesToNotify = 50;
        this.videoSink = null;
        this.eventDispatcher = new AudioRendererEventListener$EventDispatcher(handler, componentListener);
        this.ownsVideoSink = true;
        this.videoFrameReleaseControl = new VideoFrameReleaseControl(applicationContext, this);
        this.videoFrameReleaseInfo = new EocdRecord();
        this.deviceNeedsNoPostProcessWorkaround = "NVIDIA".equals(Util.MANUFACTURER);
        this.outputResolution = Size.UNKNOWN;
        this.scalingMode = 1;
        this.changeFrameRateStrategy = 0;
        this.decodedVideoSize = VideoSize.UNKNOWN;
        this.tunnelingAudioSessionId = 0;
        this.reportedVideoSize = null;
        this.rendererPriority = -1000;
        this.startPositionUs = -9223372036854775807L;
        this.periodDurationUs = -9223372036854775807L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x074f, code lost:
    
        if (r14.equals("A10-70L") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x08b7, code lost:
    
        if (r1.equals("JSN-L21") == false) goto L662;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        char c;
        boolean z;
        char c2 = 26;
        boolean z2 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                    int i = Util.SDK_INT;
                    if (i <= 28) {
                        String str2 = Util.DEVICE;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1339091551:
                                if (str2.equals("dangal")) {
                                    z = false;
                                    break;
                                }
                                z = -1;
                                break;
                            case -1220081023:
                                if (str2.equals("dangalFHD")) {
                                    z = true;
                                    break;
                                }
                                z = -1;
                                break;
                            case -1220066608:
                                if (str2.equals("dangalUHD")) {
                                    z = 2;
                                    break;
                                }
                                z = -1;
                                break;
                            case -1012436106:
                                if (str2.equals("oneday")) {
                                    z = 3;
                                    break;
                                }
                                z = -1;
                                break;
                            case -760312546:
                                if (str2.equals("aquaman")) {
                                    z = 4;
                                    break;
                                }
                                z = -1;
                                break;
                            case -64886864:
                                if (str2.equals("magnolia")) {
                                    z = 5;
                                    break;
                                }
                                z = -1;
                                break;
                            case 3415681:
                                if (str2.equals("once")) {
                                    z = 6;
                                    break;
                                }
                                z = -1;
                                break;
                            case 825323514:
                                if (str2.equals("machuca")) {
                                    z = 7;
                                    break;
                                }
                                z = -1;
                                break;
                            default:
                                z = -1;
                                break;
                        }
                        switch (z) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            case true:
                            case true:
                            case true:
                            case true:
                            case OffsetKt.Right /* 5 */:
                            case OffsetKt.End /* 6 */:
                            case true:
                                z2 = true;
                                break;
                        }
                        deviceNeedsSetOutputSurfaceWorkaround = z2;
                        evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                    }
                    if (i > 27 || !"HWEML".equals(Util.DEVICE)) {
                        String str3 = Util.MODEL;
                        str3.getClass();
                        switch (str3.hashCode()) {
                            case -349662828:
                                if (str3.equals("AFTJMST12")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -321033677:
                                if (str3.equals("AFTKMST12")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2006354:
                                if (str3.equals("AFTA")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2006367:
                                if (str3.equals("AFTN")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2006371:
                                if (str3.equals("AFTR")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1785421873:
                                if (str3.equals("AFTEU011")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1785421876:
                                if (str3.equals("AFTEU014")) {
                                    c = 6;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1798172390:
                                if (str3.equals("AFTSO001")) {
                                    c = 7;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2119412532:
                                if (str3.equals("AFTEUFF014")) {
                                    c = '\b';
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            default:
                                if (i <= 26) {
                                    String str4 = Util.DEVICE;
                                    str4.getClass();
                                    switch (str4.hashCode()) {
                                        case -2144781245:
                                            if (str4.equals("GIONEE_SWW1609")) {
                                                c2 = 0;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -2144781185:
                                            if (str4.equals("GIONEE_SWW1627")) {
                                                c2 = 1;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -2144781160:
                                            if (str4.equals("GIONEE_SWW1631")) {
                                                c2 = 2;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -2097309513:
                                            if (str4.equals("K50a40")) {
                                                c2 = 3;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -2022874474:
                                            if (str4.equals("CP8676_I02")) {
                                                c2 = 4;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1978993182:
                                            if (str4.equals("NX541J")) {
                                                c2 = 5;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1978990237:
                                            if (str4.equals("NX573J")) {
                                                c2 = 6;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1936688988:
                                            if (str4.equals("PGN528")) {
                                                c2 = 7;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1936688066:
                                            if (str4.equals("PGN610")) {
                                                c2 = '\b';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1936688065:
                                            if (str4.equals("PGN611")) {
                                                c2 = '\t';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1931988508:
                                            if (str4.equals("AquaPowerM")) {
                                                c2 = '\n';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1885099851:
                                            if (str4.equals("RAIJIN")) {
                                                c2 = 11;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1696512866:
                                            if (str4.equals("XT1663")) {
                                                c2 = '\f';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1680025915:
                                            if (str4.equals("ComioS1")) {
                                                c2 = '\r';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1615810839:
                                            if (str4.equals("Phantom6")) {
                                                c2 = 14;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1600724499:
                                            if (str4.equals("pacificrim")) {
                                                c2 = 15;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1554255044:
                                            if (str4.equals("vernee_M5")) {
                                                c2 = 16;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1481772737:
                                            if (str4.equals("panell_dl")) {
                                                c2 = 17;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1481772730:
                                            if (str4.equals("panell_ds")) {
                                                c2 = 18;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1481772729:
                                            if (str4.equals("panell_dt")) {
                                                c2 = 19;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1320080169:
                                            if (str4.equals("GiONEE_GBL7319")) {
                                                c2 = 20;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1217592143:
                                            if (str4.equals("BRAVIA_ATV2")) {
                                                c2 = 21;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1180384755:
                                            if (str4.equals("iris60")) {
                                                c2 = 22;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1139198265:
                                            if (str4.equals("Slate_Pro")) {
                                                c2 = 23;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -1052835013:
                                            if (str4.equals("namath")) {
                                                c2 = 24;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -993250464:
                                            if (str4.equals("A10-70F")) {
                                                c2 = 25;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -993250458:
                                            break;
                                        case -965403638:
                                            if (str4.equals("s905x018")) {
                                                c2 = 27;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -958336948:
                                            if (str4.equals("ELUGA_Ray_X")) {
                                                c2 = 28;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -879245230:
                                            if (str4.equals("tcl_eu")) {
                                                c2 = 29;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -842500323:
                                            if (str4.equals("nicklaus_f")) {
                                                c2 = 30;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -821392978:
                                            if (str4.equals("A7000-a")) {
                                                c2 = 31;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -797483286:
                                            if (str4.equals("SVP-DTV15")) {
                                                c2 = ' ';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -794946968:
                                            if (str4.equals("watson")) {
                                                c2 = '!';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -788334647:
                                            if (str4.equals("whyred")) {
                                                c2 = '\"';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -782144577:
                                            if (str4.equals("OnePlus5T")) {
                                                c2 = '#';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -575125681:
                                            if (str4.equals("GiONEE_CBL7513")) {
                                                c2 = '$';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -521118391:
                                            if (str4.equals("GIONEE_GBL7360")) {
                                                c2 = '%';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -430914369:
                                            if (str4.equals("Pixi4-7_3G")) {
                                                c2 = '&';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -290434366:
                                            if (str4.equals("taido_row")) {
                                                c2 = '\'';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -282781963:
                                            if (str4.equals("BLACK-1X")) {
                                                c2 = '(';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -277133239:
                                            if (str4.equals("Z12_PRO")) {
                                                c2 = ')';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -173639913:
                                            if (str4.equals("ELUGA_A3_Pro")) {
                                                c2 = '*';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case -56598463:
                                            if (str4.equals("woods_fn")) {
                                                c2 = '+';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2126:
                                            if (str4.equals("C1")) {
                                                c2 = ',';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2564:
                                            if (str4.equals("Q5")) {
                                                c2 = '-';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2715:
                                            if (str4.equals("V1")) {
                                                c2 = '.';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2719:
                                            if (str4.equals("V5")) {
                                                c2 = '/';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3091:
                                            if (str4.equals("b5")) {
                                                c2 = '0';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3483:
                                            if (str4.equals("mh")) {
                                                c2 = '1';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 73405:
                                            if (str4.equals("JGZ")) {
                                                c2 = '2';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 75537:
                                            if (str4.equals("M04")) {
                                                c2 = '3';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 75739:
                                            if (str4.equals("M5c")) {
                                                c2 = '4';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 76779:
                                            if (str4.equals("MX6")) {
                                                c2 = '5';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 78669:
                                            if (str4.equals("P85")) {
                                                c2 = '6';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 79305:
                                            if (str4.equals("PLE")) {
                                                c2 = '7';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 80618:
                                            if (str4.equals("QX1")) {
                                                c2 = '8';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 88274:
                                            if (str4.equals("Z80")) {
                                                c2 = '9';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 98846:
                                            if (str4.equals("cv1")) {
                                                c2 = ':';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 98848:
                                            if (str4.equals("cv3")) {
                                                c2 = ';';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 99329:
                                            if (str4.equals("deb")) {
                                                c2 = '<';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 101481:
                                            if (str4.equals("flo")) {
                                                c2 = '=';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1513190:
                                            if (str4.equals("1601")) {
                                                c2 = '>';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1514184:
                                            if (str4.equals("1713")) {
                                                c2 = '?';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1514185:
                                            if (str4.equals("1714")) {
                                                c2 = '@';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2133089:
                                            if (str4.equals("F01H")) {
                                                c2 = 'A';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2133091:
                                            if (str4.equals("F01J")) {
                                                c2 = 'B';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2133120:
                                            if (str4.equals("F02H")) {
                                                c2 = 'C';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2133151:
                                            if (str4.equals("F03H")) {
                                                c2 = 'D';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2133182:
                                            if (str4.equals("F04H")) {
                                                c2 = 'E';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2133184:
                                            if (str4.equals("F04J")) {
                                                c2 = 'F';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2436959:
                                            if (str4.equals("P681")) {
                                                c2 = 'G';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2463773:
                                            if (str4.equals("Q350")) {
                                                c2 = 'H';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2464648:
                                            if (str4.equals("Q427")) {
                                                c2 = 'I';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2689555:
                                            if (str4.equals("XE2X")) {
                                                c2 = 'J';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3154429:
                                            if (str4.equals("fugu")) {
                                                c2 = 'K';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3284551:
                                            if (str4.equals("kate")) {
                                                c2 = 'L';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3351335:
                                            if (str4.equals("mido")) {
                                                c2 = 'M';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3386211:
                                            if (str4.equals("p212")) {
                                                c2 = 'N';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 41325051:
                                            if (str4.equals("MEIZU_M5")) {
                                                c2 = 'O';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 51349633:
                                            if (str4.equals("601LV")) {
                                                c2 = 'P';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 51350594:
                                            if (str4.equals("602LV")) {
                                                c2 = 'Q';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 55178625:
                                            if (str4.equals("Aura_Note_2")) {
                                                c2 = 'R';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 61542055:
                                            if (str4.equals("A1601")) {
                                                c2 = 'S';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 65355429:
                                            if (str4.equals("E5643")) {
                                                c2 = 'T';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66214468:
                                            if (str4.equals("F3111")) {
                                                c2 = 'U';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66214470:
                                            if (str4.equals("F3113")) {
                                                c2 = 'V';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66214473:
                                            if (str4.equals("F3116")) {
                                                c2 = 'W';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66215429:
                                            if (str4.equals("F3211")) {
                                                c2 = 'X';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66215431:
                                            if (str4.equals("F3213")) {
                                                c2 = 'Y';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66215433:
                                            if (str4.equals("F3215")) {
                                                c2 = 'Z';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 66216390:
                                            if (str4.equals("F3311")) {
                                                c2 = '[';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 76402249:
                                            if (str4.equals("PRO7S")) {
                                                c2 = '\\';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 76404105:
                                            if (str4.equals("Q4260")) {
                                                c2 = ']';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 76404911:
                                            if (str4.equals("Q4310")) {
                                                c2 = '^';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 80963634:
                                            if (str4.equals("V23GB")) {
                                                c2 = '_';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 82882791:
                                            if (str4.equals("X3_HK")) {
                                                c2 = '`';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 98715550:
                                            if (str4.equals("i9031")) {
                                                c2 = 'a';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 101370885:
                                            if (str4.equals("l5460")) {
                                                c2 = 'b';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 102844228:
                                            if (str4.equals("le_x6")) {
                                                c2 = 'c';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 165221241:
                                            if (str4.equals("A2016a40")) {
                                                c2 = 'd';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 182191441:
                                            if (str4.equals("CPY83_I00")) {
                                                c2 = 'e';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 245388979:
                                            if (str4.equals("marino_f")) {
                                                c2 = 'f';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 287431619:
                                            if (str4.equals("griffin")) {
                                                c2 = 'g';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 307593612:
                                            if (str4.equals("A7010a48")) {
                                                c2 = 'h';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 308517133:
                                            if (str4.equals("A7020a48")) {
                                                c2 = 'i';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 316215098:
                                            if (str4.equals("TB3-730F")) {
                                                c2 = 'j';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 316215116:
                                            if (str4.equals("TB3-730X")) {
                                                c2 = 'k';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 316246811:
                                            if (str4.equals("TB3-850F")) {
                                                c2 = 'l';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 316246818:
                                            if (str4.equals("TB3-850M")) {
                                                c2 = 'm';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 407160593:
                                            if (str4.equals("Pixi5-10_4G")) {
                                                c2 = 'n';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 507412548:
                                            if (str4.equals("QM16XE_U")) {
                                                c2 = 'o';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 793982701:
                                            if (str4.equals("GIONEE_WBL5708")) {
                                                c2 = 'p';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 794038622:
                                            if (str4.equals("GIONEE_WBL7365")) {
                                                c2 = 'q';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 794040393:
                                            if (str4.equals("GIONEE_WBL7519")) {
                                                c2 = 'r';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 835649806:
                                            if (str4.equals("manning")) {
                                                c2 = 's';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 917340916:
                                            if (str4.equals("A7000plus")) {
                                                c2 = 't';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 958008161:
                                            if (str4.equals("j2xlteins")) {
                                                c2 = 'u';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1060579533:
                                            if (str4.equals("panell_d")) {
                                                c2 = 'v';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1150207623:
                                            if (str4.equals("LS-5017")) {
                                                c2 = 'w';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1176899427:
                                            if (str4.equals("itel_S41")) {
                                                c2 = 'x';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1280332038:
                                            if (str4.equals("hwALE-H")) {
                                                c2 = 'y';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1306947716:
                                            if (str4.equals("EverStar_S")) {
                                                c2 = 'z';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1349174697:
                                            if (str4.equals("htc_e56ml_dtul")) {
                                                c2 = '{';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1522194893:
                                            if (str4.equals("woods_f")) {
                                                c2 = '|';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1691543273:
                                            if (str4.equals("CPH1609")) {
                                                c2 = '}';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1691544261:
                                            if (str4.equals("CPH1715")) {
                                                c2 = '~';
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1709443163:
                                            if (str4.equals("iball8735_9806")) {
                                                c2 = 127;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1865889110:
                                            if (str4.equals("santoni")) {
                                                c2 = 128;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1906253259:
                                            if (str4.equals("PB2-670M")) {
                                                c2 = 129;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 1977196784:
                                            if (str4.equals("Infinix-X572")) {
                                                c2 = 130;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2006372676:
                                            if (str4.equals("BRAVIA_ATV3_4K")) {
                                                c2 = 131;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2019281702:
                                            if (str4.equals("DM-01K")) {
                                                c2 = 132;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2029784656:
                                            if (str4.equals("HWBLN-H")) {
                                                c2 = 133;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2030379515:
                                            if (str4.equals("HWCAM-H")) {
                                                c2 = 134;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2033393791:
                                            if (str4.equals("ASUS_X00AD_2")) {
                                                c2 = 135;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2047190025:
                                            if (str4.equals("ELUGA_Note")) {
                                                c2 = 136;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2047252157:
                                            if (str4.equals("ELUGA_Prim")) {
                                                c2 = 137;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2048319463:
                                            if (str4.equals("HWVNS-H")) {
                                                c2 = 138;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 2048855701:
                                            if (str4.equals("HWWAS-H")) {
                                                c2 = 139;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        default:
                                            c2 = 65535;
                                            break;
                                    }
                                    switch (c2) {
                                    }
                                }
                                break;
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case OffsetKt.Right /* 5 */:
                            case OffsetKt.End /* 6 */:
                            case 7:
                            case '\b':
                                break;
                        }
                        deviceNeedsSetOutputSurfaceWorkaround = z2;
                        evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                    }
                    z2 = true;
                    deviceNeedsSetOutputSurfaceWorkaround = z2;
                    evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0070, code lost:
    
        if (r9.equals("video/hevc") == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getCodecMaxInputSize$1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i;
        int intValue;
        char c = 2;
        int i2 = format.width;
        if (i2 == -1 || (i = format.height) == -1) {
            return -1;
        }
        String str = format.sampleMimeType;
        str.getClass();
        if ("video/dolby-vision".equals(str)) {
            Pair codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
            str = (codecProfileAndLevel == null || !((intValue = ((Integer) codecProfileAndLevel.first).intValue()) == 512 || intValue == 1 || intValue == 2)) ? "video/hevc" : "video/avc";
        }
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662735862:
                if (str.equals("video/av01")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
            case 1:
            case 3:
            case OffsetKt.Right /* 5 */:
                return ((i2 * i) * 3) / 4;
            case 2:
                return Math.max(2097152, ((i2 * i) * 3) / 4);
            case 4:
                String str2 = Util.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Util.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mediaCodecInfo.secure)))) {
                    return -1;
                }
                return ((Util.ceilDivide(i, 16) * Util.ceilDivide(i2, 16)) * 768) / 4;
            case OffsetKt.End /* 6 */:
                return ((i2 * i) * 3) / 8;
            default:
                return -1;
        }
    }

    public static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize == -1) {
            return getCodecMaxInputSize$1(mediaCodecInfo, format);
        }
        List list = format.initializationData;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((byte[]) list.get(i2)).length;
        }
        return format.maxInputSize + i;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation canReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo = this.codecMaxValues;
        ac4Util$SyncFrameInfo.getClass();
        int i = format2.width;
        int i2 = ac4Util$SyncFrameInfo.sampleRate;
        int i3 = canReuseCodec.discardReasons;
        if (i > i2 || format2.height > ac4Util$SyncFrameInfo.frameSize) {
            i3 |= 256;
        }
        if (getMaxInputSize(mediaCodecInfo, format2) > ac4Util$SyncFrameInfo.sampleCount) {
            i3 |= 64;
        }
        int i4 = i3;
        return new DecoderReuseEvaluation(mediaCodecInfo.name, format, format2, i4 != 0 ? 0 : canReuseCodec.result, i4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final MediaCodecDecoderException createDecoderException(IllegalStateException illegalStateException, MediaCodecInfo mediaCodecInfo) {
        Surface surface = this.displaySurface;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, mediaCodecInfo);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void enableMayRenderStartOfStream() {
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            VideoFrameReleaseControl videoFrameReleaseControl = (VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache;
            if (videoFrameReleaseControl.firstFrameState == 0) {
                videoFrameReleaseControl.firstFrameState = 1;
                return;
            }
            return;
        }
        VideoFrameReleaseControl videoFrameReleaseControl2 = this.videoFrameReleaseControl;
        if (videoFrameReleaseControl2.firstFrameState == 0) {
            videoFrameReleaseControl2.firstFrameState = 1;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int getCodecBufferFlags(DecoderInputBuffer decoderInputBuffer) {
        return (Util.SDK_INT < 34 || !this.tunneling || decoderInputBuffer.timeUs >= this.lastResetPositionUs) ? 0 : 32;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean getCodecNeedsEosPropagation() {
        return this.tunneling && Util.SDK_INT < 23;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float getCodecOperatingRateV23(float f, Format[] formatArr) {
        float f2 = -1.0f;
        for (Format format : formatArr) {
            float f3 = format.frameRate;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final ArrayList getDecoderInfos(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format, boolean z) {
        List decoderInfos = getDecoderInfos(this.context, loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, z, this.tunneling);
        HashMap hashMap = MediaCodecUtil.decoderInfosCache;
        ArrayList arrayList = new ArrayList(decoderInfos);
        Collections.sort(arrayList, new DriveAPI$$ExternalSyntheticLambda5(2, new Snapshot$Companion$$ExternalSyntheticLambda0(10, format)));
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final Request getMediaCodecConfiguration(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        int i;
        ColorInfo colorInfo;
        int i2;
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo;
        int i3;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i4;
        float f2;
        Point point2;
        int i5;
        char c;
        boolean z;
        Pair codecProfileAndLevel;
        int codecMaxInputSize$1;
        String str = mediaCodecInfo.codecMimeType;
        Format[] formatArr = this.streamFormats;
        formatArr.getClass();
        int i6 = format.width;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        int length = formatArr.length;
        float f3 = format.frameRate;
        int i7 = format.width;
        ColorInfo colorInfo2 = format.colorInfo;
        int i8 = format.height;
        if (length == 1) {
            if (maxInputSize != -1 && (codecMaxInputSize$1 = getCodecMaxInputSize$1(mediaCodecInfo, format)) != -1) {
                maxInputSize = Math.min((int) (maxInputSize * 1.5f), codecMaxInputSize$1);
            }
            ac4Util$SyncFrameInfo = new Ac4Util$SyncFrameInfo(i6, i8, maxInputSize);
            i = i7;
            colorInfo = colorInfo2;
            i2 = i8;
        } else {
            int length2 = formatArr.length;
            int i9 = i8;
            int i10 = 0;
            boolean z2 = false;
            while (i10 < length2) {
                Format format2 = formatArr[i10];
                Format[] formatArr2 = formatArr;
                if (colorInfo2 != null && format2.colorInfo == null) {
                    Format.Builder buildUpon = format2.buildUpon();
                    buildUpon.colorInfo = colorInfo2;
                    format2 = new Format(buildUpon);
                }
                if (mediaCodecInfo.canReuseCodec(format, format2).result != 0) {
                    int i11 = format2.height;
                    i5 = length2;
                    int i12 = format2.width;
                    c = 65535;
                    z2 |= i12 == -1 || i11 == -1;
                    i6 = Math.max(i6, i12);
                    i9 = Math.max(i9, i11);
                    maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, format2));
                } else {
                    i5 = length2;
                    c = 65535;
                }
                i10++;
                formatArr = formatArr2;
                length2 = i5;
            }
            if (z2) {
                Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i6 + "x" + i9);
                boolean z3 = i8 > i7;
                int i13 = z3 ? i8 : i7;
                if (z3) {
                    i3 = i7;
                    colorInfo = colorInfo2;
                } else {
                    colorInfo = colorInfo2;
                    i3 = i8;
                }
                float f4 = i3 / i13;
                int[] iArr = STANDARD_LONG_EDGE_VIDEO_PX;
                i = i7;
                i2 = i8;
                int i14 = 0;
                while (i14 < 9) {
                    int i15 = iArr[i14];
                    int[] iArr2 = iArr;
                    int i16 = (int) (i15 * f4);
                    if (i15 <= i13 || i16 <= i3) {
                        break;
                    }
                    if (!z3) {
                        i16 = i15;
                    }
                    if (!z3) {
                        i15 = i16;
                    }
                    boolean z4 = z3;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = mediaCodecInfo.capabilities;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i4 = i13;
                        f2 = f4;
                        point2 = null;
                    } else {
                        i4 = i13;
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        f2 = f4;
                        point2 = new Point(Util.ceilDivide(i16, widthAlignment) * widthAlignment, Util.ceilDivide(i15, heightAlignment) * heightAlignment);
                    }
                    if (point2 != null) {
                        point = point2;
                        if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(f3, point2.x, point2.y)) {
                            break;
                        }
                    }
                    i14++;
                    iArr = iArr2;
                    z3 = z4;
                    i13 = i4;
                    f4 = f2;
                }
                point = null;
                if (point != null) {
                    i6 = Math.max(i6, point.x);
                    i9 = Math.max(i9, point.y);
                    Format.Builder buildUpon2 = format.buildUpon();
                    buildUpon2.width = i6;
                    buildUpon2.height = i9;
                    maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize$1(mediaCodecInfo, new Format(buildUpon2)));
                    Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i6 + "x" + i9);
                }
            } else {
                i = i7;
                colorInfo = colorInfo2;
                i2 = i8;
            }
            ac4Util$SyncFrameInfo = new Ac4Util$SyncFrameInfo(i6, i9, maxInputSize);
        }
        this.codecMaxValues = ac4Util$SyncFrameInfo;
        int i17 = this.tunneling ? this.tunnelingAudioSessionId : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i);
        mediaFormat.setInteger("height", i2);
        Log.setCsdBuffers(mediaFormat, format.initializationData);
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        Log.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        if (colorInfo != null) {
            ColorInfo colorInfo3 = colorInfo;
            Log.maybeSetInteger(mediaFormat, "color-transfer", colorInfo3.colorTransfer);
            Log.maybeSetInteger(mediaFormat, "color-standard", colorInfo3.colorSpace);
            Log.maybeSetInteger(mediaFormat, "color-range", colorInfo3.colorRange);
            byte[] bArr = colorInfo3.hdrStaticInfo;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(format.sampleMimeType) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            Log.maybeSetInteger(mediaFormat, "profile", ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", ac4Util$SyncFrameInfo.sampleRate);
        mediaFormat.setInteger("max-height", ac4Util$SyncFrameInfo.frameSize);
        Log.maybeSetInteger(mediaFormat, "max-input-size", ac4Util$SyncFrameInfo.sampleCount);
        int i18 = Util.SDK_INT;
        if (i18 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (this.deviceNeedsNoPostProcessWorkaround) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i17 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i17);
        }
        if (i18 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.rendererPriority));
        }
        Surface surfaceForCodec = getSurfaceForCodec(mediaCodecInfo);
        if (this.videoSink != null && !Util.isFrameDropAllowedOnSurfaceInput(this.context)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new Request(mediaCodecInfo, mediaFormat, format, surfaceForCodec, mediaCrypto, null);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface getSurfaceForCodec(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        boolean z;
        PlaceholderSurface.PlaceholderSurfaceThread placeholderSurfaceThread;
        boolean z2 = false;
        if (this.videoSink != null) {
            Log.checkState(false);
            Log.checkStateNotNull(null);
            throw null;
        }
        Surface surface = this.displaySurface;
        if (surface != null) {
            return surface;
        }
        if (Util.SDK_INT >= 35 && mediaCodecInfo.detachedSurfaceSupported) {
            return null;
        }
        Log.checkState(shouldUsePlaceholderSurface(mediaCodecInfo));
        PlaceholderSurface placeholderSurface = this.placeholderSurface;
        if (placeholderSurface != null && placeholderSurface.secure != mediaCodecInfo.secure && placeholderSurface != null) {
            placeholderSurface.release();
            this.placeholderSurface = null;
        }
        if (this.placeholderSurface == null) {
            Context context = this.context;
            boolean z3 = mediaCodecInfo.secure;
            if (!z3) {
                int i = PlaceholderSurface.secureMode;
            } else if (!PlaceholderSurface.isSecureSupported(context)) {
                z = false;
                Log.checkState(z);
                placeholderSurfaceThread = new PlaceholderSurface.PlaceholderSurfaceThread("ExoPlayer:PlaceholderSurface");
                int i2 = !z3 ? PlaceholderSurface.secureMode : 0;
                placeholderSurfaceThread.start();
                Handler handler = new Handler(placeholderSurfaceThread.getLooper(), placeholderSurfaceThread);
                placeholderSurfaceThread.handler = handler;
                placeholderSurfaceThread.eglSurfaceTexture = new EGLSurfaceTexture(handler);
                synchronized (placeholderSurfaceThread) {
                    placeholderSurfaceThread.handler.obtainMessage(1, i2, 0).sendToTarget();
                    while (placeholderSurfaceThread.surface == null && placeholderSurfaceThread.initException == null && placeholderSurfaceThread.initError == null) {
                        try {
                            placeholderSurfaceThread.wait();
                        } catch (InterruptedException unused) {
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                RuntimeException runtimeException = placeholderSurfaceThread.initException;
                if (runtimeException != null) {
                    throw runtimeException;
                }
                Error error = placeholderSurfaceThread.initError;
                if (error != null) {
                    throw error;
                }
                PlaceholderSurface placeholderSurface2 = placeholderSurfaceThread.surface;
                placeholderSurface2.getClass();
                this.placeholderSurface = placeholderSurface2;
            }
            z = true;
            Log.checkState(z);
            placeholderSurfaceThread = new PlaceholderSurface.PlaceholderSurfaceThread("ExoPlayer:PlaceholderSurface");
            if (!z3) {
            }
            placeholderSurfaceThread.start();
            Handler handler2 = new Handler(placeholderSurfaceThread.getLooper(), placeholderSurfaceThread);
            placeholderSurfaceThread.handler = handler2;
            placeholderSurfaceThread.eglSurfaceTexture = new EGLSurfaceTexture(handler2);
            synchronized (placeholderSurfaceThread) {
            }
        }
        return this.placeholderSurface;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = decoderInputBuffer.supplementalData;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        MediaCodecAdapter mediaCodecAdapter = this.codec;
                        mediaCodecAdapter.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        mediaCodecAdapter.setParameters(bundle);
                    }
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void handleMessage(int i, Object obj) {
        Handler handler;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        if (i == 1) {
            Surface surface = obj instanceof Surface ? (Surface) obj : null;
            Surface surface2 = this.displaySurface;
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            if (surface2 == surface) {
                if (surface != null) {
                    VideoSize videoSize = this.reportedVideoSize;
                    if (videoSize != null) {
                        audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
                    }
                    Surface surface3 = this.displaySurface;
                    if (surface3 == null || !this.haveReportedFirstFrameRenderedForCurrentSurface || (handler = audioRendererEventListener$EventDispatcher.handler) == null) {
                        return;
                    }
                    handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(audioRendererEventListener$EventDispatcher, surface3, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            }
            this.displaySurface = surface;
            if (this.videoSink == null) {
                VideoFrameReleaseHelper videoFrameReleaseHelper = videoFrameReleaseControl.frameReleaseHelper;
                if (videoFrameReleaseHelper.surface != surface) {
                    videoFrameReleaseHelper.clearSurfaceFrameRate();
                    videoFrameReleaseHelper.surface = surface;
                    videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(true);
                }
                videoFrameReleaseControl.lowerFirstFrameState(1);
            }
            this.haveReportedFirstFrameRenderedForCurrentSurface = false;
            int i2 = this.state;
            MediaCodecAdapter mediaCodecAdapter = this.codec;
            if (mediaCodecAdapter != null && this.videoSink == null) {
                androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
                mediaCodecInfo.getClass();
                Surface surface4 = this.displaySurface;
                boolean z = (surface4 != null && surface4.isValid()) || (Util.SDK_INT >= 35 && mediaCodecInfo.detachedSurfaceSupported) || shouldUsePlaceholderSurface(mediaCodecInfo);
                int i3 = Util.SDK_INT;
                if (i3 < 23 || !z || this.codecNeedsSetOutputSurfaceWorkaround) {
                    releaseCodec();
                    maybeInitCodecOrBypass();
                } else {
                    Surface surfaceForCodec = getSurfaceForCodec(mediaCodecInfo);
                    if (i3 >= 23 && surfaceForCodec != null) {
                        mediaCodecAdapter.setOutputSurface(surfaceForCodec);
                    } else {
                        if (i3 < 35) {
                            throw new IllegalStateException();
                        }
                        mediaCodecAdapter.detachOutputSurface();
                    }
                }
            }
            if (surface != null) {
                VideoSize videoSize2 = this.reportedVideoSize;
                if (videoSize2 != null) {
                    audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize2);
                }
                if (i2 == 2) {
                    PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
                    if (inputVideoSink != null) {
                        inputVideoSink.join(true);
                    } else {
                        videoFrameReleaseControl.join(true);
                    }
                }
            } else {
                this.reportedVideoSize = null;
                PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink2 = this.videoSink;
                if (inputVideoSink2 != null) {
                    PlaybackVideoGraphWrapper playbackVideoGraphWrapper = PlaybackVideoGraphWrapper.this;
                    playbackVideoGraphWrapper.getClass();
                    int i4 = Size.UNKNOWN.width;
                    playbackVideoGraphWrapper.currentSurfaceAndSize = null;
                }
            }
            maybeSetupTunnelingForFirstFrame();
            return;
        }
        if (i == 7) {
            obj.getClass();
            ExoPlayerImpl.FrameMetadataListener frameMetadataListener = (ExoPlayerImpl.FrameMetadataListener) obj;
            this.frameMetadataListener = frameMetadataListener;
            PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink3 = this.videoSink;
            if (inputVideoSink3 != null) {
                PlaybackVideoGraphWrapper.this.videoFrameMetadataListener = frameMetadataListener;
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.tunnelingAudioSessionId != intValue) {
                this.tunnelingAudioSessionId = intValue;
                if (this.tunneling) {
                    releaseCodec();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.rendererPriority = ((Integer) obj).intValue();
            MediaCodecAdapter mediaCodecAdapter2 = this.codec;
            if (mediaCodecAdapter2 != null && Util.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.rendererPriority));
                mediaCodecAdapter2.setParameters(bundle);
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.scalingMode = intValue2;
            MediaCodecAdapter mediaCodecAdapter3 = this.codec;
            if (mediaCodecAdapter3 != null) {
                mediaCodecAdapter3.setVideoScalingMode(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.changeFrameRateStrategy = intValue3;
            PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink4 = this.videoSink;
            if (inputVideoSink4 != null) {
                inputVideoSink4.setChangeFrameRateStrategy(intValue3);
                return;
            }
            VideoFrameReleaseHelper videoFrameReleaseHelper2 = videoFrameReleaseControl.frameReleaseHelper;
            if (videoFrameReleaseHelper2.changeFrameRateStrategy == intValue3) {
                return;
            }
            videoFrameReleaseHelper2.changeFrameRateStrategy = intValue3;
            videoFrameReleaseHelper2.updateSurfacePlaybackFrameRate(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            this.videoEffects = list;
            PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink5 = this.videoSink;
            if (inputVideoSink5 != null) {
                inputVideoSink5.setVideoEffects(list);
                return;
            }
            return;
        }
        if (i != 14) {
            if (i == 11) {
                this.wakeupListener = (ExoPlayerImplInternal.AnonymousClass1) obj;
                return;
            }
            return;
        }
        obj.getClass();
        Size size = (Size) obj;
        if (size.width == 0 || size.height == 0) {
            return;
        }
        this.outputResolution = size;
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink6 = this.videoSink;
        if (inputVideoSink6 != null) {
            Surface surface5 = this.displaySurface;
            Log.checkStateNotNull(surface5);
            inputVideoSink6.setOutputSurfaceInfo(surface5, size);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isEnded() {
        return this.outputStreamEnded && this.videoSink == null;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final boolean isReady() {
        boolean isReady = super.isReady();
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            return ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).isReady(false);
        }
        if (isReady && (this.codec == null || this.displaySurface == null || this.tunneling)) {
            return true;
        }
        return this.videoFrameReleaseControl.isReady(isReady);
    }

    public final void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            this.clock.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.droppedFrameAccumulationStartTimeMs;
            int i = this.droppedFrames;
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, i, j));
            }
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    public final void maybeSetupTunnelingForFirstFrame() {
        int i;
        MediaCodecAdapter mediaCodecAdapter;
        if (!this.tunneling || (i = Util.SDK_INT) < 23 || (mediaCodecAdapter = this.codec) == null) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(mediaCodecAdapter);
        if (i >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            mediaCodecAdapter.setParameters(bundle);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecError(Exception exc) {
        Log.e("MediaCodecVideoRenderer", "Video codec error", exc);
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, exc, 3));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecInitialized(long j, long j2, String str) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, str, j, j2));
        }
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
        androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
        mediaCodecInfo.getClass();
        boolean z = false;
        if (Util.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(mediaCodecInfo.mimeType)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = mediaCodecInfo.capabilities;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArr[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.codecHandlesHdr10PlusOutOfBandMetadata = z;
        maybeSetupTunnelingForFirstFrame();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecReleased(String str) {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, str, 6));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onDisabled() {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        this.reportedVideoSize = null;
        this.periodDurationUs = -9223372036854775807L;
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).lowerFirstFrameState(0);
        } else {
            this.videoFrameReleaseControl.lowerFirstFrameState(0);
        }
        maybeSetupTunnelingForFirstFrame();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.tunnelingOnFrameRenderedListener = null;
        try {
            super.onDisabled();
            DecoderCounters decoderCounters = this.decoderCounters;
            audioRendererEventListener$EventDispatcher.getClass();
            synchronized (decoderCounters) {
            }
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new MediaLibrary$$ExternalSyntheticLambda5(audioRendererEventListener$EventDispatcher, 13, decoderCounters));
            }
            audioRendererEventListener$EventDispatcher.videoSizeChanged(VideoSize.UNKNOWN);
        } catch (Throwable th) {
            DecoderCounters decoderCounters2 = this.decoderCounters;
            audioRendererEventListener$EventDispatcher.getClass();
            synchronized (decoderCounters2) {
                Handler handler2 = audioRendererEventListener$EventDispatcher.handler;
                if (handler2 != null) {
                    handler2.post(new MediaLibrary$$ExternalSyntheticLambda5(audioRendererEventListener$EventDispatcher, 13, decoderCounters2));
                }
                audioRendererEventListener$EventDispatcher.videoSizeChanged(VideoSize.UNKNOWN);
                throw th;
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onEnabled(boolean z, boolean z2) {
        this.decoderCounters = new DecoderCounters();
        RendererConfiguration rendererConfiguration = this.configuration;
        rendererConfiguration.getClass();
        boolean z3 = rendererConfiguration.tunneling;
        Log.checkState((z3 && this.tunnelingAudioSessionId == 0) ? false : true);
        if (this.tunneling != z3) {
            this.tunneling = z3;
            releaseCodec();
        }
        DecoderCounters decoderCounters = this.decoderCounters;
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, decoderCounters, 4));
        }
        boolean z4 = this.hasSetVideoSink;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        if (!z4) {
            if (this.videoEffects != null && this.videoSink == null) {
                DefaultAudioSink.Builder builder = new DefaultAudioSink.Builder(this.context, videoFrameReleaseControl);
                androidx.media3.common.util.SystemClock systemClock = this.clock;
                systemClock.getClass();
                builder.audioOffloadSupportProvider = systemClock;
                Log.checkState(!builder.buildCalled);
                if (((PlaybackVideoGraphWrapper.ReflectivePreviewingSingleInputVideoGraphFactory) builder.audioTrackBufferSizeProvider) == null) {
                    if (((PlaybackVideoGraphWrapper.ReflectiveDefaultVideoFrameProcessorFactory) builder.audioProcessorChain) == null) {
                        builder.audioProcessorChain = new PlaybackVideoGraphWrapper.ReflectiveDefaultVideoFrameProcessorFactory();
                    }
                    builder.audioTrackBufferSizeProvider = new PlaybackVideoGraphWrapper.ReflectivePreviewingSingleInputVideoGraphFactory((PlaybackVideoGraphWrapper.ReflectiveDefaultVideoFrameProcessorFactory) builder.audioProcessorChain);
                }
                PlaybackVideoGraphWrapper playbackVideoGraphWrapper = new PlaybackVideoGraphWrapper(builder);
                builder.buildCalled = true;
                this.videoSink = playbackVideoGraphWrapper.inputVideoSink;
            }
            this.hasSetVideoSink = true;
        }
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink == null) {
            androidx.media3.common.util.SystemClock systemClock2 = this.clock;
            systemClock2.getClass();
            videoFrameReleaseControl.clock = systemClock2;
            videoFrameReleaseControl.firstFrameState = z2 ? 1 : 0;
            return;
        }
        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        DirectExecutor directExecutor = DirectExecutor.INSTANCE;
        inputVideoSink.listener = viewModelProvider;
        inputVideoSink.listenerExecutor = directExecutor;
        ExoPlayerImpl.FrameMetadataListener frameMetadataListener = this.frameMetadataListener;
        if (frameMetadataListener != null) {
            PlaybackVideoGraphWrapper.this.videoFrameMetadataListener = frameMetadataListener;
        }
        if (this.displaySurface != null && !this.outputResolution.equals(Size.UNKNOWN)) {
            this.videoSink.setOutputSurfaceInfo(this.displaySurface, this.outputResolution);
        }
        this.videoSink.setChangeFrameRateStrategy(this.changeFrameRateStrategy);
        this.videoSink.setPlaybackSpeed(this.currentPlaybackSpeed);
        List list = this.videoEffects;
        if (list != null) {
            this.videoSink.setVideoEffects(list);
        }
        ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).firstFrameState = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation onInputFormatChanged(LoaderManagerImpl loaderManagerImpl) {
        DecoderReuseEvaluation onInputFormatChanged = super.onInputFormatChanged(loaderManagerImpl);
        Format format = (Format) loaderManagerImpl.mLoaderViewModel;
        format.getClass();
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, format, onInputFormatChanged));
        }
        return onInputFormatChanged;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onOutputFormatChanged(Format format, MediaFormat mediaFormat) {
        int integer;
        int i;
        MediaCodecAdapter mediaCodecAdapter = this.codec;
        if (mediaCodecAdapter != null) {
            mediaCodecAdapter.setVideoScalingMode(this.scalingMode);
        }
        if (this.tunneling) {
            i = format.width;
            integer = format.height;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = format.pixelWidthHeightRatio;
        int i2 = format.rotationDegrees;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.decodedVideoSize = new VideoSize(f, i, integer);
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink == null || !this.pendingVideoSinkInputStreamChange) {
            this.videoFrameReleaseControl.setFrameRate(format.frameRate);
        } else {
            Format.Builder buildUpon = format.buildUpon();
            buildUpon.width = i;
            buildUpon.height = integer;
            buildUpon.pixelWidthHeightRatio = f;
            Format format2 = new Format(buildUpon);
            Log.checkState(false);
            PlaybackVideoGraphWrapper.this.videoFrameReleaseControl.setFrameRate(format2.frameRate);
            inputVideoSink.inputFormat = format2;
            if (inputVideoSink.hasRegisteredFirstInputStream) {
                Log.checkState(inputVideoSink.lastBufferPresentationTimeUs != -9223372036854775807L);
                inputVideoSink.isInputStreamChangePending = true;
                inputVideoSink.pendingInputStreamBufferPresentationTimeUs = inputVideoSink.lastBufferPresentationTimeUs;
            } else {
                inputVideoSink.maybeRegisterInputStream();
                inputVideoSink.hasRegisteredFirstInputStream = true;
                inputVideoSink.isInputStreamChangePending = false;
                inputVideoSink.pendingInputStreamBufferPresentationTimeUs = -9223372036854775807L;
            }
        }
        this.pendingVideoSinkInputStreamChange = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onPositionReset(long j, boolean z) {
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            inputVideoSink.flush(true);
            PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink2 = this.videoSink;
            MediaCodecRenderer.OutputStreamInfo outputStreamInfo = this.outputStreamInfo;
            inputVideoSink2.setStreamTimestampInfo(outputStreamInfo.startPositionUs, outputStreamInfo.streamOffsetUs, -this.startPositionUs, this.lastResetPositionUs);
            this.pendingVideoSinkInputStreamChange = true;
        }
        super.onPositionReset(j, z);
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink3 = this.videoSink;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        if (inputVideoSink3 == null) {
            VideoFrameReleaseHelper videoFrameReleaseHelper = videoFrameReleaseControl.frameReleaseHelper;
            videoFrameReleaseHelper.frameIndex = 0L;
            videoFrameReleaseHelper.lastAdjustedFrameIndex = -1L;
            videoFrameReleaseHelper.pendingLastAdjustedFrameIndex = -1L;
            videoFrameReleaseControl.lastPresentationTimeUs = -9223372036854775807L;
            videoFrameReleaseControl.initialPositionUs = -9223372036854775807L;
            videoFrameReleaseControl.lowerFirstFrameState(1);
            videoFrameReleaseControl.joiningDeadlineMs = -9223372036854775807L;
        }
        if (z) {
            PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink4 = this.videoSink;
            if (inputVideoSink4 != null) {
                inputVideoSink4.join(false);
            } else {
                videoFrameReleaseControl.join(false);
            }
        }
        maybeSetupTunnelingForFirstFrame();
        this.consecutiveDroppedFrameCount = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onProcessedOutputBuffer$1(long j) {
        super.onProcessedOutputBuffer$1(j);
        if (this.tunneling) {
            return;
        }
        this.buffersInCodecCount--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onProcessedStreamChange() {
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            MediaCodecRenderer.OutputStreamInfo outputStreamInfo = this.outputStreamInfo;
            inputVideoSink.setStreamTimestampInfo(outputStreamInfo.startPositionUs, outputStreamInfo.streamOffsetUs, -this.startPositionUs, this.lastResetPositionUs);
        } else {
            this.videoFrameReleaseControl.lowerFirstFrameState(2);
        }
        this.pendingVideoSinkInputStreamChange = true;
        maybeSetupTunnelingForFirstFrame();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        Surface surface;
        boolean z = this.tunneling;
        if (!z) {
            this.buffersInCodecCount++;
        }
        if (Util.SDK_INT >= 23 || !z) {
            return;
        }
        long j = decoderInputBuffer.timeUs;
        updateOutputFormatForTime(j);
        VideoSize videoSize = this.decodedVideoSize;
        boolean equals = videoSize.equals(VideoSize.UNKNOWN);
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        if (!equals && !videoSize.equals(this.reportedVideoSize)) {
            this.reportedVideoSize = videoSize;
            audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
        }
        this.decoderCounters.renderedOutputBufferCount++;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        boolean z2 = videoFrameReleaseControl.firstFrameState != 3;
        videoFrameReleaseControl.firstFrameState = 3;
        videoFrameReleaseControl.clock.getClass();
        videoFrameReleaseControl.lastReleaseRealtimeUs = Util.msToUs(SystemClock.elapsedRealtime());
        if (z2 && (surface = this.displaySurface) != null) {
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(audioRendererEventListener$EventDispatcher, surface, SystemClock.elapsedRealtime()));
            }
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
        onProcessedOutputBuffer$1(j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onReadyToInitializeCodec(Format format) {
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink == null) {
            return;
        }
        try {
            inputVideoSink.initialize(format);
            throw null;
        } catch (VideoSink$VideoSinkException e) {
            throw createRendererException(e, format, false, 7000);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onRelease() {
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink == null || !this.ownsVideoSink) {
            return;
        }
        PlaybackVideoGraphWrapper playbackVideoGraphWrapper = PlaybackVideoGraphWrapper.this;
        if (playbackVideoGraphWrapper.state == 2) {
            return;
        }
        SystemHandlerWrapper systemHandlerWrapper = playbackVideoGraphWrapper.handler;
        if (systemHandlerWrapper != null) {
            systemHandlerWrapper.handler.removeCallbacksAndMessages(null);
        }
        playbackVideoGraphWrapper.currentSurfaceAndSize = null;
        playbackVideoGraphWrapper.state = 2;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onReset() {
        try {
            try {
                disableBypass();
                releaseCodec();
                DrmSession drmSession = this.sourceDrmSession;
                if (drmSession != null) {
                    drmSession.release(null);
                }
                this.sourceDrmSession = null;
            } catch (Throwable th) {
                DrmSession drmSession2 = this.sourceDrmSession;
                if (drmSession2 != null) {
                    drmSession2.release(null);
                }
                this.sourceDrmSession = null;
                throw th;
            }
        } finally {
            this.hasSetVideoSink = false;
            this.startPositionUs = -9223372036854775807L;
            PlaceholderSurface placeholderSurface = this.placeholderSurface;
            if (placeholderSurface != null) {
                placeholderSurface.release();
                this.placeholderSurface = null;
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStarted() {
        this.droppedFrames = 0;
        this.clock.getClass();
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.totalVideoFrameProcessingOffsetUs = 0L;
        this.videoFrameProcessingOffsetCount = 0;
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).onStarted();
        } else {
            this.videoFrameReleaseControl.onStarted();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStopped() {
        maybeNotifyDroppedFrames();
        int i = this.videoFrameProcessingOffsetCount;
        if (i != 0) {
            long j = this.totalVideoFrameProcessingOffsetUs;
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, j, i));
            }
            this.totalVideoFrameProcessingOffsetUs = 0L;
            this.videoFrameProcessingOffsetCount = 0;
        }
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            ((VideoFrameReleaseControl) PlaybackVideoGraphWrapper.this.defaultVideoSink.weakMemoryCache).onStopped();
        } else {
            this.videoFrameReleaseControl.onStopped();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onStreamChanged(Format[] formatArr, long j, long j2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        super.onStreamChanged(formatArr, j, j2, mediaSource$MediaPeriodId);
        if (this.startPositionUs == -9223372036854775807L) {
            this.startPositionUs = j;
        }
        Timeline timeline = this.timeline;
        if (timeline.isEmpty()) {
            this.periodDurationUs = -9223372036854775807L;
            return;
        }
        mediaSource$MediaPeriodId.getClass();
        this.periodDurationUs = timeline.getPeriodByUid(mediaSource$MediaPeriodId.periodUid, new Timeline.Period()).durationUs;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean processOutputBuffer(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) {
        boolean z3;
        mediaCodecAdapter.getClass();
        MediaCodecRenderer.OutputStreamInfo outputStreamInfo = this.outputStreamInfo;
        long j4 = j3 - outputStreamInfo.streamOffsetUs;
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink == null) {
            int frameReleaseAction = this.videoFrameReleaseControl.getFrameReleaseAction(j3, j, j2, outputStreamInfo.startPositionUs, z2, this.videoFrameReleaseInfo);
            if (frameReleaseAction == 4) {
                return false;
            }
            if (z && !z2) {
                skipOutputBuffer(mediaCodecAdapter, i);
                return true;
            }
            Surface surface = this.displaySurface;
            EocdRecord eocdRecord = this.videoFrameReleaseInfo;
            if (surface == null) {
                if (eocdRecord.entryCount >= 30000) {
                    return false;
                }
                skipOutputBuffer(mediaCodecAdapter, i);
                updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
                return true;
            }
            if (frameReleaseAction == 0) {
                this.clock.getClass();
                long nanoTime = System.nanoTime();
                ExoPlayerImpl.FrameMetadataListener frameMetadataListener = this.frameMetadataListener;
                if (frameMetadataListener != null) {
                    frameMetadataListener.onVideoFrameAboutToBeRendered(j4, nanoTime);
                }
                renderOutputBufferV21(mediaCodecAdapter, i, nanoTime);
                updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
                return true;
            }
            if (frameReleaseAction == 1) {
                long j5 = eocdRecord.centralDirectoryOffset;
                long j6 = eocdRecord.entryCount;
                if (j5 == this.lastFrameReleaseTimeNs) {
                    skipOutputBuffer(mediaCodecAdapter, i);
                } else {
                    ExoPlayerImpl.FrameMetadataListener frameMetadataListener2 = this.frameMetadataListener;
                    if (frameMetadataListener2 != null) {
                        frameMetadataListener2.onVideoFrameAboutToBeRendered(j4, j5);
                    }
                    renderOutputBufferV21(mediaCodecAdapter, i, j5);
                }
                updateVideoFrameProcessingOffsetCounters(j6);
                this.lastFrameReleaseTimeNs = j5;
                return true;
            }
            if (frameReleaseAction == 2) {
                Trace.beginSection("dropVideoBuffer");
                mediaCodecAdapter.releaseOutputBuffer(i);
                Trace.endSection();
                updateDroppedBufferCounters(0, 1);
                updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
                return true;
            }
            if (frameReleaseAction != 3) {
                if (frameReleaseAction == 5) {
                    return false;
                }
                throw new IllegalStateException(String.valueOf(frameReleaseAction));
            }
            skipOutputBuffer(mediaCodecAdapter, i);
            updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
            return true;
        }
        try {
            z3 = false;
            try {
                return inputVideoSink.handleInputFrame(j3 + (-this.startPositionUs), z2, j, j2, new Splitter(this, mediaCodecAdapter, i, j4));
            } catch (VideoSink$VideoSinkException e) {
                e = e;
                throw createRendererException(e, e.format, z3, 7001);
            }
        } catch (VideoSink$VideoSinkException e2) {
            e = e2;
            z3 = false;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void render(long j, long j2) {
        super.render(j, j2);
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            try {
                inputVideoSink.render(j, j2);
            } catch (VideoSink$VideoSinkException e) {
                throw createRendererException(e, e.format, false, 7001);
            }
        }
    }

    public final void renderOutputBufferV21(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(j, i);
        Trace.endSection();
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        if (this.videoSink == null) {
            VideoSize videoSize = this.decodedVideoSize;
            boolean equals = videoSize.equals(VideoSize.UNKNOWN);
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            if (!equals && !videoSize.equals(this.reportedVideoSize)) {
                this.reportedVideoSize = videoSize;
                audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
            }
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            boolean z = videoFrameReleaseControl.firstFrameState != 3;
            videoFrameReleaseControl.firstFrameState = 3;
            videoFrameReleaseControl.clock.getClass();
            videoFrameReleaseControl.lastReleaseRealtimeUs = Util.msToUs(SystemClock.elapsedRealtime());
            if (!z || (surface = this.displaySurface) == null) {
                return;
            }
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(audioRendererEventListener$EventDispatcher, surface, SystemClock.elapsedRealtime()));
            }
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.buffersInCodecCount = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void setPlaybackSpeed(float f, float f2) {
        super.setPlaybackSpeed(f, f2);
        PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = this.videoSink;
        if (inputVideoSink != null) {
            inputVideoSink.setPlaybackSpeed(f);
        } else {
            this.videoFrameReleaseControl.setPlaybackSpeed(f);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean shouldInitCodec(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        Surface surface = this.displaySurface;
        return (surface != null && surface.isValid()) || (Util.SDK_INT >= 35 && mediaCodecInfo.detachedSurfaceSupported) || shouldUsePlaceholderSurface(mediaCodecInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean shouldSkipDecoderInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        if (!decoderInputBuffer.getFlag(67108864) || hasReadStreamToEnd() || decoderInputBuffer.getFlag(536870912)) {
            return false;
        }
        long j = this.periodDurationUs;
        return j != -9223372036854775807L && j - (decoderInputBuffer.timeUs - this.outputStreamInfo.streamOffsetUs) > 100000 && !decoderInputBuffer.getFlag(1073741824) && decoderInputBuffer.timeUs < this.lastResetPositionUs;
    }

    public final boolean shouldUsePlaceholderSurface(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        return Util.SDK_INT >= 23 && !this.tunneling && !codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) && (!mediaCodecInfo.secure || PlaceholderSurface.isSecureSupported(this.context));
    }

    public final void skipOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i) {
        Trace.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i);
        Trace.endSection();
        this.decoderCounters.skippedOutputBufferCount++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int supportsFormat(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format) {
        boolean z;
        int i = 2;
        int i2 = 0;
        if (!MimeTypes.isVideo(format.sampleMimeType)) {
            return BaseRenderer.create(0, 0, 0, 0);
        }
        boolean z2 = format.drmInitData != null;
        Context context = this.context;
        List decoderInfos = getDecoderInfos(context, loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, z2, false);
        if (z2 && decoderInfos.isEmpty()) {
            decoderInfos = getDecoderInfos(context, loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, false, false);
        }
        if (decoderInfos.isEmpty()) {
            return BaseRenderer.create(1, 0, 0, 0);
        }
        int i3 = format.cryptoType;
        if (i3 != 0 && i3 != 2) {
            return BaseRenderer.create(2, 0, 0, 0);
        }
        androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfos.get(0);
        boolean isFormatSupported = mediaCodecInfo.isFormatSupported(format);
        if (!isFormatSupported) {
            for (int i4 = 1; i4 < decoderInfos.size(); i4++) {
                androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo2 = (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfos.get(i4);
                if (mediaCodecInfo2.isFormatSupported(format)) {
                    isFormatSupported = true;
                    z = false;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
        }
        z = true;
        int i5 = isFormatSupported ? 4 : 3;
        int i6 = mediaCodecInfo.isSeamlessAdaptationSupported(format) ? 16 : 8;
        int i7 = mediaCodecInfo.hardwareAccelerated ? 64 : 0;
        int i8 = z ? 128 : 0;
        if (Util.SDK_INT >= 26 && "video/dolby-vision".equals(format.sampleMimeType) && !MathHelpersKt.doesDisplaySupportDolbyVision(context)) {
            i8 = 256;
        }
        if (isFormatSupported) {
            List decoderInfos2 = getDecoderInfos(context, loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, z2, true);
            if (!decoderInfos2.isEmpty()) {
                HashMap hashMap = MediaCodecUtil.decoderInfosCache;
                ArrayList arrayList = new ArrayList(decoderInfos2);
                Collections.sort(arrayList, new DriveAPI$$ExternalSyntheticLambda5(i, new Snapshot$Companion$$ExternalSyntheticLambda0(10, format)));
                androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo3 = (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) arrayList.get(0);
                if (mediaCodecInfo3.isFormatSupported(format) && mediaCodecInfo3.isSeamlessAdaptationSupported(format)) {
                    i2 = 32;
                }
            }
        }
        return i5 | i6 | i2 | i7 | i8;
    }

    public final void updateDroppedBufferCounters(int i, int i2) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedInputBufferCount += i;
        int i3 = i + i2;
        decoderCounters.droppedBufferCount += i3;
        this.droppedFrames += i3;
        int i4 = this.consecutiveDroppedFrameCount + i3;
        this.consecutiveDroppedFrameCount = i4;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i4, decoderCounters.maxConsecutiveDroppedBufferCount);
        int i5 = this.maxDroppedFramesToNotify;
        if (i5 <= 0 || this.droppedFrames < i5) {
            return;
        }
        maybeNotifyDroppedFrames();
    }

    public final void updateVideoFrameProcessingOffsetCounters(long j) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.totalVideoFrameProcessingOffsetUs += j;
        decoderCounters.videoFrameProcessingOffsetCount++;
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    public static List getDecoderInfos(Context context, LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format, boolean z, boolean z2) {
        List decoderInfos;
        String str = format.sampleMimeType;
        if (str == null) {
            return RegularImmutableList.EMPTY;
        }
        if (Util.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !MathHelpersKt.doesDisplaySupportDolbyVision(context)) {
            String alternativeCodecMimeType = MediaCodecUtil.getAlternativeCodecMimeType(format);
            if (alternativeCodecMimeType == null) {
                decoderInfos = RegularImmutableList.EMPTY;
            } else {
                loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0.getClass();
                decoderInfos = MediaCodecUtil.getDecoderInfos(alternativeCodecMimeType, z, z2);
            }
            if (!decoderInfos.isEmpty()) {
                return decoderInfos;
            }
        }
        return MediaCodecUtil.getDecoderInfosSoftMatch(loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, format, z, z2);
    }
}
