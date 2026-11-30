package androidx.compose.ui.graphics.painter;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BitmapPainter extends Painter {
    public float alpha;
    public BlendModeColorFilter colorFilter;
    public int filterQuality = 1;
    public final AndroidImageBitmap image;
    public final long size;
    public final long srcOffset;
    public final long srcSize;

    public BitmapPainter(AndroidImageBitmap androidImageBitmap, long j, long j2) {
        int i;
        int i2;
        this.image = androidImageBitmap;
        this.srcOffset = j;
        this.srcSize = j2;
        if (((int) (j >> 32)) < 0 || ((int) (j & 4294967295L)) < 0 || (i = (int) (j2 >> 32)) < 0 || (i2 = (int) (j2 & 4294967295L)) < 0 || i > androidImageBitmap.bitmap.getWidth() || i2 > androidImageBitmap.bitmap.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.size = j2;
        this.alpha = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.alpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.colorFilter = blendModeColorFilter;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) obj;
        return Intrinsics.areEqual(this.image, bitmapPainter.image) && IntOffset.m578equalsimpl0(this.srcOffset, bitmapPainter.srcOffset) && IntSize.m582equalsimpl0(this.srcSize, bitmapPainter.srcSize) && ColorKt.m326equalsimpl0$2(this.filterQuality, bitmapPainter.filterQuality);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public final long mo394getIntrinsicSizeNHjbRc() {
        return IntSizeKt.m587toSizeozmzZPI(this.size);
    }

    public final int hashCode() {
        return Integer.hashCode(this.filterQuality) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.image.hashCode() * 31, 31, this.srcOffset), 31, this.srcSize);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        long IntSize = IntSizeKt.IntSize(Math.round(Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc())), Math.round(Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc())));
        float f = this.alpha;
        BlendModeColorFilter blendModeColorFilter = this.colorFilter;
        int i = this.filterQuality;
        layoutNodeDrawScope.mo369drawImageAZ2fEMs(this.image, (r32 & 2) != 0 ? 0L : this.srcOffset, r4, (r32 & 8) != 0 ? 0L : 0L, (r32 & 16) != 0 ? this.srcSize : IntSize, (r32 & 32) != 0 ? 1.0f : f, Fill.INSTANCE, (r32 & 128) != 0 ? null : blendModeColorFilter, 3, (r32 & 512) != 0 ? 1 : i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.image);
        sb.append(", srcOffset=");
        sb.append((Object) IntOffset.m581toStringimpl(this.srcOffset));
        sb.append(", srcSize=");
        sb.append((Object) IntSize.m583toStringimpl(this.srcSize));
        sb.append(", filterQuality=");
        int i = this.filterQuality;
        sb.append((Object) (ColorKt.m326equalsimpl0$2(i, 0) ? "None" : ColorKt.m326equalsimpl0$2(i, 1) ? "Low" : ColorKt.m326equalsimpl0$2(i, 2) ? "Medium" : ColorKt.m326equalsimpl0$2(i, 3) ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
