package androidx.compose.ui.semantics;

import androidx.compose.ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SemanticsNode$parent$1 extends Lambda implements Function1 {
    public static final SemanticsNode$parent$1 INSTANCE = new SemanticsNode$parent$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsConfiguration collapsedSemantics$ui_release = ((LayoutNode) obj).getCollapsedSemantics$ui_release();
        boolean z = false;
        if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isMergingSemanticsOfDescendants) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
