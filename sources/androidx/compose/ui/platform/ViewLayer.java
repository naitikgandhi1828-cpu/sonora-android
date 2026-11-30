package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.collection.internal.Lock;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.window.PopupLayout;
import androidx.lifecycle.ViewModelProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public final class ViewLayer extends View implements OwnedLayer {
    public static final PopupLayout.AnonymousClass2 OutlineProvider = new PopupLayout.AnonymousClass2(2);
    public static boolean hasRetrievedMethod;
    public static Field recreateDisplayList;
    public static boolean shouldUseDispatchDraw;
    public static Method updateDisplayListIfDirtyMethod;
    public final ViewModelProvider canvasHolder;
    public Rect clipBoundsCache;
    public boolean clipToBounds;
    public final DrawChildContainer container;
    public NodeCoordinator$drawBlock$1 drawBlock;
    public boolean drawnWithZ;
    public Handshake$peerCertificates$2 invalidateParentLayer;
    public boolean isInvalidated;
    public final long layerId;
    public boolean mHasOverlappingRendering;
    public long mTransformOrigin;
    public final LayerMatrixCache matrixCache;
    public int mutatedFields;
    public final OutlineResolver outlineResolver;
    public final AndroidComposeView ownerView;

    public abstract class UniqueDrawingIdApi29 {
        public static final long getUniqueDrawingId(View view) {
            return view.getUniqueDrawingId();
        }
    }

    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        super(androidComposeView.getContext());
        this.ownerView = androidComposeView;
        this.container = drawChildContainer;
        this.drawBlock = nodeCoordinator$drawBlock$1;
        this.invalidateParentLayer = handshake$peerCertificates$2;
        this.outlineResolver = new OutlineResolver();
        this.canvasHolder = new ViewModelProvider(10, false);
        this.matrixCache = new LayerMatrixCache(ViewLayer$Companion$getMatrix$1.INSTANCE);
        this.mTransformOrigin = TransformOrigin.Center;
        this.mHasOverlappingRendering = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.layerId = View.generateViewId();
    }

    private final Path getManualClipPath() {
        if (getClipToOutline()) {
            OutlineResolver outlineResolver = this.outlineResolver;
            if (outlineResolver.usePathForClip) {
                outlineResolver.updateCache();
                return outlineResolver.outlinePath;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z) {
        if (z != this.isInvalidated) {
            this.isInvalidated = z;
            this.ownerView.notifyLayerIsDirty$ui_release(this, z);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void destroy() {
        setInvalidated(false);
        AndroidComposeView androidComposeView = this.ownerView;
        androidComposeView.observationClearRequested = true;
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        androidComposeView.recycle$ui_release(this);
        this.container.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ViewModelProvider viewModelProvider = this.canvasHolder;
        AndroidCanvas androidCanvas = (AndroidCanvas) viewModelProvider.impl;
        Canvas canvas2 = androidCanvas.internalCanvas;
        androidCanvas.internalCanvas = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            androidCanvas.save();
            this.outlineResolver.clipToOutline(androidCanvas);
            z = true;
        }
        NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = this.drawBlock;
        if (nodeCoordinator$drawBlock$1 != null) {
            nodeCoordinator$drawBlock$1.invoke(androidCanvas, null);
        }
        if (z) {
            androidCanvas.restore();
        }
        ((AndroidCanvas) viewModelProvider.impl).internalCanvas = canvas2;
        setInvalidated(false);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void drawLayer(androidx.compose.ui.graphics.Canvas canvas, GraphicsLayer graphicsLayer) {
        boolean z = getElevation() > 0.0f;
        this.drawnWithZ = z;
        if (z) {
            canvas.enableZ();
        }
        this.container.drawChild$ui_release(canvas, this, getDrawingTime());
        if (this.drawnWithZ) {
            canvas.disableZ();
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final DrawChildContainer getContainer() {
        return this.container;
    }

    public long getLayerId() {
        return this.layerId;
    }

    public final AndroidComposeView getOwnerView() {
        return this.ownerView;
    }

    public long getOwnerViewId() {
        return UniqueDrawingIdApi29.getUniqueDrawingId(this.ownerView);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.mHasOverlappingRendering;
    }

    @Override // android.view.View, androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.ownerView.invalidate();
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: inverseTransform-58bKbWc */
    public final void mo474inverseTransform58bKbWc(float[] fArr) {
        float[] m501calculateInverseMatrixbWbORWo = this.matrixCache.m501calculateInverseMatrixbWbORWo(this);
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
        if (this.clipToBounds) {
            return 0.0f <= m281getXimpl && m281getXimpl < ((float) getWidth()) && 0.0f <= m282getYimpl && m282getYimpl < ((float) getHeight());
        }
        if (!getClipToOutline()) {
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
        LayerMatrixCache layerMatrixCache = this.matrixCache;
        if (!z) {
            Matrix.m342mapimpl(layerMatrixCache.m502calculateMatrixGrdbGEg(this), mutableRect);
            return;
        }
        float[] m501calculateInverseMatrixbWbORWo = layerMatrixCache.m501calculateInverseMatrixbWbORWo(this);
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
        LayerMatrixCache layerMatrixCache = this.matrixCache;
        if (!z) {
            return Matrix.m341mapMKHz9U(j, layerMatrixCache.m502calculateMatrixGrdbGEg(this));
        }
        float[] m501calculateInverseMatrixbWbORWo = layerMatrixCache.m501calculateInverseMatrixbWbORWo(this);
        if (m501calculateInverseMatrixbWbORWo != null) {
            return Matrix.m341mapMKHz9U(j, m501calculateInverseMatrixbWbORWo);
        }
        return 9187343241974906880L;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public final void mo477movegyyYBs(long j) {
        int i = (int) (j >> 32);
        int left = getLeft();
        LayerMatrixCache layerMatrixCache = this.matrixCache;
        if (i != left) {
            offsetLeftAndRight(i - getLeft());
            layerMatrixCache.invalidate();
        }
        int i2 = (int) (j & 4294967295L);
        if (i2 != getTop()) {
            offsetTopAndBottom(i2 - getTop());
            layerMatrixCache.invalidate();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void resetClipBounds() {
        Rect rect;
        if (this.clipToBounds) {
            Rect rect2 = this.clipBoundsCache;
            if (rect2 == null) {
                this.clipBoundsCache = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.checkNotNull(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.clipBoundsCache;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public final void mo478resizeozmzZPI(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (i == getWidth() && i2 == getHeight()) {
            return;
        }
        setPivotX(TransformOrigin.m355getPivotFractionXimpl(this.mTransformOrigin) * i);
        setPivotY(TransformOrigin.m356getPivotFractionYimpl(this.mTransformOrigin) * i2);
        setOutlineProvider(this.outlineResolver.getAndroidOutline() != null ? OutlineProvider : null);
        layout(getLeft(), getTop(), getLeft() + i, getTop() + i2);
        resetClipBounds();
        this.matrixCache.invalidate();
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void reuseLayer(NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        this.container.addView(this);
        this.clipToBounds = false;
        this.drawnWithZ = false;
        this.mTransformOrigin = TransformOrigin.Center;
        this.drawBlock = nodeCoordinator$drawBlock$1;
        this.invalidateParentLayer = handshake$peerCertificates$2;
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public final void mo479transform58bKbWc(float[] fArr) {
        Matrix.m346timesAssign58bKbWc(fArr, this.matrixCache.m502calculateMatrixGrdbGEg(this));
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void updateDisplayList() {
        if (!this.isInvalidated || shouldUseDispatchDraw) {
            return;
        }
        InvertMatrixKt.updateDisplayList(this);
        setInvalidated(false);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void updateLayerProperties(ReusableGraphicsLayerScope reusableGraphicsLayerScope) {
        Handshake$peerCertificates$2 handshake$peerCertificates$2;
        int i = reusableGraphicsLayerScope.mutatedFields | this.mutatedFields;
        if ((i & 4096) != 0) {
            long j = reusableGraphicsLayerScope.transformOrigin;
            this.mTransformOrigin = j;
            setPivotX(TransformOrigin.m355getPivotFractionXimpl(j) * getWidth());
            setPivotY(TransformOrigin.m356getPivotFractionYimpl(this.mTransformOrigin) * getHeight());
        }
        if ((i & 1) != 0) {
            setScaleX(reusableGraphicsLayerScope.scaleX);
        }
        if ((i & 2) != 0) {
            setScaleY(reusableGraphicsLayerScope.scaleY);
        }
        if ((i & 4) != 0) {
            setAlpha(reusableGraphicsLayerScope.alpha);
        }
        if ((i & 8) != 0) {
            setTranslationX(reusableGraphicsLayerScope.translationX);
        }
        if ((i & 16) != 0) {
            setTranslationY(reusableGraphicsLayerScope.translationY);
        }
        if ((i & 32) != 0) {
            setElevation(reusableGraphicsLayerScope.shadowElevation);
        }
        if ((i & 1024) != 0) {
            setRotation(reusableGraphicsLayerScope.rotationZ);
        }
        if ((i & 256) != 0) {
            setRotationX(reusableGraphicsLayerScope.rotationX);
        }
        if ((i & 512) != 0) {
            setRotationY(reusableGraphicsLayerScope.rotationY);
        }
        if ((i & 2048) != 0) {
            setCameraDistancePx(reusableGraphicsLayerScope.cameraDistance);
        }
        boolean z = true;
        boolean z2 = getManualClipPath() != null;
        boolean z3 = reusableGraphicsLayerScope.clip;
        Lock lock = ColorKt.RectangleShape;
        boolean z4 = z3 && reusableGraphicsLayerScope.shape != lock;
        if ((i & 24576) != 0) {
            this.clipToBounds = z3 && reusableGraphicsLayerScope.shape == lock;
            resetClipBounds();
            setClipToOutline(z4);
        }
        boolean m503updateS_szKao = this.outlineResolver.m503updateS_szKao(reusableGraphicsLayerScope.outline, reusableGraphicsLayerScope.alpha, z4, reusableGraphicsLayerScope.shadowElevation, reusableGraphicsLayerScope.size);
        OutlineResolver outlineResolver = this.outlineResolver;
        if (outlineResolver.cacheIsDirty) {
            setOutlineProvider(outlineResolver.getAndroidOutline() != null ? OutlineProvider : null);
        }
        boolean z5 = getManualClipPath() != null;
        if (z2 != z5 || (z5 && m503updateS_szKao)) {
            invalidate();
        }
        if (!this.drawnWithZ && getElevation() > 0.0f && (handshake$peerCertificates$2 = this.invalidateParentLayer) != null) {
            handshake$peerCertificates$2.invoke();
        }
        if ((i & 7963) != 0) {
            this.matrixCache.invalidate();
        }
        int i2 = Build.VERSION.SDK_INT;
        int i3 = i & 64;
        ViewLayerVerificationHelper28 viewLayerVerificationHelper28 = ViewLayerVerificationHelper28.INSTANCE;
        if (i3 != 0) {
            viewLayerVerificationHelper28.setOutlineAmbientShadowColor(this, ColorKt.m336toArgb8_81llA(reusableGraphicsLayerScope.ambientShadowColor));
        }
        if ((i & 128) != 0) {
            viewLayerVerificationHelper28.setOutlineSpotShadowColor(this, ColorKt.m336toArgb8_81llA(reusableGraphicsLayerScope.spotShadowColor));
        }
        if (i2 >= 31 && (131072 & i) != 0) {
            ViewLayerVerificationHelper31.INSTANCE.setRenderEffect(this, null);
        }
        if ((i & 32768) != 0) {
            int i4 = reusableGraphicsLayerScope.compositingStrategy;
            if (ColorKt.m325equalsimpl0$1(i4, 1)) {
                setLayerType(2, null);
            } else if (ColorKt.m325equalsimpl0$1(i4, 2)) {
                setLayerType(0, null);
                z = false;
            } else {
                setLayerType(0, null);
            }
            this.mHasOverlappingRendering = z;
        }
        this.mutatedFields = reusableGraphicsLayerScope.mutatedFields;
    }
}
