package kotlin;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.internal.EnumDescriptor;

/* loaded from: classes.dex */
public final class UIntArray implements Collection, KMappedMarker {
    public final int[] storage;

    public class Iterator implements java.util.Iterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;
        public final Object array;
        public int index;

        public /* synthetic */ Iterator(int i, Object obj) {
            this.$r8$classId = i;
            this.array = obj;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (this.index < ((int[]) this.array).length) {
                    }
                    break;
                case 1:
                    if (this.index < ((byte[]) this.array).length) {
                    }
                    break;
                case 2:
                    if (this.index < ((long[]) this.array).length) {
                    }
                    break;
                case 3:
                    if (this.index < ((short[]) this.array).length) {
                    }
                    break;
                case 4:
                    if (this.index < ((AbstractList) this.array).getSize()) {
                    }
                    break;
                case OffsetKt.Right /* 5 */:
                    if (this.index < ((Object[]) this.array).length) {
                    }
                    break;
                default:
                    if (this.index > 0) {
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    int i = this.index;
                    int[] iArr = (int[]) this.array;
                    if (i >= iArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i + 1;
                    return new UInt(iArr[i]);
                case 1:
                    int i2 = this.index;
                    byte[] bArr = (byte[]) this.array;
                    if (i2 >= bArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i2 + 1;
                    return new UByte(bArr[i2]);
                case 2:
                    int i3 = this.index;
                    long[] jArr = (long[]) this.array;
                    if (i3 >= jArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i3 + 1;
                    return new ULong(jArr[i3]);
                case 3:
                    int i4 = this.index;
                    short[] sArr = (short[]) this.array;
                    if (i4 >= sArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i4 + 1;
                    return new UShort(sArr[i4]);
                case 4:
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i5 = this.index;
                    this.index = i5 + 1;
                    return ((AbstractList) this.array).get(i5);
                case OffsetKt.Right /* 5 */:
                    try {
                        Object[] objArr = (Object[]) this.array;
                        int i6 = this.index;
                        this.index = i6 + 1;
                        return objArr[i6];
                    } catch (ArrayIndexOutOfBoundsException e) {
                        this.index--;
                        throw new NoSuchElementException(e.getMessage());
                    }
                default:
                    EnumDescriptor enumDescriptor = (EnumDescriptor) this.array;
                    int i7 = this.index;
                    this.index = i7 - 1;
                    return enumDescriptor.names[enumDescriptor.elementsCount - i7];
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 1:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 2:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 3:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 4:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case OffsetKt.Right /* 5 */:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                default:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        public Iterator(Object[] array) {
            this.$r8$classId = 5;
            Intrinsics.checkNotNullParameter(array, "array");
            this.array = array;
        }

        public Iterator(EnumDescriptor enumDescriptor) {
            this.$r8$classId = 6;
            this.array = enumDescriptor;
            this.index = enumDescriptor.elementsCount;
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof UInt)) {
            return false;
        }
        return ArraysKt.contains(this.storage, ((UInt) obj).data);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (obj instanceof UInt) {
                if (ArraysKt.contains(this.storage, ((UInt) obj).data)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof UIntArray) {
            return Intrinsics.areEqual(this.storage, ((UIntArray) obj).storage);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.storage.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
        return new Iterator(0, this.storage);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.storage.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return Intrinsics.Kotlin.toArray(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.storage) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return Intrinsics.Kotlin.toArray(this, array);
    }
}
