package androidx.compose.ui.platform;

import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.collection.internal.Lock;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.OwnedLayer;
import androidx.lifecycle.ViewModelProvider;
import okhttp3.Dispatcher;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public final class RenderNodeLayer implements OwnedLayer {
    public NodeCoordinator$drawBlock$1 drawBlock;
    public boolean drawnWithZ;
    public Handshake$peerCertificates$2 invalidateParentLayer;
    public boolean isDestroyed;
    public boolean isDirty;
    public int mutatedFields;
    public final AndroidComposeView ownerView;
    public final RenderNodeApi29 renderNode;
    public Dispatcher softwareLayerPaint;
    public final OutlineResolver outlineResolver = new OutlineResolver();
    public final LayerMatrixCache matrixCache = new LayerMatrixCache(ViewLayer$Companion$getMatrix$1.INSTANCE$3);
    public final ViewModelProvider canvasHolder = new ViewModelProvider(10, false);
    public long transformOrigin = TransformOrigin.Center;

    public RenderNodeLayer(AndroidComposeView androidComposeView, NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        this.ownerView = androidComposeView;
        this.drawBlock = nodeCoordinator$drawBlock$1;
        this.invalidateParentLayer = handshake$peerCertificates$2;
        RenderNodeApi29 renderNodeApi29 = new RenderNodeApi29();
        RenderNode renderNode = renderNodeApi29.renderNode;
        renderNode.setHasOverlappingRendering(true);
        renderNode.setClipToBounds(false);
        this.renderNode = renderNodeApi29;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void destroy() {
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        if (renderNodeApi29.renderNode.hasDisplayList()) {
            renderNodeApi29.renderNode.discardDisplayList();
        }
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        setDirty$1(false);
        AndroidComposeView androidComposeView = this.ownerView;
        androidComposeView.observationClearRequested = true;
        androidComposeView.recycle$ui_release(this);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void drawLayer(Canvas canvas, GraphicsLayer graphicsLayer) {
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        boolean isHardwareAccelerated = nativeCanvas.isHardwareAccelerated();
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        if (isHardwareAccelerated) {
            updateDisplayList();
            boolean z = renderNodeApi29.renderNode.getElevation() > 0.0f;
            this.drawnWithZ = z;
            if (z) {
                canvas.enableZ();
            }
            nativeCanvas.drawRenderNode(renderNodeApi29.renderNode);
            if (this.drawnWithZ) {
                canvas.disableZ();
                return;
            }
            return;
        }
        float left = renderNodeApi29.renderNode.getLeft();
        float top = renderNodeApi29.renderNode.getTop();
        float right = renderNodeApi29.renderNode.getRight();
        float bottom = renderNodeApi29.renderNode.getBottom();
        if (renderNodeApi29.renderNode.getAlpha() < 1.0f) {
            Dispatcher dispatcher = this.softwareLayerPaint;
            if (dispatcher == null) {
                dispatcher = ColorKt.Paint();
                this.softwareLayerPaint = dispatcher;
            }
            dispatcher.setAlpha(renderNodeApi29.renderNode.getAlpha());
            nativeCanvas.saveLayer(left, top, right, bottom, (Paint) dispatcher.executorServiceOrNull);
        } else {
            canvas.save();
        }
        canvas.translate(left, top);
        canvas.mo299concat58bKbWc(this.matrixCache.m502calculateMatrixGrdbGEg(renderNodeApi29));
        if (renderNodeApi29.renderNode.getClipToOutline() || renderNodeApi29.renderNode.getClipToBounds()) {
            this.outlineResolver.clipToOutline(canvas);
        }
        NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = this.drawBlock;
        if (nodeCoordinator$drawBlock$1 != null) {
            nodeCoordinator$drawBlock$1.invoke(canvas, null);
        }
        canvas.restore();
        setDirty$1(false);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        setDirty$1(true);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: inverseTransform-58bKbWc */
    public final void mo474inverseTransform58bKbWc(float[] fArr) {
        float[] m501calculateInverseMatrixbWbORWo = this.matrixCache.m501calculateInverseMatrixbWbORWo(this.renderNode);
        if (m501calculateInverseMatrixbWbORWo != null) {
            Matrix.m346timesAssign58bKbWc(fArr, m501calculateInverseMatrixbWbORWo);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: isInLayer-k-4lQ0M */
    public final boolean mo475isInLayerk4lQ0M(long j) {
        Outline outline;
        float m281getXimpl = Offset.m281getXimpl(j);
        float m282getYimpl = Offset.m282getYimpl(j);
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        if (renderNodeApi29.renderNode.getClipToBounds()) {
            return 0.0f <= m281getXimpl && m281getXimpl < ((float) renderNodeApi29.renderNode.getWidth()) && 0.0f <= m282getYimpl && m282getYimpl < ((float) renderNodeApi29.renderNode.getHeight());
        }
        if (!renderNodeApi29.renderNode.getClipToOutline()) {
            return true;
        }
        OutlineResolver outlineResolver = this.outlineResolver;
        if (outlineResolver.outlineNeeded && (outline = outlineResolver.outline) != null) {
            return InvertMatrixKt.isInOutline(outline, Offset.m281getXimpl(j), Offset.m282getYimpl(j), null, null);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void mapBounds(MutableRect mutableRect, boolean z) {
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        LayerMatrixCache layerMatrixCache = this.matrixCache;
        if (!z) {
            Matrix.m342mapimpl(layerMatrixCache.m502calculateMatrixGrdbGEg(renderNodeApi29), mutableRect);
            return;
        }
        float[] m501calculateInverseMatrixbWbORWo = layerMatrixCache.m501calculateInverseMatrixbWbORWo(renderNodeApi29);
        if (m501calculateInverseMatrixbWbORWo != null) {
            Matrix.m342mapimpl(m501calculateInverseMatrixbWbORWo, mutableRect);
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
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        LayerMatrixCache layerMatrixCache = this.matrixCache;
        if (!z) {
            return Matrix.m341mapMKHz9U(j, layerMatrixCache.m502calculateMatrixGrdbGEg(renderNodeApi29));
        }
        float[] m501calculateInverseMatrixbWbORWo = layerMatrixCache.m501calculateInverseMatrixbWbORWo(renderNodeApi29);
        if (m501calculateInverseMatrixbWbORWo != null) {
            return Matrix.m341mapMKHz9U(j, m501calculateInverseMatrixbWbORWo);
        }
        return 9187343241974906880L;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public final void mo477movegyyYBs(long j) {
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        int left = renderNodeApi29.renderNode.getLeft();
        int top = renderNodeApi29.renderNode.getTop();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (left == i && top == i2) {
            return;
        }
        if (left != i) {
            renderNodeApi29.renderNode.offsetLeftAndRight(i - left);
        }
        if (top != i2) {
            renderNodeApi29.renderNode.offsetTopAndBottom(i2 - top);
        }
        WrapperRenderNodeLayerHelperMethods.INSTANCE.onDescendantInvalidated(this.ownerView);
        this.matrixCache.invalidate();
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public final void mo478resizeozmzZPI(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float m355getPivotFractionXimpl = TransformOrigin.m355getPivotFractionXimpl(this.transformOrigin) * i;
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        renderNodeApi29.renderNode.setPivotX(m355getPivotFractionXimpl);
        renderNodeApi29.renderNode.setPivotY(TransformOrigin.m356getPivotFractionYimpl(this.transformOrigin) * i2);
        if (renderNodeApi29.renderNode.setPosition(renderNodeApi29.renderNode.getLeft(), renderNodeApi29.renderNode.getTop(), renderNodeApi29.renderNode.getLeft() + i, renderNodeApi29.renderNode.getTop() + i2)) {
            renderNodeApi29.renderNode.setOutline(this.outlineResolver.getAndroidOutline());
            if (!this.isDirty && !this.isDestroyed) {
                this.ownerView.invalidate();
                setDirty$1(true);
            }
            this.matrixCache.invalidate();
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void reuseLayer(NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        setDirty$1(false);
        this.isDestroyed = false;
        this.drawnWithZ = false;
        this.transformOrigin = TransformOrigin.Center;
        this.drawBlock = nodeCoordinator$drawBlock$1;
        this.invalidateParentLayer = handshake$peerCertificates$2;
    }

    public final void setDirty$1(boolean z) {
        if (z != this.isDirty) {
            this.isDirty = z;
            this.ownerView.notifyLayerIsDirty$ui_release(this, z);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public final void mo479transform58bKbWc(float[] fArr) {
        Matrix.m346timesAssign58bKbWc(fArr, this.matrixCache.m502calculateMatrixGrdbGEg(this.renderNode));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    @Override // androidx.compose.ui.node.OwnedLayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateDisplayList() {
        Path path;
        NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1;
        boolean z = this.isDirty;
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        if (z || !renderNodeApi29.renderNode.hasDisplayList()) {
            if (renderNodeApi29.renderNode.getClipToOutline()) {
                OutlineResolver outlineResolver = this.outlineResolver;
                if (outlineResolver.usePathForClip) {
                    outlineResolver.updateCache();
                    path = outlineResolver.outlinePath;
                    nodeCoordinator$drawBlock$1 = this.drawBlock;
                    if (nodeCoordinator$drawBlock$1 != null) {
                        RenderNode renderNode = renderNodeApi29.renderNode;
                        RecordingCanvas beginRecording = renderNode.beginRecording();
                        ViewModelProvider viewModelProvider = this.canvasHolder;
                        AndroidCanvas androidCanvas = (AndroidCanvas) viewModelProvider.impl;
                        android.graphics.Canvas canvas = androidCanvas.internalCanvas;
                        androidCanvas.internalCanvas = beginRecording;
                        if (path != null) {
                            androidCanvas.save();
                            androidCanvas.mo297clipPathmtrdDE(path, 1);
                        }
                        nodeCoordinator$drawBlock$1.invoke(androidCanvas, null);
                        if (path != null) {
                            androidCanvas.restore();
                        }
                        ((AndroidCanvas) viewModelProvider.impl).internalCanvas = canvas;
                        renderNode.endRecording();
                    }
                    setDirty$1(false);
                }
            }
            path = null;
            nodeCoordinator$drawBlock$1 = this.drawBlock;
            if (nodeCoordinator$drawBlock$1 != null) {
            }
            setDirty$1(false);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void updateLayerProperties(ReusableGraphicsLayerScope reusableGraphicsLayerScope) {
        Handshake$peerCertificates$2 handshake$peerCertificates$2;
        int i = reusableGraphicsLayerScope.mutatedFields | this.mutatedFields;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.transformOrigin = reusableGraphicsLayerScope.transformOrigin;
        }
        RenderNodeApi29 renderNodeApi29 = this.renderNode;
        boolean clipToOutline = renderNodeApi29.renderNode.getClipToOutline();
        OutlineResolver outlineResolver = this.outlineResolver;
        boolean z = false;
        boolean z2 = clipToOutline && outlineResolver.usePathForClip;
        if ((i & 1) != 0) {
            renderNodeApi29.renderNode.setScaleX(reusableGraphicsLayerScope.scaleX);
        }
        if ((i & 2) != 0) {
            renderNodeApi29.renderNode.setScaleY(reusableGraphicsLayerScope.scaleY);
        }
        if ((i & 4) != 0) {
            renderNodeApi29.renderNode.setAlpha(reusableGraphicsLayerScope.alpha);
        }
        if ((i & 8) != 0) {
            renderNodeApi29.renderNode.setTranslationX(reusableGraphicsLayerScope.translationX);
        }
        if ((i & 16) != 0) {
            renderNodeApi29.renderNode.setTranslationY(reusableGraphicsLayerScope.translationY);
        }
        if ((i & 32) != 0) {
            renderNodeApi29.renderNode.setElevation(reusableGraphicsLayerScope.shadowElevation);
        }
        if ((i & 64) != 0) {
            renderNodeApi29.renderNode.setAmbientShadowColor(ColorKt.m336toArgb8_81llA(reusableGraphicsLayerScope.ambientShadowColor));
        }
        if ((i & 128) != 0) {
            renderNodeApi29.renderNode.setSpotShadowColor(ColorKt.m336toArgb8_81llA(reusableGraphicsLayerScope.spotShadowColor));
        }
        if ((i & 1024) != 0) {
            renderNodeApi29.renderNode.setRotationZ(reusableGraphicsLayerScope.rotationZ);
        }
        if ((i & 256) != 0) {
            renderNodeApi29.renderNode.setRotationX(reusableGraphicsLayerScope.rotationX);
        }
        if ((i & 512) != 0) {
            renderNodeApi29.renderNode.setRotationY(reusableGraphicsLayerScope.rotationY);
        }
        if ((i & 2048) != 0) {
            renderNodeApi29.renderNode.setCameraDistance(reusableGraphicsLayerScope.cameraDistance);
        }
        if (i2 != 0) {
            renderNodeApi29.renderNode.setPivotX(TransformOrigin.m355getPivotFractionXimpl(this.transformOrigin) * renderNodeApi29.renderNode.getWidth());
            renderNodeApi29.renderNode.setPivotY(TransformOrigin.m356getPivotFractionYimpl(this.transformOrigin) * renderNodeApi29.renderNode.getHeight());
        }
        boolean z3 = reusableGraphicsLayerScope.clip;
        Lock lock = ColorKt.RectangleShape;
        boolean z4 = z3 && reusableGraphicsLayerScope.shape != lock;
        if ((i & 24576) != 0) {
            renderNodeApi29.renderNode.setClipToOutline(z4);
            renderNodeApi29.renderNode.setClipToBounds(reusableGraphicsLayerScope.clip && reusableGraphicsLayerScope.shape == lock);
        }
        if ((131072 & i) != 0) {
            if (Build.VERSION.SDK_INT >= 31) {
                RenderNodeApi29VerificationHelper.INSTANCE.setRenderEffect(renderNodeApi29.renderNode, null);
            } else {
                renderNodeApi29.getClass();
            }
        }
        if ((32768 & i) != 0) {
            int i3 = reusableGraphicsLayerScope.compositingStrategy;
            boolean m325equalsimpl0$1 = ColorKt.m325equalsimpl0$1(i3, 1);
            RenderNode renderNode = renderNodeApi29.renderNode;
            if (m325equalsimpl0$1) {
                renderNode.setUseCompositingLayer(true, null);
                renderNode.setHasOverlappingRendering(true);
            } else if (ColorKt.m325equalsimpl0$1(i3, 2)) {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(false);
            } else {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(true);
            }
        }
        boolean m503updateS_szKao = this.outlineResolver.m503updateS_szKao(reusableGraphicsLayerScope.outline, reusableGraphicsLayerScope.alpha, z4, reusableGraphicsLayerScope.shadowElevation, reusableGraphicsLayerScope.size);
        if (outlineResolver.cacheIsDirty) {
            renderNodeApi29.renderNode.setOutline(outlineResolver.getAndroidOutline());
        }
        if (z4 && outlineResolver.usePathForClip) {
            z = true;
        }
        AndroidComposeView androidComposeView = this.ownerView;
        if (z2 == z && (!z || !m503updateS_szKao)) {
            WrapperRenderNodeLayerHelperMethods.INSTANCE.onDescendantInvalidated(androidComposeView);
        } else if (!this.isDirty && !this.isDestroyed) {
            androidComposeView.invalidate();
            setDirty$1(true);
        }
        if (!this.drawnWithZ && renderNodeApi29.renderNode.getElevation() > 0.0f && (handshake$peerCertificates$2 = this.invalidateParentLayer) != null) {
            handshake$peerCertificates$2.invoke();
        }
        if ((i & 7963) != 0) {
            this.matrixCache.invalidate();
        }
        this.mutatedFields = reusableGraphicsLayerScope.mutatedFields;
    }
}
