package androidx.compose.ui.node;

import androidx.compose.ui.layout.Measurable;
import kotlin.collections.AbstractMap$toString$1;

/* loaded from: classes.dex */
public interface AlignmentLinesOwner extends Measurable {
    void forEachChildAlignmentLinesOwner(AbstractMap$toString$1 abstractMap$toString$1);

    LookaheadAlignmentLines getAlignmentLines();

    InnerNodeCoordinator getInnerCoordinator();

    AlignmentLinesOwner getParentAlignmentLinesOwner();

    boolean isPlaced();

    void layoutChildren();

    void requestLayout();

    void requestMeasure();
}
