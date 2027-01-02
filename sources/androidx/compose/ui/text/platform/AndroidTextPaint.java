package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class AndroidTextPaint extends TextPaint {
    public int backingBlendMode;
    public Dispatcher backingComposePaint;
    public Brush brush;
    public Size brushSize;
    public DrawStyle drawStyle;
    public DerivedSnapshotState shaderState;
    public Shadow shadow;
    public TextDecoration textDecoration;

    public final Dispatcher getComposePaint() {
        Dispatcher dispatcher = this.backingComposePaint;
        if (dispatcher != null) {
            return dispatcher;
        }
        Dispatcher dispatcher2 = new Dispatcher(this);
        this.backingComposePaint = dispatcher2;
        return dispatcher2;
    }

    /* renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m548setBlendModes9anfk8(int i) {
        if (ColorKt.m324equalsimpl0(i, this.backingBlendMode)) {
            return;
        }
        getComposePaint().m750setBlendModes9anfk8(i);
        this.backingBlendMode = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r1 == null ? false : androidx.compose.ui.geometry.Size.m291equalsimpl0(r1.packedValue, r7)) == false) goto L17;
     */
    /* renamed from: setBrush-12SF9DM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m549setBrush12SF9DM(Brush brush, long j, float f) {
        if (brush == null) {
            this.shaderState = null;
            this.brush = null;
            this.brushSize = null;
            setShader(null);
            return;
        }
        if (brush instanceof SolidColor) {
            m550setColor8_81llA(FragmentManager$FragmentIntentSenderContract.m615modulateDxMtmZc(f, ((SolidColor) brush).value));
            return;
        }
        if (brush instanceof ShaderBrush) {
            if (Intrinsics.areEqual(this.brush, brush)) {
                Size size = this.brushSize;
            }
            if (j != 9205357640488583168L) {
                this.brush = brush;
                this.brushSize = new Size(j);
                this.shaderState = AnchoredGroupPath.derivedStateOf(new AndroidTextPaint$setBrush$1(0, j, brush));
            }
            Dispatcher composePaint = getComposePaint();
            DerivedSnapshotState derivedSnapshotState = this.shaderState;
            composePaint.setShader(derivedSnapshotState != null ? (Shader) derivedSnapshotState.getValue() : null);
            AndroidTextPaint_androidKt.setAlpha(this, f);
        }
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m550setColor8_81llA(long j) {
        if (j != 16) {
            setColor(ColorKt.m336toArgb8_81llA(j));
            this.shaderState = null;
            this.brush = null;
            this.brushSize = null;
            setShader(null);
        }
    }

    public final void setDrawStyle(DrawStyle drawStyle) {
        if (drawStyle == null || Intrinsics.areEqual(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (drawStyle.equals(Fill.INSTANCE)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (drawStyle instanceof Stroke) {
            getComposePaint().m755setStylek9PVt8s(1);
            Stroke stroke = (Stroke) drawStyle;
            getComposePaint().setStrokeWidth(stroke.width);
            ((Paint) getComposePaint().executorServiceOrNull).setStrokeMiter(stroke.miter);
            getComposePaint().m754setStrokeJoinWw9F2mQ(stroke.join);
            getComposePaint().m753setStrokeCapBeK7IIE(stroke.cap);
            getComposePaint().setPathEffect(stroke.pathEffect);
        }
    }

    public final void setShadow(Shadow shadow) {
        if (shadow == null || Intrinsics.areEqual(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (shadow.equals(Shadow.None)) {
            clearShadowLayer();
            return;
        }
        Shadow shadow2 = this.shadow;
        float f = shadow2.blurRadius;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Offset.m281getXimpl(shadow2.offset), Offset.m282getYimpl(this.shadow.offset), ColorKt.m336toArgb8_81llA(this.shadow.color));
    }

    public final void setTextDecoration(TextDecoration textDecoration) {
        if (textDecoration == null || Intrinsics.areEqual(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        int i = textDecoration.mask;
        setUnderlineText((i | 1) == i);
        TextDecoration textDecoration2 = this.textDecoration;
        textDecoration2.getClass();
        int i2 = textDecoration2.mask;
        setStrikeThruText((i2 | 2) == i2);
    }
}
