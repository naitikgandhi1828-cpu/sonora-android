package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public final class BiquadBank {
    public final int bands;
    public final float[] bw;
    public int channels;
    public final double[] coef;
    public final double[] coefEnd;
    public final double[] coefInc;
    public final float[] endBw;
    public final float[] endF;
    public final float[] endG;
    public final float[] f;
    public final float[] g;
    public int liveCount;
    public double[] memory;
    public final double[] mix;
    public final double[] mixInc;
    public final int[] mixLeft;
    public final double[] mixTarget;
    public final boolean[] on;
    public double sampleRate;
    public final float[] startBw;
    public final float[] startF;
    public final float[] startG;
    public int stepCount;
    public final int[] stepLeft;
    public int stepSamples;
    public final int[] stepsDone;
    public final com.sonora.player.settings.EQBandType[] type;
    public final float[] wantBw;
    public final float[] wantF;
    public final float[] wantG;
    public final boolean[] wantOn;
    public final com.sonora.player.settings.EQBandType[] wantType;

    public BiquadBank(int r8) {
            r7 = this;
            r7.<init>()
            r7.bands = r8
            boolean[] r0 = new boolean[r8]
            r7.wantOn = r0
            com.sonora.player.settings.EQBandType[] r0 = new com.sonora.player.settings.EQBandType[r8]
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r8) goto L16
            com.sonora.player.settings.EQBandType r3 = com.sonora.player.settings.EQBandType.parametric
            r0[r2] = r3
            int r2 = r2 + 1
            goto Ld
        L16:
            r7.wantType = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r2 = r1
        L1d:
            r3 = 1148846080(0x447a0000, float:1000.0)
            if (r2 >= r8) goto L26
            r0[r2] = r3
            int r2 = r2 + 1
            goto L1d
        L26:
            r7.wantF = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r2 = r1
        L2d:
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r2 >= r8) goto L36
            r0[r2] = r4
            int r2 = r2 + 1
            goto L2d
        L36:
            r7.wantBw = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r7.wantG = r0
            boolean[] r0 = new boolean[r8]
            r7.on = r0
            com.sonora.player.settings.EQBandType[] r0 = new com.sonora.player.settings.EQBandType[r8]
            r2 = r1
        L45:
            if (r2 >= r8) goto L4e
            com.sonora.player.settings.EQBandType r5 = com.sonora.player.settings.EQBandType.parametric
            r0[r2] = r5
            int r2 = r2 + 1
            goto L45
        L4e:
            r7.type = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r2 = r1
        L55:
            if (r2 >= r8) goto L5c
            r0[r2] = r3
            int r2 = r2 + 1
            goto L55
        L5c:
            r7.f = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r2 = r1
        L63:
            if (r2 >= r8) goto L6a
            r0[r2] = r4
            int r2 = r2 + 1
            goto L63
        L6a:
            r7.bw = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r7.g = r0
            float[] r0 = new float[r8]
            r2 = r1
        L75:
            if (r2 >= r8) goto L7c
            r0[r2] = r3
            int r2 = r2 + 1
            goto L75
        L7c:
            r7.startF = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r2 = r1
        L83:
            if (r2 >= r8) goto L8a
            r0[r2] = r4
            int r2 = r2 + 1
            goto L83
        L8a:
            r7.startBw = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r7.startG = r0
            float[] r0 = new float[r8]
            r2 = r1
        L95:
            if (r2 >= r8) goto L9c
            r0[r2] = r3
            int r2 = r2 + 1
            goto L95
        L9c:
            r7.endF = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r2 = r1
        La3:
            if (r2 >= r8) goto Laa
            r0[r2] = r4
            int r2 = r2 + 1
            goto La3
        Laa:
            r7.endBw = r0
            int r8 = r7.bands
            float[] r0 = new float[r8]
            r7.endG = r0
            int[] r0 = new int[r8]
            r7.stepsDone = r0
            int[] r0 = new int[r8]
            r7.stepLeft = r0
            int r0 = r8 * 5
            double[] r2 = new double[r0]
            r7.coef = r2
            double[] r2 = new double[r0]
            r7.coefInc = r2
            double[] r0 = new double[r0]
            r7.coefEnd = r0
            double[] r0 = new double[r8]
            r2 = r1
        Lcb:
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r2 >= r8) goto Ld4
            r0[r2] = r3
            int r2 = r2 + 1
            goto Lcb
        Ld4:
            r7.mix = r0
            int r8 = r7.bands
            double[] r0 = new double[r8]
            r7.mixInc = r0
            double[] r0 = new double[r8]
            r2 = r1
        Ldf:
            if (r2 >= r8) goto Le6
            r0[r2] = r3
            int r2 = r2 + 1
            goto Ldf
        Le6:
            r7.mixTarget = r0
            int r8 = r7.bands
            int[] r0 = new int[r8]
            r7.mixLeft = r0
            double[] r0 = new double[r1]
            r7.memory = r0
            r5 = 4676829883349860352(0x40e7700000000000, double:48000.0)
            r7.sampleRate = r5
            r0 = 32
            r7.stepSamples = r0
            r0 = 45
            r7.stepCount = r0
        L101:
            if (r1 >= r8) goto L10c
            double[] r0 = r7.coef
            int r2 = r1 * 5
            r0[r2] = r3
            int r1 = r1 + 1
            goto L101
        L10c:
            return
    }

    public static float clamp(float r1, float r2, float r3) {
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 < 0) goto Lb
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 > 0) goto L9
            goto L10
        L9:
            r1 = r3
            goto L10
        Lb:
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L10
            r1 = r2
        L10:
            return r1
    }

    public final void beginStep(int r14) {
            r13 = this;
            int r8 = r14 * 5
            int[] r0 = r13.stepsDone
            r0 = r0[r14]
            int r0 = r0 + 1
            int r1 = r13.stepCount
            float[] r2 = r13.endG
            float[] r3 = r13.endBw
            float[] r4 = r13.endF
            float[] r5 = r13.g
            float[] r6 = r13.bw
            float[] r7 = r13.f
            if (r0 < r1) goto L25
            r0 = r4[r14]
            r7[r14] = r0
            r0 = r3[r14]
            r6[r14] = r0
            r0 = r2[r14]
            r5[r14] = r0
            goto L66
        L25:
            float r0 = (float) r0
            float r1 = (float) r1
            float r0 = r0 / r1
            float[] r1 = r13.startF
            r9 = r1[r14]
            double r9 = (double) r9
            double r9 = java.lang.Math.log(r9)
            float r9 = (float) r9
            r4 = r4[r14]
            double r10 = (double) r4
            double r10 = java.lang.Math.log(r10)
            float r4 = (float) r10
            r1 = r1[r14]
            double r10 = (double) r1
            double r10 = java.lang.Math.log(r10)
            float r1 = (float) r10
            float r1 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r4, r1, r0, r9)
            double r9 = (double) r1
            double r9 = java.lang.Math.exp(r9)
            float r1 = (float) r9
            r7[r14] = r1
            float[] r1 = r13.startBw
            r1 = r1[r14]
            r3 = r3[r14]
            float r1 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r3, r1, r0, r1)
            r6[r14] = r1
            float[] r1 = r13.startG
            r1 = r1[r14]
            r2 = r2[r14]
            float r0 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r2, r1, r0, r1)
            r5[r14] = r0
        L66:
            com.sonora.player.settings.EQBandType[] r0 = r13.type
            r0 = r0[r14]
            r1 = r7[r14]
            r2 = r6[r14]
            r3 = r5[r14]
            double r4 = r13.sampleRate
            double[] r6 = r13.coefEnd
            r7 = r8
            boolean r0 = com.sonora.player.audio.dsp.EqResponse.design$app_release(r0, r1, r2, r3, r4, r6, r7)
            r1 = 5
            double[] r2 = r13.coef
            double[] r3 = r13.coefEnd
            r4 = 0
            if (r0 != 0) goto L8d
            r0 = r4
        L82:
            if (r0 >= r1) goto L8d
            int r5 = r8 + r0
            r6 = r2[r5]
            r3[r5] = r6
            int r0 = r0 + 1
            goto L82
        L8d:
            int r0 = r13.stepSamples
            double r5 = (double) r0
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r9 = r9 / r5
        L93:
            if (r4 >= r1) goto La4
            int r0 = r8 + r4
            r5 = r3[r0]
            r11 = r2[r0]
            double r5 = r5 - r11
            double r5 = r5 * r9
            double[] r7 = r13.coefInc
            r7[r0] = r5
            int r4 = r4 + 1
            goto L93
        La4:
            int[] r0 = r13.stepLeft
            int r13 = r13.stepSamples
            r0[r14] = r13
            return
    }

    public final void clear() {
            r4 = this;
            double[] r4 = r4.memory
            int r0 = r4.length
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            r1 = 0
            r2 = 0
            java.util.Arrays.fill(r4, r1, r0, r2)
            return
    }

    public final void configure(int r3, int r4) {
            r2 = this;
            int r0 = r2.channels
            if (r4 == r0) goto Lf
            r2.channels = r4
            int r0 = r2.bands
            int r0 = r0 * r4
            int r0 = r0 * 4
            double[] r4 = new double[r0]
            r2.memory = r4
        Lf:
            double r0 = (double) r3
            r2.sampleRate = r0
            int r4 = r3 / 1500
            r0 = 8
            int r4 = java.lang.Math.max(r0, r4)
            r2.stepSamples = r4
            float r3 = (float) r3
            r0 = 1022739087(0x3cf5c28f, float:0.03)
            float r3 = r3 * r0
            int r3 = (int) r3
            int r3 = r3 / r4
            r4 = 1
            int r3 = java.lang.Math.max(r4, r3)
            r2.stepCount = r3
            r2.clear()
            return
    }

    public final void fadeTo(double r4, int r6) {
            r3 = this;
            double[] r0 = r3.mixTarget
            r1 = r0[r6]
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L9
            return
        L9:
            r0[r6] = r4
            int r0 = r3.stepSamples
            int r1 = r3.stepCount
            int r0 = r0 * r1
            double[] r1 = r3.mix
            r1 = r1[r6]
            double r4 = r4 - r1
            double r1 = (double) r0
            double r4 = r4 / r1
            double[] r1 = r3.mixInc
            r1[r6] = r4
            int[] r3 = r3.mixLeft
            r3[r6] = r0
            return
    }

    public final void forget(int r5) {
            r4 = this;
            int r0 = r4.channels
            int r5 = r5 * r0
            int r5 = r5 * 4
            double[] r1 = r4.memory
            int r1 = r1.length
            int r0 = r0 * 4
            int r0 = r0 + r5
            int r0 = java.lang.Math.min(r1, r0)
        Lf:
            if (r5 >= r0) goto L1a
            double[] r1 = r4.memory
            r2 = 0
            r1[r5] = r2
            int r5 = r5 + 1
            goto Lf
        L1a:
            return
    }

    public final void process(float[][] r76, int r77, int r78) {
            r75 = this;
            r0 = r75
            r1 = r76
            r2 = r78
            java.lang.String r3 = "ch"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            int r3 = r0.liveCount
            if (r3 != 0) goto L10
            return
        L10:
            int r3 = r0.channels
            r4 = r77
            int r3 = java.lang.Math.min(r4, r3)
            r5 = 0
        L19:
            int r6 = r0.bands
            if (r5 >= r6) goto L353
            r6 = 0
        L1e:
            if (r6 >= r2) goto L344
            boolean[] r7 = r0.on
            boolean r8 = r7[r5]
            if (r8 == 0) goto L344
            int r8 = r2 - r6
            int[] r9 = r0.stepLeft
            r10 = r9[r5]
            int[] r11 = r0.mixLeft
            r12 = r11[r5]
            if (r10 <= 0) goto L35
            if (r10 >= r8) goto L35
            r8 = r10
        L35:
            if (r12 <= 0) goto L3a
            if (r12 >= r8) goto L3a
            r8 = r12
        L3a:
            double[] r14 = r0.mixInc
            double[] r15 = r0.coefInc
            r16 = 4158027847206421152(0x39b4484bfeebc2a0, double:1.0E-30)
            r18 = -5065344189648354656(0xb9b4484bfeebc2a0, double:-1.0E-30)
            double[] r13 = r0.mix
            double[] r4 = r0.coef
            r20 = 0
            if (r10 > 0) goto L1f1
            if (r12 > 0) goto L1f1
            r22 = r13[r5]
            r24 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r22 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r22 != 0) goto L1f1
            r2 = 2
            if (r3 != r2) goto L14b
            r2 = 0
            r22 = r1[r2]
            r2 = 1
            r23 = r1[r2]
            int r2 = r5 * 5
            r24 = r4[r2]
            int r26 = r2 + 1
            r26 = r4[r26]
            int r28 = r2 + 2
            r28 = r4[r28]
            int r30 = r2 + 3
            r30 = r4[r30]
            int r2 = r2 + 4
            r32 = r4[r2]
            double[] r2 = r0.memory
            int r34 = r5 * 8
            r35 = r2[r34]
            int r37 = r34 + 1
            r38 = r2[r37]
            int r40 = r34 + 2
            r41 = r2[r40]
            int r43 = r34 + 3
            r44 = r2[r43]
            int r46 = r34 + 4
            r47 = r2[r46]
            int r49 = r34 + 5
            r50 = r2[r49]
            int r52 = r34 + 6
            r53 = r2[r52]
            int r55 = r34 + 7
            r56 = r2[r55]
            r58 = r11
            int r11 = r6 + r8
            r59 = r7
            r7 = r6
        La0:
            if (r7 >= r11) goto Lfd
            r60 = r11
            r11 = r22[r7]
            r61 = r12
            double r11 = (double) r11
            r62 = r9
            r9 = r23[r7]
            r63 = r10
            double r9 = (double) r9
            double r64 = r24 * r11
            double r66 = r26 * r35
            double r66 = r66 + r64
            double r38 = r38 * r28
            double r38 = r38 + r66
            double r64 = r30 * r41
            double r38 = r38 - r64
            double r44 = r44 * r32
            r64 = r11
            double r11 = r38 - r44
            double r38 = r24 * r9
            double r44 = r26 * r47
            double r44 = r44 + r38
            double r50 = r50 * r28
            double r50 = r50 + r44
            double r38 = r30 * r53
            double r50 = r50 - r38
            double r56 = r56 * r32
            r66 = r9
            double r9 = r50 - r56
            r68 = r13
            float r13 = (float) r11
            r22[r7] = r13
            float r13 = (float) r9
            r23[r7] = r13
            int r7 = r7 + 1
            r38 = r35
            r44 = r41
            r50 = r47
            r56 = r53
            r35 = r64
            r47 = r66
            r13 = r68
            r53 = r9
            r41 = r11
            r11 = r60
            r12 = r61
            r9 = r62
            r10 = r63
            goto La0
        Lfd:
            r62 = r9
            r63 = r10
            r61 = r12
            r68 = r13
            int r7 = (r41 > r18 ? 1 : (r41 == r18 ? 0 : -1))
            if (r7 <= 0) goto L10f
            int r7 = (r41 > r16 ? 1 : (r41 == r16 ? 0 : -1))
            if (r7 >= 0) goto L10f
            r41 = r20
        L10f:
            int r7 = (r44 > r18 ? 1 : (r44 == r18 ? 0 : -1))
            if (r7 <= 0) goto L119
            int r7 = (r44 > r16 ? 1 : (r44 == r16 ? 0 : -1))
            if (r7 >= 0) goto L119
            r44 = r20
        L119:
            int r7 = (r53 > r18 ? 1 : (r53 == r18 ? 0 : -1))
            if (r7 <= 0) goto L123
            int r7 = (r53 > r16 ? 1 : (r53 == r16 ? 0 : -1))
            if (r7 >= 0) goto L123
            r53 = r20
        L123:
            int r7 = (r56 > r18 ? 1 : (r56 == r18 ? 0 : -1))
            if (r7 <= 0) goto L12d
            int r7 = (r56 > r16 ? 1 : (r56 == r16 ? 0 : -1))
            if (r7 >= 0) goto L12d
            r56 = r20
        L12d:
            r2[r34] = r35
            r2[r37] = r38
            r2[r40] = r41
            r2[r43] = r44
            r2[r46] = r47
            r2[r49] = r50
            r2[r52] = r53
            r2[r55] = r56
            r39 = r3
            r42 = r4
            r40 = r6
        L143:
            r45 = r8
            r38 = r14
            r41 = r15
            goto L2eb
        L14b:
            r59 = r7
            r62 = r9
            r63 = r10
            r58 = r11
            r61 = r12
            r68 = r13
            r2 = 0
        L158:
            if (r2 >= r3) goto L1e9
            r7 = r1[r2]
            int r9 = r5 * 5
            r10 = r4[r9]
            int r12 = r9 + 1
            r12 = r4[r12]
            int r22 = r9 + 2
            r22 = r4[r22]
            int r24 = r9 + 3
            r24 = r4[r24]
            int r9 = r9 + 4
            r26 = r4[r9]
            double[] r9 = r0.memory
            int r1 = r0.channels
            int r1 = r1 * r5
            int r1 = r1 + r2
            int r1 = r1 * 4
            r28 = r9[r1]
            int r30 = r1 + 1
            r31 = r9[r30]
            int r33 = r1 + 2
            r34 = r9[r33]
            int r36 = r1 + 3
            r37 = r9[r36]
            r39 = r3
            int r3 = r6 + r8
            r40 = r6
        L18c:
            if (r6 >= r3) goto L1bf
            r41 = r3
            r3 = r7[r6]
            r42 = r4
            double r3 = (double) r3
            double r43 = r10 * r3
            double r45 = r12 * r28
            double r45 = r45 + r43
            double r31 = r31 * r22
            double r31 = r31 + r45
            double r43 = r24 * r34
            double r31 = r31 - r43
            double r37 = r37 * r26
            r43 = r3
            double r3 = r31 - r37
            r45 = r10
            float r10 = (float) r3
            r7[r6] = r10
            int r6 = r6 + 1
            r31 = r28
            r37 = r34
            r28 = r43
            r10 = r45
            r34 = r3
            r3 = r41
            r4 = r42
            goto L18c
        L1bf:
            r42 = r4
            int r3 = (r34 > r18 ? 1 : (r34 == r18 ? 0 : -1))
            if (r3 <= 0) goto L1cb
            int r3 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            if (r3 >= 0) goto L1cb
            r34 = r20
        L1cb:
            int r3 = (r37 > r18 ? 1 : (r37 == r18 ? 0 : -1))
            if (r3 <= 0) goto L1d5
            int r3 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            if (r3 >= 0) goto L1d5
            r37 = r20
        L1d5:
            r9[r1] = r28
            r9[r30] = r31
            r9[r33] = r34
            r9[r36] = r37
            int r2 = r2 + 1
            r1 = r76
            r3 = r39
            r6 = r40
            r4 = r42
            goto L158
        L1e9:
            r42 = r4
            r40 = r6
            r39 = r3
            goto L143
        L1f1:
            r39 = r3
            r42 = r4
            r40 = r6
            r59 = r7
            r62 = r9
            r63 = r10
            r58 = r11
            r61 = r12
            r68 = r13
            int r1 = r5 * 5
            r2 = r15[r1]
            int r4 = r1 + 1
            r6 = r15[r4]
            int r9 = r1 + 2
            r10 = r15[r9]
            int r12 = r1 + 3
            r22 = r15[r12]
            int r13 = r1 + 4
            r24 = r15[r13]
            r26 = r14[r5]
            r28 = r42[r1]
            r30 = r42[r4]
            r32 = r42[r9]
            r34 = r42[r12]
            r36 = r42[r13]
            r43 = r68[r5]
            r38 = r14
            double[] r14 = r0.memory
            r41 = r15
            int r15 = r40 + r8
            r45 = r8
            r46 = r10
            r10 = r39
            r8 = 0
        L234:
            if (r8 >= r10) goto L2dd
            r11 = r76[r8]
            r39 = r10
            int r10 = r0.channels
            int r10 = r10 * r5
            int r10 = r10 + r8
            int r10 = r10 * 4
            r28 = r14[r10]
            int r30 = r10 + 1
            r31 = r14[r30]
            int r33 = r10 + 2
            r34 = r14[r33]
            int r36 = r10 + 3
            r43 = r14[r36]
            r48 = r42[r1]
            r50 = r42[r4]
            r52 = r42[r9]
            r54 = r42[r12]
            r56 = r42[r13]
            r64 = r68[r5]
            r0 = r40
            r73 = r28
            r28 = r48
            r48 = r43
            r43 = r34
            r34 = r31
            r31 = r73
        L268:
            if (r0 >= r15) goto L2a7
            double r28 = r28 + r2
            double r50 = r50 + r6
            double r52 = r52 + r46
            double r54 = r54 + r22
            double r56 = r56 + r24
            double r64 = r64 + r26
            r66 = r2
            r2 = r11[r0]
            double r2 = (double) r2
            double r69 = r28 * r2
            double r71 = r50 * r31
            double r71 = r71 + r69
            double r34 = r34 * r52
            double r34 = r34 + r71
            double r69 = r54 * r43
            double r34 = r34 - r69
            double r48 = r48 * r56
            double r34 = r34 - r48
            double r48 = r34 - r2
            double r48 = r48 * r64
            r69 = r6
            double r6 = r48 + r2
            float r6 = (float) r6
            r11[r0] = r6
            int r0 = r0 + 1
            r48 = r43
            r6 = r69
            r43 = r34
            r34 = r31
            r31 = r2
            r2 = r66
            goto L268
        L2a7:
            r66 = r2
            r69 = r6
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 <= 0) goto L2b5
            int r0 = (r43 > r16 ? 1 : (r43 == r16 ? 0 : -1))
            if (r0 >= 0) goto L2b5
            r43 = r20
        L2b5:
            int r0 = (r48 > r18 ? 1 : (r48 == r18 ? 0 : -1))
            if (r0 <= 0) goto L2bf
            int r0 = (r48 > r16 ? 1 : (r48 == r16 ? 0 : -1))
            if (r0 >= 0) goto L2bf
            r48 = r20
        L2bf:
            r14[r10] = r31
            r14[r30] = r34
            r14[r33] = r43
            r14[r36] = r48
            int r8 = r8 + 1
            r0 = r75
            r10 = r39
            r30 = r50
            r32 = r52
            r34 = r54
            r36 = r56
            r43 = r64
            r2 = r66
            r6 = r69
            goto L234
        L2dd:
            r39 = r10
            r42[r1] = r28
            r42[r4] = r30
            r42[r9] = r32
            r42[r12] = r34
            r42[r13] = r36
            r68[r5] = r43
        L2eb:
            int r6 = r40 + r45
            if (r63 <= 0) goto L321
            int r10 = r63 - r45
            r62[r5] = r10
            if (r10 != 0) goto L321
            int r0 = r5 * 5
            r2 = 0
        L2f8:
            r1 = 5
            if (r2 >= r1) goto L30a
            int r1 = r0 + r2
            r3 = r75
            double[] r4 = r3.coefEnd
            r7 = r4[r1]
            r42[r1] = r7
            r41[r1] = r20
            int r2 = r2 + 1
            goto L2f8
        L30a:
            r3 = r75
            int[] r0 = r3.stepsDone
            r1 = r0[r5]
            r2 = 1
            int r1 = r1 + r2
            r0[r5] = r1
            int r0 = r3.stepCount
            if (r1 >= r0) goto L31d
            r3.beginStep(r5)
            r0 = 0
            goto L324
        L31d:
            r0 = 0
            r62[r5] = r0
            goto L324
        L321:
            r0 = 0
            r3 = r75
        L324:
            if (r61 <= 0) goto L33b
            boolean r1 = r59[r5]
            if (r1 == 0) goto L33b
            int r12 = r61 - r45
            r58[r5] = r12
            if (r12 != 0) goto L33b
            double[] r1 = r3.mixTarget
            r1 = r1[r5]
            r68[r5] = r1
            r38[r5] = r20
            r3.steer(r5)
        L33b:
            r1 = r76
            r2 = r78
            r0 = r3
            r3 = r39
            goto L1e
        L344:
            r39 = r3
            r3 = r0
            r0 = 0
            int r5 = r5 + 1
            r1 = r76
            r2 = r78
            r0 = r3
            r3 = r39
            goto L19
        L353:
            return
    }

    public final void setBand(int r8, com.sonora.player.settings.EQBandType r9, float r10, float r11, float r12, boolean r13) {
            r7 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 1101004800(0x41a00000, float:20.0)
            r1 = 1184645120(0x469c4000, float:20000.0)
            float r10 = clamp(r10, r0, r1)
            r0 = 1028443341(0x3d4ccccd, float:0.05)
            r1 = 1084227584(0x40a00000, float:5.0)
            float r11 = clamp(r11, r0, r1)
            boolean r0 = r9.getUsesGain()
            r1 = 0
            if (r0 == 0) goto L27
            r0 = -1044381696(0xffffffffc1c00000, float:-24.0)
            r2 = 1103101952(0x41c00000, float:24.0)
            float r12 = clamp(r12, r0, r2)
            goto L28
        L27:
            r12 = r1
        L28:
            int r0 = (r10 > r10 ? 1 : (r10 == r10 ? 0 : -1))
            if (r0 != 0) goto L41
            int r0 = (r11 > r11 ? 1 : (r11 == r11 ? 0 : -1))
            if (r0 != 0) goto L41
            int r0 = (r12 > r12 ? 1 : (r12 == r12 ? 0 : -1))
            if (r0 != 0) goto L41
            boolean r0 = r9.getUsesGain()
            if (r0 == 0) goto L3f
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 != 0) goto L3f
            goto L41
        L3f:
            r0 = 1
            goto L42
        L41:
            r0 = 0
        L42:
            boolean[] r1 = r7.wantOn
            float[] r2 = r7.wantG
            float[] r3 = r7.wantBw
            float[] r4 = r7.wantF
            com.sonora.player.settings.EQBandType[] r5 = r7.wantType
            if (r13 != 0) goto L6b
            boolean r6 = r1[r8]
            if (r0 != r6) goto L6b
            if (r0 == 0) goto L6a
            r6 = r5[r8]
            if (r6 != r9) goto L6b
            r6 = r4[r8]
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 != 0) goto L6b
            r6 = r3[r8]
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 != 0) goto L6b
            r6 = r2[r8]
            int r6 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r6 != 0) goto L6b
        L6a:
            return
        L6b:
            r1[r8] = r0
            if (r0 == 0) goto L77
            r5[r8] = r9
            r4[r8] = r10
            r3[r8] = r11
            r2[r8] = r12
        L77:
            if (r13 == 0) goto L7d
            r7.snapTo(r8)
            goto L80
        L7d:
            r7.steer(r8)
        L80:
            return
    }

    public final void setIdentity(int r3, boolean r4) {
            r2 = this;
            boolean[] r0 = r2.wantOn
            boolean r1 = r0[r3]
            if (r1 != 0) goto L9
            if (r4 != 0) goto L9
            return
        L9:
            r1 = 0
            r0[r3] = r1
            if (r4 == 0) goto L12
            r2.snapTo(r3)
            goto L15
        L12:
            r2.steer(r3)
        L15:
            return
    }

    public final void snapTo(int r14) {
            r13 = this;
            int r8 = r14 * 5
            boolean[] r0 = r13.wantOn
            boolean r0 = r0[r14]
            float[] r9 = r13.g
            float[] r10 = r13.bw
            float[] r11 = r13.f
            if (r0 == 0) goto L35
            com.sonora.player.settings.EQBandType[] r0 = r13.wantType
            r0 = r0[r14]
            com.sonora.player.settings.EQBandType[] r1 = r13.type
            r1[r14] = r0
            float[] r1 = r13.wantF
            r1 = r1[r14]
            r11[r14] = r1
            float[] r1 = r13.wantBw
            r1 = r1[r14]
            r10[r14] = r1
            float[] r1 = r13.wantG
            r3 = r1[r14]
            r9[r14] = r3
            r1 = r11[r14]
            r2 = r10[r14]
            double r4 = r13.sampleRate
            double[] r6 = r13.coef
            r7 = r8
            boolean r0 = com.sonora.player.audio.dsp.EqResponse.design$app_release(r0, r1, r2, r3, r4, r6, r7)
        L35:
            double[] r1 = r13.coef
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r4 = 0
            if (r0 != 0) goto L4f
            r1[r8] = r2
            int r6 = r8 + 1
            r1[r6] = r4
            int r6 = r8 + 2
            r1[r6] = r4
            int r6 = r8 + 3
            r1[r6] = r4
            int r6 = r8 + 4
            r1[r6] = r4
        L4f:
            float[] r6 = r13.endF
            r7 = r11[r14]
            r6[r14] = r7
            float[] r6 = r13.endBw
            r7 = r10[r14]
            r6[r14] = r7
            float[] r6 = r13.endG
            r7 = r9[r14]
            r6[r14] = r7
            r6 = 0
            r7 = r6
        L63:
            r9 = 5
            if (r7 >= r9) goto L75
            int r9 = r8 + r7
            double[] r10 = r13.coefInc
            r10[r9] = r4
            double[] r10 = r13.coefEnd
            r11 = r1[r9]
            r10[r9] = r11
            int r7 = r7 + 1
            goto L63
        L75:
            int[] r1 = r13.stepLeft
            r1[r14] = r6
            double[] r1 = r13.mix
            r1[r14] = r2
            double[] r1 = r13.mixTarget
            r1[r14] = r2
            double[] r1 = r13.mixInc
            r1[r14] = r4
            int[] r1 = r13.mixLeft
            r1[r14] = r6
            boolean[] r1 = r13.on
            boolean r2 = r1[r14]
            if (r0 == r2) goto L9b
            r1[r14] = r0
            int r1 = r13.liveCount
            if (r0 == 0) goto L97
            r0 = 1
            goto L98
        L97:
            r0 = -1
        L98:
            int r1 = r1 + r0
            r13.liveCount = r1
        L9b:
            r13.forget(r14)
            return
    }

    public final void steer(int r35) {
            r34 = this;
            r0 = r34
            r1 = r35
            boolean[] r2 = r0.on
            boolean r3 = r2[r1]
            boolean[] r4 = r0.wantOn
            double[] r5 = r0.coefInc
            double[] r6 = r0.coef
            int[] r7 = r0.stepLeft
            double[] r8 = r0.mix
            int[] r9 = r0.mixLeft
            float[] r10 = r0.g
            float[] r11 = r0.bw
            float[] r12 = r0.f
            float[] r13 = r0.endBw
            float[] r14 = r0.endG
            float[] r15 = r0.endF
            r16 = r5
            float[] r5 = r0.wantG
            r17 = r6
            float[] r6 = r0.wantBw
            r18 = r7
            float[] r7 = r0.wantF
            r19 = r2
            com.sonora.player.settings.EQBandType[] r2 = r0.type
            r20 = r8
            com.sonora.player.settings.EQBandType[] r8 = r0.wantType
            r21 = 0
            r22 = r9
            r23 = r10
            if (r3 == 0) goto Lcb
            boolean r3 = r4[r1]
            if (r3 == 0) goto L84
            r3 = r8[r1]
            r9 = r2[r1]
            if (r3 != r9) goto L84
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r0.fadeTo(r9, r1)
            r2 = r7[r1]
            r3 = r6[r1]
            r4 = r5[r1]
            r5 = r15[r1]
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 != 0) goto L64
            r5 = r13[r1]
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 != 0) goto L64
            r5 = r14[r1]
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 != 0) goto L64
            goto L83
        L64:
            r5 = r12[r1]
            float[] r6 = r0.startF
            r6[r1] = r5
            r5 = r11[r1]
            float[] r6 = r0.startBw
            r6[r1] = r5
            r5 = r23[r1]
            float[] r6 = r0.startG
            r6[r1] = r5
            r15[r1] = r2
            r13[r1] = r3
            r14[r1] = r4
            int[] r2 = r0.stepsDone
            r2[r1] = r21
            r34.beginStep(r35)
        L83:
            return
        L84:
            r9 = 0
            r0.fadeTo(r9, r1)
            r3 = r22[r1]
            if (r3 > 0) goto Lca
            r24 = r20[r1]
            int r3 = (r24 > r9 ? 1 : (r24 == r9 ? 0 : -1))
            if (r3 != 0) goto Lca
            int r3 = r1 * 5
            r19[r1] = r21
            int r9 = r0.liveCount
            int r9 = r9 + (-1)
            r0.liveCount = r9
            r18[r1] = r21
            r22[r1] = r21
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r17[r3] = r9
            int r9 = r3 + 1
            r24 = 0
            r17[r9] = r24
            int r9 = r3 + 2
            r17[r9] = r24
            int r9 = r3 + 3
            r17[r9] = r24
            int r9 = r3 + 4
            r17[r9] = r24
            r10 = r21
            r9 = 5
        Lba:
            if (r10 >= r9) goto Lc6
            int r9 = r3 + r10
            r16[r9] = r24
            int r10 = r10 + 1
            r9 = 5
            r24 = 0
            goto Lba
        Lc6:
            r34.forget(r35)
            goto Lcb
        Lca:
            return
        Lcb:
            boolean r3 = r4[r1]
            if (r3 == 0) goto L14e
            int r3 = r1 * 5
            r26 = r8[r1]
            r2[r1] = r26
            r2 = r7[r1]
            r12[r1] = r2
            r2 = r6[r1]
            r11[r1] = r2
            r29 = r5[r1]
            r23[r1] = r29
            r27 = r12[r1]
            r28 = r11[r1]
            double r4 = r0.sampleRate
            double[] r2 = r0.coef
            r30 = r4
            r32 = r2
            r33 = r3
            boolean r2 = com.sonora.player.audio.dsp.EqResponse.design$app_release(r26, r27, r28, r29, r30, r32, r33)
            if (r2 != 0) goto L10c
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r17[r3] = r4
            int r0 = r3 + 1
            r4 = 0
            r17[r0] = r4
            int r0 = r3 + 2
            r17[r0] = r4
            int r0 = r3 + 3
            r17[r0] = r4
            int r3 = r3 + 4
            r17[r3] = r4
            goto L14e
        L10c:
            r4 = 0
            r2 = r12[r1]
            r15[r1] = r2
            r2 = r11[r1]
            r13[r1] = r2
            r2 = r23[r1]
            r14[r1] = r2
            r6 = r21
            r2 = 5
        L11d:
            if (r6 >= r2) goto L12e
            int r7 = r3 + r6
            r16[r7] = r4
            double[] r4 = r0.coefEnd
            r8 = r17[r7]
            r4[r7] = r8
            int r6 = r6 + 1
            r4 = 0
            goto L11d
        L12e:
            r18[r1] = r21
            r34.forget(r35)
            r2 = 1
            r19[r1] = r2
            int r3 = r0.liveCount
            int r3 = r3 + r2
            r0.liveCount = r3
            r2 = 0
            r20[r1] = r2
            double[] r4 = r0.mixTarget
            r4[r1] = r2
            double[] r4 = r0.mixInc
            r4[r1] = r2
            r22[r1] = r21
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r0.fadeTo(r2, r1)
        L14e:
            return
    }
}
