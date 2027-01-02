package com.sonora.player.audio.dsp;

import kotlin.collections.ArraysKt;

/* loaded from: classes.dex */
public final class SonoraDspUnit {
    public float envelope;
    public boolean limiterOn;
    public int lookMask;
    public int lookWrite;
    public int rampLeft;
    public final float[] cur = new float[6];
    public final float[] tgt = new float[6];
    public final float[] inc = new float[6];
    public int glideSamples = 1440;
    public float sampleRate = 48000.0f;
    public float releaseMS = 120.0f;
    public float releaseCoef = 0.9995f;
    public float attackCoef = 0.35f;
    public float offStep = 4.1666668E-4f;
    public float ease = 1.0f;
    public float easeStep = 0.997f;
    public float gain = 1.0f;
    public float[][] look = new float[0][];
    public int lookSize = 64;

    public SonoraDspUnit() {
        setNeutral();
    }

    public final boolean aim(float f, int i) {
        float[] fArr = this.tgt;
        if (fArr[i] == f) {
            return false;
        }
        fArr[i] = f;
        return true;
    }

    public final void clear() {
        for (float[] fArr : this.look) {
            ArraysKt.fill$default(fArr);
        }
        this.lookWrite = 0;
        this.envelope = 0.0f;
        this.gain = 1.0f;
    }

    public final boolean isNeutral() {
        if (this.rampLeft != 0 || this.limiterOn || this.gain != 1.0f) {
            return false;
        }
        float[] fArr = this.cur;
        return fArr[0] == 1.0f && fArr[1] == 1.0f && fArr[2] == 1.0f && fArr[3] == 1.0f && fArr[5] == 0.0f;
    }

    public final void refreshReleaseCoef() {
        this.releaseCoef = (float) Math.exp((-1.0f) / Math.max((Math.max(this.releaseMS, 1.0f) * 0.001f) * Math.max(this.sampleRate, 8000.0f), 1.0f));
    }

    public final void set(float f, float f2, float f3, boolean z, float f4, float f5, boolean z2) {
        boolean aim = aim(f, 0) | aim(f2, 1) | aim(f3 > 0.0f ? 1.0f - f3 : 1.0f, 2) | aim(f3 < 0.0f ? f3 + 1.0f : 1.0f, 3) | aim(f4, 4) | aim(z ? 1.0f : 0.0f, 5);
        boolean z3 = this.limiterOn;
        float[] fArr = this.inc;
        float[] fArr2 = this.cur;
        if (z != z3) {
            this.limiterOn = z;
            this.envelope = 0.0f;
            if (z) {
                fArr2[4] = f4;
                fArr[4] = 0.0f;
                this.ease = z2 ? 1.0f : 0.0f;
            }
        }
        float max = Math.max(f5, 1.0f);
        if (max != this.releaseMS) {
            this.releaseMS = max;
            refreshReleaseCoef();
        }
        float[] fArr3 = this.tgt;
        if (!z2) {
            if (aim) {
                float f6 = 1.0f / this.glideSamples;
                for (int i = 0; i < 6; i++) {
                    fArr[i] = (fArr3[i] - fArr2[i]) * f6;
                }
                this.rampLeft = this.glideSamples;
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < 6; i2++) {
            fArr2[i2] = fArr3[i2];
            fArr[i2] = 0.0f;
        }
        this.rampLeft = 0;
        if (!z) {
            this.gain = 1.0f;
        }
        this.ease = 1.0f;
    }

    public final void setNeutral() {
        float[] fArr = this.cur;
        fArr[0] = 1.0f;
        fArr[1] = 1.0f;
        fArr[2] = 1.0f;
        fArr[3] = 1.0f;
        fArr[4] = 0.944f;
        fArr[5] = 0.0f;
        for (int i = 0; i < 6; i++) {
            this.tgt[i] = fArr[i];
            this.inc[i] = 0.0f;
        }
        this.rampLeft = 0;
        this.limiterOn = false;
        this.envelope = 0.0f;
        this.gain = 1.0f;
        this.ease = 1.0f;
    }
}
