package androidx.compose.foundation.relocation;

import androidx.collection.internal.Lock;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class BringIntoViewResponderNode extends Modifier.Node implements BringIntoViewParent, LayoutAwareModifierNode, TraversableNode {
    public static final Lock TraverseKey = new Lock(3, false);
    public boolean hasBeenPlaced;
    public ContentInViewNode responder;

    public static final Rect access$bringChildIntoView$localRect(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator nodeCoordinator, Function0 function0) {
        Rect rect;
        if (!bringIntoViewResponderNode.isAttached || !bringIntoViewResponderNode.hasBeenPlaced) {
            return null;
        }
        NodeCoordinator requireLayoutCoordinates = Snake.requireLayoutCoordinates(bringIntoViewResponderNode);
        if (!nodeCoordinator.getTail().isAttached) {
            nodeCoordinator = null;
        }
        if (nodeCoordinator == null || (rect = (Rect) function0.invoke()) == null) {
            return null;
        }
        Rect localBoundingBoxOf = requireLayoutCoordinates.localBoundingBoxOf(nodeCoordinator, false);
        return rect.m290translatek4lQ0M(TsUtil.Offset(localBoundingBoxOf.left, localBoundingBoxOf.top));
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewParent
    public final Object bringChildIntoView(NodeCoordinator nodeCoordinator, Function0 function0, ContinuationImpl continuationImpl) {
        Object coroutineScope = JobKt.coroutineScope(new BringIntoViewResponderNode$bringChildIntoView$2(this, nodeCoordinator, function0, new NodeCoordinator$drawBlock$1.AnonymousClass1(this, nodeCoordinator, function0), null), continuationImpl);
        return coroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? coroutineScope : Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return TraverseKey;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void onPlaced(LayoutCoordinates layoutCoordinates) {
        this.hasBeenPlaced = true;
    }
}
