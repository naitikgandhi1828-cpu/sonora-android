package androidx.compose.runtime.snapshots;

import coil.util.Contexts;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public final class SnapshotIdSet implements Iterable, KMappedMarker {
    public static final SnapshotIdSet EMPTY = new SnapshotIdSet(0, 0, 0, null);
    public final int[] belowBound;
    public final int lowerBound;
    public final long lowerSet;
    public final long upperSet;

    public SnapshotIdSet(long j, long j2, int i, int[] iArr) {
        this.upperSet = j;
        this.lowerSet = j2;
        this.lowerBound = i;
        this.belowBound = iArr;
    }

    public final SnapshotIdSet andNot(SnapshotIdSet snapshotIdSet) {
        int[] iArr;
        SnapshotIdSet snapshotIdSet2 = EMPTY;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet2;
        }
        int i = snapshotIdSet.lowerBound;
        int[] iArr2 = snapshotIdSet.belowBound;
        long j = snapshotIdSet.lowerSet;
        long j2 = snapshotIdSet.upperSet;
        int i2 = this.lowerBound;
        if (i == i2 && iArr2 == (iArr = this.belowBound)) {
            return new SnapshotIdSet(this.upperSet & (~j2), this.lowerSet & (~j), i2, iArr);
        }
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                this = this.clear(i3);
            }
        }
        int i4 = snapshotIdSet.lowerBound;
        if (j != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if (((1 << i5) & j) != 0) {
                    this = this.clear(i5 + i4);
                }
            }
        }
        if (j2 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    this = this.clear(i6 + 64 + i4);
                }
            }
        }
        return this;
    }

    public final SnapshotIdSet clear(int i) {
        int[] iArr;
        int binarySearch;
        int i2 = this.lowerBound;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 64) {
            long j = 1 << i3;
            long j2 = this.lowerSet;
            if ((j2 & j) != 0) {
                return new SnapshotIdSet(this.upperSet, j2 & (~j), i2, this.belowBound);
            }
        } else if (i3 >= 64 && i3 < 128) {
            long j3 = 1 << (i3 - 64);
            long j4 = this.upperSet;
            if ((j4 & j3) != 0) {
                return new SnapshotIdSet((~j3) & j4, this.lowerSet, i2, this.belowBound);
            }
        } else if (i3 < 0 && (iArr = this.belowBound) != null && (binarySearch = SnapshotIdSetKt.binarySearch(iArr, i)) >= 0) {
            int length = iArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, null);
            }
            int[] iArr2 = new int[i4];
            if (binarySearch > 0) {
                ArraysKt.copyInto(0, 0, binarySearch, iArr, iArr2);
            }
            if (binarySearch < i4) {
                ArraysKt.copyInto(binarySearch, binarySearch + 1, length, iArr, iArr2);
            }
            return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
        }
        return this;
    }

    public final boolean get(int i) {
        int[] iArr;
        int i2 = i - this.lowerBound;
        if (i2 >= 0 && i2 < 64) {
            return (this.lowerSet & (1 << i2)) != 0;
        }
        if (i2 >= 64 && i2 < 128) {
            return (this.upperSet & (1 << (i2 - 64))) != 0;
        }
        if (i2 <= 0 && (iArr = this.belowBound) != null) {
            return SnapshotIdSetKt.binarySearch(iArr, i) >= 0;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Contexts.iterator(new SnapshotIdSet$iterator$1(this, null));
    }

    public final SnapshotIdSet or(SnapshotIdSet snapshotIdSet) {
        int[] iArr;
        SnapshotIdSet snapshotIdSet2 = this;
        SnapshotIdSet snapshotIdSet3 = snapshotIdSet;
        SnapshotIdSet snapshotIdSet4 = EMPTY;
        if (snapshotIdSet3 == snapshotIdSet4) {
            return snapshotIdSet2;
        }
        if (snapshotIdSet2 == snapshotIdSet4) {
            return snapshotIdSet3;
        }
        int i = snapshotIdSet3.lowerBound;
        long j = snapshotIdSet2.lowerSet;
        long j2 = snapshotIdSet2.upperSet;
        int[] iArr2 = snapshotIdSet3.belowBound;
        long j3 = snapshotIdSet3.lowerSet;
        long j4 = snapshotIdSet3.upperSet;
        int i2 = snapshotIdSet2.lowerBound;
        if (i == i2 && iArr2 == (iArr = snapshotIdSet2.belowBound)) {
            return new SnapshotIdSet(j2 | j4, j | j3, i2, iArr);
        }
        int[] iArr3 = snapshotIdSet2.belowBound;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i3 : iArr3) {
                    snapshotIdSet3 = snapshotIdSet3.set(i3);
                }
            }
            int i4 = snapshotIdSet2.lowerBound;
            if (j != 0) {
                for (int i5 = 0; i5 < 64; i5++) {
                    if (((1 << i5) & j) != 0) {
                        snapshotIdSet3 = snapshotIdSet3.set(i5 + i4);
                    }
                }
            }
            if (j2 != 0) {
                for (int i6 = 0; i6 < 64; i6++) {
                    if (((1 << i6) & j2) != 0) {
                        snapshotIdSet3 = snapshotIdSet3.set(i6 + 64 + i4);
                    }
                }
            }
            return snapshotIdSet3;
        }
        if (iArr2 != null) {
            for (int i7 : iArr2) {
                snapshotIdSet2 = snapshotIdSet2.set(i7);
            }
        }
        int i8 = snapshotIdSet3.lowerBound;
        if (j3 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j3) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(i9 + i8);
                }
            }
        }
        if (j4 == 0) {
            return snapshotIdSet2;
        }
        for (int i10 = 0; i10 < 64; i10++) {
            if (((1 << i10) & j4) != 0) {
                snapshotIdSet2 = snapshotIdSet2.set(i10 + 64 + i8);
            }
        }
        return snapshotIdSet2;
    }

    public final SnapshotIdSet set(int i) {
        int i2;
        long j;
        int i3 = this.lowerBound;
        int i4 = i - i3;
        long j2 = this.lowerSet;
        if (i4 < 0 || i4 >= 64) {
            long j3 = this.upperSet;
            if (i4 < 64 || i4 >= 128) {
                int[] iArr = this.belowBound;
                if (i4 < 128) {
                    if (iArr == null) {
                        return new SnapshotIdSet(j3, j2, i3, new int[]{i});
                    }
                    int binarySearch = SnapshotIdSetKt.binarySearch(iArr, i);
                    if (binarySearch < 0) {
                        int i5 = -(binarySearch + 1);
                        int length = iArr.length;
                        int[] iArr2 = new int[length + 1];
                        ArraysKt.copyInto(0, 0, i5, iArr, iArr2);
                        ArraysKt.copyInto(i5 + 1, i5, length, iArr, iArr2);
                        iArr2[i5] = i;
                        return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
                    }
                } else if (!get(i)) {
                    int i6 = ((i + 1) / 64) * 64;
                    int i7 = this.lowerBound;
                    ArrayList arrayList = null;
                    long j4 = j3;
                    while (true) {
                        if (i7 >= i6) {
                            i2 = i7;
                            j = j2;
                            break;
                        }
                        if (j2 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArr != null) {
                                    for (int i8 : iArr) {
                                        arrayList.add(Integer.valueOf(i8));
                                    }
                                }
                            }
                            for (int i9 = 0; i9 < 64; i9++) {
                                if (((1 << i9) & j2) != 0) {
                                    arrayList.add(Integer.valueOf(i9 + i7));
                                }
                            }
                        }
                        if (j4 == 0) {
                            i2 = i6;
                            j = 0;
                            break;
                        }
                        i7 += 64;
                        j2 = j4;
                        j4 = 0;
                    }
                    if (arrayList != null) {
                        iArr = CollectionsKt.toIntArray(arrayList);
                    }
                    return new SnapshotIdSet(j4, j, i2, iArr).set(i);
                }
            } else {
                long j5 = 1 << (i4 - 64);
                if ((j3 & j5) == 0) {
                    return new SnapshotIdSet(j5 | j3, j2, i3, this.belowBound);
                }
            }
        } else {
            long j6 = 1 << i4;
            if ((j2 & j6) == 0) {
                return new SnapshotIdSet(this.upperSet, j2 | j6, i3, this.belowBound);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
