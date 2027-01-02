package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class PointerHoverIconModifierNode$findOverridingAncestorNode$1 extends Lambda implements Function1 {
    public final /* synthetic */ Ref$ObjectRef $pointerHoverIconModifierNode;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PointerHoverIconModifierNode$findOverridingAncestorNode$1(Ref$ObjectRef ref$ObjectRef, int i) {
        super(1);
        this.$r8$classId = i;
        this.$pointerHoverIconModifierNode = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) obj;
                if (pointerHoverIconModifierNode.overrideDescendants && pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                    this.$pointerHoverIconModifierNode.element = pointerHoverIconModifierNode;
                }
                return Boolean.TRUE;
            case 1:
                TraversableNode traversableNode = (TraversableNode) obj;
                Intrinsics.checkNotNull(traversableNode, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                LazyLayoutPrefetchState lazyLayoutPrefetchState = ((TraversablePrefetchStateNode) traversableNode).prefetchState;
                Ref$ObjectRef ref$ObjectRef = this.$pointerHoverIconModifierNode;
                List list = (List) ref$ObjectRef.element;
                if (list != null) {
                    list.add(lazyLayoutPrefetchState);
                } else {
                    list = CollectionsKt__CollectionsKt.mutableListOf(lazyLayoutPrefetchState);
                }
                ref$ObjectRef.element = list;
                return TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
            case 2:
                PointerHoverIconModifierNode pointerHoverIconModifierNode2 = (PointerHoverIconModifierNode) obj;
                Ref$ObjectRef ref$ObjectRef2 = this.$pointerHoverIconModifierNode;
                Object obj2 = ref$ObjectRef2.element;
                if (obj2 == null && pointerHoverIconModifierNode2.cursorInBoundsOfNode) {
                    ref$ObjectRef2.element = pointerHoverIconModifierNode2;
                } else if (obj2 != null && pointerHoverIconModifierNode2.overrideDescendants && pointerHoverIconModifierNode2.cursorInBoundsOfNode) {
                    ref$ObjectRef2.element = pointerHoverIconModifierNode2;
                }
                return Boolean.TRUE;
            default:
                PointerHoverIconModifierNode pointerHoverIconModifierNode3 = (PointerHoverIconModifierNode) obj;
                TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                if (!pointerHoverIconModifierNode3.cursorInBoundsOfNode) {
                    return traversableNode$Companion$TraverseDescendantsAction;
                }
                this.$pointerHoverIconModifierNode.element = pointerHoverIconModifierNode3;
                return pointerHoverIconModifierNode3.overrideDescendants ? TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal : traversableNode$Companion$TraverseDescendantsAction;
        }
    }
}
