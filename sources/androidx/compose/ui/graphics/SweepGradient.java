package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class SweepGradient extends ShaderBrush {
    public final long center;
    public final ArrayList colors;
    public final ArrayList stops;

    public SweepGradient(long j, ArrayList arrayList, ArrayList arrayList2) {
        this.center = j;
        this.colors = arrayList;
        this.stops = arrayList2;
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public final Shader mo310createShaderuvyYCjk(long j) {
        long Offset;
        long j2 = this.center;
        if (TsUtil.m633isUnspecifiedk4lQ0M(j2)) {
            Offset = FragmentManager$FragmentIntentSenderContract.m614getCenteruvyYCjk(j);
        } else {
            Offset = TsUtil.Offset(Offset.m281getXimpl(j2) == Float.POSITIVE_INFINITY ? Size.m294getWidthimpl(j) : Offset.m281getXimpl(j2), Offset.m282getYimpl(j2) == Float.POSITIVE_INFINITY ? Size.m292getHeightimpl(j) : Offset.m282getYimpl(j2));
        }
        ArrayList arrayList = this.colors;
        ArrayList arrayList2 = this.stops;
        ColorKt.validateColorStops(arrayList2, arrayList);
        return new android.graphics.SweepGradient(Offset.m281getXimpl(Offset), Offset.m282getYimpl(Offset), ColorKt.makeTransparentColors(arrayList), ColorKt.makeTransparentStops(arrayList2, arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SweepGradient)) {
            return false;
        }
        SweepGradient sweepGradient = (SweepGradient) obj;
        return Offset.m279equalsimpl0(this.center, sweepGradient.center) && this.colors.equals(sweepGradient.colors) && this.stops.equals(sweepGradient.stops);
    }

    public final int hashCode() {
        return this.stops.hashCode() + ((this.colors.hashCode() + (Long.hashCode(this.center) * 31)) * 31);
    }

    public final String toString() {
        String str;
        long j = this.center;
        if (TsUtil.m632isSpecifiedk4lQ0M(j)) {
            str = "center=" + ((Object) Offset.m287toStringimpl(j)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.colors + ", stops=" + this.stops + ')';
    }
}
