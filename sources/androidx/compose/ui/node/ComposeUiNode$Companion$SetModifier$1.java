package androidx.compose.ui.node;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ComposeUiNode$Companion$SetModifier$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposeUiNode$Companion$SetModifier$1 INSTANCE$1 = new ComposeUiNode$Companion$SetModifier$1(2, 1);
    public static final ComposeUiNode$Companion$SetModifier$1 INSTANCE$2 = new ComposeUiNode$Companion$SetModifier$1(2, 2);
    public static final ComposeUiNode$Companion$SetModifier$1 INSTANCE = new ComposeUiNode$Companion$SetModifier$1(2, 0);
    public static final ComposeUiNode$Companion$SetModifier$1 INSTANCE$3 = new ComposeUiNode$Companion$SetModifier$1(2, 3);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposeUiNode$Companion$SetModifier$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((LayoutNode) ((ComposeUiNode) obj)).setModifier((Modifier) obj2);
                break;
            case 1:
                ((Number) obj2).intValue();
                ((ComposeUiNode) obj).getClass();
                break;
            case 2:
                ((LayoutNode) ((ComposeUiNode) obj)).setMeasurePolicy((MeasurePolicy) obj2);
                break;
            default:
                CompositionLocalMap compositionLocalMap = (CompositionLocalMap) obj2;
                LayoutNode layoutNode = (LayoutNode) ((ComposeUiNode) obj);
                layoutNode.compositionLocalMap = compositionLocalMap;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) compositionLocalMap;
                persistentCompositionLocalHashMap.getClass();
                layoutNode.setDensity((Density) AnchoredGroupPath.read(persistentCompositionLocalHashMap, staticProvidableCompositionLocal));
                LayoutDirection layoutDirection = (LayoutDirection) AnchoredGroupPath.read(persistentCompositionLocalHashMap, CompositionLocalsKt.LocalLayoutDirection);
                if (layoutNode.layoutDirection != layoutDirection) {
                    layoutNode.layoutDirection = layoutDirection;
                    layoutNode.invalidateMeasurements$ui_release();
                    LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                    if (parent$ui_release != null) {
                        parent$ui_release.invalidateLayer$ui_release();
                    }
                    layoutNode.invalidateLayers$ui_release();
                    Modifier.Node node = (Modifier.Node) layoutNode.nodes.head;
                    if ((node.aggregateChildKindSet & 4) != 0) {
                        while (node != null) {
                            if ((node.kindSet & 4) != 0) {
                                DelegatingNode delegatingNode = node;
                                ?? r2 = 0;
                                while (delegatingNode != 0) {
                                    if (delegatingNode instanceof DrawModifierNode) {
                                        DrawModifierNode drawModifierNode = (DrawModifierNode) delegatingNode;
                                        if (drawModifierNode instanceof CacheDrawModifierNodeImpl) {
                                            ((CacheDrawModifierNodeImpl) drawModifierNode).invalidateDrawCache();
                                        }
                                    } else if ((delegatingNode.kindSet & 4) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                        Modifier.Node node2 = delegatingNode.delegate;
                                        int i = 0;
                                        delegatingNode = delegatingNode;
                                        r2 = r2;
                                        while (node2 != null) {
                                            if ((node2.kindSet & 4) != 0) {
                                                i++;
                                                r2 = r2;
                                                if (i == 1) {
                                                    delegatingNode = node2;
                                                } else {
                                                    if (r2 == 0) {
                                                        r2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (delegatingNode != 0) {
                                                        r2.add(delegatingNode);
                                                        delegatingNode = 0;
                                                    }
                                                    r2.add(node2);
                                                }
                                            }
                                            node2 = node2.child;
                                            delegatingNode = delegatingNode;
                                            r2 = r2;
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    delegatingNode = Snake.access$pop(r2);
                                }
                            }
                            if ((node.aggregateChildKindSet & 4) != 0) {
                                node = node.child;
                            }
                        }
                    }
                }
                ViewConfiguration viewConfiguration = (ViewConfiguration) AnchoredGroupPath.read(persistentCompositionLocalHashMap, CompositionLocalsKt.LocalViewConfiguration);
                if (!Intrinsics.areEqual(layoutNode.viewConfiguration, viewConfiguration)) {
                    layoutNode.viewConfiguration = viewConfiguration;
                    Modifier.Node node3 = (Modifier.Node) layoutNode.nodes.head;
                    if ((node3.aggregateChildKindSet & 16) != 0) {
                        while (node3 != null) {
                            if ((node3.kindSet & 16) != 0) {
                                DelegatingNode delegatingNode2 = node3;
                                ?? r22 = 0;
                                while (delegatingNode2 != 0) {
                                    if (delegatingNode2 instanceof PointerInputModifierNode) {
                                        ((PointerInputModifierNode) delegatingNode2).onViewConfigurationChange();
                                    } else if ((delegatingNode2.kindSet & 16) != 0 && (delegatingNode2 instanceof DelegatingNode)) {
                                        Modifier.Node node4 = delegatingNode2.delegate;
                                        int i2 = 0;
                                        delegatingNode2 = delegatingNode2;
                                        r22 = r22;
                                        while (node4 != null) {
                                            if ((node4.kindSet & 16) != 0) {
                                                i2++;
                                                r22 = r22;
                                                if (i2 == 1) {
                                                    delegatingNode2 = node4;
                                                } else {
                                                    if (r22 == 0) {
                                                        r22 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (delegatingNode2 != 0) {
                                                        r22.add(delegatingNode2);
                                                        delegatingNode2 = 0;
                                                    }
                                                    r22.add(node4);
                                                }
                                            }
                                            node4 = node4.child;
                                            delegatingNode2 = delegatingNode2;
                                            r22 = r22;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    delegatingNode2 = Snake.access$pop(r22);
                                }
                            }
                            if ((node3.aggregateChildKindSet & 16) != 0) {
                                node3 = node3.child;
                            }
                        }
                    }
                }
                Modifier.Node node5 = (Modifier.Node) layoutNode.nodes.head;
                if ((node5.aggregateChildKindSet & 32768) != 0) {
                    while (node5 != null) {
                        if ((node5.kindSet & 32768) != 0) {
                            DelegatingNode delegatingNode3 = node5;
                            ?? r1 = 0;
                            while (delegatingNode3 != 0) {
                                if (delegatingNode3 instanceof CompositionLocalConsumerModifierNode) {
                                    Modifier.Node node6 = ((Modifier.Node) ((CompositionLocalConsumerModifierNode) delegatingNode3)).node;
                                    if (node6.isAttached) {
                                        NodeKindKt.autoInvalidateUpdatedNode(node6);
                                    } else {
                                        node6.updatedNodeAwaitingAttachForInvalidation = true;
                                    }
                                } else if ((delegatingNode3.kindSet & 32768) != 0 && (delegatingNode3 instanceof DelegatingNode)) {
                                    Modifier.Node node7 = delegatingNode3.delegate;
                                    int i3 = 0;
                                    delegatingNode3 = delegatingNode3;
                                    r1 = r1;
                                    while (node7 != null) {
                                        if ((node7.kindSet & 32768) != 0) {
                                            i3++;
                                            r1 = r1;
                                            if (i3 == 1) {
                                                delegatingNode3 = node7;
                                            } else {
                                                if (r1 == 0) {
                                                    r1 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (delegatingNode3 != 0) {
                                                    r1.add(delegatingNode3);
                                                    delegatingNode3 = 0;
                                                }
                                                r1.add(node7);
                                            }
                                        }
                                        node7 = node7.child;
                                        delegatingNode3 = delegatingNode3;
                                        r1 = r1;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                delegatingNode3 = Snake.access$pop(r1);
                            }
                        }
                        if ((node5.aggregateChildKindSet & 32768) != 0) {
                            node5 = node5.child;
                        }
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
