package androidx.compose.ui.text.input;

/* loaded from: classes.dex */
public final class ImeAction {
    public final int value;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m541equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m542toStringimpl(int i) {
        return m541equalsimpl0(i, -1) ? "Unspecified" : m541equalsimpl0(i, 0) ? "None" : m541equalsimpl0(i, 1) ? "Default" : m541equalsimpl0(i, 2) ? "Go" : m541equalsimpl0(i, 3) ? "Search" : m541equalsimpl0(i, 4) ? "Send" : m541equalsimpl0(i, 5) ? "Previous" : m541equalsimpl0(i, 6) ? "Next" : m541equalsimpl0(i, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ImeAction) {
            return this.value == ((ImeAction) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m542toStringimpl(this.value);
    }
}
