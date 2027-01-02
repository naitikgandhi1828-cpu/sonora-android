package androidx.compose.ui.graphics.drawscope;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Stroke extends DrawStyle {
    public final int cap;
    public final int join;
    public final float miter;
    public final AndroidPathEffect pathEffect;
    public final float width;

    public Stroke(float f, float f2, int i, int i2, AndroidPathEffect androidPathEffect, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        androidPathEffect = (i3 & 16) != 0 ? null : androidPathEffect;
        this.width = f;
        this.miter = f2;
        this.cap = i;
        this.join = i2;
        this.pathEffect = androidPathEffect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Stroke)) {
            return false;
        }
        Stroke stroke = (Stroke) obj;
        return this.width == stroke.width && this.miter == stroke.miter && ColorKt.m327equalsimpl0$3(this.cap, stroke.cap) && ColorKt.m328equalsimpl0$4(this.join, stroke.join) && Intrinsics.areEqual(this.pathEffect, stroke.pathEffect);
    }

    public final int hashCode() {
        int m = Transition$$ExternalSyntheticOutline0.m(this.join, Transition$$ExternalSyntheticOutline0.m(this.cap, Scale$$ExternalSyntheticOutline0.m(this.miter, Float.hashCode(this.width) * 31, 31), 31), 31);
        AndroidPathEffect androidPathEffect = this.pathEffect;
        return m + (androidPathEffect != null ? androidPathEffect.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.width);
        sb.append(", miter=");
        sb.append(this.miter);
        sb.append(", cap=");
        int i = this.cap;
        String str = "Unknown";
        sb.append((Object) (ColorKt.m327equalsimpl0$3(i, 0) ? "Butt" : ColorKt.m327equalsimpl0$3(i, 1) ? "Round" : ColorKt.m327equalsimpl0$3(i, 2) ? "Square" : "Unknown"));
        sb.append(", join=");
        int i2 = this.join;
        if (ColorKt.m328equalsimpl0$4(i2, 0)) {
            str = "Miter";
        } else if (ColorKt.m328equalsimpl0$4(i2, 1)) {
            str = "Round";
        } else if (ColorKt.m328equalsimpl0$4(i2, 2)) {
            str = "Bevel";
        }
        sb.append((Object) str);
        sb.append(", pathEffect=");
        sb.append(this.pathEffect);
        sb.append(')');
        return sb.toString();
    }
}
