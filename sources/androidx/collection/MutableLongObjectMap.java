package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MutableLongObjectMap {
    public int _capacity;
    public int _size;
    public int growthLimit;
    public long[] keys;
    public long[] metadata;
    public Object[] values;

    public MutableLongObjectMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = LongSetKt.EmptyLongArray;
        this.values = RuntimeHelpersKt.EMPTY_OBJECTS;
        if (i >= 0) {
            initializeStorage(ScatterMapKt.unloadedCapacity(i));
        } else {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(long j) {
        int i;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this._capacity;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.keys[i] == j) {
                    break loop0;
                }
                j4 &= j4 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean containsKey(long j) {
        int i;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this._capacity;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.keys[i] == j) {
                    break loop0;
                }
                j4 &= j4 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MutableLongObjectMap)) {
            return false;
        }
        MutableLongObjectMap mutableLongObjectMap = (MutableLongObjectMap) obj;
        if (mutableLongObjectMap._size != this._size) {
            return false;
        }
        long[] jArr = this.keys;
        Object[] objArr = this.values;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            long j2 = jArr[i4];
                            Object obj2 = objArr[i4];
                            if (obj2 == null) {
                                if (mutableLongObjectMap.get(j2) != null || !mutableLongObjectMap.containsKey(j2)) {
                                    break loop0;
                                }
                            } else if (!obj2.equals(mutableLongObjectMap.get(j2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
            return false;
        }
        return true;
    }

    public final int findAbsoluteInsertIndex(long j) {
        long j2;
        int i;
        int i2;
        long[] jArr;
        long[] jArr2;
        long j3;
        char c = 11601;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this._capacity;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr3[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr3[i9] >>> i10);
            long j5 = i5;
            int i11 = i8;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                if (this.keys[numberOfTrailingZeros] == j) {
                    return numberOfTrailingZeros;
                }
            }
            int i12 = 8;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int findFirstAvailableSlot = findFirstAvailableSlot(i4);
                long j8 = 128;
                long j9 = 255;
                if (this.growthLimit != 0 || ((this.metadata[findFirstAvailableSlot >> 3] >> ((findFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j2 = j5;
                    i = 0;
                } else {
                    int i13 = this._capacity;
                    if (i13 > 8) {
                        i2 = i4;
                        if (Long.compareUnsigned(this._size * 32, i13 * 25) <= 0) {
                            long[] jArr4 = this.metadata;
                            int i14 = this._capacity;
                            long[] jArr5 = this.keys;
                            Object[] objArr = this.values;
                            ScatterMapKt.convertMetadataForCleanup(jArr4, i14);
                            int i15 = -1;
                            int i16 = 0;
                            while (i16 != i14) {
                                int i17 = i16 >> 3;
                                int i18 = (i16 & 7) << 3;
                                long j10 = (jArr4[i17] >> i18) & 255;
                                if (j10 == j8) {
                                    int i19 = i16;
                                    i16++;
                                    i15 = i19;
                                } else if (j10 != 254) {
                                    i16++;
                                } else {
                                    int hashCode2 = Long.hashCode(jArr5[i16]) * (-862048943);
                                    int i20 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int findFirstAvailableSlot2 = findFirstAvailableSlot(i20);
                                    int i21 = i20 & i14;
                                    if (((findFirstAvailableSlot2 - i21) & i14) / 8 == ((i16 - i21) & i14) / i12) {
                                        jArr4[i17] = ((r24 & 127) << i18) | (jArr4[i17] & (~(255 << i18)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i16++;
                                        j8 = 128;
                                    } else {
                                        int i22 = i15;
                                        int i23 = findFirstAvailableSlot2 >> 3;
                                        long j11 = jArr4[i23];
                                        int i24 = (findFirstAvailableSlot2 & 7) << 3;
                                        if (((j11 >> i24) & 255) == 128) {
                                            jArr4[i23] = (j11 & (~(255 << i24))) | ((r24 & 127) << i24);
                                            jArr4[i17] = (jArr4[i17] & (~(255 << i18))) | (128 << i18);
                                            jArr5[findFirstAvailableSlot2] = jArr5[i16];
                                            jArr5[i16] = 0;
                                            objArr[findFirstAvailableSlot2] = objArr[i16];
                                            objArr[i16] = null;
                                            i15 = i16;
                                        } else {
                                            int i25 = i16;
                                            jArr4[i23] = ((r24 & 127) << i24) | (j11 & (~(255 << i24)));
                                            i15 = i22 == -1 ? ScatterMapKt.findEmptySlot(jArr4, i25 + 1, i14) : i22;
                                            jArr5[i15] = jArr5[findFirstAvailableSlot2];
                                            jArr5[findFirstAvailableSlot2] = jArr5[i25];
                                            jArr5[i25] = jArr5[i15];
                                            objArr[i15] = objArr[findFirstAvailableSlot2];
                                            objArr[findFirstAvailableSlot2] = objArr[i25];
                                            objArr[i25] = objArr[i15];
                                            i16 = i25 - 1;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i16++;
                                        j8 = 128;
                                        i12 = 8;
                                    }
                                }
                            }
                            i = 0;
                            this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - this._size;
                            j2 = j5;
                            findFirstAvailableSlot = findFirstAvailableSlot(i2);
                        }
                    } else {
                        i2 = i4;
                    }
                    i = 0;
                    int nextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                    long[] jArr6 = this.metadata;
                    long[] jArr7 = this.keys;
                    Object[] objArr2 = this.values;
                    int i26 = this._capacity;
                    initializeStorage(nextCapacity);
                    long[] jArr8 = this.metadata;
                    long[] jArr9 = this.keys;
                    Object[] objArr3 = this.values;
                    int i27 = this._capacity;
                    int i28 = 0;
                    while (i28 < i26) {
                        if (((jArr6[i28 >> 3] >> ((i28 & 7) << 3)) & j9) < 128) {
                            long j12 = jArr7[i28];
                            int hashCode3 = Long.hashCode(j12) * (-862048943);
                            int i29 = hashCode3 ^ (hashCode3 << 16);
                            int findFirstAvailableSlot3 = findFirstAvailableSlot(i29 >>> 7);
                            int i30 = i29 & 127;
                            jArr = jArr6;
                            jArr2 = jArr7;
                            long j13 = i30;
                            int i31 = findFirstAvailableSlot3 >> 3;
                            int i32 = (findFirstAvailableSlot3 & 7) << 3;
                            j3 = j5;
                            long j14 = (j13 << i32) | (jArr8[i31] & (~(255 << i32)));
                            jArr8[i31] = j14;
                            jArr8[(((findFirstAvailableSlot3 - 7) & i27) + (i27 & 7)) >> 3] = j14;
                            jArr9[findFirstAvailableSlot3] = j12;
                            objArr3[findFirstAvailableSlot3] = objArr2[i28];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr7;
                            j3 = j5;
                        }
                        i28++;
                        jArr6 = jArr;
                        jArr7 = jArr2;
                        j5 = j3;
                        j9 = 255;
                    }
                    j2 = j5;
                    findFirstAvailableSlot = findFirstAvailableSlot(i2);
                }
                this._size++;
                int i33 = this.growthLimit;
                long[] jArr10 = this.metadata;
                int i34 = findFirstAvailableSlot >> 3;
                long j15 = jArr10[i34];
                int i35 = (findFirstAvailableSlot & 7) << 3;
                this.growthLimit = i33 - (((j15 >> i35) & 255) != 128 ? i : 1);
                int i36 = this._capacity;
                long j16 = ((~(255 << i35)) & j15) | (j2 << i35);
                jArr10[i34] = j16;
                jArr10[(((findFirstAvailableSlot - 7) & i36) + (i36 & 7)) >> 3] = j16;
                return findFirstAvailableSlot;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
            i4 = i4;
            c = c;
        }
    }

    public final int findFirstAvailableSlot(int i) {
        int i2 = this._capacity;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j) {
        int i;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this._capacity;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.keys[i] == j) {
                    break loop0;
                }
                j4 &= j4 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (i >= 0) {
            return this.values[i];
        }
        return null;
    }

    public final int hashCode() {
        long[] jArr = this.keys;
        Object[] objArr = this.values;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            long j2 = jArr[i6];
                            Object obj = objArr[i6];
                            i3 += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j2);
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        return i3;
                    }
                }
                if (i2 == length) {
                    i = i3;
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public final void initializeStorage(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, ScatterMapKt.normalizeCapacity(i)) : 0;
        this._capacity = max;
        if (max == 0) {
            jArr = ScatterMapKt.EmptyGroup;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr);
        }
        this.metadata = jArr;
        int i2 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - this._size;
        this.keys = new long[max];
        this.values = new Object[max];
    }

    public final String toString() {
        int i;
        int i2;
        if (this._size == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.keys;
        Object[] objArr = this.values;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            i2 = i3;
                            long j2 = jArr[i7];
                            Object obj = objArr[i7];
                            sb.append(j2);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i4++;
                            if (i4 < this._size) {
                                sb.append(", ");
                            }
                        } else {
                            i2 = i3;
                        }
                        j >>= 8;
                        i6++;
                        i3 = i2;
                    }
                    int i8 = i3;
                    if (i5 != 8) {
                        break;
                    }
                    i = i8;
                } else {
                    i = i3;
                }
                if (i == length) {
                    break;
                }
                i3 = i + 1;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "s.append('}').toString()");
        return sb2;
    }

    public /* synthetic */ MutableLongObjectMap() {
        this(6);
    }
}
