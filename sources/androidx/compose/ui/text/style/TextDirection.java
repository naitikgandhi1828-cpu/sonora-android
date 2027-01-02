package androidx.compose.ui.text.style;

/* loaded from: classes.dex */
public final class TextDirection {
    public final int value;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m556equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m557toStringimpl(int i) {
        return m556equalsimpl0(i, 1) ? "Ltr" : m556equalsimpl0(i, 2) ? "Rtl" : m556equalsimpl0(i, 3) ? "Content" : m556equalsimpl0(i, 4) ? "ContentOrLtr" : m556equalsimpl0(i, 5) ? "ContentOrRtl" : m556equalsimpl0(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TextDirection) {
            return this.value == ((TextDirection) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m557toStringimpl(this.value);
    }
}
