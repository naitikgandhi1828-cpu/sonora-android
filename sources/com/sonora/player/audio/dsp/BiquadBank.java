package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.settings.EQBandType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BiquadBank {
    public final int bands;
    public final float[] bw;
    public int channels;
    public final double[] coef;
    public final double[] coefEnd;
    public final double[] coefInc;
    public final float[] endBw;
    public final float[] endF;
    public final float[] endG;
    public final float[] f;
    public final float[] g;
    public int liveCount;
    public double[] memory;
    public final double[] mix;
    public final double[] mixInc;
    public final int[] mixLeft;
    public final double[] mixTarget;
    public final boolean[] on;
    public double sampleRate;
    public final float[] startBw;
    public final float[] startF;
    public final float[] startG;
    public int stepCount;
    public final int[] stepLeft;
    public int stepSamples;
    public final int[] stepsDone;
    public final EQBandType[] type;
    public final float[] wantBw;
    public final float[] wantF;
    public final float[] wantG;
    public final boolean[] wantOn;
    public final EQBandType[] wantType;

    public BiquadBank(int i) {
        this.bands = i;
        this.wantOn = new boolean[i];
        EQBandType[] eQBandTypeArr = new EQBandType[i];
        for (int i2 = 0; i2 < i; i2++) {
            eQBandTypeArr[i2] = EQBandType.parametric;
        }
        this.wantType = eQBandTypeArr;
        int i3 = this.bands;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[i4] = 1000.0f;
        }
        this.wantF = fArr;
        int i5 = this.bands;
        float[] fArr2 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr2[i6] = 1.0f;
        }
        this.wantBw = fArr2;
        int i7 = this.bands;
        this.wantG = new float[i7];
        this.on = new boolean[i7];
        EQBandType[] eQBandTypeArr2 = new EQBandType[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            eQBandTypeArr2[i8] = EQBandType.parametric;
        }
        this.type = eQBandTypeArr2;
        int i9 = this.bands;
        float[] fArr3 = new float[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            fArr3[i10] = 1000.0f;
        }
        this.f = fArr3;
        int i11 = this.bands;
        float[] fArr4 = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr4[i12] = 1.0f;
        }
        this.bw = fArr4;
        int i13 = this.bands;
        this.g = new float[i13];
        float[] fArr5 = new float[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr5[i14] = 1000.0f;
        }
        this.startF = fArr5;
        int i15 = this.bands;
        float[] fArr6 = new float[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            fArr6[i16] = 1.0f;
        }
        this.startBw = fArr6;
        int i17 = this.bands;
        this.startG = new float[i17];
        float[] fArr7 = new float[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            fArr7[i18] = 1000.0f;
        }
        this.endF = fArr7;
        int i19 = this.bands;
        float[] fArr8 = new float[i19];
        for (int i20 = 0; i20 < i19; i20++) {
            fArr8[i20] = 1.0f;
        }
        this.endBw = fArr8;
        int i21 = this.bands;
        this.endG = new float[i21];
        this.stepsDone = new int[i21];
        this.stepLeft = new int[i21];
        int i22 = i21 * 5;
        this.coef = new double[i22];
        this.coefInc = new double[i22];
        this.coefEnd = new double[i22];
        double[] dArr = new double[i21];
        for (int i23 = 0; i23 < i21; i23++) {
            dArr[i23] = 1.0d;
        }
        this.mix = dArr;
        int i24 = this.bands;
        this.mixInc = new double[i24];
        double[] dArr2 = new double[i24];
        for (int i25 = 0; i25 < i24; i25++) {
            dArr2[i25] = 1.0d;
        }
        this.mixTarget = dArr2;
        int i26 = this.bands;
        this.mixLeft = new int[i26];
        this.memory = new double[0];
        this.sampleRate = 48000.0d;
        this.stepSamples = 32;
        this.stepCount = 45;
        for (int i27 = 0; i27 < i26; i27++) {
            this.coef[i27 * 5] = 1.0d;
        }
    }

    public static float clamp(float f, float f2, float f3) {
        return f >= f2 ? f <= f3 ? f : f3 : f < f2 ? f2 : f;
    }

    public final void beginStep(int i) {
        int i2 = i * 5;
        int i3 = this.stepsDone[i] + 1;
        int i4 = this.stepCount;
        float[] fArr = this.endG;
        float[] fArr2 = this.endBw;
        float[] fArr3 = this.endF;
        float[] fArr4 = this.g;
        float[] fArr5 = this.bw;
        float[] fArr6 = this.f;
        if (i3 >= i4) {
            fArr6[i] = fArr3[i];
            fArr5[i] = fArr2[i];
            fArr4[i] = fArr[i];
        } else {
            float f = i3 / i4;
            float[] fArr7 = this.startF;
            fArr6[i] = (float) Math.exp(Scale$$ExternalSyntheticOutline0.m((float) Math.log(fArr3[i]), (float) Math.log(fArr7[i]), f, (float) Math.log(fArr7[i])));
            float f2 = this.startBw[i];
            fArr5[i] = Scale$$ExternalSyntheticOutline0.m(fArr2[i], f2, f, f2);
            float f3 = this.startG[i];
            fArr4[i] = Scale$$ExternalSyntheticOutline0.m(fArr[i], f3, f, f3);
        }
        boolean design$app_release = EqResponse.design$app_release(this.type[i], fArr6[i], fArr5[i], fArr4[i], this.sampleRate, this.coefEnd, i2);
        double[] dArr = this.coef;
        double[] dArr2 = this.coefEnd;
        if (!design$app_release) {
            for (int i5 = 0; i5 < 5; i5++) {
                int i6 = i2 + i5;
                dArr2[i6] = dArr[i6];
            }
        }
        double d = 1.0d / this.stepSamples;
        for (int i7 = 0; i7 < 5; i7++) {
            int i8 = i2 + i7;
            this.coefInc[i8] = (dArr2[i8] - dArr[i8]) * d;
        }
        this.stepLeft[i] = this.stepSamples;
    }

    public final void clear() {
        double[] dArr = this.memory;
        int length = dArr.length;
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        Arrays.fill(dArr, 0, length, 0.0d);
    }

    public final void configure(int i, int i2) {
        if (i2 != this.channels) {
            this.channels = i2;
            this.memory = new double[this.bands * i2 * 4];
        }
        this.sampleRate = i;
        int max = Math.max(8, i / 1500);
        this.stepSamples = max;
        this.stepCount = Math.max(1, ((int) (i * 0.03f)) / max);
        clear();
    }

    public final void fadeTo(double d, int i) {
        double[] dArr = this.mixTarget;
        if (dArr[i] == d) {
            return;
        }
        dArr[i] = d;
        int i2 = this.stepSamples * this.stepCount;
        this.mixInc[i] = (d - this.mix[i]) / i2;
        this.mixLeft[i] = i2;
    }

    public final void forget(int i) {
        int i2 = this.channels;
        int i3 = i * i2 * 4;
        int min = Math.min(this.memory.length, (i2 * 4) + i3);
        while (i3 < min) {
            this.memory[i3] = 0.0d;
            i3++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x033b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void process(float[][] fArr, int i, int i2) {
        double[] dArr;
        int i3;
        boolean[] zArr;
        int[] iArr;
        int i4;
        int[] iArr2;
        int i5;
        double[] dArr2;
        double[] dArr3;
        double[] dArr4;
        int i6;
        int i7;
        BiquadBank biquadBank;
        int i8;
        BiquadBank biquadBank2 = this;
        float[][] ch = fArr;
        int i9 = i2;
        Intrinsics.checkNotNullParameter(ch, "ch");
        if (biquadBank2.liveCount == 0) {
            return;
        }
        int min = Math.min(i, biquadBank2.channels);
        int i10 = 0;
        while (i10 < biquadBank2.bands) {
            int i11 = 0;
            while (i11 < i9) {
                boolean[] zArr2 = biquadBank2.on;
                if (zArr2[i10]) {
                    int i12 = i9 - i11;
                    int[] iArr3 = biquadBank2.stepLeft;
                    int i13 = iArr3[i10];
                    int[] iArr4 = biquadBank2.mixLeft;
                    int i14 = iArr4[i10];
                    if (i13 > 0 && i13 < i12) {
                        i12 = i13;
                    }
                    if (i14 > 0 && i14 < i12) {
                        i12 = i14;
                    }
                    double[] dArr5 = biquadBank2.mixInc;
                    double[] dArr6 = biquadBank2.coefInc;
                    double[] dArr7 = biquadBank2.mix;
                    double[] dArr8 = biquadBank2.coef;
                    if (i13 > 0 || i14 > 0 || dArr7[i10] != 1.0d) {
                        dArr = dArr8;
                        i3 = i11;
                        zArr = zArr2;
                        iArr = iArr3;
                        i4 = i13;
                        iArr2 = iArr4;
                        i5 = i14;
                        dArr2 = dArr7;
                        int i15 = i10 * 5;
                        double d = dArr6[i15];
                        int i16 = i15 + 1;
                        double d2 = dArr6[i16];
                        int i17 = i15 + 2;
                        double d3 = dArr6[i17];
                        int i18 = i15 + 3;
                        double d4 = dArr6[i18];
                        int i19 = i15 + 4;
                        double d5 = dArr6[i19];
                        double d6 = dArr5[i10];
                        double d7 = dArr[i15];
                        double d8 = dArr[i16];
                        double d9 = dArr[i17];
                        double d10 = dArr[i18];
                        double d11 = dArr[i19];
                        double d12 = dArr2[i10];
                        dArr3 = dArr5;
                        double[] dArr9 = biquadBank2.memory;
                        dArr4 = dArr6;
                        int i20 = i3 + i12;
                        i6 = i12;
                        int i21 = min;
                        int i22 = 0;
                        while (i22 < i21) {
                            float[] fArr2 = fArr[i22];
                            int i23 = i21;
                            int i24 = ((biquadBank2.channels * i10) + i22) * 4;
                            double d13 = dArr9[i24];
                            int i25 = i24 + 1;
                            double d14 = dArr9[i25];
                            int i26 = i24 + 2;
                            double d15 = dArr9[i26];
                            int i27 = i24 + 3;
                            double d16 = dArr9[i27];
                            double d17 = dArr[i15];
                            double d18 = dArr[i16];
                            double d19 = dArr[i17];
                            double d20 = dArr[i18];
                            double d21 = dArr[i19];
                            double d22 = dArr2[i10];
                            int i28 = i3;
                            d7 = d17;
                            double d23 = d16;
                            double d24 = d15;
                            double d25 = d14;
                            double d26 = d13;
                            while (i28 < i20) {
                                d7 += d;
                                d18 += d2;
                                d19 += d3;
                                d20 += d4;
                                d21 += d5;
                                d22 += d6;
                                double d27 = d;
                                double d28 = fArr2[i28];
                                double d29 = (((d25 * d19) + ((d18 * d26) + (d7 * d28))) - (d20 * d24)) - (d23 * d21);
                                fArr2[i28] = (float) (((d29 - d28) * d22) + d28);
                                i28++;
                                d23 = d24;
                                d2 = d2;
                                d24 = d29;
                                d25 = d26;
                                d26 = d28;
                                d = d27;
                            }
                            double d30 = d;
                            double d31 = d2;
                            if (d24 > -1.0E-30d && d24 < 1.0E-30d) {
                                d24 = 0.0d;
                            }
                            if (d23 > -1.0E-30d && d23 < 1.0E-30d) {
                                d23 = 0.0d;
                            }
                            dArr9[i24] = d26;
                            dArr9[i25] = d25;
                            dArr9[i26] = d24;
                            dArr9[i27] = d23;
                            i22++;
                            biquadBank2 = this;
                            i21 = i23;
                            d8 = d18;
                            d9 = d19;
                            d10 = d20;
                            d11 = d21;
                            d12 = d22;
                            d = d30;
                            d2 = d31;
                        }
                        i7 = i21;
                        dArr[i15] = d7;
                        dArr[i16] = d8;
                        dArr[i17] = d9;
                        dArr[i18] = d10;
                        dArr[i19] = d11;
                        dArr2[i10] = d12;
                    } else {
                        if (min == 2) {
                            float[] fArr3 = ch[0];
                            float[] fArr4 = ch[1];
                            int i29 = i10 * 5;
                            double d32 = dArr8[i29];
                            double d33 = dArr8[i29 + 1];
                            double d34 = dArr8[i29 + 2];
                            double d35 = dArr8[i29 + 3];
                            double d36 = dArr8[i29 + 4];
                            double[] dArr10 = biquadBank2.memory;
                            int i30 = i10 * 8;
                            double d37 = dArr10[i30];
                            int i31 = i30 + 1;
                            double d38 = dArr10[i31];
                            int i32 = i30 + 2;
                            double d39 = dArr10[i32];
                            int i33 = i30 + 3;
                            double d40 = dArr10[i33];
                            int i34 = i30 + 4;
                            double d41 = dArr10[i34];
                            int i35 = i30 + 5;
                            double d42 = dArr10[i35];
                            int i36 = i30 + 6;
                            double d43 = dArr10[i36];
                            int i37 = i30 + 7;
                            double d44 = dArr10[i37];
                            iArr2 = iArr4;
                            int i38 = i11 + i12;
                            zArr = zArr2;
                            int i39 = i11;
                            while (i39 < i38) {
                                int i40 = i38;
                                double d45 = fArr3[i39];
                                int[] iArr5 = iArr3;
                                double d46 = fArr4[i39];
                                double d47 = (((d38 * d34) + ((d33 * d37) + (d32 * d45))) - (d35 * d39)) - (d40 * d36);
                                double d48 = (((d42 * d34) + ((d33 * d41) + (d32 * d46))) - (d35 * d43)) - (d44 * d36);
                                fArr3[i39] = (float) d47;
                                fArr4[i39] = (float) d48;
                                i39++;
                                d38 = d37;
                                d40 = d39;
                                d42 = d41;
                                d44 = d43;
                                d37 = d45;
                                d41 = d46;
                                dArr7 = dArr7;
                                d43 = d48;
                                d39 = d47;
                                i38 = i40;
                                i14 = i14;
                                iArr3 = iArr5;
                                i13 = i13;
                            }
                            iArr = iArr3;
                            i4 = i13;
                            i5 = i14;
                            dArr2 = dArr7;
                            if (d39 > -1.0E-30d && d39 < 1.0E-30d) {
                                d39 = 0.0d;
                            }
                            if (d40 > -1.0E-30d && d40 < 1.0E-30d) {
                                d40 = 0.0d;
                            }
                            if (d43 > -1.0E-30d && d43 < 1.0E-30d) {
                                d43 = 0.0d;
                            }
                            if (d44 > -1.0E-30d && d44 < 1.0E-30d) {
                                d44 = 0.0d;
                            }
                            dArr10[i30] = d37;
                            dArr10[i31] = d38;
                            dArr10[i32] = d39;
                            dArr10[i33] = d40;
                            dArr10[i34] = d41;
                            dArr10[i35] = d42;
                            dArr10[i36] = d43;
                            dArr10[i37] = d44;
                            i7 = min;
                            dArr = dArr8;
                            i3 = i11;
                        } else {
                            zArr = zArr2;
                            iArr = iArr3;
                            i4 = i13;
                            iArr2 = iArr4;
                            i5 = i14;
                            dArr2 = dArr7;
                            int i41 = 0;
                            while (i41 < min) {
                                float[] fArr5 = ch[i41];
                                int i42 = i10 * 5;
                                double d49 = dArr8[i42];
                                double d50 = dArr8[i42 + 1];
                                double d51 = dArr8[i42 + 2];
                                double d52 = dArr8[i42 + 3];
                                double d53 = dArr8[i42 + 4];
                                double[] dArr11 = biquadBank2.memory;
                                int i43 = ((biquadBank2.channels * i10) + i41) * 4;
                                double d54 = dArr11[i43];
                                int i44 = i43 + 1;
                                double d55 = dArr11[i44];
                                int i45 = i43 + 2;
                                double d56 = dArr11[i45];
                                int i46 = i43 + 3;
                                double d57 = dArr11[i46];
                                int i47 = min;
                                int i48 = i11 + i12;
                                int i49 = i11;
                                while (i11 < i48) {
                                    int i50 = i48;
                                    double d58 = fArr5[i11];
                                    double d59 = (((d55 * d51) + ((d50 * d54) + (d49 * d58))) - (d52 * d56)) - (d57 * d53);
                                    fArr5[i11] = (float) d59;
                                    i11++;
                                    d55 = d54;
                                    d57 = d56;
                                    d54 = d58;
                                    d49 = d49;
                                    d56 = d59;
                                    i48 = i50;
                                    dArr8 = dArr8;
                                }
                                double[] dArr12 = dArr8;
                                if (d56 > -1.0E-30d && d56 < 1.0E-30d) {
                                    d56 = 0.0d;
                                }
                                if (d57 > -1.0E-30d && d57 < 1.0E-30d) {
                                    d57 = 0.0d;
                                }
                                dArr11[i43] = d54;
                                dArr11[i44] = d55;
                                dArr11[i45] = d56;
                                dArr11[i46] = d57;
                                i41++;
                                ch = fArr;
                                min = i47;
                                i11 = i49;
                                dArr8 = dArr12;
                            }
                            dArr = dArr8;
                            i3 = i11;
                            i7 = min;
                        }
                        i6 = i12;
                        dArr3 = dArr5;
                        dArr4 = dArr6;
                    }
                    i11 = i3 + i6;
                    if (i4 > 0) {
                        int i51 = i4 - i6;
                        iArr[i10] = i51;
                        if (i51 == 0) {
                            int i52 = i10 * 5;
                            for (int i53 = 0; i53 < 5; i53++) {
                                int i54 = i52 + i53;
                                dArr[i54] = this.coefEnd[i54];
                                dArr4[i54] = 0.0d;
                            }
                            biquadBank = this;
                            int[] iArr6 = biquadBank.stepsDone;
                            int i55 = iArr6[i10] + 1;
                            iArr6[i10] = i55;
                            if (i55 < biquadBank.stepCount) {
                                biquadBank.beginStep(i10);
                            } else {
                                iArr[i10] = 0;
                            }
                            if (i5 > 0 && zArr[i10]) {
                                i8 = i5 - i6;
                                iArr2[i10] = i8;
                                if (i8 != 0) {
                                    dArr2[i10] = biquadBank.mixTarget[i10];
                                    dArr3[i10] = 0.0d;
                                    biquadBank.steer(i10);
                                }
                            }
                            ch = fArr;
                            i9 = i2;
                            biquadBank2 = biquadBank;
                            min = i7;
                        }
                    }
                    biquadBank = this;
                    if (i5 > 0) {
                        i8 = i5 - i6;
                        iArr2[i10] = i8;
                        if (i8 != 0) {
                        }
                    }
                    ch = fArr;
                    i9 = i2;
                    biquadBank2 = biquadBank;
                    min = i7;
                }
            }
            i10++;
            ch = fArr;
            i9 = i2;
            biquadBank2 = biquadBank2;
            min = min;
        }
    }

    public final void setBand(int i, EQBandType kind, float f, float f2, float f3, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        float clamp = clamp(f, 20.0f, 20000.0f);
        float clamp2 = clamp(f2, 0.05f, 5.0f);
        float clamp3 = kind.getUsesGain() ? clamp(f3, -24.0f, 24.0f) : 0.0f;
        boolean z2 = clamp == clamp && clamp2 == clamp2 && clamp3 == clamp3 && !(kind.getUsesGain() && clamp3 == 0.0f);
        boolean[] zArr = this.wantOn;
        float[] fArr = this.wantG;
        float[] fArr2 = this.wantBw;
        float[] fArr3 = this.wantF;
        EQBandType[] eQBandTypeArr = this.wantType;
        if (!z && z2 == zArr[i]) {
            if (!z2) {
                return;
            }
            if (eQBandTypeArr[i] == kind && fArr3[i] == clamp && fArr2[i] == clamp2 && fArr[i] == clamp3) {
                return;
            }
        }
        zArr[i] = z2;
        if (z2) {
            eQBandTypeArr[i] = kind;
            fArr3[i] = clamp;
            fArr2[i] = clamp2;
            fArr[i] = clamp3;
        }
        if (z) {
            snapTo(i);
        } else {
            steer(i);
        }
    }

    public final void setIdentity(int i, boolean z) {
        boolean[] zArr = this.wantOn;
        if (zArr[i] || z) {
            zArr[i] = false;
            if (z) {
                snapTo(i);
            } else {
                steer(i);
            }
        }
    }

    public final void snapTo(int i) {
        int i2 = i * 5;
        boolean z = this.wantOn[i];
        float[] fArr = this.g;
        float[] fArr2 = this.bw;
        float[] fArr3 = this.f;
        if (z) {
            EQBandType eQBandType = this.wantType[i];
            this.type[i] = eQBandType;
            fArr3[i] = this.wantF[i];
            fArr2[i] = this.wantBw[i];
            float f = this.wantG[i];
            fArr[i] = f;
            z = EqResponse.design$app_release(eQBandType, fArr3[i], fArr2[i], f, this.sampleRate, this.coef, i2);
        }
        double[] dArr = this.coef;
        if (!z) {
            dArr[i2] = 1.0d;
            dArr[i2 + 1] = 0.0d;
            dArr[i2 + 2] = 0.0d;
            dArr[i2 + 3] = 0.0d;
            dArr[i2 + 4] = 0.0d;
        }
        this.endF[i] = fArr3[i];
        this.endBw[i] = fArr2[i];
        this.endG[i] = fArr[i];
        for (int i3 = 0; i3 < 5; i3++) {
            int i4 = i2 + i3;
            this.coefInc[i4] = 0.0d;
            this.coefEnd[i4] = dArr[i4];
        }
        this.stepLeft[i] = 0;
        this.mix[i] = 1.0d;
        this.mixTarget[i] = 1.0d;
        this.mixInc[i] = 0.0d;
        this.mixLeft[i] = 0;
        boolean[] zArr = this.on;
        if (z != zArr[i]) {
            zArr[i] = z;
            this.liveCount += z ? 1 : -1;
        }
        forget(i);
    }

    public final void steer(int i) {
        boolean[] zArr = this.on;
        boolean z = zArr[i];
        boolean[] zArr2 = this.wantOn;
        double[] dArr = this.coefInc;
        double[] dArr2 = this.coef;
        int[] iArr = this.stepLeft;
        double[] dArr3 = this.mix;
        int[] iArr2 = this.mixLeft;
        float[] fArr = this.g;
        float[] fArr2 = this.bw;
        float[] fArr3 = this.f;
        float[] fArr4 = this.endBw;
        float[] fArr5 = this.endG;
        float[] fArr6 = this.endF;
        float[] fArr7 = this.wantG;
        float[] fArr8 = this.wantBw;
        float[] fArr9 = this.wantF;
        EQBandType[] eQBandTypeArr = this.type;
        EQBandType[] eQBandTypeArr2 = this.wantType;
        if (z) {
            if (zArr2[i] && eQBandTypeArr2[i] == eQBandTypeArr[i]) {
                fadeTo(1.0d, i);
                float f = fArr9[i];
                float f2 = fArr8[i];
                float f3 = fArr7[i];
                if (fArr6[i] == f && fArr4[i] == f2 && fArr5[i] == f3) {
                    return;
                }
                this.startF[i] = fArr3[i];
                this.startBw[i] = fArr2[i];
                this.startG[i] = fArr[i];
                fArr6[i] = f;
                fArr4[i] = f2;
                fArr5[i] = f3;
                this.stepsDone[i] = 0;
                beginStep(i);
                return;
            }
            fadeTo(0.0d, i);
            if (iArr2[i] > 0 || dArr3[i] != 0.0d) {
                return;
            }
            int i2 = i * 5;
            zArr[i] = false;
            this.liveCount--;
            iArr[i] = 0;
            iArr2[i] = 0;
            dArr2[i2] = 1.0d;
            double d = 0.0d;
            dArr2[i2 + 1] = 0.0d;
            dArr2[i2 + 2] = 0.0d;
            dArr2[i2 + 3] = 0.0d;
            dArr2[i2 + 4] = 0.0d;
            int i3 = 0;
            int i4 = 5;
            while (i3 < i4) {
                dArr[i2 + i3] = d;
                i3++;
                i4 = 5;
                d = 0.0d;
            }
            forget(i);
        }
        if (zArr2[i]) {
            int i5 = i * 5;
            EQBandType eQBandType = eQBandTypeArr2[i];
            eQBandTypeArr[i] = eQBandType;
            fArr3[i] = fArr9[i];
            fArr2[i] = fArr8[i];
            float f4 = fArr7[i];
            fArr[i] = f4;
            if (!EqResponse.design$app_release(eQBandType, fArr3[i], fArr2[i], f4, this.sampleRate, this.coef, i5)) {
                dArr2[i5] = 1.0d;
                dArr2[i5 + 1] = 0.0d;
                dArr2[i5 + 2] = 0.0d;
                dArr2[i5 + 3] = 0.0d;
                dArr2[i5 + 4] = 0.0d;
                return;
            }
            double d2 = 0.0d;
            fArr6[i] = fArr3[i];
            fArr4[i] = fArr2[i];
            fArr5[i] = fArr[i];
            int i6 = 0;
            while (i6 < 5) {
                int i7 = i5 + i6;
                dArr[i7] = d2;
                this.coefEnd[i7] = dArr2[i7];
                i6++;
                d2 = 0.0d;
            }
            iArr[i] = 0;
            forget(i);
            zArr[i] = true;
            this.liveCount++;
            dArr3[i] = 0.0d;
            this.mixTarget[i] = 0.0d;
            this.mixInc[i] = 0.0d;
            iArr2[i] = 0;
            fadeTo(1.0d, i);
        }
    }
}
