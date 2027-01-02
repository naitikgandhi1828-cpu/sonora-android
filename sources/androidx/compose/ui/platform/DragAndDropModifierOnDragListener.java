package androidx.compose.ui.platform;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropManager;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.DragAndDropNode$onEnded$1;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Ref$BooleanRef;

/* loaded from: classes.dex */
public final class DragAndDropModifierOnDragListener implements View.OnDragListener, DragAndDropManager {
    public final DragAndDropNode rootDragAndDropNode = new DragAndDropNode();
    public final ArraySet interestedNodes = new ArraySet(null);
    public final DragAndDropModifierOnDragListener$modifier$1 modifier = new ModifierNodeElement() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node create() {
            return DragAndDropModifierOnDragListener.this.rootDragAndDropNode;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return DragAndDropModifierOnDragListener.this.rootDragAndDropNode.hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void update(Modifier.Node node) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        ViewModelProvider viewModelProvider = new ViewModelProvider(dragEvent);
        int action = dragEvent.getAction();
        DragAndDropNode dragAndDropNode = this.rootDragAndDropNode;
        TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
        switch (action) {
            case 1:
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                SelectionLayoutKt$isCollapsed$1 selectionLayoutKt$isCollapsed$1 = new SelectionLayoutKt$isCollapsed$1(viewModelProvider, dragAndDropNode, ref$BooleanRef);
                if (selectionLayoutKt$isCollapsed$1.invoke(dragAndDropNode) == traversableNode$Companion$TraverseDescendantsAction) {
                    Snake.traverseDescendants(dragAndDropNode, selectionLayoutKt$isCollapsed$1);
                }
                boolean z = ref$BooleanRef.element;
                ArraySet arraySet = this.interestedNodes;
                arraySet.getClass();
                ArrayMap.KeyIterator keyIterator = new ArrayMap.KeyIterator(arraySet);
                while (keyIterator.hasNext()) {
                    ((DragAndDropNode) keyIterator.next()).onStarted(viewModelProvider);
                }
                break;
            case 2:
                dragAndDropNode.onMoved(viewModelProvider);
                break;
            case 4:
                DragAndDropNode$onEnded$1 dragAndDropNode$onEnded$1 = new DragAndDropNode$onEnded$1(1);
                if (dragAndDropNode$onEnded$1.invoke(dragAndDropNode) == traversableNode$Companion$TraverseDescendantsAction) {
                    Snake.traverseDescendants(dragAndDropNode, dragAndDropNode$onEnded$1);
                    break;
                }
                break;
            case OffsetKt.Right /* 5 */:
                dragAndDropNode.onEntered(viewModelProvider);
                break;
            case OffsetKt.End /* 6 */:
                dragAndDropNode.onExited(viewModelProvider);
                break;
        }
        return false;
    }
}
