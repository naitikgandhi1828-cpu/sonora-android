package androidx.compose.ui.focus;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Snake;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FocusableChildrenComparator implements Comparator {
    public static final FocusableChildrenComparator INSTANCE = new FocusableChildrenComparator();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        FocusTargetNode focusTargetNode = (FocusTargetNode) obj;
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) obj2;
        int i = 0;
        if (!FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode) || !FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode2)) {
            if (FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode)) {
                return -1;
            }
            return FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode2) ? 1 : 0;
        }
        LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode);
        LayoutNode requireLayoutNode2 = Snake.requireLayoutNode(focusTargetNode2);
        if (Intrinsics.areEqual(requireLayoutNode, requireLayoutNode2)) {
            return 0;
        }
        Object[] objArr = new LayoutNode[16];
        int i2 = 0;
        while (requireLayoutNode != null) {
            int i3 = i2 + 1;
            if (objArr.length < i3) {
                objArr = Arrays.copyOf(objArr, Math.max(i3, objArr.length * 2));
                Intrinsics.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
            }
            if (i2 != 0) {
                ArraysKt.copyInto(0 + 1, 0, i2, objArr, objArr);
            }
            objArr[0] = requireLayoutNode;
            i2++;
            requireLayoutNode = requireLayoutNode.getParent$ui_release();
        }
        Object[] objArr2 = new LayoutNode[16];
        int i4 = 0;
        while (requireLayoutNode2 != null) {
            int i5 = i4 + 1;
            if (objArr2.length < i5) {
                objArr2 = Arrays.copyOf(objArr2, Math.max(i5, objArr2.length * 2));
                Intrinsics.checkNotNullExpressionValue(objArr2, "copyOf(this, newSize)");
            }
            if (i4 != 0) {
                ArraysKt.copyInto(0 + 1, 0, i4, objArr2, objArr2);
            }
            objArr2[0] = requireLayoutNode2;
            i4++;
            requireLayoutNode2 = requireLayoutNode2.getParent$ui_release();
        }
        int min = Math.min(i2 - 1, i4 - 1);
        if (min >= 0) {
            while (Intrinsics.areEqual(objArr[i], objArr2[i])) {
                if (i != min) {
                    i++;
                }
            }
            return Intrinsics.compare(((LayoutNode) objArr[i]).getPlaceOrder$ui_release(), ((LayoutNode) objArr2[i]).getPlaceOrder$ui_release());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
