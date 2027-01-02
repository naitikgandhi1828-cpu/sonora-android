package androidx.media3.common.audio;

import androidx.media3.common.util.Log;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Sonic {
    public double accumulatedSpeedAdjustmentError;
    public final int channelCount;
    public final short[] downSampleBuffer;
    public short[] inputBuffer;
    public int inputFrameCount;
    public final int inputSampleRateHz;
    public int maxDiff;
    public final int maxPeriod;
    public final int maxRequiredFrameCount;
    public int minDiff;
    public final int minPeriod;
    public int newRatePosition;
    public int oldRatePosition;
    public short[] outputBuffer;
    public int outputFrameCount;
    public final float pitch;
    public short[] pitchBuffer;
    public int pitchFrameCount;
    public int prevMinDiff;
    public int prevPeriod;
    public final float rate;
    public int remainingInputToCopyFrameCount;
    public final float speed;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.inputSampleRateHz = i;
        this.channelCount = i2;
        this.speed = f;
        this.pitch = f2;
        this.rate = i / i3;
        this.minPeriod = i / 400;
        int i4 = i / 65;
        this.maxPeriod = i4;
        int i5 = i4 * 2;
        this.maxRequiredFrameCount = i5;
        this.downSampleBuffer = new short[i5];
        this.inputBuffer = new short[i5 * i2];
        this.outputBuffer = new short[i5 * i2];
        this.pitchBuffer = new short[i5 * i2];
    }

    public static void overlapAdd(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    public final void copyToOutput(short[] sArr, int i, int i2) {
        short[] ensureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i2);
        this.outputBuffer = ensureSpaceForAdditionalFrames;
        int i3 = this.channelCount;
        System.arraycopy(sArr, i * i3, ensureSpaceForAdditionalFrames, this.outputFrameCount * i3, i3 * i2);
        this.outputFrameCount += i2;
    }

    public final void downSampleInput(short[] sArr, int i, int i2) {
        int i3 = this.maxRequiredFrameCount / i2;
        int i4 = this.channelCount;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.downSampleBuffer[i7] = (short) (i8 / i5);
        }
    }

    public final short[] ensureSpaceForAdditionalFrames(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.channelCount;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    public final int findPitchPeriodInRange(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.channelCount;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                i9 += Math.abs(sArr[i4 + i10] - sArr[(i4 + i2) + i10]);
            }
            if (i9 * i7 < i6 * i2) {
                i7 = i2;
                i6 = i9;
            }
            if (i9 * i5 > i8 * i2) {
                i5 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.minDiff = i6 / i7;
        this.maxDiff = i8 / i5;
        return i7;
    }

    public final void processStreamInput() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j;
        long j2;
        int i11 = this.outputFrameCount;
        float f = this.speed;
        float f2 = this.pitch;
        double d = f / f2;
        float f3 = this.rate * f2;
        int i12 = this.inputSampleRateHz;
        int i13 = this.channelCount;
        int i14 = 0;
        int i15 = 1;
        if (d > 1.00001d || d < 0.99999d) {
            int i16 = this.inputFrameCount;
            int i17 = this.maxRequiredFrameCount;
            if (i16 >= i17) {
                int i18 = 0;
                while (true) {
                    int i19 = this.remainingInputToCopyFrameCount;
                    if (i19 > 0) {
                        int min = Math.min(i17, i19);
                        copyToOutput(this.inputBuffer, i18, min);
                        this.remainingInputToCopyFrameCount -= min;
                        i18 += min;
                        i2 = i11;
                        i = i12;
                    } else {
                        short[] sArr = this.inputBuffer;
                        int i20 = i12 > 4000 ? i12 / 4000 : i15;
                        int i21 = this.maxPeriod;
                        int i22 = this.minPeriod;
                        if (i13 == i15 && i20 == i15) {
                            i3 = findPitchPeriodInRange(sArr, i18, i22, i21);
                            i2 = i11;
                            i = i12;
                        } else {
                            downSampleInput(sArr, i18, i20);
                            i = i12;
                            i2 = i11;
                            short[] sArr2 = this.downSampleBuffer;
                            int findPitchPeriodInRange = findPitchPeriodInRange(sArr2, 0, i22 / i20, i21 / i20);
                            if (i20 != 1) {
                                int i23 = findPitchPeriodInRange * i20;
                                int i24 = i20 * 4;
                                int i25 = i23 - i24;
                                int i26 = i23 + i24;
                                if (i25 >= i22) {
                                    i22 = i25;
                                }
                                if (i26 <= i21) {
                                    i21 = i26;
                                }
                                if (i13 == 1) {
                                    i3 = findPitchPeriodInRange(sArr, i18, i22, i21);
                                } else {
                                    downSampleInput(sArr, i18, 1);
                                    i3 = findPitchPeriodInRange(sArr2, 0, i22, i21);
                                }
                            } else {
                                i3 = findPitchPeriodInRange;
                            }
                        }
                        int i27 = this.minDiff;
                        int i28 = this.maxDiff;
                        if (i27 == 0 || (i4 = this.prevPeriod) == 0 || i28 > i27 * 3 || i27 * 2 <= this.prevMinDiff * 3) {
                            i4 = i3;
                        }
                        this.prevMinDiff = i27;
                        this.prevPeriod = i3;
                        if (d > 1.0d) {
                            short[] sArr3 = this.inputBuffer;
                            if (d >= 2.0d) {
                                double d2 = (i4 / (d - 1.0d)) + this.accumulatedSpeedAdjustmentError;
                                i6 = (int) Math.round(d2);
                                this.accumulatedSpeedAdjustmentError = d2 - i6;
                            } else {
                                double d3 = (((2.0d - d) * i4) / (d - 1.0d)) + this.accumulatedSpeedAdjustmentError;
                                int round = (int) Math.round(d3);
                                this.remainingInputToCopyFrameCount = round;
                                this.accumulatedSpeedAdjustmentError = d3 - round;
                                i6 = i4;
                            }
                            short[] ensureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i6);
                            this.outputBuffer = ensureSpaceForAdditionalFrames;
                            int i29 = i18;
                            overlapAdd(i6, this.channelCount, ensureSpaceForAdditionalFrames, this.outputFrameCount, sArr3, i29, sArr3, i18 + i4);
                            this.outputFrameCount += i6;
                            i18 = i4 + i6 + i29;
                        } else {
                            int i30 = i18;
                            short[] sArr4 = this.inputBuffer;
                            if (d < 0.5d) {
                                double d4 = ((i4 * d) / (1.0d - d)) + this.accumulatedSpeedAdjustmentError;
                                i5 = (int) Math.round(d4);
                                this.accumulatedSpeedAdjustmentError = d4 - i5;
                            } else {
                                double d5 = ((((2.0d * d) - 1.0d) * i4) / (1.0d - d)) + this.accumulatedSpeedAdjustmentError;
                                int round2 = (int) Math.round(d5);
                                this.remainingInputToCopyFrameCount = round2;
                                this.accumulatedSpeedAdjustmentError = d5 - round2;
                                i5 = i4;
                            }
                            int i31 = i4 + i5;
                            short[] ensureSpaceForAdditionalFrames2 = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i31);
                            this.outputBuffer = ensureSpaceForAdditionalFrames2;
                            System.arraycopy(sArr4, i30 * i13, ensureSpaceForAdditionalFrames2, this.outputFrameCount * i13, i4 * i13);
                            overlapAdd(i5, this.channelCount, this.outputBuffer, this.outputFrameCount + i4, sArr4, i30 + i4, sArr4, i30);
                            this.outputFrameCount += i31;
                            i18 = i30 + i5;
                        }
                    }
                    if (i18 + i17 > i16) {
                        break;
                    }
                    i12 = i;
                    i11 = i2;
                    i15 = 1;
                }
                int i32 = this.inputFrameCount - i18;
                short[] sArr5 = this.inputBuffer;
                System.arraycopy(sArr5, i18 * i13, sArr5, 0, i32 * i13);
                this.inputFrameCount = i32;
                if (f3 != 1.0f || this.outputFrameCount == (i7 = i2)) {
                }
                int i33 = i;
                long j3 = (long) (i33 / f3);
                long j4 = i33;
                while (j3 != 0 && j4 != 0 && j3 % 2 == 0 && j4 % 2 == 0) {
                    j3 /= 2;
                    j4 /= 2;
                }
                int i34 = this.outputFrameCount - i7;
                short[] ensureSpaceForAdditionalFrames3 = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, i34);
                this.pitchBuffer = ensureSpaceForAdditionalFrames3;
                System.arraycopy(this.outputBuffer, i7 * i13, ensureSpaceForAdditionalFrames3, this.pitchFrameCount * i13, i34 * i13);
                this.outputFrameCount = i7;
                this.pitchFrameCount += i34;
                int i35 = 0;
                while (true) {
                    i8 = this.pitchFrameCount;
                    i9 = i8 - 1;
                    if (i35 >= i9) {
                        break;
                    }
                    while (true) {
                        i10 = this.oldRatePosition + 1;
                        j = i10;
                        long j5 = j * j3;
                        j2 = this.newRatePosition;
                        if (j5 <= j2 * j4) {
                            break;
                        }
                        this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
                        int i36 = i14;
                        while (i36 < i13) {
                            short[] sArr6 = this.outputBuffer;
                            int i37 = (this.outputFrameCount * i13) + i36;
                            short[] sArr7 = this.pitchBuffer;
                            int i38 = (i35 * i13) + i36;
                            short s = sArr7[i38];
                            short s2 = sArr7[i38 + i13];
                            long j6 = this.newRatePosition * j4;
                            long j7 = j4;
                            long j8 = (r12 + 1) * j3;
                            long j9 = j8 - j6;
                            long j10 = j8 - (this.oldRatePosition * j3);
                            sArr6[i37] = (short) ((((j10 - j9) * s2) + (s * j9)) / j10);
                            i36++;
                            j4 = j7;
                        }
                        this.newRatePosition++;
                        this.outputFrameCount++;
                        j4 = j4;
                        i14 = 0;
                    }
                    long j11 = j4;
                    this.oldRatePosition = i10;
                    if (j == j11) {
                        this.oldRatePosition = 0;
                        Log.checkState(j2 == j3);
                        this.newRatePosition = 0;
                    }
                    i35++;
                    j4 = j11;
                    i14 = 0;
                }
                if (i9 == 0) {
                    return;
                }
                short[] sArr8 = this.pitchBuffer;
                System.arraycopy(sArr8, i9 * i13, sArr8, 0, (i8 - i9) * i13);
                this.pitchFrameCount -= i9;
                return;
            }
        } else {
            copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        i2 = i11;
        i = i12;
        if (f3 != 1.0f) {
        }
    }
}
