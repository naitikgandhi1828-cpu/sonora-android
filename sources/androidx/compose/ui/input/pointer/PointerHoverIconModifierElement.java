package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.Snake;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends ModifierNodeElement {
    public final boolean overrideDescendants;

    public PointerHoverIconModifierElement(boolean z) {
        this.overrideDescendants = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        PointerHoverIconModifierNode pointerHoverIconModifierNode = new PointerHoverIconModifierNode();
        pointerHoverIconModifierNode.overrideDescendants = this.overrideDescendants;
        return pointerHoverIconModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        pointerHoverIconModifierElement.getClass();
        AndroidPointerIconType androidPointerIconType = BasicTextKt.textPointerIcon;
        return androidPointerIconType.equals(androidPointerIconType) && this.overrideDescendants == pointerHoverIconModifierElement.overrideDescendants;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.overrideDescendants) + (1008 * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + BasicTextKt.textPointerIcon + ", overrideDescendants=" + this.overrideDescendants + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) node;
        pointerHoverIconModifierNode.getClass();
        AndroidPointerIconType androidPointerIconType = BasicTextKt.textPointerIcon;
        if (!androidPointerIconType.equals(androidPointerIconType) && pointerHoverIconModifierNode.cursorInBoundsOfNode) {
            pointerHoverIconModifierNode.displayIconIfDescendantsDoNotHavePriority();
        }
        boolean z = pointerHoverIconModifierNode.overrideDescendants;
        boolean z2 = this.overrideDescendants;
        if (z != z2) {
            pointerHoverIconModifierNode.overrideDescendants = z2;
            if (z2) {
                if (pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                    pointerHoverIconModifierNode.displayIcon();
                    return;
                }
                return;
            }
            boolean z3 = pointerHoverIconModifierNode.cursorInBoundsOfNode;
            if (z3 && z3) {
                if (!z2) {
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    Snake.traverseDescendants(pointerHoverIconModifierNode, new PointerHoverIconModifierNode$findOverridingAncestorNode$1(ref$ObjectRef, 3));
                    PointerHoverIconModifierNode pointerHoverIconModifierNode2 = (PointerHoverIconModifierNode) ref$ObjectRef.element;
                    if (pointerHoverIconModifierNode2 != null) {
                        pointerHoverIconModifierNode = pointerHoverIconModifierNode2;
                    }
                }
                pointerHoverIconModifierNode.displayIcon();
            }
        }
    }
}
