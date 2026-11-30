package androidx.compose.runtime;

import android.graphics.Bitmap;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.SuspendAnimationKt$animateTo$2;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.BorderCache;
import androidx.compose.foundation.BorderKt$drawRectBorder$1;
import androidx.compose.foundation.BorderModifierNode;
import androidx.compose.foundation.ClickableNode;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ImageKt$Image$1;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableNode;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridMeasureResult;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$callback$1;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* loaded from: classes.dex */
public final class Recomposer$effectJob$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Recomposer$effectJob$1$1(int i, Object obj) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x05fc, code lost:
    
        if (r16 != false) goto L239;
     */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0618  */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        BlendModeColorFilter blendModeColorFilter;
        int i;
        boolean z;
        CanvasDrawScope canvasDrawScope;
        float f;
        float f2;
        ImageLoader$Builder imageLoader$Builder;
        long m649getSizeNHjbRc;
        float m294getWidthimpl;
        Bitmap bitmap;
        float f3;
        LazyGridMeasuredLine lazyGridMeasuredLine;
        int i2;
        List list;
        int i3;
        long j = 4294967295L;
        int i4 = 2;
        int i5 = 4;
        float f4 = 0.0f;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                Recomposer recomposer = (Recomposer) this.this$0;
                synchronized (recomposer.stateLock) {
                    try {
                        Job job = recomposer.runnerJob;
                        if (job != null) {
                            StateFlowImpl stateFlowImpl = recomposer._state;
                            Recomposer.State state = Recomposer.State.ShuttingDown;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, state);
                            StateFlowImpl stateFlowImpl2 = Recomposer._runningRecomposers;
                            job.cancel(cancellationException);
                            recomposer.workContinuation = null;
                            job.invokeOnCompletion(new Latch$await$2$2(recomposer, 1, th));
                        } else {
                            recomposer.closeCause = cancellationException;
                            StateFlowImpl stateFlowImpl3 = recomposer._state;
                            Recomposer.State state2 = Recomposer.State.ShutDown;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, state2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                State state3 = (State) ((AnimatedContentTransitionScopeImpl) this.this$0).targetSizeMap.get(obj);
                return new IntSize(state3 != null ? ((IntSize) state3.getValue()).packedValue : 0L);
            case 2:
                AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                float f5 = animationVector4D.v2;
                if (f5 < 0.0f) {
                    f5 = 0.0f;
                }
                if (f5 > 1.0f) {
                    f5 = 1.0f;
                }
                float f6 = animationVector4D.v3;
                if (f6 < -0.5f) {
                    f6 = -0.5f;
                }
                if (f6 > 0.5f) {
                    f6 = 0.5f;
                }
                float f7 = animationVector4D.v4;
                float f8 = f7 >= -0.5f ? f7 : -0.5f;
                float f9 = f8 > 0.5f ? 0.5f : f8;
                float f10 = animationVector4D.v1;
                float f11 = f10 < 0.0f ? 0.0f : f10;
                return new Color(Color.m312convertvNxB06k(ColorKt.Color(f5, f6, f9, f11 <= 1.0f ? f11 : 1.0f, ColorSpaces.Oklab), (ColorSpace) this.this$0));
            case 3:
                ((ReusableGraphicsLayerScope) obj).setAlpha(((Number) ((Transition.TransitionAnimationState) this.this$0).value$delegate.getValue()).floatValue());
                return Unit.INSTANCE;
            case 4:
                AnimationScope animationScope = (AnimationScope) obj;
                Object value = animationScope.value$delegate.getValue();
                TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
                ((Function2) this.this$0).invoke(value, SuspendAnimationKt$animateTo$2.INSTANCE$7.invoke(animationScope.velocityVector));
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                BorderModifierNode borderModifierNode = (BorderModifierNode) this.this$0;
                if (cacheDrawScope.getDensity() * borderModifierNode.width < 0.0f || Size.m293getMinDimensionimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) <= 0.0f) {
                    return cacheDrawScope.onDrawWithContent(ImageKt$Image$1.AnonymousClass1.INSTANCE$1);
                }
                float f12 = 2;
                final float min = Math.min(Dp.m572equalsimpl0(borderModifierNode.width, 0.0f) ? 1.0f : (float) Math.ceil(cacheDrawScope.getDensity() * borderModifierNode.width), (float) Math.ceil(Size.m293getMinDimensionimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) / f12));
                final float f13 = min / f12;
                final long Offset = TsUtil.Offset(f13, f13);
                final long Size = FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) - min, Size.m292getHeightimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) - min);
                float f14 = min * f12;
                boolean z2 = f14 > Size.m293getMinDimensionimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc());
                Outline mo11createOutlinePq9zytI = borderModifierNode.shape.mo11createOutlinePq9zytI(cacheDrawScope.cacheParams.mo244getSizeNHjbRc(), cacheDrawScope.cacheParams.getLayoutDirection(), cacheDrawScope);
                if (!(mo11createOutlinePq9zytI instanceof Outline.Generic)) {
                    if (!(mo11createOutlinePq9zytI instanceof Outline.Rounded)) {
                        if (!(mo11createOutlinePq9zytI instanceof Outline.Rectangle)) {
                            throw new HttpException();
                        }
                        SolidColor solidColor = borderModifierNode.brush;
                        long j2 = z2 ? 0L : Offset;
                        if (z2) {
                            Size = cacheDrawScope.cacheParams.mo244getSizeNHjbRc();
                        }
                        return cacheDrawScope.onDrawWithContent(new BorderKt$drawRectBorder$1(solidColor, j2, Size, z2 ? Fill.INSTANCE : new Stroke(min, 0.0f, 0, 0, null, 30), 0));
                    }
                    final SolidColor solidColor2 = borderModifierNode.brush;
                    RoundRect roundRect = ((Outline.Rounded) mo11createOutlinePq9zytI).roundRect;
                    if (TextUnitKt.isSimple(roundRect)) {
                        final Stroke stroke = new Stroke(min, 0.0f, 0, 0, null, 30);
                        final long j3 = roundRect.topLeftCornerRadius;
                        final boolean z3 = z2;
                        return cacheDrawScope.onDrawWithContent(new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj2;
                                layoutNodeDrawScope.drawContent();
                                if (z3) {
                                    DrawScope.m387drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor2, 0L, 0L, j3, null, 246);
                                } else {
                                    long j4 = j3;
                                    float m275getXimpl = CornerRadius.m275getXimpl(j4);
                                    float f15 = f13;
                                    if (m275getXimpl < f15) {
                                        float f16 = min;
                                        CanvasDrawScope canvasDrawScope2 = layoutNodeDrawScope.canvasDrawScope;
                                        float m294getWidthimpl2 = Size.m294getWidthimpl(canvasDrawScope2.mo391getSizeNHjbRc());
                                        float f17 = min;
                                        float f18 = m294getWidthimpl2 - f17;
                                        float m292getHeightimpl = Size.m292getHeightimpl(canvasDrawScope2.mo391getSizeNHjbRc()) - f17;
                                        SolidColor solidColor3 = solidColor2;
                                        long j5 = j3;
                                        ImageLoader$Builder imageLoader$Builder2 = canvasDrawScope2.drawContext;
                                        long m649getSizeNHjbRc2 = imageLoader$Builder2.m649getSizeNHjbRc();
                                        imageLoader$Builder2.getCanvas().save();
                                        try {
                                            ((DrawResult) imageLoader$Builder2.applicationContext).m246clipRectN_I0leg(f16, f16, f18, m292getHeightimpl, 0);
                                            DrawScope.m387drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor3, 0L, 0L, j5, null, 246);
                                        } finally {
                                            Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder2, m649getSizeNHjbRc2);
                                        }
                                    } else {
                                        DrawScope.m387drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor2, Offset, Size, ImageKt.m40shrinkKibmq7A(f15, j4), stroke, 208);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    if (borderModifierNode.borderCache == null) {
                        borderModifierNode.borderCache = new BorderCache();
                    }
                    BorderCache borderCache = borderModifierNode.borderCache;
                    Intrinsics.checkNotNull(borderCache);
                    Path path = borderCache.borderPath;
                    if (path == null) {
                        path = ColorKt.Path();
                        borderCache.borderPath = path;
                    }
                    AndroidPath androidPath = (AndroidPath) path;
                    androidPath.reset();
                    Path.addRoundRect$default(androidPath, roundRect);
                    if (!z2) {
                        Path Path = ColorKt.Path();
                        Path.addRoundRect$default(Path, new RoundRect(min, min, roundRect.getWidth() - min, roundRect.getHeight() - min, ImageKt.m40shrinkKibmq7A(min, roundRect.topLeftCornerRadius), ImageKt.m40shrinkKibmq7A(min, roundRect.topRightCornerRadius), ImageKt.m40shrinkKibmq7A(min, roundRect.bottomRightCornerRadius), ImageKt.m40shrinkKibmq7A(min, roundRect.bottomLeftCornerRadius)));
                        androidPath.m305opN5in7k0(androidPath, Path, 0);
                    }
                    return cacheDrawScope.onDrawWithContent(new ScaffoldKt$Scaffold$1$1(androidPath, 9, solidColor2));
                }
                SolidColor solidColor3 = borderModifierNode.brush;
                Outline.Generic generic = (Outline.Generic) mo11createOutlinePq9zytI;
                if (z2) {
                    return cacheDrawScope.onDrawWithContent(new ScaffoldKt$Scaffold$1$1(generic, 8, solidColor3));
                }
                if (solidColor3 != null) {
                    long j4 = solidColor3.value;
                    blendModeColorFilter = new BlendModeColorFilter(j4, 5, BlendModeColorFilterHelper.INSTANCE.m308BlendModeColorFilterxETnrds(j4, 5));
                    i = 1;
                } else {
                    blendModeColorFilter = null;
                    i = 0;
                }
                AndroidPath androidPath2 = generic.path;
                Rect bounds = androidPath2.getBounds();
                if (borderModifierNode.borderCache == null) {
                    borderModifierNode.borderCache = new BorderCache();
                }
                BorderCache borderCache2 = borderModifierNode.borderCache;
                Intrinsics.checkNotNull(borderCache2);
                Path path2 = borderCache2.borderPath;
                if (path2 == null) {
                    path2 = ColorKt.Path();
                    borderCache2.borderPath = path2;
                }
                AndroidPath androidPath3 = (AndroidPath) path2;
                androidPath3.reset();
                Path.addRect$default(path2, bounds);
                androidPath3.m305opN5in7k0(androidPath3, androidPath2, 0);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                long IntSize = IntSizeKt.IntSize((int) Math.ceil(bounds.getWidth()), (int) Math.ceil(bounds.getHeight()));
                BorderCache borderCache3 = borderModifierNode.borderCache;
                Intrinsics.checkNotNull(borderCache3);
                AndroidImageBitmap androidImageBitmap = borderCache3.imageBitmap;
                Canvas canvas = borderCache3.canvas;
                ImageBitmapConfig imageBitmapConfig = androidImageBitmap != null ? new ImageBitmapConfig(androidImageBitmap.m304getConfig_sVssgQ()) : null;
                try {
                    try {
                        if (!(imageBitmapConfig == null ? false : ImageBitmapConfig.m339equalsimpl0(imageBitmapConfig.value, 0))) {
                            ImageBitmapConfig imageBitmapConfig2 = androidImageBitmap != null ? new ImageBitmapConfig(androidImageBitmap.m304getConfig_sVssgQ()) : null;
                            if (!(imageBitmapConfig2 != null && i == imageBitmapConfig2.value)) {
                                z = false;
                                if (androidImageBitmap != null && canvas != null) {
                                    m294getWidthimpl = Size.m294getWidthimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc());
                                    bitmap = androidImageBitmap.bitmap;
                                    if (m294getWidthimpl <= bitmap.getWidth()) {
                                        if (Size.m292getHeightimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) <= bitmap.getHeight()) {
                                        }
                                    }
                                }
                                androidImageBitmap = ColorKt.m321ImageBitmapx__hDU$default((int) (IntSize >> 32), (int) (4294967295L & IntSize), i);
                                borderCache3.imageBitmap = androidImageBitmap;
                                canvas = ColorKt.Canvas(androidImageBitmap);
                                borderCache3.canvas = canvas;
                                canvasDrawScope = borderCache3.canvasDrawScope;
                                if (canvasDrawScope == null) {
                                    canvasDrawScope = new CanvasDrawScope();
                                    borderCache3.canvasDrawScope = canvasDrawScope;
                                }
                                long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(IntSize);
                                LayoutDirection layoutDirection = cacheDrawScope.cacheParams.getLayoutDirection();
                                CanvasDrawScope.DrawParams drawParams = canvasDrawScope.drawParams;
                                Density density = drawParams.density;
                                LayoutDirection layoutDirection2 = drawParams.layoutDirection;
                                Canvas canvas2 = drawParams.canvas;
                                long j5 = drawParams.size;
                                drawParams.density = cacheDrawScope;
                                drawParams.layoutDirection = layoutDirection;
                                drawParams.canvas = canvas;
                                drawParams.size = m587toSizeozmzZPI;
                                canvas.save();
                                DrawScope.m386drawRectnJ9OG0$default(canvasDrawScope, Color.Black, 0L, m587toSizeozmzZPI, 0.0f, 58);
                                f = -bounds.left;
                                f2 = -bounds.top;
                                imageLoader$Builder = canvasDrawScope.drawContext;
                                ((DrawResult) imageLoader$Builder.applicationContext).translate(f, f2);
                                DrawScope.m383drawPathGBMwjPU$default(canvasDrawScope, generic.path, solidColor3, 0.0f, new Stroke(f14, 0.0f, 0, 0, null, 30), 52);
                                float f15 = 1;
                                float m294getWidthimpl2 = (Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()) + f15) / Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc());
                                float m292getHeightimpl = (Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()) + f15) / Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc());
                                long mo390getCenterF1C5BW0 = canvasDrawScope.mo390getCenterF1C5BW0();
                                m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
                                imageLoader$Builder.getCanvas().save();
                                AndroidImageBitmap androidImageBitmap2 = androidImageBitmap;
                                ((DrawResult) imageLoader$Builder.applicationContext).m250scale0AR0LA0(m294getWidthimpl2, m292getHeightimpl, mo390getCenterF1C5BW0);
                                DrawScope.m383drawPathGBMwjPU$default(canvasDrawScope, path2, solidColor3, 0.0f, null, 28);
                                ((DrawResult) imageLoader$Builder.applicationContext).translate(-f, -f2);
                                canvas.restore();
                                drawParams.density = density;
                                drawParams.layoutDirection = layoutDirection2;
                                drawParams.canvas = canvas2;
                                drawParams.size = j5;
                                androidImageBitmap2.bitmap.prepareToDraw();
                                ref$ObjectRef.element = androidImageBitmap2;
                                return cacheDrawScope.onDrawWithContent(new MultiParagraph$fillBoundingBoxes$1(1, IntSize, bounds, ref$ObjectRef, blendModeColorFilter));
                            }
                        }
                        ((DrawResult) imageLoader$Builder.applicationContext).m250scale0AR0LA0(m294getWidthimpl2, m292getHeightimpl, mo390getCenterF1C5BW0);
                        DrawScope.m383drawPathGBMwjPU$default(canvasDrawScope, path2, solidColor3, 0.0f, null, 28);
                        ((DrawResult) imageLoader$Builder.applicationContext).translate(-f, -f2);
                        canvas.restore();
                        drawParams.density = density;
                        drawParams.layoutDirection = layoutDirection2;
                        drawParams.canvas = canvas2;
                        drawParams.size = j5;
                        androidImageBitmap2.bitmap.prepareToDraw();
                        ref$ObjectRef.element = androidImageBitmap2;
                        return cacheDrawScope.onDrawWithContent(new MultiParagraph$fillBoundingBoxes$1(1, IntSize, bounds, ref$ObjectRef, blendModeColorFilter));
                    } finally {
                        imageLoader$Builder.getCanvas().restore();
                        imageLoader$Builder.m650setSizeuvyYCjk(m649getSizeNHjbRc);
                    }
                    DrawScope.m383drawPathGBMwjPU$default(canvasDrawScope, generic.path, solidColor3, 0.0f, new Stroke(f14, 0.0f, 0, 0, null, 30), 52);
                    float f152 = 1;
                    float m294getWidthimpl22 = (Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()) + f152) / Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc());
                    float m292getHeightimpl2 = (Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()) + f152) / Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc());
                    long mo390getCenterF1C5BW02 = canvasDrawScope.mo390getCenterF1C5BW0();
                    m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
                    imageLoader$Builder.getCanvas().save();
                    AndroidImageBitmap androidImageBitmap22 = androidImageBitmap;
                } catch (Throwable th3) {
                    ((DrawResult) imageLoader$Builder.applicationContext).translate(-f, -f2);
                    throw th3;
                }
                z = true;
                if (androidImageBitmap != null) {
                    m294getWidthimpl = Size.m294getWidthimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc());
                    bitmap = androidImageBitmap.bitmap;
                    if (m294getWidthimpl <= bitmap.getWidth()) {
                    }
                }
                androidImageBitmap = ColorKt.m321ImageBitmapx__hDU$default((int) (IntSize >> 32), (int) (4294967295L & IntSize), i);
                borderCache3.imageBitmap = androidImageBitmap;
                canvas = ColorKt.Canvas(androidImageBitmap);
                borderCache3.canvas = canvas;
                canvasDrawScope = borderCache3.canvasDrawScope;
                if (canvasDrawScope == null) {
                }
                long m587toSizeozmzZPI2 = IntSizeKt.m587toSizeozmzZPI(IntSize);
                LayoutDirection layoutDirection3 = cacheDrawScope.cacheParams.getLayoutDirection();
                CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.drawParams;
                Density density2 = drawParams2.density;
                LayoutDirection layoutDirection22 = drawParams2.layoutDirection;
                Canvas canvas22 = drawParams2.canvas;
                long j52 = drawParams2.size;
                drawParams2.density = cacheDrawScope;
                drawParams2.layoutDirection = layoutDirection3;
                drawParams2.canvas = canvas;
                drawParams2.size = m587toSizeozmzZPI2;
                canvas.save();
                DrawScope.m386drawRectnJ9OG0$default(canvasDrawScope, Color.Black, 0L, m587toSizeozmzZPI2, 0.0f, 58);
                f = -bounds.left;
                f2 = -bounds.top;
                imageLoader$Builder = canvasDrawScope.drawContext;
                ((DrawResult) imageLoader$Builder.applicationContext).translate(f, f2);
                break;
            case OffsetKt.End /* 6 */:
                long j6 = ((Offset) obj).packedValue;
                ClickableNode clickableNode = (ClickableNode) this.this$0;
                if (clickableNode.enabled) {
                    clickableNode.onClick.invoke();
                }
                return Unit.INSTANCE;
            case 7:
                float floatValue = ((Number) obj).floatValue();
                ScrollState scrollState = (ScrollState) this.this$0;
                float intValue = scrollState.value$delegate.getIntValue() + floatValue + scrollState.accumulator;
                float coerceIn = Collections.coerceIn(intValue, 0.0f, scrollState._maxValueState.getIntValue());
                boolean z4 = intValue == coerceIn;
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = scrollState.value$delegate;
                float intValue2 = coerceIn - parcelableSnapshotMutableIntState.getIntValue();
                int round = Math.round(intValue2);
                parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + round);
                scrollState.accumulator = intValue2 - round;
                if (!z4) {
                    floatValue = intValue2;
                }
                return Float.valueOf(floatValue);
            case 8:
                ((ContextMenuState) this.this$0).status$delegate.setValue(new ContextMenuState.Status.Open(((Offset) obj).packedValue));
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                ((ScrollableNode) this.this$0).contentInViewNode.focusedChild = (LayoutCoordinates) obj;
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                long j7 = ((Offset) obj).packedValue;
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.this$0;
                return new Offset(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic, scrollingLogic.outerStateScope, j7, scrollingLogic.latestScrollSource));
            case 11:
                float f16 = -((Number) obj).floatValue();
                LazyListState lazyListState = (LazyListState) this.this$0;
                if ((f16 < 0.0f && !lazyListState.getCanScrollForward()) || (f16 > 0.0f && !lazyListState.getCanScrollBackward())) {
                    f3 = 0.0f;
                } else {
                    if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + lazyListState.scrollToBeConsumed).toString());
                    }
                    float f17 = lazyListState.scrollToBeConsumed + f16;
                    lazyListState.scrollToBeConsumed = f17;
                    if (Math.abs(f17) > 0.5f) {
                        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListState.layoutInfoState.getValue();
                        float f18 = lazyListState.scrollToBeConsumed;
                        int round2 = Math.round(f18);
                        LazyListMeasureResult lazyListMeasureResult2 = lazyListState.postLookaheadLayoutInfo;
                        boolean tryToApplyScrollWithoutRemeasure = lazyListMeasureResult.tryToApplyScrollWithoutRemeasure(round2, !lazyListState.hasLookaheadPassOccurred);
                        if (tryToApplyScrollWithoutRemeasure && lazyListMeasureResult2 != null) {
                            tryToApplyScrollWithoutRemeasure = lazyListMeasureResult2.tryToApplyScrollWithoutRemeasure(round2, true);
                        }
                        if (tryToApplyScrollWithoutRemeasure) {
                            lazyListState.applyMeasureResult$foundation_release(lazyListMeasureResult, lazyListState.hasLookaheadPassOccurred, true);
                            lazyListState.placementScopeInvalidator.setValue(Unit.INSTANCE);
                            lazyListState.notifyPrefetchOnScroll(f18 - lazyListState.scrollToBeConsumed, lazyListMeasureResult);
                        } else {
                            LayoutNode layoutNode = lazyListState.remeasurement;
                            if (layoutNode != null) {
                                layoutNode.forceRemeasure();
                            }
                            lazyListState.notifyPrefetchOnScroll(f18 - lazyListState.scrollToBeConsumed, lazyListState.getLayoutInfo());
                        }
                    }
                    if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                        f16 -= lazyListState.scrollToBeConsumed;
                        lazyListState.scrollToBeConsumed = 0.0f;
                    }
                    f3 = f16;
                }
                return Float.valueOf(-f3);
            case 12:
                float f19 = -((Number) obj).floatValue();
                LazyGridState lazyGridState = (LazyGridState) this.this$0;
                if ((f19 >= 0.0f || lazyGridState.getCanScrollForward()) && (f19 <= 0.0f || lazyGridState.getCanScrollBackward())) {
                    if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + lazyGridState.scrollToBeConsumed).toString());
                    }
                    float f20 = lazyGridState.scrollToBeConsumed + f19;
                    lazyGridState.scrollToBeConsumed = f20;
                    if (Math.abs(f20) > 0.5f) {
                        LazyGridMeasureResult lazyGridMeasureResult = (LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue();
                        float f21 = lazyGridState.scrollToBeConsumed;
                        int roundToInt = MathKt.roundToInt(f21);
                        if (!lazyGridMeasureResult.remeasureNeeded) {
                            ?? r7 = lazyGridMeasureResult.visibleItemsInfo;
                            if (!r7.isEmpty() && (lazyGridMeasuredLine = lazyGridMeasureResult.firstVisibleLine) != null && (i2 = lazyGridMeasureResult.firstVisibleLineScrollOffset - roundToInt) >= 0 && i2 < lazyGridMeasuredLine.mainAxisSizeWithSpacings) {
                                LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) CollectionsKt.first((List) r7);
                                LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) CollectionsKt.last(r7);
                                if (!lazyGridMeasuredItem.nonScrollableItem && !lazyGridMeasuredItem2.nonScrollableItem) {
                                    Orientation orientation = lazyGridMeasureResult.orientation;
                                    int i6 = lazyGridMeasureResult.viewportEndOffset;
                                    int i7 = lazyGridMeasureResult.viewportStartOffset;
                                    if (roundToInt >= 0 ? Math.min(i7 - TsUtil.offsetOnMainAxis(lazyGridMeasuredItem, orientation), i6 - TsUtil.offsetOnMainAxis(lazyGridMeasuredItem2, orientation)) > roundToInt : Math.min((TsUtil.offsetOnMainAxis(lazyGridMeasuredItem, orientation) + lazyGridMeasuredItem.mainAxisSizeWithSpacings) - i7, (TsUtil.offsetOnMainAxis(lazyGridMeasuredItem2, orientation) + lazyGridMeasuredItem2.mainAxisSizeWithSpacings) - i6) > (-roundToInt)) {
                                        lazyGridMeasureResult.firstVisibleLineScrollOffset -= roundToInt;
                                        int size = r7.size();
                                        int i8 = 0;
                                        List list2 = r7;
                                        while (i8 < size) {
                                            LazyGridMeasuredItem lazyGridMeasuredItem3 = (LazyGridMeasuredItem) list2.get(i8);
                                            if (!lazyGridMeasuredItem3.nonScrollableItem) {
                                                long j8 = lazyGridMeasuredItem3.offset;
                                                lazyGridMeasuredItem3.offset = TsUtil.IntOffset((int) (j8 >> 32), ((int) (j8 & j)) + roundToInt);
                                                int size2 = lazyGridMeasuredItem3.placeables.size();
                                                int i9 = 0;
                                                list2 = list2;
                                                while (i9 < size2) {
                                                    LazyLayoutItemAnimation animation = lazyGridMeasuredItem3.animator.getAnimation(i9, lazyGridMeasuredItem3.key);
                                                    if (animation != null) {
                                                        long j9 = animation.rawOffset;
                                                        list = list2;
                                                        i3 = size;
                                                        animation.rawOffset = TsUtil.IntOffset((int) (j9 >> 32), ((int) (j9 & 4294967295L)) + roundToInt);
                                                    } else {
                                                        list = list2;
                                                        i3 = size;
                                                    }
                                                    i9++;
                                                    size = i3;
                                                    list2 = list;
                                                }
                                            }
                                            i8++;
                                            size = size;
                                            list2 = list2;
                                            j = 4294967295L;
                                        }
                                        lazyGridMeasureResult.consumedScroll = roundToInt;
                                        if (!lazyGridMeasureResult.canScrollForward && roundToInt > 0) {
                                            lazyGridMeasureResult.canScrollForward = true;
                                        }
                                        lazyGridState.applyMeasureResult$foundation_release(lazyGridMeasureResult, true);
                                        lazyGridState.placementScopeInvalidator.setValue(Unit.INSTANCE);
                                        lazyGridState.notifyPrefetchOnScroll(f21 - lazyGridState.scrollToBeConsumed, lazyGridMeasureResult);
                                    }
                                }
                            }
                        }
                        LayoutNode layoutNode2 = lazyGridState.remeasurement;
                        if (layoutNode2 != null) {
                            layoutNode2.forceRemeasure();
                        }
                        lazyGridState.notifyPrefetchOnScroll(f21 - lazyGridState.scrollToBeConsumed, lazyGridState.getLayoutInfo());
                    }
                    if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                        f19 -= lazyGridState.scrollToBeConsumed;
                        lazyGridState.scrollToBeConsumed = 0.0f;
                    }
                    f4 = f19;
                }
                return Float.valueOf(-f4);
            case 13:
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(i4, (LazyLayoutItemContentFactory.CachedItemContent) this.this$0);
            case 14:
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(i5, (LazyLayoutPinnableItem) this.this$0);
            case OffsetKt.Horizontal /* 15 */:
                ((SemanticsConfiguration) obj).set(SelectionHandlesKt.SelectionHandleInfoKey, new SelectionHandleInfo(Handle.Cursor, ((OffsetProvider) this.this$0).mo134provideF1C5BW0(), 2, true));
                return Unit.INSTANCE;
            case 16:
                float[] fArr = ((Matrix) obj).values;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.this$0;
                if (layoutCoordinates.isAttached()) {
                    LayoutIdKt.findRootCoordinates(layoutCoordinates).mo425transformFromEL8BTi8(layoutCoordinates, fArr);
                }
                return Unit.INSTANCE;
            case 17:
                float floatValue2 = ((Number) obj).floatValue();
                TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) this.this$0;
                float floatValue3 = textFieldScrollerPosition.offset$delegate.getFloatValue() + floatValue2;
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = textFieldScrollerPosition.maximum$delegate;
                float floatValue4 = parcelableSnapshotMutableFloatState.getFloatValue();
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = textFieldScrollerPosition.offset$delegate;
                if (floatValue3 > floatValue4) {
                    floatValue2 = parcelableSnapshotMutableFloatState.getFloatValue() - parcelableSnapshotMutableFloatState2.getFloatValue();
                } else if (floatValue3 < 0.0f) {
                    floatValue2 = -parcelableSnapshotMutableFloatState2.getFloatValue();
                }
                parcelableSnapshotMutableFloatState2.setFloatValue(parcelableSnapshotMutableFloatState2.getFloatValue() + floatValue2);
                return Float.valueOf(floatValue2);
            case 18:
                ((RecordingInputConnection) this.this$0).addEditCommandWithBatch((EditCommand) obj);
                return Unit.INSTANCE;
            case 19:
                long j10 = ((Offset) obj).packedValue;
                ((SelectionManager.AnonymousClass5) this.this$0).invoke();
                return Unit.INSTANCE;
            case 20:
                ((TopAppBarState) this.this$0).setHeightOffset(((Number) ((AnimationScope) obj).value$delegate.getValue()).floatValue());
                return Unit.INSTANCE;
            case 21:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                float floatValue5 = ((Number) ((Animatable) this.this$0).getValue()).floatValue();
                float access$calculatePredictiveBackScaleX = ModalBottomSheetKt.access$calculatePredictiveBackScaleX(reusableGraphicsLayerScope, floatValue5);
                float access$calculatePredictiveBackScaleY = ModalBottomSheetKt.access$calculatePredictiveBackScaleY(reusableGraphicsLayerScope, floatValue5);
                reusableGraphicsLayerScope.setScaleY(access$calculatePredictiveBackScaleY != 0.0f ? access$calculatePredictiveBackScaleX / access$calculatePredictiveBackScaleY : 1.0f);
                reusableGraphicsLayerScope.m352setTransformOrigin__ExYCQ(ModalBottomSheetKt.PredictiveBackChildTransformOrigin);
                return Unit.INSTANCE;
            case 22:
                ((ParcelableSnapshotMutableIntState) this.this$0).setIntValue((int) (((IntSize) obj).packedValue >> 32));
                return Unit.INSTANCE;
            case 23:
                ((ReusableGraphicsLayerScope) obj).setAlpha(((Number) ((State) this.this$0).getValue()).floatValue());
                return Unit.INSTANCE;
            case 24:
                DefaultChoreographerFrameClock.choreographer.removeFrameCallback((AndroidUiFrameClock$withFrameNanos$2$callback$1) this.this$0);
                return Unit.INSTANCE;
            case 25:
                ((CompositionImpl) this.this$0).recordReadOf(obj);
                return Unit.INSTANCE;
            case 26:
                if (obj instanceof StateObjectImpl) {
                    ((StateObjectImpl) obj).m242recordReadInh_f27i8$runtime_release(4);
                }
                ((MutableScatterSet) this.this$0).add(obj);
                return Unit.INSTANCE;
            case 27:
                SaveableStateRegistry saveableStateRegistry = ((SaveableStateHolderImpl) this.this$0).parentSaveableStateRegistry;
                return Boolean.valueOf(saveableStateRegistry != null ? saveableStateRegistry.canBeSaved(obj) : true);
            case 28:
                SnapshotStateObserver snapshotStateObserver = (SnapshotStateObserver) this.this$0;
                snapshotStateObserver.getClass();
                synchronized (snapshotStateObserver.observedScopeMaps) {
                    SnapshotStateObserver.ObservedScopeMap observedScopeMap = snapshotStateObserver.currentMap;
                    Intrinsics.checkNotNull(observedScopeMap);
                    Object obj2 = observedScopeMap.currentScope;
                    Intrinsics.checkNotNull(obj2);
                    int i10 = observedScopeMap.currentToken;
                    MutableObjectIntMap mutableObjectIntMap = observedScopeMap.currentScopeReads;
                    if (mutableObjectIntMap == null) {
                        mutableObjectIntMap = new MutableObjectIntMap();
                        observedScopeMap.currentScopeReads = mutableObjectIntMap;
                        observedScopeMap.scopeToValues.set(obj2, mutableObjectIntMap);
                    }
                    observedScopeMap.recordRead(obj, i10, obj2, mutableObjectIntMap);
                }
                return Unit.INSTANCE;
            default:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = (ReusableGraphicsLayerScope) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.this$0;
                reusableGraphicsLayerScope2.setShadowElevation(reusableGraphicsLayerScope2.getDensity() * shadowGraphicsLayerElement.elevation);
                reusableGraphicsLayerScope2.setShape(shadowGraphicsLayerElement.shape);
                reusableGraphicsLayerScope2.setClip(shadowGraphicsLayerElement.clip);
                reusableGraphicsLayerScope2.m349setAmbientShadowColor8_81llA(shadowGraphicsLayerElement.ambientColor);
                reusableGraphicsLayerScope2.m351setSpotShadowColor8_81llA(shadowGraphicsLayerElement.spotColor);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$effectJob$1$1(Function2 function2) {
        super(1);
        this.$r8$classId = 4;
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        this.this$0 = function2;
    }
}
