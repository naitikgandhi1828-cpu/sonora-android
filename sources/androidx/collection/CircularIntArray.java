package androidx.collection;

import androidx.compose.runtime.changelist.Operations;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.util.Log;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;

/* loaded from: classes.dex */
public final class CircularIntArray {
    public final /* synthetic */ int $r8$classId;
    public int capacityBitmask;
    public Object elements;
    public int head;
    public int tail;

    public /* synthetic */ CircularIntArray(int i, byte b) {
        this.$r8$classId = i;
    }

    public void addLast(int i) {
        int[] iArr = (int[]) this.elements;
        int i2 = this.tail;
        iArr[i2] = i;
        int i3 = this.capacityBitmask & (i2 + 1);
        this.tail = i3;
        int i4 = this.head;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i6];
            ArraysKt.copyInto(0, i4, length, iArr, iArr2);
            ArraysKt.copyInto(i5, 0, this.head, (int[]) this.elements, iArr2);
            this.elements = iArr2;
            this.head = 0;
            this.tail = length;
            this.capacityBitmask = i6 - 1;
        }
    }

    public DeviceInfo build() {
        Log.checkArgument(this.tail <= this.capacityBitmask);
        return new DeviceInfo(this);
    }

    public int gapLength() {
        return this.capacityBitmask - this.tail;
    }

    /* renamed from: getInt-w8GmfQM, reason: not valid java name */
    public int m2getIntw8GmfQM(int i) {
        return ((Operations) this.elements).intArgs[this.tail + i];
    }

    /* renamed from: getObject-31yXWZQ, reason: not valid java name */
    public Object m3getObject31yXWZQ(int i) {
        return ((Operations) this.elements).objectArgs[this.capacityBitmask + i];
    }

    public long remove() {
        int i = this.tail;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        int i2 = this.head;
        long j = ((long[]) this.elements)[i2];
        this.head = (i2 + 1) & this.capacityBitmask;
        this.tail = i - 1;
        return j;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 2:
                return "";
            default:
                return super.toString();
        }
    }

    public CircularIntArray() {
        this.$r8$classId = 0;
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.capacityBitmask = highestOneBit - 1;
        this.elements = new int[highestOneBit];
    }

    public CircularIntArray(int i) {
        this.$r8$classId = 3;
        this.head = i;
    }

    public CircularIntArray(Operations operations) {
        this.$r8$classId = 1;
        this.elements = operations;
    }
}
