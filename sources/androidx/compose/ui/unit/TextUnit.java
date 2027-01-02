package androidx.compose.ui.unit;

/* loaded from: classes.dex */
public final class TextUnit {
    public static final TextUnitType[] TextUnitTypes = {new TextUnitType(0), new TextUnitType(4294967296L), new TextUnitType(8589934592L)};
    public static final long Unspecified = TextUnitKt.pack(Float.NaN, 0);
    public final long packedValue;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m588equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m589getTypeUIouoOA(long j) {
        return TextUnitTypes[(int) ((j & 1095216660480L) >>> 32)].type;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    public static final float m590getValueimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m591toStringimpl(long j) {
        long m589getTypeUIouoOA = m589getTypeUIouoOA(j);
        if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 0L)) {
            return "Unspecified";
        }
        if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 4294967296L)) {
            return m590getValueimpl(j) + ".sp";
        }
        if (!TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 8589934592L)) {
            return "Invalid";
        }
        return m590getValueimpl(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TextUnit) {
            return this.packedValue == ((TextUnit) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m591toStringimpl(this.packedValue);
    }
}
