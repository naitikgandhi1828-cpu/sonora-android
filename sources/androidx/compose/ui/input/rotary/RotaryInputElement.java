package androidx.compose.ui.input.rotary;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.AndroidComposeView$focusSearch$1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
final class RotaryInputElement extends ModifierNodeElement {
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        RotaryInputNode rotaryInputNode = new RotaryInputNode();
        rotaryInputNode.onEvent = AndroidComposeView$focusSearch$1.INSTANCE$2;
        return rotaryInputNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        ((RotaryInputElement) obj).getClass();
        Object obj2 = AndroidComposeView$focusSearch$1.INSTANCE$2;
        return obj2.equals(obj2) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return AndroidComposeView$focusSearch$1.INSTANCE$2.hashCode() * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + AndroidComposeView$focusSearch$1.INSTANCE$2 + ", onPreRotaryScrollEvent=null)";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((RotaryInputNode) node).onEvent = AndroidComposeView$focusSearch$1.INSTANCE$2;
    }
}
