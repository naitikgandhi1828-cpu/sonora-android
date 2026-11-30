package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Contexts;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class HallReverbUnit extends GlidingUnit {
    public final float[] a0;
    public final float[] a0I;
    public final float[] a0T;
    public float antiDenormal;
    public final float[] b1;
    public final float[] b1I;
    public final float[] b1T;
    public float bassDecay;
    public float bassDistance;
    public float clarity;
    public final float[] damp;
    public float decay;
    public final Decorrelator decor;
    public float[] diff;
    public int diffCap;
    public final int[] diffLenA;
    public final int[] diffLenB;
    public int diffMask;
    public int diffWrite;
    public float diffusion;
    public final DirectLows directLows;
    public float early;
    public int erCap;
    public float erHpL;
    public float erHpR;
    public float[] erL;
    public float erLpL;
    public float erLpR;
    public int erMask;
    public float[] erR;
    public int erWrite;
    public boolean freeze;
    public float highCut;
    public float hpL;
    public float hpR;
    public float lfoCos;
    public float lfoRotCos;
    public float lfoRotSin;
    public float lfoSin;
    public int lfoTidyIn;
    public int lineCap;
    public final float[] lineLenA;
    public final float[] lineLenB;
    public int lineMask;
    public int lineWrite;
    public float[] lines;
    public float lowCut;
    public float lpL;
    public float lpR;
    public float mix;
    public float modulation;
    public final float[] modv;
    public boolean moving;
    public int preA;
    public int preB;
    public int preCap;
    public float preDelayMS;
    public float[] preL;
    public int preMask;
    public float[] preR;
    public int preWrite;
    public float presence;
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
    public final float[] tapGainL;
    public final float[] tapGainR;
    public final int[] tapLA;
    public final int[] tapLB;
    public final int[] tapRA;
    public final int[] tapRB;
    public float trebleDecay;
    public float width;
    public final float[] y;
    public static final float[] lineBase = {1031.0f, 1327.0f, 1523.0f, 1789.0f, 2053.0f, 2311.0f, 2647.0f, 2957.0f};
    public static final int[] diffBase = {211, 293, 409, 557};
    public static final float[] tapMSL = {7.1f, 11.3f, 17.9f, 23.7f, 31.3f, 41.9f, 53.1f, 67.3f};
    public static final float[] tapMSR = {8.3f, 13.7f, 19.1f, 27.1f, 35.9f, 44.3f, 58.7f, 71.9f};
    public static final float[] tapGains = {0.84f, -0.71f, 0.62f, -0.53f, 0.44f, -0.37f, 0.29f, -0.22f};

    public HallReverbUnit() {
        super(31);
        this.mix = 0.3f;
        this.decay = 2.2f;
        this.size = 0.5f;
        this.preDelayMS = 20.0f;
        this.bassDecay = 1.2f;
        this.trebleDecay = 0.5f;
        this.lowCut = 80.0f;
        this.highCut = 9000.0f;
        this.diffusion = 0.75f;
        this.modulation = 0.35f;
        this.early = 0.4f;
        this.width = 1.0f;
        this.clarity = 0.6f;
        this.presence = 0.6f;
        this.bassDistance = 0.6f;
        int i = 0;
        this.lines = new float[0];
        this.lineLenA = new float[8];
        this.lineLenB = new float[8];
        this.damp = new float[8];
        this.a0 = new float[8];
        this.b1 = new float[8];
        this.a0T = new float[8];
        this.b1T = new float[8];
        this.a0I = new float[8];
        this.b1I = new float[8];
        this.y = new float[8];
        this.modv = new float[4];
        this.diff = new float[0];
        this.diffLenA = new int[4];
        this.diffLenB = new int[4];
        this.erL = new float[0];
        this.erR = new float[0];
        this.tapLA = new int[8];
        this.tapRA = new int[8];
        this.tapLB = new int[8];
        this.tapRB = new int[8];
        this.tapGainL = new float[8];
        this.tapGainR = new float[8];
        this.preL = new float[0];
        this.preR = new float[0];
        this.preA = 1;
        this.preB = 1;
        this.lfoCos = 1.0f;
        this.lfoRotCos = 1.0f;
        this.lfoTidyIn = 1024;
        this.scLPCoef = 1.0f;
        this.scAttack = 0.01f;
        this.scRelease = 1.0E-4f;
        this.send = new ClaritySend();
        this.decor = new Decorrelator();
        this.directLows = new DirectLows();
        this.roomLows = new RoomLows();
        this.antiDenormal = 1.0E-18f;
        while (i < 8) {
            float[] fArr = this.tapGainL;
            float[] fArr2 = tapGains;
            fArr[i] = fArr2[i];
            int i2 = i + 1;
            this.tapGainR[i] = fArr2[i2 % 8] * (-1);
            i = i2;
        }
    }

    public static float lim(float f, float f2, float f3) {
        return f >= f2 ? f <= f3 ? f : f3 : f2;
    }

    public static float settle$1(float f) {
        if ((f <= 1.0E-20f && f >= -1.0E-20f) || Float.isInfinite(f) || Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public final void clear() {
        ArraysKt.fill$default(this.lines);
        ArraysKt.fill$default(this.damp);
        ArraysKt.fill$default(this.diff);
        ArraysKt.fill$default(this.erL);
        ArraysKt.fill$default(this.erR);
        ArraysKt.fill$default(this.preL);
        ArraysKt.fill$default(this.preR);
        this.lpL = 0.0f;
        this.lpR = 0.0f;
        this.hpL = 0.0f;
        this.hpR = 0.0f;
        this.lfoSin = 0.0f;
        this.lfoCos = 1.0f;
        this.lfoTidyIn = 1024;
        this.scHP = 0.0f;
        this.scLP = 0.0f;
        this.scEnv = 0.0f;
        this.send.clear();
        this.decor.clear();
        this.directLows.clear();
        this.roomLows.clear();
        this.erLpL = 0.0f;
        this.erLpR = 0.0f;
        this.erHpL = 0.0f;
        this.erHpR = 0.0f;
        this.antiDenormal = 1.0E-18f;
        this.lineWrite = 0;
        this.diffWrite = 0;
        this.erWrite = 0;
        this.preWrite = 0;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final float getDryLevel() {
        float[] fArr = this.cur;
        return fArr[8] * fArr[10];
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void glideBegins(float f) {
        boolean z = this.preA != this.preB;
        for (int i = 0; i < 8; i++) {
            this.a0I[i] = (this.a0T[i] - this.a0[i]) * f;
            this.b1I[i] = (this.b1T[i] - this.b1[i]) * f;
            if (this.lineLenA[i] != this.lineLenB[i]) {
                z = true;
            }
        }
        for (int i2 = 0; i2 < 4; i2++) {
            if (this.diffLenA[i2] != this.diffLenB[i2]) {
                z = true;
            }
        }
        for (int i3 = 0; i3 < 8; i3++) {
            if (this.tapLA[i3] != this.tapLB[i3] || this.tapRA[i3] != this.tapRB[i3]) {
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
        for (int i = 0; i < 8; i++) {
            this.a0[i] = this.a0T[i];
            this.b1[i] = this.b1T[i];
            this.a0I[i] = 0.0f;
            this.b1I[i] = 0.0f;
            this.lineLenA[i] = this.lineLenB[i];
        }
        for (int i2 = 0; i2 < 4; i2++) {
            this.diffLenA[i2] = this.diffLenB[i2];
        }
        for (int i3 = 0; i3 < 8; i3++) {
            this.tapLA[i3] = this.tapLB[i3];
            this.tapRA[i3] = this.tapRB[i3];
        }
        this.preA = this.preB;
        this.moving = false;
        this.cur[0] = 0.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void ran(int i) {
        int i2 = this.lfoTidyIn - i;
        this.lfoTidyIn = i2;
        if (i2 > 0) {
            return;
        }
        this.lfoTidyIn = 1024;
        float f = this.lfoSin;
        float f2 = this.lfoCos;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (Float.isInfinite(sqrt) || Float.isNaN(sqrt) || sqrt <= 0.0f) {
            this.lfoSin = 0.0f;
            this.lfoCos = 1.0f;
        } else {
            this.lfoSin /= sqrt;
            this.lfoCos /= sqrt;
        }
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void recompute() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float max = Math.max(this.sampleRate, 8000.0f);
        float f6 = max / 48000.0f;
        float f7 = (this.size * 1.1500001f) + 0.45f;
        boolean z = this.freeze;
        float f8 = max * 0.0025f;
        float f9 = (this.lineCap - (f8 * 2)) - 8;
        int i = 0;
        for (int i2 = 8; i < i2; i2 = 8) {
            float max2 = Math.max(64.0f, Math.min(f9, lineBase[i] * f6 * f7));
            this.lineLenB[i] = max2;
            float[] fArr = this.a0T;
            float[] fArr2 = this.b1T;
            if (z) {
                fArr[i] = 1.0f;
                fArr2[i] = 0.0f;
                f4 = f6;
                f5 = f7;
                f3 = f8;
            } else {
                float max3 = Math.max(0.05f, this.decay * this.bassDecay);
                float max4 = Math.max(0.05f, this.decay * this.trebleDecay);
                f3 = f8;
                double d = 10.0f;
                float f10 = (-3) * max2;
                f4 = f6;
                f5 = f7;
                float pow = (float) Math.pow(d, f10 / (max3 * max));
                float pow2 = (float) Math.pow(d, f10 / (max4 * max));
                float max5 = Math.max(-0.95f, Math.min(0.95f, (pow - pow2) / (pow2 + pow)));
                fArr2[i] = max5;
                fArr[i] = (1 - max5) * pow;
            }
            i++;
            f6 = f4;
            f8 = f3;
            f7 = f5;
        }
        float f11 = f8;
        float m$1 = Scale$$ExternalSyntheticOutline0.m$1(f7, 0.25f, 0.75f, f6);
        for (int i3 = 0; i3 < 4; i3++) {
            this.diffLenB[i3] = Math.max(2, Math.min(this.diffCap - 78, (int) (diffBase[i3] * m$1)));
        }
        float f12 = this.diffusion * 0.72f;
        float[] fArr3 = this.tgt;
        fArr3[3] = f12;
        float f13 = (this.size * 0.8f) + 0.4f;
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = (int) (tapMSL[i4] * 0.001f * max * f13);
            int i6 = (int) (tapMSR[i4] * 0.001f * max * f13);
            this.tapLB[i4] = Math.max(1, Math.min(this.erCap - 2, i5));
            this.tapRB[i4] = Math.max(1, Math.min(this.erCap - 2, i6));
        }
        fArr3[4] = z ? 0.0f : Math.min(1.0f, this.mix * 3) * Scale$$ExternalSyntheticOutline0.m$1(this.presence, 0.3f, 0.12f, this.early);
        float f14 = this.size;
        float min = Math.min(1.0f, Math.max(0.0f, this.clarity) / 0.5f);
        if (f14 < 0.0f) {
            f14 = 0.0f;
        } else if (f14 > 1.0f) {
            f14 = 1.0f;
        }
        this.preB = Math.max(1, Math.min(this.preCap - 2, (int) (Math.max(this.preDelayMS, Scale$$ExternalSyntheticOutline0.m$1(f14, 25.0f, 15.0f, min)) * 0.001f * max)));
        float f15 = this.bassDistance;
        float lim01 = (Contexts.lim01(((float) Math.log(Math.max(1.0f, this.decay))) / ((float) Math.log(6.0f))) * 0.5f) + (Contexts.lim01((this.size - 0.3f) / 0.65f) * 0.5f);
        float amount = Contexts.amount(f15, lim01 * ((float) Math.sqrt(lim01)));
        Contexts.targets(fArr3, 25, amount, z ? 0.0f : this.decay * this.bassDecay);
        Okio.sendTargets(fArr3, 14, this.clarity, this.size, max, true, amount);
        this.scAttack = Okio.attack(max);
        this.scRelease = Okio.release(max);
        float f16 = 1;
        fArr3[1] = Math.min(1.0f, f16 - ((float) Math.exp((Math.min(this.highCut, 0.45f * max) * (-6.2831855f)) / max)));
        fArr3[2] = Math.min(1.0f, f16 - ((float) Math.exp((this.lowCut * (-6.2831855f)) / max)));
        double d2 = (((this.modulation * 0.8f) + 0.3f) * 6.2831855f) / max;
        this.lfoRotCos = (float) Math.cos(d2);
        this.lfoRotSin = (float) Math.sin(d2);
        float f17 = this.modulation * 0.0025f * max;
        if (Float.isInfinite(f17) || Float.isNaN(f17)) {
            f = 0.0f;
            f2 = 0.0f;
        } else {
            float min2 = Math.min(f17, f11);
            f = 0.0f;
            f2 = Math.max(0.0f, min2);
        }
        fArr3[5] = f2;
        fArr3[6] = z ? f : 1.0f;
        float sqrt = ((float) Math.sqrt(Math.max(f, this.mix))) * 0.9f;
        float max6 = 1.0f / Math.max(0.5f, Math.min(1.0f, (f16 - (this.presence * 0.25f)) * Math.min(1.0f, (float) Math.sqrt(Math.max(f, (f16 - this.mix) * r15)))));
        fArr3[4] = fArr3[4] * max6;
        float f18 = sqrt * max6;
        fArr3[7] = f18;
        fArr3[8] = 1.0f;
        fArr3[10] = Okio.headroom(f18);
        fArr3[11] = z ? f : 50.0f;
        fArr3[12] = Okio.duckFloor((f16 - (this.presence * 0.3f)) * this.clarity * 10.0f);
        float f19 = this.width;
        fArr3[13] = 0.15f * f19;
        fArr3[9] = f19;
        fArr3[0] = f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void render(int i, int i2, float[] fArr, float[] fArr2) {
        float f;
        RoomLows roomLows;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float[] fArr3;
        HallReverbUnit hallReverbUnit = this;
        float[] l = fArr;
        float[] r = fArr2;
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        float[] fArr4 = hallReverbUnit.lines;
        int i3 = hallReverbUnit.lineCap;
        int i4 = hallReverbUnit.lineMask;
        float[] fArr5 = hallReverbUnit.diff;
        int i5 = hallReverbUnit.diffCap;
        int i6 = hallReverbUnit.diffMask;
        float[] fArr6 = hallReverbUnit.erL;
        float[] fArr7 = hallReverbUnit.erR;
        int i7 = hallReverbUnit.erMask;
        float[] fArr8 = hallReverbUnit.preL;
        float[] fArr9 = hallReverbUnit.preR;
        int i8 = hallReverbUnit.preMask;
        int i9 = hallReverbUnit.preA;
        int i10 = hallReverbUnit.preB;
        float f7 = hallReverbUnit.lfoRotCos;
        float f8 = hallReverbUnit.lfoRotSin;
        float f9 = hallReverbUnit.scHPCoef;
        float f10 = hallReverbUnit.scLPCoef;
        float f11 = hallReverbUnit.scAttack;
        float f12 = hallReverbUnit.scRelease;
        boolean z = hallReverbUnit.glideLeft > 0;
        boolean z2 = z && hallReverbUnit.moving;
        float[] fArr10 = hallReverbUnit.inc;
        ClaritySend claritySend = hallReverbUnit.send;
        float[] fArr11 = hallReverbUnit.cur;
        float f13 = f9;
        claritySend.run(fArr, fArr2, i, i2, fArr11, fArr10, 14, z);
        float[] fArr12 = claritySend.outL;
        float[] fArr13 = claritySend.outR;
        float f14 = fArr11[25];
        float f15 = fArr10[25];
        DirectLows directLows = hallReverbUnit.directLows;
        directLows.run(fArr, fArr2, i, i2, fArr11, fArr10, 25, z);
        float[] fArr14 = directLows.outL;
        float[] fArr15 = directLows.outR;
        float f16 = fArr11[28];
        float f17 = fArr11[29];
        float f18 = fArr11[30];
        float f19 = fArr10[28];
        float f20 = fArr10[29];
        float f21 = fArr10[30];
        float f22 = fArr11[0];
        float f23 = fArr11[1];
        float f24 = fArr11[2];
        float f25 = fArr11[3];
        float f26 = fArr11[4];
        float f27 = fArr11[5];
        float f28 = fArr11[6];
        float f29 = fArr11[7];
        float f30 = fArr11[8];
        float f31 = fArr11[9];
        float f32 = fArr11[10];
        float f33 = fArr11[11];
        float f34 = fArr11[12];
        float f35 = fArr11[13];
        float f36 = fArr10[12];
        float f37 = fArr10[13];
        float f38 = fArr10[0];
        float f39 = fArr10[1];
        float f40 = fArr10[2];
        float f41 = fArr10[3];
        float f42 = fArr10[4];
        float f43 = fArr10[5];
        float f44 = fArr10[6];
        float f45 = fArr10[7];
        float f46 = fArr10[8];
        float f47 = fArr10[9];
        float f48 = fArr10[10];
        float f49 = fArr10[11];
        int i11 = hallReverbUnit.lineWrite;
        int i12 = hallReverbUnit.diffWrite;
        int i13 = hallReverbUnit.erWrite;
        int i14 = hallReverbUnit.preWrite;
        float f50 = hallReverbUnit.lpL;
        float f51 = hallReverbUnit.lpR;
        float f52 = hallReverbUnit.hpL;
        float f53 = hallReverbUnit.hpR;
        float f54 = hallReverbUnit.lfoSin;
        float f55 = f16;
        float f56 = hallReverbUnit.lfoCos;
        float f57 = hallReverbUnit.erLpL;
        float f58 = hallReverbUnit.erLpR;
        float f59 = hallReverbUnit.erHpL;
        float f60 = hallReverbUnit.erHpR;
        float f61 = hallReverbUnit.scHP;
        float f62 = hallReverbUnit.scLP;
        float f63 = hallReverbUnit.scEnv;
        if (Float.isInfinite(f54) || Float.isNaN(f54) || Float.isInfinite(f56) || Float.isNaN(f56)) {
            f56 = 1.0f;
            f = 0.0f;
        } else {
            f = f54;
        }
        int i15 = i + i2;
        int i16 = i12;
        int i17 = i11;
        int i18 = i14;
        int i19 = i13;
        float f64 = f61;
        float f65 = f26;
        float f66 = f27;
        float f67 = f32;
        float f68 = f59;
        float f69 = hallReverbUnit.antiDenormal;
        float f70 = f22;
        float f71 = f35;
        float f72 = f25;
        float f73 = f52;
        float f74 = f;
        float f75 = f30;
        float f76 = f18;
        float f77 = f50;
        float f78 = f28;
        float f79 = f63;
        int i20 = i;
        float f80 = f53;
        float f81 = f31;
        float f82 = f14;
        float f83 = f51;
        float f84 = f29;
        float f85 = f17;
        float f86 = f57;
        float f87 = f33;
        float f88 = f23;
        float f89 = f56;
        float f90 = f58;
        float f91 = f34;
        float f92 = f24;
        while (true) {
            roomLows = hallReverbUnit.roomLows;
            if (i20 >= i15) {
                break;
            }
            float f93 = l[i20];
            float f94 = r[i20];
            if (z) {
                f70 += f38;
                f88 += f39;
                f92 += f40;
                f72 += f41;
                f65 += f42;
                f66 += f43;
                f78 += f44;
                f84 += f45;
                f75 += f46;
                f81 += f47;
                f67 += f48;
                f87 += f49;
                f91 += f36;
                f71 += f37;
                f55 += f19;
                f85 += f20;
                f76 += f21;
                f82 += f15;
            }
            int i21 = i15;
            float f95 = f19;
            float f96 = f20;
            float f97 = f70;
            float f98 = f88;
            float f99 = f92;
            float f100 = f78;
            int i22 = i20 - i;
            int i23 = i20;
            float f101 = fArr12[i22];
            float f102 = fArr13[i22];
            fArr8[i18] = f101;
            fArr9[i18] = f102;
            int i24 = (i18 - i9) & i8;
            float[] fArr16 = fArr13;
            float f103 = fArr8[i24];
            float f104 = fArr9[i24];
            if (z2) {
                int i25 = (i18 - i10) & i8;
                f103 = Scale$$ExternalSyntheticOutline0.m(fArr8[i25], f103, f97, f103);
                f104 = Scale$$ExternalSyntheticOutline0.m(fArr9[i25], f104, f97, f104);
            }
            int i26 = (i18 + 1) & i8;
            float m = Scale$$ExternalSyntheticOutline0.m(f103, f77, f98, f77);
            f83 = Scale$$ExternalSyntheticOutline0.m(f104, f83, f98, f83);
            float m2 = Scale$$ExternalSyntheticOutline0.m(m, f73, f99, f73);
            float m3 = Scale$$ExternalSyntheticOutline0.m(f83, f80, f99, f80);
            float f105 = (m - m2) * f100;
            float f106 = (f83 - m3) * f100;
            float m$1 = Scale$$ExternalSyntheticOutline0.m$1(f102, 0.2f, f101 * 0.8f, f100);
            float m$12 = Scale$$ExternalSyntheticOutline0.m$1(f101, 0.2f, f102 * 0.8f, f100);
            float m4 = Scale$$ExternalSyntheticOutline0.m(m$1, f86, f98, f86);
            float m5 = Scale$$ExternalSyntheticOutline0.m(m$12, f90, f98, f90);
            float f107 = f68;
            f68 = Scale$$ExternalSyntheticOutline0.m(m4, f107, f99, f107);
            float f108 = f60;
            f60 = Scale$$ExternalSyntheticOutline0.m(m5, f108, f99, f108);
            int i27 = i19;
            fArr6[i27] = m4 - f68;
            fArr7[i27] = m5 - f60;
            int[] iArr = this.tapLA;
            int[] iArr2 = this.tapRA;
            float[] fArr17 = this.tapGainL;
            float[] fArr18 = this.tapGainR;
            if (z2) {
                int i28 = 0;
                f5 = 0.0f;
                f6 = 0.0f;
                while (i28 < 8) {
                    float f109 = fArr6[(i27 - iArr[i28]) & i7];
                    float f110 = m;
                    float f111 = fArr7[(i27 - iArr2[i28]) & i7];
                    float f112 = f98;
                    float f113 = fArr6[(i27 - this.tapLB[i28]) & i7];
                    float f114 = f100;
                    float f115 = fArr7[(i27 - this.tapRB[i28]) & i7];
                    f5 = (Scale$$ExternalSyntheticOutline0.m(f113, f109, f97, f109) * fArr17[i28]) + f5;
                    f6 = (Scale$$ExternalSyntheticOutline0.m(f115, f111, f97, f111) * fArr18[i28]) + f6;
                    i28++;
                    m = f110;
                    f98 = f112;
                    f100 = f114;
                }
                f2 = m;
                f3 = f98;
                f4 = f100;
            } else {
                f2 = m;
                f3 = f98;
                f4 = f100;
                f5 = 0.0f;
                f6 = 0.0f;
                for (int i29 = 0; i29 < 8; i29++) {
                    f5 = (fArr6[(i27 - iArr[i29]) & i7] * fArr17[i29]) + f5;
                    f6 = (fArr7[(i27 - iArr2[i29]) & i7] * fArr18[i29]) + f6;
                }
            }
            int i30 = (i27 + 1) & i7;
            float f116 = -f69;
            float f117 = f105 + f116;
            float f118 = f106 + f116;
            int i31 = 0;
            while (i31 < 4) {
                int i32 = i31 * 2;
                int i33 = i32 * i5;
                int i34 = (i32 + 1) * i5;
                int i35 = i16;
                int i36 = i35 - this.diffLenA[i31];
                float f119 = fArr5[(i36 & i6) + i33];
                float f120 = fArr5[((i36 - 19) & i6) + i34];
                if (z2) {
                    int i37 = i35 - this.diffLenB[i31];
                    f119 = Scale$$ExternalSyntheticOutline0.m(fArr5[(i37 & i6) + i33], f119, f97, f119);
                    f120 = Scale$$ExternalSyntheticOutline0.m(fArr5[((i37 - 19) & i6) + i34], f120, f97, f120);
                }
                float f121 = (f72 * f119) + f117;
                float f122 = (f72 * f120) + f118;
                fArr5[i33 + i35] = f121;
                fArr5[i34 + i35] = f122;
                f118 = f120 - (f122 * f72);
                i31++;
                f117 = f119 - (f121 * f72);
                i16 = i35;
            }
            i16 = (i16 + 1) & i6;
            float f123 = (f89 * f8) + (f74 * f7);
            f89 = (f89 * f7) - (f74 * f8);
            float f124 = 1;
            float[] fArr19 = this.modv;
            fArr19[0] = (f124 + f123) * f66;
            fArr19[1] = (f124 + f89) * f66;
            fArr19[2] = (f124 - f123) * f66;
            fArr19[3] = (f124 - f89) * f66;
            int i38 = 0;
            while (true) {
                fArr3 = this.y;
                if (i38 >= 8) {
                    break;
                }
                float f125 = fArr19[i38 & 3];
                int i39 = i38 * i3;
                float f126 = this.lineLenA[i38] + f125;
                int i40 = i30;
                int i41 = (int) f126;
                float f127 = f123;
                float f128 = f126 - i41;
                int i42 = (i17 - i41) & i4;
                float f129 = (fArr4[((i42 - 1) & i4) + i39] * f128) + ((f124 - f128) * fArr4[i42 + i39]);
                if (z2) {
                    float f130 = this.lineLenB[i38] + f125;
                    int i43 = (int) f130;
                    float f131 = f130 - i43;
                    int i44 = (i17 - i43) & i4;
                    f129 += (((fArr4[i39 + ((i44 - 1) & i4)] * f131) + ((f124 - f131) * fArr4[i44 + i39])) - f129) * f97;
                }
                float[] fArr20 = this.a0;
                float[] fArr21 = this.b1;
                if (z) {
                    fArr20[i38] = fArr20[i38] + this.a0I[i38];
                    fArr21[i38] = fArr21[i38] + this.b1I[i38];
                }
                float f132 = fArr20[i38] * f129;
                float f133 = fArr21[i38];
                float[] fArr22 = this.damp;
                float f134 = (f133 * fArr22[i38]) + f132;
                fArr22[i38] = f134;
                fArr3[i38] = f134;
                i38++;
                i30 = i40;
                f123 = f127;
            }
            int i45 = i30;
            float f135 = f123;
            float f136 = fArr3[0];
            float f137 = fArr3[1];
            float f138 = fArr3[2];
            float f139 = fArr3[3];
            float f140 = fArr3[4];
            float f141 = fArr3[5];
            float f142 = fArr3[6];
            float f143 = fArr3[7];
            float f144 = f136 - f137;
            float f145 = ((((((f144 + f138) - f139) + f140) - f141) + f142) - f143) * 0.35f;
            float f146 = f136 + f137;
            float f147 = ((((((f146 - f138) - f139) + f140) + f141) - f142) - f143) * 0.35f;
            float f148 = f138 + f139;
            float f149 = f138 - f139;
            float f150 = f140 + f141;
            float f151 = f140 - f141;
            float f152 = f142 + f143;
            float f153 = f142 - f143;
            float f154 = f146 + f148;
            float f155 = f146 - f148;
            float f156 = f144 + f149;
            float f157 = f144 - f149;
            float f158 = f150 + f152;
            float f159 = f150 - f152;
            float f160 = f151 + f153;
            float f161 = f151 - f153;
            float f162 = (f154 + f158) * 0.35355338f;
            float f163 = (f154 - f158) * 0.35355338f;
            float f164 = (f156 + f160) * 0.35355338f;
            float f165 = (f156 - f160) * 0.35355338f;
            float f166 = (f155 + f159) * 0.35355338f;
            float f167 = f117 + f116;
            float f168 = f118 + f116;
            fArr4[i17] = f162 + f167;
            fArr4[i3 + i17] = f164 + f168;
            fArr4[(i3 * 2) + i17] = f166 + f167;
            fArr4[(i3 * 3) + i17] = ((f157 + f161) * 0.35355338f) + f168;
            fArr4[(i3 * 4) + i17] = f163 + f167;
            fArr4[(i3 * 5) + i17] = f165 + f168;
            fArr4[(i3 * 6) + i17] = ((f155 - f159) * 0.35355338f) + f167;
            fArr4[(i3 * 7) + i17] = ((f157 - f161) * 0.35355338f) + f168;
            int i46 = (i17 + 1) & i4;
            float f169 = (f145 + f147) * 0.5f;
            float f170 = (f145 - f147) * 0.5f * f81;
            float f171 = f169 + f170;
            float f172 = f169 - f170;
            float f173 = (f5 + f6) * 0.5f;
            float f174 = (f5 - f6) * 0.5f * (f81 > 0.8f ? f81 : 0.8f);
            float f175 = (f173 + f174) * f65;
            float f176 = (f173 - f174) * f65;
            float f177 = (f93 + f94) * 0.5f;
            float f178 = f13;
            float f179 = f64;
            f64 = Scale$$ExternalSyntheticOutline0.m(f177, f179, f178, f179);
            float f180 = (((f177 - f64) - f62) * f10) + f62;
            float f181 = f180 < 0.0f ? -f180 : f180;
            f79 = ((f181 - f79) * (f181 > f79 ? f11 : f12)) + f79;
            float f182 = f87 * f79;
            roomLows.next(f171 * f84, f172 * f84, ((f91 * f182) + f124) / (f124 + f182), f82, f55, f85, f76);
            float f183 = roomLows.outL;
            float f184 = roomLows.outR;
            float next = this.decor.next((f183 + f175 + f184 + f176) * 0.5f) * f71;
            fArr[i23] = ((fArr14[i22] * f75) + f183 + f175 + next) * f67;
            f78 = f4;
            fArr2[i23] = ((((fArr15[i22] * f75) + f184) + f176) - next) * f67;
            i20 = i23 + 1;
            r = fArr2;
            i17 = i46;
            hallReverbUnit = this;
            f70 = f97;
            f62 = f180;
            f13 = f178;
            f80 = m3;
            f73 = m2;
            i15 = i21;
            f19 = f95;
            fArr13 = fArr16;
            f86 = m4;
            i18 = i26;
            f77 = f2;
            f88 = f3;
            f74 = f135;
            l = fArr;
            f92 = f99;
            f20 = f96;
            f69 = f116;
            f90 = m5;
            i19 = i45;
        }
        float f185 = f69;
        float f186 = f60;
        float f187 = f68;
        float f188 = f64;
        int i47 = i19;
        int i48 = i16;
        if (z) {
            fArr11[0] = f70;
            fArr11[1] = f88;
            fArr11[2] = f92;
            fArr11[3] = f72;
            fArr11[4] = f65;
            fArr11[5] = f66;
            fArr11[6] = f78;
            fArr11[7] = f84;
            fArr11[8] = f75;
            fArr11[9] = f81;
            fArr11[10] = f67;
            fArr11[11] = f87;
            fArr11[12] = f91;
            fArr11[13] = f71;
            fArr11[28] = f55;
            fArr11[29] = f85;
            fArr11[30] = f76;
        }
        roomLows.tidy();
        hallReverbUnit.lineWrite = i17;
        hallReverbUnit.diffWrite = i48;
        hallReverbUnit.erWrite = i47;
        hallReverbUnit.preWrite = i18;
        hallReverbUnit.lpL = settle$1(f77);
        hallReverbUnit.lpR = settle$1(f83);
        hallReverbUnit.hpL = settle$1(f73);
        hallReverbUnit.hpR = settle$1(f80);
        hallReverbUnit.lfoSin = f74;
        hallReverbUnit.lfoCos = f89;
        hallReverbUnit.scHP = settle$1(f188);
        hallReverbUnit.scLP = settle$1(f62);
        hallReverbUnit.scEnv = settle$1(f79);
        hallReverbUnit.erLpL = settle$1(f86);
        hallReverbUnit.erLpR = settle$1(f90);
        hallReverbUnit.erHpL = settle$1(f187);
        hallReverbUnit.erHpR = settle$1(f186);
        hallReverbUnit.antiDenormal = f185;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final int runLength(int i) {
        if (i > 1024) {
            i = 1024;
        }
        int i2 = this.lfoTidyIn;
        return i2 < i ? i2 : i;
    }
}
