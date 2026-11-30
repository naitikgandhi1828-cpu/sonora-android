package com.sonora.player.audio.dsp;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ClaritySend {
    public float h1L;
    public float h1R;
    public float h2L;
    public float h2R;
    public final float[] outL = new float[1024];
    public final float[] outR = new float[1024];
    public float p1L;
    public float p1R;
    public float p2L;
    public float p2R;

    public static float settle(float f) {
        if ((f <= 1.0E-20f && f >= -1.0E-20f) || Float.isInfinite(f) || Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public final void clear() {
        this.h1L = 0.0f;
        this.h2L = 0.0f;
        this.h1R = 0.0f;
        this.h2R = 0.0f;
        this.p1L = 0.0f;
        this.p2L = 0.0f;
        this.p1R = 0.0f;
        this.p2R = 0.0f;
    }

    public final void run(float[] fArr, float[] r, int i, int i2, float[] fArr2, float[] fArr3, int i3, boolean z) {
        float[] l = fArr;
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        float f = fArr2[i3];
        int i4 = i3 + 1;
        float f2 = fArr2[i4];
        int i5 = i3 + 2;
        float f3 = fArr2[i5];
        int i6 = i3 + 3;
        float f4 = fArr2[i6];
        int i7 = i3 + 4;
        float f5 = fArr2[i7];
        int i8 = i3 + 5;
        float f6 = fArr2[i8];
        int i9 = i3 + 6;
        float f7 = fArr2[i9];
        int i10 = i3 + 7;
        float f8 = fArr2[i10];
        int i11 = i3 + 8;
        float f9 = fArr2[i11];
        int i12 = i3 + 9;
        float f10 = fArr2[i12];
        int i13 = i3 + 10;
        float f11 = fArr2[i13];
        float f12 = fArr3[i3];
        float f13 = fArr3[i4];
        float f14 = fArr3[i5];
        float f15 = fArr3[i6];
        float f16 = fArr3[i7];
        float f17 = fArr3[i8];
        float f18 = fArr3[i9];
        float f19 = fArr3[i10];
        float f20 = fArr3[i11];
        float f21 = fArr3[i12];
        float f22 = fArr3[i13];
        float f23 = this.h1L;
        float f24 = this.h2L;
        float f25 = this.h1R;
        float f26 = this.h2R;
        float f27 = this.p1L;
        float f28 = this.p2L;
        float f29 = this.p1R;
        int i14 = 0;
        float f30 = f11;
        float f31 = f9;
        float f32 = f7;
        float f33 = f5;
        float f34 = f3;
        float f35 = f23;
        float f36 = this.p2R;
        float f37 = f;
        float f38 = f10;
        float f39 = f8;
        float f40 = f6;
        float f41 = f4;
        float f42 = f2;
        while (i14 < i2) {
            if (z) {
                f37 += f12;
                f42 += f13;
                f34 += f14;
                f41 += f15;
                f33 += f16;
                f40 += f17;
                f32 += f18;
                f39 += f19;
                f31 += f20;
                f38 += f21;
                f30 += f22;
            }
            int i15 = i + i14;
            float f43 = l[i15];
            float f44 = r[i15];
            float f45 = (f43 + f44) * 0.5f * f37;
            float f46 = f43 - f45;
            float f47 = f44 - f45;
            float f48 = (f42 * f46) + f35;
            f35 = ((f34 * f46) - (f33 * f48)) + f24;
            f24 = (f46 * f41) - (f40 * f48);
            float f49 = (f32 * f48) + f27;
            f27 = ((f39 * f48) - (f38 * f49)) + f28;
            f28 = (f48 * f31) - (f30 * f49);
            this.outL[i14] = f49;
            float f50 = (f42 * f47) + f25;
            f25 = ((f34 * f47) - (f33 * f50)) + f26;
            f26 = (f47 * f41) - (f40 * f50);
            float f51 = (f32 * f50) + f29;
            f29 = ((f39 * f50) - (f38 * f51)) + f36;
            f36 = (f50 * f31) - (f30 * f51);
            this.outR[i14] = f51;
            i14++;
            l = fArr;
        }
        if (z) {
            fArr2[i3] = f37;
            fArr2[i4] = f42;
            fArr2[i5] = f34;
            fArr2[i6] = f41;
            fArr2[i7] = f33;
            fArr2[i8] = f40;
            fArr2[i9] = f32;
            fArr2[i10] = f39;
            fArr2[i11] = f31;
            fArr2[i12] = f38;
            fArr2[i13] = f30;
        }
        this.h1L = settle(f35);
        this.h2L = settle(f24);
        this.h1R = settle(f25);
        this.h2R = settle(f26);
        this.p1L = settle(f27);
        this.p2L = settle(f28);
        this.p1R = settle(f29);
        this.p2R = settle(f36);
    }
}
