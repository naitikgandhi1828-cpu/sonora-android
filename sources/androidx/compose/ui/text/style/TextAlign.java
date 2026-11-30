package androidx.compose.ui.text.style;

/* loaded from: classes.dex */
public final class TextAlign {
    public final int value;

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m554equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m555toStringimpl(int i) {
        return m554equalsimpl0(i, 1) ? "Left" : m554equalsimpl0(i, 2) ? "Right" : m554equalsimpl0(i, 3) ? "Center" : m554equalsimpl0(i, 4) ? "Justify" : m554equalsimpl0(i, 5) ? "Start" : m554equalsimpl0(i, 6) ? "End" : m554equalsimpl0(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TextAlign) {
            return this.value == ((TextAlign) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m555toStringimpl(this.value);
    }
}
