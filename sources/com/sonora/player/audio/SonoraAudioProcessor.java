package com.sonora.player.audio;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import coil.memory.RealWeakMemoryCache;
import coil.request.RequestService;
import com.google.common.base.Splitter;
import com.sonora.player.audio.dsp.DspEngine;
import com.sonora.player.audio.dsp.DspParams;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SonoraAudioProcessor extends BaseAudioProcessor {
    public boolean ahead;
    public int aheadGeneration;
    public int blockFill;
    public boolean boundaryPending;
    public volatile boolean chainFailed;
    public int configuredRate;
    public final RequestService dsp;
    public boolean endedForGood;
    public boolean fedSinceFlush;
    public boolean finalEndOfStream;
    public volatile boolean finalEndQueued;
    public volatile long finalEndQueuedAtMs;
    public long framesSinceAnchor;
    public long inputTimeUs;
    public boolean lastFlushCarriedOn;
    public long lastPublishMs;
    public volatile boolean metersEnabled;
    public final Function1 onLevels;
    public volatile Splitter pending;
    public int ringCount;
    public int ringHead;
    public volatile double ringOutSeconds;
    public boolean sawEndOfStream;
    public Splitter seen;
    public int tailFramesLeft;
    public int configuredChannels = 2;
    public short[] shorts = new short[0];
    public float[] floats = new float[0];
    public final RealWeakMemoryCache levelMeter = new RealWeakMemoryCache(8);
    public float[] block = new float[0];
    public int blockFrames = 2048;
    public long anchorUs = Long.MIN_VALUE;
    public final long[] ringTimes = new long[64];
    public final float[] ringLevels = new float[1536];
    public final float[] published = new float[24];
    public final Object publishLock = new Object();
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    public final ComponentDialog$$ExternalSyntheticLambda1 publishOnMain = new ComponentDialog$$ExternalSyntheticLambda1(20, this);

    public SonoraAudioProcessor(RequestService requestService, Function1 function1) {
        this.dsp = requestService;
        this.onLevels = function1;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer getOutput() {
        if (this.tailFramesLeft > 0 && super.isEnded()) {
            int min = Math.min(this.tailFramesLeft, 4096);
            this.tailFramesLeft -= min;
            int i = this.configuredChannels * min;
            if (this.shorts.length < i) {
                this.shorts = new short[i];
            }
            if (this.floats.length < i) {
                this.floats = new float[i];
            }
            float[] fArr = this.floats;
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            Arrays.fill(fArr, 0, i, 0.0f);
            if (!this.chainFailed) {
                try {
                    this.dsp.process(this.floats, min);
                } catch (Throwable th) {
                    this.chainFailed = true;
                    Log.e("SonoraAudioProcessor", "Effect chain failed in process; effects are off until the app restarts", th);
                }
            }
            if (this.chainFailed) {
                float[] fArr2 = this.floats;
                Intrinsics.checkNotNullParameter(fArr2, "<this>");
                Arrays.fill(fArr2, 0, i, 0.0f);
                this.tailFramesLeft = 0;
            }
            float[] src = this.floats;
            short[] dst = this.shorts;
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(dst, "dst");
            for (int i2 = 0; i2 < i; i2++) {
                float f = src[i2] * 32768.0f;
                int i3 = (int) (f + (f >= 0.0f ? 0.5f : -0.5f));
                int i4 = 32767;
                if (i3 <= 32767) {
                    i4 = -32768;
                    if (i3 >= -32768) {
                        dst[i2] = (short) i3;
                    }
                }
                i3 = i4;
                dst[i2] = (short) i3;
            }
            int i5 = i * 2;
            ByteBuffer replaceOutputBuffer = replaceOutputBuffer(i5);
            Intrinsics.checkNotNullExpressionValue(replaceOutputBuffer, "replaceOutputBuffer(...)");
            replaceOutputBuffer.asShortBuffer().put(this.shorts, 0, i);
            replaceOutputBuffer.limit(i5);
        }
        ByteBuffer output = super.getOutput();
        Intrinsics.checkNotNullExpressionValue(output, "getOutput(...)");
        return output;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
        return super.isEnded() && this.tailFramesLeft == 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        if (audioFormat.encoding != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        int i = audioFormat.channelCount;
        if (i == 1) {
            return new AudioProcessor.AudioFormat(audioFormat.sampleRate, 2, 2);
        }
        if (2 <= i && i < 9) {
            return audioFormat;
        }
        AudioProcessor.AudioFormat NOT_SET = AudioProcessor.AudioFormat.NOT_SET;
        Intrinsics.checkNotNullExpressionValue(NOT_SET, "NOT_SET");
        return NOT_SET;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onFlush() {
        int i;
        int i2;
        DspParams dspParams;
        int i3;
        AudioProcessor.AudioFormat inputAudioFormat = this.inputAudioFormat;
        Intrinsics.checkNotNullExpressionValue(inputAudioFormat, "inputAudioFormat");
        boolean z = !inputAudioFormat.equals(AudioProcessor.AudioFormat.NOT_SET) && 1 <= (i3 = inputAudioFormat.channelCount) && i3 < 9;
        if (z) {
            i = inputAudioFormat.channelCount;
            if (i == 1) {
                i = 2;
            }
        } else {
            i = this.configuredChannels;
        }
        boolean z2 = !this.sawEndOfStream ? this.fedSinceFlush || !this.lastFlushCarriedOn : this.endedForGood;
        this.lastFlushCarriedOn = z2;
        this.fedSinceFlush = false;
        this.sawEndOfStream = false;
        this.endedForGood = false;
        this.tailFramesLeft = 0;
        this.finalEndQueued = false;
        this.ringOutSeconds = 0.0d;
        if (!z2 && this.ahead) {
            this.ahead = false;
            Splitter splitter = this.seen;
            if (splitter != null && !this.chainFailed) {
                try {
                    this.dsp.update((DspParams) splitter.trimmer);
                } catch (Throwable th) {
                    this.chainFailed = true;
                    Log.e("SonoraAudioProcessor", "Effect chain failed in update; effects are off until the app restarts", th);
                }
            }
        }
        if (!z || ((i2 = inputAudioFormat.sampleRate) == this.configuredRate && i == this.configuredChannels)) {
            if (z2) {
                return;
            }
            if (!this.chainFailed) {
                try {
                    DspEngine dspEngine = (DspEngine) this.dsp.systemCallbacks;
                    dspEngine.getClass();
                    dspEngine.resetNanos = System.nanoTime();
                    dspEngine.resetPending = true;
                } catch (Throwable th2) {
                    this.chainFailed = true;
                    Log.e("SonoraAudioProcessor", "Effect chain failed in reset; effects are off until the app restarts", th2);
                }
            }
            resetMeter(this.configuredRate);
            return;
        }
        this.configuredRate = i2;
        this.configuredChannels = i;
        if (!this.chainFailed) {
            try {
                ((DspEngine) this.dsp.systemCallbacks).configure(inputAudioFormat.sampleRate, i);
            } catch (Throwable th3) {
                this.chainFailed = true;
                Log.e("SonoraAudioProcessor", "Effect chain failed in configure; effects are off until the app restarts", th3);
            }
        }
        Splitter splitter2 = this.seen;
        if (splitter2 == null) {
            dspParams = null;
        } else {
            boolean z3 = this.ahead;
            DspParams dspParams2 = (DspParams) splitter2.trimmer;
            if (!z3 || (dspParams = (DspParams) splitter2.strategy) == null) {
                dspParams = dspParams2;
            }
        }
        if (dspParams != null && !this.chainFailed) {
            try {
                this.dsp.update(dspParams);
            } catch (Throwable th4) {
                this.chainFailed = true;
                Log.e("SonoraAudioProcessor", "Effect chain failed in update; effects are off until the app restarts", th4);
            }
        }
        resetMeter(inputAudioFormat.sampleRate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r1.engineOn != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #2 {all -> 0x00f7, blocks: (B:17:0x002f, B:19:0x0043), top: B:16:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onQueueEndOfStream() {
        boolean z;
        DspEngine dspEngine;
        double d;
        double d2;
        int ceil;
        this.sawEndOfStream = true;
        int i = 0;
        if (this.finalEndOfStream) {
            Splitter splitter = this.pending;
            if (splitter == null) {
                splitter = this.seen;
            }
            if ((splitter != null ? (DspParams) splitter.strategy : null) == null) {
                z = true;
                this.endedForGood = z;
                this.tailFramesLeft = 0;
                this.ringOutSeconds = 0.0d;
                if (z && this.configuredRate > 0 && !this.chainFailed) {
                    try {
                        dspEngine = (DspEngine) this.dsp.systemCallbacks;
                        if (!((DspEngine.Staged) dspEngine.staged.get()).params.needsProcessing) {
                        }
                        if (this.chainFailed) {
                            try {
                                d = ((DspEngine.Staged) ((DspEngine) this.dsp.systemCallbacks).staged.get()).params.reverbTailSeconds;
                                try {
                                    DspEngine dspEngine2 = (DspEngine) this.dsp.systemCallbacks;
                                    DspParams dspParams = ((DspEngine.Staged) dspEngine2.staged.get()).params;
                                    if (dspParams.needsProcessing && dspParams.limiterEnabled) {
                                        d2 = Math.max(16, Math.min(1024, (int) (0.0015d * r7))) / dspEngine2.updateRate;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    this.chainFailed = true;
                                    Log.e("SonoraAudioProcessor", "Effect chain failed in tailSeconds; effects are off until the app restarts", th);
                                    d2 = 0.0d;
                                    double min = ((!Double.isInfinite(d) || Double.isNaN(d) || d <= 0.0d) ? 0.0d : Math.min(d, 3.0d)) + ((!Double.isInfinite(d2) || Double.isNaN(d2) || d2 <= 0.0d) ? 0.0d : Math.min(d2, 0.05d));
                                    if (!this.chainFailed) {
                                    }
                                    this.tailFramesLeft = i;
                                    this.ringOutSeconds = i > 0 ? min : 0.0d;
                                    if (this.finalEndOfStream) {
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                d = 0.0d;
                            }
                            d2 = 0.0d;
                        } else {
                            d = 0.0d;
                            d2 = 0.0d;
                        }
                        double min2 = ((!Double.isInfinite(d) || Double.isNaN(d) || d <= 0.0d) ? 0.0d : Math.min(d, 3.0d)) + ((!Double.isInfinite(d2) || Double.isNaN(d2) || d2 <= 0.0d) ? 0.0d : Math.min(d2, 0.05d));
                        if (!this.chainFailed && (ceil = (int) Math.ceil((this.configuredRate * min2) - 1.0E-6d)) >= 0) {
                            i = ceil;
                        }
                        this.tailFramesLeft = i;
                        this.ringOutSeconds = i > 0 ? min2 : 0.0d;
                    } catch (Throwable unused) {
                        this.chainFailed = true;
                    }
                }
                if (this.finalEndOfStream) {
                    this.finalEndQueuedAtMs = SystemClock.elapsedRealtime();
                    this.finalEndQueued = true;
                    return;
                }
                return;
            }
        }
        z = false;
        this.endedForGood = z;
        this.tailFramesLeft = 0;
        this.ringOutSeconds = 0.0d;
        if (z) {
            dspEngine = (DspEngine) this.dsp.systemCallbacks;
            if (!((DspEngine.Staged) dspEngine.staged.get()).params.needsProcessing) {
            }
            if (this.chainFailed) {
            }
            double min22 = ((!Double.isInfinite(d) || Double.isNaN(d) || d <= 0.0d) ? 0.0d : Math.min(d, 3.0d)) + ((!Double.isInfinite(d2) || Double.isNaN(d2) || d2 <= 0.0d) ? 0.0d : Math.min(d2, 0.05d));
            if (!this.chainFailed) {
                i = ceil;
            }
            this.tailFramesLeft = i;
            this.ringOutSeconds = i > 0 ? min22 : 0.0d;
        }
        if (this.finalEndOfStream) {
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onReset() {
        this.configuredRate = 0;
        this.configuredChannels = 2;
        this.sawEndOfStream = false;
        this.endedForGood = false;
        this.tailFramesLeft = 0;
        this.boundaryPending = false;
        this.ahead = false;
        this.fedSinceFlush = false;
        this.lastFlushCarriedOn = false;
        this.finalEndQueued = false;
        this.ringOutSeconds = 0.0d;
        this.shorts = new short[0];
        this.floats = new float[0];
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueInput(ByteBuffer byteBuffer) {
        int remaining;
        float[] fArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.inputAudioFormat.channelCount;
        if (i5 < 1 || i5 > 8 || (remaining = byteBuffer.remaining() / (i5 * 2)) <= 0) {
            return;
        }
        Splitter splitter = this.pending;
        if (splitter == null) {
            this.boundaryPending = false;
        } else {
            boolean z = splitter != this.seen;
            this.seen = splitter;
            if (this.boundaryPending) {
                this.boundaryPending = false;
                DspParams dspParams = (DspParams) splitter.strategy;
                if (dspParams != null) {
                    this.ahead = true;
                    this.aheadGeneration = splitter.limit;
                    if (!this.chainFailed) {
                        try {
                            this.dsp.update(dspParams);
                        } catch (Throwable th) {
                            this.chainFailed = true;
                            Log.e("SonoraAudioProcessor", "Effect chain failed in update; effects are off until the app restarts", th);
                        }
                    }
                } else {
                    this.ahead = false;
                }
            }
            if (z) {
                if (!this.ahead || splitter.limit != this.aheadGeneration) {
                    this.ahead = false;
                    if (!this.chainFailed) {
                        try {
                            this.dsp.update((DspParams) splitter.trimmer);
                        } catch (Throwable th2) {
                            this.chainFailed = true;
                            Log.e("SonoraAudioProcessor", "Effect chain failed in update; effects are off until the app restarts", th2);
                        }
                    }
                } else if (!this.chainFailed) {
                    try {
                        RequestService requestService = this.dsp;
                        DspParams dspParams2 = (DspParams) splitter.strategy;
                        if (dspParams2 == null) {
                            dspParams2 = (DspParams) splitter.trimmer;
                        }
                        requestService.update(dspParams2);
                    } catch (Throwable th3) {
                        this.chainFailed = true;
                        Log.e("SonoraAudioProcessor", "Effect chain failed in update; effects are off until the app restarts", th3);
                    }
                }
            }
        }
        this.fedSinceFlush = true;
        int i6 = i5 == 1 ? 2 : i5;
        int i7 = remaining * i5;
        int i8 = remaining * i6;
        if (this.shorts.length < i8) {
            this.shorts = new short[i8];
        }
        if (this.floats.length < i8) {
            this.floats = new float[i8];
        }
        byteBuffer.asShortBuffer().get(this.shorts, 0, i7);
        byteBuffer.position(byteBuffer.limit());
        int i9 = i8 * 2;
        ByteBuffer replaceOutputBuffer = replaceOutputBuffer(i9);
        Intrinsics.checkNotNullExpressionValue(replaceOutputBuffer, "replaceOutputBuffer(...)");
        String str = "dst";
        if (i5 == 1) {
            short[] src = this.shorts;
            float[] dst = this.floats;
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(dst, "dst");
            int i10 = 0;
            for (int i11 = 0; i11 < remaining; i11++) {
                float f = src[i11] / 32768.0f;
                dst[i10] = f;
                dst[i10 + 1] = f;
                i10 += 2;
            }
        } else {
            short[] src2 = this.shorts;
            float[] dst2 = this.floats;
            Intrinsics.checkNotNullParameter(src2, "src");
            Intrinsics.checkNotNullParameter(dst2, "dst");
            for (int i12 = 0; i12 < i8; i12++) {
                dst2[i12] = src2[i12] / 32768.0f;
            }
        }
        if (!this.chainFailed) {
            if (!this.chainFailed) {
                try {
                    this.dsp.process(this.floats, remaining);
                } catch (Throwable th4) {
                    i4 = 1;
                    this.chainFailed = true;
                    Log.e("SonoraAudioProcessor", "Effect chain failed in process; effects are off until the app restarts", th4);
                }
            }
            i4 = 1;
            if (this.chainFailed) {
                if (i5 == i4) {
                    short[] src3 = this.shorts;
                    float[] dst3 = this.floats;
                    Intrinsics.checkNotNullParameter(src3, "src");
                    Intrinsics.checkNotNullParameter(dst3, "dst");
                    int i13 = 0;
                    for (int i14 = 0; i14 < remaining; i14++) {
                        float f2 = src3[i14] / 32768.0f;
                        dst3[i13] = f2;
                        dst3[i13 + 1] = f2;
                        i13 += 2;
                    }
                } else {
                    short[] src4 = this.shorts;
                    float[] dst4 = this.floats;
                    Intrinsics.checkNotNullParameter(src4, "src");
                    Intrinsics.checkNotNullParameter(dst4, "dst");
                    for (int i15 = 0; i15 < i8; i15++) {
                        dst4[i15] = src4[i15] / 32768.0f;
                    }
                }
            }
        }
        if (this.metersEnabled && this.onLevels != null) {
            float[] fArr2 = this.floats;
            if (this.configuredRate > 0 && i6 == this.configuredChannels && this.block.length >= this.blockFrames * i6) {
                long j = this.inputTimeUs;
                if (j != this.anchorUs) {
                    this.anchorUs = j;
                    this.framesSinceAnchor = 0L;
                }
                int i16 = 0;
                while (i16 < remaining) {
                    int min = Math.min(this.blockFrames - this.blockFill, remaining - i16);
                    System.arraycopy(fArr2, i16 * i6, this.block, this.blockFill * i6, min * i6);
                    int i17 = this.blockFill + min;
                    this.blockFill = i17;
                    int i18 = i16 + min;
                    String str2 = str;
                    this.framesSinceAnchor += min;
                    int i19 = this.blockFrames;
                    if (i17 == i19) {
                        this.blockFill = 0;
                        float[] samples = this.block;
                        RealWeakMemoryCache realWeakMemoryCache = this.levelMeter;
                        realWeakMemoryCache.getClass();
                        Intrinsics.checkNotNullParameter(samples, "samples");
                        if (i19 > 0 && i6 > 0) {
                            int i20 = realWeakMemoryCache.operationsSinceCleanUp;
                            int max = Math.max(1, i19 / i20);
                            int i21 = 0;
                            while (i21 < i20) {
                                int i22 = i21 * max;
                                float[] fArr3 = fArr2;
                                int min2 = Math.min(i19, i22 + max);
                                if (i22 < min2) {
                                    int i23 = min2 * i6;
                                    i3 = i18;
                                    float f3 = 0.0f;
                                    for (int i24 = i22 * i6; i24 < i23; i24++) {
                                        float abs = Math.abs(samples[i24]);
                                        if (abs > f3) {
                                            f3 = abs;
                                        }
                                    }
                                    float[] fArr4 = (float[]) realWeakMemoryCache.cache;
                                    fArr4[i21] = Math.min(1.0f, Math.max(f3, fArr4[i21] * 0.72f));
                                } else {
                                    i3 = i18;
                                }
                                i21++;
                                fArr2 = fArr3;
                                i18 = i3;
                            }
                        }
                        fArr = fArr2;
                        i = i18;
                        i2 = remaining;
                        long j2 = ((this.framesSinceAnchor * 1000000) / this.configuredRate) + this.anchorUs;
                        int i25 = this.ringCount;
                        if (i25 == 64) {
                            this.ringHead = (this.ringHead + 1) % 64;
                            this.ringCount = i25 - 1;
                        }
                        int i26 = (this.ringHead + this.ringCount) % 64;
                        this.ringTimes[i26] = j2;
                        System.arraycopy((float[]) realWeakMemoryCache.cache, 0, this.ringLevels, i26 * 24, 24);
                        this.ringCount++;
                    } else {
                        fArr = fArr2;
                        i = i18;
                        i2 = remaining;
                    }
                    remaining = i2;
                    str = str2;
                    fArr2 = fArr;
                    i16 = i;
                }
            }
        }
        float[] src5 = this.floats;
        short[] sArr = this.shorts;
        Intrinsics.checkNotNullParameter(src5, "src");
        Intrinsics.checkNotNullParameter(sArr, str);
        for (int i27 = 0; i27 < i8; i27++) {
            float f4 = src5[i27] * 32768.0f;
            int i28 = (int) (f4 + (f4 >= 0.0f ? 0.5f : -0.5f));
            int i29 = 32767;
            if (i28 <= 32767) {
                i29 = -32768;
                if (i28 >= -32768) {
                    sArr[i27] = (short) i28;
                }
            }
            i28 = i29;
            sArr[i27] = (short) i28;
        }
        replaceOutputBuffer.asShortBuffer().put(this.shorts, 0, i8);
        replaceOutputBuffer.limit(i9);
    }

    public final void resetMeter(int i) {
        int i2 = i > 128000 ? 8192 : i > 64000 ? 4096 : 2048;
        this.blockFrames = i2;
        int length = this.block.length;
        int i3 = i2 * this.configuredChannels;
        if (length < i3) {
            this.block = new float[i3];
        }
        this.blockFill = 0;
        this.ringHead = 0;
        this.ringCount = 0;
        this.anchorUs = Long.MIN_VALUE;
        this.framesSinceAnchor = 0L;
        ArraysKt.fill$default((float[]) this.levelMeter.cache);
    }

    public final void setParams(DspParams dspParams, DspParams dspParams2, int i) {
        if (!this.chainFailed) {
            try {
                RequestService requestService = this.dsp;
                requestService.getClass();
                ((DspEngine) requestService.systemCallbacks).getClass();
                dspParams.eqGlobalGainDB(r0.updateRate);
                if (dspParams2 != null) {
                    RequestService requestService2 = this.dsp;
                    requestService2.getClass();
                    ((DspEngine) requestService2.systemCallbacks).getClass();
                    dspParams2.eqGlobalGainDB(r0.updateRate);
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        this.pending = new Splitter(dspParams, dspParams2, i);
    }
}
