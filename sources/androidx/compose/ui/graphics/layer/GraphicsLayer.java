package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.ViewModelProvider;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import com.google.android.gms.tasks.zzw;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.jvm.internal.Lambda;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class GraphicsLayer {
    public Outline androidOutline;
    public boolean clip;
    public final GraphicsLayerV29 impl;
    public androidx.compose.ui.graphics.Outline internalOutline;
    public boolean isReleased;
    public AndroidPath outlinePath;
    public int parentLayerUsages;
    public RectF pathBounds;
    public long pivotOffset;
    public AndroidPath roundRectClipPath;
    public float roundRectCornerRadius;
    public long size;
    public Dispatcher softwareLayerPaint;
    public long topLeft;
    public boolean usePathForClip;
    public Density density = DrawStyle.DefaultDensity;
    public LayoutDirection layoutDirection = LayoutDirection.Ltr;
    public Lambda drawBlock = GraphicsLayer$drawBlock$1.INSTANCE;
    public final AbstractMap$toString$1 clipDrawBlock = new AbstractMap$toString$1(2, this);
    public boolean outlineDirty = true;
    public long roundRectOutlineTopLeft = 0;
    public long roundRectOutlineSize = 9205357640488583168L;
    public final zzw childDependenciesTracker = new zzw();

    static {
        int i = LayerManager.$r8$clinit;
        int i2 = LayerManager.$r8$clinit;
    }

    public GraphicsLayer(GraphicsLayerV29 graphicsLayerV29) {
        this.impl = graphicsLayerV29;
        graphicsLayerV29.setClip(false);
        this.topLeft = 0L;
        this.size = 0L;
        this.pivotOffset = 9205357640488583168L;
    }

    public final void configureOutlineAndClip() {
        if (this.outlineDirty) {
            boolean z = this.clip;
            GraphicsLayerV29 graphicsLayerV29 = this.impl;
            RenderNode renderNode = graphicsLayerV29.renderNode;
            if (z || graphicsLayerV29.shadowElevation > 0.0f) {
                AndroidPath androidPath = this.outlinePath;
                if (androidPath != null) {
                    RectF rectF = this.pathBounds;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.pathBounds = rectF;
                    }
                    Path path = androidPath.internalPath;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    Outline outline = this.androidOutline;
                    if (outline == null) {
                        outline = new Outline();
                        this.androidOutline = outline;
                    }
                    if (i >= 30) {
                        OutlineVerificationHelper.INSTANCE.setPath(outline, androidPath);
                    } else {
                        outline.setConvexPath(path);
                    }
                    this.usePathForClip = !outline.canClip();
                    this.outlinePath = androidPath;
                    outline.setAlpha(graphicsLayerV29.alpha);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    graphicsLayerV29.outlineIsProvided = true;
                    graphicsLayerV29.applyClip$1();
                    if (this.usePathForClip && this.clip) {
                        graphicsLayerV29.setClip(false);
                        renderNode.discardDisplayList();
                    } else {
                        graphicsLayerV29.setClip(this.clip);
                    }
                } else {
                    graphicsLayerV29.setClip(z);
                    Outline outline2 = this.androidOutline;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.androidOutline = outline2;
                    }
                    long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(this.size);
                    long j = this.roundRectOutlineTopLeft;
                    long j2 = this.roundRectOutlineSize;
                    long j3 = j2 == 9205357640488583168L ? m587toSizeozmzZPI : j2;
                    outline2.setRoundRect(Math.round(Offset.m281getXimpl(j)), Math.round(Offset.m282getYimpl(j)), Math.round(Size.m294getWidthimpl(j3) + Offset.m281getXimpl(j)), Math.round(Size.m292getHeightimpl(j3) + Offset.m282getYimpl(j)), this.roundRectCornerRadius);
                    outline2.setAlpha(graphicsLayerV29.alpha);
                    Math.round(Size.m294getWidthimpl(j3));
                    Math.round(Size.m292getHeightimpl(j3));
                    renderNode.setOutline(outline2);
                    graphicsLayerV29.outlineIsProvided = true;
                    graphicsLayerV29.applyClip$1();
                }
            } else {
                graphicsLayerV29.setClip(false);
                renderNode.setOutline(null);
                graphicsLayerV29.outlineIsProvided = false;
                graphicsLayerV29.applyClip$1();
            }
        }
        this.outlineDirty = false;
    }

    public final void discardContentIfReleasedAndHaveNoParentLayerUsages() {
        if (this.isReleased && this.parentLayerUsages == 0) {
            zzw zzwVar = this.childDependenciesTracker;
            GraphicsLayer graphicsLayer = (GraphicsLayer) zzwVar.zza;
            if (graphicsLayer != null) {
                graphicsLayer.onRemovedFromParentLayer();
                zzwVar.zza = null;
            }
            MutableScatterSet mutableScatterSet = (MutableScatterSet) zzwVar.zzb;
            if (mutableScatterSet != null) {
                Object[] objArr = mutableScatterSet.elements;
                long[] jArr = mutableScatterSet.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((GraphicsLayer) objArr[(i << 3) + i3]).onRemovedFromParentLayer();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                mutableScatterSet.clear();
            }
            this.impl.renderNode.discardDisplayList();
        }
    }

    public final androidx.compose.ui.graphics.Outline getOutline() {
        androidx.compose.ui.graphics.Outline rectangle;
        androidx.compose.ui.graphics.Outline outline = this.internalOutline;
        AndroidPath androidPath = this.outlinePath;
        if (outline != null) {
            return outline;
        }
        if (androidPath != null) {
            Outline.Generic generic = new Outline.Generic(androidPath);
            this.internalOutline = generic;
            return generic;
        }
        long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(this.size);
        long j = this.roundRectOutlineTopLeft;
        long j2 = this.roundRectOutlineSize;
        if (j2 != 9205357640488583168L) {
            m587toSizeozmzZPI = j2;
        }
        float m281getXimpl = Offset.m281getXimpl(j);
        float m282getYimpl = Offset.m282getYimpl(j);
        float m294getWidthimpl = Size.m294getWidthimpl(m587toSizeozmzZPI) + m281getXimpl;
        float m292getHeightimpl = Size.m292getHeightimpl(m587toSizeozmzZPI) + m282getYimpl;
        float f = this.roundRectCornerRadius;
        if (f > 0.0f) {
            long CornerRadius = Trace.CornerRadius(f, f);
            long CornerRadius2 = Trace.CornerRadius(CornerRadius.m275getXimpl(CornerRadius), CornerRadius.m276getYimpl(CornerRadius));
            rectangle = new Outline.Rounded(new RoundRect(m281getXimpl, m282getYimpl, m294getWidthimpl, m292getHeightimpl, CornerRadius2, CornerRadius2, CornerRadius2, CornerRadius2));
        } else {
            rectangle = new Outline.Rectangle(new Rect(m281getXimpl, m282getYimpl, m294getWidthimpl, m292getHeightimpl));
        }
        this.internalOutline = rectangle;
        return rectangle;
    }

    public final void onRemovedFromParentLayer() {
        this.parentLayerUsages--;
        discardContentIfReleasedAndHaveNoParentLayerUsages();
    }

    public final void recordInternal() {
        zzw zzwVar = this.childDependenciesTracker;
        zzwVar.zze = (GraphicsLayer) zzwVar.zza;
        MutableScatterSet mutableScatterSet = (MutableScatterSet) zzwVar.zzb;
        if (mutableScatterSet != null && mutableScatterSet.isNotEmpty()) {
            MutableScatterSet mutableScatterSet2 = (MutableScatterSet) zzwVar.zzf;
            if (mutableScatterSet2 == null) {
                int i = ScatterSetKt.$r8$clinit;
                mutableScatterSet2 = new MutableScatterSet();
                zzwVar.zzf = mutableScatterSet2;
            }
            mutableScatterSet2.plusAssign(mutableScatterSet);
            mutableScatterSet.clear();
        }
        zzwVar.zzc = true;
        Density density = this.density;
        LayoutDirection layoutDirection = this.layoutDirection;
        AbstractMap$toString$1 abstractMap$toString$1 = this.clipDrawBlock;
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        CanvasDrawScope canvasDrawScope = graphicsLayerV29.canvasDrawScope;
        RenderNode renderNode = graphicsLayerV29.renderNode;
        RecordingCanvas beginRecording = renderNode.beginRecording();
        try {
            ViewModelProvider viewModelProvider = graphicsLayerV29.canvasHolder;
            AndroidCanvas androidCanvas = (AndroidCanvas) viewModelProvider.impl;
            Canvas canvas = androidCanvas.internalCanvas;
            androidCanvas.internalCanvas = beginRecording;
            ImageLoader$Builder imageLoader$Builder = canvasDrawScope.drawContext;
            imageLoader$Builder.setDensity(density);
            imageLoader$Builder.setLayoutDirection(layoutDirection);
            imageLoader$Builder.defaults = this;
            imageLoader$Builder.m650setSizeuvyYCjk(graphicsLayerV29.size);
            imageLoader$Builder.setCanvas(androidCanvas);
            abstractMap$toString$1.invoke(canvasDrawScope);
            ((AndroidCanvas) viewModelProvider.impl).internalCanvas = canvas;
            renderNode.endRecording();
            zzwVar.zzc = false;
            GraphicsLayer graphicsLayer = (GraphicsLayer) zzwVar.zze;
            if (graphicsLayer != null) {
                graphicsLayer.onRemovedFromParentLayer();
            }
            MutableScatterSet mutableScatterSet3 = (MutableScatterSet) zzwVar.zzf;
            if (mutableScatterSet3 == null || !mutableScatterSet3.isNotEmpty()) {
                return;
            }
            Object[] objArr = mutableScatterSet3.elements;
            long[] jArr = mutableScatterSet3.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                ((GraphicsLayer) objArr[(i2 << 3) + i4]).onRemovedFromParentLayer();
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        }
                    }
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            mutableScatterSet3.clear();
        } catch (Throwable th) {
            renderNode.endRecording();
            throw th;
        }
    }

    public final void setAlpha(float f) {
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        if (graphicsLayerV29.alpha == f) {
            return;
        }
        graphicsLayerV29.alpha = f;
        graphicsLayerV29.renderNode.setAlpha(f);
    }

    /* renamed from: setRoundRectOutline-TNW_H78, reason: not valid java name */
    public final void m392setRoundRectOutlineTNW_H78(float f, long j, long j2) {
        if (Offset.m279equalsimpl0(this.roundRectOutlineTopLeft, j) && Size.m291equalsimpl0(this.roundRectOutlineSize, j2) && this.roundRectCornerRadius == f && this.outlinePath == null) {
            return;
        }
        this.internalOutline = null;
        this.outlinePath = null;
        this.outlineDirty = true;
        this.usePathForClip = false;
        this.roundRectOutlineTopLeft = j;
        this.roundRectOutlineSize = j2;
        this.roundRectCornerRadius = f;
        configureOutlineAndClip();
    }
}
