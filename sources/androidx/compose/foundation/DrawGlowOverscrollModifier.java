package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class DrawGlowOverscrollModifier extends InvertMatrixKt implements DrawModifier {
    public final /* synthetic */ int $r8$classId = 1;
    public final EdgeEffectWrapper edgeEffectWrapper;
    public Object overscrollConfig;
    public final AndroidEdgeEffectOverscrollEffect overscrollEffect;

    public DrawGlowOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, EdgeEffectWrapper edgeEffectWrapper) {
        this.overscrollEffect = androidEdgeEffectOverscrollEffect;
        this.edgeEffectWrapper = edgeEffectWrapper;
    }

    public static boolean drawWithRotation(float f, EdgeEffect edgeEffect, RecordingCanvas recordingCanvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(recordingCanvas);
        }
        int save = recordingCanvas.save();
        recordingCanvas.rotate(f);
        boolean draw = edgeEffect.draw(recordingCanvas);
        recordingCanvas.restoreToCount(save);
        return draw;
    }

    /* renamed from: drawWithRotationAndOffset-ubNVwUQ, reason: not valid java name */
    public static boolean m32drawWithRotationAndOffsetubNVwUQ(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f);
        canvas.translate(Offset.m281getXimpl(j), Offset.m282getYimpl(j));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        float f;
        boolean z;
        float f2;
        float f3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                long mo391getSizeNHjbRc = canvasDrawScope.mo391getSizeNHjbRc();
                AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.overscrollEffect;
                androidEdgeEffectOverscrollEffect.m31updateSizeuvyYCjk$foundation_release(mo391getSizeNHjbRc);
                if (Size.m295isEmptyimpl(canvasDrawScope.mo391getSizeNHjbRc())) {
                    layoutNodeDrawScope.drawContent();
                    return;
                }
                layoutNodeDrawScope.drawContent();
                androidEdgeEffectOverscrollEffect.redrawSignal.getValue();
                Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvasDrawScope.drawContext.getCanvas());
                EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
                boolean isAnimating = EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect);
                PaddingValues paddingValues = ((OverscrollConfiguration) this.overscrollConfig).drawPadding;
                boolean m32drawWithRotationAndOffsetubNVwUQ = isAnimating ? m32drawWithRotationAndOffsetubNVwUQ(270.0f, TsUtil.Offset(-Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()), layoutNodeDrawScope.mo59toPx0680j_4(paddingValues.mo83calculateLeftPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()))), edgeEffectWrapper.getOrCreateLeftEffect(), nativeCanvas) : false;
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) {
                    m32drawWithRotationAndOffsetubNVwUQ = m32drawWithRotationAndOffsetubNVwUQ(0.0f, TsUtil.Offset(0.0f, layoutNodeDrawScope.mo59toPx0680j_4(paddingValues.mo85calculateTopPaddingD9Ej5fM())), edgeEffectWrapper.getOrCreateTopEffect(), nativeCanvas) || m32drawWithRotationAndOffsetubNVwUQ;
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) {
                    m32drawWithRotationAndOffsetubNVwUQ = m32drawWithRotationAndOffsetubNVwUQ(90.0f, TsUtil.Offset(0.0f, layoutNodeDrawScope.mo59toPx0680j_4(paddingValues.mo84calculateRightPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection())) + (-((float) MathKt.roundToInt(Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()))))), edgeEffectWrapper.getOrCreateRightEffect(), nativeCanvas) || m32drawWithRotationAndOffsetubNVwUQ;
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) {
                    m32drawWithRotationAndOffsetubNVwUQ = m32drawWithRotationAndOffsetubNVwUQ(180.0f, TsUtil.Offset(-Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()), (-Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc())) + layoutNodeDrawScope.mo59toPx0680j_4(paddingValues.mo82calculateBottomPaddingD9Ej5fM())), edgeEffectWrapper.getOrCreateBottomEffect(), nativeCanvas) || m32drawWithRotationAndOffsetubNVwUQ;
                }
                if (m32drawWithRotationAndOffsetubNVwUQ) {
                    androidEdgeEffectOverscrollEffect.invalidateOverscroll$foundation_release();
                    return;
                }
                return;
            default:
                CanvasDrawScope canvasDrawScope2 = layoutNodeDrawScope.canvasDrawScope;
                long mo391getSizeNHjbRc2 = canvasDrawScope2.mo391getSizeNHjbRc();
                AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect2 = this.overscrollEffect;
                androidEdgeEffectOverscrollEffect2.m31updateSizeuvyYCjk$foundation_release(mo391getSizeNHjbRc2);
                if (Size.m295isEmptyimpl(canvasDrawScope2.mo391getSizeNHjbRc())) {
                    layoutNodeDrawScope.drawContent();
                    return;
                }
                androidEdgeEffectOverscrollEffect2.redrawSignal.getValue();
                float mo59toPx0680j_4 = layoutNodeDrawScope.mo59toPx0680j_4(ClipScrollableContainerKt.MaxSupportedElevation);
                Canvas nativeCanvas2 = AndroidCanvas_androidKt.getNativeCanvas(canvasDrawScope2.drawContext.getCanvas());
                EdgeEffectWrapper edgeEffectWrapper2 = this.edgeEffectWrapper;
                boolean z2 = EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.topEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper2.topEffectNegation) || EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.bottomEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper2.bottomEffectNegation);
                boolean z3 = EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.leftEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper2.leftEffectNegation) || EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.rightEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper2.rightEffectNegation);
                if (z2 && z3) {
                    getRenderNode().setPosition(0, 0, nativeCanvas2.getWidth(), nativeCanvas2.getHeight());
                } else if (z2) {
                    getRenderNode().setPosition(0, 0, (MathKt.roundToInt(mo59toPx0680j_4) * 2) + nativeCanvas2.getWidth(), nativeCanvas2.getHeight());
                } else {
                    if (!z3) {
                        layoutNodeDrawScope.drawContent();
                        return;
                    }
                    getRenderNode().setPosition(0, 0, nativeCanvas2.getWidth(), (MathKt.roundToInt(mo59toPx0680j_4) * 2) + nativeCanvas2.getHeight());
                }
                RecordingCanvas beginRecording = getRenderNode().beginRecording();
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.leftEffectNegation)) {
                    EdgeEffect edgeEffect = edgeEffectWrapper2.leftEffectNegation;
                    if (edgeEffect == null) {
                        edgeEffect = edgeEffectWrapper2.createEdgeEffect();
                        edgeEffectWrapper2.leftEffectNegation = edgeEffect;
                    }
                    drawWithRotation(90.0f, edgeEffect, beginRecording);
                    edgeEffect.finish();
                }
                boolean isAnimating2 = EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.leftEffect);
                Api31Impl api31Impl = Api31Impl.INSTANCE;
                if (isAnimating2) {
                    EdgeEffect orCreateLeftEffect = edgeEffectWrapper2.getOrCreateLeftEffect();
                    z = drawWithRotation(270.0f, orCreateLeftEffect, beginRecording);
                    if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.leftEffect)) {
                        float m282getYimpl = Offset.m282getYimpl(androidEdgeEffectOverscrollEffect2.m26displacementF1C5BW0$foundation_release());
                        EdgeEffect edgeEffect2 = edgeEffectWrapper2.leftEffectNegation;
                        if (edgeEffect2 == null) {
                            edgeEffect2 = edgeEffectWrapper2.createEdgeEffect();
                            edgeEffectWrapper2.leftEffectNegation = edgeEffect2;
                        }
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 31) {
                            f3 = api31Impl.getDistance(orCreateLeftEffect);
                            f = mo59toPx0680j_4;
                        } else {
                            f = mo59toPx0680j_4;
                            f3 = 0.0f;
                        }
                        float f4 = 1 - m282getYimpl;
                        if (i >= 31) {
                            api31Impl.onPullDistance(edgeEffect2, f3, f4);
                        } else {
                            edgeEffect2.onPull(f3, f4);
                        }
                    } else {
                        f = mo59toPx0680j_4;
                    }
                } else {
                    f = mo59toPx0680j_4;
                    z = false;
                }
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.topEffectNegation)) {
                    EdgeEffect edgeEffect3 = edgeEffectWrapper2.topEffectNegation;
                    if (edgeEffect3 == null) {
                        edgeEffect3 = edgeEffectWrapper2.createEdgeEffect();
                        edgeEffectWrapper2.topEffectNegation = edgeEffect3;
                    }
                    drawWithRotation(180.0f, edgeEffect3, beginRecording);
                    edgeEffect3.finish();
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.topEffect)) {
                    EdgeEffect orCreateTopEffect = edgeEffectWrapper2.getOrCreateTopEffect();
                    boolean z4 = drawWithRotation(0.0f, orCreateTopEffect, beginRecording) || z;
                    if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.topEffect)) {
                        float m281getXimpl = Offset.m281getXimpl(androidEdgeEffectOverscrollEffect2.m26displacementF1C5BW0$foundation_release());
                        EdgeEffect edgeEffect4 = edgeEffectWrapper2.topEffectNegation;
                        if (edgeEffect4 == null) {
                            edgeEffect4 = edgeEffectWrapper2.createEdgeEffect();
                            edgeEffectWrapper2.topEffectNegation = edgeEffect4;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float distance = i2 >= 31 ? api31Impl.getDistance(orCreateTopEffect) : 0.0f;
                        if (i2 >= 31) {
                            api31Impl.onPullDistance(edgeEffect4, distance, m281getXimpl);
                        } else {
                            edgeEffect4.onPull(distance, m281getXimpl);
                        }
                    }
                    z = z4;
                }
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.rightEffectNegation)) {
                    EdgeEffect edgeEffect5 = edgeEffectWrapper2.rightEffectNegation;
                    if (edgeEffect5 == null) {
                        edgeEffect5 = edgeEffectWrapper2.createEdgeEffect();
                        edgeEffectWrapper2.rightEffectNegation = edgeEffect5;
                    }
                    drawWithRotation(270.0f, edgeEffect5, beginRecording);
                    edgeEffect5.finish();
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.rightEffect)) {
                    EdgeEffect orCreateRightEffect = edgeEffectWrapper2.getOrCreateRightEffect();
                    boolean z5 = drawWithRotation(90.0f, orCreateRightEffect, beginRecording) || z;
                    if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.rightEffect)) {
                        float m282getYimpl2 = Offset.m282getYimpl(androidEdgeEffectOverscrollEffect2.m26displacementF1C5BW0$foundation_release());
                        EdgeEffect edgeEffect6 = edgeEffectWrapper2.rightEffectNegation;
                        if (edgeEffect6 == null) {
                            edgeEffect6 = edgeEffectWrapper2.createEdgeEffect();
                            edgeEffectWrapper2.rightEffectNegation = edgeEffect6;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float distance2 = i3 >= 31 ? api31Impl.getDistance(orCreateRightEffect) : 0.0f;
                        if (i3 >= 31) {
                            api31Impl.onPullDistance(edgeEffect6, distance2, m282getYimpl2);
                        } else {
                            edgeEffect6.onPull(distance2, m282getYimpl2);
                        }
                    }
                    z = z5;
                }
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.bottomEffectNegation)) {
                    EdgeEffect edgeEffect7 = edgeEffectWrapper2.bottomEffectNegation;
                    if (edgeEffect7 == null) {
                        edgeEffect7 = edgeEffectWrapper2.createEdgeEffect();
                        edgeEffectWrapper2.bottomEffectNegation = edgeEffect7;
                    }
                    f2 = 0.0f;
                    drawWithRotation(0.0f, edgeEffect7, beginRecording);
                    edgeEffect7.finish();
                } else {
                    f2 = 0.0f;
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper2.bottomEffect)) {
                    EdgeEffect orCreateBottomEffect = edgeEffectWrapper2.getOrCreateBottomEffect();
                    boolean z6 = drawWithRotation(180.0f, orCreateBottomEffect, beginRecording) || z;
                    if (EdgeEffectWrapper.isStretched(edgeEffectWrapper2.bottomEffect)) {
                        float m281getXimpl2 = Offset.m281getXimpl(androidEdgeEffectOverscrollEffect2.m26displacementF1C5BW0$foundation_release());
                        EdgeEffect edgeEffect8 = edgeEffectWrapper2.bottomEffectNegation;
                        if (edgeEffect8 == null) {
                            edgeEffect8 = edgeEffectWrapper2.createEdgeEffect();
                            edgeEffectWrapper2.bottomEffectNegation = edgeEffect8;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float distance3 = i4 >= 31 ? api31Impl.getDistance(orCreateBottomEffect) : f2;
                        float f5 = 1 - m281getXimpl2;
                        if (i4 >= 31) {
                            api31Impl.onPullDistance(edgeEffect8, distance3, f5);
                        } else {
                            edgeEffect8.onPull(distance3, f5);
                        }
                    }
                    z = z6;
                }
                if (z) {
                    androidEdgeEffectOverscrollEffect2.invalidateOverscroll$foundation_release();
                }
                float f6 = z3 ? f2 : f;
                if (!z2) {
                    f2 = f;
                }
                LayoutDirection layoutDirection = layoutNodeDrawScope.getLayoutDirection();
                AndroidCanvas androidCanvas = new AndroidCanvas();
                androidCanvas.internalCanvas = beginRecording;
                long mo391getSizeNHjbRc3 = canvasDrawScope2.mo391getSizeNHjbRc();
                Density density = canvasDrawScope2.drawContext.getDensity();
                LayoutDirection layoutDirection2 = canvasDrawScope2.drawContext.getLayoutDirection();
                androidx.compose.ui.graphics.Canvas canvas = canvasDrawScope2.drawContext.getCanvas();
                long m649getSizeNHjbRc = canvasDrawScope2.drawContext.m649getSizeNHjbRc();
                ImageLoader$Builder imageLoader$Builder = canvasDrawScope2.drawContext;
                GraphicsLayer graphicsLayer = (GraphicsLayer) imageLoader$Builder.defaults;
                imageLoader$Builder.setDensity(layoutNodeDrawScope);
                imageLoader$Builder.setLayoutDirection(layoutDirection);
                imageLoader$Builder.setCanvas(androidCanvas);
                imageLoader$Builder.m650setSizeuvyYCjk(mo391getSizeNHjbRc3);
                imageLoader$Builder.defaults = null;
                androidCanvas.save();
                try {
                    ((DrawResult) canvasDrawScope2.drawContext.applicationContext).translate(f6, f2);
                    try {
                        layoutNodeDrawScope.drawContent();
                        float f7 = -f6;
                        float f8 = -f2;
                        ((DrawResult) canvasDrawScope2.drawContext.applicationContext).translate(f7, f8);
                        androidCanvas.restore();
                        ImageLoader$Builder imageLoader$Builder2 = canvasDrawScope2.drawContext;
                        imageLoader$Builder2.setDensity(density);
                        imageLoader$Builder2.setLayoutDirection(layoutDirection2);
                        imageLoader$Builder2.setCanvas(canvas);
                        imageLoader$Builder2.m650setSizeuvyYCjk(m649getSizeNHjbRc);
                        imageLoader$Builder2.defaults = graphicsLayer;
                        getRenderNode().endRecording();
                        int save = nativeCanvas2.save();
                        nativeCanvas2.translate(f7, f8);
                        nativeCanvas2.drawRenderNode(getRenderNode());
                        nativeCanvas2.restoreToCount(save);
                        return;
                    } catch (Throwable th) {
                        ((DrawResult) canvasDrawScope2.drawContext.applicationContext).translate(-f6, -f2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    androidCanvas.restore();
                    ImageLoader$Builder imageLoader$Builder3 = canvasDrawScope2.drawContext;
                    imageLoader$Builder3.setDensity(density);
                    imageLoader$Builder3.setLayoutDirection(layoutDirection2);
                    imageLoader$Builder3.setCanvas(canvas);
                    imageLoader$Builder3.m650setSizeuvyYCjk(m649getSizeNHjbRc);
                    imageLoader$Builder3.defaults = graphicsLayer;
                    throw th2;
                }
        }
    }

    public RenderNode getRenderNode() {
        RenderNode renderNode = (RenderNode) this.overscrollConfig;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.overscrollConfig = renderNode2;
        return renderNode2;
    }

    public DrawGlowOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, EdgeEffectWrapper edgeEffectWrapper, OverscrollConfiguration overscrollConfiguration) {
        this.overscrollEffect = androidEdgeEffectOverscrollEffect;
        this.edgeEffectWrapper = edgeEffectWrapper;
        this.overscrollConfig = overscrollConfiguration;
    }
}
