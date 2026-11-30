package androidx.compose.foundation;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
final class ScrollSemanticsElement extends ModifierNodeElement {
    public final DefaultFlingBehavior flingBehavior;
    public final boolean isScrollable;
    public final boolean isVertical;
    public final boolean reverseScrolling;
    public final ScrollState state;

    public ScrollSemanticsElement(ScrollState scrollState, boolean z, DefaultFlingBehavior defaultFlingBehavior, boolean z2, boolean z3) {
        this.state = scrollState;
        this.reverseScrolling = z;
        this.flingBehavior = defaultFlingBehavior;
        this.isScrollable = z2;
        this.isVertical = z3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ScrollSemanticsModifierNode scrollSemanticsModifierNode = new ScrollSemanticsModifierNode();
        scrollSemanticsModifierNode.state = this.state;
        scrollSemanticsModifierNode.reverseScrolling = this.reverseScrolling;
        scrollSemanticsModifierNode.isVertical = this.isVertical;
        return scrollSemanticsModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return Intrinsics.areEqual(this.state, scrollSemanticsElement.state) && this.reverseScrolling == scrollSemanticsElement.reverseScrolling && Intrinsics.areEqual(this.flingBehavior, scrollSemanticsElement.flingBehavior) && this.isScrollable == scrollSemanticsElement.isScrollable && this.isVertical == scrollSemanticsElement.isVertical;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(this.state.hashCode() * 31, 31, this.reverseScrolling);
        DefaultFlingBehavior defaultFlingBehavior = this.flingBehavior;
        return Boolean.hashCode(this.isVertical) + Scale$$ExternalSyntheticOutline0.m((m + (defaultFlingBehavior == null ? 0 : defaultFlingBehavior.hashCode())) * 31, 31, this.isScrollable);
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.state + ", reverseScrolling=" + this.reverseScrolling + ", flingBehavior=" + this.flingBehavior + ", isScrollable=" + this.isScrollable + ", isVertical=" + this.isVertical + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ScrollSemanticsModifierNode scrollSemanticsModifierNode = (ScrollSemanticsModifierNode) node;
        scrollSemanticsModifierNode.state = this.state;
        scrollSemanticsModifierNode.reverseScrolling = this.reverseScrolling;
        scrollSemanticsModifierNode.isVertical = this.isVertical;
    }
}
