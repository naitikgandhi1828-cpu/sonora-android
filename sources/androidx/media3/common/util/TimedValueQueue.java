package androidx.media3.common.util;

import androidx.collection.CircularIntArray;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.android.CharSequenceCharacterIterator;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.extractor.mp4.TrackEncryptionBox;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TimedValueQueue {
    public final /* synthetic */ int $r8$classId;
    public int first;
    public int size;
    public Object timestamps;
    public Object values;

    public TimedValueQueue(CharSequence charSequence, int i, Locale locale) {
        this.$r8$classId = 1;
        this.timestamps = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.values = wordInstance;
        this.first = Math.max(0, -50);
        this.size = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new CharSequenceCharacterIterator(charSequence, i));
    }

    public synchronized void add(long j, Object obj) {
        if (this.size > 0) {
            if (j <= ((long[]) this.timestamps)[((this.first + r0) - 1) % ((Object[]) this.values).length]) {
                clear();
            }
        }
        doubleCapacityIfFull();
        int i = this.first;
        int i2 = this.size;
        Object[] objArr = (Object[]) this.values;
        int length = (i + i2) % objArr.length;
        ((long[]) this.timestamps)[length] = j;
        objArr[length] = obj;
        this.size = i2 + 1;
    }

    public void checkOffsetIsValid(int i) {
        int i2 = this.first;
        int i3 = this.size;
        if (i > i3 || i2 > i) {
            StringBuilder sb = new StringBuilder("Invalid offset: ");
            sb.append(i);
            sb.append(". Valid range is [");
            sb.append(i2);
            sb.append(" , ");
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(sb, i3, ']').toString());
        }
    }

    public synchronized void clear() {
        this.first = 0;
        this.size = 0;
        Arrays.fill((Object[]) this.values, (Object) null);
    }

    public void doubleCapacityIfFull() {
        int length = ((Object[]) this.values).length;
        if (this.size < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.first;
        int i3 = length - i2;
        System.arraycopy((long[]) this.timestamps, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.values, this.first, objArr, 0, i3);
        int i4 = this.first;
        if (i4 > 0) {
            System.arraycopy((long[]) this.timestamps, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.values, 0, objArr, i3, this.first);
        }
        this.timestamps = jArr;
        this.values = objArr;
        this.first = 0;
    }

    public int getLength() {
        CircularIntArray circularIntArray = (CircularIntArray) this.values;
        if (circularIntArray == null) {
            return ((String) this.timestamps).length();
        }
        return (circularIntArray.head - circularIntArray.gapLength()) + (((String) this.timestamps).length() - (this.size - this.first));
    }

    public boolean isAfterLetterOrDigit(int i) {
        return i <= this.size && this.first + 1 <= i && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.timestamps, i));
    }

    public boolean isAfterPunctuation(int i) {
        int i2 = this.first + 1;
        if (i > this.size || i2 > i) {
            return false;
        }
        return IntSizeKt.isPunctuation$ui_text_release(Character.codePointBefore((CharSequence) this.timestamps, i));
    }

    public boolean isOnLetterOrDigit(int i) {
        return i < this.size && this.first <= i && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.timestamps, i));
    }

    public boolean isOnPunctuation(int i) {
        if (i >= this.size || this.first > i) {
            return false;
        }
        return IntSizeKt.isPunctuation$ui_text_release(Character.codePointAt((CharSequence) this.timestamps, i));
    }

    public synchronized Object pollFirst() {
        return this.size == 0 ? null : popFirst();
    }

    public synchronized Object pollFloor(long j) {
        Object obj;
        obj = null;
        while (this.size > 0 && j - ((long[]) this.timestamps)[this.first] >= 0) {
            obj = popFirst();
        }
        return obj;
    }

    public Object popFirst() {
        Log.checkState(this.size > 0);
        Object[] objArr = (Object[]) this.values;
        int i = this.first;
        Object obj = objArr[i];
        objArr[i] = null;
        this.first = (i + 1) % objArr.length;
        this.size--;
        return obj;
    }

    public void replace(int i, int i2, String str) {
        if (i > i2) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, i2, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("start must be non-negative, but was ", i).toString());
        }
        CircularIntArray circularIntArray = (CircularIntArray) this.values;
        if (circularIntArray == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i, 64);
            int min2 = Math.min(((String) this.timestamps).length() - i2, 64);
            String str2 = (String) this.timestamps;
            int i3 = i - min;
            Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.timestamps;
            int i4 = max - min2;
            int i5 = min2 + i2;
            Intrinsics.checkNotNull(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            CircularIntArray circularIntArray2 = new CircularIntArray(2, (byte) 0);
            circularIntArray2.head = max;
            circularIntArray2.elements = cArr;
            circularIntArray2.tail = length;
            circularIntArray2.capacityBitmask = i4;
            this.values = circularIntArray2;
            this.first = i3;
            this.size = i5;
            return;
        }
        int i6 = this.first;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > circularIntArray.head - circularIntArray.gapLength()) {
            this.timestamps = toString();
            this.values = null;
            this.first = -1;
            this.size = -1;
            replace(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > circularIntArray.gapLength()) {
            int gapLength = length2 - circularIntArray.gapLength();
            int i9 = circularIntArray.head;
            do {
                i9 *= 2;
            } while (i9 - circularIntArray.head < gapLength);
            char[] cArr2 = new char[i9];
            ArraysKt.copyInto((char[]) circularIntArray.elements, cArr2, 0, 0, circularIntArray.tail);
            int i10 = circularIntArray.head;
            int i11 = circularIntArray.capacityBitmask;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            ArraysKt.copyInto((char[]) circularIntArray.elements, cArr2, i13, i11, i12 + i11);
            circularIntArray.elements = cArr2;
            circularIntArray.head = i9;
            circularIntArray.capacityBitmask = i13;
        }
        int i14 = circularIntArray.tail;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) circularIntArray.elements;
            ArraysKt.copyInto(cArr3, cArr3, circularIntArray.capacityBitmask - i15, i8, i14);
            circularIntArray.tail = i7;
            circularIntArray.capacityBitmask -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int gapLength2 = circularIntArray.gapLength() + i7;
            int gapLength3 = circularIntArray.gapLength() + i8;
            int i16 = circularIntArray.capacityBitmask;
            char[] cArr4 = (char[]) circularIntArray.elements;
            ArraysKt.copyInto(cArr4, cArr4, circularIntArray.tail, i16, gapLength2);
            circularIntArray.tail += gapLength2 - i16;
            circularIntArray.capacityBitmask = gapLength3;
        } else {
            circularIntArray.capacityBitmask = circularIntArray.gapLength() + i8;
            circularIntArray.tail = i7;
        }
        str.getChars(0, str.length(), (char[]) circularIntArray.elements, circularIntArray.tail);
        circularIntArray.tail = str.length() + circularIntArray.tail;
    }

    public synchronized int size() {
        return this.size;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 2:
                CircularIntArray circularIntArray = (CircularIntArray) this.values;
                if (circularIntArray == null) {
                    return (String) this.timestamps;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.timestamps, 0, this.first);
                sb.append((char[]) circularIntArray.elements, 0, circularIntArray.tail);
                char[] cArr = (char[]) circularIntArray.elements;
                int i = circularIntArray.capacityBitmask;
                sb.append(cArr, i, circularIntArray.head - i);
                String str = (String) this.timestamps;
                sb.append((CharSequence) str, this.size, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public TimedValueQueue(int i, byte b) {
        this.$r8$classId = i;
        switch (i) {
            case 2:
                break;
            default:
                this.timestamps = new long[10];
                this.values = new Object[10];
                break;
        }
    }

    public TimedValueQueue(int i) {
        this.$r8$classId = 3;
        this.timestamps = new TrackEncryptionBox[i];
        this.size = 0;
    }
}
