package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public final class DspEngine {
    public com.sonora.player.audio.dsp.DspEngine.Staged applied;
    public float[][] ch;
    public int channels;
    public boolean configured;
    public final float[] dryL;
    public final float[] dryR;
    public final com.sonora.player.audio.dsp.SonoraDspUnit dsp;
    public volatile boolean engineOn;
    public final com.sonora.player.audio.dsp.BiquadBank eq;
    public final float[] fade;
    public boolean flowing;
    public final com.sonora.player.audio.dsp.FreeverbUnit freeverb;
    public final com.sonora.player.audio.dsp.Gate freeverbGate;
    public int glideSamples;
    public final com.sonora.player.audio.dsp.HallReverbUnit hall;
    public final com.sonora.player.audio.dsp.Gate hallGate;
    public float inGain;
    public float inGainInc;
    public int inGainLeft;
    public float inGainTarget;
    public long midSongAfterNanos;
    public volatile long resetNanos;
    public volatile boolean resetPending;
    public final com.sonora.player.audio.dsp.ReverbUnit reverb;
    public final com.sonora.player.audio.dsp.Gate reverbGate;
    public int sampleRate;
    public final com.sonora.player.audio.dsp.SpatialUnit spatial;
    public final com.sonora.player.audio.dsp.Gate spatialGate;
    public final java.util.concurrent.atomic.AtomicReference staged;
    public final com.sonora.player.audio.dsp.BiquadBank tone;
    public volatile int updateRate;

    public final class Staged {
        public final double eqGainDb;
        public final com.sonora.player.audio.dsp.DspParams params;
        public final int rate;

        public Staged(com.sonora.player.audio.dsp.DspParams r2, int r3, double r4) {
                r1 = this;
                java.lang.String r0 = "params"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r1.<init>()
                r1.params = r2
                r1.rate = r3
                r1.eqGainDb = r4
                return
        }
    }

    public DspEngine() {
            r103 = this;
            r0 = r103
            r103.<init>()
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            com.sonora.player.audio.dsp.DspEngine$Staged r2 = new com.sonora.player.audio.dsp.DspEngine$Staged
            com.sonora.player.audio.dsp.DspParams r7 = new com.sonora.player.audio.dsp.DspParams
            kotlin.SynchronizedLazyImpl r3 = com.sonora.player.audio.dsp.DspParams.flatBands$delegate
            java.lang.Object r3 = r3.getValue()
            r21 = r3
            java.util.List r21 = (java.util.List) r21
            com.sonora.player.settings.ReverbEngine r22 = com.sonora.player.settings.ReverbEngine.studio
            com.sonora.player.settings.ReverbPreset r3 = com.sonora.player.settings.ReverbPreset.scene
            double r14 = r3.mix
            double r12 = r3.damp
            double r10 = r3.filter
            double r8 = r3.fade
            double r4 = r3.preDelay
            r16 = r14
            double r14 = r3.preDelayMix
            r18 = r14
            double r14 = r3.size
            com.sonora.player.settings.StudioReverbPreset r3 = com.sonora.player.settings.StudioReverbPreset.chamber
            r23 = r14
            double r14 = r3.mix
            r25 = r14
            double r14 = r3.decay
            r27 = r14
            double r14 = r3.size
            r29 = r14
            double r14 = r3.preDelayMS
            r31 = r14
            double r14 = r3.bassDecay
            r33 = r14
            double r14 = r3.trebleDecay
            r35 = r14
            double r14 = r3.lowCut
            r37 = r14
            double r14 = r3.highCut
            r39 = r14
            double r14 = r3.diffusion
            r41 = r14
            double r14 = r3.modulation
            r43 = r14
            double r14 = r3.early
            r45 = r14
            double r14 = r3.width
            double r64 = r3.getPresence()
            r84 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            r86 = 4638144666238189568(0x405e000000000000, double:120.0)
            r47 = 0
            r49 = r4
            r4 = r47
            r6 = 0
            r51 = r8
            r8 = r47
            r3 = 1
            r47 = r10
            r10 = r3
            r11 = 0
            r53 = 0
            r55 = r12
            r12 = r53
            r100 = r14
            r57 = r31
            r59 = r33
            r61 = r35
            r90 = r37
            r92 = r39
            r94 = r41
            r96 = r43
            r98 = r45
            r32 = r18
            r34 = r23
            r40 = r25
            r42 = r27
            r44 = r29
            r23 = r16
            r14 = r53
            r16 = 4638144666238189568(0x405e000000000000, double:120.0)
            r18 = 4663319084467748864(0x40b7700000000000, double:6000.0)
            r20 = 0
            r36 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            r38 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            r66 = 0
            r67 = 0
            r68 = 4633641066610819072(0x404e000000000000, double:60.0)
            r70 = 4608308318706860032(0x3ff4000000000000, double:1.25)
            r72 = 4631530004285489152(0x4046800000000000, double:45.0)
            r74 = 4630826316843712512(0x4044000000000000, double:40.0)
            r76 = 4630122629401935872(0x4041800000000000, double:35.0)
            r78 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r80 = 0
            r82 = 0
            r83 = 1
            r88 = 0
            r3 = r7
            r102 = r7
            r7 = r21
            r21 = r22
            r22 = r23
            r24 = r55
            r26 = r47
            r28 = r51
            r30 = r49
            r46 = r57
            r48 = r59
            r50 = r61
            r52 = r90
            r54 = r92
            r56 = r94
            r58 = r96
            r60 = r98
            r62 = r100
            r3.<init>(r4, r6, r7, r8, r10, r11, r12, r14, r16, r18, r20, r21, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r67, r68, r70, r72, r74, r76, r78, r80, r82, r83, r84, r86, r88)
            r3 = 48000(0xbb80, float:6.7262E-41)
            r4 = 0
            r6 = r102
            r2.<init>(r6, r3, r4)
            r1.<init>(r2)
            r0.staged = r1
            r0.updateRate = r3
            long r1 = java.lang.System.nanoTime()
            r0.resetNanos = r1
            r0.sampleRate = r3
            r1 = 2
            r0.channels = r1
            r2 = 250000000(0xee6b280, double:1.235164115E-315)
            r0.midSongAfterNanos = r2
            r2 = 0
            float[][] r2 = new float[r2][]
            r0.ch = r2
            r2 = 512(0x200, float:7.17E-43)
            float[] r3 = new float[r2]
            r0.dryL = r3
            float[] r3 = new float[r2]
            r0.dryR = r3
            float[] r2 = new float[r2]
            r0.fade = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.inGain = r2
            r0.inGainTarget = r2
            r2 = 1440(0x5a0, float:2.018E-42)
            r0.glideSamples = r2
            com.sonora.player.audio.dsp.BiquadBank r2 = new com.sonora.player.audio.dsp.BiquadBank
            r3 = 10
            r2.<init>(r3)
            r0.eq = r2
            com.sonora.player.audio.dsp.BiquadBank r2 = new com.sonora.player.audio.dsp.BiquadBank
            r2.<init>(r1)
            r0.tone = r2
            com.sonora.player.audio.dsp.HallReverbUnit r1 = new com.sonora.player.audio.dsp.HallReverbUnit
            r1.<init>()
            r0.hall = r1
            com.sonora.player.audio.dsp.FreeverbUnit r1 = new com.sonora.player.audio.dsp.FreeverbUnit
            r1.<init>()
            r0.freeverb = r1
            com.sonora.player.audio.dsp.ReverbUnit r1 = new com.sonora.player.audio.dsp.ReverbUnit
            r1.<init>()
            r0.reverb = r1
            com.sonora.player.audio.dsp.SpatialUnit r1 = new com.sonora.player.audio.dsp.SpatialUnit
            r1.<init>()
            r0.spatial = r1
            com.sonora.player.audio.dsp.SonoraDspUnit r1 = new com.sonora.player.audio.dsp.SonoraDspUnit
            r1.<init>()
            r0.dsp = r1
            com.sonora.player.audio.dsp.Gate r1 = new com.sonora.player.audio.dsp.Gate
            r2 = 1028443341(0x3d4ccccd, float:0.05)
            r3 = 1041865114(0x3e19999a, float:0.15)
            r1.<init>(r2, r3)
            r0.hallGate = r1
            com.sonora.player.audio.dsp.Gate r1 = new com.sonora.player.audio.dsp.Gate
            r1.<init>(r2, r3)
            r0.freeverbGate = r1
            com.sonora.player.audio.dsp.Gate r1 = new com.sonora.player.audio.dsp.Gate
            r1.<init>(r2, r3)
            r0.reverbGate = r1
            com.sonora.player.audio.dsp.Gate r1 = new com.sonora.player.audio.dsp.Gate
            r2 = 1025758986(0x3d23d70a, float:0.04)
            r1.<init>(r2, r2)
            r0.spatialGate = r1
            return
    }

    public static float clean(float r4) {
            r0 = -1040187392(0xffffffffc2000000, float:-32.0)
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r2 = 1107296256(0x42000000, float:32.0)
            if (r1 <= 0) goto Ld
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 >= 0) goto Ld
            goto L1b
        Ld:
            int r1 = (r4 > r4 ? 1 : (r4 == r4 ? 0 : -1))
            r3 = 0
            if (r1 != 0) goto L1a
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L18
            r4 = r2
            goto L1b
        L18:
            r4 = r0
            goto L1b
        L1a:
            r4 = r3
        L1b:
            return r4
    }

    public static float lim(double r1, double r3, double r5, double r7) {
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto Lb
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 > 0) goto L9
            goto L12
        L9:
            r1 = r5
            goto L12
        Lb:
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L11
            r1 = r3
            goto L12
        L11:
            r1 = r7
        L12:
            float r1 = (float) r1
            return r1
    }

    public static void setGate(com.sonora.player.audio.dsp.Gate r5, boolean r6, boolean r7, float r8) {
            r0 = 1
            r1 = 0
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r7 == 0) goto L1a
            if (r6 == 0) goto L16
            r5.blend = r3
            r5.target = r3
            r5.inc = r2
            r5.left = r1
            r5.on = r0
            r5.easeInput = r1
            goto L55
        L16:
            r5.close()
            goto L55
        L1a:
            boolean r7 = r5.on
            if (r6 == r7) goto L55
            if (r6 == 0) goto L28
            boolean r7 = r5.getClosed()
            if (r7 == 0) goto L28
            r5.easeInput = r0
        L28:
            r5.on = r6
            if (r6 == 0) goto L2e
            r7 = r3
            goto L2f
        L2e:
            r7 = r2
        L2f:
            r5.target = r7
            if (r6 == 0) goto L37
            float r4 = r5.blend
            float r3 = r3 - r4
            goto L39
        L37:
            float r3 = r5.blend
        L39:
            if (r6 == 0) goto L3e
            float r6 = r5.fadeInSeconds
            goto L40
        L3e:
            float r6 = r5.fadeOutSeconds
        L40:
            float r6 = r6 * r8
            float r6 = r6 * r3
            int r6 = (int) r6
            if (r6 >= r0) goto L4c
            r5.blend = r7
            r5.inc = r2
            r5.left = r1
            goto L55
        L4c:
            float r8 = r5.blend
            float r7 = r7 - r8
            float r8 = (float) r6
            float r7 = r7 / r8
            r5.inc = r7
            r5.left = r6
        L55:
            return
    }

    public final void apply(com.sonora.player.audio.dsp.DspEngine.Staged r36, boolean r37) {
            r35 = this;
            r0 = r35
            r1 = r36
            r8 = r37
            r0.applied = r1
            com.sonora.player.audio.dsp.DspParams r9 = r1.params
            boolean r10 = r9.needsProcessing
            int r2 = r0.sampleRate
            float r11 = (float) r2
            r2 = 0
            if (r10 == 0) goto L24
            double r12 = r9.sourceGainDb
            r14 = -4586916220476850176(0xc058000000000000, double:-96.0)
            r16 = 4630263366890291200(0x4042000000000000, double:36.0)
            r18 = 0
            float r4 = lim(r12, r14, r16, r18)
            double r4 = (double) r4
            double r6 = r1.eqGainDb
            double r4 = r4 + r6
            goto L25
        L24:
            r4 = r2
        L25:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r12 = 20
            if (r1 != 0) goto L2e
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L37
        L2e:
            double r1 = (double) r12
            double r4 = r4 / r1
            r1 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r1 = java.lang.Math.pow(r1, r4)
            float r1 = (float) r1
        L37:
            r14 = 0
            r15 = 0
            if (r8 == 0) goto L44
            r0.inGain = r1
            r0.inGainTarget = r1
            r0.inGainInc = r14
            r0.inGainLeft = r15
            goto L58
        L44:
            float r2 = r0.inGainTarget
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L4b
            goto L58
        L4b:
            r0.inGainTarget = r1
            float r2 = r0.inGain
            float r1 = r1 - r2
            int r2 = r0.glideSamples
            float r3 = (float) r2
            float r1 = r1 / r3
            r0.inGainInc = r1
            r0.inGainLeft = r2
        L58:
            r7 = 1
            if (r10 == 0) goto L62
            boolean r1 = r9.eqEnabled
            if (r1 == 0) goto L62
            r16 = r7
            goto L64
        L62:
            r16 = r15
        L64:
            r6 = r15
        L65:
            r1 = 10
            if (r6 >= r1) goto L9f
            if (r16 == 0) goto L92
            int r1 = r9.eqCount
            if (r6 >= r1) goto L92
            boolean[] r1 = r9.eqBypass
            boolean r1 = r1[r6]
            if (r1 != 0) goto L92
            com.sonora.player.settings.EQBandType[] r1 = r9.eqType
            r3 = r1[r6]
            float[] r1 = r9.eqFrequency
            r4 = r1[r6]
            float[] r1 = r9.eqBandwidth
            r5 = r1[r6]
            float[] r1 = r9.eqGain
            r17 = r1[r6]
            com.sonora.player.audio.dsp.BiquadBank r1 = r0.eq
            r2 = r6
            r12 = r6
            r6 = r17
            r13 = r7
            r7 = r37
            r1.setBand(r2, r3, r4, r5, r6, r7)
            goto L99
        L92:
            r12 = r6
            r13 = r7
            com.sonora.player.audio.dsp.BiquadBank r1 = r0.eq
            r1.setIdentity(r12, r8)
        L99:
            int r6 = r12 + 1
            r7 = r13
            r12 = 20
            goto L65
        L9f:
            r13 = r7
            if (r10 == 0) goto L103
            boolean r1 = r9.toneEnabled
            if (r1 == 0) goto L103
            com.sonora.player.settings.EQBandType r3 = com.sonora.player.settings.EQBandType.lowShelf
            double r1 = r9.bassFrequency
            r20 = 4626322717216342016(0x4034000000000000, double:20.0)
            r22 = 4647503709213818880(0x407f400000000000, double:500.0)
            r24 = 4638144666238189568(0x405e000000000000, double:120.0)
            r18 = r1
            float r4 = lim(r18, r20, r22, r24)
            double r1 = r9.bassDB
            r20 = -4597612269591855104(0xc032000000000000, double:-18.0)
            r22 = 4625759767262920704(0x4032000000000000, double:18.0)
            r24 = 0
            r18 = r1
            float r6 = lim(r18, r20, r22, r24)
            r2 = 0
            r5 = 1056964608(0x3f000000, float:0.5)
            com.sonora.player.audio.dsp.BiquadBank r1 = r0.tone
            r7 = r37
            r1.setBand(r2, r3, r4, r5, r6, r7)
            com.sonora.player.settings.EQBandType r3 = com.sonora.player.settings.EQBandType.highShelf
            double r1 = r9.trebleFrequency
            r20 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r22 = 4670021707350671360(0x40cf400000000000, double:16000.0)
            r24 = 4663319084467748864(0x40b7700000000000, double:6000.0)
            r18 = r1
            float r4 = lim(r18, r20, r22, r24)
            double r1 = r9.trebleDB
            r20 = -4597612269591855104(0xc032000000000000, double:-18.0)
            r22 = 4625759767262920704(0x4032000000000000, double:18.0)
            r24 = 0
            r18 = r1
            float r6 = lim(r18, r20, r22, r24)
            r2 = 1
            r5 = 1056964608(0x3f000000, float:0.5)
            com.sonora.player.audio.dsp.BiquadBank r1 = r0.tone
            r7 = r37
            r1.setBand(r2, r3, r4, r5, r6, r7)
            goto L10b
        L103:
            com.sonora.player.audio.dsp.BiquadBank r1 = r0.tone
            r1.setIdentity(r15, r8)
            r1.setIdentity(r13, r8)
        L10b:
            if (r10 == 0) goto L113
            boolean r1 = r9.reverbEnabled
            if (r1 == 0) goto L113
            r7 = r13
            goto L114
        L113:
            r7 = r15
        L114:
            com.sonora.player.settings.ReverbEngine r1 = r9.reverbEngine
            if (r7 == 0) goto L11e
            com.sonora.player.settings.ReverbEngine r2 = com.sonora.player.settings.ReverbEngine.studio
            if (r1 != r2) goto L11e
            r2 = r13
            goto L11f
        L11e:
            r2 = r15
        L11f:
            if (r7 == 0) goto L127
            com.sonora.player.settings.ReverbEngine r3 = com.sonora.player.settings.ReverbEngine.classic
            if (r1 != r3) goto L127
            r1 = r13
            goto L128
        L127:
            r1 = r15
        L128:
            if (r7 == 0) goto L130
            if (r2 != 0) goto L130
            if (r1 != 0) goto L130
            r7 = r13
            goto L131
        L130:
            r7 = r15
        L131:
            com.sonora.player.audio.dsp.Gate r3 = r0.hallGate
            if (r2 == 0) goto L357
            boolean r4 = r3.getClosed()
            com.sonora.player.audio.dsp.HallReverbUnit r5 = r0.hall
            if (r4 == 0) goto L140
            r5.clear()
        L140:
            double r13 = r9.studioMix
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 0
            r18 = r13
            float r13 = lim(r18, r20, r22, r24)
            r14 = r7
            double r6 = r9.studioDecay
            r20 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            r22 = 4626322717216342016(0x4034000000000000, double:20.0)
            r24 = 4609884578576439706(0x3ff999999999999a, double:1.6)
            r18 = r6
            float r6 = lim(r18, r20, r22, r24)
            r26 = r13
            double r12 = r9.studioSize
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r18 = r12
            float r12 = lim(r18, r20, r22, r24)
            double r7 = r9.studioPreDelayMS
            r20 = 0
            r22 = 4643000109586448384(0x406f400000000000, double:250.0)
            r24 = 0
            r18 = r7
            float r7 = lim(r18, r20, r22, r24)
            r8 = r14
            double r13 = r9.studioBassDecay
            r20 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r22 = 4611686018427387904(0x4000000000000000, double:2.0)
            r24 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r18 = r13
            float r13 = lim(r18, r20, r22, r24)
            double r14 = r9.studioTrebleDecay
            r20 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r18 = r14
            float r14 = lim(r18, r20, r22, r24)
            r15 = r1
            double r0 = r9.studioLowCut
            r20 = 4626322717216342016(0x4034000000000000, double:20.0)
            r22 = 4648488871632306176(0x4082c00000000000, double:600.0)
            r24 = 4635329916471083008(0x4054000000000000, double:80.0)
            r18 = r0
            float r0 = lim(r18, r20, r22, r24)
            r27 = r2
            double r1 = r9.studioHighCut
            r20 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r22 = 4671226772094713856(0x40d3880000000000, double:20000.0)
            r24 = 4666173416653455360(0x40c1940000000000, double:9000.0)
            r18 = r1
            float r1 = lim(r18, r20, r22, r24)
            r28 = r3
            double r2 = r9.studioDiffusion
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            r18 = r2
            float r2 = lim(r18, r20, r22, r24)
            r3 = r10
            r29 = r11
            double r10 = r9.studioModulation
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 0
            r18 = r10
            float r10 = lim(r18, r20, r22, r24)
            r30 = r10
            double r10 = r9.studioEarly
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 0
            r18 = r10
            float r10 = lim(r18, r20, r22, r24)
            r31 = r10
            double r10 = r9.studioWidth
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r18 = r10
            float r10 = lim(r18, r20, r22, r24)
            r32 = r10
            double r10 = r9.reverbClarity
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 0
            r18 = r10
            float r10 = lim(r18, r20, r22, r24)
            r33 = r10
            double r10 = r9.studioPresence
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 0
            r18 = r10
            float r10 = lim(r18, r20, r22, r24)
            r34 = r10
            double r10 = r9.reverbBassDistance
            r20 = 0
            r22 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r24 = 0
            r18 = r10
            float r10 = lim(r18, r20, r22, r24)
            r11 = r37
            if (r11 != 0) goto L249
            if (r4 == 0) goto L247
            goto L249
        L247:
            r4 = 0
            goto L24a
        L249:
            r4 = 1
        L24a:
            r5.getClass()
            r18 = r3
            r16 = r8
            r19 = r15
            r15 = r26
            r3 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            float r15 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r15, r8, r3)
            r3 = 1045220557(0x3e4ccccd, float:0.2)
            r11 = 1101004800(0x41a00000, float:20.0)
            float r3 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r6, r3, r11)
            r6 = 1065353216(0x3f800000, float:1.0)
            float r12 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r12, r8, r6)
            r11 = 1132068864(0x437a0000, float:250.0)
            float r7 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r7, r8, r11)
            r11 = 1056964608(0x3f000000, float:0.5)
            r8 = 1073741824(0x40000000, float:2.0)
            float r8 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r13, r11, r8)
            r11 = 1036831949(0x3dcccccd, float:0.1)
            float r11 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r14, r11, r6)
            r13 = 1142292480(0x44160000, float:600.0)
            r14 = 1101004800(0x41a00000, float:20.0)
            float r0 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r0, r14, r13)
            r13 = 1148846080(0x447a0000, float:1000.0)
            r14 = 1184645120(0x469c4000, float:20000.0)
            float r1 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r1, r13, r14)
            r13 = 0
            float r2 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r2, r13, r6)
            r14 = r30
            float r14 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r14, r13, r6)
            r20 = r4
            r4 = r31
            float r4 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r4, r13, r6)
            r21 = r4
            r4 = r32
            float r4 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r4, r13, r6)
            r22 = r4
            r4 = r33
            float r4 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r4, r13, r6)
            r23 = r4
            r4 = r34
            float r4 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r4, r13, r6)
            float r10 = com.sonora.player.audio.dsp.HallReverbUnit.lim(r10, r13, r6)
            float r6 = r5.mix
            int r6 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            boolean r13 = r9.studioFreeze
            if (r6 != 0) goto L323
            float r6 = r5.decay
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.size
            int r6 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.preDelayMS
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.bassDecay
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.trebleDecay
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.lowCut
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.highCut
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.diffusion
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.modulation
            int r6 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.early
            int r6 = (r21 > r6 ? 1 : (r21 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.width
            int r6 = (r22 > r6 ? 1 : (r22 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            boolean r6 = r5.freeze
            if (r13 != r6) goto L323
            float r6 = r5.clarity
            int r6 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.presence
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            float r6 = r5.bassDistance
            int r6 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r6 != 0) goto L323
            if (r20 != 0) goto L323
            goto L34e
        L323:
            r5.mix = r15
            r5.decay = r3
            r5.size = r12
            r5.preDelayMS = r7
            r5.bassDecay = r8
            r5.trebleDecay = r11
            r5.lowCut = r0
            r5.highCut = r1
            r5.diffusion = r2
            r5.modulation = r14
            r0 = r21
            r5.early = r0
            r0 = r22
            r5.width = r0
            r5.freeze = r13
            r0 = r23
            r5.clarity = r0
            r5.presence = r4
            r5.bassDistance = r10
            r0 = r20
            r5.settingsChanged(r0)
        L34e:
            r7 = r37
            r13 = r27
            r1 = r28
            r0 = r29
            goto L362
        L357:
            r19 = r1
            r16 = r7
            r18 = r10
            r7 = r37
            r13 = r2
            r1 = r3
            r0 = r11
        L362:
            setGate(r1, r13, r7, r0)
            r1 = r35
            com.sonora.player.audio.dsp.Gate r2 = r1.freeverbGate
            if (r19 == 0) goto L487
            boolean r3 = r2.getClosed()
            com.sonora.player.audio.dsp.FreeverbUnit r4 = r1.freeverb
            if (r3 == 0) goto L376
            r4.clear()
        L376:
            double r5 = r9.reverbMix
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r5
            float r5 = lim(r27, r29, r31, r33)
            double r10 = r9.reverbSize
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r10
            float r6 = lim(r27, r29, r31, r33)
            double r10 = r9.reverbFade
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r10
            float r8 = lim(r27, r29, r31, r33)
            double r10 = r9.reverbDamp
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r10
            float r10 = lim(r27, r29, r31, r33)
            double r11 = r9.reverbFilter
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r11
            float r11 = lim(r27, r29, r31, r33)
            double r12 = r9.reverbPreDelay
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r12
            float r12 = lim(r27, r29, r31, r33)
            double r13 = r9.reverbPreDelayMix
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r13
            float r13 = lim(r27, r29, r31, r33)
            double r14 = r9.reverbClarity
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r14
            float r14 = lim(r27, r29, r31, r33)
            r15 = r0
            double r0 = r9.reverbBassDistance
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r0
            float r0 = lim(r27, r29, r31, r33)
            if (r7 != 0) goto L3fc
            if (r3 == 0) goto L3fa
            goto L3fc
        L3fa:
            r1 = 0
            goto L3fd
        L3fc:
            r1 = 1
        L3fd:
            r4.getClass()
            float r3 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r5)
            float r5 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r6)
            float r6 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r8)
            float r8 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r10)
            float r10 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r11)
            float r11 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r12)
            float r12 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r13)
            r13 = 1065353216(0x3f800000, float:1.0)
            float r13 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r13)
            float r14 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r14)
            float r0 = com.sonora.player.audio.dsp.FreeverbUnit.unit(r0)
            r29 = r15
            float r15 = r4.mix
            int r15 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.size
            int r15 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.fade
            int r15 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.dampSetting
            int r15 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.filter
            int r15 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.preDelay
            int r15 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.preDelayMix
            int r15 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.width
            int r15 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.clarity
            int r15 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            float r15 = r4.bassDistance
            int r15 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r15 != 0) goto L46b
            if (r1 != 0) goto L46b
            goto L482
        L46b:
            r4.mix = r3
            r4.size = r5
            r4.fade = r6
            r4.dampSetting = r8
            r4.filter = r10
            r4.preDelay = r11
            r4.preDelayMix = r12
            r4.width = r13
            r4.clarity = r14
            r4.bassDistance = r0
            r4.settingsChanged(r1)
        L482:
            r13 = r19
            r0 = r29
            goto L489
        L487:
            r13 = r19
        L489:
            setGate(r2, r13, r7, r0)
            r1 = r35
            com.sonora.player.audio.dsp.Gate r2 = r1.reverbGate
            if (r16 == 0) goto L564
            boolean r3 = r2.getClosed()
            com.sonora.player.audio.dsp.ReverbUnit r4 = r1.reverb
            if (r3 == 0) goto L49d
            r4.clear()
        L49d:
            double r5 = r9.reverbMix
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r5
            float r5 = lim(r27, r29, r31, r33)
            double r10 = r9.reverbSize
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r10
            float r6 = lim(r27, r29, r31, r33)
            double r10 = r9.reverbFade
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r10
            float r8 = lim(r27, r29, r31, r33)
            double r10 = r9.reverbDamp
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r10
            float r10 = lim(r27, r29, r31, r33)
            double r11 = r9.reverbPreDelay
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r11
            float r11 = lim(r27, r29, r31, r33)
            double r12 = r9.reverbClarity
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r12
            float r12 = lim(r27, r29, r31, r33)
            double r13 = r9.reverbBassDistance
            r29 = 0
            r31 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r33 = 0
            r27 = r13
            float r13 = lim(r27, r29, r31, r33)
            if (r7 != 0) goto L506
            if (r3 == 0) goto L504
            goto L506
        L504:
            r3 = 0
            goto L507
        L506:
            r3 = 1
        L507:
            r4.getClass()
            float r5 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r5)
            float r6 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r6)
            float r8 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r8)
            float r10 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r10)
            float r11 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r11)
            float r12 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r12)
            float r13 = com.sonora.player.audio.dsp.ReverbUnit.unit$1(r13)
            float r14 = r4.mix
            int r14 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            float r14 = r4.size
            int r14 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            float r14 = r4.fade
            int r14 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            float r14 = r4.dampSetting
            int r14 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            float r14 = r4.preDelay
            int r14 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            float r14 = r4.clarity
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            float r14 = r4.bassDistance
            int r14 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r14 != 0) goto L553
            if (r3 != 0) goto L553
            goto L564
        L553:
            r4.mix = r5
            r4.size = r6
            r4.fade = r8
            r4.dampSetting = r10
            r4.preDelay = r11
            r4.clarity = r12
            r4.bassDistance = r13
            r4.settingsChanged(r3)
        L564:
            r13 = r16
            setGate(r2, r13, r7, r0)
            if (r18 == 0) goto L571
            boolean r2 = r9.spatialEnabled
            if (r2 == 0) goto L571
            r2 = 1
            goto L572
        L571:
            r2 = 0
        L572:
            com.sonora.player.audio.dsp.Gate r3 = r1.spatialGate
            if (r2 == 0) goto L5f7
            boolean r4 = r3.getClosed()
            com.sonora.player.audio.dsp.SpatialUnit r5 = r1.spatial
            if (r4 == 0) goto L581
            r5.clear()
        L581:
            double r10 = r9.spatialAmount
            r12 = 0
            r14 = 4636737291354636288(0x4059000000000000, double:100.0)
            r16 = 0
            float r6 = lim(r10, r12, r14, r16)
            double r10 = r9.spatialWidth
            r12 = 0
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            float r8 = lim(r10, r12, r14, r16)
            double r10 = r9.spatialCrossfeed
            r12 = 0
            r14 = 4636737291354636288(0x4059000000000000, double:100.0)
            r16 = 0
            float r10 = lim(r10, r12, r14, r16)
            double r11 = r9.spatialDepth
            r29 = 0
            r31 = 4636737291354636288(0x4059000000000000, double:100.0)
            r33 = 0
            r27 = r11
            float r11 = lim(r27, r29, r31, r33)
            double r12 = r9.spatialElevation
            r29 = 0
            r31 = 4636737291354636288(0x4059000000000000, double:100.0)
            r33 = 0
            r27 = r12
            float r12 = lim(r27, r29, r31, r33)
            if (r7 != 0) goto L5c8
            if (r4 == 0) goto L5c6
            goto L5c8
        L5c6:
            r15 = 0
            goto L5c9
        L5c8:
            r15 = 1
        L5c9:
            float r4 = r5.amount
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 != 0) goto L5ea
            float r4 = r5.width
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 != 0) goto L5ea
            float r4 = r5.crossfeed
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 != 0) goto L5ea
            float r4 = r5.depth
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 != 0) goto L5ea
            float r4 = r5.elevation
            int r4 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r4 != 0) goto L5ea
            if (r15 != 0) goto L5ea
            goto L5f7
        L5ea:
            r5.amount = r6
            r5.width = r8
            r5.crossfeed = r10
            r5.depth = r11
            r5.elevation = r12
            r5.settingsChanged(r15)
        L5f7:
            setGate(r3, r2, r7, r0)
            r0 = 1092616192(0x41200000, float:10.0)
            double r2 = (double) r0
            double r10 = r9.limiterThresholdDB
            r12 = -4600427019358961664(0xc028000000000000, double:-12.0)
            r14 = 0
            r16 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            float r0 = lim(r10, r12, r14, r16)
            r4 = 20
            float r4 = (float) r4
            float r0 = r0 / r4
            double r5 = (double) r0
            double r5 = java.lang.Math.pow(r2, r5)
            float r5 = (float) r5
            double r10 = r9.limiterReleaseMS
            r12 = 4621819117588971520(0x4024000000000000, double:10.0)
            r14 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r16 = 4638144666238189568(0x405e000000000000, double:120.0)
            float r6 = lim(r10, r12, r14, r16)
            if (r18 == 0) goto L66e
            double r10 = r9.masterPreampDB
            r12 = -4595923419731591168(0xc038000000000000, double:-24.0)
            r14 = 4622945017495814144(0x4028000000000000, double:12.0)
            r16 = 0
            float r0 = lim(r10, r12, r14, r16)
            float r0 = r0 / r4
            double r10 = (double) r0
            double r2 = java.lang.Math.pow(r2, r10)
            float r2 = (float) r2
            boolean r0 = r9.monoDownmix
            if (r0 == 0) goto L63d
            r3 = 0
            goto L64a
        L63d:
            double r10 = r9.stereoWidth
            r12 = 0
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            float r0 = lim(r10, r12, r14, r16)
            r3 = r0
        L64a:
            int r0 = r1.channels
            r4 = 1
            if (r0 != r4) goto L652
            r24 = 0
            goto L660
        L652:
            double r10 = r9.balance
            r12 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r16 = 0
            float r0 = lim(r10, r12, r14, r16)
            r24 = r0
        L660:
            com.sonora.player.audio.dsp.SonoraDspUnit r0 = r1.dsp
            boolean r4 = r9.limiterEnabled
            r1 = r2
            r2 = r3
            r3 = r24
            r7 = r37
            r0.set(r1, r2, r3, r4, r5, r6, r7)
            goto L67f
        L66e:
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            com.sonora.player.audio.dsp.SonoraDspUnit r0 = r1.dsp
            r4 = 0
            r8 = 0
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r8
            r7 = r37
            r0.set(r1, r2, r3, r4, r5, r6, r7)
        L67f:
            return
    }

    public final void configure(int r20, int r21) {
            r19 = this;
            r0 = r19
            r1 = 8000(0x1f40, float:1.121E-41)
            r2 = 192000(0x2ee00, float:2.6905E-40)
            r3 = r20
            int r1 = coil.util.Collections.coerceIn(r3, r1, r2)
            r2 = 1
            r3 = r21
            int r3 = java.lang.Math.max(r2, r3)
            boolean r4 = r0.configured
            r5 = 0
            if (r4 == 0) goto L21
            int r4 = r0.sampleRate
            if (r1 != r4) goto L21
            int r4 = r0.channels
            if (r3 == r4) goto L3b7
        L21:
            r0.sampleRate = r1
            r0.channels = r3
            r4 = 2
            int r6 = java.lang.Math.max(r4, r3)
            float[][] r7 = r0.ch
            int r7 = r7.length
            if (r7 == r6) goto L3f
            float[][] r7 = new float[r6][]
            r8 = r5
        L32:
            if (r8 >= r6) goto L3d
            r9 = 512(0x200, float:7.17E-43)
            float[] r9 = new float[r9]
            r7[r8] = r9
            int r8 = r8 + 1
            goto L32
        L3d:
            r0.ch = r7
        L3f:
            float r7 = (float) r1
            r8 = 1022739087(0x3cf5c28f, float:0.03)
            float r9 = r7 * r8
            int r9 = (int) r9
            int r9 = java.lang.Math.max(r2, r9)
            r0.glideSamples = r9
            com.sonora.player.audio.dsp.BiquadBank r9 = r0.eq
            r9.configure(r1, r3)
            com.sonora.player.audio.dsp.BiquadBank r9 = r0.tone
            r9.configure(r1, r3)
            com.sonora.player.audio.dsp.HallReverbUnit r3 = r0.hall
            r3.setRate(r1)
            float r9 = r3.sampleRate
            r10 = 1195081728(0x473b8000, float:48000.0)
            float r10 = r9 / r10
            float[] r11 = com.sonora.player.audio.dsp.HallReverbUnit.lineBase
            r12 = 7
            r11 = r11[r12]
            float r11 = r11 * r10
            r13 = 1070386381(0x3fcccccd, float:1.6)
            float r11 = r11 * r13
            int r11 = (int) r11
            r14 = 992204554(0x3b23d70a, float:0.0025)
            float r14 = r14 * r9
            int r14 = (int) r14
            int r14 = r14 * r4
            int r14 = r14 + r11
            r11 = 16
            int r14 = r14 + r11
            int r14 = coil.util.Lifecycles.ringSize(r14)
            int[] r15 = com.sonora.player.audio.dsp.HallReverbUnit.diffBase
            r16 = 3
            r15 = r15[r16]
            int r15 = r15 + 19
            float r15 = (float) r15
            float r15 = r15 * r10
            float r15 = r15 * r13
            int r10 = (int) r15
            int r10 = r10 + 92
            int r10 = coil.util.Lifecycles.ringSize(r10)
            float[] r15 = com.sonora.player.audio.dsp.HallReverbUnit.tapMSL
            r15 = r15[r12]
            float[] r17 = com.sonora.player.audio.dsp.HallReverbUnit.tapMSR
            r4 = r17[r12]
            float r4 = java.lang.Math.max(r15, r4)
            r15 = 981668463(0x3a83126f, float:0.001)
            float r4 = r4 * r15
            float r4 = r4 * r9
            r17 = 1067450368(0x3fa00000, float:1.25)
            float r4 = r4 * r17
            int r4 = (int) r4
            int r4 = r4 + r11
            int r4 = coil.util.Lifecycles.ringSize(r4)
            r17 = 1048576000(0x3e800000, float:0.25)
            float r8 = r9 * r17
            int r8 = (int) r8
            int r8 = r8 + r11
            int r8 = coil.util.Lifecycles.ringSize(r8)
            int r15 = r3.lineCap
            if (r14 == r15) goto Lc2
            r3.lineCap = r14
            int r15 = r14 + (-1)
            r3.lineMask = r15
            int r14 = r14 * 8
            float[] r14 = new float[r14]
            r3.lines = r14
        Lc2:
            int r14 = r3.diffCap
            if (r10 == r14) goto Ld2
            r3.diffCap = r10
            int r14 = r10 + (-1)
            r3.diffMask = r14
            int r10 = r10 * 8
            float[] r10 = new float[r10]
            r3.diff = r10
        Ld2:
            int r10 = r3.erCap
            if (r4 == r10) goto Le4
            r3.erCap = r4
            int r10 = r4 + (-1)
            r3.erMask = r10
            float[] r10 = new float[r4]
            r3.erL = r10
            float[] r4 = new float[r4]
            r3.erR = r4
        Le4:
            int r4 = r3.preCap
            if (r8 == r4) goto Lf6
            r3.preCap = r8
            int r4 = r8 + (-1)
            r3.preMask = r4
            float[] r4 = new float[r8]
            r3.preL = r4
            float[] r4 = new float[r8]
            r3.preR = r4
        Lf6:
            float r4 = (float) r2
            r8 = -993764996(0xffffffffc4c4597c, float:-1570.7964)
            float r10 = r8 / r9
            double r14 = (double) r10
            double r14 = java.lang.Math.exp(r14)
            float r10 = (float) r14
            float r10 = r4 - r10
            r3.scHPCoef = r10
            r10 = 1055286886(0x3ee66666, float:0.45)
            float r14 = r9 * r10
            r15 = 1165623296(0x457a0000, float:4000.0)
            float r14 = java.lang.Math.min(r15, r14)
            r18 = -1060565029(0xffffffffc0c90fdb, float:-6.2831855)
            float r14 = r14 * r18
            float r14 = r14 / r9
            double r8 = (double) r14
            double r8 = java.lang.Math.exp(r8)
            float r8 = (float) r8
            float r8 = r4 - r8
            r3.scLPCoef = r8
            com.sonora.player.audio.dsp.Decorrelator r8 = r3.decor
            r8.configure(r1)
            com.sonora.player.audio.dsp.DirectLows r8 = r3.directLows
            r8.configure(r1)
            com.sonora.player.audio.dsp.RoomLows r8 = r3.roomLows
            r8.configure(r1)
            r3.clear()
            r3.settingsChanged(r2)
            com.sonora.player.audio.dsp.FreeverbUnit r3 = r0.freeverb
            r3.setRate(r1)
            float r8 = r3.sampleRate
            r9 = 1194083328(0x472c4400, float:44100.0)
            float r9 = r8 / r9
            float r9 = r9 * r13
            int[] r14 = com.sonora.player.audio.dsp.FreeverbUnit.combTuning
            r12 = r14[r12]
            int r12 = r12 + 23
            float r12 = (float) r12
            float r12 = r12 * r9
            int r12 = (int) r12
            int r12 = r12 + 4
            int r12 = coil.util.Lifecycles.ringSize(r12)
            int[] r14 = com.sonora.player.audio.dsp.FreeverbUnit.allpassTuning
            r14 = r14[r5]
            int r14 = r14 + 23
            float r14 = (float) r14
            float r14 = r14 * r9
            int r9 = (int) r14
            int r9 = r9 + 4
            int r9 = coil.util.Lifecycles.ringSize(r9)
            r14 = 1045220557(0x3e4ccccd, float:0.2)
            float r14 = r14 * r8
            int r14 = (int) r14
            int r14 = r14 + 4
            int r14 = coil.util.Lifecycles.ringSize(r14)
            int r5 = r3.combCap
            if (r12 == r5) goto L17b
            r3.combCap = r12
            int r5 = r12 + (-1)
            r3.combMask = r5
            int r12 = r12 * r11
            float[] r5 = new float[r12]
            r3.combs = r5
        L17b:
            int r5 = r3.allpassCap
            if (r9 == r5) goto L18b
            r3.allpassCap = r9
            int r5 = r9 + (-1)
            r3.allpassMask = r5
            int r9 = r9 * 8
            float[] r5 = new float[r9]
            r3.allpasses = r5
        L18b:
            int r5 = r3.preCap
            if (r14 == r5) goto L19d
            r3.preCap = r14
            int r5 = r14 + (-1)
            r3.preMask = r5
            float[] r5 = new float[r14]
            r3.preL = r5
            float[] r5 = new float[r14]
            r3.preR = r5
        L19d:
            r5 = -993764996(0xffffffffc4c4597c, float:-1570.7964)
            float r5 = r5 / r8
            double r13 = (double) r5
            double r12 = java.lang.Math.exp(r13)
            float r5 = (float) r12
            float r5 = r4 - r5
            r3.scHPCoef = r5
            float r5 = r8 * r10
            float r5 = java.lang.Math.min(r15, r5)
            float r5 = r5 * r18
            float r5 = r5 / r8
            double r12 = (double) r5
            double r12 = java.lang.Math.exp(r12)
            float r5 = (float) r12
            float r5 = r4 - r5
            r3.scLPCoef = r5
            com.sonora.player.audio.dsp.Decorrelator r5 = r3.decor
            r5.configure(r1)
            com.sonora.player.audio.dsp.DirectLows r5 = r3.directLows
            r5.configure(r1)
            com.sonora.player.audio.dsp.RoomLows r5 = r3.roomLows
            r5.configure(r1)
            r3.clear()
            r3.settingsChanged(r2)
            com.sonora.player.audio.dsp.ReverbUnit r3 = r0.reverb
            r3.setRate(r1)
            float r5 = r3.sampleRate
            r8 = 1033986533(0x3da161e5, float:0.0788)
            float r8 = r8 * r5
            int r8 = (int) r8
            int r8 = r8 + r11
            int r8 = coil.util.Lifecycles.ringSize(r8)
            r12 = 1022285969(0x3ceed891, float:0.029156001)
            float r12 = r12 * r5
            int r12 = (int) r12
            int r12 = r12 + r11
            int r12 = coil.util.Lifecycles.ringSize(r12)
            float[] r13 = com.sonora.player.audio.dsp.ReverbUnit.diffuserMS
            r13 = r13[r16]
            r14 = 981668463(0x3a83126f, float:0.001)
            float r13 = r13 * r14
            float r13 = r13 * r5
            r9 = 1070386381(0x3fcccccd, float:1.6)
            float r13 = r13 * r9
            int r9 = (int) r13
            int r9 = r9 + r11
            int r9 = coil.util.Lifecycles.ringSize(r9)
            float r13 = r5 * r17
            int r13 = (int) r13
            int r13 = r13 + r11
            int r13 = coil.util.Lifecycles.ringSize(r13)
            int r14 = r3.lineCap
            if (r8 == r14) goto L219
            r3.lineCap = r8
            int r14 = r8 + (-1)
            r3.lineMask = r14
            int r8 = r8 * 4
            float[] r8 = new float[r8]
            r3.lines = r8
        L219:
            int r8 = r3.loopApCap
            if (r12 == r8) goto L229
            r3.loopApCap = r12
            int r8 = r12 + (-1)
            r3.loopApMask = r8
            int r12 = r12 * 4
            float[] r8 = new float[r12]
            r3.loopAp = r8
        L229:
            int r8 = r3.diffCap
            if (r9 == r8) goto L239
            r3.diffCap = r9
            int r8 = r9 + (-1)
            r3.diffMask = r8
            int r9 = r9 * 6
            float[] r8 = new float[r9]
            r3.diff = r8
        L239:
            int r8 = r3.preCap
            if (r13 == r8) goto L24b
            r3.preCap = r13
            int r8 = r13 + (-1)
            r3.preMask = r8
            float[] r8 = new float[r13]
            r3.preL = r8
            float[] r8 = new float[r13]
            r3.preR = r8
        L24b:
            r8 = -2
            float r8 = (float) r8
            r9 = 1078530011(0x40490fdb, float:3.1415927)
            float r8 = r8 * r9
            r9 = 250(0xfa, float:3.5E-43)
            float r9 = (float) r9
            float r9 = r9 * r8
            float r9 = r9 / r5
            double r12 = (double) r9
            double r12 = java.lang.Math.exp(r12)
            float r9 = (float) r12
            float r9 = r4 - r9
            r3.scHPCoef = r9
            float r10 = r10 * r5
            float r9 = java.lang.Math.min(r15, r10)
            float r9 = r9 * r8
            float r9 = r9 / r5
            double r8 = (double) r9
            double r8 = java.lang.Math.exp(r8)
            float r5 = (float) r8
            float r5 = r4 - r5
            r3.scLPCoef = r5
            com.sonora.player.audio.dsp.Decorrelator r5 = r3.decor
            r5.configure(r1)
            com.sonora.player.audio.dsp.DirectLows r5 = r3.directLows
            r5.configure(r1)
            com.sonora.player.audio.dsp.RoomLows r5 = r3.roomLows
            r5.configure(r1)
            r3.clear()
            r3.settingsChanged(r2)
            com.sonora.player.audio.dsp.SpatialUnit r3 = r0.spatial
            r3.setRate(r1)
            float r5 = r3.sampleRate
            float[] r8 = com.sonora.player.audio.dsp.SpatialUnit.tapsMS
            r9 = 11
            r9 = r8[r9]
            r10 = 981668463(0x3a83126f, float:0.001)
            float r9 = r9 * r10
            float r9 = r9 * r5
            int r9 = (int) r9
            int r9 = r9 + r11
            int r9 = coil.util.Lifecycles.ringSize(r9)
            r10 = 982355657(0x3a8d8ec9, float:0.00108)
            float r10 = r10 * r5
            int r10 = (int) r10
            int r10 = r10 + 8
            int r10 = coil.util.Lifecycles.ringSize(r10)
            int r12 = r3.erCap
            if (r9 == r12) goto L2bb
            r3.erCap = r9
            int r12 = r9 + (-1)
            r3.erMask = r12
            float[] r12 = new float[r9]
            r3.erL = r12
            float[] r9 = new float[r9]
            r3.erR = r9
        L2bb:
            int r9 = r3.itdCap
            if (r10 == r9) goto L2cd
            r3.itdCap = r10
            int r9 = r10 + (-1)
            r3.itdMask = r9
            float[] r9 = new float[r10]
            r3.itdL = r9
            float[] r9 = new float[r10]
            r3.itdR = r9
        L2cd:
            r9 = 0
        L2ce:
            r10 = 12
            if (r9 >= r10) goto L2ec
            int r10 = r3.erCap
            int r10 = r10 - r2
            r12 = r8[r9]
            r13 = 981668463(0x3a83126f, float:0.001)
            float r12 = r12 * r13
            float r12 = r12 * r5
            int r12 = (int) r12
            int r10 = java.lang.Math.min(r10, r12)
            int r10 = java.lang.Math.max(r2, r10)
            int[] r12 = r3.tapSizes
            r12[r9] = r10
            int r9 = r9 + 1
            goto L2ce
        L2ec:
            int r8 = r3.itdCap
            int r8 = r8 - r2
            r9 = 965578441(0x398d8ec9, float:2.7E-4)
            float r9 = r9 * r5
            int r9 = (int) r9
            int r8 = java.lang.Math.min(r8, r9)
            int r8 = java.lang.Math.max(r2, r8)
            r3.itdSize = r8
            r8 = 1147207680(0x44610000, float:900.0)
            float r8 = com.sonora.player.audio.dsp.SpatialUnit.onePole(r8, r5)
            r3.shadowCoef = r8
            r8 = 1167867904(0x459c4000, float:5000.0)
            float r8 = com.sonora.player.audio.dsp.SpatialUnit.onePole(r8, r5)
            r3.elevCoefLow = r8
            r8 = 1175232512(0x460ca000, float:9000.0)
            float r5 = com.sonora.player.audio.dsp.SpatialUnit.onePole(r8, r5)
            r3.elevCoefHigh = r5
            r3.clear()
            r3.settingsChanged(r2)
            com.sonora.player.audio.dsp.SonoraDspUnit r3 = r0.dsp
            r3.getClass()
            r5 = 1174011904(0x45fa0000, float:8000.0)
            r8 = 1211858944(0x483b8000, float:192000.0)
            float r5 = coil.util.Collections.coerceIn(r7, r5, r8)
            r3.sampleRate = r5
            r7 = 1022739087(0x3cf5c28f, float:0.03)
            float r5 = r5 * r7
            int r5 = (int) r5
            int r5 = java.lang.Math.max(r2, r5)
            r3.glideSamples = r5
            float r5 = r3.sampleRate
            r7 = 1028443341(0x3d4ccccd, float:0.05)
            float r5 = r5 * r7
            r7 = 1065353216(0x3f800000, float:1.0)
            float r5 = java.lang.Math.max(r7, r5)
            float r5 = r7 / r5
            r3.offStep = r5
            int r5 = r3.glideSamples
            double r8 = (double) r5
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r12 / r8
            r8 = 4580160821035794432(0x3f90000000000000, double:0.015625)
            double r8 = java.lang.Math.pow(r8, r12)
            float r5 = (float) r8
            r3.easeStep = r5
            float r5 = r3.sampleRate
            double r8 = (double) r5
            r12 = 4564560351926583034(0x3f589374bc6a7efa, double:0.0015)
            double r8 = r8 * r12
            int r5 = (int) r8
            r8 = 1024(0x400, float:1.435E-42)
            int r5 = java.lang.Math.min(r8, r5)
            int r5 = java.lang.Math.max(r11, r5)
            r3.lookSize = r5
            int r5 = r5 + r2
            int r5 = coil.util.Lifecycles.ringSize(r5)
            r8 = 2
            int r6 = java.lang.Math.max(r8, r6)
            float[][] r8 = r3.look
            int r8 = r8.length
            if (r8 != r6) goto L383
            int r8 = r3.lookMask
            int r9 = r5 + (-1)
            if (r8 == r9) goto L394
        L383:
            float[][] r8 = new float[r6][]
            r9 = 0
        L386:
            if (r9 >= r6) goto L38f
            float[] r10 = new float[r5]
            r8[r9] = r10
            int r9 = r9 + 1
            goto L386
        L38f:
            r3.look = r8
            int r5 = r5 - r2
            r3.lookMask = r5
        L394:
            r3.refreshReleaseCoef()
            int r5 = r3.lookSize
            int r5 = java.lang.Math.max(r2, r5)
            float r5 = (float) r5
            r6 = 1053609165(0x3ecccccd, float:0.4)
            float r5 = r5 * r6
            float r5 = java.lang.Math.max(r5, r7)
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r6 / r5
            double r5 = (double) r6
            double r5 = java.lang.Math.exp(r5)
            float r5 = (float) r5
            float r4 = r4 - r5
            r3.attackCoef = r4
            r3.clear()
            r0.configured = r2
        L3b7:
            r0.updateRate = r1
        L3b9:
            java.util.concurrent.atomic.AtomicReference r2 = r0.staged
            java.lang.Object r2 = r2.get()
            com.sonora.player.audio.dsp.DspEngine$Staged r2 = (com.sonora.player.audio.dsp.DspEngine.Staged) r2
            int r3 = r2.rate
            if (r3 == r1) goto L3e1
            java.util.concurrent.atomic.AtomicReference r3 = r0.staged
            com.sonora.player.audio.dsp.DspEngine$Staged r4 = new com.sonora.player.audio.dsp.DspEngine$Staged
            com.sonora.player.audio.dsp.DspParams r5 = r2.params
            double r6 = (double) r1
            double r6 = r5.eqGlobalGainDB(r6)
            r4.<init>(r5, r1, r6)
        L3d3:
            boolean r5 = r3.compareAndSet(r2, r4)
            if (r5 == 0) goto L3da
            goto L3e1
        L3da:
            java.lang.Object r5 = r3.get()
            if (r5 == r2) goto L3d3
            goto L3b9
        L3e1:
            long r1 = java.lang.System.nanoTime()
            r0.resetNanos = r1
            r1 = 0
            r0.resetPending = r1
            r19.hardReset()
            return
    }

    public final void hardReset() {
            r2 = this;
            com.sonora.player.audio.dsp.BiquadBank r0 = r2.eq
            r0.clear()
            com.sonora.player.audio.dsp.BiquadBank r0 = r2.tone
            r0.clear()
            com.sonora.player.audio.dsp.SonoraDspUnit r0 = r2.dsp
            r0.clear()
            com.sonora.player.audio.dsp.Gate r0 = r2.hallGate
            r0.close()
            com.sonora.player.audio.dsp.Gate r0 = r2.freeverbGate
            r0.close()
            com.sonora.player.audio.dsp.Gate r0 = r2.reverbGate
            r0.close()
            com.sonora.player.audio.dsp.Gate r0 = r2.spatialGate
            r0.close()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.inGain = r0
            r2.inGainTarget = r0
            r0 = 0
            r2.inGainInc = r0
            r0 = 0
            r2.inGainLeft = r0
            r1 = 0
            r2.applied = r1
            r2.flowing = r0
            r2.engineOn = r0
            return
    }

    public final void run(com.sonora.player.audio.dsp.Gate r19, com.sonora.player.audio.dsp.GlidingUnit r20, float[] r21, float[] r22, int r23) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = r22
            r4 = r23
            int r5 = r1.left
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            if (r5 != 0) goto L20
            float r5 = r1.blend
            int r8 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r8 != 0) goto L18
            return
        L18:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L20
            r20.process(r21, r22, r23)
            return
        L20:
            r5 = 0
            float[] r8 = r0.dryL
            java.lang.System.arraycopy(r2, r5, r8, r5, r4)
            float[] r9 = r0.dryR
            java.lang.System.arraycopy(r3, r5, r9, r5, r4)
            float r10 = r1.blend
            int r11 = r1.left
            float r12 = r1.inc
            float r13 = r1.target
            r14 = r5
        L34:
            float[] r15 = r0.fade
            if (r14 >= r4) goto L46
            if (r11 <= 0) goto L41
            int r11 = r11 + (-1)
            if (r11 != 0) goto L40
            r10 = r13
            goto L41
        L40:
            float r10 = r10 + r12
        L41:
            r15[r14] = r10
            int r14 = r14 + 1
            goto L34
        L46:
            int r0 = r1.left
            r1.blend = r10
            r1.left = r11
            float r10 = r20.getDryLevel()
            boolean r12 = r1.easeInput
            if (r12 == 0) goto L5a
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 < 0) goto L5a
            r12 = 1
            goto L5b
        L5a:
            r12 = r5
        L5b:
            if (r12 == 0) goto L73
            r13 = r5
        L5e:
            if (r13 >= r4) goto L73
            r14 = r2[r13]
            r16 = r15[r13]
            float r14 = r14 * r16
            r2[r13] = r14
            r14 = r3[r13]
            r16 = r15[r13]
            float r14 = r14 * r16
            r3[r13] = r14
            int r13 = r13 + 1
            goto L5e
        L73:
            r20.process(r21, r22, r23)
            r13 = r5
        L77:
            if (r13 >= r4) goto Lc7
            r14 = r15[r13]
            if (r13 >= r0) goto Lb5
            if (r12 == 0) goto La0
            float r16 = r14 * r10
            float r17 = r6 - r14
            float r17 = r17 * r16
            r6 = r8[r13]
            r5 = r2[r13]
            float r5 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r5, r6, r14, r6)
            float r6 = r6 * r17
            float r6 = r6 + r5
            r2[r13] = r6
            r5 = r9[r13]
            r6 = r3[r13]
            float r6 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r6, r5, r14, r5)
            float r5 = r5 * r17
            float r5 = r5 + r6
            r3[r13] = r5
            goto Lc1
        La0:
            r5 = r8[r13]
            r6 = r2[r13]
            float r5 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r6, r5, r14, r5)
            r2[r13] = r5
            r5 = r9[r13]
            r6 = r3[r13]
            float r5 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r6, r5, r14, r5)
            r3[r13] = r5
            goto Lc1
        Lb5:
            int r5 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r5 != 0) goto Lc1
            r5 = r8[r13]
            r2[r13] = r5
            r5 = r9[r13]
            r3[r13] = r5
        Lc1:
            int r13 = r13 + 1
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            goto L77
        Lc7:
            if (r11 != 0) goto Lcc
            r0 = 0
            r1.easeInput = r0
        Lcc:
            return
    }
}
