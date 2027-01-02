package androidx.compose.ui.text.input;

/* loaded from: classes.dex */
public final class KeyboardCapitalization {
    public final int value;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m543equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m544toStringimpl(int i) {
        return m543equalsimpl0(i, -1) ? "Unspecified" : m543equalsimpl0(i, 0) ? "None" : m543equalsimpl0(i, 1) ? "Characters" : m543equalsimpl0(i, 2) ? "Words" : m543equalsimpl0(i, 3) ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof KeyboardCapitalization) {
            return this.value == ((KeyboardCapitalization) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m544toStringimpl(this.value);
    }
}
