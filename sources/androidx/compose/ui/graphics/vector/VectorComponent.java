package androidx.compose.ui.graphics.vector;

import android.graphics.Bitmap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class VectorComponent extends VNode {
    public final DrawCache cacheDrawScope;
    public final AnonymousClass1 drawVectorBlock;
    public final ParcelableSnapshotMutableState intrinsicColorFilter$delegate;
    public Lambda invalidateCallback;
    public boolean isDirty;
    public String name;
    public long previousDrawSize;
    public final GroupComponent root;
    public float rootScaleX;
    public float rootScaleY;
    public BlendModeColorFilter tintFilter;
    public final ParcelableSnapshotMutableState viewportSize$delegate;

    /* renamed from: androidx.compose.ui.graphics.vector.VectorComponent$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ VectorComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(VectorComponent vectorComponent, int i) {
            super(1);
            this.$r8$classId = i;
            this.this$0 = vectorComponent;
        }

        /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    VectorComponent vectorComponent = this.this$0;
                    vectorComponent.isDirty = true;
                    vectorComponent.invalidateCallback.invoke();
                    return Unit.INSTANCE;
                default:
                    DrawScope drawScope = (DrawScope) obj;
                    VectorComponent vectorComponent2 = this.this$0;
                    GroupComponent groupComponent = vectorComponent2.root;
                    float f = vectorComponent2.rootScaleX;
                    float f2 = vectorComponent2.rootScaleY;
                    ImageLoader$Builder drawContext = drawScope.getDrawContext();
                    long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                    drawContext.getCanvas().save();
                    try {
                        ((DrawResult) drawContext.applicationContext).m250scale0AR0LA0(f, f2, 0L);
                        groupComponent.draw(drawScope);
                        Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                        throw th;
                    }
            }
        }
    }

    public VectorComponent(GroupComponent groupComponent) {
        this.root = groupComponent;
        groupComponent.invalidateListener = new AnonymousClass1(this, 0);
        this.name = "";
        this.isDirty = true;
        this.cacheDrawScope = new DrawCache();
        this.invalidateCallback = PathComponent$pathMeasure$2.INSTANCE$1;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.intrinsicColorFilter$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.viewportSize$delegate = AnchoredGroupPath.mutableStateOf(new Size(0L), neverEqualPolicy);
        this.previousDrawSize = 9205357640488583168L;
        this.rootScaleX = 1.0f;
        this.rootScaleY = 1.0f;
        this.drawVectorBlock = new AnonymousClass1(this, 1);
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void draw(DrawScope drawScope) {
        draw(drawScope, 1.0f, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.name);
        sb.append("\n\tviewportWidth: ");
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.viewportSize$delegate;
        sb.append(Size.m294getWidthimpl(((Size) parcelableSnapshotMutableState.getValue()).packedValue));
        sb.append("\n\tviewportHeight: ");
        sb.append(Size.m292getHeightimpl(((Size) parcelableSnapshotMutableState.getValue()).packedValue));
        sb.append("\n");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(DrawScope drawScope, float f, BlendModeColorFilter blendModeColorFilter) {
        BlendModeColorFilter blendModeColorFilter2;
        AndroidCanvas Canvas;
        BlendModeColorFilter blendModeColorFilter3;
        AndroidImageBitmap androidImageBitmap;
        GroupComponent groupComponent = this.root;
        boolean z = groupComponent.isTintable;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.intrinsicColorFilter$delegate;
        int i = (z && groupComponent.tintColor != 16 && VectorKt.tintableWithAlphaMask((BlendModeColorFilter) parcelableSnapshotMutableState.getValue()) && VectorKt.tintableWithAlphaMask(blendModeColorFilter)) ? 1 : 0;
        boolean z2 = this.isDirty;
        DrawCache drawCache = this.cacheDrawScope;
        if (!z2 && Size.m291equalsimpl0(this.previousDrawSize, drawScope.mo391getSizeNHjbRc())) {
            AndroidImageBitmap androidImageBitmap2 = drawCache.mCachedImage;
            if (ImageBitmapConfig.m339equalsimpl0(i, androidImageBitmap2 != null ? androidImageBitmap2.m304getConfig_sVssgQ() : 0)) {
                if (blendModeColorFilter != null) {
                    blendModeColorFilter3 = blendModeColorFilter;
                } else {
                    blendModeColorFilter3 = ((BlendModeColorFilter) parcelableSnapshotMutableState.getValue()) != null ? (BlendModeColorFilter) parcelableSnapshotMutableState.getValue() : this.tintFilter;
                }
                androidImageBitmap = drawCache.mCachedImage;
                if (androidImageBitmap != null) {
                    drawScope.mo369drawImageAZ2fEMs(androidImageBitmap, (r32 & 2) != 0 ? 0L : 0L, r1, (r32 & 8) != 0 ? 0L : 0L, (r32 & 16) != 0 ? drawCache.size : 0L, (r32 & 32) != 0 ? 1.0f : f, Fill.INSTANCE, (r32 & 128) != 0 ? null : blendModeColorFilter3, 3, (r32 & 512) != 0 ? 1 : 0);
                    return;
                } else {
                    TsUtil.throwIllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination");
                    throw null;
                }
            }
        }
        if (ImageBitmapConfig.m339equalsimpl0(i, 1)) {
            long j = groupComponent.tintColor;
            blendModeColorFilter2 = new BlendModeColorFilter(j, 5, BlendModeColorFilterHelper.INSTANCE.m308BlendModeColorFilterxETnrds(j, 5));
        } else {
            blendModeColorFilter2 = null;
        }
        this.tintFilter = blendModeColorFilter2;
        float m294getWidthimpl = Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc());
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.viewportSize$delegate;
        this.rootScaleX = m294getWidthimpl / Size.m294getWidthimpl(((Size) parcelableSnapshotMutableState2.getValue()).packedValue);
        this.rootScaleY = Size.m292getHeightimpl(drawScope.mo391getSizeNHjbRc()) / Size.m292getHeightimpl(((Size) parcelableSnapshotMutableState2.getValue()).packedValue);
        long IntSize = IntSizeKt.IntSize((int) Math.ceil(Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc())), (int) Math.ceil(Size.m292getHeightimpl(drawScope.mo391getSizeNHjbRc())));
        LayoutDirection layoutDirection = drawScope.getLayoutDirection();
        AndroidImageBitmap androidImageBitmap3 = drawCache.mCachedImage;
        AndroidCanvas androidCanvas = drawCache.cachedCanvas;
        if (androidImageBitmap3 != null && androidCanvas != null) {
            int i2 = (int) (IntSize >> 32);
            Bitmap bitmap = androidImageBitmap3.bitmap;
            if (i2 <= bitmap.getWidth() && ((int) (IntSize & 4294967295L)) <= bitmap.getHeight() && ImageBitmapConfig.m339equalsimpl0(drawCache.config, i)) {
                Canvas = androidCanvas;
                drawCache.size = IntSize;
                long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(IntSize);
                CanvasDrawScope canvasDrawScope = drawCache.cacheScope;
                CanvasDrawScope.DrawParams drawParams = canvasDrawScope.drawParams;
                Density density = drawParams.density;
                LayoutDirection layoutDirection2 = drawParams.layoutDirection;
                Canvas canvas = drawParams.canvas;
                long j2 = drawParams.size;
                drawParams.density = drawScope;
                drawParams.layoutDirection = layoutDirection;
                drawParams.canvas = Canvas;
                drawParams.size = m587toSizeozmzZPI;
                Canvas.save();
                DrawScope.m386drawRectnJ9OG0$default(canvasDrawScope, Color.Black, 0L, 0L, 0.0f, 62);
                this.drawVectorBlock.invoke(canvasDrawScope);
                Canvas.restore();
                CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.drawParams;
                drawParams2.density = density;
                drawParams2.layoutDirection = layoutDirection2;
                drawParams2.canvas = canvas;
                drawParams2.size = j2;
                androidImageBitmap3.bitmap.prepareToDraw();
                this.isDirty = false;
                this.previousDrawSize = drawScope.mo391getSizeNHjbRc();
                if (blendModeColorFilter != null) {
                }
                androidImageBitmap = drawCache.mCachedImage;
                if (androidImageBitmap != null) {
                }
            }
        }
        androidImageBitmap3 = ColorKt.m321ImageBitmapx__hDU$default((int) (IntSize >> 32), (int) (IntSize & 4294967295L), i);
        Canvas = ColorKt.Canvas(androidImageBitmap3);
        drawCache.mCachedImage = androidImageBitmap3;
        drawCache.cachedCanvas = Canvas;
        drawCache.config = i;
        drawCache.size = IntSize;
        long m587toSizeozmzZPI2 = IntSizeKt.m587toSizeozmzZPI(IntSize);
        CanvasDrawScope canvasDrawScope2 = drawCache.cacheScope;
        CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope2.drawParams;
        Density density2 = drawParams3.density;
        LayoutDirection layoutDirection22 = drawParams3.layoutDirection;
        Canvas canvas2 = drawParams3.canvas;
        long j22 = drawParams3.size;
        drawParams3.density = drawScope;
        drawParams3.layoutDirection = layoutDirection;
        drawParams3.canvas = Canvas;
        drawParams3.size = m587toSizeozmzZPI2;
        Canvas.save();
        DrawScope.m386drawRectnJ9OG0$default(canvasDrawScope2, Color.Black, 0L, 0L, 0.0f, 62);
        this.drawVectorBlock.invoke(canvasDrawScope2);
        Canvas.restore();
        CanvasDrawScope.DrawParams drawParams22 = canvasDrawScope2.drawParams;
        drawParams22.density = density2;
        drawParams22.layoutDirection = layoutDirection22;
        drawParams22.canvas = canvas2;
        drawParams22.size = j22;
        androidImageBitmap3.bitmap.prepareToDraw();
        this.isDirty = false;
        this.previousDrawSize = drawScope.mo391getSizeNHjbRc();
        if (blendModeColorFilter != null) {
        }
        androidImageBitmap = drawCache.mCachedImage;
        if (androidImageBitmap != null) {
        }
    }
}
