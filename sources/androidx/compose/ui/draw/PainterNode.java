package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class PainterNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {
    public Alignment alignment;
    public float alpha;
    public BlendModeColorFilter colorFilter;
    public ContentScale contentScale;
    public Painter painter;
    public boolean sizeToIntrinsics;

    /* renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    public static boolean m251hasSpecifiedAndFiniteHeightuvyYCjk(long j) {
        if (!Size.m291equalsimpl0(j, 9205357640488583168L)) {
            float m292getHeightimpl = Size.m292getHeightimpl(j);
            if (!Float.isInfinite(m292getHeightimpl) && !Float.isNaN(m292getHeightimpl)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    public static boolean m252hasSpecifiedAndFiniteWidthuvyYCjk(long j) {
        if (!Size.m291equalsimpl0(j, 9205357640488583168L)) {
            float m294getWidthimpl = Size.m294getWidthimpl(j);
            if (!Float.isInfinite(m294getWidthimpl) && !Float.isNaN(m294getWidthimpl)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        long mo394getIntrinsicSizeNHjbRc = this.painter.mo394getIntrinsicSizeNHjbRc();
        boolean m252hasSpecifiedAndFiniteWidthuvyYCjk = m252hasSpecifiedAndFiniteWidthuvyYCjk(mo394getIntrinsicSizeNHjbRc);
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        long Size = FragmentManager$FragmentIntentSenderContract.Size(m252hasSpecifiedAndFiniteWidthuvyYCjk ? Size.m294getWidthimpl(mo394getIntrinsicSizeNHjbRc) : Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()), m251hasSpecifiedAndFiniteHeightuvyYCjk(mo394getIntrinsicSizeNHjbRc) ? Size.m292getHeightimpl(mo394getIntrinsicSizeNHjbRc) : Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()));
        long m429timesUQTWf7w = (Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()) == 0.0f || Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()) == 0.0f) ? 0L : LayoutIdKt.m429timesUQTWf7w(Size, this.contentScale.mo414computeScaleFactorH7hwNQA(Size, canvasDrawScope.mo391getSizeNHjbRc()));
        long mo243alignKFBX0sM = this.alignment.mo243alignKFBX0sM(IntSizeKt.IntSize(Math.round(Size.m294getWidthimpl(m429timesUQTWf7w)), Math.round(Size.m292getHeightimpl(m429timesUQTWf7w))), IntSizeKt.IntSize(Math.round(Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc())), Math.round(Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()))), layoutNodeDrawScope.getLayoutDirection());
        float f = (int) (mo243alignKFBX0sM >> 32);
        float f2 = (int) (mo243alignKFBX0sM & 4294967295L);
        ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(f, f2);
        try {
            this.painter.m395drawx_KDEd0(layoutNodeDrawScope, m429timesUQTWf7w, this.alpha, this.colorFilter);
            ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(-f, -f2);
            layoutNodeDrawScope.drawContent();
        } catch (Throwable th) {
            ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(-f, -f2);
            throw th;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getUseIntrinsicSize() {
        return this.sizeToIntrinsics && this.painter.mo394getIntrinsicSizeNHjbRc() != 9205357640488583168L;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.maxIntrinsicHeight(i);
        }
        long m253modifyConstraintsZezNO4M = m253modifyConstraintsZezNO4M(MathKt.Constraints$default(i, 0, 13));
        return Math.max(Constraints.m566getMinHeightimpl(m253modifyConstraintsZezNO4M), measurable.maxIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.maxIntrinsicWidth(i);
        }
        long m253modifyConstraintsZezNO4M = m253modifyConstraintsZezNO4M(MathKt.Constraints$default(0, i, 7));
        return Math.max(Constraints.m567getMinWidthimpl(m253modifyConstraintsZezNO4M), measurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(m253modifyConstraintsZezNO4M(j));
        return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 0));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.minIntrinsicHeight(i);
        }
        long m253modifyConstraintsZezNO4M = m253modifyConstraintsZezNO4M(MathKt.Constraints$default(i, 0, 13));
        return Math.max(Constraints.m566getMinHeightimpl(m253modifyConstraintsZezNO4M), measurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.minIntrinsicWidth(i);
        }
        long m253modifyConstraintsZezNO4M = m253modifyConstraintsZezNO4M(MathKt.Constraints$default(0, i, 7));
        return Math.max(Constraints.m567getMinWidthimpl(m253modifyConstraintsZezNO4M), measurable.minIntrinsicWidth(i));
    }

    /* renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    public final long m253modifyConstraintsZezNO4M(long j) {
        boolean z = false;
        boolean z2 = Constraints.m561getHasBoundedWidthimpl(j) && Constraints.m560getHasBoundedHeightimpl(j);
        if (Constraints.m563getHasFixedWidthimpl(j) && Constraints.m562getHasFixedHeightimpl(j)) {
            z = true;
        }
        if ((!getUseIntrinsicSize() && z2) || z) {
            return Constraints.m558copyZbe2FdA$default(j, Constraints.m565getMaxWidthimpl(j), 0, Constraints.m564getMaxHeightimpl(j), 0, 10);
        }
        long mo394getIntrinsicSizeNHjbRc = this.painter.mo394getIntrinsicSizeNHjbRc();
        long Size = FragmentManager$FragmentIntentSenderContract.Size(MathKt.m718constrainWidthK40F9xA(j, m252hasSpecifiedAndFiniteWidthuvyYCjk(mo394getIntrinsicSizeNHjbRc) ? Math.round(Size.m294getWidthimpl(mo394getIntrinsicSizeNHjbRc)) : Constraints.m567getMinWidthimpl(j)), MathKt.m717constrainHeightK40F9xA(j, m251hasSpecifiedAndFiniteHeightuvyYCjk(mo394getIntrinsicSizeNHjbRc) ? Math.round(Size.m292getHeightimpl(mo394getIntrinsicSizeNHjbRc)) : Constraints.m566getMinHeightimpl(j)));
        if (getUseIntrinsicSize()) {
            long Size2 = FragmentManager$FragmentIntentSenderContract.Size(!m252hasSpecifiedAndFiniteWidthuvyYCjk(this.painter.mo394getIntrinsicSizeNHjbRc()) ? Size.m294getWidthimpl(Size) : Size.m294getWidthimpl(this.painter.mo394getIntrinsicSizeNHjbRc()), !m251hasSpecifiedAndFiniteHeightuvyYCjk(this.painter.mo394getIntrinsicSizeNHjbRc()) ? Size.m292getHeightimpl(Size) : Size.m292getHeightimpl(this.painter.mo394getIntrinsicSizeNHjbRc()));
            Size = (Size.m294getWidthimpl(Size) == 0.0f || Size.m292getHeightimpl(Size) == 0.0f) ? 0L : LayoutIdKt.m429timesUQTWf7w(Size2, this.contentScale.mo414computeScaleFactorH7hwNQA(Size2, Size));
        }
        return Constraints.m558copyZbe2FdA$default(j, MathKt.m718constrainWidthK40F9xA(j, Math.round(Size.m294getWidthimpl(Size))), 0, MathKt.m717constrainHeightK40F9xA(j, Math.round(Size.m292getHeightimpl(Size))), 0, 10);
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
