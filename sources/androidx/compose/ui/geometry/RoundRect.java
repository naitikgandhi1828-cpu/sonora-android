package androidx.compose.ui.geometry;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.TextRangeKt;
import androidx.tracing.Trace;

/* loaded from: classes.dex */
public final class RoundRect {
    public final float bottom;
    public final long bottomLeftCornerRadius;
    public final long bottomRightCornerRadius;
    public final float left;
    public final float right;
    public final float top;
    public final long topLeftCornerRadius;
    public final long topRightCornerRadius;

    static {
        long j = CornerRadius.Zero;
        Trace.CornerRadius(CornerRadius.m275getXimpl(j), CornerRadius.m276getYimpl(j));
    }

    public RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.topLeftCornerRadius = j;
        this.topRightCornerRadius = j2;
        this.bottomRightCornerRadius = j3;
        this.bottomLeftCornerRadius = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) obj;
        return Float.compare(this.left, roundRect.left) == 0 && Float.compare(this.top, roundRect.top) == 0 && Float.compare(this.right, roundRect.right) == 0 && Float.compare(this.bottom, roundRect.bottom) == 0 && CornerRadius.m274equalsimpl0(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && CornerRadius.m274equalsimpl0(this.topRightCornerRadius, roundRect.topRightCornerRadius) && CornerRadius.m274equalsimpl0(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && CornerRadius.m274equalsimpl0(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    public final float getHeight() {
        return this.bottom - this.top;
    }

    public final float getWidth() {
        return this.right - this.left;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(this.bottom, Scale$$ExternalSyntheticOutline0.m(this.right, Scale$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.left) * 31, 31), 31), 31);
        int i = CornerRadius.$r8$clinit;
        return Long.hashCode(this.bottomLeftCornerRadius) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(m, 31, this.topLeftCornerRadius), 31, this.topRightCornerRadius), 31, this.bottomRightCornerRadius);
    }

    public final String toString() {
        String str = TextRangeKt.toStringAsFixed(this.left) + ", " + TextRangeKt.toStringAsFixed(this.top) + ", " + TextRangeKt.toStringAsFixed(this.right) + ", " + TextRangeKt.toStringAsFixed(this.bottom);
        long j = this.topLeftCornerRadius;
        long j2 = this.topRightCornerRadius;
        boolean m274equalsimpl0 = CornerRadius.m274equalsimpl0(j, j2);
        long j3 = this.bottomRightCornerRadius;
        long j4 = this.bottomLeftCornerRadius;
        if (!m274equalsimpl0 || !CornerRadius.m274equalsimpl0(j2, j3) || !CornerRadius.m274equalsimpl0(j3, j4)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) CornerRadius.m277toStringimpl(j)) + ", topRight=" + ((Object) CornerRadius.m277toStringimpl(j2)) + ", bottomRight=" + ((Object) CornerRadius.m277toStringimpl(j3)) + ", bottomLeft=" + ((Object) CornerRadius.m277toStringimpl(j4)) + ')';
        }
        if (CornerRadius.m275getXimpl(j) == CornerRadius.m276getYimpl(j)) {
            return "RoundRect(rect=" + str + ", radius=" + TextRangeKt.toStringAsFixed(CornerRadius.m275getXimpl(j)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + TextRangeKt.toStringAsFixed(CornerRadius.m275getXimpl(j)) + ", y=" + TextRangeKt.toStringAsFixed(CornerRadius.m276getYimpl(j)) + ')';
    }
}
