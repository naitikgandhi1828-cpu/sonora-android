package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MutableObjectIntMap {
    public int _capacity;
    public int _size;
    public int growthLimit;
    public Object[] keys;
    public long[] metadata;
    public int[] values;

    public MutableObjectIntMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = RuntimeHelpersKt.EMPTY_OBJECTS;
        this.values = IntSetKt.EmptyIntArray;
        if (i >= 0) {
            initializeStorage(ScatterMapKt.unloadedCapacity(i));
        } else {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MutableObjectIntMap)) {
            return false;
        }
        MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) obj;
        if (mutableObjectIntMap._size != this._size) {
            return false;
        }
        Object[] objArr = this.keys;
        int[] iArr = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            int i5 = iArr[i4];
                            int findKeyIndex = mutableObjectIntMap.findKeyIndex(obj2);
                            if (findKeyIndex < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i5 != mutableObjectIntMap.values[findKeyIndex]) {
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

    public final int findIndex(Object obj) {
        long j;
        int i;
        long[] jArr;
        Object[] objArr;
        long j2;
        int i2 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this._capacity;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr2 = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (Intrinsics.areEqual(this.keys[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i12 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int findFirstAvailableSlot = findFirstAvailableSlot(i4);
                long j7 = 128;
                long j8 = 255;
                if (this.growthLimit != 0 || ((this.metadata[findFirstAvailableSlot >> 3] >> ((findFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j = j4;
                    i = 0;
                } else {
                    int i13 = this._capacity;
                    if (i13 <= 8 || Long.compareUnsigned(this._size * 32, i13 * 25) > 0) {
                        j = j4;
                        i = 0;
                        int nextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                        long[] jArr3 = this.metadata;
                        Object[] objArr2 = this.keys;
                        int[] iArr = this.values;
                        int i14 = this._capacity;
                        initializeStorage(nextCapacity);
                        long[] jArr4 = this.metadata;
                        Object[] objArr3 = this.keys;
                        int[] iArr2 = this.values;
                        int i15 = this._capacity;
                        int i16 = 0;
                        while (i16 < i14) {
                            if (((jArr3[i16 >> 3] >> ((i16 & 7) << 3)) & j8) < 128) {
                                Object obj2 = objArr2[i16];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i17 = hashCode2 ^ (hashCode2 << 16);
                                int findFirstAvailableSlot2 = findFirstAvailableSlot(i17 >>> 7);
                                long j9 = i17 & 127;
                                int i18 = findFirstAvailableSlot2 >> 3;
                                int i19 = (findFirstAvailableSlot2 & 7) << 3;
                                jArr = jArr3;
                                objArr = objArr2;
                                long j10 = (jArr4[i18] & (~(255 << i19))) | (j9 << i19);
                                jArr4[i18] = j10;
                                jArr4[(((findFirstAvailableSlot2 - 7) & i15) + (i15 & 7)) >> 3] = j10;
                                objArr3[findFirstAvailableSlot2] = obj2;
                                iArr2[findFirstAvailableSlot2] = iArr[i16];
                            } else {
                                jArr = jArr3;
                                objArr = objArr2;
                            }
                            i16++;
                            jArr3 = jArr;
                            objArr2 = objArr;
                            j8 = 255;
                        }
                    } else {
                        long[] jArr5 = this.metadata;
                        int i20 = this._capacity;
                        Object[] objArr4 = this.keys;
                        int[] iArr3 = this.values;
                        ScatterMapKt.convertMetadataForCleanup(jArr5, i20);
                        int i21 = 0;
                        int i22 = -1;
                        while (i21 != i20) {
                            int i23 = i21 >> 3;
                            int i24 = (i21 & 7) << 3;
                            long j11 = (jArr5[i23] >> i24) & 255;
                            if (j11 == j7) {
                                i22 = i21;
                                i21++;
                            } else if (j11 != 254) {
                                i21++;
                            } else {
                                Object obj3 = objArr4[i21];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i2;
                                int i25 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int findFirstAvailableSlot3 = findFirstAvailableSlot(i25);
                                int i26 = i25 & i20;
                                if (((findFirstAvailableSlot3 - i26) & i20) / 8 == ((i21 - i26) & i20) / i12) {
                                    jArr5[i23] = ((r20 & 127) << i24) | (jArr5[i23] & (~(255 << i24)));
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i21++;
                                    i12 = 8;
                                    i2 = -862048943;
                                } else {
                                    int i27 = i21;
                                    int i28 = findFirstAvailableSlot3 >> 3;
                                    long j12 = jArr5[i28];
                                    int i29 = (findFirstAvailableSlot3 & 7) << 3;
                                    if (((j12 >> i29) & 255) == j7) {
                                        j2 = j4;
                                        jArr5[i28] = ((r20 & 127) << i29) | (j12 & (~(255 << i29)));
                                        jArr5[i23] = (jArr5[i23] & (~(255 << i24))) | (128 << i24);
                                        objArr4[findFirstAvailableSlot3] = objArr4[i27];
                                        objArr4[i27] = null;
                                        iArr3[findFirstAvailableSlot3] = iArr3[i27];
                                        iArr3[i27] = 0;
                                        i22 = i27;
                                    } else {
                                        j2 = j4;
                                        jArr5[i28] = ((r20 & 127) << i29) | (j12 & (~(255 << i29)));
                                        int i30 = i22;
                                        i22 = i30 == -1 ? ScatterMapKt.findEmptySlot(jArr5, i27 + 1, i20) : i30;
                                        objArr4[i22] = objArr4[findFirstAvailableSlot3];
                                        objArr4[findFirstAvailableSlot3] = objArr4[i27];
                                        objArr4[i27] = objArr4[i22];
                                        iArr3[i22] = iArr3[findFirstAvailableSlot3];
                                        iArr3[findFirstAvailableSlot3] = iArr3[i27];
                                        iArr3[i27] = iArr3[i22];
                                        i27--;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i21 = i27 + 1;
                                    j4 = j2;
                                    i12 = 8;
                                    i2 = -862048943;
                                    j7 = 128;
                                }
                            }
                        }
                        j = j4;
                        i = 0;
                        this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - this._size;
                    }
                    findFirstAvailableSlot = findFirstAvailableSlot(i4);
                }
                this._size++;
                int i31 = this.growthLimit;
                long[] jArr6 = this.metadata;
                int i32 = findFirstAvailableSlot >> 3;
                long j13 = jArr6[i32];
                int i33 = (findFirstAvailableSlot & 7) << 3;
                this.growthLimit = i31 - (((j13 >> i33) & 255) != 128 ? i : 1);
                int i34 = this._capacity;
                long j14 = ((~(255 << i33)) & j13) | (j << i33);
                jArr6[i32] = j14;
                jArr6[(((findFirstAvailableSlot - 7) & i34) + (i34 & 7)) >> 3] = j14;
                return ~findFirstAvailableSlot;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = -862048943;
        }
    }

    public final int findKeyIndex(Object obj) {
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this._capacity;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.metadata;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (Intrinsics.areEqual(this.keys[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final int hashCode() {
        Object[] objArr = this.keys;
        int[] iArr = this.values;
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
                            i3 += Integer.hashCode(iArr[i6]) ^ (obj != null ? obj.hashCode() : 0);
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
        this.values = new int[max];
    }

    public final void removeValueAt(int i) {
        this._size--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.keys[i] = null;
    }

    public final void set(int i, Object obj) {
        int findIndex = findIndex(obj);
        if (findIndex < 0) {
            findIndex = ~findIndex;
        }
        this.keys[findIndex] = obj;
        this.values[findIndex] = i;
    }

    public final String toString() {
        if (this._size == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.keys;
        int[] iArr = this.values;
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
                            int i6 = iArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i6);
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

    public /* synthetic */ MutableObjectIntMap() {
        this(6);
    }
}
