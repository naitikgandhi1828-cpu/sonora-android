package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Contexts;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class FreeverbUnit extends GlidingUnit {
    public int allpassCap;
    public int allpassMask;
    public final int[] allpassSizeA;
    public final int[] allpassSizeB;
    public float[] allpasses;
    public float antiDenormal;
    public float bassDistance;
    public float clarity;
    public int combCap;
    public int combMask;
    public final int[] combSizeA;
    public final int[] combSizeB;
    public final float[] combStore;
    public float[] combs;
    public float dampSetting;
    public final Decorrelator decor;
    public final DirectLows directLows;
    public float fade;
    public float filtL;
    public float filtR;
    public float filter;
    public float mix;
    public boolean moving;
    public int preCap;
    public float preDelay;
    public float preDelayMix;
    public int preImmA;
    public int preImmB;
    public float[] preL;
    public int preMask;
    public float[] preR;
    public int preSizeA;
    public int preSizeB;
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
    public float width;
    public int write;
    public static final int[] combTuning = {1116, 1188, 1277, 1356, 1422, 1491, 1557, 1617};
    public static final int[] allpassTuning = {556, 441, 341, 225};

    public FreeverbUnit() {
        super(31);
        this.mix = 0.35f;
        this.size = 0.5f;
        this.fade = 0.5f;
        this.dampSetting = 0.5f;
        this.filter = 0.8f;
        this.preDelay = 0.1f;
        this.preDelayMix = 0.5f;
        this.width = 1.0f;
        this.clarity = 0.6f;
        this.bassDistance = 0.6f;
        this.combs = new float[0];
        this.combSizeA = new int[16];
        this.combSizeB = new int[16];
        this.combStore = new float[16];
        this.allpasses = new float[0];
        this.allpassSizeA = new int[8];
        this.allpassSizeB = new int[8];
        this.preL = new float[0];
        this.preR = new float[0];
        this.preSizeA = 1;
        this.preSizeB = 1;
        this.send = new ClaritySend();
        this.decor = new Decorrelator();
        this.directLows = new DirectLows();
        this.roomLows = new RoomLows();
        this.scLPCoef = 1.0f;
        this.scAttack = 0.01f;
        this.scRelease = 1.0E-4f;
        this.antiDenormal = 1.0E-18f;
    }

    public static float settle(float f) {
        if ((f <= 1.0E-20f && f >= -1.0E-20f) || Float.isInfinite(f) || Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public static float unit(float f) {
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
        ArraysKt.fill$default(this.combs);
        ArraysKt.fill$default(this.allpasses);
        ArraysKt.fill$default(this.combStore);
        ArraysKt.fill$default(this.preL);
        ArraysKt.fill$default(this.preR);
        this.filtL = 0.0f;
        this.filtR = 0.0f;
        this.scHP = 0.0f;
        this.scLP = 0.0f;
        this.scEnv = 0.0f;
        this.send.clear();
        this.decor.clear();
        this.directLows.clear();
        this.roomLows.clear();
        this.antiDenormal = 1.0E-18f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final float getDryLevel() {
        float[] fArr = this.cur;
        return fArr[6] * fArr[11];
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void glideBegins(float f) {
        boolean z = (this.preSizeA == this.preSizeB && this.preImmA == this.preImmB) ? false : true;
        for (int i = 0; i < 16; i++) {
            if (this.combSizeA[i] != this.combSizeB[i]) {
                z = true;
            }
        }
        for (int i2 = 0; i2 < 8; i2++) {
            if (this.allpassSizeA[i2] != this.allpassSizeB[i2]) {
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
        for (int i = 0; i < 16; i++) {
            this.combSizeA[i] = this.combSizeB[i];
        }
        for (int i2 = 0; i2 < 8; i2++) {
            this.allpassSizeA[i2] = this.allpassSizeB[i2];
        }
        this.preSizeA = this.preSizeB;
        this.preImmA = this.preImmB;
        this.moving = false;
        this.cur[0] = 0.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void recompute() {
        float max = Math.max(this.sampleRate, 8000.0f);
        float f = (this.fade * 0.28f) + 0.7f;
        float[] fArr = this.tgt;
        fArr[1] = f;
        float f2 = this.dampSetting * 0.4f;
        fArr[2] = f2;
        float f3 = 1;
        fArr[3] = f3 - f2;
        fArr[7] = Math.min(1.0f, Math.max(5.0E-4f, f3 - ((float) Math.exp((Math.min(((float) Math.pow(25.0f, this.filter)) * 800.0f, max * 0.45f) * (-6.2831855f)) / max))));
        float sqrt = ((float) Math.sqrt(this.mix)) * 3.0f;
        float f4 = 2;
        float max2 = 1.0f / Math.max(0.5f, Math.min(1.0f, Math.min(1.0f, (float) Math.sqrt(Math.max(0.0f, (f3 - this.mix) * f4)))));
        float f5 = sqrt * max2;
        fArr[11] = Okio.headroom(((float) Math.sqrt(this.mix)) * max2);
        fArr[10] = 50.0f;
        fArr[12] = Okio.duckFloor(this.clarity * 10.0f);
        fArr[13] = this.width * 0.45f;
        this.scAttack = Okio.attack(max);
        this.scRelease = Okio.release(max);
        float f6 = this.bassDistance;
        float lim01 = Contexts.lim01(((Contexts.lim01(this.fade) * 0.5f) + 0.75f) * Contexts.lim01((this.size - 0.3f) / 0.6f));
        float amount = Contexts.amount(f6, lim01 * ((float) Math.sqrt(lim01)));
        int[] iArr = combTuning;
        Contexts.targets(fArr, 25, amount, ((-3) * Scale$$ExternalSyntheticOutline0.m$1(this.size, 1.25f, 0.35f, (iArr[7] + 23) / 44100.0f)) / ((float) Math.log10(Math.min(0.999f, (this.fade * 0.28f) + 0.7f))));
        Okio.sendTargets(fArr, 14, this.clarity, this.size, max, false, amount);
        float f7 = this.width;
        fArr[4] = ((f7 / f4) + 0.5f) * f5;
        fArr[5] = ((f3 - f7) / f4) * f5;
        fArr[6] = 1.0f;
        float f8 = this.size;
        float min = Math.min(1.0f, Math.max(0.0f, this.clarity) / 0.5f);
        if (f8 < 0.0f) {
            f8 = 0.0f;
        } else if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        int i = (int) (((f8 * 25.0f) + 15.0f) * min * 0.001f * max);
        this.preImmB = Math.max(0, Math.min(this.preCap - 1, i));
        this.preSizeB = Math.max(1, Math.min(this.preCap - 1, Math.max((int) (this.preDelay * 0.2f * max), i)));
        float f9 = this.preDelayMix;
        fArr[8] = f9;
        fArr[9] = f3 - f9;
        float max3 = (Math.max(this.sampleRate, 8000.0f) / 44100.0f) * ((this.size * 1.25f) + 0.35f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = i2 == 0 ? 0 : 23;
            for (int i4 = 0; i4 < 8; i4++) {
                this.combSizeB[(i2 * 8) + i4] = Math.max(1, Math.min(this.combCap - 1, (int) ((iArr[i4] + i3) * max3)));
            }
            for (int i5 = 0; i5 < 4; i5++) {
                this.allpassSizeB[(i2 * 4) + i5] = Math.max(1, Math.min(this.allpassCap - 1, (int) ((allpassTuning[i5] + i3) * max3)));
            }
            i2++;
        }
        fArr[0] = 0.0f;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final void render(int i, int i2, float[] fArr, float[] fArr2) {
        RoomLows roomLows;
        float f;
        float f2;
        float f3;
        float[] l = fArr;
        float[] r = fArr2;
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        float[] fArr3 = this.combs;
        int i3 = this.combCap;
        int i4 = this.combMask;
        float[] fArr4 = this.allpasses;
        int i5 = this.allpassCap;
        int i6 = this.allpassMask;
        float[] fArr5 = this.preL;
        float[] fArr6 = this.preR;
        int i7 = this.preMask;
        int i8 = this.preSizeA;
        int i9 = this.preSizeB;
        float f4 = this.scHPCoef;
        float f5 = this.scLPCoef;
        float f6 = this.scAttack;
        float f7 = this.scRelease;
        boolean z = this.glideLeft > 0;
        boolean z2 = z && this.moving;
        float[] fArr7 = this.inc;
        ClaritySend claritySend = this.send;
        float[] fArr8 = this.cur;
        float f8 = f4;
        claritySend.run(fArr, fArr2, i, i2, fArr8, fArr7, 14, z);
        float[] fArr9 = claritySend.outL;
        float[] fArr10 = claritySend.outR;
        int i10 = this.preImmA;
        int i11 = this.preImmB;
        float f9 = fArr8[25];
        float f10 = fArr7[25];
        DirectLows directLows = this.directLows;
        directLows.run(fArr, fArr2, i, i2, fArr8, fArr7, 25, z);
        float[] fArr11 = directLows.outL;
        float[] fArr12 = directLows.outR;
        float f11 = fArr8[28];
        float f12 = fArr8[29];
        float f13 = fArr8[30];
        float f14 = fArr7[28];
        float f15 = fArr7[29];
        float f16 = fArr7[30];
        float f17 = fArr8[0];
        float f18 = fArr8[1];
        float f19 = fArr8[2];
        float f20 = fArr8[3];
        float f21 = fArr8[4];
        float f22 = fArr8[5];
        float f23 = fArr8[6];
        float f24 = fArr8[7];
        float f25 = fArr8[8];
        float f26 = fArr8[9];
        float f27 = fArr8[10];
        float f28 = fArr8[11];
        float f29 = fArr8[12];
        float f30 = fArr8[13];
        float f31 = fArr7[12];
        float f32 = fArr7[13];
        float f33 = fArr7[0];
        float f34 = fArr7[1];
        float f35 = fArr7[2];
        float f36 = fArr7[3];
        float f37 = fArr7[4];
        float f38 = fArr7[5];
        float f39 = fArr7[6];
        float f40 = fArr7[7];
        float f41 = fArr7[8];
        float f42 = fArr7[9];
        float f43 = fArr7[10];
        float f44 = fArr7[11];
        int i12 = this.write;
        float f45 = this.filtL;
        float f46 = this.filtR;
        float f47 = this.scHP;
        float f48 = this.scLP;
        float f49 = this.scEnv;
        int i13 = i + i2;
        int i14 = i;
        float f50 = f11;
        int i15 = i12;
        float f51 = f28;
        float f52 = f25;
        float f53 = f22;
        float f54 = f19;
        float f55 = f9;
        float f56 = f12;
        float f57 = this.antiDenormal;
        float f58 = f30;
        float f59 = f27;
        float f60 = f24;
        float f61 = f21;
        float f62 = f18;
        float f63 = f13;
        float f64 = f46;
        float f65 = f47;
        float f66 = f29;
        float f67 = f26;
        float f68 = f23;
        float f69 = f20;
        float f70 = f17;
        float f71 = f45;
        while (true) {
            roomLows = this.roomLows;
            if (i14 >= i13) {
                break;
            }
            float f72 = l[i14];
            float f73 = r[i14];
            if (z) {
                f70 += f33;
                f62 += f34;
                f54 += f35;
                f69 += f36;
                f61 += f37;
                f53 += f38;
                f68 += f39;
                f60 += f40;
                f52 += f41;
                f67 += f42;
                f59 += f43;
                f51 += f44;
                f66 += f31;
                f58 += f32;
                f50 += f14;
                f56 += f15;
                f63 += f16;
                f55 += f10;
            }
            int i16 = i13;
            float f74 = f14;
            float f75 = f70;
            float f76 = f68;
            float f77 = f60;
            float f78 = f51;
            int i17 = i15 & i7;
            int i18 = i14 - i;
            fArr5[i17] = fArr9[i18];
            fArr6[i17] = fArr10[i18];
            int i19 = (i15 - i8) & i7;
            float[] fArr13 = fArr10;
            float f79 = fArr5[i19];
            int i20 = i14;
            float f80 = fArr6[i19];
            if (z2) {
                int i21 = (i15 - i9) & i7;
                f = f76;
                f79 = Scale$$ExternalSyntheticOutline0.m(fArr5[i21], f79, f75, f79);
                f80 = Scale$$ExternalSyntheticOutline0.m(fArr6[i21], f80, f75, f80);
            } else {
                f = f76;
            }
            int i22 = (i15 - i10) & i7;
            float f81 = fArr5[i22];
            float f82 = fArr6[i22];
            if (z2) {
                int i23 = (i15 - i11) & i7;
                f2 = f50;
                f81 = Scale$$ExternalSyntheticOutline0.m(fArr5[i23], f81, f75, f81);
                f82 = Scale$$ExternalSyntheticOutline0.m(fArr6[i23], f82, f75, f82);
            } else {
                f2 = f50;
            }
            float f83 = -f57;
            float f84 = (((f81 * f67) + (f79 * f52) + (f82 * f67) + (f80 * f52)) * 0.015f) + f83;
            int i24 = i15 & i4;
            int i25 = 0;
            float f85 = 0.0f;
            float f86 = 0.0f;
            for (int i26 = 8; i25 < i26; i26 = 8) {
                int i27 = i25 * i3;
                int[] iArr = this.combSizeA;
                float f87 = f83;
                float f88 = fArr3[i27 + ((i15 - iArr[i25]) & i4)];
                RoomLows roomLows2 = roomLows;
                int[] iArr2 = this.combSizeB;
                if (z2) {
                    f3 = f65;
                    f88 = Scale$$ExternalSyntheticOutline0.m(fArr3[i27 + ((i15 - iArr2[i25]) & i4)], f88, f75, f88);
                } else {
                    f3 = f65;
                }
                float f89 = f64;
                float[] fArr14 = this.combStore;
                float f90 = (fArr14[i25] * f54) + (f88 * f69);
                fArr14[i25] = f90;
                fArr3[i27 + i24] = (f90 * f62) + f84;
                f85 += f88;
                int i28 = i25 + 8;
                int i29 = i28 * i3;
                float f91 = fArr3[((i15 - iArr[i28]) & i4) + i29];
                if (z2) {
                    f91 = Scale$$ExternalSyntheticOutline0.m(fArr3[((i15 - iArr2[i28]) & i4) + i29], f91, f75, f91);
                }
                float f92 = (fArr14[i28] * f54) + (f91 * f69);
                fArr14[i28] = f92;
                fArr3[i29 + i24] = (f92 * f62) + f84;
                f86 += f91;
                i25++;
                f64 = f89;
                f65 = f3;
                f83 = f87;
                roomLows = roomLows2;
            }
            RoomLows roomLows3 = roomLows;
            float f93 = f65;
            float f94 = f83;
            float f95 = f64;
            int i30 = i15 & i6;
            int i31 = 0;
            float f96 = f85;
            float f97 = f86;
            while (i31 < 4) {
                int i32 = i31 * i5;
                int[] iArr3 = this.allpassSizeA;
                float f98 = fArr4[((i15 - iArr3[i31]) & i6) + i32];
                int[] iArr4 = this.allpassSizeB;
                if (z2) {
                    f98 = Scale$$ExternalSyntheticOutline0.m(fArr4[i32 + ((i15 - iArr4[i31]) & i6)], f98, f75, f98);
                }
                float f99 = (-f96) + f98;
                fArr4[i32 + i30] = (f98 * 0.5f) + f96;
                int i33 = i31 + 4;
                int i34 = i33 * i5;
                float f100 = fArr4[((i15 - iArr3[i33]) & i6) + i34];
                if (z2) {
                    f100 = Scale$$ExternalSyntheticOutline0.m(fArr4[((i15 - iArr4[i33]) & i6) + i34], f100, f75, f100);
                }
                fArr4[i34 + i30] = (f100 * 0.5f) + f97;
                i31++;
                f97 = (-f97) + f100;
                f96 = f99;
            }
            i15++;
            f71 = Scale$$ExternalSyntheticOutline0.m(f96, f71, f77, f71);
            float m = Scale$$ExternalSyntheticOutline0.m(f97, f95, f77, f95);
            float f101 = (f72 + f73) * 0.5f;
            float f102 = f8;
            float m2 = Scale$$ExternalSyntheticOutline0.m(f101, f93, f102, f93);
            float f103 = (((f101 - m2) - f48) * f5) + f48;
            float f104 = f103 < 0.0f ? -f103 : f103;
            f49 = ((f104 - f49) * (f104 > f49 ? f6 : f7)) + f49;
            float f105 = f59 * f49;
            float f106 = 1;
            float f107 = ((f66 * f105) + f106) / (f106 + f105);
            float f108 = (m * f53) + (f71 * f61);
            float f109 = (f71 * f53) + (m * f61);
            float next = this.decor.next((f108 + f109) * 0.5f) * f58;
            roomLows3.next(f108 + next, f109 - next, f107, f55, f2, f56, f63);
            float f110 = f;
            fArr[i20] = Scale$$ExternalSyntheticOutline0.m$1(fArr11[i18], f110, roomLows3.outL, f78);
            f60 = f77;
            fArr2[i20] = Scale$$ExternalSyntheticOutline0.m$1(fArr12[i18], f110, roomLows3.outR, f78);
            r = fArr2;
            f48 = f103;
            f70 = f75;
            f8 = f102;
            f65 = m2;
            f51 = f78;
            f68 = f110;
            f14 = f74;
            fArr10 = fArr13;
            f57 = f94;
            i13 = i16;
            l = fArr;
            f64 = m;
            i14 = i20 + 1;
            f50 = f2;
        }
        float f111 = f64;
        float f112 = f65;
        if (z) {
            fArr8[0] = f70;
            fArr8[1] = f62;
            fArr8[2] = f54;
            fArr8[3] = f69;
            fArr8[4] = f61;
            fArr8[5] = f53;
            fArr8[6] = f68;
            fArr8[7] = f60;
            fArr8[8] = f52;
            fArr8[9] = f67;
            fArr8[10] = f59;
            fArr8[11] = f51;
            fArr8[12] = f66;
            fArr8[13] = f58;
            fArr8[28] = f50;
            fArr8[29] = f56;
            fArr8[30] = f63;
        }
        roomLows.tidy();
        this.write = i15;
        this.filtL = settle(f71);
        this.filtR = settle(f111);
        this.scHP = settle(f112);
        this.scLP = settle(f48);
        this.scEnv = settle(f49);
        this.antiDenormal = f57;
    }

    @Override // com.sonora.player.audio.dsp.GlidingUnit
    public final int runLength(int i) {
        if (i > 1024) {
            return 1024;
        }
        return i;
    }
}
