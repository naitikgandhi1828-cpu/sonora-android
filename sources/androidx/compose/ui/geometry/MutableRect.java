package androidx.compose.ui.geometry;

import androidx.compose.ui.text.TextRangeKt;

/* loaded from: classes.dex */
public final class MutableRect {
    public float bottom;
    public float left;
    public float right;
    public float top;

    public final void intersect(float f, float f2, float f3, float f4) {
        this.left = Math.max(f, this.left);
        this.top = Math.max(f2, this.top);
        this.right = Math.min(f3, this.right);
        this.bottom = Math.min(f4, this.bottom);
    }

    public final boolean isEmpty() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public final String toString() {
        return "MutableRect(" + TextRangeKt.toStringAsFixed(this.left) + ", " + TextRangeKt.toStringAsFixed(this.top) + ", " + TextRangeKt.toStringAsFixed(this.right) + ", " + TextRangeKt.toStringAsFixed(this.bottom) + ')';
    }
}
