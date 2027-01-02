package com.sonora.player.audio.dsp;

import coil.util.Lifecycles;
import kotlin.collections.ArraysKt;

/* loaded from: classes.dex */
public final class Decorrelator {
    public float[] a;
    public float[] b;
    public final float firstMS;
    public int lenA;
    public int lenB;
    public int maskA;
    public int maskB;
    public final float secondMS;
    public int w;

    public /* synthetic */ Decorrelator() {
        this(4.7f, 7.9f);
    }

    public final void clear() {
        ArraysKt.fill$default(this.a);
        ArraysKt.fill$default(this.b);
        this.w = 0;
    }

    public final void configure(int i) {
        float f = i;
        this.lenA = Math.max(1, (int) (this.firstMS * 0.001f * f)) | 1;
        this.lenB = Math.max(1, (int) (this.secondMS * 0.001f * f)) | 1;
        int ringSize = Lifecycles.ringSize(this.lenA + 2);
        int ringSize2 = Lifecycles.ringSize(this.lenB + 2);
        if (ringSize != this.a.length) {
            this.a = new float[ringSize];
            this.maskA = ringSize - 1;
        }
        if (ringSize2 != this.b.length) {
            this.b = new float[ringSize2];
            this.maskB = ringSize2 - 1;
        }
        clear();
    }

    public final float next(float f) {
        int i = this.w;
        int i2 = this.maskA;
        int i3 = i & i2;
        float[] fArr = this.a;
        float f2 = fArr[i2 & (i - this.lenA)];
        float f3 = (f2 * 0.55f) + f;
        fArr[i3] = f3;
        int i4 = this.maskB;
        int i5 = i & i4;
        float[] fArr2 = this.b;
        float f4 = fArr2[i4 & (i - this.lenB)];
        float f5 = (f4 * 0.55f) + (f2 - (f3 * 0.55f));
        fArr2[i5] = f5;
        this.w = i + 1;
        return f4 - (f5 * 0.55f);
    }

    public Decorrelator(float f, float f2) {
        this.firstMS = f;
        this.secondMS = f2;
        this.a = new float[16];
        this.b = new float[16];
        this.maskA = 15;
        this.maskB = 15;
        this.lenA = 1;
        this.lenB = 1;
    }
}
