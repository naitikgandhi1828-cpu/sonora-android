package com.sonora.player.audio;

/* loaded from: classes.dex */
public final class SonoraAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    public boolean ahead;
    public int aheadGeneration;
    public long anchorUs;
    public float[] block;
    public int blockFill;
    public int blockFrames;
    public boolean boundaryPending;
    public volatile boolean chainFailed;
    public int configuredChannels;
    public int configuredRate;
    public final coil.request.RequestService dsp;
    public boolean endedForGood;
    public boolean fedSinceFlush;
    public boolean finalEndOfStream;
    public volatile boolean finalEndQueued;
    public volatile long finalEndQueuedAtMs;
    public float[] floats;
    public long framesSinceAnchor;
    public long inputTimeUs;
    public boolean lastFlushCarriedOn;
    public long lastPublishMs;
    public final coil.memory.RealWeakMemoryCache levelMeter;
    public final android.os.Handler mainHandler;
    public volatile boolean metersEnabled;
    public final kotlin.jvm.functions.Function1 onLevels;
    public volatile com.google.common.base.Splitter pending;
    public final java.lang.Object publishLock;
    public final androidx.activity.ComponentDialog$$ExternalSyntheticLambda1 publishOnMain;
    public final float[] published;
    public int ringCount;
    public int ringHead;
    public final float[] ringLevels;
    public volatile double ringOutSeconds;
    public final long[] ringTimes;
    public boolean sawEndOfStream;
    public com.google.common.base.Splitter seen;
    public short[] shorts;
    public int tailFramesLeft;

    public SonoraAudioProcessor(coil.request.RequestService r2, kotlin.jvm.functions.Function1 r3) {
            r1 = this;
            r1.<init>()
            r1.dsp = r2
            r1.onLevels = r3
            r2 = 2
            r1.configuredChannels = r2
            r2 = 0
            short[] r3 = new short[r2]
            r1.shorts = r3
            float[] r3 = new float[r2]
            r1.floats = r3
            coil.memory.RealWeakMemoryCache r3 = new coil.memory.RealWeakMemoryCache
            r0 = 8
            r3.<init>(r0)
            r1.levelMeter = r3
            float[] r2 = new float[r2]
            r1.block = r2
            r2 = 2048(0x800, float:2.87E-42)
            r1.blockFrames = r2
            r2 = -9223372036854775808
            r1.anchorUs = r2
            r2 = 64
            long[] r2 = new long[r2]
            r1.ringTimes = r2
            r2 = 1536(0x600, float:2.152E-42)
            float[] r2 = new float[r2]
            r1.ringLevels = r2
            r2 = 24
            float[] r2 = new float[r2]
            r1.published = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.publishLock = r2
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            r1.mainHandler = r2
            androidx.activity.ComponentDialog$$ExternalSyntheticLambda1 r2 = new androidx.activity.ComponentDialog$$ExternalSyntheticLambda1
            r3 = 20
            r2.<init>(r3, r1)
            r1.publishOnMain = r2
            return
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final java.nio.ByteBuffer getOutput() {
            r8 = this;
            int r0 = r8.tailFramesLeft
            if (r0 <= 0) goto La6
            boolean r0 = super.isEnded()
            if (r0 == 0) goto La6
            int r0 = r8.tailFramesLeft
            r1 = 4096(0x1000, float:5.74E-42)
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r8.tailFramesLeft
            int r1 = r1 - r0
            r8.tailFramesLeft = r1
            int r1 = r8.configuredChannels
            int r1 = r1 * r0
            short[] r2 = r8.shorts
            int r2 = r2.length
            if (r2 >= r1) goto L23
            short[] r2 = new short[r1]
            r8.shorts = r2
        L23:
            float[] r2 = r8.floats
            int r2 = r2.length
            if (r2 >= r1) goto L2c
            float[] r2 = new float[r1]
            r8.floats = r2
        L2c:
            float[] r2 = r8.floats
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            r4 = 0
            r5 = 0
            java.util.Arrays.fill(r2, r4, r1, r5)
            boolean r2 = r8.chainFailed
            if (r2 != 0) goto L4f
            coil.request.RequestService r2 = r8.dsp     // Catch: java.lang.Throwable -> L44
            float[] r6 = r8.floats     // Catch: java.lang.Throwable -> L44
            r2.process(r6, r0)     // Catch: java.lang.Throwable -> L44
            goto L4f
        L44:
            r0 = move-exception
            r2 = 1
            r8.chainFailed = r2
            java.lang.String r2 = "SonoraAudioProcessor"
            java.lang.String r6 = "Effect chain failed in process; effects are off until the app restarts"
            android.util.Log.e(r2, r6, r0)
        L4f:
            boolean r0 = r8.chainFailed
            if (r0 == 0) goto L5d
            float[] r0 = r8.floats
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            java.util.Arrays.fill(r0, r4, r1, r5)
            r8.tailFramesLeft = r4
        L5d:
            float[] r0 = r8.floats
            short[] r2 = r8.shorts
            java.lang.String r3 = "src"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            java.lang.String r3 = "dst"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            r3 = r4
        L6c:
            if (r3 >= r1) goto L8f
            r6 = r0[r3]
            r7 = 1191182336(0x47000000, float:32768.0)
            float r6 = r6 * r7
            int r7 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r7 < 0) goto L7a
            r7 = 1056964608(0x3f000000, float:0.5)
            goto L7c
        L7a:
            r7 = -1090519040(0xffffffffbf000000, float:-0.5)
        L7c:
            float r6 = r6 + r7
            int r6 = (int) r6
            r7 = 32767(0x7fff, float:4.5916E-41)
            if (r6 <= r7) goto L84
        L82:
            r6 = r7
            goto L89
        L84:
            r7 = -32768(0xffffffffffff8000, float:NaN)
            if (r6 >= r7) goto L89
            goto L82
        L89:
            short r6 = (short) r6
            r2[r3] = r6
            int r3 = r3 + 1
            goto L6c
        L8f:
            int r0 = r1 * 2
            java.nio.ByteBuffer r2 = r8.replaceOutputBuffer(r0)
            java.lang.String r3 = "replaceOutputBuffer(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.nio.ShortBuffer r3 = r2.asShortBuffer()
            short[] r5 = r8.shorts
            r3.put(r5, r4, r1)
            r2.limit(r0)
        La6:
            java.nio.ByteBuffer r8 = super.getOutput()
            java.lang.String r0 = "getOutput(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            return r8
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
            r1 = this;
            boolean r0 = super.isEnded()
            if (r0 == 0) goto Lc
            int r1 = r1.tailFramesLeft
            if (r1 != 0) goto Lc
            r1 = 1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            return r1
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final androidx.media3.common.audio.AudioProcessor.AudioFormat onConfigure(androidx.media3.common.audio.AudioProcessor.AudioFormat r3) {
            r2 = this;
            int r2 = r3.encoding
            r0 = 2
            if (r2 != r0) goto L22
            r2 = 1
            int r1 = r3.channelCount
            if (r1 != r2) goto L13
            androidx.media3.common.audio.AudioProcessor$AudioFormat r2 = new androidx.media3.common.audio.AudioProcessor$AudioFormat
            int r3 = r3.sampleRate
            r2.<init>(r3, r0, r0)
            r3 = r2
            goto L21
        L13:
            if (r0 > r1) goto L1a
            r2 = 9
            if (r1 >= r2) goto L1a
            goto L21
        L1a:
            androidx.media3.common.audio.AudioProcessor$AudioFormat r3 = androidx.media3.common.audio.AudioProcessor.AudioFormat.NOT_SET
            java.lang.String r2 = "NOT_SET"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
        L21:
            return r3
        L22:
            androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException r2 = new androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onFlush() {
            r9 = this;
            androidx.media3.common.audio.AudioProcessor$AudioFormat r0 = r9.inputAudioFormat
            java.lang.String r1 = "inputAudioFormat"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.media3.common.audio.AudioProcessor$AudioFormat r1 = androidx.media3.common.audio.AudioProcessor.AudioFormat.NOT_SET
            boolean r1 = r0.equals(r1)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L1b
            int r1 = r0.channelCount
            if (r2 > r1) goto L1b
            r4 = 9
            if (r1 >= r4) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = r3
        L1c:
            if (r1 == 0) goto L24
            int r4 = r0.channelCount
            if (r4 != r2) goto L26
            r4 = 2
            goto L26
        L24:
            int r4 = r9.configuredChannels
        L26:
            boolean r5 = r9.sawEndOfStream
            if (r5 == 0) goto L32
            boolean r5 = r9.endedForGood
            if (r5 != 0) goto L30
        L2e:
            r5 = r2
            goto L3b
        L30:
            r5 = r3
            goto L3b
        L32:
            boolean r5 = r9.fedSinceFlush
            if (r5 != 0) goto L30
            boolean r5 = r9.lastFlushCarriedOn
            if (r5 == 0) goto L30
            goto L2e
        L3b:
            r9.lastFlushCarriedOn = r5
            r9.fedSinceFlush = r3
            r9.sawEndOfStream = r3
            r9.endedForGood = r3
            r9.tailFramesLeft = r3
            r9.finalEndQueued = r3
            r6 = 0
            r9.ringOutSeconds = r6
            java.lang.String r6 = "Effect chain failed in update; effects are off until the app restarts"
            java.lang.String r7 = "SonoraAudioProcessor"
            if (r5 != 0) goto L6f
            boolean r8 = r9.ahead
            if (r8 == 0) goto L6f
            r9.ahead = r3
            com.google.common.base.Splitter r3 = r9.seen
            if (r3 == 0) goto L6f
            boolean r8 = r9.chainFailed
            if (r8 != 0) goto L6f
            coil.request.RequestService r8 = r9.dsp     // Catch: java.lang.Throwable -> L69
            java.lang.Object r3 = r3.trimmer     // Catch: java.lang.Throwable -> L69
            com.sonora.player.audio.dsp.DspParams r3 = (com.sonora.player.audio.dsp.DspParams) r3     // Catch: java.lang.Throwable -> L69
            r8.update(r3)     // Catch: java.lang.Throwable -> L69
            goto L6f
        L69:
            r3 = move-exception
            r9.chainFailed = r2
            android.util.Log.e(r7, r6, r3)
        L6f:
            if (r1 == 0) goto Lc4
            int r1 = r0.sampleRate
            int r3 = r9.configuredRate
            if (r1 != r3) goto L7b
            int r3 = r9.configuredChannels
            if (r4 == r3) goto Lc4
        L7b:
            r9.configuredRate = r1
            r9.configuredChannels = r4
            boolean r1 = r9.chainFailed
            if (r1 != 0) goto L97
            coil.request.RequestService r1 = r9.dsp     // Catch: java.lang.Throwable -> L8f
            int r3 = r0.sampleRate     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r1 = r1.systemCallbacks     // Catch: java.lang.Throwable -> L8f
            com.sonora.player.audio.dsp.DspEngine r1 = (com.sonora.player.audio.dsp.DspEngine) r1     // Catch: java.lang.Throwable -> L8f
            r1.configure(r3, r4)     // Catch: java.lang.Throwable -> L8f
            goto L97
        L8f:
            r1 = move-exception
            r9.chainFailed = r2
            java.lang.String r3 = "Effect chain failed in configure; effects are off until the app restarts"
            android.util.Log.e(r7, r3, r1)
        L97:
            com.google.common.base.Splitter r1 = r9.seen
            if (r1 != 0) goto L9d
            r1 = 0
            goto Lac
        L9d:
            boolean r3 = r9.ahead
            java.lang.Object r4 = r1.trimmer
            com.sonora.player.audio.dsp.DspParams r4 = (com.sonora.player.audio.dsp.DspParams) r4
            if (r3 == 0) goto Lab
            java.lang.Object r1 = r1.strategy
            com.sonora.player.audio.dsp.DspParams r1 = (com.sonora.player.audio.dsp.DspParams) r1
            if (r1 != 0) goto Lac
        Lab:
            r1 = r4
        Lac:
            if (r1 == 0) goto Lbe
            boolean r3 = r9.chainFailed
            if (r3 != 0) goto Lbe
            coil.request.RequestService r3 = r9.dsp     // Catch: java.lang.Throwable -> Lb8
            r3.update(r1)     // Catch: java.lang.Throwable -> Lb8
            goto Lbe
        Lb8:
            r1 = move-exception
            r9.chainFailed = r2
            android.util.Log.e(r7, r6, r1)
        Lbe:
            int r0 = r0.sampleRate
            r9.resetMeter(r0)
            goto Le9
        Lc4:
            if (r5 != 0) goto Le9
            boolean r0 = r9.chainFailed
            if (r0 != 0) goto Le4
            coil.request.RequestService r0 = r9.dsp     // Catch: java.lang.Throwable -> Ldc
            java.lang.Object r0 = r0.systemCallbacks     // Catch: java.lang.Throwable -> Ldc
            com.sonora.player.audio.dsp.DspEngine r0 = (com.sonora.player.audio.dsp.DspEngine) r0     // Catch: java.lang.Throwable -> Ldc
            r0.getClass()     // Catch: java.lang.Throwable -> Ldc
            long r3 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> Ldc
            r0.resetNanos = r3     // Catch: java.lang.Throwable -> Ldc
            r0.resetPending = r2     // Catch: java.lang.Throwable -> Ldc
            goto Le4
        Ldc:
            r0 = move-exception
            r9.chainFailed = r2
            java.lang.String r1 = "Effect chain failed in reset; effects are off until the app restarts"
            android.util.Log.e(r7, r1, r0)
        Le4:
            int r0 = r9.configuredRate
            r9.resetMeter(r0)
        Le9:
            return
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onQueueEndOfStream() {
            r11 = this;
            r0 = 1
            r11.sawEndOfStream = r0
            boolean r1 = r11.finalEndOfStream
            r2 = 0
            if (r1 == 0) goto L1a
            com.google.common.base.Splitter r1 = r11.pending
            if (r1 != 0) goto Le
            com.google.common.base.Splitter r1 = r11.seen
        Le:
            if (r1 == 0) goto L15
            java.lang.Object r1 = r1.strategy
            com.sonora.player.audio.dsp.DspParams r1 = (com.sonora.player.audio.dsp.DspParams) r1
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 != 0) goto L1a
            r1 = r0
            goto L1b
        L1a:
            r1 = r2
        L1b:
            r11.endedForGood = r1
            r11.tailFramesLeft = r2
            r3 = 0
            r11.ringOutSeconds = r3
            if (r1 == 0) goto Lf9
            int r1 = r11.configuredRate
            if (r1 <= 0) goto Lf9
            boolean r1 = r11.chainFailed
            if (r1 == 0) goto L2f
            goto Lf9
        L2f:
            coil.request.RequestService r1 = r11.dsp     // Catch: java.lang.Throwable -> Lf7
            java.lang.Object r1 = r1.systemCallbacks     // Catch: java.lang.Throwable -> Lf7
            com.sonora.player.audio.dsp.DspEngine r1 = (com.sonora.player.audio.dsp.DspEngine) r1     // Catch: java.lang.Throwable -> Lf7
            java.util.concurrent.atomic.AtomicReference r5 = r1.staged     // Catch: java.lang.Throwable -> Lf7
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> Lf7
            com.sonora.player.audio.dsp.DspEngine$Staged r5 = (com.sonora.player.audio.dsp.DspEngine.Staged) r5     // Catch: java.lang.Throwable -> Lf7
            com.sonora.player.audio.dsp.DspParams r5 = r5.params     // Catch: java.lang.Throwable -> Lf7
            boolean r5 = r5.needsProcessing     // Catch: java.lang.Throwable -> Lf7
            if (r5 != 0) goto L47
            boolean r1 = r1.engineOn     // Catch: java.lang.Throwable -> Lf7
            if (r1 == 0) goto Lf9
        L47:
            boolean r1 = r11.chainFailed
            if (r1 != 0) goto La1
            coil.request.RequestService r1 = r11.dsp     // Catch: java.lang.Throwable -> L95
            java.lang.Object r1 = r1.systemCallbacks     // Catch: java.lang.Throwable -> L95
            com.sonora.player.audio.dsp.DspEngine r1 = (com.sonora.player.audio.dsp.DspEngine) r1     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.atomic.AtomicReference r1 = r1.staged     // Catch: java.lang.Throwable -> L95
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L95
            com.sonora.player.audio.dsp.DspEngine$Staged r1 = (com.sonora.player.audio.dsp.DspEngine.Staged) r1     // Catch: java.lang.Throwable -> L95
            com.sonora.player.audio.dsp.DspParams r1 = r1.params     // Catch: java.lang.Throwable -> L95
            double r5 = r1.reverbTailSeconds     // Catch: java.lang.Throwable -> L95
            coil.request.RequestService r1 = r11.dsp     // Catch: java.lang.Throwable -> L91
            java.lang.Object r1 = r1.systemCallbacks     // Catch: java.lang.Throwable -> L91
            com.sonora.player.audio.dsp.DspEngine r1 = (com.sonora.player.audio.dsp.DspEngine) r1     // Catch: java.lang.Throwable -> L91
            java.util.concurrent.atomic.AtomicReference r7 = r1.staged     // Catch: java.lang.Throwable -> L91
            java.lang.Object r7 = r7.get()     // Catch: java.lang.Throwable -> L91
            com.sonora.player.audio.dsp.DspEngine$Staged r7 = (com.sonora.player.audio.dsp.DspEngine.Staged) r7     // Catch: java.lang.Throwable -> L91
            com.sonora.player.audio.dsp.DspParams r7 = r7.params     // Catch: java.lang.Throwable -> L91
            boolean r8 = r7.needsProcessing     // Catch: java.lang.Throwable -> L91
            if (r8 == 0) goto L8f
            boolean r7 = r7.limiterEnabled     // Catch: java.lang.Throwable -> L91
            if (r7 != 0) goto L76
            goto L8f
        L76:
            int r1 = r1.updateRate     // Catch: java.lang.Throwable -> L91
            double r7 = (double) r1     // Catch: java.lang.Throwable -> L91
            r9 = 4564560351926583034(0x3f589374bc6a7efa, double:0.0015)
            double r9 = r9 * r7
            int r1 = (int) r9     // Catch: java.lang.Throwable -> L91
            r9 = 1024(0x400, float:1.435E-42)
            int r1 = java.lang.Math.min(r9, r1)     // Catch: java.lang.Throwable -> L91
            r9 = 16
            int r1 = java.lang.Math.max(r9, r1)     // Catch: java.lang.Throwable -> L91
            double r9 = (double) r1
            double r9 = r9 / r7
            goto La3
        L8f:
            r9 = r3
            goto La3
        L91:
            r1 = move-exception
            goto L97
        L93:
            r5 = r3
            goto L97
        L95:
            r1 = move-exception
            goto L93
        L97:
            r11.chainFailed = r0
            java.lang.String r7 = "SonoraAudioProcessor"
            java.lang.String r8 = "Effect chain failed in tailSeconds; effects are off until the app restarts"
            android.util.Log.e(r7, r8, r1)
            goto L8f
        La1:
            r5 = r3
            r9 = r5
        La3:
            boolean r1 = java.lang.Double.isInfinite(r5)
            if (r1 != 0) goto Lba
            boolean r1 = java.lang.Double.isNaN(r5)
            if (r1 != 0) goto Lba
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto Lba
            r7 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r5 = java.lang.Math.min(r5, r7)
            goto Lbb
        Lba:
            r5 = r3
        Lbb:
            boolean r1 = java.lang.Double.isInfinite(r9)
            if (r1 != 0) goto Ld5
            boolean r1 = java.lang.Double.isNaN(r9)
            if (r1 != 0) goto Ld5
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 <= 0) goto Ld5
            r7 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            double r7 = java.lang.Math.min(r9, r7)
            goto Ld6
        Ld5:
            r7 = r3
        Ld6:
            double r5 = r5 + r7
            boolean r1 = r11.chainFailed
            if (r1 == 0) goto Ldc
            goto Lef
        Ldc:
            int r1 = r11.configuredRate
            double r7 = (double) r1
            double r7 = r7 * r5
            r9 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            double r7 = r7 - r9
            double r7 = java.lang.Math.ceil(r7)
            int r1 = (int) r7
            if (r1 >= 0) goto Lee
            goto Lef
        Lee:
            r2 = r1
        Lef:
            r11.tailFramesLeft = r2
            if (r2 <= 0) goto Lf4
            r3 = r5
        Lf4:
            r11.ringOutSeconds = r3
            goto Lf9
        Lf7:
            r11.chainFailed = r0
        Lf9:
            boolean r1 = r11.finalEndOfStream
            if (r1 == 0) goto L105
            long r1 = android.os.SystemClock.elapsedRealtime()
            r11.finalEndQueuedAtMs = r1
            r11.finalEndQueued = r0
        L105:
            return
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onReset() {
            r3 = this;
            r0 = 0
            r3.configuredRate = r0
            r1 = 2
            r3.configuredChannels = r1
            r3.sawEndOfStream = r0
            r3.endedForGood = r0
            r3.tailFramesLeft = r0
            r3.boundaryPending = r0
            r3.ahead = r0
            r3.fedSinceFlush = r0
            r3.lastFlushCarriedOn = r0
            r3.finalEndQueued = r0
            r1 = 0
            r3.ringOutSeconds = r1
            short[] r1 = new short[r0]
            r3.shorts = r1
            float[] r0 = new float[r0]
            r3.floats = r0
            return
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueInput(java.nio.ByteBuffer r23) {
            r22 = this;
            r1 = r22
            androidx.media3.common.audio.AudioProcessor$AudioFormat r0 = r1.inputAudioFormat
            int r2 = r0.channelCount
            r3 = 1
            if (r2 < r3) goto L2ad
            r0 = 8
            if (r2 <= r0) goto Lf
            goto L2ad
        Lf:
            int r0 = r23.remaining()
            int r4 = r2 * 2
            int r4 = r0 / r4
            if (r4 > 0) goto L1a
            return
        L1a:
            com.google.common.base.Splitter r0 = r1.pending
            java.lang.String r5 = "SonoraAudioProcessor"
            r6 = 0
            if (r0 != 0) goto L25
            r1.boundaryPending = r6
            goto L94
        L25:
            com.google.common.base.Splitter r7 = r1.seen
            if (r0 == r7) goto L2b
            r7 = r3
            goto L2c
        L2b:
            r7 = r6
        L2c:
            r1.seen = r0
            boolean r8 = r1.boundaryPending
            java.lang.String r9 = "Effect chain failed in update; effects are off until the app restarts"
            if (r8 == 0) goto L55
            r1.boundaryPending = r6
            java.lang.Object r8 = r0.strategy
            com.sonora.player.audio.dsp.DspParams r8 = (com.sonora.player.audio.dsp.DspParams) r8
            if (r8 == 0) goto L53
            r1.ahead = r3
            int r0 = r0.limit
            r1.aheadGeneration = r0
            boolean r0 = r1.chainFailed
            if (r0 != 0) goto L94
            coil.request.RequestService r0 = r1.dsp     // Catch: java.lang.Throwable -> L4c
            r0.update(r8)     // Catch: java.lang.Throwable -> L4c
            goto L94
        L4c:
            r0 = move-exception
            r1.chainFailed = r3
            android.util.Log.e(r5, r9, r0)
            goto L94
        L53:
            r1.ahead = r6
        L55:
            if (r7 != 0) goto L58
            goto L94
        L58:
            boolean r7 = r1.ahead
            if (r7 == 0) goto L7e
            int r7 = r0.limit
            int r8 = r1.aheadGeneration
            if (r7 != r8) goto L7e
            boolean r7 = r1.chainFailed
            if (r7 != 0) goto L94
            coil.request.RequestService r7 = r1.dsp     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = r0.strategy     // Catch: java.lang.Throwable -> L77
            com.sonora.player.audio.dsp.DspParams r8 = (com.sonora.player.audio.dsp.DspParams) r8     // Catch: java.lang.Throwable -> L77
            if (r8 != 0) goto L73
            java.lang.Object r0 = r0.trimmer     // Catch: java.lang.Throwable -> L77
            r8 = r0
            com.sonora.player.audio.dsp.DspParams r8 = (com.sonora.player.audio.dsp.DspParams) r8     // Catch: java.lang.Throwable -> L77
        L73:
            r7.update(r8)     // Catch: java.lang.Throwable -> L77
            goto L94
        L77:
            r0 = move-exception
            r1.chainFailed = r3
            android.util.Log.e(r5, r9, r0)
            goto L94
        L7e:
            r1.ahead = r6
            boolean r7 = r1.chainFailed
            if (r7 != 0) goto L94
            coil.request.RequestService r7 = r1.dsp     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r0 = r0.trimmer     // Catch: java.lang.Throwable -> L8e
            com.sonora.player.audio.dsp.DspParams r0 = (com.sonora.player.audio.dsp.DspParams) r0     // Catch: java.lang.Throwable -> L8e
            r7.update(r0)     // Catch: java.lang.Throwable -> L8e
            goto L94
        L8e:
            r0 = move-exception
            r1.chainFailed = r3
            android.util.Log.e(r5, r9, r0)
        L94:
            r1.fedSinceFlush = r3
            r7 = 2
            if (r2 != r3) goto L9b
            r8 = r7
            goto L9c
        L9b:
            r8 = r2
        L9c:
            int r0 = r4 * r2
            int r9 = r4 * r8
            short[] r10 = r1.shorts
            int r10 = r10.length
            if (r10 >= r9) goto La9
            short[] r10 = new short[r9]
            r1.shorts = r10
        La9:
            float[] r10 = r1.floats
            int r10 = r10.length
            if (r10 >= r9) goto Lb2
            float[] r10 = new float[r9]
            r1.floats = r10
        Lb2:
            java.nio.ShortBuffer r10 = r23.asShortBuffer()
            short[] r11 = r1.shorts
            r10.get(r11, r6, r0)
            int r0 = r23.limit()
            r10 = r23
            r10.position(r0)
            int r10 = r9 * 2
            java.nio.ByteBuffer r11 = r1.replaceOutputBuffer(r10)
            java.lang.String r0 = "replaceOutputBuffer(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
            r12 = 1191182336(0x47000000, float:32768.0)
            java.lang.String r13 = "dst"
            java.lang.String r14 = "src"
            if (r2 != r3) goto Lf5
            short[] r0 = r1.shorts
            float[] r15 = r1.floats
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r13)
            r16 = r6
        Le3:
            if (r6 >= r4) goto L10b
            short r3 = r0[r6]
            float r3 = (float) r3
            float r3 = r3 / r12
            r15[r16] = r3
            int r17 = r16 + 1
            r15[r17] = r3
            int r16 = r16 + 2
            int r6 = r6 + 1
            r3 = 1
            goto Le3
        Lf5:
            short[] r0 = r1.shorts
            float[] r3 = r1.floats
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r13)
            r6 = 0
        L100:
            if (r6 >= r9) goto L10b
            short r15 = r0[r6]
            float r15 = (float) r15
            float r15 = r15 / r12
            r3[r6] = r15
            int r6 = r6 + 1
            goto L100
        L10b:
            boolean r0 = r1.chainFailed
            if (r0 != 0) goto L160
            boolean r0 = r1.chainFailed
            if (r0 != 0) goto L127
            coil.request.RequestService r0 = r1.dsp     // Catch: java.lang.Throwable -> L11d
            float[] r3 = r1.floats     // Catch: java.lang.Throwable -> L11d
            r0.process(r3, r4)     // Catch: java.lang.Throwable -> L11d
            goto L127
        L11b:
            r3 = 1
            goto L11f
        L11d:
            r0 = move-exception
            goto L11b
        L11f:
            r1.chainFailed = r3
            java.lang.String r6 = "Effect chain failed in process; effects are off until the app restarts"
            android.util.Log.e(r5, r6, r0)
            goto L128
        L127:
            r3 = 1
        L128:
            boolean r0 = r1.chainFailed
            if (r0 == 0) goto L160
            if (r2 != r3) goto L14a
            short[] r0 = r1.shorts
            float[] r2 = r1.floats
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r13)
            r3 = 0
            r5 = 0
        L13a:
            if (r3 >= r4) goto L160
            short r6 = r0[r3]
            float r6 = (float) r6
            float r6 = r6 / r12
            r2[r5] = r6
            int r15 = r5 + 1
            r2[r15] = r6
            int r5 = r5 + r7
            int r3 = r3 + 1
            goto L13a
        L14a:
            short[] r0 = r1.shorts
            float[] r2 = r1.floats
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r13)
            r3 = 0
        L155:
            if (r3 >= r9) goto L160
            short r5 = r0[r3]
            float r5 = (float) r5
            float r5 = r5 / r12
            r2[r3] = r5
            int r3 = r3 + 1
            goto L155
        L160:
            boolean r0 = r1.metersEnabled
            if (r0 == 0) goto L26d
            kotlin.jvm.functions.Function1 r0 = r1.onLevels
            if (r0 == 0) goto L26d
            float[] r0 = r1.floats
            int r3 = r1.configuredRate
            if (r3 <= 0) goto L26d
            int r3 = r1.configuredChannels
            if (r8 != r3) goto L26d
            float[] r3 = r1.block
            int r3 = r3.length
            int r5 = r1.blockFrames
            int r5 = r5 * r8
            if (r3 >= r5) goto L17c
            goto L26d
        L17c:
            long r5 = r1.inputTimeUs
            long r2 = r1.anchorUs
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 == 0) goto L18a
            r1.anchorUs = r5
            r2 = 0
            r1.framesSinceAnchor = r2
        L18a:
            r2 = 0
        L18b:
            if (r2 >= r4) goto L26d
            int r3 = r1.blockFrames
            int r5 = r1.blockFill
            int r3 = r3 - r5
            int r5 = r4 - r2
            int r3 = java.lang.Math.min(r3, r5)
            int r5 = r2 * r8
            float[] r6 = r1.block
            int r7 = r1.blockFill
            int r7 = r7 * r8
            int r15 = r3 * r8
            java.lang.System.arraycopy(r0, r5, r6, r7, r15)
            int r5 = r1.blockFill
            int r5 = r5 + r3
            r1.blockFill = r5
            int r2 = r2 + r3
            long r6 = r1.framesSinceAnchor
            r16 = r13
            long r12 = (long) r3
            long r6 = r6 + r12
            r1.framesSinceAnchor = r6
            int r3 = r1.blockFrames
            if (r5 != r3) goto L25c
            r5 = 0
            r1.blockFill = r5
            float[] r5 = r1.block
            coil.memory.RealWeakMemoryCache r6 = r1.levelMeter
            r6.getClass()
            java.lang.String r7 = "samples"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
            if (r3 <= 0) goto L219
            if (r8 > 0) goto L1ca
            goto L219
        L1ca:
            int r7 = r6.operationsSinceCleanUp
            int r12 = r3 / r7
            r13 = 1
            int r12 = java.lang.Math.max(r13, r12)
            r13 = 0
        L1d4:
            if (r13 >= r7) goto L219
            int r15 = r13 * r12
            r18 = r0
            int r0 = r15 + r12
            int r0 = java.lang.Math.min(r3, r0)
            if (r15 >= r0) goto L210
            int r15 = r15 * r8
            int r0 = r0 * r8
            r19 = r2
            r2 = 0
        L1e7:
            if (r15 >= r0) goto L1f8
            r20 = r5[r15]
            float r20 = java.lang.Math.abs(r20)
            int r21 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r21 <= 0) goto L1f5
            r2 = r20
        L1f5:
            int r15 = r15 + 1
            goto L1e7
        L1f8:
            java.lang.Object r0 = r6.cache
            float[] r0 = (float[]) r0
            r15 = r0[r13]
            r20 = 1060655596(0x3f3851ec, float:0.72)
            float r15 = r15 * r20
            float r2 = java.lang.Math.max(r2, r15)
            r15 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r15, r2)
            r0[r13] = r2
            goto L212
        L210:
            r19 = r2
        L212:
            int r13 = r13 + 1
            r0 = r18
            r2 = r19
            goto L1d4
        L219:
            r18 = r0
            r19 = r2
            long r2 = r1.anchorUs
            long r12 = r1.framesSinceAnchor
            r20 = 1000000(0xf4240, double:4.940656E-318)
            long r12 = r12 * r20
            int r0 = r1.configuredRate
            r7 = r4
            long r4 = (long) r0
            long r12 = r12 / r4
            long r12 = r12 + r2
            int r0 = r1.ringCount
            r2 = 64
            if (r0 != r2) goto L23d
            int r3 = r1.ringHead
            r4 = 1
            int r3 = r3 + r4
            int r3 = r3 % r2
            r1.ringHead = r3
            int r0 = r0 + (-1)
            r1.ringCount = r0
        L23d:
            int r0 = r1.ringHead
            int r3 = r1.ringCount
            int r0 = r0 + r3
            int r0 = r0 % r2
            long[] r2 = r1.ringTimes
            r2[r0] = r12
            java.lang.Object r2 = r6.cache
            float[] r2 = (float[]) r2
            int r0 = r0 * 24
            float[] r3 = r1.ringLevels
            r4 = 24
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r3, r0, r4)
            int r0 = r1.ringCount
            r2 = 1
            int r0 = r0 + r2
            r1.ringCount = r0
            goto L262
        L25c:
            r18 = r0
            r19 = r2
            r7 = r4
            r2 = 1
        L262:
            r4 = r7
            r13 = r16
            r0 = r18
            r2 = r19
            r12 = 1191182336(0x47000000, float:32768.0)
            goto L18b
        L26d:
            r16 = r13
            float[] r0 = r1.floats
            short[] r2 = r1.shorts
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r14)
            r3 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            r5 = 0
        L27c:
            if (r5 >= r9) goto L2a0
            r3 = r0[r5]
            r4 = 1191182336(0x47000000, float:32768.0)
            float r3 = r3 * r4
            r6 = 0
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 < 0) goto L28b
            r7 = 1056964608(0x3f000000, float:0.5)
            goto L28d
        L28b:
            r7 = -1090519040(0xffffffffbf000000, float:-0.5)
        L28d:
            float r3 = r3 + r7
            int r3 = (int) r3
            r7 = 32767(0x7fff, float:4.5916E-41)
            if (r3 <= r7) goto L295
        L293:
            r3 = r7
            goto L29a
        L295:
            r7 = -32768(0xffffffffffff8000, float:NaN)
            if (r3 >= r7) goto L29a
            goto L293
        L29a:
            short r3 = (short) r3
            r2[r5] = r3
            int r5 = r5 + 1
            goto L27c
        L2a0:
            java.nio.ShortBuffer r0 = r11.asShortBuffer()
            short[] r1 = r1.shorts
            r2 = 0
            r0.put(r1, r2, r9)
            r11.limit(r10)
        L2ad:
            return
    }

    public final void resetMeter(int r3) {
            r2 = this;
            r0 = 128000(0x1f400, float:1.79366E-40)
            if (r3 <= r0) goto L8
            r3 = 8192(0x2000, float:1.148E-41)
            goto L12
        L8:
            r0 = 64000(0xfa00, float:8.9683E-41)
            if (r3 <= r0) goto L10
            r3 = 4096(0x1000, float:5.74E-42)
            goto L12
        L10:
            r3 = 2048(0x800, float:2.87E-42)
        L12:
            r2.blockFrames = r3
            float[] r0 = r2.block
            int r0 = r0.length
            int r1 = r2.configuredChannels
            int r3 = r3 * r1
            if (r0 >= r3) goto L20
            float[] r3 = new float[r3]
            r2.block = r3
        L20:
            r3 = 0
            r2.blockFill = r3
            r2.ringHead = r3
            r2.ringCount = r3
            r0 = -9223372036854775808
            r2.anchorUs = r0
            r0 = 0
            r2.framesSinceAnchor = r0
            coil.memory.RealWeakMemoryCache r2 = r2.levelMeter
            java.lang.Object r2 = r2.cache
            float[] r2 = (float[]) r2
            kotlin.collections.ArraysKt.fill$default(r2)
            return
    }

    public final void setParams(com.sonora.player.audio.dsp.DspParams r3, com.sonora.player.audio.dsp.DspParams r4, int r5) {
            r2 = this;
            boolean r0 = r2.chainFailed
            if (r0 != 0) goto L2f
            coil.request.RequestService r0 = r2.dsp     // Catch: java.lang.Throwable -> L2b
            r0.getClass()     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r0 = r0.systemCallbacks     // Catch: java.lang.Throwable -> L2b
            com.sonora.player.audio.dsp.DspEngine r0 = (com.sonora.player.audio.dsp.DspEngine) r0     // Catch: java.lang.Throwable -> L2b
            r0.getClass()     // Catch: java.lang.Throwable -> L2b
            int r0 = r0.updateRate     // Catch: java.lang.Throwable -> L2b
            double r0 = (double) r0     // Catch: java.lang.Throwable -> L2b
            r3.eqGlobalGainDB(r0)     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L2f
            coil.request.RequestService r0 = r2.dsp     // Catch: java.lang.Throwable -> L2b
            r0.getClass()     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r0 = r0.systemCallbacks     // Catch: java.lang.Throwable -> L2b
            com.sonora.player.audio.dsp.DspEngine r0 = (com.sonora.player.audio.dsp.DspEngine) r0     // Catch: java.lang.Throwable -> L2b
            r0.getClass()     // Catch: java.lang.Throwable -> L2b
            int r0 = r0.updateRate     // Catch: java.lang.Throwable -> L2b
            double r0 = (double) r0     // Catch: java.lang.Throwable -> L2b
            r4.eqGlobalGainDB(r0)     // Catch: java.lang.Throwable -> L2b
            goto L2f
        L2b:
            r0 = move-exception
            kotlin.ResultKt.createFailure(r0)
        L2f:
            com.google.common.base.Splitter r0 = new com.google.common.base.Splitter
            r0.<init>(r3, r4, r5)
            r2.pending = r0
            return
    }
}
