package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SpatialUnit extends GlidingUnit {
    public float amount;
    public float crossfeed;
    public float depth;
    public float elevCoefHigh;
    public float elevCoefLow;
    public float elevHighL;
    public float elevHighR;
    public float elevLowL;
    public float elevLowR;
    public float elevation;
    public int erCap;
    public int erIndex;
    public float[] erL;
    public int erMask;
    public float[] erR;
    public int itdCap;
    public int itdIndex;
    public float[] itdL;
    public int itdMask;
    public float[] itdR;
    public int itdSize;
    public float shadowCoef;
    public float shadowL;
    public float shadowR;
    public final int[] tapSizes;
    public float width;
    public static final float[] tapsMS = {11.3f, 17.9f, 23.1f, 29.7f, 37.3f, 43.1f, 13.1f, 19.7f, 25.3f, 31.9f, 39.1f, 45.7f};
    public static final float[] tapGains = {0.5f, 0.38f, 0.29f, 0.22f, 0.16f, 0.11f};

    public SpatialUnit() {
        super(8);
        this.amount = 60.0f;
        this.width = 1.25f;
        this.crossfeed = 45.0f;
        this.depth = 40.0f;
        this.elevation = 35.0f;
        this.erL = new float[0];
        this.erR = new float[0];
        this.itdL = new float[0];
        this.itdR = new float[0];
        this.itdSize = 13;
        this.tapSizes = new int[12];
        this.shadowCoef = 0.11f;
        this.elevCoefLow = 0.48f;
        this.elevCoefHigh = 0.69f;
    }

    public static float clamp(float f, float f2) {
        if (f >= 0.0f) {
            return f <= f2 ? f : f2;
        }
        return 0.0f;
    }

    public static float onePole(float f, float f2) {
        return Math.min(0.999f, Math.max(1.0E-4f, 1 - ((float) Math.exp((f * (-6.2831855f)) / Math.max(f2, 8000.0f)))));
    }

    public static float settle$3(float f) {
        if ((f <= 1.0E-20f && f >= -1.0E-20f) || Float.isInfinite(f) || Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public final void clear() {
        this.erIndex = 0;
        this.itdIndex = 0;
        ArraysKt.fill$default(this.erL);
        ArraysKt.fill$default(this.erR);
        ArraysKt.fill$default(this.itdL);
        ArraysKt.fill$default(this.itdR);
        this.shadowL = 0.0f;
        this.shadowR = 0.0f;
        this.elevLowL = 0.0f;
        this.elevLowR = 0.0f;
        this.elevHighL = 0.0f;
        this.elevHighR = 0.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final float getDryLevel() {
        return -1.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void recompute() {
        float clamp = clamp(this.width, 2.0f);
        float[] fArr = this.tgt;
        fArr[0] = clamp;
        float f = 100;
        float clamp2 = clamp(this.crossfeed / f, 1.0f) * 0.65f;
        float clamp3 = clamp(this.depth / f, 1.0f) * 0.55f;
        fArr[1] = clamp2;
        fArr[2] = clamp3;
        float clamp4 = clamp(this.elevation / f, 1.0f);
        fArr[3] = 0.7f * clamp4;
        fArr[4] = clamp4 * 0.6f;
        float f2 = 1;
        fArr[5] = f2 / ((clamp3 * 0.9f) + ((clamp2 * 0.8f) + f2));
        float clamp5 = clamp(this.amount / f, 1.0f);
        fArr[6] = clamp5;
        fArr[7] = f2 - clamp5;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void render(int i, int i2, float[] fArr, float[] fArr2) {
        float[] l = fArr;
        float[] r = fArr2;
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        float[] fArr3 = this.erL;
        float[] fArr4 = this.erR;
        int i3 = this.erMask;
        float[] fArr5 = this.itdL;
        float[] fArr6 = this.itdR;
        int i4 = this.itdMask;
        int i5 = this.itdSize;
        float[] fArr7 = tapGains;
        float f = this.shadowCoef;
        float f2 = this.elevCoefLow;
        float f3 = this.elevCoefHigh;
        boolean z = this.glideLeft > 0;
        float[] fArr8 = this.cur;
        float f4 = fArr8[0];
        float f5 = fArr8[1];
        float f6 = fArr8[2];
        float f7 = fArr8[3];
        float f8 = fArr8[4];
        float f9 = fArr8[5];
        float f10 = fArr8[6];
        float f11 = fArr8[7];
        float[] fArr9 = this.inc;
        float f12 = fArr9[0];
        float f13 = fArr9[1];
        float f14 = fArr9[2];
        float f15 = fArr9[3];
        float f16 = fArr9[4];
        float f17 = fArr9[5];
        float f18 = fArr9[6];
        float f19 = fArr9[7];
        int i6 = this.erIndex;
        int i7 = this.itdIndex;
        float f20 = this.shadowL;
        float f21 = this.shadowR;
        int i8 = i + i2;
        float f22 = f20;
        float f23 = f21;
        float f24 = this.elevLowL;
        float f25 = this.elevLowR;
        float f26 = this.elevHighL;
        float f27 = this.elevHighR;
        int i9 = i;
        int i10 = i7;
        float f28 = f11;
        float f29 = f9;
        float f30 = f7;
        float f31 = f5;
        float f32 = f;
        int i11 = i6;
        float f33 = f10;
        float f34 = f8;
        float f35 = f6;
        float f36 = f4;
        while (i9 < i8) {
            float f37 = l[i9];
            float f38 = r[i9];
            if (z) {
                f36 += f12;
                f31 += f13;
                f35 += f14;
                f30 += f15;
                f34 += f16;
                f29 += f17;
                f33 += f18;
                f28 += f19;
            }
            int i12 = i8;
            float f39 = f19;
            float f40 = f35;
            float f41 = f29;
            float f42 = (f37 + f38) * 0.5f;
            float f43 = (f37 - f38) * 0.5f * f36;
            float f44 = f42 + f43;
            float f45 = f42 - f43;
            fArr3[i11] = f44;
            fArr4[i11] = f45;
            boolean z2 = z;
            float f46 = 0.0f;
            float f47 = 0.0f;
            int i13 = i9;
            for (int i14 = 0; i14 < 6; i14++) {
                int[] iArr = this.tapSizes;
                int i15 = (i11 - iArr[i14]) & i3;
                int i16 = (i11 - iArr[i14 + 6]) & i3;
                float f48 = fArr7[i14];
                f47 = (fArr4[i15] * f48) + f47;
                f46 += fArr3[i16] * f48;
            }
            i11 = (i11 + 1) & i3;
            fArr5[i10] = f44;
            fArr6[i10] = f45;
            int i17 = (i10 - i5) & i4;
            float f49 = fArr5[i17];
            i10 = (i10 + 1) & i4;
            float[] fArr10 = fArr3;
            float f50 = f32;
            float[] fArr11 = fArr4;
            float f51 = f22;
            f22 = Scale$$ExternalSyntheticOutline0.m(fArr6[i17], f51, f50, f51);
            float f52 = f23;
            f23 = Scale$$ExternalSyntheticOutline0.m(f49, f52, f50, f52);
            float m$1 = Scale$$ExternalSyntheticOutline0.m$1(f47, f40, (f22 * f31) + f44, f41);
            float m$12 = Scale$$ExternalSyntheticOutline0.m$1(f46, f40, (f23 * f31) + f45, f41);
            float f53 = f24;
            f24 = Scale$$ExternalSyntheticOutline0.m(m$1, f53, f2, f53);
            float f54 = f3;
            float f55 = f26;
            f26 = Scale$$ExternalSyntheticOutline0.m(m$1, f55, f54, f55);
            float f56 = (((m$1 - f26) * f34) - ((f24 - f26) * f30)) + m$1;
            float f57 = f25;
            f25 = Scale$$ExternalSyntheticOutline0.m(m$12, f57, f2, f57);
            float f58 = f27;
            f27 = Scale$$ExternalSyntheticOutline0.m(m$12, f58, f54, f58);
            fArr[i13] = (f56 * f33) + (f37 * f28);
            fArr2[i13] = (((((m$12 - f27) * f34) - ((f25 - f27) * f30)) + m$12) * f33) + (f38 * f28);
            i9 = i13 + 1;
            l = fArr;
            r = fArr2;
            f3 = f54;
            f35 = f40;
            f29 = f41;
            fArr4 = fArr11;
            f19 = f39;
            z = z2;
            i8 = i12;
            f32 = f50;
            fArr3 = fArr10;
        }
        float f59 = f22;
        float f60 = f23;
        float f61 = f25;
        if (z) {
            fArr8[0] = f36;
            fArr8[1] = f31;
            fArr8[2] = f35;
            fArr8[3] = f30;
            fArr8[4] = f34;
            fArr8[5] = f29;
            fArr8[6] = f33;
            fArr8[7] = f28;
        }
        this.erIndex = i11;
        this.itdIndex = i10;
        this.shadowL = settle$3(f59);
        this.shadowR = settle$3(f60);
        this.elevLowL = settle$3(f24);
        this.elevLowR = settle$3(f61);
        this.elevHighL = settle$3(f26);
        this.elevHighR = settle$3(f27);
    }
}
