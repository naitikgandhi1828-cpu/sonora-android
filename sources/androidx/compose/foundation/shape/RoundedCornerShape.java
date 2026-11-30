package androidx.compose.foundation.shape;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.tracing.Trace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RoundedCornerShape implements Shape {
    public final CornerSize bottomEnd;
    public final CornerSize bottomStart;
    public final CornerSize topEnd;
    public final CornerSize topStart;

    public RoundedCornerShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        this.topStart = cornerSize;
        this.topEnd = cornerSize2;
        this.bottomEnd = cornerSize3;
        this.bottomStart = cornerSize4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.foundation.shape.CornerSize] */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.foundation.shape.CornerSize] */
    public static RoundedCornerShape copy$default(RoundedCornerShape roundedCornerShape, DpCornerSize dpCornerSize, DpCornerSize dpCornerSize2, DpCornerSize dpCornerSize3, int i) {
        DpCornerSize dpCornerSize4 = dpCornerSize;
        if ((i & 1) != 0) {
            dpCornerSize4 = roundedCornerShape.topStart;
        }
        CornerSize cornerSize = roundedCornerShape.topEnd;
        DpCornerSize dpCornerSize5 = dpCornerSize2;
        if ((i & 4) != 0) {
            dpCornerSize5 = roundedCornerShape.bottomEnd;
        }
        roundedCornerShape.getClass();
        return new RoundedCornerShape(dpCornerSize4, cornerSize, dpCornerSize5, dpCornerSize3);
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public final Outline mo11createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        float mo128toPxTmRCtEA = this.topStart.mo128toPxTmRCtEA(j, density);
        float mo128toPxTmRCtEA2 = this.topEnd.mo128toPxTmRCtEA(j, density);
        float mo128toPxTmRCtEA3 = this.bottomEnd.mo128toPxTmRCtEA(j, density);
        float mo128toPxTmRCtEA4 = this.bottomStart.mo128toPxTmRCtEA(j, density);
        float m293getMinDimensionimpl = Size.m293getMinDimensionimpl(j);
        float f = mo128toPxTmRCtEA + mo128toPxTmRCtEA4;
        if (f > m293getMinDimensionimpl) {
            float f2 = m293getMinDimensionimpl / f;
            mo128toPxTmRCtEA *= f2;
            mo128toPxTmRCtEA4 *= f2;
        }
        float f3 = mo128toPxTmRCtEA2 + mo128toPxTmRCtEA3;
        if (f3 > m293getMinDimensionimpl) {
            float f4 = m293getMinDimensionimpl / f3;
            mo128toPxTmRCtEA2 *= f4;
            mo128toPxTmRCtEA3 *= f4;
        }
        if (mo128toPxTmRCtEA < 0.0f || mo128toPxTmRCtEA2 < 0.0f || mo128toPxTmRCtEA3 < 0.0f || mo128toPxTmRCtEA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + mo128toPxTmRCtEA + ", topEnd = " + mo128toPxTmRCtEA2 + ", bottomEnd = " + mo128toPxTmRCtEA3 + ", bottomStart = " + mo128toPxTmRCtEA4 + ")!").toString());
        }
        if (mo128toPxTmRCtEA + mo128toPxTmRCtEA2 + mo128toPxTmRCtEA3 + mo128toPxTmRCtEA4 == 0.0f) {
            return new Outline.Rectangle(IntSizeKt.m585Recttz77jQw(0L, j));
        }
        Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(0L, j);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f5 = layoutDirection == layoutDirection2 ? mo128toPxTmRCtEA : mo128toPxTmRCtEA2;
        long CornerRadius = Trace.CornerRadius(f5, f5);
        if (layoutDirection == layoutDirection2) {
            mo128toPxTmRCtEA = mo128toPxTmRCtEA2;
        }
        long CornerRadius2 = Trace.CornerRadius(mo128toPxTmRCtEA, mo128toPxTmRCtEA);
        float f6 = layoutDirection == layoutDirection2 ? mo128toPxTmRCtEA3 : mo128toPxTmRCtEA4;
        long CornerRadius3 = Trace.CornerRadius(f6, f6);
        if (layoutDirection != layoutDirection2) {
            mo128toPxTmRCtEA4 = mo128toPxTmRCtEA3;
        }
        return new Outline.Rounded(new RoundRect(m585Recttz77jQw.left, m585Recttz77jQw.top, m585Recttz77jQw.right, m585Recttz77jQw.bottom, CornerRadius, CornerRadius2, CornerRadius3, Trace.CornerRadius(mo128toPxTmRCtEA4, mo128toPxTmRCtEA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundedCornerShape)) {
            return false;
        }
        RoundedCornerShape roundedCornerShape = (RoundedCornerShape) obj;
        if (!Intrinsics.areEqual(this.topStart, roundedCornerShape.topStart)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.topEnd, roundedCornerShape.topEnd)) {
            return false;
        }
        if (Intrinsics.areEqual(this.bottomEnd, roundedCornerShape.bottomEnd)) {
            return Intrinsics.areEqual(this.bottomStart, roundedCornerShape.bottomStart);
        }
        return false;
    }

    public final int hashCode() {
        return this.bottomStart.hashCode() + ((this.bottomEnd.hashCode() + ((this.topEnd.hashCode() + (this.topStart.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.topStart + ", topEnd = " + this.topEnd + ", bottomEnd = " + this.bottomEnd + ", bottomStart = " + this.bottomStart + ')';
    }
}
