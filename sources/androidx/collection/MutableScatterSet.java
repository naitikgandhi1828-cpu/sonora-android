package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.GeneratorSequence$iterator$1;

/* loaded from: classes.dex */
public final class MutableScatterSet {
    public int _capacity;
    public int _size;
    public Object[] elements;
    public int growthLimit;
    public long[] metadata;

    public final class MutableSetWrapper implements KMutableSet, Set, KMappedMarker {
        public final /* synthetic */ MutableScatterSet this$0$1;

        public MutableSetWrapper() {
            this.this$0$1 = MutableScatterSet.this;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(Object obj) {
            return MutableScatterSet.this.add(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            MutableScatterSet mutableScatterSet = MutableScatterSet.this;
            int i = mutableScatterSet._size;
            for (Object obj : elements) {
                mutableScatterSet.elements[mutableScatterSet.findAbsoluteInsertIndex(obj)] = obj;
            }
            return i != mutableScatterSet._size;
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            MutableScatterSet.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return this.this$0$1.contains(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            Iterator it = elements.iterator();
            while (it.hasNext()) {
                if (!this.this$0$1.contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return this.this$0$1.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new GeneratorSequence$iterator$1(MutableScatterSet.this);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            return MutableScatterSet.this.remove(obj);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
        
            if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == 0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
        
            r15 = -1;
         */
        @Override // java.util.Set, java.util.Collection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean removeAll(Collection elements) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(elements, "elements");
            MutableScatterSet mutableScatterSet = MutableScatterSet.this;
            int i3 = mutableScatterSet._size;
            Iterator it = elements.iterator();
            while (true) {
                int i4 = 1;
                int i5 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next != null) {
                    mutableScatterSet.getClass();
                    i = next.hashCode();
                } else {
                    i = 0;
                }
                int i6 = i * (-862048943);
                int i7 = i6 ^ (i6 << 16);
                int i8 = i7 & 127;
                int i9 = mutableScatterSet._capacity;
                int i10 = (i7 >>> 7) & i9;
                while (true) {
                    long[] jArr = mutableScatterSet.metadata;
                    int i11 = i10 >> 3;
                    int i12 = (i10 & 7) << 3;
                    long j = ((jArr[i11 + i4] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
                    long j2 = (i8 * 72340172838076673L) ^ j;
                    long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
                    while (true) {
                        if (j3 == 0) {
                            break;
                        }
                        i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i10) & i9;
                        if (Intrinsics.areEqual(mutableScatterSet.elements[i2], next)) {
                            break;
                        }
                        j3 &= j3 - 1;
                    }
                    i5 += 8;
                    i10 = (i10 + i5) & i9;
                    i4 = 1;
                }
                if (i2 >= 0) {
                    mutableScatterSet.removeElementAt(i2);
                }
            }
            return i3 != mutableScatterSet._size;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            MutableScatterSet mutableScatterSet = MutableScatterSet.this;
            long[] jArr = mutableScatterSet.metadata;
            int length = jArr.length - 2;
            boolean z = false;
            if (length >= 0) {
                int i = 0;
                boolean z2 = false;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                if (!elements.contains(mutableScatterSet.elements[i4])) {
                                    mutableScatterSet.removeElementAt(i4);
                                    z2 = true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            return z2;
                        }
                    }
                    if (i == length) {
                        z = z2;
                        break;
                    }
                    i++;
                }
            }
            return z;
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return this.this$0$1._size;
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            return Intrinsics.Kotlin.toArray(this);
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray(Object[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            return Intrinsics.Kotlin.toArray(this, array);
        }
    }

    public MutableScatterSet(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.elements = RuntimeHelpersKt.EMPTY_OBJECTS;
        if (i >= 0) {
            initializeStorage(ScatterMapKt.unloadedCapacity(i));
        } else {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean add(Object obj) {
        int i = this._size;
        this.elements[findAbsoluteInsertIndex(obj)] = obj;
        return this._size != i;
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
        ArraysKt.fill(this.elements, 0, this._capacity);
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
    public final boolean contains(Object obj) {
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
                if (Intrinsics.areEqual(this.elements[i], obj)) {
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
        if (!(obj instanceof MutableScatterSet)) {
            return false;
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) obj;
        if (mutableScatterSet._size != this._size) {
            return false;
        }
        Object[] objArr = this.elements;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !mutableScatterSet.contains(objArr[(i << 3) + i3])) {
                            return false;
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

    public final int findAbsoluteInsertIndex(Object obj) {
        long j;
        int i;
        long j2;
        int i2;
        int i3;
        int i4 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = hashCode ^ (hashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this._capacity;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j3 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j4 = i7;
            int i13 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (Intrinsics.areEqual(this.elements[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i14 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int findFirstAvailableSlot = findFirstAvailableSlot(i6);
                long j7 = 128;
                long j8 = 255;
                if (this.growthLimit != 0 || ((this.metadata[findFirstAvailableSlot >> 3] >> ((findFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j = j4;
                    i = 0;
                } else {
                    int i15 = this._capacity;
                    if (i15 <= 8 || Long.compareUnsigned(this._size * 32, i15 * 25) > 0) {
                        j = j4;
                        i = 0;
                        int nextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                        long[] jArr2 = this.metadata;
                        Object[] objArr = this.elements;
                        int i16 = this._capacity;
                        initializeStorage(nextCapacity);
                        long[] jArr3 = this.metadata;
                        Object[] objArr2 = this.elements;
                        int i17 = this._capacity;
                        int i18 = 0;
                        while (i18 < i16) {
                            if (((jArr2[i18 >> 3] >> ((i18 & 7) << 3)) & j8) < 128) {
                                Object obj2 = objArr[i18];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i19 = hashCode2 ^ (hashCode2 << 16);
                                int findFirstAvailableSlot2 = findFirstAvailableSlot(i19 >>> 7);
                                long j9 = i19 & 127;
                                int i20 = findFirstAvailableSlot2 >> 3;
                                int i21 = (findFirstAvailableSlot2 & 7) << 3;
                                long j10 = (j9 << i21) | (jArr3[i20] & (~(255 << i21)));
                                jArr3[i20] = j10;
                                jArr3[(((findFirstAvailableSlot2 - 7) & i17) + (i17 & 7)) >> 3] = j10;
                                objArr2[findFirstAvailableSlot2] = obj2;
                            }
                            i18++;
                            j8 = 255;
                        }
                    } else {
                        long[] jArr4 = this.metadata;
                        int i22 = this._capacity;
                        Object[] objArr3 = this.elements;
                        ScatterMapKt.convertMetadataForCleanup(jArr4, i22);
                        int i23 = 0;
                        int i24 = -1;
                        while (i23 != i22) {
                            int i25 = i23 >> 3;
                            int i26 = (i23 & 7) << 3;
                            long j11 = (jArr4[i25] >> i26) & 255;
                            if (j11 == j7) {
                                i24 = i23;
                                i23++;
                            } else if (j11 != 254) {
                                i23++;
                            } else {
                                Object obj3 = objArr3[i23];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i4;
                                int i27 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int findFirstAvailableSlot3 = findFirstAvailableSlot(i27);
                                int i28 = i27 & i22;
                                if (((findFirstAvailableSlot3 - i28) & i22) / 8 == ((i23 - i28) & i22) / i14) {
                                    jArr4[i25] = ((r20 & 127) << i26) | (jArr4[i25] & (~(255 << i26)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i23++;
                                } else {
                                    int i29 = i24;
                                    int i30 = findFirstAvailableSlot3 >> 3;
                                    long j12 = jArr4[i30];
                                    int i31 = (findFirstAvailableSlot3 & 7) << 3;
                                    if (((j12 >> i31) & 255) == 128) {
                                        i3 = i23;
                                        j2 = j4;
                                        jArr4[i30] = (j12 & (~(255 << i31))) | ((r20 & 127) << i31);
                                        jArr4[i25] = (jArr4[i25] & (~(255 << i26))) | (128 << i26);
                                        objArr3[findFirstAvailableSlot3] = objArr3[i3];
                                        objArr3[i3] = null;
                                        i2 = i3;
                                    } else {
                                        j2 = j4;
                                        int i32 = i23;
                                        jArr4[i30] = (j12 & (~(255 << i31))) | ((r20 & 127) << i31);
                                        if (i29 == -1) {
                                            i29 = ScatterMapKt.findEmptySlot(jArr4, i32 + 1, i22);
                                        }
                                        objArr3[i29] = objArr3[findFirstAvailableSlot3];
                                        objArr3[findFirstAvailableSlot3] = objArr3[i32];
                                        objArr3[i32] = objArr3[i29];
                                        i2 = i32 - 1;
                                        i3 = i29;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i23 = i2 + 1;
                                    i24 = i3;
                                    j4 = j2;
                                }
                                i14 = 8;
                                i4 = -862048943;
                                j7 = 128;
                            }
                        }
                        j = j4;
                        i = 0;
                        this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - this._size;
                    }
                    findFirstAvailableSlot = findFirstAvailableSlot(i6);
                }
                this._size++;
                int i33 = this.growthLimit;
                long[] jArr5 = this.metadata;
                int i34 = findFirstAvailableSlot >> 3;
                long j13 = jArr5[i34];
                int i35 = (findFirstAvailableSlot & 7) << 3;
                this.growthLimit = i33 - (((j13 >> i35) & 255) != 128 ? i : 1);
                int i36 = this._capacity;
                long j14 = ((~(255 << i35)) & j13) | (j << i35);
                jArr5[i34] = j14;
                jArr5[(((findFirstAvailableSlot - 7) & i36) + (i36 & 7)) >> 3] = j14;
                return findFirstAvailableSlot;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
            i4 = -862048943;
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

    public final int hashCode() {
        Object[] objArr = this.elements;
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
                            Object obj = objArr[(i2 << 3) + i5];
                            i3 += obj != null ? obj.hashCode() : 0;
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
        this.elements = new Object[max];
    }

    public final boolean isEmpty() {
        return this._size == 0;
    }

    public final boolean isNotEmpty() {
        return this._size != 0;
    }

    public final void plusAssign(MutableScatterSet elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = elements.elements;
        long[] jArr = elements.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i << 3) + i3];
                        this.elements[findAbsoluteInsertIndex(obj)] = obj;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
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
                if (Intrinsics.areEqual(this.elements[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        boolean z = i >= 0;
        if (z) {
            removeElementAt(i);
        }
        return z;
    }

    public final void removeElementAt(int i) {
        this._size--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.elements[i] = null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.elements;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i4];
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
                            i2++;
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
        sb.append((CharSequence) "]");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public /* synthetic */ MutableScatterSet() {
        this(6);
    }
}
