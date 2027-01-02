package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.text.MultiParagraph$getPathForRange$2;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class StylusHandwritingNodeWithNegativePadding extends DelegatingNode implements LayoutModifierNode, PointerInputModifierNode, FocusEventModifierNode {
    public boolean focused;
    public Function0 onHandwritingSlopExceeded;
    public final SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNode;

    public StylusHandwritingNodeWithNegativePadding(Function0 function0) {
        this.onHandwritingSlopExceeded = function0;
        StylusHandwritingNode$suspendingPointerInputModifierNode$1 stylusHandwritingNode$suspendingPointerInputModifierNode$1 = new StylusHandwritingNode$suspendingPointerInputModifierNode$1(this, null);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = new SuspendingPointerInputModifierNodeImpl(null, null, null, stylusHandwritingNode$suspendingPointerInputModifierNode$1);
        delegate(suspendingPointerInputModifierNodeImpl);
        this.suspendingPointerInputModifierNode = suspendingPointerInputModifierNodeImpl;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int mo53roundToPx0680j_4 = measureScope.mo53roundToPx0680j_4(StylusHandwritingKt.HandwritingBoundsVerticalOffset);
        int mo53roundToPx0680j_42 = measureScope.mo53roundToPx0680j_4(StylusHandwritingKt.HandwritingBoundsHorizontalOffset);
        int i = mo53roundToPx0680j_42 * 2;
        int i2 = mo53roundToPx0680j_4 * 2;
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.m722offsetNN6EwU(i, i2, j));
        int i3 = mo415measureBRTryo0.height - i2;
        return measureScope.layout$1(mo415measureBRTryo0.width - i, i3, EmptyMap.INSTANCE, new MultiParagraph$getPathForRange$2(mo415measureBRTryo0, mo53roundToPx0680j_42, mo53roundToPx0680j_4, 2));
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        this.suspendingPointerInputModifierNode.onCancelPointerInput();
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void onFocusEvent(FocusStateImpl focusStateImpl) {
        this.focused = focusStateImpl.isFocused();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public final void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.suspendingPointerInputModifierNode.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
    }
}
