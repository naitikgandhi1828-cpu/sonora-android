package androidx.compose.ui.text.font;

/* loaded from: classes.dex */
public final class FontSynthesis {
    public final int value;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m539equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m540toStringimpl(int i) {
        return m539equalsimpl0(i, 0) ? "None" : m539equalsimpl0(i, 1) ? "All" : m539equalsimpl0(i, 2) ? "Weight" : m539equalsimpl0(i, 3) ? "Style" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof FontSynthesis) {
            return this.value == ((FontSynthesis) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m540toStringimpl(this.value);
    }
}
