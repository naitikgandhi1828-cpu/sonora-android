package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public final class DspParams {
    public static final kotlin.SynchronizedLazyImpl flatBands$delegate = null;
    public final double balance;
    public final double bassDB;
    public final double bassFrequency;
    public volatile com.sonora.player.audio.dsp.DspParams.BoostMemo boostMemo;
    public final boolean eqAutoPreamp;
    public final java.util.List eqBands;
    public final float[] eqBandwidth;
    public final boolean[] eqBypass;
    public final int eqCount;
    public final boolean eqEnabled;
    public final float[] eqFrequency;
    public final float[] eqGain;
    public final double eqPreampDB;
    public final com.sonora.player.settings.EQBandType[] eqType;
    public final boolean limiterEnabled;
    public final double limiterReleaseMS;
    public final double limiterThresholdDB;
    public final double masterPreampDB;
    public final boolean monoDownmix;
    public final boolean needsProcessing;
    public final double reverbBassDistance;
    public final double reverbClarity;
    public final double reverbDamp;
    public final boolean reverbEnabled;
    public final com.sonora.player.settings.ReverbEngine reverbEngine;
    public final double reverbFade;
    public final double reverbFilter;
    public final double reverbMix;
    public final double reverbPreDelay;
    public final double reverbPreDelayMix;
    public final double reverbSize;
    public final double reverbTailSeconds;
    public final double sourceGainDb;
    public final double spatialAmount;
    public final double spatialCrossfeed;
    public final double spatialDepth;
    public final double spatialElevation;
    public final boolean spatialEnabled;
    public final double spatialWidth;
    public final double stereoWidth;
    public final double studioBassDecay;
    public final double studioDecay;
    public final double studioDiffusion;
    public final double studioEarly;
    public final boolean studioFreeze;
    public final double studioHighCut;
    public final double studioLowCut;
    public final double studioMix;
    public final double studioModulation;
    public final double studioPreDelayMS;
    public final double studioPresence;
    public final double studioSize;
    public final double studioTrebleDecay;
    public final double studioWidth;
    public final boolean toneEnabled;
    public final double trebleDB;
    public final double trebleFrequency;

    public final class BoostMemo {
        public final double boostDB;
        public final double sampleRate;

        public BoostMemo(double r1, double r3) {
                r0 = this;
                r0.<init>()
                r0.sampleRate = r1
                r0.boostDB = r3
                return
        }
    }

    static {
            com.sonora.player.App$$ExternalSyntheticLambda3 r0 = new com.sonora.player.App$$ExternalSyntheticLambda3
            r1 = 6
            r0.<init>(r1)
            kotlin.SynchronizedLazyImpl r0 = kotlin.ResultKt.lazy(r0)
            com.sonora.player.audio.dsp.DspParams.flatBands$delegate = r0
            return
    }

    public DspParams(double r22, boolean r24, java.util.List r25, double r26, boolean r28, boolean r29, double r30, double r32, double r34, double r36, boolean r38, com.sonora.player.settings.ReverbEngine r39, double r40, double r42, double r44, double r46, double r48, double r50, double r52, double r54, double r56, double r58, double r60, double r62, double r64, double r66, double r68, double r70, double r72, double r74, double r76, double r78, double r80, double r82, boolean r84, boolean r85, double r86, double r88, double r90, double r92, double r94, double r96, double r98, boolean r100, boolean r101, double r102, double r104, double r106) {
            r21 = this;
            r0 = r21
            r1 = r24
            r2 = r29
            r3 = r38
            r4 = r39
            r5 = r52
            r7 = r62
            r9 = r84
            r10 = r85
            r11 = r96
            r13 = r100
            r14 = r101
            java.lang.String r15 = "eqBands"
            r14 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r15)
            java.lang.String r15 = "reverbEngine"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r15)
            r21.<init>()
            r14 = r22
            r0.sourceGainDb = r14
            r0.eqEnabled = r1
            r14 = r26
            r0.eqPreampDB = r14
            r14 = r28
            r0.eqAutoPreamp = r14
            r0.toneEnabled = r2
            r14 = r30
            r0.bassDB = r14
            r14 = r32
            r0.trebleDB = r14
            r14 = r34
            r0.bassFrequency = r14
            r14 = r36
            r0.trebleFrequency = r14
            r0.reverbEnabled = r3
            r0.reverbEngine = r4
            r14 = r40
            r0.reverbMix = r14
            r14 = r42
            r0.reverbDamp = r14
            r14 = r44
            r0.reverbFilter = r14
            r14 = r46
            r0.reverbFade = r14
            r14 = r48
            r0.reverbPreDelay = r14
            r14 = r50
            r0.reverbPreDelayMix = r14
            r0.reverbSize = r5
            r14 = r54
            r0.reverbClarity = r14
            r14 = r56
            r0.reverbBassDistance = r14
            r14 = r58
            r0.studioMix = r14
            r14 = r60
            r0.studioDecay = r14
            r0.studioSize = r7
            r14 = r64
            r0.studioPreDelayMS = r14
            r14 = r66
            r0.studioBassDecay = r14
            r14 = r68
            r0.studioTrebleDecay = r14
            r14 = r70
            r0.studioLowCut = r14
            r14 = r72
            r0.studioHighCut = r14
            r14 = r74
            r0.studioDiffusion = r14
            r14 = r76
            r0.studioModulation = r14
            r14 = r78
            r0.studioEarly = r14
            r14 = r80
            r0.studioWidth = r14
            r14 = r82
            r0.studioPresence = r14
            r0.studioFreeze = r9
            r0.spatialEnabled = r10
            r14 = r86
            r0.spatialAmount = r14
            r14 = r88
            r0.spatialWidth = r14
            r14 = r90
            r0.spatialCrossfeed = r14
            r14 = r92
            r0.spatialDepth = r14
            r14 = r94
            r0.spatialElevation = r14
            r0.stereoWidth = r11
            r14 = r98
            r0.balance = r14
            r0.monoDownmix = r13
            r4 = r101
            r0.limiterEnabled = r4
            r14 = r102
            r0.limiterThresholdDB = r14
            r14 = r104
            r0.limiterReleaseMS = r14
            r14 = r106
            r0.masterPreampDB = r14
            java.util.List r14 = kotlin.collections.CollectionsKt.toList(r25)
            r0.eqBands = r14
            r15 = 1
            if (r1 != 0) goto L113
            if (r2 != 0) goto L113
            if (r3 != 0) goto L113
            if (r10 != 0) goto L113
            double r1 = (double) r15
            double r1 = r11 - r1
            double r1 = java.lang.Math.abs(r1)
            r10 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 > 0) goto L113
            double r1 = java.lang.Math.abs(r98)
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 > 0) goto L113
            if (r13 != 0) goto L113
            double r1 = java.lang.Math.abs(r106)
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 <= 0) goto L101
            goto L113
        L101:
            if (r4 != 0) goto L113
            double r1 = java.lang.Math.abs(r22)
            r10 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 <= 0) goto L111
            goto L113
        L111:
            r1 = 0
            goto L114
        L113:
            r1 = r15
        L114:
            r0.needsProcessing = r1
            if (r3 != 0) goto L11c
            r1 = 0
            goto L290
        L11c:
            int r3 = r39.ordinal()
            r10 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r4 = 1000(0x3e8, float:1.401E-42)
            r12 = 4626322717216342016(0x4034000000000000, double:20.0)
            if (r3 == 0) goto L21a
            r7 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            if (r3 == r15) goto L1b0
            r9 = 2
            if (r3 != r9) goto L1aa
            r15 = 0
            r17 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r19 = 0
            r22 = r52
            r24 = r15
            r26 = r17
            r28 = r19
            double r15 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            com.sonora.player.audio.dsp.EqResponse r3 = com.sonora.player.audio.dsp.ReverbRoom.Companion
            r3.getClass()
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.EqResponse.forSize(r15)
            r15 = 0
            r19 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r22 = r46
            r24 = r15
            r28 = r19
            double r15 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            r17 = 4620130267728707584(0x401e000000000000, double:7.5)
            double r15 = r15 * r17
            r17 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r1 = r15 + r17
            double r1 = java.lang.Math.max(r10, r1)
            r9 = 4612586738352862003(0x4003333333333333, double:2.4)
            double r1 = r1 / r9
            float r9 = r3.decayAt0Hz
            double r9 = (double) r9
            double r9 = r9 * r1
            r1 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            double r1 = java.lang.Math.max(r1, r9)
            double r1 = java.lang.Math.min(r12, r1)
            float r3 = r3.minDelay
            double r9 = (double) r3
            r15 = 0
            r17 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r19 = 0
            r22 = r48
            r24 = r15
            r26 = r17
            r28 = r19
            double r15 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            double r15 = r15 * r7
            double r7 = r15 + r9
            double r5 = r0.clarityFloorMS(r5)
            double r3 = (double) r4
            double r5 = r5 / r3
            double r3 = java.lang.Math.max(r7, r5)
            double r3 = r3 + r1
            r1 = r12
            goto L286
        L1aa:
            coil.network.HttpException r0 = new coil.network.HttpException
            r0.<init>()
            throw r0
        L1b0:
            r1 = 0
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r15 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r22 = r46
            r24 = r1
            r26 = r9
            r28 = r15
            double r1 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            r9 = 4598715651500560876(0x3fd1eb851eb851ec, double:0.28)
            double r1 = r1 * r9
            r9 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            double r1 = r1 + r9
            r9 = 0
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r17 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r22 = r52
            r24 = r9
            r26 = r15
            r28 = r17
            double r9 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            r15 = 4608308318706860032(0x3ff4000000000000, double:1.25)
            double r9 = r9 * r15
            r15 = 4599976659396224614(0x3fd6666666666666, double:0.35)
            double r9 = r9 + r15
            r15 = 4585520206714805852(0x3fa30a55379c9e5c, double:0.037188208616780044)
            double r9 = r9 * r15
            r3 = -3
            double r12 = (double) r3
            double r12 = r12 * r9
            double r1 = java.lang.Math.log10(r1)
            double r12 = r12 / r1
            r1 = 0
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r15 = 0
            r22 = r48
            r24 = r1
            r26 = r9
            r28 = r15
            double r1 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            double r1 = r1 * r7
            double r5 = r0.clarityFloorMS(r5)
            double r3 = (double) r4
            double r5 = r5 / r3
            double r1 = java.lang.Math.max(r1, r5)
            double r3 = r1 + r12
        L216:
            r1 = 4626322717216342016(0x4034000000000000, double:20.0)
            goto L286
        L21a:
            if (r9 == 0) goto L221
            r1 = 4626322717216342016(0x4034000000000000, double:20.0)
            r3 = 4626322717216342016(0x4034000000000000, double:20.0)
            goto L286
        L221:
            r1 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            r5 = 4626322717216342016(0x4034000000000000, double:20.0)
            r12 = 4609884578576439706(0x3ff999999999999a, double:1.6)
            r22 = r60
            r24 = r1
            r26 = r5
            r28 = r12
            double r1 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r22 = r66
            r24 = r5
            r26 = r12
            r28 = r15
            double r5 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            r12 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r17 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r22 = r68
            r24 = r12
            r26 = r15
            r28 = r17
            double r12 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            double r5 = java.lang.Math.max(r5, r12)
            double r5 = r5 * r1
            r1 = 0
            r12 = 4643000109586448384(0x406f400000000000, double:250.0)
            r15 = 0
            r22 = r64
            r24 = r1
            r26 = r12
            r28 = r15
            double r1 = com.sonora.player.audio.dsp.EqResponse.access$limit(r22, r24, r26, r28)
            double r7 = r0.clarityFloorMS(r7)
            double r1 = java.lang.Math.max(r1, r7)
            double r3 = (double) r4
            double r1 = r1 / r3
            double r1 = r1 + r5
            double r3 = r1 + r10
            goto L216
        L286:
            double r1 = java.lang.Math.min(r1, r3)
            r3 = 0
            double r1 = java.lang.Math.max(r3, r1)
        L290:
            r0.reverbTailSeconds = r1
            r1 = 10
            int r2 = r14.size()
            int r1 = java.lang.Math.min(r1, r2)
            r0.eqCount = r1
            com.sonora.player.settings.EQBandType[] r2 = new com.sonora.player.settings.EQBandType[r1]
            r3 = 0
        L2a1:
            if (r3 >= r1) goto L2b2
            java.util.List r4 = r0.eqBands
            java.lang.Object r4 = r4.get(r3)
            com.sonora.player.settings.EQBand r4 = (com.sonora.player.settings.EQBand) r4
            com.sonora.player.settings.EQBandType r4 = r4.type
            r2[r3] = r4
            int r3 = r3 + 1
            goto L2a1
        L2b2:
            r0.eqType = r2
            int r1 = r0.eqCount
            float[] r2 = new float[r1]
            r3 = 0
        L2b9:
            if (r3 >= r1) goto L2ca
            java.util.List r4 = r0.eqBands
            java.lang.Object r4 = r4.get(r3)
            com.sonora.player.settings.EQBand r4 = (com.sonora.player.settings.EQBand) r4
            float r4 = r4.frequency
            r2[r3] = r4
            int r3 = r3 + 1
            goto L2b9
        L2ca:
            r0.eqFrequency = r2
            int r1 = r0.eqCount
            float[] r2 = new float[r1]
            r3 = 0
        L2d1:
            if (r3 >= r1) goto L2e2
            java.util.List r4 = r0.eqBands
            java.lang.Object r4 = r4.get(r3)
            com.sonora.player.settings.EQBand r4 = (com.sonora.player.settings.EQBand) r4
            float r4 = r4.bandwidth
            r2[r3] = r4
            int r3 = r3 + 1
            goto L2d1
        L2e2:
            r0.eqBandwidth = r2
            int r1 = r0.eqCount
            float[] r2 = new float[r1]
            r3 = 0
        L2e9:
            if (r3 >= r1) goto L2fa
            java.util.List r4 = r0.eqBands
            java.lang.Object r4 = r4.get(r3)
            com.sonora.player.settings.EQBand r4 = (com.sonora.player.settings.EQBand) r4
            float r4 = r4.gain
            r2[r3] = r4
            int r3 = r3 + 1
            goto L2e9
        L2fa:
            r0.eqGain = r2
            int r1 = r0.eqCount
            boolean[] r2 = new boolean[r1]
            r15 = 0
        L301:
            if (r15 >= r1) goto L312
            java.util.List r3 = r0.eqBands
            java.lang.Object r3 = r3.get(r15)
            com.sonora.player.settings.EQBand r3 = (com.sonora.player.settings.EQBand) r3
            boolean r3 = r3.bypass
            r2[r15] = r3
            int r15 = r15 + 1
            goto L301
        L312:
            r0.eqBypass = r2
            return
    }

    public final double clarityFloorMS(double r9) {
            r8 = this;
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r2 = 0
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r0 = r9
            double r9 = com.sonora.player.audio.dsp.EqResponse.access$limit(r0, r2, r4, r6)
            float r9 = (float) r9
            double r0 = r8.reverbClarity
            r6 = 0
            double r0 = com.sonora.player.audio.dsp.EqResponse.access$limit(r0, r2, r4, r6)
            float r8 = (float) r0
            r10 = 0
            float r8 = java.lang.Math.max(r10, r8)
            r0 = 1056964608(0x3f000000, float:0.5)
            float r8 = r8 / r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r8 = java.lang.Math.min(r0, r8)
            int r1 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r1 < 0) goto L2e
            int r10 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r10 > 0) goto L2c
            goto L2f
        L2c:
            r9 = r0
            goto L2f
        L2e:
            r9 = r10
        L2f:
            r10 = 1103626240(0x41c80000, float:25.0)
            r0 = 1097859072(0x41700000, float:15.0)
            float r8 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m$1(r9, r10, r0, r8)
            double r8 = (double) r8
            return r8
    }

    public final double eqGlobalGainDB(double r8) {
            r7 = this;
            boolean r0 = r7.eqEnabled
            r1 = 0
            if (r0 != 0) goto L7
            return r1
        L7:
            double r3 = r7.eqPreampDB
            boolean r0 = java.lang.Double.isInfinite(r3)
            if (r0 != 0) goto L18
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto L18
            double r3 = r7.eqPreampDB
            goto L19
        L18:
            r3 = r1
        L19:
            boolean r0 = r7.eqAutoPreamp
            if (r0 == 0) goto L5a
            com.sonora.player.audio.dsp.DspParams$BoostMemo r0 = r7.boostMemo
            if (r0 == 0) goto L2a
            double r5 = r0.sampleRate
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 != 0) goto L2a
            double r7 = r0.boostDB
            goto L55
        L2a:
            java.util.List r0 = r7.eqBands
            int r0 = r0.size()
            r5 = 10
            if (r0 <= r5) goto L3c
            java.util.List r0 = r7.eqBands
            r6 = 0
            java.util.List r0 = r0.subList(r6, r5)
            goto L3e
        L3c:
            java.util.List r0 = r7.eqBands
        L3e:
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 <= 0) goto L44
            r1 = r8
            goto L49
        L44:
            r1 = 4676829883349860352(0x40e7700000000000, double:48000.0)
        L49:
            double r0 = com.sonora.player.audio.dsp.EqResponse.maxBoostDB(r0, r1)
            com.sonora.player.audio.dsp.DspParams$BoostMemo r2 = new com.sonora.player.audio.dsp.DspParams$BoostMemo
            r2.<init>(r8, r0)
            r7.boostMemo = r2
            r7 = r0
        L55:
            double r7 = -r7
            double r3 = java.lang.Math.min(r3, r7)
        L5a:
            r7 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r7 = java.lang.Math.min(r7, r3)
            r0 = -4595923419731591168(0xc038000000000000, double:-24.0)
            double r7 = java.lang.Math.max(r0, r7)
            return r7
    }
}
