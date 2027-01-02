package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MutableScatterMap {
    public int _capacity;
    public int _size;
    public int growthLimit;
    public Object[] keys;
    public long[] metadata;
    public Object[] values;

    public MutableScatterMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        Object[] objArr = RuntimeHelpersKt.EMPTY_OBJECTS;
        this.keys = objArr;
        this.values = objArr;
        if (i >= 0) {
            initializeStorage(ScatterMapKt.unloadedCapacity(i));
        } else {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void clear() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != ScatterMapKt.EmptyGroup) {
            ArraysKt.fill$default(jArr);
            long[] jArr2 = this.metadata;
            int i = this._capacity;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        ArraysKt.fill(this.values, 0, this._capacity);
        ArraysKt.fill(this.keys, 0, this._capacity);
        this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - this._size;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean containsKey(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this._capacity;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (Intrinsics.areEqual(this.keys[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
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
        if (!(obj instanceof MutableScatterMap)) {
            return false;
        }
        MutableScatterMap mutableScatterMap = (MutableScatterMap) obj;
        if (mutableScatterMap._size != this._size) {
            return false;
        }
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (mutableScatterMap.get(obj2) != null || !mutableScatterMap.containsKey(obj2)) {
                                    break loop0;
                                }
                            } else if (!obj3.equals(mutableScatterMap.get(obj2))) {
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

    public final int findInsertIndex(Object obj) {
        long j;
        int i;
        long[] jArr;
        Object[] objArr;
        long j2;
        int i2;
        int i3 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = hashCode ^ (hashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this._capacity;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr2 = this.metadata;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j3 = ((jArr2[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr2[i10] >>> i11);
            long j4 = i6;
            int i12 = i6;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j6) >> 3)) & i7;
                if (Intrinsics.areEqual(this.keys[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i13 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int findFirstAvailableSlot = findFirstAvailableSlot(i5);
                long j7 = 128;
                long j8 = 255;
                if (this.growthLimit != 0 || ((this.metadata[findFirstAvailableSlot >> 3] >> ((findFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j = j4;
                    i = 0;
                } else {
                    int i14 = this._capacity;
                    if (i14 <= 8 || Long.compareUnsigned(this._size * 32, i14 * 25) > 0) {
                        j = j4;
                        i = 0;
                        int nextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                        long[] jArr3 = this.metadata;
                        Object[] objArr2 = this.keys;
                        Object[] objArr3 = this.values;
                        int i15 = this._capacity;
                        initializeStorage(nextCapacity);
                        long[] jArr4 = this.metadata;
                        Object[] objArr4 = this.keys;
                        Object[] objArr5 = this.values;
                        int i16 = this._capacity;
                        int i17 = 0;
                        while (i17 < i15) {
                            if (((jArr3[i17 >> 3] >> ((i17 & 7) << 3)) & j8) < 128) {
                                Object obj2 = objArr2[i17];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i18 = hashCode2 ^ (hashCode2 << 16);
                                int findFirstAvailableSlot2 = findFirstAvailableSlot(i18 >>> 7);
                                long j9 = i18 & 127;
                                int i19 = findFirstAvailableSlot2 >> 3;
                                int i20 = (findFirstAvailableSlot2 & 7) << 3;
                                jArr = jArr3;
                                objArr = objArr2;
                                long j10 = (jArr4[i19] & (~(255 << i20))) | (j9 << i20);
                                jArr4[i19] = j10;
                                jArr4[(((findFirstAvailableSlot2 - 7) & i16) + (i16 & 7)) >> 3] = j10;
                                objArr4[findFirstAvailableSlot2] = obj2;
                                objArr5[findFirstAvailableSlot2] = objArr3[i17];
                            } else {
                                jArr = jArr3;
                                objArr = objArr2;
                            }
                            i17++;
                            jArr3 = jArr;
                            objArr2 = objArr;
                            j8 = 255;
                        }
                    } else {
                        long[] jArr5 = this.metadata;
                        int i21 = this._capacity;
                        Object[] objArr6 = this.keys;
                        Object[] objArr7 = this.values;
                        ScatterMapKt.convertMetadataForCleanup(jArr5, i21);
                        int i22 = 0;
                        int i23 = -1;
                        while (i22 != i21) {
                            int i24 = i22 >> 3;
                            int i25 = (i22 & 7) << 3;
                            long j11 = (jArr5[i24] >> i25) & 255;
                            if (j11 == j7) {
                                i23 = i22;
                                i22++;
                            } else if (j11 != 254) {
                                i22++;
                            } else {
                                Object obj3 = objArr6[i22];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i3;
                                int i26 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int findFirstAvailableSlot3 = findFirstAvailableSlot(i26);
                                int i27 = i26 & i21;
                                if (((findFirstAvailableSlot3 - i27) & i21) / 8 == ((i22 - i27) & i21) / i13) {
                                    jArr5[i24] = ((r20 & 127) << i25) | (jArr5[i24] & (~(255 << i25)));
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i22++;
                                    i13 = 8;
                                    i3 = -862048943;
                                } else {
                                    int i28 = i22;
                                    int i29 = findFirstAvailableSlot3 >> 3;
                                    long j12 = jArr5[i29];
                                    int i30 = (findFirstAvailableSlot3 & 7) << 3;
                                    if (((j12 >> i30) & 255) == j7) {
                                        j2 = j4;
                                        jArr5[i29] = ((r20 & 127) << i30) | (j12 & (~(255 << i30)));
                                        jArr5[i24] = (jArr5[i24] & (~(255 << i25))) | (128 << i25);
                                        objArr6[findFirstAvailableSlot3] = objArr6[i28];
                                        objArr6[i28] = null;
                                        objArr7[findFirstAvailableSlot3] = objArr7[i28];
                                        objArr7[i28] = null;
                                        i2 = i28;
                                        i23 = i2;
                                    } else {
                                        j2 = j4;
                                        jArr5[i29] = ((r20 & 127) << i30) | (j12 & (~(255 << i30)));
                                        int i31 = i23;
                                        i23 = i31 == -1 ? ScatterMapKt.findEmptySlot(jArr5, i28 + 1, i21) : i31;
                                        objArr6[i23] = objArr6[findFirstAvailableSlot3];
                                        objArr6[findFirstAvailableSlot3] = objArr6[i28];
                                        objArr6[i28] = objArr6[i23];
                                        objArr7[i23] = objArr7[findFirstAvailableSlot3];
                                        objArr7[findFirstAvailableSlot3] = objArr7[i28];
                                        objArr7[i28] = objArr7[i23];
                                        i2 = i28 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i22 = i2 + 1;
                                    j4 = j2;
                                    i13 = 8;
                                    i3 = -862048943;
                                    j7 = 128;
                                }
                            }
                        }
                        j = j4;
                        i = 0;
                        this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - this._size;
                    }
                    findFirstAvailableSlot = findFirstAvailableSlot(i5);
                }
                this._size++;
                int i32 = this.growthLimit;
                long[] jArr6 = this.metadata;
                int i33 = findFirstAvailableSlot >> 3;
                long j13 = jArr6[i33];
                int i34 = (findFirstAvailableSlot & 7) << 3;
                this.growthLimit = i32 - (((j13 >> i34) & 255) != 128 ? i : 1);
                int i35 = this._capacity;
                long j14 = ((~(255 << i34)) & j13) | (j << i34);
                jArr6[i33] = j14;
                jArr6[(((findFirstAvailableSlot - 7) & i35) + (i35 & 7)) >> 3] = j14;
                return ~findFirstAvailableSlot;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i6 = i12;
            i3 = -862048943;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this._capacity;
        int i6 = i3 >>> 7;
        loop0: while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.metadata;
            int i8 = i7 >> 3;
            int i9 = (i7 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (Intrinsics.areEqual(this.keys[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            return this.values[i];
        }
        return null;
    }

    public final int hashCode() {
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            i3 += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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
        this.keys = new Object[max];
        this.values = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this._capacity;
        int i6 = i3 >>> 7;
        loop0: while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.metadata;
            int i8 = i7 >> 3;
            int i9 = (i7 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (Intrinsics.areEqual(this.keys[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            return removeValueAt(i);
        }
        return null;
    }

    public final Object removeValueAt(int i) {
        this._size--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.keys[i] = null;
        Object[] objArr = this.values;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void set(Object obj, Object obj2) {
        int findInsertIndex = findInsertIndex(obj);
        if (findInsertIndex < 0) {
            findInsertIndex = ~findInsertIndex;
        }
        this.keys[findInsertIndex] = obj;
        this.values[findInsertIndex] = obj2;
    }

    public final String toString() {
        if (this._size == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i2++;
                            if (i2 < this._size) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "s.append('}').toString()");
        return sb2;
    }

    public /* synthetic */ MutableScatterMap() {
        this(6);
    }
}
