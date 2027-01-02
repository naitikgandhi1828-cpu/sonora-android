package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1;
import androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsN;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class PointerHoverIconModifierNode extends Modifier.Node implements TraversableNode, PointerInputModifierNode, CompositionLocalConsumerModifierNode {
    public boolean cursorInBoundsOfNode;
    public boolean overrideDescendants;

    public final void displayIcon() {
        AndroidPointerIconType androidPointerIconType = BasicTextKt.textPointerIcon;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Snake.traverseAncestors(this, new PointerHoverIconModifierNode$findOverridingAncestorNode$1(ref$ObjectRef, 0));
        PointerIconService pointerIconService = (PointerIconService) Snake.currentValueOf(this, CompositionLocalsKt.LocalPointerIconService);
        if (pointerIconService != null) {
            AndroidComposeViewVerificationHelperMethodsN.INSTANCE.setPointerIcon(((AndroidComposeView$pointerIconService$1) pointerIconService).this$0, androidPointerIconType);
        }
    }

    public final void displayIconIfDescendantsDoNotHavePriority() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        if (!this.overrideDescendants) {
            Snake.traverseDescendants(this, new SelectionLayoutKt$isCollapsed$1(ref$BooleanRef, 2));
        }
        if (ref$BooleanRef.element) {
            displayIcon();
        }
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final /* bridge */ /* synthetic */ Object getTraverseKey() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        onExit();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        onExit();
    }

    public final void onExit() {
        Unit unit;
        PointerIconService pointerIconService;
        if (this.cursorInBoundsOfNode) {
            this.cursorInBoundsOfNode = false;
            if (this.isAttached) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Snake.traverseAncestors(this, new PointerHoverIconModifierNode$findOverridingAncestorNode$1(ref$ObjectRef, 2));
                PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) ref$ObjectRef.element;
                if (pointerHoverIconModifierNode != null) {
                    pointerHoverIconModifierNode.displayIcon();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null || (pointerIconService = (PointerIconService) Snake.currentValueOf(this, CompositionLocalsKt.LocalPointerIconService)) == null) {
                    return;
                }
                PointerIcon.Companion.getClass();
                AndroidComposeViewVerificationHelperMethodsN.INSTANCE.setPointerIcon(((AndroidComposeView$pointerIconService$1) pointerIconService).this$0, PointerType.pointerIconDefault);
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public final void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.Main) {
            if (PointerType.m407equalsimpl0(pointerEvent.type, 4)) {
                this.cursorInBoundsOfNode = true;
                displayIconIfDescendantsDoNotHavePriority();
            } else if (PointerType.m407equalsimpl0(pointerEvent.type, 5)) {
                onExit();
            }
        }
    }
}
