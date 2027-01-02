package androidx.compose.ui.platform;

import androidx.collection.IntSetKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import java.util.List;

/* loaded from: classes.dex */
public final class SemanticsNodeCopy {
    public final MutableIntSet children;
    public final SemanticsConfiguration unmergedConfig;

    public SemanticsNodeCopy(SemanticsNode semanticsNode, MutableIntObjectMap mutableIntObjectMap) {
        this.unmergedConfig = semanticsNode.unmergedConfig;
        int[] iArr = IntSetKt.EmptyIntArray;
        this.children = new MutableIntSet();
        List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
        int size = children$ui_release$default.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) children$ui_release$default.get(i);
            if (mutableIntObjectMap.contains(semanticsNode2.id)) {
                this.children.add(semanticsNode2.id);
            }
        }
    }
}
