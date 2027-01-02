package kotlin.time;

import coil.util.Collections;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class Duration implements Comparable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long INFINITE;
    public static final long NEG_INFINITE;
    public final long rawValue;

    static {
        int i = DurationJvmKt.$r8$clinit;
        INFINITE = DurationKt.durationOfMillis(4611686018427387903L);
        NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);
    }

    /* renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    public static final long m723addValuesMixedRangesUwyO8pc(long j, long j2) {
        long j3 = 1000000;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return DurationKt.durationOfMillis(Collections.coerceIn(j5, -4611686018427387903L, 4611686018427387903L));
        }
        long j6 = ((j5 * j3) + (j2 - (j4 * j3))) << 1;
        int i = DurationJvmKt.$r8$clinit;
        return j6;
    }

    /* renamed from: appendFractional-impl, reason: not valid java name */
    public static final void m724appendFractionalimpl(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String padStart = StringsKt.padStart(String.valueOf(i2), i3);
            int i4 = -1;
            int length = padStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (padStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) padStart, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) padStart, 0, i6);
            }
        }
        sb.append(str);
    }

    /* renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m725getNanosecondsComponentimpl(long j) {
        if (m726isInfiniteimpl(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    /* renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m726isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m727plusLRDsOJo(long j, long j2) {
        if (m726isInfiniteimpl(j)) {
            if (!m726isInfiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m726isInfiniteimpl(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m723addValuesMixedRangesUwyO8pc(j >> 1, j2 >> 1) : m723addValuesMixedRangesUwyO8pc(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        if (i != 0) {
            return DurationKt.durationOfMillisNormalized(j3);
        }
        if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
            return DurationKt.durationOfMillis(j3 / 1000000);
        }
        long j4 = j3 << 1;
        int i2 = DurationJvmKt.$r8$clinit;
        return j4;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m728toLongimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        DurationUnit sourceUnit = (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        return unit.timeUnit.convert(j2, sourceUnit.timeUnit);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((Duration) obj).rawValue;
        long j2 = this.rawValue;
        long j3 = j2 ^ j;
        int i = 1;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i2 = (((int) j2) & 1) - (((int) j) & 1);
            return j2 < 0 ? -i2 : i2;
        }
        if (j2 < j) {
            i = -1;
        } else if (j2 == j) {
            i = 0;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Duration) {
            return this.rawValue == ((Duration) obj).rawValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.rawValue);
    }

    public final String toString() {
        boolean z;
        int m728toLongimpl;
        int i;
        long j = this.rawValue;
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean z2 = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append('-');
        }
        if (j < 0) {
            j = (((int) j) & 1) + ((-(j >> 1)) << 1);
            int i2 = DurationJvmKt.$r8$clinit;
        }
        long m728toLongimpl2 = m728toLongimpl(j, DurationUnit.DAYS);
        int m728toLongimpl3 = m726isInfiniteimpl(j) ? 0 : (int) (m728toLongimpl(j, DurationUnit.HOURS) % 24);
        if (m726isInfiniteimpl(j)) {
            z = z2;
            m728toLongimpl = 0;
        } else {
            z = z2;
            m728toLongimpl = (int) (m728toLongimpl(j, DurationUnit.MINUTES) % 60);
        }
        int m728toLongimpl4 = m726isInfiniteimpl(j) ? 0 : (int) (m728toLongimpl(j, DurationUnit.SECONDS) % 60);
        int m725getNanosecondsComponentimpl = m725getNanosecondsComponentimpl(j);
        boolean z3 = m728toLongimpl2 != 0;
        boolean z4 = m728toLongimpl3 != 0;
        boolean z5 = m728toLongimpl != 0;
        boolean z6 = (m728toLongimpl4 == 0 && m725getNanosecondsComponentimpl == 0) ? false : true;
        if (z3) {
            sb.append(m728toLongimpl2);
            sb.append('d');
            i = 1;
        } else {
            i = 0;
        }
        if (z4 || (z3 && (z5 || z6))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m728toLongimpl3);
            sb.append('h');
            i = i3;
        }
        if (z5 || (z6 && (z4 || z3))) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m728toLongimpl);
            sb.append('m');
            i = i4;
        }
        if (z6) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (m728toLongimpl4 != 0 || z3 || z4 || z5) {
                m724appendFractionalimpl(sb, m728toLongimpl4, m725getNanosecondsComponentimpl, 9, "s", false);
            } else if (m725getNanosecondsComponentimpl >= 1000000) {
                m724appendFractionalimpl(sb, m725getNanosecondsComponentimpl / 1000000, m725getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (m725getNanosecondsComponentimpl >= 1000) {
                m724appendFractionalimpl(sb, m725getNanosecondsComponentimpl / 1000, m725getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(m725getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i = i5;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
