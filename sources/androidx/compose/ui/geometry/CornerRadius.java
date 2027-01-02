package androidx.compose.ui.geometry;

import androidx.compose.ui.text.TextRangeKt;
import androidx.tracing.Trace;

/* loaded from: classes.dex */
public abstract class CornerRadius {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Zero = Trace.CornerRadius(0.0f, 0.0f);

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m274equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getX-impl, reason: not valid java name */
    public static final float m275getXimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: getY-impl, reason: not valid java name */
    public static final float m276getYimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m277toStringimpl(long j) {
        if (m275getXimpl(j) == m276getYimpl(j)) {
            return "CornerRadius.circular(" + TextRangeKt.toStringAsFixed(m275getXimpl(j)) + ')';
        }
        return "CornerRadius.elliptical(" + TextRangeKt.toStringAsFixed(m275getXimpl(j)) + ", " + TextRangeKt.toStringAsFixed(m276getYimpl(j)) + ')';
    }
}
