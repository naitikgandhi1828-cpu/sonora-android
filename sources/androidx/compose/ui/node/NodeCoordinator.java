package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope {
    public static final NodeCoordinator$Companion$SemanticsSource$1 PointerInputSource;
    public static final NodeCoordinator$Companion$SemanticsSource$1 SemanticsSource;
    public static final ReusableGraphicsLayerScope graphicsLayerScope;
    public static final LayerPositionalProperties tmpLayerPositionalProperties;
    public static final float[] tmpMatrix;
    public MeasureResult _measureResult;
    public MutableRect _rectCache;
    public GraphicsLayer explicitLayer;
    public boolean isClipping;
    public boolean lastLayerDrawingWasSkipped;
    public OwnedLayer layer;
    public Function1 layerBlock;
    public Density layerDensity;
    public LayoutDirection layerLayoutDirection;
    public LayerPositionalProperties layerPositionalProperties;
    public final LayoutNode layoutNode;
    public LinkedHashMap oldAlignmentLines;
    public boolean released;
    public NodeCoordinator wrapped;
    public NodeCoordinator wrappedBy;
    public float zIndex;
    public float lastLayerAlpha = 0.8f;
    public long position = 0;
    public final NodeCoordinator$drawBlock$1 drawBlock = new NodeCoordinator$drawBlock$1(0, this);
    public final Handshake$peerCertificates$2 invalidateParentLayer = new Handshake$peerCertificates$2(5, this);

    static {
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = new ReusableGraphicsLayerScope();
        reusableGraphicsLayerScope.scaleX = 1.0f;
        reusableGraphicsLayerScope.scaleY = 1.0f;
        reusableGraphicsLayerScope.alpha = 1.0f;
        long j = GraphicsLayerScopeKt.DefaultShadowColor;
        reusableGraphicsLayerScope.ambientShadowColor = j;
        reusableGraphicsLayerScope.spotShadowColor = j;
        reusableGraphicsLayerScope.cameraDistance = 8.0f;
        reusableGraphicsLayerScope.transformOrigin = TransformOrigin.Center;
        reusableGraphicsLayerScope.shape = ColorKt.RectangleShape;
        reusableGraphicsLayerScope.compositingStrategy = 0;
        reusableGraphicsLayerScope.size = 9205357640488583168L;
        reusableGraphicsLayerScope.graphicsDensity = DensityKt.Density$default();
        reusableGraphicsLayerScope.layoutDirection = LayoutDirection.Ltr;
        graphicsLayerScope = reusableGraphicsLayerScope;
        tmpLayerPositionalProperties = new LayerPositionalProperties();
        tmpMatrix = Matrix.m340constructorimpl$default();
        PointerInputSource = new NodeCoordinator$Companion$SemanticsSource$1(2);
        SemanticsSource = new NodeCoordinator$Companion$SemanticsSource$1(0);
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
        this.layerDensity = layoutNode.density;
        this.layerLayoutDirection = layoutNode.layoutDirection;
    }

    public static NodeCoordinator toCoordinator(LayoutCoordinates layoutCoordinates) {
        NodeCoordinator nodeCoordinator;
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = layoutCoordinates instanceof LookaheadLayoutCoordinates ? (LookaheadLayoutCoordinates) layoutCoordinates : null;
        if (lookaheadLayoutCoordinates != null && (nodeCoordinator = lookaheadLayoutCoordinates.lookaheadDelegate.coordinator) != null) {
            return nodeCoordinator;
        }
        Intrinsics.checkNotNull(layoutCoordinates, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (NodeCoordinator) layoutCoordinates;
    }

    public final void ancestorToLocal(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.ancestorToLocal(nodeCoordinator, mutableRect, z);
        }
        long j = this.position;
        float f = (int) (j >> 32);
        mutableRect.left -= f;
        mutableRect.right -= f;
        float f2 = (int) (j & 4294967295L);
        mutableRect.top -= f2;
        mutableRect.bottom -= f2;
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mapBounds(mutableRect, true);
            if (this.isClipping && z) {
                long j2 = this.measuredSize;
                mutableRect.intersect(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    /* renamed from: ancestorToLocal-S_NoaFU, reason: not valid java name */
    public final long m458ancestorToLocalS_NoaFU(NodeCoordinator nodeCoordinator, long j) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        return (nodeCoordinator2 == null || Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) ? m461fromParentPosition8S9VItk(j, true) : m461fromParentPosition8S9VItk(nodeCoordinator2.m458ancestorToLocalS_NoaFU(nodeCoordinator, j), true);
    }

    /* renamed from: calculateMinimumTouchTargetPadding-E7KxVPU, reason: not valid java name */
    public final long m459calculateMinimumTouchTargetPaddingE7KxVPU(long j) {
        return FragmentManager$FragmentIntentSenderContract.Size(Math.max(0.0f, (Size.m294getWidthimpl(j) - getMeasuredWidth()) / 2.0f), Math.max(0.0f, (Size.m292getHeightimpl(j) - getMeasuredHeight()) / 2.0f));
    }

    /* renamed from: distanceInMinimumTouchTarget-tz77jQw, reason: not valid java name */
    public final float m460distanceInMinimumTouchTargettz77jQw(long j, long j2) {
        if (getMeasuredWidth() >= Size.m294getWidthimpl(j2) && getMeasuredHeight() >= Size.m292getHeightimpl(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long m459calculateMinimumTouchTargetPaddingE7KxVPU = m459calculateMinimumTouchTargetPaddingE7KxVPU(j2);
        float m294getWidthimpl = Size.m294getWidthimpl(m459calculateMinimumTouchTargetPaddingE7KxVPU);
        float m292getHeightimpl = Size.m292getHeightimpl(m459calculateMinimumTouchTargetPaddingE7KxVPU);
        float m281getXimpl = Offset.m281getXimpl(j);
        float max = Math.max(0.0f, m281getXimpl < 0.0f ? -m281getXimpl : m281getXimpl - getMeasuredWidth());
        float m282getYimpl = Offset.m282getYimpl(j);
        long Offset = TsUtil.Offset(max, Math.max(0.0f, m282getYimpl < 0.0f ? -m282getYimpl : m282getYimpl - getMeasuredHeight()));
        if ((m294getWidthimpl <= 0.0f && m292getHeightimpl <= 0.0f) || Offset.m281getXimpl(Offset) > m294getWidthimpl || Offset.m282getYimpl(Offset) > m292getHeightimpl) {
            return Float.POSITIVE_INFINITY;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (Offset >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Offset & 4294967295L));
        return (intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat);
    }

    public final void draw(Canvas canvas, GraphicsLayer graphicsLayer) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.drawLayer(canvas, graphicsLayer);
            return;
        }
        long j = this.position;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        canvas.translate(f, f2);
        drawContainedDrawModifiers(canvas, graphicsLayer);
        canvas.translate(-f, -f2);
    }

    public final void drawBorder(Canvas canvas, Dispatcher dispatcher) {
        long j = this.measuredSize;
        canvas.getClass();
        canvas.drawRect(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, dispatcher);
    }

    public final void drawContainedDrawModifiers(Canvas canvas, GraphicsLayer graphicsLayer) {
        Modifier.Node m463headH91voCI = m463headH91voCI(4);
        if (m463headH91voCI == null) {
            performDraw(canvas, graphicsLayer);
            return;
        }
        LayoutNode layoutNode = this.layoutNode;
        layoutNode.getClass();
        LayoutNodeDrawScope sharedDrawScope = ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).getSharedDrawScope();
        long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(this.measuredSize);
        sharedDrawScope.getClass();
        MutableVector mutableVector = null;
        while (m463headH91voCI != null) {
            if (m463headH91voCI instanceof DrawModifierNode) {
                sharedDrawScope.m444drawDirecteZhPAX0$ui_release(canvas, m587toSizeozmzZPI, this, (DrawModifierNode) m463headH91voCI, graphicsLayer);
            } else if ((m463headH91voCI.kindSet & 4) != 0 && (m463headH91voCI instanceof DelegatingNode)) {
                int i = 0;
                for (Modifier.Node node = ((DelegatingNode) m463headH91voCI).delegate; node != null; node = node.child) {
                    if ((node.kindSet & 4) != 0) {
                        i++;
                        if (i == 1) {
                            m463headH91voCI = node;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (m463headH91voCI != null) {
                                mutableVector.add(m463headH91voCI);
                                m463headH91voCI = null;
                            }
                            mutableVector.add(node);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            m463headH91voCI = Snake.access$pop(mutableVector);
        }
    }

    public abstract void ensureLookaheadDelegateCreated();

    public final NodeCoordinator findCommonAncestor$ui_release(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNode = nodeCoordinator.layoutNode;
        LayoutNode layoutNode2 = this.layoutNode;
        if (layoutNode == layoutNode2) {
            Modifier.Node tail = nodeCoordinator.getTail();
            Modifier.Node node = getTail().node;
            if (!node.isAttached) {
                TsUtil.throwIllegalStateException("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (Modifier.Node node2 = node.parent; node2 != null; node2 = node2.parent) {
                if ((node2.kindSet & 2) != 0 && node2 == tail) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        while (layoutNode.depth > layoutNode2.depth) {
            layoutNode = layoutNode.getParent$ui_release();
            Intrinsics.checkNotNull(layoutNode);
        }
        LayoutNode layoutNode3 = layoutNode2;
        while (layoutNode3.depth > layoutNode.depth) {
            layoutNode3 = layoutNode3.getParent$ui_release();
            Intrinsics.checkNotNull(layoutNode3);
        }
        while (layoutNode != layoutNode3) {
            layoutNode = layoutNode.getParent$ui_release();
            layoutNode3 = layoutNode3.getParent$ui_release();
            if (layoutNode == null || layoutNode3 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        return layoutNode3 == layoutNode2 ? this : layoutNode == nodeCoordinator.layoutNode ? nodeCoordinator : (InnerNodeCoordinator) layoutNode.nodes.innerCoordinator;
    }

    /* renamed from: fromParentPosition-8S9VItk, reason: not valid java name */
    public final long m461fromParentPosition8S9VItk(long j, boolean z) {
        if (z || !this.isPlacedUnderMotionFrameOfReference) {
            long j2 = this.position;
            j = TsUtil.Offset(Offset.m281getXimpl(j) - ((int) (j2 >> 32)), Offset.m282getYimpl(j) - ((int) (j2 & 4294967295L)));
        }
        OwnedLayer ownedLayer = this.layer;
        return ownedLayer != null ? ownedLayer.mo476mapOffset8S9VItk(j, true) : j;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable getChild() {
        return this.wrapped;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LayoutCoordinates getCoordinates() {
        return this;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.layoutNode.density.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.layoutNode.density.getFontScale();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean getHasMeasureResult() {
        return this._measureResult != null;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final LayoutDirection getLayoutDirection() {
        return this.layoutNode.layoutDirection;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    public abstract LookaheadDelegate getLookaheadDelegate();

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult getMeasureResult$ui_release() {
        MeasureResult measureResult = this._measureResult;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    /* renamed from: getMinimumTouchTargetSize-NH-jbRc, reason: not valid java name */
    public final long m462getMinimumTouchTargetSizeNHjbRc() {
        return this.layerDensity.mo60toSizeXkaWNTQ(this.layoutNode.viewConfiguration.mo443getMinimumTouchTargetSizeMYxV2XQ());
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable getParent() {
        return this.wrappedBy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measurable
    public final Object getParentData() {
        LayoutNode layoutNode = this.layoutNode;
        if (!layoutNode.nodes.m457hasH91voCI$ui_release(64)) {
            return null;
        }
        getTail();
        Object obj = null;
        for (Modifier.Node node = (TailModifierNode) layoutNode.nodes.tail; node != null; node = node.parent) {
            if ((node.kindSet & 64) != 0) {
                DelegatingNode delegatingNode = node;
                ?? r4 = 0;
                while (delegatingNode != 0) {
                    if (delegatingNode instanceof ParentDataModifierNode) {
                        obj = ((ParentDataModifierNode) delegatingNode).modifyParentData(obj);
                    } else if ((delegatingNode.kindSet & 64) != 0 && (delegatingNode instanceof DelegatingNode)) {
                        Modifier.Node node2 = delegatingNode.delegate;
                        int i = 0;
                        delegatingNode = delegatingNode;
                        r4 = r4;
                        while (node2 != null) {
                            if ((node2.kindSet & 64) != 0) {
                                i++;
                                r4 = r4;
                                if (i == 1) {
                                    delegatingNode = node2;
                                } else {
                                    if (r4 == 0) {
                                        r4 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (delegatingNode != 0) {
                                        r4.add(delegatingNode);
                                        delegatingNode = 0;
                                    }
                                    r4.add(node2);
                                }
                            }
                            node2 = node2.child;
                            delegatingNode = delegatingNode;
                            r4 = r4;
                        }
                        if (i == 1) {
                        }
                    }
                    delegatingNode = Snake.access$pop(r4);
                }
            }
        }
        return obj;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates getParentLayoutCoordinates() {
        if (getTail().isAttached) {
            onCoordinatesUsed$ui_release();
            return ((NodeCoordinator) this.layoutNode.nodes.outerCoordinator).wrappedBy;
        }
        TsUtil.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* renamed from: getPosition-nOcc-ac */
    public final long mo450getPositionnOccac() {
        return this.position;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: getSize-YbymL2g */
    public final long mo420getSizeYbymL2g() {
        return this.measuredSize;
    }

    public abstract Modifier.Node getTail();

    /* renamed from: head-H91voCI, reason: not valid java name */
    public final Modifier.Node m463headH91voCI(int i) {
        boolean m473getIncludeSelfInTraversalH91voCI = NodeKindKt.m473getIncludeSelfInTraversalH91voCI(i);
        Modifier.Node tail = getTail();
        if (!m473getIncludeSelfInTraversalH91voCI && (tail = tail.parent) == null) {
            return null;
        }
        for (Modifier.Node headNode = headNode(m473getIncludeSelfInTraversalH91voCI); headNode != null && (headNode.aggregateChildKindSet & i) != 0; headNode = headNode.child) {
            if ((headNode.kindSet & i) != 0) {
                return headNode;
            }
            if (headNode == tail) {
                return null;
            }
        }
        return null;
    }

    public final Modifier.Node headNode(boolean z) {
        Modifier.Node tail;
        NodeChain nodeChain = this.layoutNode.nodes;
        if (((NodeCoordinator) nodeChain.outerCoordinator) == this) {
            return (Modifier.Node) nodeChain.head;
        }
        if (z) {
            NodeCoordinator nodeCoordinator = this.wrappedBy;
            if (nodeCoordinator != null && (tail = nodeCoordinator.getTail()) != null) {
                return tail.child;
            }
        } else {
            NodeCoordinator nodeCoordinator2 = this.wrappedBy;
            if (nodeCoordinator2 != null) {
                return nodeCoordinator2.getTail();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: hit-1hIXUjU, reason: not valid java name */
    public final void m464hit1hIXUjU(final Modifier.Node node, final NodeCoordinator$Companion$SemanticsSource$1 nodeCoordinator$Companion$SemanticsSource$1, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2) {
        if (node == null) {
            mo439hitTestChildYqVAtuI(nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2);
            return;
        }
        hitTestResult.hitInMinimumTouchTarget(node, -1.0f, z2, new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator$hit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NodeCoordinator.this.m464hit1hIXUjU(Snake.m480access$nextUntilhw7D004(node, nodeCoordinator$Companion$SemanticsSource$1.m472entityTypeOLwlOKw()), nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2);
                return Unit.INSTANCE;
            }
        });
        NodeCoordinator nodeCoordinator = node.coordinator;
        if (nodeCoordinator != null) {
            Modifier.Node headNode = nodeCoordinator.headNode(NodeKindKt.m473getIncludeSelfInTraversalH91voCI(16));
            if (headNode != null && headNode.isAttached) {
                Modifier.Node node2 = headNode.node;
                if (!node2.isAttached) {
                    TsUtil.throwIllegalStateException("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((node2.aggregateChildKindSet & 16) != 0) {
                    while (node2 != null) {
                        if ((node2.kindSet & 16) != 0) {
                            DelegatingNode delegatingNode = node2;
                            ?? r5 = 0;
                            while (delegatingNode != 0) {
                                if (delegatingNode instanceof PointerInputModifierNode) {
                                    if (((PointerInputModifierNode) delegatingNode).sharePointerInputWithSiblings()) {
                                        return;
                                    }
                                } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                    Modifier.Node node3 = delegatingNode.delegate;
                                    int i = 0;
                                    delegatingNode = delegatingNode;
                                    r5 = r5;
                                    while (node3 != null) {
                                        if ((node3.kindSet & 16) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                delegatingNode = node3;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (delegatingNode != 0) {
                                                    r5.add(delegatingNode);
                                                    delegatingNode = 0;
                                                }
                                                r5.add(node3);
                                            }
                                        }
                                        node3 = node3.child;
                                        delegatingNode = delegatingNode;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                delegatingNode = Snake.access$pop(r5);
                            }
                        }
                        node2 = node2.child;
                    }
                }
            }
            hitTestResult.shouldSharePointerInputWithSibling = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ec, code lost:
    
        if (androidx.compose.ui.node.Snake.m481compareToS_HNhKs(r20.m438findBestHitDistanceptXAw2c(), androidx.compose.ui.node.Snake.access$DistanceAndInLayer(r14, r22)) > 0) goto L50;
     */
    /* renamed from: hitTest-YqVAtuI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m465hitTestYqVAtuI(NodeCoordinator$Companion$SemanticsSource$1 nodeCoordinator$Companion$SemanticsSource$1, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        OwnedLayer ownedLayer;
        Modifier.Node m463headH91voCI = m463headH91voCI(nodeCoordinator$Companion$SemanticsSource$1.m472entityTypeOLwlOKw());
        if (!TsUtil.m631isFinitek4lQ0M(j) || ((ownedLayer = this.layer) != null && this.isClipping && !ownedLayer.mo475isInLayerk4lQ0M(j))) {
            if (z) {
                float m460distanceInMinimumTouchTargettz77jQw = m460distanceInMinimumTouchTargettz77jQw(j, m462getMinimumTouchTargetSizeNHjbRc());
                if (Float.isInfinite(m460distanceInMinimumTouchTargettz77jQw) || Float.isNaN(m460distanceInMinimumTouchTargettz77jQw)) {
                    return;
                }
                if (hitTestResult.hitDepth != CollectionsKt__CollectionsKt.getLastIndex(hitTestResult)) {
                    if (Snake.m481compareToS_HNhKs(hitTestResult.m438findBestHitDistanceptXAw2c(), Snake.access$DistanceAndInLayer(m460distanceInMinimumTouchTargettz77jQw, false)) <= 0) {
                        return;
                    }
                }
                boolean z3 = false;
                if (m463headH91voCI == null) {
                    mo439hitTestChildYqVAtuI(nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, false);
                    return;
                } else {
                    hitTestResult.hitInMinimumTouchTarget(m463headH91voCI, m460distanceInMinimumTouchTargettz77jQw, false, new NodeCoordinator$hitNear$1(this, m463headH91voCI, nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z3, m460distanceInMinimumTouchTargettz77jQw, 0));
                    return;
                }
            }
            return;
        }
        if (m463headH91voCI == null) {
            mo439hitTestChildYqVAtuI(nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2);
            return;
        }
        float m281getXimpl = Offset.m281getXimpl(j);
        float m282getYimpl = Offset.m282getYimpl(j);
        if (m281getXimpl >= 0.0f && m282getYimpl >= 0.0f && m281getXimpl < getMeasuredWidth() && m282getYimpl < getMeasuredHeight()) {
            m464hit1hIXUjU(m463headH91voCI, nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2);
            return;
        }
        float m460distanceInMinimumTouchTargettz77jQw2 = !z ? Float.POSITIVE_INFINITY : m460distanceInMinimumTouchTargettz77jQw(j, m462getMinimumTouchTargetSizeNHjbRc());
        if (!Float.isInfinite(m460distanceInMinimumTouchTargettz77jQw2) && !Float.isNaN(m460distanceInMinimumTouchTargettz77jQw2)) {
            if (hitTestResult.hitDepth != CollectionsKt__CollectionsKt.getLastIndex(hitTestResult)) {
            }
            hitTestResult.hitInMinimumTouchTarget(m463headH91voCI, m460distanceInMinimumTouchTargettz77jQw2, z2, new NodeCoordinator$hitNear$1(this, m463headH91voCI, nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2, m460distanceInMinimumTouchTargettz77jQw2, 0));
            return;
        }
        m468speculativeHitJHbHoSQ(m463headH91voCI, nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2, m460distanceInMinimumTouchTargettz77jQw2);
    }

    /* renamed from: hitTestChild-YqVAtuI */
    public void mo439hitTestChildYqVAtuI(NodeCoordinator$Companion$SemanticsSource$1 nodeCoordinator$Companion$SemanticsSource$1, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.m465hitTestYqVAtuI(nodeCoordinator$Companion$SemanticsSource$1, nodeCoordinator.m461fromParentPosition8S9VItk(j, true), hitTestResult, z, z2);
        }
    }

    public final void invalidateLayer() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            nodeCoordinator.invalidateLayer();
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean isAttached() {
        return getTail().isAttached;
    }

    public final boolean isTransparent() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            return nodeCoordinator.isTransparent();
        }
        return false;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return (this.layer == null || this.released || !this.layoutNode.isAttached()) ? false : true;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z) {
        if (!getTail().isAttached) {
            TsUtil.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!layoutCoordinates.isAttached()) {
            TsUtil.throwIllegalStateException("LayoutCoordinates " + layoutCoordinates + " is not attached!");
            throw null;
        }
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui_release();
        NodeCoordinator findCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        MutableRect mutableRect = this._rectCache;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            mutableRect.left = 0.0f;
            mutableRect.top = 0.0f;
            mutableRect.right = 0.0f;
            mutableRect.bottom = 0.0f;
            this._rectCache = mutableRect;
        }
        mutableRect.left = 0.0f;
        mutableRect.top = 0.0f;
        mutableRect.right = (int) (layoutCoordinates.mo420getSizeYbymL2g() >> 32);
        mutableRect.bottom = (int) (layoutCoordinates.mo420getSizeYbymL2g() & 4294967295L);
        while (coordinator != findCommonAncestor$ui_release) {
            coordinator.rectInParent$ui_release(mutableRect, z, false);
            if (mutableRect.isEmpty()) {
                return Rect.Zero;
            }
            coordinator = coordinator.wrappedBy;
            Intrinsics.checkNotNull(coordinator);
        }
        ancestorToLocal(findCommonAncestor$ui_release, mutableRect, z);
        return new Rect(mutableRect.left, mutableRect.top, mutableRect.right, mutableRect.bottom);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-R5De75A */
    public final long mo421localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        return m466localPositionOfS_NoaFU(layoutCoordinates, j);
    }

    /* renamed from: localPositionOf-S_NoaFU, reason: not valid java name */
    public final long m466localPositionOfS_NoaFU(LayoutCoordinates layoutCoordinates, long j) {
        if (layoutCoordinates instanceof LookaheadLayoutCoordinates) {
            ((LookaheadLayoutCoordinates) layoutCoordinates).lookaheadDelegate.coordinator.onCoordinatesUsed$ui_release();
            return ((LookaheadLayoutCoordinates) layoutCoordinates).m432localPositionOfS_NoaFU(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui_release();
        NodeCoordinator findCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        while (coordinator != findCommonAncestor$ui_release) {
            j = coordinator.m469toParentPosition8S9VItk(j, true);
            coordinator = coordinator.wrappedBy;
            Intrinsics.checkNotNull(coordinator);
        }
        return m458ancestorToLocalS_NoaFU(findCommonAncestor$ui_release, j);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToRoot-MK-Hz9U */
    public final long mo422localToRootMKHz9U(long j) {
        if (!getTail().isAttached) {
            TsUtil.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        onCoordinatesUsed$ui_release();
        while (this != null) {
            j = this.m469toParentPosition8S9VItk(j, true);
            this = this.wrappedBy;
        }
        return j;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToWindow-MK-Hz9U */
    public final long mo423localToWindowMKHz9U(long j) {
        long mo422localToRootMKHz9U = mo422localToRootMKHz9U(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode);
        androidComposeView.recalculateWindowPosition();
        return Matrix.m341mapMKHz9U(mo422localToRootMKHz9U, androidComposeView.viewToWindowMatrix);
    }

    public final void onCoordinatesUsed$ui_release() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.layoutNode.layoutDelegate;
        int i = layoutNodeLayoutDelegate.layoutNode.layoutDelegate.layoutState;
        if (i == 3 || i == 4) {
            if (layoutNodeLayoutDelegate.measurePassDelegate.layingOutChildren) {
                layoutNodeLayoutDelegate.setCoordinatesAccessedDuringPlacement(true);
            } else {
                layoutNodeLayoutDelegate.setCoordinatesAccessedDuringModifierPlacement(true);
            }
        }
        if (i == 4) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
            if (lookaheadPassDelegate == null || !lookaheadPassDelegate.layingOutChildren) {
                layoutNodeLayoutDelegate.setLookaheadCoordinatesAccessedDuringModifierPlacement(true);
            } else {
                layoutNodeLayoutDelegate.setLookaheadCoordinatesAccessedDuringPlacement(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void onMeasured() {
        Modifier.Node node;
        Modifier.Node headNode = headNode(NodeKindKt.m473getIncludeSelfInTraversalH91voCI(128));
        if (headNode == null || (headNode.node.aggregateChildKindSet & 128) == 0) {
            return;
        }
        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            boolean m473getIncludeSelfInTraversalH91voCI = NodeKindKt.m473getIncludeSelfInTraversalH91voCI(128);
            if (m473getIncludeSelfInTraversalH91voCI) {
                node = getTail();
            } else {
                node = getTail().parent;
                if (node == null) {
                }
            }
            for (Modifier.Node headNode2 = headNode(m473getIncludeSelfInTraversalH91voCI); headNode2 != null; headNode2 = headNode2.child) {
                if ((headNode2.aggregateChildKindSet & 128) == 0) {
                    break;
                }
                if ((headNode2.kindSet & 128) != 0) {
                    ?? r8 = 0;
                    DelegatingNode delegatingNode = headNode2;
                    while (delegatingNode != 0) {
                        if (delegatingNode instanceof LayoutAwareModifierNode) {
                            ((LayoutAwareModifierNode) delegatingNode).mo45onRemeasuredozmzZPI(this.measuredSize);
                        } else if ((delegatingNode.kindSet & 128) != 0 && (delegatingNode instanceof DelegatingNode)) {
                            Modifier.Node node2 = delegatingNode.delegate;
                            int i = 0;
                            delegatingNode = delegatingNode;
                            r8 = r8;
                            while (node2 != null) {
                                if ((node2.kindSet & 128) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
                                        delegatingNode = node2;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (delegatingNode != 0) {
                                            r8.add(delegatingNode);
                                            delegatingNode = 0;
                                        }
                                        r8.add(node2);
                                    }
                                }
                                node2 = node2.child;
                                delegatingNode = delegatingNode;
                                r8 = r8;
                            }
                            if (i == 1) {
                            }
                        }
                        delegatingNode = Snake.access$pop(r8);
                    }
                }
                if (headNode2 == node) {
                    break;
                }
            }
        } finally {
            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void onPlaced() {
        boolean m473getIncludeSelfInTraversalH91voCI = NodeKindKt.m473getIncludeSelfInTraversalH91voCI(128);
        Modifier.Node tail = getTail();
        if (!m473getIncludeSelfInTraversalH91voCI && (tail = tail.parent) == null) {
            return;
        }
        for (Modifier.Node headNode = headNode(m473getIncludeSelfInTraversalH91voCI); headNode != null && (headNode.aggregateChildKindSet & 128) != 0; headNode = headNode.child) {
            if ((headNode.kindSet & 128) != 0) {
                DelegatingNode delegatingNode = headNode;
                ?? r5 = 0;
                while (delegatingNode != 0) {
                    if (delegatingNode instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) delegatingNode).onPlaced(this);
                    } else if ((delegatingNode.kindSet & 128) != 0 && (delegatingNode instanceof DelegatingNode)) {
                        Modifier.Node node = delegatingNode.delegate;
                        int i = 0;
                        delegatingNode = delegatingNode;
                        r5 = r5;
                        while (node != null) {
                            if ((node.kindSet & 128) != 0) {
                                i++;
                                r5 = r5;
                                if (i == 1) {
                                    delegatingNode = node;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (delegatingNode != 0) {
                                        r5.add(delegatingNode);
                                        delegatingNode = 0;
                                    }
                                    r5.add(node);
                                }
                            }
                            node = node.child;
                            delegatingNode = delegatingNode;
                            r5 = r5;
                        }
                        if (i == 1) {
                        }
                    }
                    delegatingNode = Snake.access$pop(r5);
                }
            }
            if (headNode == tail) {
                return;
            }
        }
    }

    public abstract void performDraw(Canvas canvas, GraphicsLayer graphicsLayer);

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    public abstract void mo433placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer);

    /* renamed from: placeSelf-MLgxB_4, reason: not valid java name */
    public final void m467placeSelfMLgxB_4(long j, float f, Function1 function1, GraphicsLayer graphicsLayer) {
        LayoutNode layoutNode = this.layoutNode;
        if (graphicsLayer == null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                updateLayerBlock(null, false);
            }
            updateLayerBlock(function1, false);
        } else {
            if (function1 != null) {
                TsUtil.throwIllegalArgumentException("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.explicitLayer != graphicsLayer) {
                this.explicitLayer = null;
                updateLayerBlock(null, false);
                this.explicitLayer = graphicsLayer;
            }
            if (this.layer == null) {
                AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode);
                NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = this.drawBlock;
                Handshake$peerCertificates$2 handshake$peerCertificates$2 = this.invalidateParentLayer;
                OwnedLayer createLayer = androidComposeView.createLayer(nodeCoordinator$drawBlock$1, handshake$peerCertificates$2, graphicsLayer);
                createLayer.mo478resizeozmzZPI(this.measuredSize);
                createLayer.mo477movegyyYBs(j);
                this.layer = createLayer;
                layoutNode.innerLayerCoordinatorIsDirty = true;
                handshake$peerCertificates$2.invoke();
            }
        }
        if (!IntOffset.m578equalsimpl0(this.position, j)) {
            this.position = j;
            layoutNode.layoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.mo477movegyyYBs(j);
            } else {
                NodeCoordinator nodeCoordinator = this.wrappedBy;
                if (nodeCoordinator != null) {
                    nodeCoordinator.invalidateLayer();
                }
            }
            LookaheadCapablePlaceable.invalidateAlignmentLinesFromPositionChange(this);
            AndroidComposeView androidComposeView2 = layoutNode.owner;
            if (androidComposeView2 != null) {
                androidComposeView2.onLayoutChange(layoutNode);
            }
        }
        this.zIndex = f;
        if (this.isPlacingForAlignment) {
            return;
        }
        captureRulers(new PlaceableResult(getMeasureResult$ui_release(), this));
    }

    public final void rectInParent$ui_release(MutableRect mutableRect, boolean z, boolean z2) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            if (this.isClipping) {
                if (z2) {
                    long m462getMinimumTouchTargetSizeNHjbRc = m462getMinimumTouchTargetSizeNHjbRc();
                    float m294getWidthimpl = Size.m294getWidthimpl(m462getMinimumTouchTargetSizeNHjbRc) / 2.0f;
                    float m292getHeightimpl = Size.m292getHeightimpl(m462getMinimumTouchTargetSizeNHjbRc) / 2.0f;
                    long j = this.measuredSize;
                    mutableRect.intersect(-m294getWidthimpl, -m292getHeightimpl, ((int) (j >> 32)) + m294getWidthimpl, ((int) (j & 4294967295L)) + m292getHeightimpl);
                } else if (z) {
                    long j2 = this.measuredSize;
                    mutableRect.intersect(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (mutableRect.isEmpty()) {
                    return;
                }
            }
            ownedLayer.mapBounds(mutableRect, false);
        }
        long j3 = this.position;
        float f = (int) (j3 >> 32);
        mutableRect.left += f;
        mutableRect.right += f;
        float f2 = (int) (j3 & 4294967295L);
        mutableRect.top += f2;
        mutableRect.bottom += f2;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void replace$ui_release() {
        GraphicsLayer graphicsLayer = this.explicitLayer;
        if (graphicsLayer != null) {
            mo433placeAtf8xVGno(this.position, this.zIndex, graphicsLayer);
        } else {
            mo419placeAtf8xVGno(this.position, this.zIndex, this.layerBlock);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: screenToLocal-MK-Hz9U */
    public final long mo424screenToLocalMKHz9U(long j) {
        if (getTail().isAttached) {
            return m466localPositionOfS_NoaFU(LayoutIdKt.findRootCoordinates(this), ((AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode)).m489screenToLocalMKHz9U(j));
        }
        TsUtil.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final void setMeasureResult$ui_release(MeasureResult measureResult) {
        NodeCoordinator nodeCoordinator;
        MeasureResult measureResult2 = this._measureResult;
        if (measureResult != measureResult2) {
            this._measureResult = measureResult;
            LayoutNode layoutNode = this.layoutNode;
            if (measureResult2 == null || measureResult.getWidth() != measureResult2.getWidth() || measureResult.getHeight() != measureResult2.getHeight()) {
                int width = measureResult.getWidth();
                int height = measureResult.getHeight();
                OwnedLayer ownedLayer = this.layer;
                if (ownedLayer != null) {
                    ownedLayer.mo478resizeozmzZPI(IntSizeKt.IntSize(width, height));
                } else if (layoutNode.isPlaced() && (nodeCoordinator = this.wrappedBy) != null) {
                    nodeCoordinator.invalidateLayer();
                }
                m434setMeasuredSizeozmzZPI(IntSizeKt.IntSize(width, height));
                if (this.layerBlock != null) {
                    updateLayerParameters(false);
                }
                boolean m473getIncludeSelfInTraversalH91voCI = NodeKindKt.m473getIncludeSelfInTraversalH91voCI(4);
                Modifier.Node tail = getTail();
                if (m473getIncludeSelfInTraversalH91voCI || (tail = tail.parent) != null) {
                    for (Modifier.Node headNode = headNode(m473getIncludeSelfInTraversalH91voCI); headNode != null && (headNode.aggregateChildKindSet & 4) != 0; headNode = headNode.child) {
                        if ((headNode.kindSet & 4) != 0) {
                            DelegatingNode delegatingNode = headNode;
                            ?? r7 = 0;
                            while (delegatingNode != 0) {
                                if (delegatingNode instanceof DrawModifierNode) {
                                    ((DrawModifierNode) delegatingNode).onMeasureResultChanged();
                                } else if ((delegatingNode.kindSet & 4) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                    Modifier.Node node = delegatingNode.delegate;
                                    int i = 0;
                                    delegatingNode = delegatingNode;
                                    r7 = r7;
                                    while (node != null) {
                                        if ((node.kindSet & 4) != 0) {
                                            i++;
                                            r7 = r7;
                                            if (i == 1) {
                                                delegatingNode = node;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (delegatingNode != 0) {
                                                    r7.add(delegatingNode);
                                                    delegatingNode = 0;
                                                }
                                                r7.add(node);
                                            }
                                        }
                                        node = node.child;
                                        delegatingNode = delegatingNode;
                                        r7 = r7;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                delegatingNode = Snake.access$pop(r7);
                            }
                        }
                        if (headNode == tail) {
                            break;
                        }
                    }
                }
                AndroidComposeView androidComposeView = layoutNode.owner;
                if (androidComposeView != null) {
                    androidComposeView.onLayoutChange(layoutNode);
                }
            }
            LinkedHashMap linkedHashMap = this.oldAlignmentLines;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && measureResult.getAlignmentLines().isEmpty()) || Intrinsics.areEqual(measureResult.getAlignmentLines(), this.oldAlignmentLines)) {
                return;
            }
            layoutNode.layoutDelegate.measurePassDelegate.alignmentLines.onAlignmentsChanged();
            LinkedHashMap linkedHashMap2 = this.oldAlignmentLines;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(measureResult.getAlignmentLines());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [androidx.compose.runtime.collection.MutableVector] */
    /* renamed from: speculativeHit-JHbHoSQ, reason: not valid java name */
    public final void m468speculativeHitJHbHoSQ(Modifier.Node node, NodeCoordinator$Companion$SemanticsSource$1 nodeCoordinator$Companion$SemanticsSource$1, long j, HitTestResult hitTestResult, boolean z, boolean z2, float f) {
        int i;
        if (node == null) {
            mo439hitTestChildYqVAtuI(nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2);
            return;
        }
        switch (nodeCoordinator$Companion$SemanticsSource$1.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                i = 0;
                break;
            default:
                ?? r2 = 0;
                DelegatingNode delegatingNode = node;
                while (true) {
                    i = 0;
                    if (delegatingNode == 0) {
                        break;
                    } else {
                        if (delegatingNode instanceof PointerInputModifierNode) {
                            if (((PointerInputModifierNode) delegatingNode).interceptOutOfBoundsChildEvents()) {
                                i = 1;
                                break;
                            }
                        } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                            Modifier.Node node2 = delegatingNode.delegate;
                            delegatingNode = delegatingNode;
                            r2 = r2;
                            while (node2 != null) {
                                if ((node2.kindSet & 16) != 0) {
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
                break;
        }
        if (i == 0) {
            m468speculativeHitJHbHoSQ(Snake.m480access$nextUntilhw7D004(node, nodeCoordinator$Companion$SemanticsSource$1.m472entityTypeOLwlOKw()), nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2, f);
            return;
        }
        NodeCoordinator$hitNear$1 nodeCoordinator$hitNear$1 = new NodeCoordinator$hitNear$1(this, node, nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z, z2, f, 1);
        if (hitTestResult.hitDepth == CollectionsKt__CollectionsKt.getLastIndex(hitTestResult)) {
            hitTestResult.hitInMinimumTouchTarget(node, f, z2, nodeCoordinator$hitNear$1);
            if (hitTestResult.hitDepth + 1 == CollectionsKt__CollectionsKt.getLastIndex(hitTestResult)) {
                hitTestResult.resizeToHitDepth();
                return;
            }
            return;
        }
        long m438findBestHitDistanceptXAw2c = hitTestResult.m438findBestHitDistanceptXAw2c();
        int i2 = hitTestResult.hitDepth;
        hitTestResult.hitDepth = CollectionsKt__CollectionsKt.getLastIndex(hitTestResult);
        hitTestResult.hitInMinimumTouchTarget(node, f, z2, nodeCoordinator$hitNear$1);
        if (hitTestResult.hitDepth + 1 < CollectionsKt__CollectionsKt.getLastIndex(hitTestResult) && Snake.m481compareToS_HNhKs(m438findBestHitDistanceptXAw2c, hitTestResult.m438findBestHitDistanceptXAw2c()) > 0) {
            int i3 = hitTestResult.hitDepth + 1;
            int i4 = i2 + 1;
            Object[] objArr = hitTestResult.values;
            ArraysKt.copyInto(i4, i3, hitTestResult.size, objArr, objArr);
            long[] jArr = hitTestResult.distanceFromEdgeAndInLayer;
            System.arraycopy(jArr, i3, jArr, i4, hitTestResult.size - i3);
            hitTestResult.hitDepth = ((hitTestResult.size + i2) - hitTestResult.hitDepth) - 1;
        }
        hitTestResult.resizeToHitDepth();
        hitTestResult.hitDepth = i2;
    }

    /* renamed from: toParentPosition-8S9VItk, reason: not valid java name */
    public final long m469toParentPosition8S9VItk(long j, boolean z) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            j = ownedLayer.mo476mapOffset8S9VItk(j, false);
        }
        if (!z && this.isPlacedUnderMotionFrameOfReference) {
            return j;
        }
        long j2 = this.position;
        return TsUtil.Offset(Offset.m281getXimpl(j) + ((int) (j2 >> 32)), Offset.m282getYimpl(j) + ((int) (4294967295L & j2)));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformFrom-EL8BTi8 */
    public final void mo425transformFromEL8BTi8(LayoutCoordinates layoutCoordinates, float[] fArr) {
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui_release();
        NodeCoordinator findCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        Matrix.m343resetimpl(fArr);
        coordinator.m471transformToAncestorEL8BTi8(findCommonAncestor$ui_release, fArr);
        m470transformFromAncestorEL8BTi8(findCommonAncestor$ui_release, fArr);
    }

    /* renamed from: transformFromAncestor-EL8BTi8, reason: not valid java name */
    public final void m470transformFromAncestorEL8BTi8(NodeCoordinator nodeCoordinator, float[] fArr) {
        if (Intrinsics.areEqual(nodeCoordinator, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        Intrinsics.checkNotNull(nodeCoordinator2);
        nodeCoordinator2.m470transformFromAncestorEL8BTi8(nodeCoordinator, fArr);
        if (!IntOffset.m578equalsimpl0(this.position, 0L)) {
            float[] fArr2 = tmpMatrix;
            Matrix.m343resetimpl(fArr2);
            long j = this.position;
            Matrix.m347translateimpl(-((int) (j >> 32)), -((int) (j & 4294967295L)), 0.0f, fArr2);
            Matrix.m346timesAssign58bKbWc(fArr, fArr2);
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo474inverseTransform58bKbWc(fArr);
        }
    }

    /* renamed from: transformToAncestor-EL8BTi8, reason: not valid java name */
    public final void m471transformToAncestorEL8BTi8(NodeCoordinator nodeCoordinator, float[] fArr) {
        while (!this.equals(nodeCoordinator)) {
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.mo479transform58bKbWc(fArr);
            }
            if (!IntOffset.m578equalsimpl0(this.position, 0L)) {
                float[] fArr2 = tmpMatrix;
                Matrix.m343resetimpl(fArr2);
                Matrix.m347translateimpl((int) (r0 >> 32), (int) (r0 & 4294967295L), 0.0f, fArr2);
                Matrix.m346timesAssign58bKbWc(fArr, fArr2);
            }
            this = this.wrappedBy;
            Intrinsics.checkNotNull(this);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformToScreen-58bKbWc */
    public final void mo426transformToScreen58bKbWc(float[] fArr) {
        Owner requireOwner = LayoutNodeKt.requireOwner(this.layoutNode);
        m471transformToAncestorEL8BTi8(toCoordinator(LayoutIdKt.findRootCoordinates(this)), fArr);
        AndroidComposeView androidComposeView = (AndroidComposeView) requireOwner;
        androidComposeView.recalculateWindowPosition();
        Matrix.m346timesAssign58bKbWc(fArr, androidComposeView.viewToWindowMatrix);
        float m281getXimpl = Offset.m281getXimpl(androidComposeView.windowPosition);
        float m282getYimpl = Offset.m282getYimpl(androidComposeView.windowPosition);
        float[] fArr2 = androidComposeView.tmpMatrix;
        Matrix.m343resetimpl(fArr2);
        Matrix.m347translateimpl(m281getXimpl, m282getYimpl, 0.0f, fArr2);
        float m497dotp89u6pk = InvertMatrixKt.m497dotp89u6pk(0, 0, fArr2, fArr);
        float m497dotp89u6pk2 = InvertMatrixKt.m497dotp89u6pk(0, 1, fArr2, fArr);
        float m497dotp89u6pk3 = InvertMatrixKt.m497dotp89u6pk(0, 2, fArr2, fArr);
        float m497dotp89u6pk4 = InvertMatrixKt.m497dotp89u6pk(0, 3, fArr2, fArr);
        float m497dotp89u6pk5 = InvertMatrixKt.m497dotp89u6pk(1, 0, fArr2, fArr);
        float m497dotp89u6pk6 = InvertMatrixKt.m497dotp89u6pk(1, 1, fArr2, fArr);
        float m497dotp89u6pk7 = InvertMatrixKt.m497dotp89u6pk(1, 2, fArr2, fArr);
        float m497dotp89u6pk8 = InvertMatrixKt.m497dotp89u6pk(1, 3, fArr2, fArr);
        float m497dotp89u6pk9 = InvertMatrixKt.m497dotp89u6pk(2, 0, fArr2, fArr);
        float m497dotp89u6pk10 = InvertMatrixKt.m497dotp89u6pk(2, 1, fArr2, fArr);
        float m497dotp89u6pk11 = InvertMatrixKt.m497dotp89u6pk(2, 2, fArr2, fArr);
        float m497dotp89u6pk12 = InvertMatrixKt.m497dotp89u6pk(2, 3, fArr2, fArr);
        float m497dotp89u6pk13 = InvertMatrixKt.m497dotp89u6pk(3, 0, fArr2, fArr);
        float m497dotp89u6pk14 = InvertMatrixKt.m497dotp89u6pk(3, 1, fArr2, fArr);
        float m497dotp89u6pk15 = InvertMatrixKt.m497dotp89u6pk(3, 2, fArr2, fArr);
        float m497dotp89u6pk16 = InvertMatrixKt.m497dotp89u6pk(3, 3, fArr2, fArr);
        fArr[0] = m497dotp89u6pk;
        fArr[1] = m497dotp89u6pk2;
        fArr[2] = m497dotp89u6pk3;
        fArr[3] = m497dotp89u6pk4;
        fArr[4] = m497dotp89u6pk5;
        fArr[5] = m497dotp89u6pk6;
        fArr[6] = m497dotp89u6pk7;
        fArr[7] = m497dotp89u6pk8;
        fArr[8] = m497dotp89u6pk9;
        fArr[9] = m497dotp89u6pk10;
        fArr[10] = m497dotp89u6pk11;
        fArr[11] = m497dotp89u6pk12;
        fArr[12] = m497dotp89u6pk13;
        fArr[13] = m497dotp89u6pk14;
        fArr[14] = m497dotp89u6pk15;
        fArr[15] = m497dotp89u6pk16;
    }

    public final void updateLayerBlock(Function1 function1, boolean z) {
        AndroidComposeView androidComposeView;
        if (!(function1 == null || this.explicitLayer == null)) {
            TsUtil.throwIllegalArgumentException("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        LayoutNode layoutNode = this.layoutNode;
        boolean z2 = (!z && this.layerBlock == function1 && Intrinsics.areEqual(this.layerDensity, layoutNode.density) && this.layerLayoutDirection == layoutNode.layoutDirection) ? false : true;
        this.layerDensity = layoutNode.density;
        this.layerLayoutDirection = layoutNode.layoutDirection;
        boolean isAttached = layoutNode.isAttached();
        Handshake$peerCertificates$2 handshake$peerCertificates$2 = this.invalidateParentLayer;
        if (!isAttached || function1 == null) {
            this.layerBlock = null;
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.destroy();
                layoutNode.innerLayerCoordinatorIsDirty = true;
                handshake$peerCertificates$2.invoke();
                if (getTail().isAttached && (androidComposeView = layoutNode.owner) != null) {
                    androidComposeView.onLayoutChange(layoutNode);
                }
            }
            this.layer = null;
            this.lastLayerDrawingWasSkipped = false;
            return;
        }
        this.layerBlock = function1;
        if (this.layer != null) {
            if (z2) {
                updateLayerParameters(true);
                return;
            }
            return;
        }
        OwnedLayer createLayer = ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).createLayer(this.drawBlock, handshake$peerCertificates$2, null);
        createLayer.mo478resizeozmzZPI(this.measuredSize);
        createLayer.mo477movegyyYBs(this.position);
        this.layer = createLayer;
        updateLayerParameters(true);
        layoutNode.innerLayerCoordinatorIsDirty = true;
        handshake$peerCertificates$2.invoke();
    }

    public final void updateLayerParameters(boolean z) {
        AndroidComposeView androidComposeView;
        if (this.explicitLayer != null) {
            return;
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer == null) {
            if (this.layerBlock == null) {
                return;
            }
            TsUtil.throwIllegalStateException("null layer with a non-null layerBlock");
            throw null;
        }
        Function1 function1 = this.layerBlock;
        if (function1 == null) {
            TsUtil.throwIllegalStateExceptionForNullCheck("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = graphicsLayerScope;
        reusableGraphicsLayerScope.setScaleX(1.0f);
        reusableGraphicsLayerScope.setScaleY(1.0f);
        reusableGraphicsLayerScope.setAlpha(1.0f);
        reusableGraphicsLayerScope.setTranslationX(0.0f);
        reusableGraphicsLayerScope.setTranslationY(0.0f);
        reusableGraphicsLayerScope.setShadowElevation(0.0f);
        long j = GraphicsLayerScopeKt.DefaultShadowColor;
        reusableGraphicsLayerScope.m349setAmbientShadowColor8_81llA(j);
        reusableGraphicsLayerScope.m351setSpotShadowColor8_81llA(j);
        if (reusableGraphicsLayerScope.rotationX != 0.0f) {
            reusableGraphicsLayerScope.mutatedFields |= 256;
            reusableGraphicsLayerScope.rotationX = 0.0f;
        }
        if (reusableGraphicsLayerScope.rotationY != 0.0f) {
            reusableGraphicsLayerScope.mutatedFields |= 512;
            reusableGraphicsLayerScope.rotationY = 0.0f;
        }
        reusableGraphicsLayerScope.setRotationZ(0.0f);
        if (reusableGraphicsLayerScope.cameraDistance != 8.0f) {
            reusableGraphicsLayerScope.mutatedFields |= 2048;
            reusableGraphicsLayerScope.cameraDistance = 8.0f;
        }
        reusableGraphicsLayerScope.m352setTransformOrigin__ExYCQ(TransformOrigin.Center);
        reusableGraphicsLayerScope.setShape(ColorKt.RectangleShape);
        reusableGraphicsLayerScope.setClip(false);
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            reusableGraphicsLayerScope.mutatedFields |= 131072;
        }
        reusableGraphicsLayerScope.m350setCompositingStrategyaDBOjCE(0);
        reusableGraphicsLayerScope.size = 9205357640488583168L;
        reusableGraphicsLayerScope.outline = null;
        reusableGraphicsLayerScope.mutatedFields = 0;
        LayoutNode layoutNode = this.layoutNode;
        reusableGraphicsLayerScope.graphicsDensity = layoutNode.density;
        reusableGraphicsLayerScope.layoutDirection = layoutNode.layoutDirection;
        reusableGraphicsLayerScope.size = IntSizeKt.m587toSizeozmzZPI(this.measuredSize);
        ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).getSnapshotObserver().observeReads$ui_release(this, OwnerSnapshotObserver$onCommitAffectingLayout$1.INSTANCE$4, new Handshake$peerCertificates$2(6, function1));
        LayerPositionalProperties layerPositionalProperties = this.layerPositionalProperties;
        if (layerPositionalProperties == null) {
            layerPositionalProperties = new LayerPositionalProperties();
            this.layerPositionalProperties = layerPositionalProperties;
        }
        layerPositionalProperties.scaleX = reusableGraphicsLayerScope.scaleX;
        layerPositionalProperties.scaleY = reusableGraphicsLayerScope.scaleY;
        layerPositionalProperties.translationX = reusableGraphicsLayerScope.translationX;
        layerPositionalProperties.translationY = reusableGraphicsLayerScope.translationY;
        layerPositionalProperties.rotationX = reusableGraphicsLayerScope.rotationX;
        layerPositionalProperties.rotationY = reusableGraphicsLayerScope.rotationY;
        layerPositionalProperties.rotationZ = reusableGraphicsLayerScope.rotationZ;
        layerPositionalProperties.cameraDistance = reusableGraphicsLayerScope.cameraDistance;
        layerPositionalProperties.transformOrigin = reusableGraphicsLayerScope.transformOrigin;
        ownedLayer.updateLayerProperties(reusableGraphicsLayerScope);
        this.isClipping = reusableGraphicsLayerScope.clip;
        this.lastLayerAlpha = reusableGraphicsLayerScope.alpha;
        if (!z || (androidComposeView = layoutNode.owner) == null) {
            return;
        }
        androidComposeView.onLayoutChange(layoutNode);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: windowToLocal-MK-Hz9U */
    public final long mo427windowToLocalMKHz9U(long j) {
        if (!getTail().isAttached) {
            TsUtil.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        LayoutCoordinates findRootCoordinates = LayoutIdKt.findRootCoordinates(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode);
        androidComposeView.recalculateWindowPosition();
        return m466localPositionOfS_NoaFU(findRootCoordinates, Offset.m284minusMKHz9U(Matrix.m341mapMKHz9U(j, androidComposeView.windowToViewMatrix), findRootCoordinates.mo422localToRootMKHz9U(0L)));
    }
}
