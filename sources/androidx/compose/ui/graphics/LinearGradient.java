package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.media3.extractor.ts.TsUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LinearGradient extends ShaderBrush {
    public final List colors;
    public final long end;
    public final long start;
    public final ArrayList stops;
    public final int tileMode;

    public LinearGradient(List list, ArrayList arrayList, long j, long j2, int i) {
        this.colors = list;
        this.stops = arrayList;
        this.start = j;
        this.end = j2;
        this.tileMode = i;
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public final Shader mo310createShaderuvyYCjk(long j) {
        long j2 = this.start;
        float m294getWidthimpl = Offset.m281getXimpl(j2) == Float.POSITIVE_INFINITY ? Size.m294getWidthimpl(j) : Offset.m281getXimpl(j2);
        float m292getHeightimpl = Offset.m282getYimpl(j2) == Float.POSITIVE_INFINITY ? Size.m292getHeightimpl(j) : Offset.m282getYimpl(j2);
        long j3 = this.end;
        float m294getWidthimpl2 = Offset.m281getXimpl(j3) == Float.POSITIVE_INFINITY ? Size.m294getWidthimpl(j) : Offset.m281getXimpl(j3);
        float m292getHeightimpl2 = Offset.m282getYimpl(j3) == Float.POSITIVE_INFINITY ? Size.m292getHeightimpl(j) : Offset.m282getYimpl(j3);
        long Offset = TsUtil.Offset(m294getWidthimpl, m292getHeightimpl);
        long Offset2 = TsUtil.Offset(m294getWidthimpl2, m292getHeightimpl2);
        ArrayList arrayList = this.stops;
        List list = this.colors;
        ColorKt.validateColorStops(arrayList, list);
        return new android.graphics.LinearGradient(Offset.m281getXimpl(Offset), Offset.m282getYimpl(Offset), Offset.m281getXimpl(Offset2), Offset.m282getYimpl(Offset2), ColorKt.makeTransparentColors(list), ColorKt.makeTransparentStops(arrayList, list), ColorKt.m335toAndroidTileMode0vamqd0(this.tileMode));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinearGradient)) {
            return false;
        }
        LinearGradient linearGradient = (LinearGradient) obj;
        return Intrinsics.areEqual(this.colors, linearGradient.colors) && Intrinsics.areEqual(this.stops, linearGradient.stops) && Offset.m279equalsimpl0(this.start, linearGradient.start) && Offset.m279equalsimpl0(this.end, linearGradient.end) && ColorKt.m329equalsimpl0$5(this.tileMode, linearGradient.tileMode);
    }

    public final int hashCode() {
        int hashCode = this.colors.hashCode() * 31;
        ArrayList arrayList = this.stops;
        return Integer.hashCode(this.tileMode) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((hashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.start), 31, this.end);
    }

    public final String toString() {
        String str;
        long j = this.start;
        String str2 = "";
        if (TsUtil.m631isFinitek4lQ0M(j)) {
            str = "start=" + ((Object) Offset.m287toStringimpl(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.end;
        if (TsUtil.m631isFinitek4lQ0M(j2)) {
            str2 = "end=" + ((Object) Offset.m287toStringimpl(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) ColorKt.m338toStringimpl(this.tileMode)) + ')';
    }
}
