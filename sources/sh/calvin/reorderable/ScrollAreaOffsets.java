package sh.calvin.reorderable;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class ScrollAreaOffsets {
    public final float end;
    public final float start;

    public ScrollAreaOffsets(float f, float f2) {
        this.start = f;
        this.end = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollAreaOffsets)) {
            return false;
        }
        ScrollAreaOffsets scrollAreaOffsets = (ScrollAreaOffsets) obj;
        return Float.compare(this.start, scrollAreaOffsets.start) == 0 && Float.compare(this.end, scrollAreaOffsets.end) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.end) + (Float.hashCode(this.start) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollAreaOffsets(start=");
        sb.append(this.start);
        sb.append(", end=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.end, ')');
    }
}
