package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import coil.util.Collections;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class VideoAudioExtractor$PcmPipe {
    public final int channels;
    public int head;
    public Ac4Util$SyncFrameInfo input;
    public double position;
    public final float[] previous;
    public final int sampleRate;
    public short[] store;
    public int tail;
    public float[] leftWeights = new float[0];
    public float[] rightWeights = new float[0];
    public double step = 1.0d;
    public float[] mixed = new float[0];

    public VideoAudioExtractor$PcmPipe(int i, int i2) {
        this.sampleRate = i;
        this.channels = i2;
        this.previous = new float[i2];
        this.store = new short[i * i2 * 2];
    }

    public final int pull(ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity();
        int i = this.channels;
        int min = Math.min(capacity / (i * 2), (this.tail - this.head) / i);
        if (min <= 0) {
            return 0;
        }
        int i2 = i * min;
        byteBuffer.order(ByteOrder.nativeOrder()).asShortBuffer().put(this.store, this.head, i2);
        int i3 = i2 + this.head;
        this.head = i3;
        if (i3 == this.tail) {
            this.head = 0;
            this.tail = 0;
        }
        return min;
    }

    public final void push(ByteBuffer byteBuffer) {
        int i;
        float[] fArr;
        char c;
        short coerceIn;
        float f;
        float f2;
        float f3;
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo = this.input;
        if (ac4Util$SyncFrameInfo == null) {
            return;
        }
        int i2 = 21;
        int i3 = 4;
        int i4 = 3;
        int i5 = ac4Util$SyncFrameInfo.sampleCount;
        if (i5 != 3) {
            if (i5 != 4) {
                if (i5 == 21) {
                    i = 3;
                } else if (i5 != 22) {
                    i = 2;
                }
            }
            i = 4;
        } else {
            i = 1;
        }
        int remaining = byteBuffer.remaining();
        int i6 = ac4Util$SyncFrameInfo.frameSize;
        int i7 = remaining / (i * i6);
        if (i7 <= 0) {
            return;
        }
        ByteBuffer order = byteBuffer.slice().order(ByteOrder.nativeOrder());
        int length = this.mixed.length;
        int i8 = this.channels;
        int i9 = i7 * i8;
        if (length < i9) {
            this.mixed = new float[i9];
        }
        boolean areEqual = Intrinsics.areEqual(ByteOrder.nativeOrder(), ByteOrder.LITTLE_ENDIAN);
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7) {
            float f4 = 0.0f;
            int i12 = i11;
            float f5 = 0.0f;
            int i13 = 0;
            while (i13 < i6) {
                if (i5 != i4) {
                    if (i5 == i3) {
                        f3 = order.getFloat(i12);
                    } else if (i5 != i2) {
                        f3 = i5 != 22 ? order.getShort(i12) / 32768.0f : order.getInt(i12) / 2.1474836E9f;
                    } else {
                        int i14 = order.get(i12) & 255;
                        int i15 = order.get(i12 + 1) & 255;
                        byte b = order.get(i12 + 2);
                        f = areEqual ? i14 | (i15 << 8) | (b << 16) : (order.get(i12) << 16) | (i15 << 8) | (b & 255);
                        f2 = 8388608.0f;
                    }
                    i12 += i;
                    f4 = (this.leftWeights[i13] * f3) + f4;
                    f5 = (f3 * this.rightWeights[i13]) + f5;
                    i13++;
                    i2 = 21;
                    i3 = 4;
                    i4 = 3;
                } else {
                    f = (order.get(i12) & 255) - 128;
                    f2 = 128.0f;
                }
                f3 = f / f2;
                i12 += i;
                f4 = (this.leftWeights[i13] * f3) + f4;
                f5 = (f3 * this.rightWeights[i13]) + f5;
                i13++;
                i2 = 21;
                i3 = 4;
                i4 = 3;
            }
            if (i8 == 1) {
                float[] fArr2 = this.mixed;
                if (i6 != 1) {
                    f4 = (f4 + f5) * 0.5f;
                }
                fArr2[i10] = f4;
            } else {
                float[] fArr3 = this.mixed;
                int i16 = i10 * 2;
                fArr3[i16] = f4;
                fArr3[i16 + 1] = f5;
            }
            i10++;
            i11 = i12;
            i2 = 21;
            i3 = 4;
            i4 = 3;
        }
        char c2 = 32767;
        if (ac4Util$SyncFrameInfo.sampleRate == this.sampleRate) {
            reserve(i9);
            for (int i17 = 0; i17 < i9; i17++) {
                short[] sArr = this.store;
                int i18 = this.tail;
                this.tail = i18 + 1;
                float f6 = this.mixed[i17];
                sArr[i18] = Float.isNaN(f6) ? (short) 0 : (short) Collections.coerceIn(MathKt.roundToInt(f6 * 32768.0f), -32768, 32767);
            }
            return;
        }
        double d = i7;
        reserve((((int) (d / this.step)) + 2) * i8);
        while (true) {
            int floor = (int) Math.floor(this.position);
            int i19 = floor + 1;
            fArr = this.previous;
            if (i19 >= i7) {
                break;
            }
            float f7 = (float) (this.position - floor);
            int i20 = 0;
            while (i20 < i8) {
                float f8 = floor < 0 ? fArr[i20] : this.mixed[(floor * i8) + i20];
                float f9 = this.mixed[(i19 * i8) + i20];
                short[] sArr2 = this.store;
                int i21 = this.tail;
                this.tail = i21 + 1;
                float m = Scale$$ExternalSyntheticOutline0.m(f9, f8, f7, f8);
                if (Float.isNaN(m)) {
                    coerceIn = 0;
                    c = 32767;
                } else {
                    c = 32767;
                    coerceIn = (short) Collections.coerceIn(MathKt.roundToInt(m * 32768.0f), -32768, 32767);
                }
                sArr2[i21] = coerceIn;
                i20++;
                c2 = c;
            }
            this.position += this.step;
        }
        this.position -= d;
        for (int i22 = 0; i22 < i8; i22++) {
            fArr[i22] = this.mixed[((i7 - 1) * i8) + i22];
        }
    }

    public final void reserve(int i) {
        int i2 = this.tail;
        int i3 = i2 + i;
        short[] sArr = this.store;
        if (i3 <= sArr.length) {
            return;
        }
        int i4 = this.head;
        int i5 = i2 - i4;
        int i6 = i + i5;
        if (i6 <= sArr.length) {
            System.arraycopy(sArr, i4, sArr, 0, i5);
        } else {
            short[] sArr2 = new short[Math.max(sArr.length * 2, i6)];
            System.arraycopy(this.store, this.head, sArr2, 0, i5);
            this.store = sArr2;
        }
        this.head = 0;
        this.tail = i5;
    }

    public final void setInput(Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo) {
        Pair pair;
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo2 = this.input;
        this.input = ac4Util$SyncFrameInfo;
        int i = ac4Util$SyncFrameInfo.frameSize;
        float[] fArr = new float[i];
        float[] fArr2 = new float[i];
        boolean z = true;
        if (i == 1) {
            fArr[0] = 1.0f;
            fArr2[0] = 1.0f;
            pair = new Pair(fArr, fArr2);
        } else {
            fArr[0] = 1.0f;
            fArr2[1] = 1.0f;
            int i2 = 3;
            if (i == 3 || i >= 5) {
                fArr[2] = 0.7071f;
                fArr2[2] = 0.7071f;
            } else {
                i2 = 2;
            }
            if (i >= 6) {
                i2 = 4;
            }
            while (i2 < i) {
                if (z) {
                    fArr[i2] = 0.7071f;
                } else {
                    fArr2[i2] = 0.7071f;
                }
                z = !z;
                i2++;
            }
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < i; i3++) {
                f2 += fArr[i3];
            }
            for (int i4 = 0; i4 < i; i4++) {
                f += fArr2[i4];
            }
            float max = Math.max(f2, f);
            if (max > 1.0f) {
                for (int i5 = 0; i5 < i; i5++) {
                    fArr[i5] = fArr[i5] / max;
                    fArr2[i5] = fArr2[i5] / max;
                }
            }
            pair = new Pair(fArr, fArr2);
        }
        float[] fArr3 = (float[]) pair.first;
        float[] fArr4 = (float[]) pair.second;
        this.leftWeights = fArr3;
        this.rightWeights = fArr4;
        int i6 = ac4Util$SyncFrameInfo.sampleRate;
        this.step = i6 / this.sampleRate;
        if (ac4Util$SyncFrameInfo2 == null || ac4Util$SyncFrameInfo2.sampleRate != i6) {
            this.position = 0.0d;
        }
    }
}
