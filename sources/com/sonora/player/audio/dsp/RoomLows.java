package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class RoomLows {
    public float ab1;
    public float follow;
    public float la1;
    public float la2;
    public float lb0;
    public float lb1;
    public float outL;
    public float outR;
    public float p1L;
    public float p1R;
    public float p2L;
    public float p2R;
    public float powM;
    public float powS;
    public float q1L;
    public float q1R;
    public float q2L;
    public float q2R;
    public boolean running;
    public float u1L;
    public float u1R;
    public float u2L;
    public float u2R;
    public float ab0 = 1.0f;
    public final Decorrelator decor = new Decorrelator(17.3f, 29.9f);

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
        this.running = false;
        this.powM = 0.0f;
        this.powS = 0.0f;
        this.decor.clear();
    }

    public final void configure(int i) {
        double coerceIn = Collections.coerceIn(i, 8000.0d, 192000.0d);
        double min = (Math.min(160.0d, 0.45d * coerceIn) * 6.283185307179586d) / coerceIn;
        double cos = Math.cos(min);
        double sin = Math.sin(min) / 1.41421356d;
        double d = 1;
        double d2 = d + sin;
        double d3 = d - cos;
        this.lb0 = (float) ((d3 / 2) / d2);
        this.lb1 = (float) (d3 / d2);
        float f = (float) (((-2) * cos) / d2);
        this.la1 = f;
        float f2 = (float) ((d - sin) / d2);
        this.la2 = f2;
        this.ab0 = f2;
        this.ab1 = f;
        this.follow = 1 - ((float) Math.exp((-1) / (((float) coerceIn) * 0.5f)));
        this.decor.configure(i);
        clear();
    }

    public final void next(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (f4 == 0.0f) {
            if (this.running) {
                clear();
            }
            this.outL = f * f3;
            this.outR = f2 * f3;
            return;
        }
        this.running = true;
        float f8 = this.lb0;
        float f9 = this.lb1;
        float f10 = this.la1;
        float f11 = this.la2;
        float f12 = this.ab0;
        float f13 = this.ab1;
        float f14 = f8 * f;
        float f15 = this.p1L + f14;
        this.p1L = ((f9 * f) - (f10 * f15)) + this.p2L;
        this.p2L = f14 - (f11 * f15);
        float f16 = f8 * f15;
        float f17 = this.q1L + f16;
        this.q1L = ((f15 * f9) - (f10 * f17)) + this.q2L;
        this.q2L = f16 - (f11 * f17);
        float f18 = (f12 * f) + this.u1L;
        this.u1L = ((f13 * f) - (f10 * f18)) + this.u2L;
        this.u2L = f - (f11 * f18);
        float f19 = f8 * f2;
        float f20 = this.p1R + f19;
        this.p1R = ((f9 * f2) - (f10 * f20)) + this.p2R;
        this.p2R = f19 - (f11 * f20);
        float f21 = f8 * f20;
        float f22 = this.q1R + f21;
        this.q1R = ((f9 * f20) - (f10 * f22)) + this.q2R;
        this.q2R = f21 - (f11 * f22);
        float f23 = (f12 * f2) + this.u1R;
        this.u1R = ((f13 * f2) - (f10 * f23)) + this.u2R;
        this.u2R = f2 - (f11 * f23);
        float f24 = (((1.0f - f3) * f6) + f3) * f5;
        float f25 = (f17 + f22) * 0.5f * f24;
        float f26 = (f17 - f22) * 0.5f * f24;
        if (f7 != 0.0f) {
            float f27 = this.follow;
            float f28 = this.powM;
            this.powM = (((f25 * f25) - f28) * f27) + f28;
            float f29 = this.powS;
            this.powS = (((f26 * f26) - f29) * f27) + f29;
            float next = this.decor.next(f25);
            float f30 = this.powM;
            if (f30 > 1.0E-12f) {
                float f31 = this.powS / f30;
                float m = Scale$$ExternalSyntheticOutline0.m(0.7391305f, f31, f7, f31);
                if (m < f31) {
                    f26 *= (float) Math.sqrt(m / f31);
                } else {
                    float f32 = m - f31;
                    f26 += next * (f32 < 1.0f ? (float) Math.sqrt(f32) : 1.0f);
                }
            }
        }
        float f33 = f * f3;
        float f34 = f2 * f3;
        this.outL = ((((((f18 - f17) * f3) + f25) + f26) - f33) * f4) + f33;
        this.outR = ((((((f23 - f22) * f3) + f25) - f26) - f34) * f4) + f34;
    }

    public final void tidy() {
        this.p1L = settle(this.p1L);
        this.p2L = settle(this.p2L);
        this.q1L = settle(this.q1L);
        this.q2L = settle(this.q2L);
        this.u1L = settle(this.u1L);
        this.u2L = settle(this.u2L);
        this.p1R = settle(this.p1R);
        this.p2R = settle(this.p2R);
        this.q1R = settle(this.q1R);
        this.q2R = settle(this.q2R);
        this.u1R = settle(this.u1R);
        this.u2R = settle(this.u2R);
        this.powM = settle(this.powM);
        this.powS = settle(this.powS);
    }
}
