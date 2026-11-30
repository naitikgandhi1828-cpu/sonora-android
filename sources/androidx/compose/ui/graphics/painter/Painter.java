package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public abstract class Painter {
    public BlendModeColorFilter colorFilter;
    public Dispatcher layerPaint;
    public boolean useLayer;
    public float alpha = 1.0f;
    public LayoutDirection layoutDirection = LayoutDirection.Ltr;

    public abstract boolean applyAlpha(float f);

    public abstract boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter);

    public void applyLayoutDirection(LayoutDirection layoutDirection) {
    }

    /* renamed from: draw-x_KDEd0, reason: not valid java name */
    public final void m395drawx_KDEd0(LayoutNodeDrawScope layoutNodeDrawScope, long j, float f, BlendModeColorFilter blendModeColorFilter) {
        if (this.alpha != f) {
            if (!applyAlpha(f)) {
                if (f == 1.0f) {
                    Dispatcher dispatcher = this.layerPaint;
                    if (dispatcher != null) {
                        dispatcher.setAlpha(f);
                    }
                    this.useLayer = false;
                } else {
                    Dispatcher dispatcher2 = this.layerPaint;
                    if (dispatcher2 == null) {
                        dispatcher2 = ColorKt.Paint();
                        this.layerPaint = dispatcher2;
                    }
                    dispatcher2.setAlpha(f);
                    this.useLayer = true;
                }
            }
            this.alpha = f;
        }
        if (!Intrinsics.areEqual(this.colorFilter, blendModeColorFilter)) {
            if (!applyColorFilter(blendModeColorFilter)) {
                if (blendModeColorFilter == null) {
                    Dispatcher dispatcher3 = this.layerPaint;
                    if (dispatcher3 != null) {
                        dispatcher3.setColorFilter(null);
                    }
                    this.useLayer = false;
                } else {
                    Dispatcher dispatcher4 = this.layerPaint;
                    if (dispatcher4 == null) {
                        dispatcher4 = ColorKt.Paint();
                        this.layerPaint = dispatcher4;
                    }
                    dispatcher4.setColorFilter(blendModeColorFilter);
                    this.useLayer = true;
                }
            }
            this.colorFilter = blendModeColorFilter;
        }
        LayoutDirection layoutDirection = layoutNodeDrawScope.getLayoutDirection();
        if (this.layoutDirection != layoutDirection) {
            applyLayoutDirection(layoutDirection);
            this.layoutDirection = layoutDirection;
        }
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        float m294getWidthimpl = Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()) - Size.m294getWidthimpl(j);
        float m292getHeightimpl = Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()) - Size.m292getHeightimpl(j);
        ((DrawResult) canvasDrawScope.drawContext.applicationContext).inset(0.0f, 0.0f, m294getWidthimpl, m292getHeightimpl);
        if (f > 0.0f) {
            try {
                if (Size.m294getWidthimpl(j) > 0.0f && Size.m292getHeightimpl(j) > 0.0f) {
                    if (this.useLayer) {
                        Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(0L, FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(j), Size.m292getHeightimpl(j)));
                        Canvas canvas = layoutNodeDrawScope.canvasDrawScope.drawContext.getCanvas();
                        Dispatcher dispatcher5 = this.layerPaint;
                        if (dispatcher5 == null) {
                            dispatcher5 = ColorKt.Paint();
                            this.layerPaint = dispatcher5;
                        }
                        try {
                            canvas.saveLayer(m585Recttz77jQw, dispatcher5);
                            onDraw(layoutNodeDrawScope);
                            canvas.restore();
                        } catch (Throwable th) {
                            canvas.restore();
                            throw th;
                        }
                    } else {
                        onDraw(layoutNodeDrawScope);
                    }
                }
            } catch (Throwable th2) {
                ((DrawResult) canvasDrawScope.drawContext.applicationContext).inset(-0.0f, -0.0f, -m294getWidthimpl, -m292getHeightimpl);
                throw th2;
            }
        }
        ((DrawResult) canvasDrawScope.drawContext.applicationContext).inset(-0.0f, -0.0f, -m294getWidthimpl, -m292getHeightimpl);
    }

    /* renamed from: getIntrinsicSize-NH-jbRc */
    public abstract long mo394getIntrinsicSizeNHjbRc();

    public abstract void onDraw(LayoutNodeDrawScope layoutNodeDrawScope);
}
