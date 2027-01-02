package androidx.compose.ui.graphics;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class BlendModeColorFilter {
    public final int blendMode;
    public final long color;
    public final android.graphics.BlendModeColorFilter nativeColorFilter;

    public BlendModeColorFilter(long j, int i, android.graphics.BlendModeColorFilter blendModeColorFilter) {
        this.nativeColorFilter = blendModeColorFilter;
        this.color = j;
        this.blendMode = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlendModeColorFilter)) {
            return false;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) obj;
        return Color.m314equalsimpl0(this.color, blendModeColorFilter.color) && ColorKt.m324equalsimpl0(this.blendMode, blendModeColorFilter.blendMode);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Integer.hashCode(this.blendMode) + (Long.hashCode(this.color) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        Scale$$ExternalSyntheticOutline0.m(this.color, sb, ", blendMode=");
        int i = this.blendMode;
        sb.append((Object) (ColorKt.m324equalsimpl0(i, 0) ? "Clear" : ColorKt.m324equalsimpl0(i, 1) ? "Src" : ColorKt.m324equalsimpl0(i, 2) ? "Dst" : ColorKt.m324equalsimpl0(i, 3) ? "SrcOver" : ColorKt.m324equalsimpl0(i, 4) ? "DstOver" : ColorKt.m324equalsimpl0(i, 5) ? "SrcIn" : ColorKt.m324equalsimpl0(i, 6) ? "DstIn" : ColorKt.m324equalsimpl0(i, 7) ? "SrcOut" : ColorKt.m324equalsimpl0(i, 8) ? "DstOut" : ColorKt.m324equalsimpl0(i, 9) ? "SrcAtop" : ColorKt.m324equalsimpl0(i, 10) ? "DstAtop" : ColorKt.m324equalsimpl0(i, 11) ? "Xor" : ColorKt.m324equalsimpl0(i, 12) ? "Plus" : ColorKt.m324equalsimpl0(i, 13) ? "Modulate" : ColorKt.m324equalsimpl0(i, 14) ? "Screen" : ColorKt.m324equalsimpl0(i, 15) ? "Overlay" : ColorKt.m324equalsimpl0(i, 16) ? "Darken" : ColorKt.m324equalsimpl0(i, 17) ? "Lighten" : ColorKt.m324equalsimpl0(i, 18) ? "ColorDodge" : ColorKt.m324equalsimpl0(i, 19) ? "ColorBurn" : ColorKt.m324equalsimpl0(i, 20) ? "HardLight" : ColorKt.m324equalsimpl0(i, 21) ? "Softlight" : ColorKt.m324equalsimpl0(i, 22) ? "Difference" : ColorKt.m324equalsimpl0(i, 23) ? "Exclusion" : ColorKt.m324equalsimpl0(i, 24) ? "Multiply" : ColorKt.m324equalsimpl0(i, 25) ? "Hue" : ColorKt.m324equalsimpl0(i, 26) ? "Saturation" : ColorKt.m324equalsimpl0(i, 27) ? "Color" : ColorKt.m324equalsimpl0(i, 28) ? "Luminosity" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
