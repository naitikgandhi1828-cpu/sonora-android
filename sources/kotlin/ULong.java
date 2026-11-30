package kotlin;

import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class ULong implements Comparable {
    public final long data;

    public /* synthetic */ ULong(long j) {
        this.data = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((ULong) obj).data;
        long j2 = this.data ^ Long.MIN_VALUE;
        long j3 = j ^ Long.MIN_VALUE;
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ULong) {
            return this.data == ((ULong) obj).data;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.data);
    }

    public final String toString() {
        long j = this.data;
        if (j >= 0) {
            Okio.checkRadix(10);
            String l = Long.toString(j, 10);
            Intrinsics.checkNotNullExpressionValue(l, "toString(...)");
            return l;
        }
        long j2 = 10;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        Okio.checkRadix(10);
        String l2 = Long.toString(j3, 10);
        Intrinsics.checkNotNullExpressionValue(l2, "toString(...)");
        Okio.checkRadix(10);
        String l3 = Long.toString(j4, 10);
        Intrinsics.checkNotNullExpressionValue(l3, "toString(...)");
        return l2.concat(l3);
    }
}
