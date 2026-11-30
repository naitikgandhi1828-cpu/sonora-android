package androidx.compose.ui.graphics.drawscope;

import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.LayoutDirection;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class CanvasDrawScope implements DrawScope {
    public final ImageLoader$Builder drawContext;
    public final DrawParams drawParams;
    public Dispatcher fillPaint;
    public Dispatcher strokePaint;

    public final class DrawParams {
        public Canvas canvas;
        public Density density;
        public LayoutDirection layoutDirection;
        public long size;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) obj;
            return Intrinsics.areEqual(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && Intrinsics.areEqual(this.canvas, drawParams.canvas) && Size.m291equalsimpl0(this.size, drawParams.size);
        }

        public final int hashCode() {
            return Long.hashCode(this.size) + ((this.canvas.hashCode() + ((this.layoutDirection.hashCode() + (this.density.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) Size.m296toStringimpl(this.size)) + ')';
        }
    }

    public CanvasDrawScope() {
        DensityImpl densityImpl = DrawStyle.DefaultDensity;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        EmptyCanvas emptyCanvas = new EmptyCanvas();
        DrawParams drawParams = new DrawParams();
        drawParams.density = densityImpl;
        drawParams.layoutDirection = layoutDirection;
        drawParams.canvas = emptyCanvas;
        drawParams.size = 0L;
        this.drawParams = drawParams;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.options = this;
        imageLoader$Builder.applicationContext = new DrawResult(imageLoader$Builder);
        this.drawContext = imageLoader$Builder;
    }

    /* renamed from: configurePaint-2qPWKa0$default, reason: not valid java name */
    public static Dispatcher m364configurePaint2qPWKa0$default(CanvasDrawScope canvasDrawScope, long j, DrawStyle drawStyle, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        Dispatcher selectPaint = canvasDrawScope.selectPaint(drawStyle);
        if (f != 1.0f) {
            j = Scale$$ExternalSyntheticOutline0.m(f, j, j);
        }
        if (!Color.m314equalsimpl0(ColorKt.Color(((Paint) selectPaint.executorServiceOrNull).getColor()), j)) {
            selectPaint.m751setColor8_81llA(j);
        }
        if (((Shader) selectPaint.readyAsyncCalls) != null) {
            selectPaint.setShader(null);
        }
        if (!Intrinsics.areEqual((BlendModeColorFilter) selectPaint.runningAsyncCalls, blendModeColorFilter)) {
            selectPaint.setColorFilter(blendModeColorFilter);
        }
        if (!ColorKt.m324equalsimpl0(selectPaint.maxRequestsPerHost, i)) {
            selectPaint.m750setBlendModes9anfk8(i);
        }
        if (!ColorKt.m326equalsimpl0$2(((Paint) selectPaint.executorServiceOrNull).isFilterBitmap() ? 1 : 0, 1)) {
            selectPaint.m752setFilterQualityvDHp3xo(1);
        }
        return selectPaint;
    }

    /* renamed from: configurePaint-swdJneE, reason: not valid java name */
    public final Dispatcher m365configurePaintswdJneE(Brush brush, DrawStyle drawStyle, float f, BlendModeColorFilter blendModeColorFilter, int i, int i2) {
        Dispatcher selectPaint = selectPaint(drawStyle);
        if (brush != null) {
            brush.mo309applyToPq9zytI(f, mo391getSizeNHjbRc(), selectPaint);
        } else {
            if (((Shader) selectPaint.readyAsyncCalls) != null) {
                selectPaint.setShader(null);
            }
            long Color = ColorKt.Color(((Paint) selectPaint.executorServiceOrNull).getColor());
            long j = Color.Black;
            if (!Color.m314equalsimpl0(Color, j)) {
                selectPaint.m751setColor8_81llA(j);
            }
            if (((Paint) selectPaint.executorServiceOrNull).getAlpha() / 255.0f != f) {
                selectPaint.setAlpha(f);
            }
        }
        if (!Intrinsics.areEqual((BlendModeColorFilter) selectPaint.runningAsyncCalls, blendModeColorFilter)) {
            selectPaint.setColorFilter(blendModeColorFilter);
        }
        if (!ColorKt.m324equalsimpl0(selectPaint.maxRequestsPerHost, i)) {
            selectPaint.m750setBlendModes9anfk8(i);
        }
        if (!ColorKt.m326equalsimpl0$2(((Paint) selectPaint.executorServiceOrNull).isFilterBitmap() ? 1 : 0, i2)) {
            selectPaint.m752setFilterQualityvDHp3xo(i2);
        }
        return selectPaint;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-yD3GUKo, reason: not valid java name */
    public final void mo366drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, float f3, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawArc(Offset.m281getXimpl(j2), Offset.m282getYimpl(j2), Size.m294getWidthimpl(j3) + Offset.m281getXimpl(j2), Size.m292getHeightimpl(j3) + Offset.m282getYimpl(j2), f, f2, m364configurePaint2qPWKa0$default(this, j, drawStyle, f3, blendModeColorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-V9BoPsw, reason: not valid java name */
    public final void mo367drawCircleV9BoPsw(ShaderBrush shaderBrush, float f, long j, float f2, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.mo300drawCircle9KIMszo(f, j, m365configurePaintswdJneE(shaderBrush, drawStyle, f2, blendModeColorFilter, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-VaOC9Bg, reason: not valid java name */
    public final void mo368drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.mo300drawCircle9KIMszo(f, j2, m364configurePaint2qPWKa0$default(this, j, drawStyle, f2, blendModeColorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-AZ2fEMs, reason: not valid java name */
    public final void mo369drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i, int i2) {
        this.drawParams.canvas.mo302drawImageRectHPBpro0(androidImageBitmap, j, j2, j3, j4, m365configurePaintswdJneE(null, drawStyle, f, blendModeColorFilter, i, i2));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-NGM6Ib0, reason: not valid java name */
    public final void mo370drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, AndroidPathEffect androidPathEffect, float f2, BlendModeColorFilter blendModeColorFilter, int i2) {
        Canvas canvas = this.drawParams.canvas;
        Dispatcher dispatcher = this.strokePaint;
        if (dispatcher == null) {
            dispatcher = ColorKt.Paint();
            dispatcher.m755setStylek9PVt8s(1);
            this.strokePaint = dispatcher;
        }
        long m = f2 == 1.0f ? j : Scale$$ExternalSyntheticOutline0.m(f2, j, j);
        if (!Color.m314equalsimpl0(ColorKt.Color(((Paint) dispatcher.executorServiceOrNull).getColor()), m)) {
            dispatcher.m751setColor8_81llA(m);
        }
        if (((Shader) dispatcher.readyAsyncCalls) != null) {
            dispatcher.setShader(null);
        }
        if (!Intrinsics.areEqual((BlendModeColorFilter) dispatcher.runningAsyncCalls, blendModeColorFilter)) {
            dispatcher.setColorFilter(blendModeColorFilter);
        }
        if (!ColorKt.m324equalsimpl0(dispatcher.maxRequestsPerHost, i2)) {
            dispatcher.m750setBlendModes9anfk8(i2);
        }
        Paint paint = (Paint) dispatcher.executorServiceOrNull;
        if (paint.getStrokeWidth() != f) {
            dispatcher.setStrokeWidth(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) dispatcher.executorServiceOrNull).setStrokeMiter(4.0f);
        }
        if (!ColorKt.m327equalsimpl0$3(dispatcher.m748getStrokeCapKaPHkGw(), i)) {
            dispatcher.m753setStrokeCapBeK7IIE(i);
        }
        if (!ColorKt.m328equalsimpl0$4(dispatcher.m749getStrokeJoinLxFBmk8(), 0)) {
            dispatcher.m754setStrokeJoinWw9F2mQ(0);
        }
        if (!Intrinsics.areEqual((AndroidPathEffect) dispatcher.runningSyncCalls, androidPathEffect)) {
            dispatcher.setPathEffect(androidPathEffect);
        }
        if (!ColorKt.m326equalsimpl0$2(paint.isFilterBitmap() ? 1 : 0, 1)) {
            dispatcher.m752setFilterQualityvDHp3xo(1);
        }
        canvas.mo303drawLineWko1d7g(j2, j3, dispatcher);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-GBMwjPU, reason: not valid java name */
    public final void mo371drawPathGBMwjPU(Path path, Brush brush, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawPath(path, m365configurePaintswdJneE(brush, drawStyle, f, blendModeColorFilter, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-LG529CI, reason: not valid java name */
    public final void mo372drawPathLG529CI(Path path, long j, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawPath(path, m364configurePaint2qPWKa0$default(this, j, drawStyle, f, blendModeColorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-AsUm42w, reason: not valid java name */
    public final void mo373drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawRect(Offset.m281getXimpl(j), Offset.m282getYimpl(j), Size.m294getWidthimpl(j2) + Offset.m281getXimpl(j), Size.m292getHeightimpl(j2) + Offset.m282getYimpl(j), m365configurePaintswdJneE(brush, drawStyle, f, blendModeColorFilter, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-n-J9OG0, reason: not valid java name */
    public final void mo374drawRectnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawRect(Offset.m281getXimpl(j2), Offset.m282getYimpl(j2), Size.m294getWidthimpl(j3) + Offset.m281getXimpl(j2), Size.m292getHeightimpl(j3) + Offset.m282getYimpl(j2), m364configurePaint2qPWKa0$default(this, j, drawStyle, f, blendModeColorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-ZuiqVtQ, reason: not valid java name */
    public final void mo375drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawRoundRect(Offset.m281getXimpl(j), Offset.m282getYimpl(j), Size.m294getWidthimpl(j2) + Offset.m281getXimpl(j), Size.m292getHeightimpl(j2) + Offset.m282getYimpl(j), CornerRadius.m275getXimpl(j3), CornerRadius.m276getYimpl(j3), m365configurePaintswdJneE(brush, drawStyle, f, blendModeColorFilter, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-u-Aw5IA, reason: not valid java name */
    public final void mo376drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.drawRoundRect(Offset.m281getXimpl(j2), Offset.m282getYimpl(j2), Size.m294getWidthimpl(j3) + Offset.m281getXimpl(j2), Size.m292getHeightimpl(j3) + Offset.m282getYimpl(j2), CornerRadius.m275getXimpl(j4), CornerRadius.m276getYimpl(j4), m364configurePaint2qPWKa0$default(this, j, drawStyle, f, blendModeColorFilter, i));
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.drawParams.density.getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final ImageLoader$Builder getDrawContext() {
        return this.drawContext;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.drawParams.density.getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection getLayoutDirection() {
        return this.drawParams.layoutDirection;
    }

    public final Dispatcher selectPaint(DrawStyle drawStyle) {
        if (Intrinsics.areEqual(drawStyle, Fill.INSTANCE)) {
            Dispatcher dispatcher = this.fillPaint;
            if (dispatcher != null) {
                return dispatcher;
            }
            Dispatcher Paint = ColorKt.Paint();
            Paint.m755setStylek9PVt8s(0);
            this.fillPaint = Paint;
            return Paint;
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new HttpException();
        }
        Dispatcher dispatcher2 = this.strokePaint;
        if (dispatcher2 == null) {
            dispatcher2 = ColorKt.Paint();
            dispatcher2.m755setStylek9PVt8s(1);
            this.strokePaint = dispatcher2;
        }
        Paint paint = (Paint) dispatcher2.executorServiceOrNull;
        float strokeWidth = paint.getStrokeWidth();
        Stroke stroke = (Stroke) drawStyle;
        float f = stroke.width;
        if (strokeWidth != f) {
            dispatcher2.setStrokeWidth(f);
        }
        int m748getStrokeCapKaPHkGw = dispatcher2.m748getStrokeCapKaPHkGw();
        int i = stroke.cap;
        if (!ColorKt.m327equalsimpl0$3(m748getStrokeCapKaPHkGw, i)) {
            dispatcher2.m753setStrokeCapBeK7IIE(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = stroke.miter;
        if (strokeMiter != f2) {
            ((Paint) dispatcher2.executorServiceOrNull).setStrokeMiter(f2);
        }
        int m749getStrokeJoinLxFBmk8 = dispatcher2.m749getStrokeJoinLxFBmk8();
        int i2 = stroke.join;
        if (!ColorKt.m328equalsimpl0$4(m749getStrokeJoinLxFBmk8, i2)) {
            dispatcher2.m754setStrokeJoinWw9F2mQ(i2);
        }
        AndroidPathEffect androidPathEffect = (AndroidPathEffect) dispatcher2.runningSyncCalls;
        AndroidPathEffect androidPathEffect2 = stroke.pathEffect;
        if (!Intrinsics.areEqual(androidPathEffect, androidPathEffect2)) {
            dispatcher2.setPathEffect(androidPathEffect2);
        }
        return dispatcher2;
    }
}
