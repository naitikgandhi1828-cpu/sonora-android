package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.collections.EmptyMap;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    public float aspectRatio;
    public boolean matchHeightConstraintsFirst;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.aspectRatio) : measurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.aspectRatio) : measurable.maxIntrinsicWidth(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (androidx.compose.ui.unit.IntSize.m582equalsimpl0(r5, 0) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bf, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        if (androidx.compose.ui.unit.IntSize.m582equalsimpl0(r5, 0) == false) goto L53;
     */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long m72tryMaxHeightJN0ABg;
        if (this.matchHeightConstraintsFirst) {
            m72tryMaxHeightJN0ABg = m72tryMaxHeightJN0ABg(j, true);
            if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                m72tryMaxHeightJN0ABg = m73tryMaxWidthJN0ABg(j, true);
                if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                    m72tryMaxHeightJN0ABg = m74tryMinHeightJN0ABg(j, true);
                    if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                        m72tryMaxHeightJN0ABg = m75tryMinWidthJN0ABg(j, true);
                        if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                            m72tryMaxHeightJN0ABg = m72tryMaxHeightJN0ABg(j, false);
                            if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                                m72tryMaxHeightJN0ABg = m73tryMaxWidthJN0ABg(j, false);
                                if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                                    m72tryMaxHeightJN0ABg = m74tryMinHeightJN0ABg(j, false);
                                    if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                                        m72tryMaxHeightJN0ABg = m75tryMinWidthJN0ABg(j, false);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            m72tryMaxHeightJN0ABg = m73tryMaxWidthJN0ABg(j, true);
            if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                m72tryMaxHeightJN0ABg = m72tryMaxHeightJN0ABg(j, true);
                if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                    m72tryMaxHeightJN0ABg = m75tryMinWidthJN0ABg(j, true);
                    if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                        m72tryMaxHeightJN0ABg = m74tryMinHeightJN0ABg(j, true);
                        if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                            m72tryMaxHeightJN0ABg = m73tryMaxWidthJN0ABg(j, false);
                            if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                                m72tryMaxHeightJN0ABg = m72tryMaxHeightJN0ABg(j, false);
                                if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                                    m72tryMaxHeightJN0ABg = m75tryMinWidthJN0ABg(j, false);
                                    if (IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
                                        m72tryMaxHeightJN0ABg = m74tryMinHeightJN0ABg(j, false);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!IntSize.m582equalsimpl0(m72tryMaxHeightJN0ABg, 0L)) {
            int i = (int) (m72tryMaxHeightJN0ABg >> 32);
            int i2 = (int) (4294967295L & m72tryMaxHeightJN0ABg);
            if (i < 0 || i2 < 0) {
                TextRangeKt.throwIllegalArgumentException("width(" + i + ") and height(" + i2 + ") must be >= 0");
                throw null;
            }
            j = MathKt.createConstraints(i, i, i2, i2);
        }
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(j);
        return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 4));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.aspectRatio) : measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.aspectRatio) : measurable.minIntrinsicWidth(i);
    }

    /* renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    public final long m72tryMaxHeightJN0ABg(long j, boolean z) {
        int round;
        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
        if (m564getMaxHeightimpl == Integer.MAX_VALUE || (round = Math.round(m564getMaxHeightimpl * this.aspectRatio)) <= 0) {
            return 0L;
        }
        long IntSize = IntSizeKt.IntSize(round, m564getMaxHeightimpl);
        if (!z || MathKt.m721isSatisfiedBy4WqzIAM(j, IntSize)) {
            return IntSize;
        }
        return 0L;
    }

    /* renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    public final long m73tryMaxWidthJN0ABg(long j, boolean z) {
        int round;
        int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
        if (m565getMaxWidthimpl == Integer.MAX_VALUE || (round = Math.round(m565getMaxWidthimpl / this.aspectRatio)) <= 0) {
            return 0L;
        }
        long IntSize = IntSizeKt.IntSize(m565getMaxWidthimpl, round);
        if (!z || MathKt.m721isSatisfiedBy4WqzIAM(j, IntSize)) {
            return IntSize;
        }
        return 0L;
    }

    /* renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    public final long m74tryMinHeightJN0ABg(long j, boolean z) {
        int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
        int round = Math.round(m566getMinHeightimpl * this.aspectRatio);
        if (round <= 0) {
            return 0L;
        }
        long IntSize = IntSizeKt.IntSize(round, m566getMinHeightimpl);
        if (!z || MathKt.m721isSatisfiedBy4WqzIAM(j, IntSize)) {
            return IntSize;
        }
        return 0L;
    }

    /* renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    public final long m75tryMinWidthJN0ABg(long j, boolean z) {
        int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
        int round = Math.round(m567getMinWidthimpl / this.aspectRatio);
        if (round <= 0) {
            return 0L;
        }
        long IntSize = IntSizeKt.IntSize(m567getMinWidthimpl, round);
        if (!z || MathKt.m721isSatisfiedBy4WqzIAM(j, IntSize)) {
            return IntSize;
        }
        return 0L;
    }
}
