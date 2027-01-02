package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public final class SonoraDspUnit {
    public float attackCoef;
    public final float[] cur;
    public float ease;
    public float easeStep;
    public float envelope;
    public float gain;
    public int glideSamples;
    public final float[] inc;
    public boolean limiterOn;
    public float[][] look;
    public int lookMask;
    public int lookSize;
    public int lookWrite;
    public float offStep;
    public int rampLeft;
    public float releaseCoef;
    public float releaseMS;
    public float sampleRate;
    public final float[] tgt;

    public SonoraDspUnit() {
            r2 = this;
            r2.<init>()
            r0 = 6
            float[] r1 = new float[r0]
            r2.cur = r1
            float[] r1 = new float[r0]
            r2.tgt = r1
            float[] r0 = new float[r0]
            r2.inc = r0
            r0 = 1440(0x5a0, float:2.018E-42)
            r2.glideSamples = r0
            r0 = 1195081728(0x473b8000, float:48000.0)
            r2.sampleRate = r0
            r0 = 1123024896(0x42f00000, float:120.0)
            r2.releaseMS = r0
            r0 = 1065344827(0x3f7fdf3b, float:0.9995)
            r2.releaseCoef = r0
            r0 = 1051931443(0x3eb33333, float:0.35)
            r2.attackCoef = r0
            r0 = 970617870(0x39da740e, float:4.1666668E-4)
            r2.offStep = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.ease = r0
            r1 = 1065302884(0x3f7f3b64, float:0.997)
            r2.easeStep = r1
            r2.gain = r0
            r0 = 0
            float[][] r0 = new float[r0][]
            r2.look = r0
            r0 = 64
            r2.lookSize = r0
            r2.setNeutral()
            return
    }

    public final boolean aim(float r2, int r3) {
            r1 = this;
            float[] r1 = r1.tgt
            r0 = r1[r3]
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            r1[r3] = r2
            r1 = 1
            return r1
    }

    public final void clear() {
            r5 = this;
            float[][] r0 = r5.look
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r1) goto Lf
            r4 = r0[r3]
            kotlin.collections.ArraysKt.fill$default(r4)
            int r3 = r3 + 1
            goto L5
        Lf:
            r5.lookWrite = r2
            r0 = 0
            r5.envelope = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r5.gain = r0
            return
    }

    public final boolean isNeutral() {
            r4 = this;
            int r0 = r4.rampLeft
            r1 = 0
            if (r0 != 0) goto L37
            boolean r0 = r4.limiterOn
            if (r0 != 0) goto L37
            float r0 = r4.gain
            r2 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L37
            float[] r4 = r4.cur
            r0 = r4[r1]
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L37
            r0 = 1
            r3 = r4[r0]
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 != 0) goto L37
            r3 = 2
            r3 = r4[r3]
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 != 0) goto L37
            r3 = 3
            r3 = r4[r3]
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L37
            r2 = 5
            r4 = r4[r2]
            r2 = 0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L37
            r1 = r0
        L37:
            return r1
    }

    public final void refreshReleaseCoef() {
            r4 = this;
            float r0 = r4.sampleRate
            r1 = 1174011904(0x45fa0000, float:8000.0)
            float r0 = java.lang.Math.max(r0, r1)
            float r1 = r4.releaseMS
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.max(r1, r2)
            r3 = 981668463(0x3a83126f, float:0.001)
            float r1 = r1 * r3
            float r1 = r1 * r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = java.lang.Math.max(r1, r2)
            float r0 = r0 / r1
            double r0 = (double) r0
            double r0 = java.lang.Math.exp(r0)
            float r0 = (float) r0
            r4.releaseCoef = r0
            return
    }

    public final void set(float r6, float r7, float r8, boolean r9, float r10, float r11, boolean r12) {
            r5 = this;
            r0 = 0
            boolean r6 = r5.aim(r6, r0)
            r1 = 1
            boolean r7 = r5.aim(r7, r1)
            r6 = r6 | r7
            r7 = 0
            int r1 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto L15
            float r1 = r2 - r8
            goto L16
        L15:
            r1 = r2
        L16:
            r3 = 2
            boolean r1 = r5.aim(r1, r3)
            r6 = r6 | r1
            int r1 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r1 >= 0) goto L22
            float r8 = r8 + r2
            goto L23
        L22:
            r8 = r2
        L23:
            r1 = 3
            boolean r8 = r5.aim(r8, r1)
            r6 = r6 | r8
            r8 = 4
            boolean r1 = r5.aim(r10, r8)
            r6 = r6 | r1
            if (r9 == 0) goto L33
            r1 = r2
            goto L34
        L33:
            r1 = r7
        L34:
            r3 = 5
            boolean r1 = r5.aim(r1, r3)
            r6 = r6 | r1
            boolean r1 = r5.limiterOn
            float[] r3 = r5.inc
            float[] r4 = r5.cur
            if (r9 == r1) goto L53
            r5.limiterOn = r9
            r5.envelope = r7
            if (r9 == 0) goto L53
            r4[r8] = r10
            r3[r8] = r7
            if (r12 == 0) goto L50
            r8 = r2
            goto L51
        L50:
            r8 = r7
        L51:
            r5.ease = r8
        L53:
            float r8 = java.lang.Math.max(r11, r2)
            float r10 = r5.releaseMS
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 != 0) goto L5e
            goto L63
        L5e:
            r5.releaseMS = r8
            r5.refreshReleaseCoef()
        L63:
            float[] r8 = r5.tgt
            r10 = 6
            if (r12 == 0) goto L7d
            r6 = r0
        L69:
            if (r6 >= r10) goto L74
            r11 = r8[r6]
            r4[r6] = r11
            r3[r6] = r7
            int r6 = r6 + 1
            goto L69
        L74:
            r5.rampLeft = r0
            if (r9 != 0) goto L7a
            r5.gain = r2
        L7a:
            r5.ease = r2
            return
        L7d:
            if (r6 != 0) goto L80
            return
        L80:
            int r6 = r5.glideSamples
            float r6 = (float) r6
            float r2 = r2 / r6
        L84:
            if (r0 >= r10) goto L91
            r6 = r8[r0]
            r7 = r4[r0]
            float r6 = r6 - r7
            float r6 = r6 * r2
            r3[r0] = r6
            int r0 = r0 + 1
            goto L84
        L91:
            int r6 = r5.glideSamples
            r5.rampLeft = r6
            return
    }

    public final void setNeutral() {
            r7 = this;
            float[] r0 = r7.cur
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r0[r1] = r2
            r3 = 1
            r0[r3] = r2
            r3 = 2
            r0[r3] = r2
            r3 = 3
            r0[r3] = r2
            r3 = 4
            r4 = 1064413692(0x3f71a9fc, float:0.944)
            r0[r3] = r4
            r3 = 5
            r4 = 0
            r0[r3] = r4
            r3 = r1
        L1b:
            r5 = 6
            if (r3 >= r5) goto L2b
            float[] r5 = r7.tgt
            r6 = r0[r3]
            r5[r3] = r6
            float[] r5 = r7.inc
            r5[r3] = r4
            int r3 = r3 + 1
            goto L1b
        L2b:
            r7.rampLeft = r1
            r7.limiterOn = r1
            r7.envelope = r4
            r7.gain = r2
            r7.ease = r2
            return
    }
}
