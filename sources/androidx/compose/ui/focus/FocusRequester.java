package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.Snake;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class FocusRequester {
    public final MutableVector focusRequesterNodes = new MutableVector(new FocusRequesterModifierNode[16]);
    public static final FocusRequester Default = new FocusRequester();
    public static final FocusRequester Cancel = new FocusRequester();

    /* JADX WARN: Code restructure failed: missing block: B:82:0x003b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean findFocusTargetNode$ui_release(Function1 function1) {
        if (this == Default) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == Cancel) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        MutableVector mutableVector = this.focusRequesterNodes;
        if (!mutableVector.isNotEmpty()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i = mutableVector.size;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = mutableVector.content;
        int i2 = 0;
        boolean z = false;
        do {
            Modifier.Node node = ((Modifier.Node) ((FocusRequesterModifierNode) objArr[i2])).node;
            if (!node.isAttached) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
            Modifier.Node node2 = node.child;
            if (node2 == null) {
                Snake.access$addLayoutNodeChildren(mutableVector2, node);
            } else {
                mutableVector2.add(node2);
            }
            while (true) {
                if (!mutableVector2.isNotEmpty()) {
                    break;
                }
                Modifier.Node node3 = (Modifier.Node) mutableVector2.removeAt(mutableVector2.size - 1);
                if ((node3.aggregateChildKindSet & 1024) == 0) {
                    Snake.access$addLayoutNodeChildren(mutableVector2, node3);
                } else {
                    while (true) {
                        if (node3 == null) {
                            break;
                        }
                        if ((node3.kindSet & 1024) != 0) {
                            MutableVector mutableVector3 = null;
                            while (node3 != null) {
                                if (node3 instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode = (FocusTargetNode) node3;
                                    if (focusTargetNode.fetchFocusProperties$ui_release().canFocus ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : FocusTraversalKt.m262findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, 7, function1)) {
                                        z = true;
                                        break;
                                    }
                                } else if (((node3.kindSet & 1024) != 0) && (node3 instanceof DelegatingNode)) {
                                    int i3 = 0;
                                    for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                        if ((node4.kindSet & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                node3 = node4;
                                            } else {
                                                if (mutableVector3 == null) {
                                                    mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node3 != null) {
                                                    mutableVector3.add(node3);
                                                    node3 = null;
                                                }
                                                mutableVector3.add(node4);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                node3 = Snake.access$pop(mutableVector3);
                            }
                        } else {
                            node3 = node3.child;
                        }
                    }
                }
            }
            i2++;
        } while (i2 < i);
        return z;
    }

    public final void focus$ui_release() {
        findFocusTargetNode$ui_release(FocusRequester$focus$1.INSTANCE);
    }
}
