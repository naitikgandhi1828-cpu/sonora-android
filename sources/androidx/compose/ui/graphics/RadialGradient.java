package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class RadialGradient extends ShaderBrush {
    public final long center;
    public final ArrayList colors;
    public final float radius;
    public final ArrayList stops;
    public final int tileMode;

    public RadialGradient(ArrayList arrayList, ArrayList arrayList2, long j, float f, int i) {
        this.colors = arrayList;
        this.stops = arrayList2;
        this.center = j;
        this.radius = f;
        this.tileMode = i;
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public final Shader mo310createShaderuvyYCjk(long j) {
        float m294getWidthimpl;
        float m292getHeightimpl;
        long j2 = this.center;
        if (TsUtil.m633isUnspecifiedk4lQ0M(j2)) {
            long m614getCenteruvyYCjk = FragmentManager$FragmentIntentSenderContract.m614getCenteruvyYCjk(j);
            m294getWidthimpl = Offset.m281getXimpl(m614getCenteruvyYCjk);
            m292getHeightimpl = Offset.m282getYimpl(m614getCenteruvyYCjk);
        } else {
            m294getWidthimpl = Offset.m281getXimpl(j2) == Float.POSITIVE_INFINITY ? Size.m294getWidthimpl(j) : Offset.m281getXimpl(j2);
            m292getHeightimpl = Offset.m282getYimpl(j2) == Float.POSITIVE_INFINITY ? Size.m292getHeightimpl(j) : Offset.m282getYimpl(j2);
        }
        long Offset = TsUtil.Offset(m294getWidthimpl, m292getHeightimpl);
        float f = this.radius;
        if (f == Float.POSITIVE_INFINITY) {
            f = Size.m293getMinDimensionimpl(j) / 2;
        }
        ArrayList arrayList = this.colors;
        ArrayList arrayList2 = this.stops;
        ColorKt.validateColorStops(arrayList2, arrayList);
        return new android.graphics.RadialGradient(Offset.m281getXimpl(Offset), Offset.m282getYimpl(Offset), f, ColorKt.makeTransparentColors(arrayList), ColorKt.makeTransparentStops(arrayList2, arrayList), ColorKt.m335toAndroidTileMode0vamqd0(this.tileMode));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) obj;
        return this.colors.equals(radialGradient.colors) && this.stops.equals(radialGradient.stops) && Offset.m279equalsimpl0(this.center, radialGradient.center) && this.radius == radialGradient.radius && ColorKt.m329equalsimpl0$5(this.tileMode, radialGradient.tileMode);
    }

    public final int hashCode() {
        return Integer.hashCode(this.tileMode) + Scale$$ExternalSyntheticOutline0.m(this.radius, Scale$$ExternalSyntheticOutline0.m((this.stops.hashCode() + (this.colors.hashCode() * 31)) * 31, 31, this.center), 31);
    }

    public final String toString() {
        String str;
        long j = this.center;
        String str2 = "";
        if (TsUtil.m632isSpecifiedk4lQ0M(j)) {
            str = "center=" + ((Object) Offset.m287toStringimpl(j)) + ", ";
        } else {
            str = "";
        }
        float f = this.radius;
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            str2 = "radius=" + f + ", ";
        }
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) ColorKt.m338toStringimpl(this.tileMode)) + ')';
    }
}
