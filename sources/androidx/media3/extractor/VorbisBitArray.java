package androidx.media3.extractor;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class VorbisBitArray {
    public final /* synthetic */ int $r8$classId;
    public int bitOffset;
    public int byteLimit;
    public int byteOffset;
    public byte[] data;

    public VorbisBitArray() {
        this.$r8$classId = 1;
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    public void assertValidOffset() {
        int i;
        int i2;
        switch (this.$r8$classId) {
            case 1:
                int i3 = this.byteLimit;
                Log.checkState(i3 >= 0 && (i3 < (i = this.bitOffset) || (i3 == i && this.byteOffset == 0)));
                break;
            default:
                int i4 = this.byteOffset;
                Log.checkState(i4 >= 0 && (i4 < (i2 = this.byteLimit) || (i4 == i2 && this.bitOffset == 0)));
                break;
        }
    }

    public int bitsLeft() {
        return ((this.bitOffset - this.byteLimit) * 8) - this.byteOffset;
    }

    public void byteAlign() {
        switch (this.$r8$classId) {
            case 1:
                if (this.byteOffset != 0) {
                    this.byteOffset = 0;
                    this.byteLimit++;
                    assertValidOffset();
                    break;
                }
                break;
            default:
                int i = this.bitOffset;
                if (i > 0) {
                    skipBits(8 - i);
                    break;
                }
                break;
        }
    }

    public boolean canReadBits(int i) {
        int i2 = this.byteOffset;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.bitOffset + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.byteLimit) {
                break;
            }
            if (shouldSkipByte(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.byteLimit;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    public boolean canReadExpGolombCodedNum() {
        int i = this.byteOffset;
        int i2 = this.bitOffset;
        int i3 = 0;
        while (this.byteOffset < this.byteLimit && !readBit()) {
            i3++;
        }
        boolean z = this.byteOffset == this.byteLimit;
        this.byteOffset = i;
        this.bitOffset = i2;
        return !z && canReadBits((i3 * 2) + 1);
    }

    public int getBytePosition() {
        Log.checkState(this.byteOffset == 0);
        return this.byteLimit;
    }

    public int getPosition() {
        return (this.byteLimit * 8) + this.byteOffset;
    }

    public boolean readBit() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                boolean z = (((this.data[this.byteOffset] & 255) >> this.bitOffset) & 1) == 1;
                skipBits(1);
                return z;
            case 1:
                boolean z2 = (this.data[this.byteLimit] & (128 >> this.byteOffset)) != 0;
                skipBit();
                return z2;
            default:
                boolean z3 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
                skipBit();
                return z3;
        }
    }

    public int readBits(int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i2 = this.byteOffset;
                int min = Math.min(i, 8 - this.bitOffset);
                int i3 = i2 + 1;
                byte[] bArr = this.data;
                int i4 = ((bArr[i2] & 255) >> this.bitOffset) & (255 >> (8 - min));
                while (min < i) {
                    i4 |= (bArr[i3] & 255) << min;
                    min += 8;
                    i3++;
                }
                int i5 = i4 & ((-1) >>> (32 - i));
                skipBits(i);
                return i5;
            case 1:
                if (i == 0) {
                    return 0;
                }
                this.byteOffset += i;
                int i6 = 0;
                while (true) {
                    int i7 = this.byteOffset;
                    if (i7 <= 8) {
                        byte[] bArr2 = this.data;
                        int i8 = this.byteLimit;
                        int i9 = ((-1) >>> (32 - i)) & (i6 | ((bArr2[i8] & 255) >> (8 - i7)));
                        if (i7 == 8) {
                            this.byteOffset = 0;
                            this.byteLimit = i8 + 1;
                        }
                        assertValidOffset();
                        return i9;
                    }
                    int i10 = i7 - 8;
                    this.byteOffset = i10;
                    byte[] bArr3 = this.data;
                    int i11 = this.byteLimit;
                    this.byteLimit = i11 + 1;
                    i6 |= (bArr3[i11] & 255) << i10;
                }
            default:
                this.bitOffset += i;
                int i12 = 0;
                while (true) {
                    int i13 = this.bitOffset;
                    if (i13 <= 8) {
                        byte[] bArr4 = this.data;
                        int i14 = this.byteOffset;
                        int i15 = ((-1) >>> (32 - i)) & (i12 | ((bArr4[i14] & 255) >> (8 - i13)));
                        if (i13 == 8) {
                            this.bitOffset = 0;
                            this.byteOffset = i14 + (shouldSkipByte(i14 + 1) ? 2 : 1);
                        }
                        assertValidOffset();
                        return i15;
                    }
                    int i16 = i13 - 8;
                    this.bitOffset = i16;
                    byte[] bArr5 = this.data;
                    int i17 = this.byteOffset;
                    i12 |= (bArr5[i17] & 255) << i16;
                    if (!shouldSkipByte(i17 + 1)) {
                        r3 = 1;
                    }
                    this.byteOffset = i17 + r3;
                }
        }
    }

    public long readBitsToLong(int i) {
        if (i <= 32) {
            int readBits = readBits(i);
            int i2 = Util.SDK_INT;
            return readBits & 4294967295L;
        }
        int readBits2 = readBits(i - 32);
        int readBits3 = readBits(32);
        int i3 = Util.SDK_INT;
        return (readBits3 & 4294967295L) | ((readBits2 & 4294967295L) << 32);
    }

    public void readBytes(int i, byte[] bArr) {
        Log.checkState(this.byteOffset == 0);
        System.arraycopy(this.data, this.byteLimit, bArr, 0, i);
        this.byteLimit += i;
        assertValidOffset();
    }

    public int readExpGolombCodeNum() {
        int i = 0;
        while (!readBit()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? readBits(i) : 0);
    }

    public int readSignedExpGolombCodedInt() {
        int readExpGolombCodeNum = readExpGolombCodeNum();
        return ((readExpGolombCodeNum + 1) / 2) * (readExpGolombCodeNum % 2 == 0 ? -1 : 1);
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public void reset(int i, byte[] bArr) {
        this.data = bArr;
        this.byteLimit = 0;
        this.byteOffset = 0;
        this.bitOffset = i;
    }

    public void setPosition(int i) {
        int i2 = i / 8;
        this.byteLimit = i2;
        this.byteOffset = i - (i2 * 8);
        assertValidOffset();
    }

    public boolean shouldSkipByte(int i) {
        if (2 <= i && i < this.byteLimit) {
            byte[] bArr = this.data;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void skipBit() {
        switch (this.$r8$classId) {
            case 1:
                int i = this.byteOffset + 1;
                this.byteOffset = i;
                if (i == 8) {
                    this.byteOffset = 0;
                    this.byteLimit++;
                }
                assertValidOffset();
                break;
            default:
                int i2 = this.bitOffset + 1;
                this.bitOffset = i2;
                if (i2 == 8) {
                    this.bitOffset = 0;
                    int i3 = this.byteOffset;
                    this.byteOffset = i3 + (shouldSkipByte(i3 + 1) ? 2 : 1);
                }
                assertValidOffset();
                break;
        }
    }

    public void skipBits(int i) {
        int i2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i3 = i / 8;
                int i4 = this.byteOffset + i3;
                this.byteOffset = i4;
                int i5 = (i - (i3 * 8)) + this.bitOffset;
                this.bitOffset = i5;
                boolean z = true;
                if (i5 > 7) {
                    this.byteOffset = i4 + 1;
                    this.bitOffset = i5 - 8;
                }
                int i6 = this.byteOffset;
                if (i6 < 0 || (i6 >= (i2 = this.byteLimit) && (i6 != i2 || this.bitOffset != 0))) {
                    z = false;
                }
                Log.checkState(z);
                break;
            case 1:
                int i7 = i / 8;
                int i8 = this.byteLimit + i7;
                this.byteLimit = i8;
                int i9 = (i - (i7 * 8)) + this.byteOffset;
                this.byteOffset = i9;
                if (i9 > 7) {
                    this.byteLimit = i8 + 1;
                    this.byteOffset = i9 - 8;
                }
                assertValidOffset();
                break;
            default:
                int i10 = this.byteOffset;
                int i11 = i / 8;
                int i12 = i10 + i11;
                this.byteOffset = i12;
                int i13 = (i - (i11 * 8)) + this.bitOffset;
                this.bitOffset = i13;
                if (i13 > 7) {
                    this.byteOffset = i12 + 1;
                    this.bitOffset = i13 - 8;
                }
                while (true) {
                    i10++;
                    if (i10 > this.byteOffset) {
                        assertValidOffset();
                        break;
                    } else if (shouldSkipByte(i10)) {
                        this.byteOffset++;
                        i10 += 2;
                    }
                }
        }
    }

    public void skipBytes(int i) {
        Log.checkState(this.byteOffset == 0);
        this.byteLimit += i;
        assertValidOffset();
    }

    public VorbisBitArray(byte[] bArr) {
        this.$r8$classId = 0;
        this.data = bArr;
        this.byteLimit = bArr.length;
    }

    public void reset(ParsableByteArray parsableByteArray) {
        reset(parsableByteArray.limit, parsableByteArray.data);
        setPosition(parsableByteArray.position * 8);
    }

    public VorbisBitArray(byte[] bArr, int i, int i2) {
        this.$r8$classId = 2;
        this.data = bArr;
        this.byteOffset = i;
        this.byteLimit = i2;
        this.bitOffset = 0;
        assertValidOffset();
    }

    public VorbisBitArray(int i, byte[] bArr) {
        this.$r8$classId = 1;
        this.data = bArr;
        this.bitOffset = i;
    }

    public VorbisBitArray(int i, int i2) {
        this.$r8$classId = 3;
        this.byteLimit = i;
        this.byteOffset = i2;
        this.data = new byte[(i2 * 2) - 1];
        this.bitOffset = 0;
    }

    public void readBits(int i, byte[] bArr) {
        int i2 = i >> 3;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.data;
            int i4 = this.byteLimit;
            int i5 = i4 + 1;
            this.byteLimit = i5;
            byte b = bArr2[i4];
            int i6 = this.byteOffset;
            byte b2 = (byte) (b << i6);
            bArr[i3] = b2;
            bArr[i3] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
        }
        int i7 = i & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i2] & (255 >> i7));
        bArr[i2] = b3;
        int i8 = this.byteOffset;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.data;
            int i9 = this.byteLimit;
            this.byteLimit = i9 + 1;
            bArr[i2] = (byte) (b3 | ((bArr3[i9] & 255) << i8));
            this.byteOffset = i8 - 8;
        }
        int i10 = this.byteOffset + i7;
        this.byteOffset = i10;
        byte[] bArr4 = this.data;
        int i11 = this.byteLimit;
        bArr[i2] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i2]);
        if (i10 == 8) {
            this.byteOffset = 0;
            this.byteLimit = i11 + 1;
        }
        assertValidOffset();
    }
}
