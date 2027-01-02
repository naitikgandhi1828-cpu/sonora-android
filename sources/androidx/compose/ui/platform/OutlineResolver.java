package androidx.compose.ui.platform;

import android.graphics.Outline;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OutlineResolver {
    public boolean cacheIsDirty;
    public final Outline cachedOutline;
    public AndroidPath cachedRrectPath;
    public androidx.compose.ui.graphics.Outline outline;
    public boolean outlineNeeded;
    public Path outlinePath;
    public long rectSize;
    public long rectTopLeft;
    public float roundedCornerRadius;
    public Path tmpPath;
    public RoundRect tmpRoundRect;
    public boolean usePathForClip;

    public OutlineResolver() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.cachedOutline = outline;
        this.rectTopLeft = 0L;
        this.rectSize = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (androidx.compose.ui.geometry.CornerRadius.m275getXimpl(r5.topLeftCornerRadius) == r2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void clipToOutline(Canvas canvas) {
        updateCache();
        Path path = this.outlinePath;
        if (path != null) {
            canvas.mo297clipPathmtrdDE(path, 1);
            return;
        }
        float f = this.roundedCornerRadius;
        if (f <= 0.0f) {
            canvas.mo298clipRectN_I0leg(Offset.m281getXimpl(this.rectTopLeft), Offset.m282getYimpl(this.rectTopLeft), Offset.m281getXimpl(this.rectTopLeft) + Size.m294getWidthimpl(this.rectSize), Offset.m282getYimpl(this.rectTopLeft) + Size.m292getHeightimpl(this.rectSize), 1);
            return;
        }
        Path path2 = this.tmpPath;
        RoundRect roundRect = this.tmpRoundRect;
        if (path2 != null) {
            long j = this.rectTopLeft;
            long j2 = this.rectSize;
            if (roundRect != null && TextUnitKt.isSimple(roundRect)) {
                if (roundRect.left == Offset.m281getXimpl(j)) {
                    if (roundRect.top == Offset.m282getYimpl(j)) {
                        if (roundRect.right == Size.m294getWidthimpl(j2) + Offset.m281getXimpl(j)) {
                            if (roundRect.bottom == Size.m292getHeightimpl(j2) + Offset.m282getYimpl(j)) {
                            }
                        }
                    }
                }
            }
        }
        float m281getXimpl = Offset.m281getXimpl(this.rectTopLeft);
        float m282getYimpl = Offset.m282getYimpl(this.rectTopLeft);
        float m294getWidthimpl = Size.m294getWidthimpl(this.rectSize) + Offset.m281getXimpl(this.rectTopLeft);
        float m292getHeightimpl = Size.m292getHeightimpl(this.rectSize) + Offset.m282getYimpl(this.rectTopLeft);
        float f2 = this.roundedCornerRadius;
        long CornerRadius = Trace.CornerRadius(f2, f2);
        long CornerRadius2 = Trace.CornerRadius(CornerRadius.m275getXimpl(CornerRadius), CornerRadius.m276getYimpl(CornerRadius));
        RoundRect roundRect2 = new RoundRect(m281getXimpl, m282getYimpl, m294getWidthimpl, m292getHeightimpl, CornerRadius2, CornerRadius2, CornerRadius2, CornerRadius2);
        if (path2 == null) {
            path2 = ColorKt.Path();
        } else {
            ((AndroidPath) path2).reset();
        }
        Path.addRoundRect$default(path2, roundRect2);
        this.tmpRoundRect = roundRect2;
        this.tmpPath = path2;
        canvas.mo297clipPathmtrdDE(path2, 1);
    }

    public final Outline getAndroidOutline() {
        updateCache();
        if (this.outlineNeeded) {
            return this.cachedOutline;
        }
        return null;
    }

    /* renamed from: update-S_szKao, reason: not valid java name */
    public final boolean m503updateS_szKao(androidx.compose.ui.graphics.Outline outline, float f, boolean z, float f2, long j) {
        this.cachedOutline.setAlpha(f);
        boolean areEqual = Intrinsics.areEqual(this.outline, outline);
        boolean z2 = !areEqual;
        if (!areEqual) {
            this.outline = outline;
            this.cacheIsDirty = true;
        }
        this.rectSize = j;
        boolean z3 = outline != null && (z || f2 > 0.0f);
        if (this.outlineNeeded != z3) {
            this.outlineNeeded = z3;
            this.cacheIsDirty = true;
        }
        return z2;
    }

    public final void updateCache() {
        if (this.cacheIsDirty) {
            this.rectTopLeft = 0L;
            this.roundedCornerRadius = 0.0f;
            this.outlinePath = null;
            this.cacheIsDirty = false;
            this.usePathForClip = false;
            androidx.compose.ui.graphics.Outline outline = this.outline;
            Outline outline2 = this.cachedOutline;
            if (outline == null || !this.outlineNeeded || Size.m294getWidthimpl(this.rectSize) <= 0.0f || Size.m292getHeightimpl(this.rectSize) <= 0.0f) {
                outline2.setEmpty();
                return;
            }
            if (outline instanceof Outline.Rectangle) {
                Rect rect = ((Outline.Rectangle) outline).rect;
                float f = rect.left;
                float f2 = rect.top;
                this.rectTopLeft = TsUtil.Offset(f, f2);
                this.rectSize = FragmentManager$FragmentIntentSenderContract.Size(rect.getWidth(), rect.getHeight());
                outline2.setRect(Math.round(f), Math.round(f2), Math.round(rect.right), Math.round(rect.bottom));
                return;
            }
            if (!(outline instanceof Outline.Rounded)) {
                if (outline instanceof Outline.Generic) {
                    updateCacheWithPath(((Outline.Generic) outline).path);
                    return;
                }
                return;
            }
            RoundRect roundRect = ((Outline.Rounded) outline).roundRect;
            float m275getXimpl = CornerRadius.m275getXimpl(roundRect.topLeftCornerRadius);
            float f3 = roundRect.left;
            float f4 = roundRect.top;
            this.rectTopLeft = TsUtil.Offset(f3, f4);
            this.rectSize = FragmentManager$FragmentIntentSenderContract.Size(roundRect.getWidth(), roundRect.getHeight());
            if (TextUnitKt.isSimple(roundRect)) {
                this.cachedOutline.setRoundRect(Math.round(f3), Math.round(f4), Math.round(roundRect.right), Math.round(roundRect.bottom), m275getXimpl);
                this.roundedCornerRadius = m275getXimpl;
                return;
            }
            AndroidPath androidPath = this.cachedRrectPath;
            if (androidPath == null) {
                androidPath = ColorKt.Path();
                this.cachedRrectPath = androidPath;
            }
            androidPath.reset();
            Path.addRoundRect$default(androidPath, roundRect);
            updateCacheWithPath(androidPath);
        }
    }

    public final void updateCacheWithPath(Path path) {
        if (!(path instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        android.graphics.Path path2 = ((AndroidPath) path).internalPath;
        this.cachedOutline.setConvexPath(path2);
        this.usePathForClip = !r1.canClip();
        this.outlinePath = path;
    }
}
