package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.network.HttpException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class BackgroundNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode {
    public float alpha;
    public Brush brush;
    public long color;
    public LayoutDirection lastLayoutDirection;
    public Outline lastOutline;
    public Shape lastShape;
    public long lastSize;
    public Shape shape;

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        AndroidPath androidPath;
        AndroidPath androidPath2;
        if (this.shape == ColorKt.RectangleShape) {
            if (!Color.m314equalsimpl0(this.color, Color.Unspecified)) {
                DrawScope.m386drawRectnJ9OG0$default(layoutNodeDrawScope, this.color, 0L, 0L, 0.0f, 126);
            }
            Brush brush = this.brush;
            if (brush != null) {
                DrawScope.m385drawRectAsUm42w$default(layoutNodeDrawScope, brush, 0L, 0L, this.alpha, null, 118);
            }
        } else {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            if (Size.m291equalsimpl0(canvasDrawScope.mo391getSizeNHjbRc(), this.lastSize) && layoutNodeDrawScope.getLayoutDirection() == this.lastLayoutDirection && Intrinsics.areEqual(this.lastShape, this.shape)) {
                Outline outline = this.lastOutline;
                Intrinsics.checkNotNull(outline);
                ref$ObjectRef.element = outline;
            } else {
                Snake.observeReads(this, new NodeCoordinator$drawBlock$1.AnonymousClass1(ref$ObjectRef, this, layoutNodeDrawScope, 1));
            }
            this.lastOutline = (Outline) ref$ObjectRef.element;
            this.lastSize = canvasDrawScope.mo391getSizeNHjbRc();
            this.lastLayoutDirection = layoutNodeDrawScope.getLayoutDirection();
            this.lastShape = this.shape;
            Object obj = ref$ObjectRef.element;
            Intrinsics.checkNotNull(obj);
            Outline outline2 = (Outline) obj;
            boolean m314equalsimpl0 = Color.m314equalsimpl0(this.color, Color.Unspecified);
            Fill fill = Fill.INSTANCE;
            if (!m314equalsimpl0) {
                long j = this.color;
                if (outline2 instanceof Outline.Rectangle) {
                    Rect rect = ((Outline.Rectangle) outline2).rect;
                    layoutNodeDrawScope.mo374drawRectnJ9OG0(j, TsUtil.Offset(rect.left, rect.top), FragmentManager$FragmentIntentSenderContract.Size(rect.getWidth(), rect.getHeight()), 1.0f, fill, null, 3);
                } else {
                    if (outline2 instanceof Outline.Rounded) {
                        Outline.Rounded rounded = (Outline.Rounded) outline2;
                        androidPath2 = rounded.roundRectPath;
                        if (androidPath2 == null) {
                            RoundRect roundRect = rounded.roundRect;
                            float m275getXimpl = CornerRadius.m275getXimpl(roundRect.bottomLeftCornerRadius);
                            layoutNodeDrawScope.mo376drawRoundRectuAw5IA(j, TsUtil.Offset(roundRect.left, roundRect.top), FragmentManager$FragmentIntentSenderContract.Size(roundRect.getWidth(), roundRect.getHeight()), Trace.CornerRadius(m275getXimpl, m275getXimpl), fill, 1.0f, null, 3);
                        }
                    } else {
                        if (!(outline2 instanceof Outline.Generic)) {
                            throw new HttpException();
                        }
                        androidPath2 = ((Outline.Generic) outline2).path;
                    }
                    layoutNodeDrawScope.mo372drawPathLG529CI(androidPath2, j, 1.0f, fill, null, 3);
                }
            }
            Brush brush2 = this.brush;
            if (brush2 != null) {
                float f = this.alpha;
                if (outline2 instanceof Outline.Rectangle) {
                    Rect rect2 = ((Outline.Rectangle) outline2).rect;
                    layoutNodeDrawScope.mo373drawRectAsUm42w(brush2, TsUtil.Offset(rect2.left, rect2.top), FragmentManager$FragmentIntentSenderContract.Size(rect2.getWidth(), rect2.getHeight()), f, fill, null, 3);
                } else {
                    if (outline2 instanceof Outline.Rounded) {
                        Outline.Rounded rounded2 = (Outline.Rounded) outline2;
                        androidPath = rounded2.roundRectPath;
                        if (androidPath == null) {
                            RoundRect roundRect2 = rounded2.roundRect;
                            float m275getXimpl2 = CornerRadius.m275getXimpl(roundRect2.bottomLeftCornerRadius);
                            layoutNodeDrawScope.mo375drawRoundRectZuiqVtQ(brush2, TsUtil.Offset(roundRect2.left, roundRect2.top), FragmentManager$FragmentIntentSenderContract.Size(roundRect2.getWidth(), roundRect2.getHeight()), Trace.CornerRadius(m275getXimpl2, m275getXimpl2), f, fill, null, 3);
                        }
                    } else {
                        if (!(outline2 instanceof Outline.Generic)) {
                            throw new HttpException();
                        }
                        androidPath = ((Outline.Generic) outline2).path;
                    }
                    layoutNodeDrawScope.mo371drawPathGBMwjPU(androidPath, brush2, f, fill, null, 3);
                }
            }
        }
        layoutNodeDrawScope.drawContent();
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        this.lastSize = 9205357640488583168L;
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        Snake.invalidateDraw(this);
    }
}
