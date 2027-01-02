package androidx.compose.ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusInvalidationManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryInputNode;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsModifier;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public abstract class NodeKindKt {
    public static final MutableObjectIntMap classToKindSetMap;

    static {
        MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
        classToKindSetMap = new MutableObjectIntMap();
    }

    public static final void autoInvalidateInsertedNode(Modifier.Node node) {
        if (node.isAttached) {
            autoInvalidateNodeIncludingDelegates(node, -1, 1);
        } else {
            TsUtil.throwIllegalStateException("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void autoInvalidateNodeIncludingDelegates(Modifier.Node node, int i, int i2) {
        if (!(node instanceof DelegatingNode)) {
            autoInvalidateNodeSelf(node, i & node.kindSet, i2);
            return;
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        autoInvalidateNodeSelf(node, delegatingNode.selfKindSet & i, i2);
        int i3 = (~delegatingNode.selfKindSet) & i;
        for (Modifier.Node node2 = delegatingNode.delegate; node2 != null; node2 = node2.child) {
            autoInvalidateNodeIncludingDelegates(node2, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void autoInvalidateNodeSelf(Modifier.Node node, int i, int i2) {
        if (i2 != 0 || node.getShouldAutoInvalidate()) {
            if ((i & 2) != 0 && (node instanceof LayoutModifierNode)) {
                Snake.invalidateMeasurement((LayoutModifierNode) node);
                if (i2 == 2) {
                    NodeCoordinator m483requireCoordinator64DMado = Snake.m483requireCoordinator64DMado(node, 2);
                    m483requireCoordinator64DMado.released = true;
                    m483requireCoordinator64DMado.invalidateParentLayer.invoke();
                    if (m483requireCoordinator64DMado.layer != null) {
                        if (m483requireCoordinator64DMado.explicitLayer != null) {
                            m483requireCoordinator64DMado.explicitLayer = null;
                        }
                        m483requireCoordinator64DMado.updateLayerBlock(null, false);
                        m483requireCoordinator64DMado.layoutNode.requestRelayout$ui_release(false);
                    }
                }
            }
            if ((i & 128) != 0 && (node instanceof LayoutAwareModifierNode) && i2 != 2) {
                Snake.requireLayoutNode(node).invalidateMeasurements$ui_release();
            }
            if ((i & 256) != 0 && (node instanceof GlobalPositionAwareModifierNode) && i2 != 2) {
                LayoutNode requireLayoutNode = Snake.requireLayoutNode(node);
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = requireLayoutNode.layoutDelegate;
                if (!layoutNodeLayoutDelegate.layoutPending && !layoutNodeLayoutDelegate.measurePending && !requireLayoutNode.needsOnPositionedDispatch) {
                    AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(requireLayoutNode);
                    ((MutableVector) androidComposeView.measureAndLayoutDelegate.onPositionedDispatcher.mLifecycleOwner).add(requireLayoutNode);
                    requireLayoutNode.needsOnPositionedDispatch = true;
                    androidComposeView.scheduleMeasureAndLayout(null);
                }
            }
            if ((i & 4) != 0 && (node instanceof DrawModifierNode)) {
                Snake.invalidateDraw((DrawModifierNode) node);
            }
            if ((i & 8) != 0 && (node instanceof SemanticsModifierNode)) {
                Snake.invalidateSemantics((SemanticsModifierNode) node);
            }
            if ((i & 64) != 0 && (node instanceof ParentDataModifierNode)) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = Snake.requireLayoutNode((ParentDataModifierNode) node).layoutDelegate;
                layoutNodeLayoutDelegate2.measurePassDelegate.parentDataDirty = true;
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate2.lookaheadPassDelegate;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.parentDataDirty = true;
                }
            }
            if ((i & 1024) != 0 && (node instanceof FocusTargetNode) && i2 != 2) {
                FocusTraversalKt.invalidateFocusTarget((FocusTargetNode) node);
            }
            if ((i & 2048) != 0 && (node instanceof FocusPropertiesModifierNode)) {
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) node;
                CanFocusChecker.canFocusValue = null;
                focusPropertiesModifierNode.applyFocusProperties(CanFocusChecker.INSTANCE);
                if (CanFocusChecker.canFocusValue != null) {
                    if (i2 == 2) {
                        Modifier.Node node2 = ((Modifier.Node) focusPropertiesModifierNode).node;
                        if (!node2.isAttached) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
                        Modifier.Node node3 = node2.child;
                        if (node3 == null) {
                            Snake.access$addLayoutNodeChildren(mutableVector, node2);
                        } else {
                            mutableVector.add(node3);
                        }
                        while (mutableVector.isNotEmpty()) {
                            Modifier.Node node4 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
                            if ((node4.aggregateChildKindSet & 1024) == 0) {
                                Snake.access$addLayoutNodeChildren(mutableVector, node4);
                            } else {
                                while (true) {
                                    if (node4 == null) {
                                        break;
                                    }
                                    if ((node4.kindSet & 1024) != 0) {
                                        MutableVector mutableVector2 = null;
                                        while (node4 != null) {
                                            if (node4 instanceof FocusTargetNode) {
                                                FocusTraversalKt.invalidateFocusTarget((FocusTargetNode) node4);
                                            } else if ((node4.kindSet & 1024) != 0 && (node4 instanceof DelegatingNode)) {
                                                int i3 = 0;
                                                for (Modifier.Node node5 = ((DelegatingNode) node4).delegate; node5 != null; node5 = node5.child) {
                                                    if ((node5.kindSet & 1024) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
                                                            node4 = node5;
                                                        } else {
                                                            if (mutableVector2 == null) {
                                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                            }
                                                            if (node4 != null) {
                                                                mutableVector2.add(node4);
                                                                node4 = null;
                                                            }
                                                            mutableVector2.add(node5);
                                                        }
                                                    }
                                                }
                                                if (i3 == 1) {
                                                }
                                            }
                                            node4 = Snake.access$pop(mutableVector2);
                                        }
                                    } else {
                                        node4 = node4.child;
                                    }
                                }
                            }
                        }
                    } else {
                        FocusInvalidationManager focusInvalidationManager = ((FocusOwnerImpl) ((AndroidComposeView) Snake.requireOwner(focusPropertiesModifierNode)).getFocusOwner()).focusInvalidationManager;
                        focusInvalidationManager.scheduleInvalidation(focusInvalidationManager.focusPropertiesNodes, focusPropertiesModifierNode);
                    }
                }
            }
            if ((i & 4096) == 0 || !(node instanceof FocusEventModifierNode)) {
                return;
            }
            FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) node;
            FocusInvalidationManager focusInvalidationManager2 = ((FocusOwnerImpl) ((AndroidComposeView) Snake.requireOwner(focusEventModifierNode)).getFocusOwner()).focusInvalidationManager;
            focusInvalidationManager2.scheduleInvalidation(focusInvalidationManager2.focusEventNodes, focusEventModifierNode);
        }
    }

    public static final void autoInvalidateUpdatedNode(Modifier.Node node) {
        if (node.isAttached) {
            autoInvalidateNodeIncludingDelegates(node, -1, 0);
        } else {
            TsUtil.throwIllegalStateException("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int calculateNodeKindSetFrom(Modifier.Element element) {
        int i = element instanceof LayoutModifier ? 3 : 1;
        if (element instanceof DrawModifier) {
            i |= 4;
        }
        if (element instanceof SemanticsModifier) {
            i |= 8;
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            i |= 32;
        }
        if (element instanceof AwaitFirstLayoutModifier) {
            i |= 256;
        }
        return element instanceof AnimatedContentTransitionScopeImpl.ChildData ? i | 64 : i;
    }

    public static final int calculateNodeKindSetFromIncludingDelegates(Modifier.Node node) {
        if (!(node instanceof DelegatingNode)) {
            return calculateNodeKindSetFrom(node);
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        int i = delegatingNode.selfKindSet;
        for (Modifier.Node node2 = delegatingNode.delegate; node2 != null; node2 = node2.child) {
            i |= calculateNodeKindSetFromIncludingDelegates(node2);
        }
        return i;
    }

    /* renamed from: getIncludeSelfInTraversal-H91voCI, reason: not valid java name */
    public static final boolean m473getIncludeSelfInTraversalH91voCI(int i) {
        return (i & 128) != 0;
    }

    public static final int calculateNodeKindSetFrom(Modifier.Node node) {
        int i = node.kindSet;
        if (i != 0) {
            return i;
        }
        Class<?> cls = node.getClass();
        MutableObjectIntMap mutableObjectIntMap = classToKindSetMap;
        int findKeyIndex = mutableObjectIntMap.findKeyIndex(cls);
        if (findKeyIndex >= 0) {
            return mutableObjectIntMap.values[findKeyIndex];
        }
        int i2 = node instanceof LayoutModifierNode ? 3 : 1;
        if (node instanceof DrawModifierNode) {
            i2 |= 4;
        }
        if (node instanceof SemanticsModifierNode) {
            i2 |= 8;
        }
        if (node instanceof PointerInputModifierNode) {
            i2 |= 16;
        }
        if (node instanceof ModifierLocalModifierNode) {
            i2 |= 32;
        }
        if (node instanceof ParentDataModifierNode) {
            i2 |= 64;
        }
        if (node instanceof LayoutAwareModifierNode) {
            i2 |= 128;
        }
        if (node instanceof GlobalPositionAwareModifierNode) {
            i2 |= 256;
        }
        if (node instanceof FocusTargetNode) {
            i2 |= 1024;
        }
        if (node instanceof FocusPropertiesModifierNode) {
            i2 |= 2048;
        }
        if (node instanceof FocusEventModifierNode) {
            i2 |= 4096;
        }
        if (node instanceof KeyInputModifierNode) {
            i2 |= 8192;
        }
        if (node instanceof RotaryInputNode) {
            i2 |= 16384;
        }
        if (node instanceof CompositionLocalConsumerModifierNode) {
            i2 |= 32768;
        }
        int i3 = node instanceof TraversableNode ? 262144 | i2 : i2;
        mutableObjectIntMap.set(i3, cls);
        return i3;
    }
}
