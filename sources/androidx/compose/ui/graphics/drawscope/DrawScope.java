package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.ImageLoader$Builder;

/* loaded from: classes.dex */
public interface DrawScope extends Density {
    /* renamed from: drawCircle-V9BoPsw$default, reason: not valid java name */
    static /* synthetic */ void m378drawCircleV9BoPsw$default(DrawScope drawScope, ShaderBrush shaderBrush, float f, long j, Stroke stroke, int i) {
        DrawStyle drawStyle = stroke;
        if ((i & 16) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        drawScope.mo367drawCircleV9BoPsw(shaderBrush, f, j, 1.0f, drawStyle, null, 3);
    }

    /* renamed from: drawImage-gbVJVH8$default, reason: not valid java name */
    static void m381drawImagegbVJVH8$default(LayoutNodeDrawScope layoutNodeDrawScope, AndroidImageBitmap androidImageBitmap, BlendModeColorFilter blendModeColorFilter) {
        Fill fill = Fill.INSTANCE;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        canvasDrawScope.drawParams.canvas.mo301drawImaged4ec7I(androidImageBitmap, 0L, canvasDrawScope.m365configurePaintswdJneE(null, fill, 1.0f, blendModeColorFilter, 3, 1));
    }

    /* renamed from: drawPath-GBMwjPU$default, reason: not valid java name */
    static /* synthetic */ void m383drawPathGBMwjPU$default(DrawScope drawScope, Path path, Brush brush, float f, Stroke stroke, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        DrawStyle drawStyle = stroke;
        if ((i & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        drawScope.mo371drawPathGBMwjPU(path, brush, f2, drawStyle, null, (i & 32) != 0 ? 3 : 0);
    }

    /* renamed from: drawPath-LG529CI$default, reason: not valid java name */
    static /* synthetic */ void m384drawPathLG529CI$default(DrawScope drawScope, Path path, long j, float f, DrawStyle drawStyle, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        drawScope.mo372drawPathLG529CI(path, j, f2, drawStyle, null, 3);
    }

    /* renamed from: drawRect-AsUm42w$default, reason: not valid java name */
    static /* synthetic */ void m385drawRectAsUm42w$default(DrawScope drawScope, Brush brush, long j, long j2, float f, DrawStyle drawStyle, int i) {
        long j3 = (i & 2) != 0 ? 0L : j;
        drawScope.mo373drawRectAsUm42w(brush, j3, (i & 4) != 0 ? m389offsetSizePENXr5M(drawScope.mo391getSizeNHjbRc(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? Fill.INSTANCE : drawStyle, null, 3);
    }

    /* renamed from: drawRect-n-J9OG0$default, reason: not valid java name */
    static /* synthetic */ void m386drawRectnJ9OG0$default(DrawScope drawScope, long j, long j2, long j3, float f, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        drawScope.mo374drawRectnJ9OG0(j, j4, (i & 4) != 0 ? m389offsetSizePENXr5M(drawScope.mo391getSizeNHjbRc(), j4) : j3, (i & 8) != 0 ? 1.0f : f, Fill.INSTANCE, null, (i & 64) != 0 ? 3 : 0);
    }

    /* renamed from: drawRoundRect-ZuiqVtQ$default, reason: not valid java name */
    static void m387drawRoundRectZuiqVtQ$default(DrawScope drawScope, Brush brush, long j, long j2, long j3, DrawStyle drawStyle, int i) {
        long j4 = (i & 2) != 0 ? 0L : j;
        drawScope.mo375drawRoundRectZuiqVtQ(brush, j4, (i & 4) != 0 ? m389offsetSizePENXr5M(drawScope.mo391getSizeNHjbRc(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? Fill.INSTANCE : drawStyle, null, 3);
    }

    /* renamed from: offsetSize-PENXr5M, reason: not valid java name */
    static long m389offsetSizePENXr5M(long j, long j2) {
        return FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(j) - Offset.m281getXimpl(j2), Size.m292getHeightimpl(j) - Offset.m282getYimpl(j2));
    }

    /* renamed from: drawArc-yD3GUKo */
    void mo366drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, float f3, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawCircle-V9BoPsw */
    void mo367drawCircleV9BoPsw(ShaderBrush shaderBrush, float f, long j, float f2, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawCircle-VaOC9Bg */
    void mo368drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawImage-AZ2fEMs */
    void mo369drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i, int i2);

    /* renamed from: drawLine-NGM6Ib0 */
    void mo370drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, AndroidPathEffect androidPathEffect, float f2, BlendModeColorFilter blendModeColorFilter, int i2);

    /* renamed from: drawPath-GBMwjPU */
    void mo371drawPathGBMwjPU(Path path, Brush brush, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawPath-LG529CI */
    void mo372drawPathLG529CI(Path path, long j, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawRect-AsUm42w */
    void mo373drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawRect-n-J9OG0 */
    void mo374drawRectnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawRoundRect-ZuiqVtQ */
    void mo375drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: drawRoundRect-u-Aw5IA */
    void mo376drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, BlendModeColorFilter blendModeColorFilter, int i);

    /* renamed from: getCenter-F1C5BW0, reason: not valid java name */
    default long mo390getCenterF1C5BW0() {
        return FragmentManager$FragmentIntentSenderContract.m614getCenteruvyYCjk(getDrawContext().m649getSizeNHjbRc());
    }

    ImageLoader$Builder getDrawContext();

    LayoutDirection getLayoutDirection();

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    default long mo391getSizeNHjbRc() {
        return getDrawContext().m649getSizeNHjbRc();
    }
}
