package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.unit.DensityKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class DragAndDropNode extends Modifier.Node implements TraversableNode, DelegatableNode {
    public DragAndDropNode lastChildDragAndDropModifierNode;

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return DragAndDropNode$Companion$DragAndDropTraversableKey.INSTANCE;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.lastChildDragAndDropModifierNode = null;
    }

    public final boolean onDrop(ViewModelProvider viewModelProvider) {
        DragAndDropNode dragAndDropNode = this.lastChildDragAndDropModifierNode;
        if (dragAndDropNode == null) {
            return false;
        }
        return dragAndDropNode.onDrop(viewModelProvider);
    }

    public final void onEntered(ViewModelProvider viewModelProvider) {
        DragAndDropNode dragAndDropNode = this.lastChildDragAndDropModifierNode;
        if (dragAndDropNode != null) {
            dragAndDropNode.onEntered(viewModelProvider);
        }
    }

    public final void onExited(ViewModelProvider viewModelProvider) {
        DragAndDropNode dragAndDropNode = this.lastChildDragAndDropModifierNode;
        if (dragAndDropNode != null) {
            dragAndDropNode.onExited(viewModelProvider);
        }
        this.lastChildDragAndDropModifierNode = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMoved(ViewModelProvider viewModelProvider) {
        TraversableNode traversableNode;
        DragAndDropNode dragAndDropNode;
        DragAndDropNode dragAndDropNode2 = this.lastChildDragAndDropModifierNode;
        if (dragAndDropNode2 != null) {
            DragEvent dragEvent = (DragEvent) viewModelProvider.impl;
            if (DensityKt.m571access$containsUv8p0NA(dragAndDropNode2, TsUtil.Offset(dragEvent.getX(), dragEvent.getY()))) {
                dragAndDropNode = dragAndDropNode2;
                if (dragAndDropNode == null && dragAndDropNode2 == null) {
                    dragAndDropNode.onEntered(viewModelProvider);
                    dragAndDropNode.onMoved(viewModelProvider);
                } else if (dragAndDropNode != null && dragAndDropNode2 != null) {
                    dragAndDropNode2.onExited(viewModelProvider);
                } else if (Intrinsics.areEqual(dragAndDropNode, dragAndDropNode2)) {
                    if (dragAndDropNode != null) {
                        dragAndDropNode.onEntered(viewModelProvider);
                        dragAndDropNode.onMoved(viewModelProvider);
                    }
                    if (dragAndDropNode2 != null) {
                        dragAndDropNode2.onExited(viewModelProvider);
                    }
                } else if (dragAndDropNode != null) {
                    dragAndDropNode.onMoved(viewModelProvider);
                }
                this.lastChildDragAndDropModifierNode = dragAndDropNode;
            }
        }
        if (this.node.isAttached) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Snake.traverseDescendants(this, new AppBarKt$settleAppBar$2(ref$ObjectRef, this, viewModelProvider, 18));
            traversableNode = (TraversableNode) ref$ObjectRef.element;
        } else {
            traversableNode = null;
        }
        dragAndDropNode = (DragAndDropNode) traversableNode;
        if (dragAndDropNode == null) {
        }
        if (dragAndDropNode != null) {
        }
        if (Intrinsics.areEqual(dragAndDropNode, dragAndDropNode2)) {
        }
        this.lastChildDragAndDropModifierNode = dragAndDropNode;
    }

    public final void onStarted(ViewModelProvider viewModelProvider) {
        DragAndDropNode dragAndDropNode = this.lastChildDragAndDropModifierNode;
        if (dragAndDropNode != null) {
            dragAndDropNode.onStarted(viewModelProvider);
        }
    }
}
