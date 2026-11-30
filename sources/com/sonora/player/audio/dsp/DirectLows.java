package com.sonora.player.audio.dsp;

import coil.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DirectLows {
    public float aa1;
    public float aa2;
    public float ab1;
    public float ab2;
    public float fast;
    public float fastAtk;
    public float la1;
    public float la2;
    public float lb0;
    public float lb1;
    public float lb2;
    public float p1L;
    public float p1R;
    public float p2L;
    public float p2R;
    public float q1L;
    public float q1R;
    public float q2L;
    public float q2R;
    public float rel;
    public float slow;
    public float slowAtk;
    public float smooth;
    public float u1L;
    public float u1R;
    public float u2L;
    public float u2R;
    public final float[] outL = new float[1024];
    public final float[] outR = new float[1024];
    public float ab0 = 1.0f;
    public float held = 1.0f;

    public static float settle(float f) {
        if ((f <= 1.0E-20f && f >= -1.0E-20f) || Float.isInfinite(f) || Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public final void clear() {
        this.p1L = 0.0f;
        this.p2L = 0.0f;
        this.q1L = 0.0f;
        this.q2L = 0.0f;
        this.u1L = 0.0f;
        this.u2L = 0.0f;
        this.p1R = 0.0f;
        this.p2R = 0.0f;
        this.q1R = 0.0f;
        this.q2R = 0.0f;
        this.u1R = 0.0f;
        this.u2R = 0.0f;
        this.fast = 0.0f;
        this.slow = 0.0f;
        this.held = 1.0f;
    }

    public final void configure(int i) {
        double coerceIn = Collections.coerceIn(i, 8000.0d, 192000.0d);
        double min = (Math.min(150.0d, 0.45d * coerceIn) * 6.283185307179586d) / coerceIn;
        double cos = Math.cos(min);
        double sin = Math.sin(min) / 1.41421356d;
        double d = 1;
        double d2 = d + sin;
        double d3 = d - cos;
        float f = (float) ((d3 / 2) / d2);
        this.lb0 = f;
        this.lb1 = (float) (d3 / d2);
        this.lb2 = f;
        float f2 = (float) (((-2) * cos) / d2);
        this.la1 = f2;
        float f3 = (float) ((d - sin) / d2);
        this.la2 = f3;
        this.ab0 = f3;
        this.ab1 = f2;
        this.ab2 = 1.0f;
        this.aa1 = f2;
        this.aa2 = f3;
        float f4 = 1;
        float f5 = -1;
        double d4 = f5 / (5.0E-4f * ((float) coerceIn));
        this.fastAtk = f4 - ((float) Math.exp(d4));
        this.slowAtk = f4 - ((float) Math.exp(f5 / (0.035f * r0)));
        this.rel = f4 - ((float) Math.exp(f5 / (r0 * 0.15f)));
        this.smooth = f4 - ((float) Math.exp(d4));
        clear();
    }

    public final void run(float[] fArr, float[] fArr2, int i, int i2, float[] fArr3, float[] fArr4, int i3, boolean z) {
        float[] l = fArr;
        float[] r = fArr2;
        int i4 = i;
        int i5 = i2;
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        float f = fArr3[i3];
        float[] fArr5 = this.outR;
        float[] fArr6 = this.outL;
        if (!z && f == 0.0f) {
            System.arraycopy(l, i4, fArr6, 0, i5);
            System.arraycopy(r, i4, fArr5, 0, i5);
            if (this.fast == 0.0f && this.p1L == 0.0f && this.p1R == 0.0f) {
                return;
            }
            clear();
            return;
        }
        int i6 = i3 + 1;
        float f2 = fArr3[i6];
        int i7 = i3 + 2;
        float f3 = fArr3[i7];
        float f4 = fArr4[i3];
        float f5 = fArr4[i6];
        float f6 = fArr4[i7];
        float f7 = this.lb0;
        float f8 = this.lb1;
        float f9 = f;
        float f10 = this.lb2;
        float f11 = f2;
        float f12 = this.la1;
        float f13 = f3;
        float f14 = this.la2;
        float f15 = this.ab0;
        float f16 = this.ab1;
        float f17 = this.ab2;
        float f18 = this.aa1;
        float f19 = this.aa2;
        float f20 = this.p1L;
        float f21 = this.p2L;
        float f22 = this.q1L;
        float f23 = this.q2L;
        float f24 = this.u1L;
        float f25 = this.u2L;
        float f26 = this.p1R;
        float f27 = this.p2R;
        float f28 = this.q1R;
        float f29 = this.q2R;
        float f30 = this.u1R;
        float f31 = this.u2R;
        float f32 = this.fast;
        float f33 = this.slow;
        float f34 = this.held;
        float f35 = this.fastAtk;
        float f36 = this.slowAtk;
        float f37 = this.rel;
        float f38 = this.smooth;
        int i8 = 0;
        while (i8 < i5) {
            if (z) {
                f9 += f4;
                f11 += f5;
                f13 += f6;
            }
            int i9 = i4 + i8;
            float f39 = l[i9];
            float f40 = r[i9];
            float f41 = (f7 * f39) + f20;
            f20 = ((f8 * f39) - (f12 * f41)) + f21;
            f21 = (f10 * f39) - (f14 * f41);
            float f42 = (f7 * f41) + f22;
            f22 = ((f8 * f41) - (f12 * f42)) + f23;
            f23 = (f41 * f10) - (f14 * f42);
            float f43 = (f7 * f40) + f26;
            f26 = ((f8 * f40) - (f12 * f43)) + f27;
            f27 = (f10 * f40) - (f14 * f43);
            float f44 = (f7 * f43) + f28;
            f28 = ((f8 * f43) - (f12 * f44)) + f29;
            f29 = (f43 * f10) - (f14 * f44);
            float f45 = (f15 * f39) + f24;
            f24 = ((f16 * f39) - (f18 * f45)) + f25;
            f25 = (f17 * f39) - (f19 * f45);
            float f46 = (f15 * f40) + f30;
            f30 = ((f16 * f40) - (f18 * f46)) + f31;
            f31 = (f17 * f40) - (f19 * f46);
            float f47 = f42 < 0.0f ? -f42 : f42;
            float f48 = f44 < 0.0f ? -f44 : f44;
            if (f47 <= f48) {
                f47 = f48;
            }
            f32 = ((f47 - f32) * (f47 > f32 ? f35 : f37)) + f32;
            f33 = ((f47 - f33) * (f47 > f33 ? f36 : f37)) + f33;
            float f49 = f33 / (f32 + 1.0E-9f);
            if (f49 > 1.0f) {
                f49 = 1.0f;
            }
            f34 = (((1.0f - ((1.0f - f49) * f13)) - f34) * f38) + f34;
            float f50 = (f11 * f34) - 1.0f;
            fArr6[i8] = ((((f42 * f50) + f45) - f39) * f9) + f39;
            fArr5[i8] = ((((f50 * f44) + f46) - f40) * f9) + f40;
            i8++;
            l = fArr;
            r = fArr2;
            i4 = i;
            i5 = i2;
        }
        if (z) {
            fArr3[i3] = f9;
            fArr3[i6] = f11;
            fArr3[i7] = f13;
        }
        this.p1L = settle(f20);
        this.p2L = settle(f21);
        this.q1L = settle(f22);
        this.q2L = settle(f23);
        this.u1L = settle(f24);
        this.u2L = settle(f25);
        this.p1R = settle(f26);
        this.p2R = settle(f27);
        this.q1R = settle(f28);
        this.q2R = settle(f29);
        this.u1R = settle(f30);
        this.u2R = settle(f31);
        this.fast = settle(f32);
        this.slow = settle(f33);
        this.held = (Float.isInfinite(f34) || Float.isNaN(f34)) ? 1.0f : f34;
    }
}
