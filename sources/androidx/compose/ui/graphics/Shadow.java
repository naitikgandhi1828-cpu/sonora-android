package androidx.compose.ui.graphics;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;

/* loaded from: classes.dex */
public final class Shadow {
    public static final Shadow None = new Shadow(0.0f, ColorKt.Color(4278190080L), 0);
    public final float blurRadius;
    public final long color;
    public final long offset;

    public Shadow(float f, long j, long j2) {
        this.color = j;
        this.offset = j2;
        this.blurRadius = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) obj;
        return Color.m314equalsimpl0(this.color, shadow.color) && Offset.m279equalsimpl0(this.offset, shadow.offset) && this.blurRadius == shadow.blurRadius;
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Float.hashCode(this.blurRadius) + Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.color) * 31, 31, this.offset);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        Scale$$ExternalSyntheticOutline0.m(this.color, sb, ", offset=");
        sb.append((Object) Offset.m287toStringimpl(this.offset));
        sb.append(", blurRadius=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.blurRadius, ')');
    }
}
