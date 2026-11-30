package androidx.compose.ui.platform;

import android.graphics.Paint;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerV29;
import androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public final class GraphicsLayerOwnerLayer implements OwnedLayer {
    public final GraphicsContext context;
    public NodeCoordinator$drawBlock$1 drawBlock;
    public boolean drawnWithEnabledZ;
    public GraphicsLayer graphicsLayer;
    public Handshake$peerCertificates$2 invalidateParentLayer;
    public float[] inverseMatrixCache;
    public boolean isDestroyed;
    public boolean isDirty;
    public int mutatedFields;
    public Outline outline;
    public final AndroidComposeView ownerView;
    public Dispatcher softwareLayerPaint;
    public AndroidPath tmpPath;
    public long size = IntSizeKt.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public final float[] matrixCache = Matrix.m340constructorimpl$default();
    public Density density = DensityKt.Density$default();
    public LayoutDirection layoutDirection = LayoutDirection.Ltr;
    public final CanvasDrawScope scope = new CanvasDrawScope();
    public long transformOrigin = TransformOrigin.Center;
    public final AbstractMap$toString$1 recordLambda = new AbstractMap$toString$1(8, this);

    public GraphicsLayerOwnerLayer(GraphicsLayer graphicsLayer, GraphicsContext graphicsContext, AndroidComposeView androidComposeView, NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        this.graphicsLayer = graphicsLayer;
        this.context = graphicsContext;
        this.ownerView = androidComposeView;
        this.drawBlock = nodeCoordinator$drawBlock$1;
        this.invalidateParentLayer = handshake$peerCertificates$2;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void destroy() {
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        boolean z = this.isDirty;
        AndroidComposeView androidComposeView = this.ownerView;
        if (z) {
            this.isDirty = false;
            androidComposeView.notifyLayerIsDirty$ui_release(this, false);
        }
        GraphicsContext graphicsContext = this.context;
        if (graphicsContext != null) {
            graphicsContext.releaseGraphicsLayer(this.graphicsLayer);
            androidComposeView.recycle$ui_release(this);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void drawLayer(Canvas canvas, GraphicsLayer graphicsLayer) {
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        if (nativeCanvas.isHardwareAccelerated()) {
            updateDisplayList();
            this.drawnWithEnabledZ = this.graphicsLayer.impl.shadowElevation > 0.0f;
            CanvasDrawScope canvasDrawScope = this.scope;
            ImageLoader$Builder imageLoader$Builder = canvasDrawScope.drawContext;
            imageLoader$Builder.setCanvas(canvas);
            imageLoader$Builder.defaults = graphicsLayer;
            MathHelpersKt.drawLayer(canvasDrawScope, this.graphicsLayer);
            return;
        }
        GraphicsLayer graphicsLayer2 = this.graphicsLayer;
        long j = graphicsLayer2.topLeft;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        long j2 = this.size;
        float f3 = ((int) (j2 >> 32)) + f;
        float f4 = f2 + ((int) (j2 & 4294967295L));
        if (graphicsLayer2.impl.alpha < 1.0f) {
            Dispatcher dispatcher = this.softwareLayerPaint;
            if (dispatcher == null) {
                dispatcher = ColorKt.Paint();
                this.softwareLayerPaint = dispatcher;
            }
            dispatcher.setAlpha(this.graphicsLayer.impl.alpha);
            nativeCanvas.saveLayer(f, f2, f3, f4, (Paint) dispatcher.executorServiceOrNull);
        } else {
            canvas.save();
        }
        canvas.translate(f, f2);
        canvas.mo299concat58bKbWc(m496getMatrixsQKQjiQ());
        GraphicsLayer graphicsLayer3 = this.graphicsLayer;
        boolean z = graphicsLayer3.clip;
        if (z && z) {
            Outline outline = graphicsLayer3.getOutline();
            if (outline instanceof Outline.Rectangle) {
                Canvas.m311clipRectmtrdDE$default(canvas, ((Outline.Rectangle) outline).rect);
            } else if (outline instanceof Outline.Rounded) {
                AndroidPath androidPath = this.tmpPath;
                if (androidPath == null) {
                    androidPath = ColorKt.Path();
                    this.tmpPath = androidPath;
                }
                androidPath.reset();
                Path.addRoundRect$default(androidPath, ((Outline.Rounded) outline).roundRect);
                canvas.mo297clipPathmtrdDE(androidPath, 1);
            } else if (outline instanceof Outline.Generic) {
                canvas.mo297clipPathmtrdDE(((Outline.Generic) outline).path, 1);
            }
        }
        NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = this.drawBlock;
        if (nodeCoordinator$drawBlock$1 != null) {
            nodeCoordinator$drawBlock$1.invoke(canvas, null);
        }
        canvas.restore();
    }

    /* renamed from: getInverseMatrix-3i98HWw, reason: not valid java name */
    public final float[] m495getInverseMatrix3i98HWw() {
        float[] m496getMatrixsQKQjiQ = m496getMatrixsQKQjiQ();
        float[] fArr = this.inverseMatrixCache;
        if (fArr == null) {
            fArr = Matrix.m340constructorimpl$default();
            this.inverseMatrixCache = fArr;
        }
        if (InvertMatrixKt.m498invertToJiSxe2E(m496getMatrixsQKQjiQ, fArr)) {
            return fArr;
        }
        return null;
    }

    /* renamed from: getMatrix-sQKQjiQ, reason: not valid java name */
    public final float[] m496getMatrixsQKQjiQ() {
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        long m614getCenteruvyYCjk = TsUtil.m633isUnspecifiedk4lQ0M(graphicsLayer.pivotOffset) ? FragmentManager$FragmentIntentSenderContract.m614getCenteruvyYCjk(IntSizeKt.m587toSizeozmzZPI(this.size)) : graphicsLayer.pivotOffset;
        float[] fArr = this.matrixCache;
        Matrix.m343resetimpl(fArr);
        float[] m340constructorimpl$default = Matrix.m340constructorimpl$default();
        Matrix.m347translateimpl(-Offset.m281getXimpl(m614getCenteruvyYCjk), -Offset.m282getYimpl(m614getCenteruvyYCjk), 0.0f, m340constructorimpl$default);
        Matrix.m346timesAssign58bKbWc(fArr, m340constructorimpl$default);
        float[] m340constructorimpl$default2 = Matrix.m340constructorimpl$default();
        GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
        Matrix.m347translateimpl(graphicsLayerV29.translationX, graphicsLayerV29.translationY, 0.0f, m340constructorimpl$default2);
        double d = (graphicsLayerV29.rotationX * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f = m340constructorimpl$default2[1];
        float f2 = m340constructorimpl$default2[2];
        float f3 = m340constructorimpl$default2[5];
        float f4 = m340constructorimpl$default2[6];
        float f5 = m340constructorimpl$default2[9];
        float f6 = m340constructorimpl$default2[10];
        float f7 = m340constructorimpl$default2[13];
        float f8 = m340constructorimpl$default2[14];
        m340constructorimpl$default2[1] = (f * cos) - (f2 * sin);
        m340constructorimpl$default2[2] = (f2 * cos) + (f * sin);
        m340constructorimpl$default2[5] = (f3 * cos) - (f4 * sin);
        m340constructorimpl$default2[6] = (f4 * cos) + (f3 * sin);
        m340constructorimpl$default2[9] = (f5 * cos) - (f6 * sin);
        m340constructorimpl$default2[10] = (f6 * cos) + (f5 * sin);
        m340constructorimpl$default2[13] = (f7 * cos) - (f8 * sin);
        m340constructorimpl$default2[14] = (f8 * cos) + (f7 * sin);
        double d2 = (graphicsLayerV29.rotationY * 3.141592653589793d) / 180.0d;
        float cos2 = (float) Math.cos(d2);
        float sin2 = (float) Math.sin(d2);
        float f9 = m340constructorimpl$default2[0];
        float f10 = m340constructorimpl$default2[2];
        float f11 = m340constructorimpl$default2[4];
        float f12 = m340constructorimpl$default2[6];
        float f13 = m340constructorimpl$default2[8];
        float f14 = m340constructorimpl$default2[10];
        float f15 = m340constructorimpl$default2[12];
        float f16 = m340constructorimpl$default2[14];
        m340constructorimpl$default2[0] = (f10 * sin2) + (f9 * cos2);
        m340constructorimpl$default2[2] = (f10 * cos2) + ((-f9) * sin2);
        m340constructorimpl$default2[4] = (f12 * sin2) + (f11 * cos2);
        m340constructorimpl$default2[6] = (f12 * cos2) + ((-f11) * sin2);
        m340constructorimpl$default2[8] = (f14 * sin2) + (f13 * cos2);
        m340constructorimpl$default2[10] = (f14 * cos2) + ((-f13) * sin2);
        m340constructorimpl$default2[12] = (f16 * sin2) + (f15 * cos2);
        m340constructorimpl$default2[14] = (f16 * cos2) + ((-f15) * sin2);
        Matrix.m344rotateZimpl(m340constructorimpl$default2, graphicsLayerV29.rotationZ);
        Matrix.m345scaleimpl(graphicsLayerV29.scaleX, graphicsLayerV29.scaleY, 1.0f, m340constructorimpl$default2);
        Matrix.m346timesAssign58bKbWc(fArr, m340constructorimpl$default2);
        float[] m340constructorimpl$default3 = Matrix.m340constructorimpl$default();
        Matrix.m347translateimpl(Offset.m281getXimpl(m614getCenteruvyYCjk), Offset.m282getYimpl(m614getCenteruvyYCjk), 0.0f, m340constructorimpl$default3);
        Matrix.m346timesAssign58bKbWc(fArr, m340constructorimpl$default3);
        return fArr;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        AndroidComposeView androidComposeView = this.ownerView;
        androidComposeView.invalidate();
        if (true != this.isDirty) {
            this.isDirty = true;
            androidComposeView.notifyLayerIsDirty$ui_release(this, true);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: inverseTransform-58bKbWc */
    public final void mo474inverseTransform58bKbWc(float[] fArr) {
        float[] m495getInverseMatrix3i98HWw = m495getInverseMatrix3i98HWw();
        if (m495getInverseMatrix3i98HWw != null) {
            Matrix.m346timesAssign58bKbWc(fArr, m495getInverseMatrix3i98HWw);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: isInLayer-k-4lQ0M */
    public final boolean mo475isInLayerk4lQ0M(long j) {
        float m281getXimpl = Offset.m281getXimpl(j);
        float m282getYimpl = Offset.m282getYimpl(j);
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        if (graphicsLayer.clip) {
            return InvertMatrixKt.isInOutline(graphicsLayer.getOutline(), m281getXimpl, m282getYimpl, null, null);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void mapBounds(MutableRect mutableRect, boolean z) {
        if (!z) {
            Matrix.m342mapimpl(m496getMatrixsQKQjiQ(), mutableRect);
            return;
        }
        float[] m495getInverseMatrix3i98HWw = m495getInverseMatrix3i98HWw();
        if (m495getInverseMatrix3i98HWw != null) {
            Matrix.m342mapimpl(m495getInverseMatrix3i98HWw, mutableRect);
            return;
        }
        mutableRect.left = 0.0f;
        mutableRect.top = 0.0f;
        mutableRect.right = 0.0f;
        mutableRect.bottom = 0.0f;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: mapOffset-8S9VItk */
    public final long mo476mapOffset8S9VItk(long j, boolean z) {
        if (!z) {
            return Matrix.m341mapMKHz9U(j, m496getMatrixsQKQjiQ());
        }
        float[] m495getInverseMatrix3i98HWw = m495getInverseMatrix3i98HWw();
        if (m495getInverseMatrix3i98HWw != null) {
            return Matrix.m341mapMKHz9U(j, m495getInverseMatrix3i98HWw);
        }
        return 9187343241974906880L;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public final void mo477movegyyYBs(long j) {
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        if (!IntOffset.m578equalsimpl0(graphicsLayer.topLeft, j)) {
            graphicsLayer.topLeft = j;
            long j2 = graphicsLayer.size;
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
            RenderNode renderNode = graphicsLayerV29.renderNode;
            renderNode.setPosition(i, i2, ((int) (j2 >> 32)) + i, ((int) (4294967295L & j2)) + i2);
            graphicsLayerV29.size = IntSizeKt.m587toSizeozmzZPI(j2);
        }
        WrapperRenderNodeLayerHelperMethods.INSTANCE.onDescendantInvalidated(this.ownerView);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public final void mo478resizeozmzZPI(long j) {
        if (IntSize.m582equalsimpl0(j, this.size)) {
            return;
        }
        this.size = j;
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        AndroidComposeView androidComposeView = this.ownerView;
        androidComposeView.invalidate();
        if (true != this.isDirty) {
            this.isDirty = true;
            androidComposeView.notifyLayerIsDirty$ui_release(this, true);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void reuseLayer(NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        GraphicsContext graphicsContext = this.context;
        if (graphicsContext == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.graphicsLayer.isReleased) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.graphicsLayer = graphicsContext.createGraphicsLayer();
        this.isDestroyed = false;
        this.drawBlock = nodeCoordinator$drawBlock$1;
        this.invalidateParentLayer = handshake$peerCertificates$2;
        this.transformOrigin = TransformOrigin.Center;
        this.drawnWithEnabledZ = false;
        this.size = IntSizeKt.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public final void mo479transform58bKbWc(float[] fArr) {
        Matrix.m346timesAssign58bKbWc(fArr, m496getMatrixsQKQjiQ());
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void updateDisplayList() {
        if (this.isDirty) {
            if (!TransformOrigin.m354equalsimpl0(this.transformOrigin, TransformOrigin.Center) && !IntSize.m582equalsimpl0(this.graphicsLayer.size, this.size)) {
                GraphicsLayer graphicsLayer = this.graphicsLayer;
                long Offset = TsUtil.Offset(TransformOrigin.m355getPivotFractionXimpl(this.transformOrigin) * ((int) (this.size >> 32)), TransformOrigin.m356getPivotFractionYimpl(this.transformOrigin) * ((int) (this.size & 4294967295L)));
                if (!Offset.m279equalsimpl0(graphicsLayer.pivotOffset, Offset)) {
                    graphicsLayer.pivotOffset = Offset;
                    GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
                    boolean m633isUnspecifiedk4lQ0M = TsUtil.m633isUnspecifiedk4lQ0M(Offset);
                    RenderNode renderNode = graphicsLayerV29.renderNode;
                    if (m633isUnspecifiedk4lQ0M) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Offset.m281getXimpl(Offset));
                        renderNode.setPivotY(Offset.m282getYimpl(Offset));
                    }
                }
            }
            GraphicsLayer graphicsLayer2 = this.graphicsLayer;
            Density density = this.density;
            LayoutDirection layoutDirection = this.layoutDirection;
            long j = this.size;
            if (!IntSize.m582equalsimpl0(graphicsLayer2.size, j)) {
                graphicsLayer2.size = j;
                long j2 = graphicsLayer2.topLeft;
                int i = (int) (j2 >> 32);
                int i2 = (int) (j2 & 4294967295L);
                GraphicsLayerV29 graphicsLayerV292 = graphicsLayer2.impl;
                graphicsLayerV292.renderNode.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
                graphicsLayerV292.size = IntSizeKt.m587toSizeozmzZPI(j);
                if (graphicsLayer2.roundRectOutlineSize == 9205357640488583168L) {
                    graphicsLayer2.outlineDirty = true;
                    graphicsLayer2.configureOutlineAndClip();
                }
            }
            graphicsLayer2.density = density;
            graphicsLayer2.layoutDirection = layoutDirection;
            graphicsLayer2.drawBlock = this.recordLambda;
            graphicsLayer2.recordInternal();
            if (this.isDirty) {
                this.isDirty = false;
                this.ownerView.notifyLayerIsDirty$ui_release(this, false);
            }
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void updateLayerProperties(ReusableGraphicsLayerScope reusableGraphicsLayerScope) {
        Handshake$peerCertificates$2 handshake$peerCertificates$2;
        int i;
        Handshake$peerCertificates$2 handshake$peerCertificates$22;
        int i2 = reusableGraphicsLayerScope.mutatedFields | this.mutatedFields;
        this.layoutDirection = reusableGraphicsLayerScope.layoutDirection;
        this.density = reusableGraphicsLayerScope.graphicsDensity;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.transformOrigin = reusableGraphicsLayerScope.transformOrigin;
        }
        if ((i2 & 1) != 0) {
            GraphicsLayer graphicsLayer = this.graphicsLayer;
            float f = reusableGraphicsLayerScope.scaleX;
            GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
            if (graphicsLayerV29.scaleX != f) {
                graphicsLayerV29.scaleX = f;
                graphicsLayerV29.renderNode.setScaleX(f);
            }
        }
        if ((i2 & 2) != 0) {
            GraphicsLayer graphicsLayer2 = this.graphicsLayer;
            float f2 = reusableGraphicsLayerScope.scaleY;
            GraphicsLayerV29 graphicsLayerV292 = graphicsLayer2.impl;
            if (graphicsLayerV292.scaleY != f2) {
                graphicsLayerV292.scaleY = f2;
                graphicsLayerV292.renderNode.setScaleY(f2);
            }
        }
        if ((i2 & 4) != 0) {
            this.graphicsLayer.setAlpha(reusableGraphicsLayerScope.alpha);
        }
        if ((i2 & 8) != 0) {
            GraphicsLayer graphicsLayer3 = this.graphicsLayer;
            float f3 = reusableGraphicsLayerScope.translationX;
            GraphicsLayerV29 graphicsLayerV293 = graphicsLayer3.impl;
            if (graphicsLayerV293.translationX != f3) {
                graphicsLayerV293.translationX = f3;
                graphicsLayerV293.renderNode.setTranslationX(f3);
            }
        }
        if ((i2 & 16) != 0) {
            GraphicsLayer graphicsLayer4 = this.graphicsLayer;
            float f4 = reusableGraphicsLayerScope.translationY;
            GraphicsLayerV29 graphicsLayerV294 = graphicsLayer4.impl;
            if (graphicsLayerV294.translationY != f4) {
                graphicsLayerV294.translationY = f4;
                graphicsLayerV294.renderNode.setTranslationY(f4);
            }
        }
        boolean z = true;
        if ((i2 & 32) != 0) {
            GraphicsLayer graphicsLayer5 = this.graphicsLayer;
            float f5 = reusableGraphicsLayerScope.shadowElevation;
            GraphicsLayerV29 graphicsLayerV295 = graphicsLayer5.impl;
            if (graphicsLayerV295.shadowElevation != f5) {
                graphicsLayerV295.shadowElevation = f5;
                graphicsLayerV295.renderNode.setElevation(f5);
                graphicsLayer5.outlineDirty = true;
                graphicsLayer5.configureOutlineAndClip();
            }
            if (reusableGraphicsLayerScope.shadowElevation > 0.0f && !this.drawnWithEnabledZ && (handshake$peerCertificates$22 = this.invalidateParentLayer) != null) {
                handshake$peerCertificates$22.invoke();
            }
        }
        if ((i2 & 64) != 0) {
            GraphicsLayer graphicsLayer6 = this.graphicsLayer;
            long j = reusableGraphicsLayerScope.ambientShadowColor;
            GraphicsLayerV29 graphicsLayerV296 = graphicsLayer6.impl;
            if (!Color.m314equalsimpl0(j, graphicsLayerV296.ambientShadowColor)) {
                graphicsLayerV296.ambientShadowColor = j;
                graphicsLayerV296.renderNode.setAmbientShadowColor(ColorKt.m336toArgb8_81llA(j));
            }
        }
        if ((i2 & 128) != 0) {
            GraphicsLayer graphicsLayer7 = this.graphicsLayer;
            long j2 = reusableGraphicsLayerScope.spotShadowColor;
            GraphicsLayerV29 graphicsLayerV297 = graphicsLayer7.impl;
            if (!Color.m314equalsimpl0(j2, graphicsLayerV297.spotShadowColor)) {
                graphicsLayerV297.spotShadowColor = j2;
                graphicsLayerV297.renderNode.setSpotShadowColor(ColorKt.m336toArgb8_81llA(j2));
            }
        }
        if ((i2 & 1024) != 0) {
            GraphicsLayer graphicsLayer8 = this.graphicsLayer;
            float f6 = reusableGraphicsLayerScope.rotationZ;
            GraphicsLayerV29 graphicsLayerV298 = graphicsLayer8.impl;
            if (graphicsLayerV298.rotationZ != f6) {
                graphicsLayerV298.rotationZ = f6;
                graphicsLayerV298.renderNode.setRotationZ(f6);
            }
        }
        if ((i2 & 256) != 0) {
            GraphicsLayer graphicsLayer9 = this.graphicsLayer;
            float f7 = reusableGraphicsLayerScope.rotationX;
            GraphicsLayerV29 graphicsLayerV299 = graphicsLayer9.impl;
            if (graphicsLayerV299.rotationX != f7) {
                graphicsLayerV299.rotationX = f7;
                graphicsLayerV299.renderNode.setRotationX(f7);
            }
        }
        if ((i2 & 512) != 0) {
            GraphicsLayer graphicsLayer10 = this.graphicsLayer;
            float f8 = reusableGraphicsLayerScope.rotationY;
            GraphicsLayerV29 graphicsLayerV2910 = graphicsLayer10.impl;
            if (graphicsLayerV2910.rotationY != f8) {
                graphicsLayerV2910.rotationY = f8;
                graphicsLayerV2910.renderNode.setRotationY(f8);
            }
        }
        if ((i2 & 2048) != 0) {
            GraphicsLayer graphicsLayer11 = this.graphicsLayer;
            float f9 = reusableGraphicsLayerScope.cameraDistance;
            GraphicsLayerV29 graphicsLayerV2911 = graphicsLayer11.impl;
            if (graphicsLayerV2911.cameraDistance != f9) {
                graphicsLayerV2911.cameraDistance = f9;
                graphicsLayerV2911.renderNode.setCameraDistance(f9);
            }
        }
        if (i3 != 0) {
            if (TransformOrigin.m354equalsimpl0(this.transformOrigin, TransformOrigin.Center)) {
                GraphicsLayer graphicsLayer12 = this.graphicsLayer;
                if (!Offset.m279equalsimpl0(graphicsLayer12.pivotOffset, 9205357640488583168L)) {
                    graphicsLayer12.pivotOffset = 9205357640488583168L;
                    GraphicsLayerV29 graphicsLayerV2912 = graphicsLayer12.impl;
                    boolean m633isUnspecifiedk4lQ0M = TsUtil.m633isUnspecifiedk4lQ0M(9205357640488583168L);
                    RenderNode renderNode = graphicsLayerV2912.renderNode;
                    if (m633isUnspecifiedk4lQ0M) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Offset.m281getXimpl(9205357640488583168L));
                        renderNode.setPivotY(Offset.m282getYimpl(9205357640488583168L));
                    }
                }
            } else {
                GraphicsLayer graphicsLayer13 = this.graphicsLayer;
                long Offset = TsUtil.Offset(TransformOrigin.m355getPivotFractionXimpl(this.transformOrigin) * ((int) (this.size >> 32)), TransformOrigin.m356getPivotFractionYimpl(this.transformOrigin) * ((int) (this.size & 4294967295L)));
                if (!Offset.m279equalsimpl0(graphicsLayer13.pivotOffset, Offset)) {
                    graphicsLayer13.pivotOffset = Offset;
                    GraphicsLayerV29 graphicsLayerV2913 = graphicsLayer13.impl;
                    boolean m633isUnspecifiedk4lQ0M2 = TsUtil.m633isUnspecifiedk4lQ0M(Offset);
                    RenderNode renderNode2 = graphicsLayerV2913.renderNode;
                    if (m633isUnspecifiedk4lQ0M2) {
                        renderNode2.resetPivot();
                    } else {
                        renderNode2.setPivotX(Offset.m281getXimpl(Offset));
                        renderNode2.setPivotY(Offset.m282getYimpl(Offset));
                    }
                }
            }
        }
        if ((i2 & 16384) != 0) {
            GraphicsLayer graphicsLayer14 = this.graphicsLayer;
            boolean z2 = reusableGraphicsLayerScope.clip;
            if (graphicsLayer14.clip != z2) {
                graphicsLayer14.clip = z2;
                graphicsLayer14.outlineDirty = true;
                graphicsLayer14.configureOutlineAndClip();
            }
        }
        if ((131072 & i2) != 0) {
            GraphicsLayerV29 graphicsLayerV2914 = this.graphicsLayer.impl;
            if (!Intrinsics.areEqual((Object) null, (Object) null) && Build.VERSION.SDK_INT >= 31) {
                RenderNodeVerificationHelper.INSTANCE.setRenderEffect(graphicsLayerV2914.renderNode, null);
            }
        }
        if ((32768 & i2) != 0) {
            GraphicsLayer graphicsLayer15 = this.graphicsLayer;
            int i4 = reusableGraphicsLayerScope.compositingStrategy;
            if (ColorKt.m325equalsimpl0$1(i4, 0)) {
                i = 0;
            } else if (ColorKt.m325equalsimpl0$1(i4, 1)) {
                i = 1;
            } else {
                i = 2;
                if (!ColorKt.m325equalsimpl0$1(i4, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            GraphicsLayerV29 graphicsLayerV2915 = graphicsLayer15.impl;
            if (!WindowCompat.m607equalsimpl0(graphicsLayerV2915.compositingStrategy, i)) {
                graphicsLayerV2915.compositingStrategy = i;
                boolean m607equalsimpl0 = WindowCompat.m607equalsimpl0(i, 1);
                RenderNode renderNode3 = graphicsLayerV2915.renderNode;
                if (m607equalsimpl0 || !ColorKt.m324equalsimpl0(graphicsLayerV2915.blendMode, 3)) {
                    GraphicsLayerV29.m393applyCompositingStrategyZ1X6vPc(renderNode3, 1);
                } else {
                    GraphicsLayerV29.m393applyCompositingStrategyZ1X6vPc(renderNode3, graphicsLayerV2915.compositingStrategy);
                }
            }
        }
        if (Intrinsics.areEqual(this.outline, reusableGraphicsLayerScope.outline)) {
            z = false;
        } else {
            Outline outline = reusableGraphicsLayerScope.outline;
            this.outline = outline;
            if (outline != null) {
                GraphicsLayer graphicsLayer16 = this.graphicsLayer;
                if (outline instanceof Outline.Rectangle) {
                    Rect rect = ((Outline.Rectangle) outline).rect;
                    graphicsLayer16.m392setRoundRectOutlineTNW_H78(0.0f, TsUtil.Offset(rect.left, rect.top), FragmentManager$FragmentIntentSenderContract.Size(rect.getWidth(), rect.getHeight()));
                } else if (outline instanceof Outline.Generic) {
                    graphicsLayer16.internalOutline = null;
                    graphicsLayer16.roundRectOutlineSize = 9205357640488583168L;
                    graphicsLayer16.roundRectOutlineTopLeft = 0L;
                    graphicsLayer16.roundRectCornerRadius = 0.0f;
                    graphicsLayer16.outlineDirty = true;
                    graphicsLayer16.usePathForClip = false;
                    graphicsLayer16.outlinePath = ((Outline.Generic) outline).path;
                    graphicsLayer16.configureOutlineAndClip();
                } else if (outline instanceof Outline.Rounded) {
                    Outline.Rounded rounded = (Outline.Rounded) outline;
                    AndroidPath androidPath = rounded.roundRectPath;
                    if (androidPath != null) {
                        graphicsLayer16.internalOutline = null;
                        graphicsLayer16.roundRectOutlineSize = 9205357640488583168L;
                        graphicsLayer16.roundRectOutlineTopLeft = 0L;
                        graphicsLayer16.roundRectCornerRadius = 0.0f;
                        graphicsLayer16.outlineDirty = true;
                        graphicsLayer16.usePathForClip = false;
                        graphicsLayer16.outlinePath = androidPath;
                        graphicsLayer16.configureOutlineAndClip();
                    } else {
                        RoundRect roundRect = rounded.roundRect;
                        graphicsLayer16.m392setRoundRectOutlineTNW_H78(CornerRadius.m275getXimpl(roundRect.bottomLeftCornerRadius), TsUtil.Offset(roundRect.left, roundRect.top), FragmentManager$FragmentIntentSenderContract.Size(roundRect.getWidth(), roundRect.getHeight()));
                    }
                }
                if ((outline instanceof Outline.Generic) && Build.VERSION.SDK_INT < 33 && (handshake$peerCertificates$2 = this.invalidateParentLayer) != null) {
                    handshake$peerCertificates$2.invoke();
                }
            }
        }
        this.mutatedFields = reusableGraphicsLayerScope.mutatedFields;
        if (i2 != 0 || z) {
            WrapperRenderNodeLayerHelperMethods.INSTANCE.onDescendantInvalidated(this.ownerView);
        }
    }
}
