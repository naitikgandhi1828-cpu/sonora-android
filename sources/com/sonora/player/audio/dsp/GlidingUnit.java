package com.sonora.player.audio.dsp;

import coil.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class GlidingUnit {
    public final float[] cur;
    public boolean dirty;
    public int glideLeft;
    public final float[] inc;
    public final float[] tgt;
    public float sampleRate = 48000.0f;
    public int glideSamples = 1440;

    public GlidingUnit(int i) {
        this.cur = new float[i];
        this.tgt = new float[i];
        this.inc = new float[i];
    }

    public final void beginGlide() {
        recompute();
        float f = 1.0f / this.glideSamples;
        float[] fArr = this.cur;
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            this.inc[i] = (this.tgt[i] - fArr[i]) * f;
        }
        glideBegins(f);
        this.glideLeft = this.glideSamples;
    }

    public abstract float getDryLevel();

    public void glideBegins(float f) {
    }

    public void glideEnds() {
    }

    public final void process(float[] l, float[] r, int i) {
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            int i4 = this.glideLeft;
            if (i4 > 0 && i4 < i3) {
                i3 = i4;
            }
            int runLength = runLength(i3);
            render(i2, runLength, l, r);
            ran(runLength);
            i2 += runLength;
            int i5 = this.glideLeft;
            if (i5 > 0) {
                int i6 = i5 - runLength;
                this.glideLeft = i6;
                if (i6 == 0) {
                    float[] fArr = this.cur;
                    int length = fArr.length;
                    for (int i7 = 0; i7 < length; i7++) {
                        fArr[i7] = this.tgt[i7];
                        this.inc[i7] = 0.0f;
                    }
                    glideEnds();
                    if (this.dirty) {
                        this.dirty = false;
                        beginGlide();
                    }
                }
            }
        }
    }

    public void ran(int i) {
    }

    public abstract void recompute();

    public abstract void render(int i, int i2, float[] fArr, float[] fArr2);

    public int runLength(int i) {
        return i;
    }

    public final void setRate(int i) {
        float coerceIn = Collections.coerceIn(i, 8000.0f, 192000.0f);
        this.sampleRate = coerceIn;
        this.glideSamples = Math.max(1, (int) (coerceIn * 0.03f));
    }

    public final void settingsChanged(boolean z) {
        if (!z) {
            if (this.glideLeft > 0) {
                this.dirty = true;
                return;
            } else {
                beginGlide();
                return;
            }
        }
        this.dirty = false;
        this.glideLeft = 0;
        recompute();
        float[] fArr = this.cur;
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr[i] = this.tgt[i];
            this.inc[i] = 0.0f;
        }
        glideEnds();
    }
}
