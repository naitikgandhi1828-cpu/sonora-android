package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Contexts;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class ReverbUnit extends GlidingUnit {
    public final float[] a0;
    public final float[] a0I;
    public final float[] a0T;
    public float antiDenormal;
    public final float[] b1;
    public final float[] b1I;
    public final float[] b1T;
    public float bassDistance;
    public float clarity;
    public final float[] damp;
    public float dampSetting;
    public final Decorrelator decor;
    public float[] diff;
    public int diffCap;
    public final int[] diffLenA;
    public final int[] diffLenB;
    public int diffMask;
    public final DirectLows directLows;
    public float fade;
    public int lineCap;
    public final int[] lineLenA;
    public final int[] lineLenB;
    public int lineMask;
    public float[] lines;
    public float[] loopAp;
    public int loopApCap;
    public final int[] loopApLenA;
    public final int[] loopApLenB;
    public int loopApMask;
    public float mix;
    public boolean moving;
    public int preA;
    public int preB;
    public int preCap;
    public float preDelay;
    public float[] preL;
    public int preMask;
    public float[] preR;
    public final RoomLows roomLows;
    public float scAttack;
    public float scEnv;
    public float scHP;
    public float scHPCoef;
    public float scLP;
    public float scLPCoef;
    public float scRelease;
    public final ClaritySend send;
    public float size;
    public int write;
    public static final float[] loopAllpassRatio = {0.37f, 0.29f, 0.33f, 0.23f};
    public static final float[] diffuserMS = {7.3f, 4.9f, 1.7f, 8.1f, 5.5f, 2.1f};
    public static final float[] lineRatio = {1.0f, 1.31f, 1.62f, 1.97f};

    public ReverbUnit() {
        super(24);
        this.mix = 0.45f;
        this.size = 0.24f;
        this.fade = 0.5f;
        this.dampSetting = 0.41f;
        this.preDelay = 0.12f;
        this.clarity = 0.6f;
        this.bassDistance = 0.6f;
        this.lines = new float[0];
        this.lineLenA = new int[4];
        this.lineLenB = new int[4];
        this.damp = new float[4];
        this.a0 = new float[4];
        this.b1 = new float[4];
        this.a0T = new float[4];
        this.b1T = new float[4];
        this.a0I = new float[4];
        this.b1I = new float[4];
        this.loopAp = new float[0];
        this.loopApLenA = new int[4];
        this.loopApLenB = new int[4];
        this.diff = new float[0];
        this.diffLenA = new int[6];
        this.diffLenB = new int[6];
        this.preL = new float[0];
        this.preR = new float[0];
        this.preA = 1;
        this.preB = 1;
        this.antiDenormal = 1.0E-18f;
        this.send = new ClaritySend();
        this.decor = new Decorrelator();
        this.directLows = new DirectLows();
        this.roomLows = new RoomLows();
        this.scLPCoef = 1.0f;
        this.scAttack = 0.01f;
        this.scRelease = 1.0E-4f;
    }

    public static float settle$2(float f) {
        if ((f <= 1.0E-20f && f >= -1.0E-20f) || Float.isInfinite(f) || Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public static float unit$1(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }

    public final void clear() {
        ArraysKt.fill$default(this.lines);
        ArraysKt.fill$default(this.loopAp);
        ArraysKt.fill$default(this.diff);
        ArraysKt.fill$default(this.preL);
        ArraysKt.fill$default(this.preR);
        ArraysKt.fill$default(this.damp);
        this.send.clear();
        this.decor.clear();
        this.directLows.clear();
        this.roomLows.clear();
        this.scHP = 0.0f;
        this.scLP = 0.0f;
        this.scEnv = 0.0f;
        this.antiDenormal = 1.0E-18f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final float getDryLevel() {
        float[] fArr = this.cur;
        return fArr[1] * fArr[3];
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void glideBegins(float f) {
        boolean z = this.preA != this.preB;
        for (int i = 0; i < 4; i++) {
            this.a0I[i] = (this.a0T[i] - this.a0[i]) * f;
            this.b1I[i] = (this.b1T[i] - this.b1[i]) * f;
            if (this.lineLenA[i] != this.lineLenB[i] || this.loopApLenA[i] != this.loopApLenB[i]) {
                z = true;
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            if (this.diffLenA[i2] != this.diffLenB[i2]) {
                z = true;
            }
        }
        this.moving = z;
        this.cur[0] = 0.0f;
        if (!z) {
            f = 0.0f;
        }
        this.inc[0] = f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void glideEnds() {
        for (int i = 0; i < 4; i++) {
            this.a0[i] = this.a0T[i];
            this.b1[i] = this.b1T[i];
            this.a0I[i] = 0.0f;
            this.b1I[i] = 0.0f;
            this.lineLenA[i] = this.lineLenB[i];
            this.loopApLenA[i] = this.loopApLenB[i];
        }
        for (int i2 = 0; i2 < 6; i2++) {
            this.diffLenA[i2] = this.diffLenB[i2];
        }
        this.preA = this.preB;
        this.moving = false;
        this.cur[0] = 0.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void recompute() {
        int[] iArr;
        float max = Math.max(this.sampleRate, 8000.0f);
        double d = this.size;
        ReverbRoom.Companion.getClass();
        ReverbRoom forSize = EqResponse.forSize(d);
        float max2 = Math.max(0.1f, (this.fade * 7.5f) + 0.4f) / 2.4f;
        float f = this.dampSetting;
        float min = Math.min(20.0f, Math.max(0.05f, forSize.decayAt0Hz * max2));
        float min2 = Math.min(min, Math.max(0.05f, (1.0f - (f * 0.7f)) * forSize.decayAtNyquist * max2));
        float max3 = Math.max(0.0f, Math.min(0.2f, this.preDelay * 0.2f));
        float f2 = this.size;
        float min3 = Math.min(1.0f, Math.max(0.0f, this.clarity) / 0.5f);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        int i = 2;
        this.preB = Math.max(1, Math.min(this.preCap - 2, (int) (Math.max(forSize.minDelay + max3, ((f2 * 25.0f) + 15.0f) * min3 * 0.001f) * max)));
        float f3 = forSize.maxDelay;
        float max4 = Math.max(0.024f, Math.min(0.04f, (f3 * 0.6f) + 0.004f));
        float f4 = 0.0f;
        int i2 = 0;
        while (i2 < 4) {
            int max5 = Math.max(9, Math.min(this.lineCap - i, (int) (lineRatio[i2] * max4 * max))) | 1;
            int i3 = 0;
            while (true) {
                iArr = this.lineLenB;
                if (i3 < 64) {
                    for (int i4 = 0; i4 < i2; i4++) {
                        int i5 = iArr[i4];
                        int i6 = max5;
                        while (i5 != 0) {
                            int i7 = i5;
                            i5 = i6 % i5;
                            i6 = i7;
                        }
                        if (i6 != 1) {
                            break;
                        }
                    }
                }
                max5 += 2;
                i3++;
            }
            int min4 = Math.min(max5, this.lineCap - 1);
            iArr[i2] = min4;
            this.loopApLenB[i2] = Math.max(3, Math.min(this.loopApCap - i, (int) (min4 * loopAllpassRatio[i2]))) | 1;
            double d2 = 10.0f;
            float f5 = (-3) * (min4 + r2);
            int i8 = i2;
            float pow = (float) Math.pow(d2, f5 / (max * min));
            float pow2 = (float) Math.pow(d2, f5 / (max * min2));
            float max6 = Math.max(-0.95f, Math.min(0.95f, (pow - pow2) / (pow2 + pow)));
            this.b1T[i8] = max6;
            float f6 = 1;
            this.a0T[i8] = (f6 - max6) * pow;
            f4 = (f6 - (pow * pow)) + f4;
            i2 = i8 + 1;
            i = 2;
        }
        float max7 = Math.max(0.6f, Math.min(1.6f, f3 / 0.06f));
        for (int i9 = 0; i9 < 6; i9++) {
            this.diffLenB[i9] = Math.max(3, Math.min(this.diffCap - 2, (int) (diffuserMS[i9] * 0.001f * max * max7))) | 1;
        }
        float sqrt = (float) Math.sqrt(this.mix);
        float pow3 = (float) Math.pow(10.0f, (r1 * 6.0f) / 20.0f);
        float sqrt2 = ((float) Math.sqrt((float) Math.sqrt(Math.max(1.0E-6f, f4 / 4)))) * 0.33f;
        float max8 = 1.0f / Math.max(0.5f, Math.min(1.0f, (float) Math.sqrt(Math.max(0.0f, 1 - sqrt))));
        float[] fArr = this.tgt;
        fArr[1] = 1.0f;
        double d3 = sqrt;
        fArr[2] = ((float) Math.sqrt(d3)) * pow3 * sqrt2 * max8;
        fArr[3] = Okio.headroom(((float) Math.sqrt(d3)) * max8);
        fArr[4] = 50.0f;
        fArr[5] = Okio.duckFloor(this.clarity * 10.0f);
        fArr[6] = 0.25f;
        this.scAttack = Okio.attack(max);
        this.scRelease = Okio.release(max);
        float f7 = this.bassDistance;
        float lim01 = Contexts.lim01(((Contexts.lim01(this.fade) * 0.5f) + 0.75f) * Contexts.lim01(((float) Math.log(Math.max(1.0f, r4 / 1.2f))) / ((float) Math.log(5.833333f))));
        float amount = Contexts.amount(f7, lim01 * ((float) Math.sqrt(lim01)));
        Contexts.targets(fArr, 18, amount, min);
        Okio.sendTargets(fArr, 7, this.clarity, this.size, max, true, amount);
        fArr[0] = 0.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void render(int i, int i2, float[] fArr, float[] fArr2) {
        RoomLows roomLows;
        int i3;
        int i4;
        RoomLows roomLows2;
        float f;
        float[] l = fArr;
        float[] r = fArr2;
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        float[] fArr3 = this.lines;
        int i5 = this.lineCap;
        int i6 = this.lineMask;
        float[] fArr4 = this.loopAp;
        int i7 = this.loopApCap;
        int i8 = this.loopApMask;
        float[] fArr5 = this.diff;
        int i9 = this.diffCap;
        int i10 = this.diffMask;
        float[] fArr6 = this.preL;
        float[] fArr7 = this.preR;
        int i11 = this.preMask;
        int i12 = this.preA;
        int i13 = this.preB;
        boolean z = this.glideLeft > 0;
        boolean z2 = z && this.moving;
        float[] fArr8 = this.inc;
        ClaritySend claritySend = this.send;
        float[] fArr9 = this.cur;
        claritySend.run(fArr, fArr2, i, i2, fArr9, fArr8, 7, z);
        float[] fArr10 = claritySend.outL;
        float[] fArr11 = claritySend.outR;
        float f2 = this.scHPCoef;
        float f3 = this.scLPCoef;
        float f4 = this.scAttack;
        float f5 = this.scRelease;
        float f6 = fArr9[18];
        float f7 = fArr8[18];
        DirectLows directLows = this.directLows;
        float f8 = f2;
        directLows.run(fArr, fArr2, i, i2, fArr9, fArr8, 18, z);
        float[] fArr12 = directLows.outL;
        float[] fArr13 = directLows.outR;
        float f9 = fArr9[21];
        float f10 = fArr9[22];
        float f11 = fArr9[23];
        float f12 = fArr8[21];
        float f13 = fArr8[22];
        float f14 = fArr8[23];
        float f15 = fArr9[0];
        float f16 = fArr9[1];
        float f17 = fArr9[2];
        float f18 = fArr9[3];
        float f19 = fArr9[4];
        float f20 = fArr9[5];
        float f21 = fArr9[6];
        float f22 = fArr8[0];
        float f23 = fArr8[1];
        float f24 = fArr8[2];
        float f25 = fArr8[3];
        float f26 = fArr8[4];
        float f27 = fArr8[5];
        float f28 = fArr8[6];
        int i14 = this.write;
        float f29 = this.antiDenormal;
        float f30 = this.scHP;
        float f31 = this.scLP;
        float f32 = this.scEnv;
        int i15 = i + i2;
        int i16 = i;
        float f33 = f9;
        float f34 = f29;
        float f35 = f21;
        float f36 = f20;
        float f37 = f19;
        float f38 = f18;
        float f39 = f17;
        float f40 = f16;
        float f41 = f15;
        float f42 = f6;
        float f43 = f11;
        int i17 = i14;
        float f44 = f10;
        float f45 = f30;
        while (true) {
            roomLows = this.roomLows;
            if (i16 >= i15) {
                break;
            }
            float f46 = l[i16];
            float f47 = r[i16];
            if (z) {
                f41 += f22;
                f40 += f23;
                f39 += f24;
                f38 += f25;
                f37 += f26;
                f36 += f27;
                f35 += f28;
                f33 += f12;
                f44 += f13;
                f43 += f14;
                f42 += f7;
            }
            int i18 = i15;
            float f48 = f41;
            int i19 = i17 & i11;
            int i20 = i16 - i;
            fArr6[i19] = fArr10[i20];
            fArr7[i19] = fArr11[i20];
            int i21 = (i17 - i12) & i11;
            float f49 = f12;
            float f50 = fArr6[i21];
            float[] fArr14 = fArr11;
            float f51 = fArr7[i21];
            if (z2) {
                int i22 = (i17 - i13) & i11;
                f50 = Scale$$ExternalSyntheticOutline0.m(fArr6[i22], f50, f48, f50);
                f51 = Scale$$ExternalSyntheticOutline0.m(fArr7[i22], f51, f48, f51);
            }
            f34 = -f34;
            float f52 = f50 + f34;
            float f53 = f51 + f34;
            int i23 = i17 & i10;
            int i24 = i16;
            int i25 = 0;
            while (i25 < 3) {
                int i26 = i25 * i9;
                int i27 = i25 + 3;
                int i28 = i27 * i9;
                float[] fArr15 = fArr12;
                int[] iArr = this.diffLenA;
                float f54 = f44;
                float f55 = fArr5[i26 + ((i17 - iArr[i25]) & i10)];
                float f56 = fArr5[i28 + ((i17 - iArr[i27]) & i10)];
                if (z2) {
                    f = f33;
                    int[] iArr2 = this.diffLenB;
                    roomLows2 = roomLows;
                    f55 = Scale$$ExternalSyntheticOutline0.m(fArr5[i26 + ((i17 - iArr2[i25]) & i10)], f55, f48, f55);
                    f56 = Scale$$ExternalSyntheticOutline0.m(fArr5[i28 + ((i17 - iArr2[i27]) & i10)], f56, f48, f56);
                } else {
                    roomLows2 = roomLows;
                    f = f33;
                }
                float f57 = (0.6f * f55) + f52;
                float f58 = (0.6f * f56) + f53;
                fArr5[i26 + i23] = f57;
                fArr5[i28 + i23] = f58;
                f53 = f56 - (0.6f * f58);
                i25++;
                f52 = f55 - (f57 * 0.6f);
                fArr12 = fArr15;
                f44 = f54;
                f33 = f;
                roomLows = roomLows2;
            }
            RoomLows roomLows3 = roomLows;
            float[] fArr16 = fArr12;
            float f59 = f33;
            float f60 = f44;
            int i29 = i17 & i6;
            int i30 = i17 & i8;
            int i31 = 0;
            float f61 = 0.0f;
            float f62 = 0.0f;
            float f63 = 0.0f;
            float f64 = 0.0f;
            while (i31 < 4) {
                int i32 = i31 * i5;
                float f65 = f45;
                float f66 = fArr3[((i17 - this.lineLenA[i31]) & i6) + i32];
                int i33 = i5;
                if (z2) {
                    f66 = Scale$$ExternalSyntheticOutline0.m(fArr3[i32 + ((i17 - this.lineLenB[i31]) & i6)], f66, f48, f66);
                }
                float[] fArr17 = this.a0;
                float[] fArr18 = this.b1;
                if (z) {
                    i4 = i6;
                    fArr17[i31] = fArr17[i31] + this.a0I[i31];
                    i3 = i29;
                    fArr18[i31] = fArr18[i31] + this.b1I[i31];
                } else {
                    i3 = i29;
                    i4 = i6;
                }
                float f67 = fArr17[i31] * f66;
                float f68 = fArr18[i31];
                float[] fArr19 = this.damp;
                float f69 = (f68 * fArr19[i31]) + f67;
                fArr19[i31] = f69;
                int i34 = i31 * i7;
                float f70 = fArr4[((i17 - this.loopApLenA[i31]) & i8) + i34];
                if (z2) {
                    f70 = Scale$$ExternalSyntheticOutline0.m(fArr4[((i17 - this.loopApLenB[i31]) & i8) + i34], f70, f48, f70);
                }
                float f71 = (0.5f * f70) + f69;
                fArr4[i34 + i30] = f71;
                float f72 = f70 - (0.5f * f71);
                if (i31 == 0) {
                    f61 = f72;
                } else if (i31 == 1) {
                    f62 = f72;
                } else if (i31 != 2) {
                    f64 = f72;
                } else {
                    f63 = f72;
                }
                i31++;
                f45 = f65;
                i29 = i3;
                i5 = i33;
                i6 = i4;
            }
            int i35 = i29;
            float f73 = f45;
            int i36 = i5;
            int i37 = i6;
            float f74 = f61 + f62;
            float f75 = (f74 + f63 + f64) * 0.5f;
            float f76 = f52 + f34;
            float f77 = f53 + f34;
            fArr3[i35] = (f61 - f75) + f76;
            fArr3[i36 + i35] = (f62 - f75) + f77;
            fArr3[(i36 * 2) + i35] = (f63 - f75) + f76;
            fArr3[(i36 * 3) + i35] = (f64 - f75) + f77;
            i17++;
            float f78 = (f52 * 1.0f) + (((f61 - f62) + f63) - f64);
            float f79 = (f53 * 1.0f) + ((f74 - f63) - f64);
            float f80 = (f46 + f47) * 0.5f;
            float f81 = f8;
            f45 = Scale$$ExternalSyntheticOutline0.m(f80, f73, f81, f73);
            float f82 = (((f80 - f45) - f31) * f3) + f31;
            float f83 = f82 < 0.0f ? -f82 : f82;
            f32 = ((f83 - f32) * (f83 > f32 ? f4 : f5)) + f32;
            float f84 = f37 * f32;
            float f85 = 1;
            float f86 = ((f36 * f84) + f85) / (f85 + f84);
            float f87 = f78 * f39;
            float f88 = f79 * f39;
            float next = this.decor.next((f87 + f88) * 0.5f) * f35;
            roomLows3.next(f87 + next, f88 - next, f86, f42, f59, f60, f43);
            fArr[i24] = ((fArr16[i20] * f40) + roomLows3.outL) * f38;
            fArr2[i24] = ((fArr13[i20] * f40) + roomLows3.outR) * f38;
            i16 = i24 + 1;
            l = fArr;
            r = fArr2;
            f31 = f82;
            f8 = f81;
            f41 = f48;
            f12 = f49;
            fArr11 = fArr14;
            fArr12 = fArr16;
            f44 = f60;
            f33 = f59;
            i5 = i36;
            i6 = i37;
            i15 = i18;
        }
        if (z) {
            fArr9[0] = f41;
            fArr9[1] = f40;
            fArr9[2] = f39;
            fArr9[3] = f38;
            fArr9[4] = f37;
            fArr9[5] = f36;
            fArr9[6] = f35;
            fArr9[21] = f33;
            fArr9[22] = f44;
            fArr9[23] = f43;
        }
        roomLows.tidy();
        this.write = i17;
        this.antiDenormal = f34;
        this.scHP = settle$2(f45);
        this.scLP = settle$2(f31);
        this.scEnv = settle$2(f32);
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final int runLength(int i) {
        if (i > 1024) {
            return 1024;
        }
        return i;
    }
}
