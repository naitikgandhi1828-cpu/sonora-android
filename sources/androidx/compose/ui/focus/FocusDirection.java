package androidx.compose.ui.focus;

/* loaded from: classes.dex */
public final class FocusDirection {
    public final int value;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m254equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m255toStringimpl(int i) {
        return m254equalsimpl0(i, 1) ? "Next" : m254equalsimpl0(i, 2) ? "Previous" : m254equalsimpl0(i, 3) ? "Left" : m254equalsimpl0(i, 4) ? "Right" : m254equalsimpl0(i, 5) ? "Up" : m254equalsimpl0(i, 6) ? "Down" : m254equalsimpl0(i, 7) ? "Enter" : m254equalsimpl0(i, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof FocusDirection) {
            return this.value == ((FocusDirection) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m255toStringimpl(this.value);
    }
}
