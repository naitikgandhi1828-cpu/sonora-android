package androidx.compose.ui.layout;

import android.view.ViewGroup;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.Wrapper_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState implements ComposeNodeLifecycleCallback {
    public CompositionContext compositionContext;
    public int currentIndex;
    public int currentPostLookaheadIndex;
    public int precomposedCount;
    public int reusableCount;
    public final LayoutNode root;
    public SubcomposeSlotReusePolicy slotReusePolicy;
    public final HashMap nodeToNodeState = new HashMap();
    public final HashMap slotIdToNode = new HashMap();
    public final Scope scope = new Scope();
    public final PostLookaheadMeasureScopeImpl postLookaheadMeasureScope = new PostLookaheadMeasureScopeImpl();
    public final HashMap precomposeMap = new HashMap();
    public final SubcomposeSlotReusePolicy.SlotIdsSet reusableSlotIdsSet = new SubcomposeSlotReusePolicy.SlotIdsSet();
    public final LinkedHashMap postLookaheadPrecomposeSlotHandleMap = new LinkedHashMap();
    public final MutableVector postLookaheadComposedSlotIds = new MutableVector(new Object[16]);
    public final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public final class NodeState {
        public ParcelableSnapshotMutableState activeState;
        public CompositionImpl composition;
        public Function2 content;
        public boolean forceRecompose;
        public boolean forceReuse;
        public Object slotId;
    }

    public final class PostLookaheadMeasureScopeImpl implements SubcomposeMeasureScope, MeasureScope {
        public final /* synthetic */ Scope $$delegate_0;

        public PostLookaheadMeasureScopeImpl() {
            this.$$delegate_0 = LayoutNodeSubcompositionsState.this.scope;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.$$delegate_0.density;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.$$delegate_0.fontScale;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final LayoutDirection getLayoutDirection() {
            return this.$$delegate_0.layoutDirection;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean isLookingAhead() {
            return this.$$delegate_0.isLookingAhead();
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult layout(int i, int i2, Map map, Function1 function1) {
            return this.$$delegate_0.layout(i, i2, map, function1);
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult layout$1(int i, int i2, Map map, Function1 function1) {
            return this.$$delegate_0.layout(i, i2, map, function1);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx-0680j_4 */
        public final int mo53roundToPx0680j_4(float f) {
            return this.$$delegate_0.mo53roundToPx0680j_4(f);
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List subcompose(Object obj, Function2 function2) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.slotIdToNode.get(obj);
            List childMeasurables$ui_release = layoutNode != null ? layoutNode.getChildMeasurables$ui_release() : null;
            if (childMeasurables$ui_release != null) {
                return childMeasurables$ui_release;
            }
            MutableVector mutableVector = layoutNodeSubcompositionsState.postLookaheadComposedSlotIds;
            int i = mutableVector.size;
            int i2 = layoutNodeSubcompositionsState.currentPostLookaheadIndex;
            if (i < i2) {
                throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
            }
            if (i == i2) {
                mutableVector.add(obj);
            } else {
                Object[] objArr = mutableVector.content;
                Object obj2 = objArr[i2];
                objArr[i2] = obj;
            }
            layoutNodeSubcompositionsState.currentPostLookaheadIndex++;
            HashMap hashMap = layoutNodeSubcompositionsState.precomposeMap;
            if (!hashMap.containsKey(obj)) {
                layoutNodeSubcompositionsState.postLookaheadPrecomposeSlotHandleMap.put(obj, layoutNodeSubcompositionsState.precompose(obj, function2));
                LayoutNode layoutNode2 = layoutNodeSubcompositionsState.root;
                if (layoutNode2.layoutDelegate.layoutState == 3) {
                    layoutNode2.requestLookaheadRelayout$ui_release(true);
                } else {
                    LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode2, true, 6);
                }
            }
            LayoutNode layoutNode3 = (LayoutNode) hashMap.get(obj);
            if (layoutNode3 == null) {
                return EmptyList.INSTANCE;
            }
            List childDelegates$ui_release = layoutNode3.layoutDelegate.measurePassDelegate.getChildDelegates$ui_release();
            MutableVector.MutableVectorList mutableVectorList = (MutableVector.MutableVectorList) childDelegates$ui_release;
            int i3 = mutableVectorList.vector.size;
            for (int i4 = 0; i4 < i3; i4++) {
                LayoutNodeLayoutDelegate.this.detachedFromParentLookaheadPass = true;
            }
            return childDelegates$ui_release;
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-GaN1DYA */
        public final float mo54toDpGaN1DYA(long j) {
            return this.$$delegate_0.mo54toDpGaN1DYA(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public final float mo56toDpu2uoSUM(int i) {
            return this.$$delegate_0.mo56toDpu2uoSUM(i);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDpSize-k-rfVVM */
        public final long mo57toDpSizekrfVVM(long j) {
            return this.$$delegate_0.mo57toDpSizekrfVVM(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx--R2X_6o */
        public final float mo58toPxR2X_6o(long j) {
            return this.$$delegate_0.mo58toPxR2X_6o(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx-0680j_4 */
        public final float mo59toPx0680j_4(float f) {
            return this.$$delegate_0.getDensity() * f;
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSize-XkaWNTQ */
        public final long mo60toSizeXkaWNTQ(long j) {
            return this.$$delegate_0.mo60toSizeXkaWNTQ(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-0xMU5do */
        public final long mo61toSp0xMU5do(float f) {
            return this.$$delegate_0.mo61toSp0xMU5do(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-kPz2Gy4 */
        public final long mo62toSpkPz2Gy4(float f) {
            return this.$$delegate_0.mo62toSpkPz2Gy4(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public final float mo55toDpu2uoSUM(float f) {
            return f / this.$$delegate_0.getDensity();
        }
    }

    public final class Scope implements SubcomposeMeasureScope {
        public float density;
        public float fontScale;
        public LayoutDirection layoutDirection = LayoutDirection.Rtl;

        public Scope() {
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.fontScale;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean isLookingAhead() {
            int i = LayoutNodeSubcompositionsState.this.root.layoutDelegate.layoutState;
            return i == 4 || i == 2;
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult layout(final int i, final int i2, final Map map, final Function1 function1) {
            if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope$layout$1
                    @Override // androidx.compose.ui.layout.MeasureResult
                    public final Map getAlignmentLines() {
                        return map;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    public final int getHeight() {
                        return i2;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    public final Function1 getRulers() {
                        return null;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    public final int getWidth() {
                        return i;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    public final void placeChildren() {
                        InnerNodeCoordinator.LookaheadDelegateImpl lookaheadDelegateImpl;
                        boolean isLookingAhead = this.isLookingAhead();
                        Function1 function12 = function1;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = layoutNodeSubcompositionsState;
                        if (!isLookingAhead || (lookaheadDelegateImpl = ((InnerNodeCoordinator) layoutNodeSubcompositionsState2.root.nodes.innerCoordinator).lookaheadDelegate) == null) {
                            function12.invoke(((InnerNodeCoordinator) layoutNodeSubcompositionsState2.root.nodes.innerCoordinator).placementScope);
                        } else {
                            function12.invoke(lookaheadDelegateImpl.placementScope);
                        }
                    }
                };
            }
            TsUtil.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
            throw null;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List subcompose(Object obj, Function2 function2) {
            LayoutNode layoutNode;
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            layoutNodeSubcompositionsState.makeSureStateIsConsistent();
            LayoutNode layoutNode2 = layoutNodeSubcompositionsState.root;
            int i = layoutNode2.layoutDelegate.layoutState;
            if (!(i == 1 || i == 3 || i == 2 || i == 4)) {
                TsUtil.throwIllegalStateException("subcompose can only be used inside the measure or layout blocks");
                throw null;
            }
            HashMap hashMap = layoutNodeSubcompositionsState.slotIdToNode;
            Object obj2 = hashMap.get(obj);
            Object obj3 = obj2;
            if (obj2 == null) {
                LayoutNode layoutNode3 = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.remove(obj);
                if (layoutNode3 != null) {
                    int i2 = layoutNodeSubcompositionsState.precomposedCount;
                    if (i2 <= 0) {
                        TsUtil.throwIllegalStateException("Check failed.");
                        throw null;
                    }
                    layoutNodeSubcompositionsState.precomposedCount = i2 - 1;
                    layoutNode = layoutNode3;
                } else {
                    LayoutNode takeNodeFromReusables = layoutNodeSubcompositionsState.takeNodeFromReusables(obj);
                    if (takeNodeFromReusables == null) {
                        int i3 = layoutNodeSubcompositionsState.currentIndex;
                        LayoutNode layoutNode4 = new LayoutNode(2, 0, true);
                        layoutNode2.ignoreRemeasureRequests = true;
                        layoutNode2.insertAt$ui_release(i3, layoutNode4);
                        layoutNode2.ignoreRemeasureRequests = false;
                        layoutNode = layoutNode4;
                    } else {
                        layoutNode = takeNodeFromReusables;
                    }
                }
                hashMap.put(obj, layoutNode);
                obj3 = layoutNode;
            }
            LayoutNode layoutNode5 = (LayoutNode) obj3;
            if (CollectionsKt.getOrNull(layoutNodeSubcompositionsState.currentIndex, layoutNode2.getFoldedChildren$ui_release()) != layoutNode5) {
                int indexOf = ((MutableVector.MutableVectorList) layoutNode2.getFoldedChildren$ui_release()).vector.indexOf(layoutNode5);
                int i4 = layoutNodeSubcompositionsState.currentIndex;
                if (indexOf < i4) {
                    throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
                }
                if (i4 != indexOf) {
                    layoutNode2.ignoreRemeasureRequests = true;
                    layoutNode2.move$ui_release(indexOf, i4, 1);
                    layoutNode2.ignoreRemeasureRequests = false;
                }
            }
            layoutNodeSubcompositionsState.currentIndex++;
            layoutNodeSubcompositionsState.subcompose(layoutNode5, obj, function2);
            return (i == 1 || i == 3) ? layoutNode5.getChildMeasurables$ui_release() : layoutNode5.getChildLookaheadMeasurables$ui_release();
        }
    }

    public LayoutNodeSubcompositionsState(LayoutNode layoutNode, SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.root = layoutNode;
        this.slotReusePolicy = subcomposeSlotReusePolicy;
    }

    public static CompositionImpl subcomposeInto(CompositionImpl compositionImpl, LayoutNode layoutNode, boolean z, CompositionContext compositionContext, ComposableLambdaImpl composableLambdaImpl) {
        if (compositionImpl == null || compositionImpl.disposed) {
            ViewGroup.LayoutParams layoutParams = Wrapper_androidKt.DefaultLayoutParams;
            compositionImpl = new CompositionImpl(compositionContext, new ImageLoader$Builder(layoutNode));
        }
        if (z) {
            ComposerImpl composerImpl = compositionImpl.composer;
            composerImpl.reusingGroup = 100;
            composerImpl.reusing = true;
            compositionImpl.composeInitial(composableLambdaImpl);
            if (composerImpl.isComposing || composerImpl.reusingGroup != 100) {
                AnchoredGroupPath.throwIllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            composerImpl.reusingGroup = -1;
            composerImpl.reusing = false;
        } else {
            compositionImpl.composeInitial(composableLambdaImpl);
        }
        return compositionImpl;
    }

    public final void disposeOrReuseStartingFromIndex(int i) {
        boolean z;
        boolean z2 = false;
        this.reusableCount = 0;
        int i2 = (((MutableVector.MutableVectorList) this.root.getFoldedChildren$ui_release()).vector.size - this.precomposedCount) - 1;
        if (i <= i2) {
            this.reusableSlotIdsSet.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object obj = this.nodeToNodeState.get((LayoutNode) ((MutableVector.MutableVectorList) this.root.getFoldedChildren$ui_release()).get(i3));
                    Intrinsics.checkNotNull(obj);
                    this.reusableSlotIdsSet.set.add(((NodeState) obj).slotId);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.slotReusePolicy.getSlotsToRetain(this.reusableSlotIdsSet);
            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
            z = false;
            while (i2 >= i) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((MutableVector.MutableVectorList) this.root.getFoldedChildren$ui_release()).get(i2);
                    Object obj2 = this.nodeToNodeState.get(layoutNode);
                    Intrinsics.checkNotNull(obj2);
                    NodeState nodeState = (NodeState) obj2;
                    Object obj3 = nodeState.slotId;
                    if (this.reusableSlotIdsSet.set.contains(obj3)) {
                        this.reusableCount++;
                        if (((Boolean) nodeState.activeState.getValue()).booleanValue()) {
                            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
                            layoutNodeLayoutDelegate.measurePassDelegate.measuredByParent = 3;
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
                            if (lookaheadPassDelegate != null) {
                                lookaheadPassDelegate.measuredByParent = 3;
                            }
                            nodeState.activeState.setValue(Boolean.FALSE);
                            z = true;
                        }
                    } else {
                        LayoutNode layoutNode2 = this.root;
                        layoutNode2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.remove(layoutNode);
                        CompositionImpl compositionImpl = nodeState.composition;
                        if (compositionImpl != null) {
                            compositionImpl.dispose();
                        }
                        this.root.removeAt$ui_release(i2, 1);
                        layoutNode2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.remove(obj3);
                    i2--;
                } catch (Throwable th) {
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
        } else {
            z = false;
        }
        if (z) {
            synchronized (SnapshotKt.lock) {
                MutableScatterSet mutableScatterSet = ((GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get()).modified;
                if (mutableScatterSet != null) {
                    if (mutableScatterSet.isNotEmpty()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE$1);
            }
        }
        makeSureStateIsConsistent();
    }

    public final void makeSureStateIsConsistent() {
        int i = ((MutableVector.MutableVectorList) this.root.getFoldedChildren$ui_release()).vector.size;
        HashMap hashMap = this.nodeToNodeState;
        if (hashMap.size() != i) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + hashMap.size() + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i - this.reusableCount) - this.precomposedCount < 0) {
            StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(i, "Incorrect state. Total children ", ". Reusable children ");
            m16m.append(this.reusableCount);
            m16m.append(". Precomposed children ");
            m16m.append(this.precomposedCount);
            throw new IllegalArgumentException(m16m.toString().toString());
        }
        HashMap hashMap2 = this.precomposeMap;
        if (hashMap2.size() == this.precomposedCount) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + hashMap2.size()).toString());
    }

    public final void markActiveNodesAsReused(boolean z) {
        this.precomposedCount = 0;
        this.precomposeMap.clear();
        LayoutNode layoutNode = this.root;
        int i = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size;
        if (this.reusableCount != i) {
            this.reusableCount = i;
            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    LayoutNode layoutNode2 = (LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).get(i2);
                    NodeState nodeState = (NodeState) this.nodeToNodeState.get(layoutNode2);
                    if (nodeState != null && ((Boolean) nodeState.activeState.getValue()).booleanValue()) {
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode2.layoutDelegate;
                        layoutNodeLayoutDelegate.measurePassDelegate.measuredByParent = 3;
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
                        if (lookaheadPassDelegate != null) {
                            lookaheadPassDelegate.measuredByParent = 3;
                        }
                        if (z) {
                            CompositionImpl compositionImpl = nodeState.composition;
                            if (compositionImpl != null) {
                                compositionImpl.deactivate();
                            }
                            nodeState.activeState = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                        } else {
                            nodeState.activeState.setValue(Boolean.FALSE);
                        }
                        nodeState.slotId = LayoutIdKt.ReusedSlotId;
                    }
                } catch (Throwable th) {
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
            this.slotIdToNode.clear();
        }
        makeSureStateIsConsistent();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onDeactivate() {
        markActiveNodesAsReused(true);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onRelease() {
        LayoutNode layoutNode = this.root;
        layoutNode.ignoreRemeasureRequests = true;
        HashMap hashMap = this.nodeToNodeState;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            CompositionImpl compositionImpl = ((NodeState) it.next()).composition;
            if (compositionImpl != null) {
                compositionImpl.dispose();
            }
        }
        layoutNode.removeAll$ui_release();
        layoutNode.ignoreRemeasureRequests = false;
        hashMap.clear();
        this.slotIdToNode.clear();
        this.precomposedCount = 0;
        this.reusableCount = 0;
        this.precomposeMap.clear();
        makeSureStateIsConsistent();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onReuse() {
        markActiveNodesAsReused(false);
    }

    public final SubcomposeLayoutState.PrecomposedSlotHandle precompose(final Object obj, Function2 function2) {
        LayoutNode layoutNode = this.root;
        if (!layoutNode.isAttached()) {
            return new LayoutNodeSubcompositionsState$precompose$1();
        }
        makeSureStateIsConsistent();
        if (!this.slotIdToNode.containsKey(obj)) {
            this.postLookaheadPrecomposeSlotHandleMap.remove(obj);
            HashMap hashMap = this.precomposeMap;
            Object obj2 = hashMap.get(obj);
            if (obj2 == null) {
                obj2 = takeNodeFromReusables(obj);
                if (obj2 != null) {
                    int indexOf = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.indexOf(obj2);
                    int i = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size;
                    layoutNode.ignoreRemeasureRequests = true;
                    layoutNode.move$ui_release(indexOf, i, 1);
                    layoutNode.ignoreRemeasureRequests = false;
                    this.precomposedCount++;
                } else {
                    int i2 = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size;
                    LayoutNode layoutNode2 = new LayoutNode(2, 0, true);
                    layoutNode.ignoreRemeasureRequests = true;
                    layoutNode.insertAt$ui_release(i2, layoutNode2);
                    layoutNode.ignoreRemeasureRequests = false;
                    this.precomposedCount++;
                    obj2 = layoutNode2;
                }
                hashMap.put(obj, obj2);
            }
            subcompose((LayoutNode) obj2, obj, function2);
        }
        return new SubcomposeLayoutState.PrecomposedSlotHandle() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$2
            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final void dispose() {
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
                layoutNodeSubcompositionsState.makeSureStateIsConsistent();
                LayoutNode layoutNode3 = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.remove(obj);
                if (layoutNode3 != null) {
                    if (layoutNodeSubcompositionsState.precomposedCount <= 0) {
                        throw new IllegalStateException("No pre-composed items to dispose");
                    }
                    LayoutNode layoutNode4 = layoutNodeSubcompositionsState.root;
                    int indexOf2 = ((MutableVector.MutableVectorList) layoutNode4.getFoldedChildren$ui_release()).vector.indexOf(layoutNode3);
                    int i3 = ((MutableVector.MutableVectorList) layoutNode4.getFoldedChildren$ui_release()).vector.size;
                    int i4 = layoutNodeSubcompositionsState.precomposedCount;
                    if (indexOf2 < i3 - i4) {
                        throw new IllegalStateException("Item is not in pre-composed item range");
                    }
                    layoutNodeSubcompositionsState.reusableCount++;
                    layoutNodeSubcompositionsState.precomposedCount = i4 - 1;
                    int i5 = (((MutableVector.MutableVectorList) layoutNode4.getFoldedChildren$ui_release()).vector.size - layoutNodeSubcompositionsState.precomposedCount) - layoutNodeSubcompositionsState.reusableCount;
                    layoutNode4.ignoreRemeasureRequests = true;
                    layoutNode4.move$ui_release(indexOf2, i5, 1);
                    layoutNode4.ignoreRemeasureRequests = false;
                    layoutNodeSubcompositionsState.disposeOrReuseStartingFromIndex(i5);
                }
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final int getPlaceablesCount() {
                LayoutNode layoutNode3 = (LayoutNode) LayoutNodeSubcompositionsState.this.precomposeMap.get(obj);
                if (layoutNode3 != null) {
                    return ((MutableVector.MutableVectorList) layoutNode3.getChildren$ui_release()).vector.size;
                }
                return 0;
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            /* renamed from: premeasure-0kLqBqw, reason: not valid java name */
            public final void mo430premeasure0kLqBqw(long j, int i3) {
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
                LayoutNode layoutNode3 = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(obj);
                if (layoutNode3 == null || !layoutNode3.isAttached()) {
                    return;
                }
                int i4 = ((MutableVector.MutableVectorList) layoutNode3.getChildren$ui_release()).vector.size;
                if (i3 < 0 || i3 >= i4) {
                    throw new IndexOutOfBoundsException("Index (" + i3 + ") is out of bound of [0, " + i4 + ')');
                }
                if (layoutNode3.isPlaced()) {
                    throw new IllegalArgumentException("Pre-measure called on node that is not placed");
                }
                LayoutNode layoutNode4 = layoutNodeSubcompositionsState.root;
                layoutNode4.ignoreRemeasureRequests = true;
                ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode3)).m488measureAndLayout0kLqBqw((LayoutNode) ((MutableVector.MutableVectorList) layoutNode3.getChildren$ui_release()).get(i3), j);
                layoutNode4.ignoreRemeasureRequests = false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1] */
            /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r6v11 */
            /* JADX WARN: Type inference failed for: r6v12 */
            /* JADX WARN: Type inference failed for: r6v13 */
            /* JADX WARN: Type inference failed for: r6v14 */
            /* JADX WARN: Type inference failed for: r6v15 */
            /* JADX WARN: Type inference failed for: r6v16 */
            /* JADX WARN: Type inference failed for: r6v2 */
            /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r6v8 */
            /* JADX WARN: Type inference failed for: r6v9, types: [androidx.compose.ui.Modifier$Node] */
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
            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final void traverseDescendants(PointerHoverIconModifierNode$findOverridingAncestorNode$1 pointerHoverIconModifierNode$findOverridingAncestorNode$1) {
                NodeChain nodeChain;
                Modifier.Node node;
                TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction;
                LayoutNode layoutNode3 = (LayoutNode) LayoutNodeSubcompositionsState.this.precomposeMap.get(obj);
                if (layoutNode3 == null || (nodeChain = layoutNode3.nodes) == null || (node = (Modifier.Node) nodeChain.head) == null) {
                    return;
                }
                Modifier.Node node2 = node.node;
                if (!node2.isAttached) {
                    TsUtil.throwIllegalStateException("visitSubtreeIf called on an unattached node");
                    throw null;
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
                    if ((node4.aggregateChildKindSet & 262144) != 0) {
                        for (Modifier.Node node5 = node4; node5 != null; node5 = node5.child) {
                            if ((node5.kindSet & 262144) != 0) {
                                ?? r7 = 0;
                                DelegatingNode delegatingNode = node5;
                                while (delegatingNode != 0) {
                                    if (delegatingNode instanceof TraversableNode) {
                                        TraversableNode traversableNode = (TraversableNode) delegatingNode;
                                        boolean equals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(traversableNode.getTraverseKey());
                                        TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction2 = TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
                                        if (equals) {
                                            pointerHoverIconModifierNode$findOverridingAncestorNode$1.invoke(traversableNode);
                                            traversableNode$Companion$TraverseDescendantsAction = traversableNode$Companion$TraverseDescendantsAction2;
                                        } else {
                                            traversableNode$Companion$TraverseDescendantsAction = TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                                        }
                                        if (traversableNode$Companion$TraverseDescendantsAction == TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal) {
                                            return;
                                        }
                                        if (traversableNode$Companion$TraverseDescendantsAction == traversableNode$Companion$TraverseDescendantsAction2) {
                                            break;
                                        }
                                    } else if ((delegatingNode.kindSet & 262144) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                        Modifier.Node node6 = delegatingNode.delegate;
                                        int i3 = 0;
                                        delegatingNode = delegatingNode;
                                        r7 = r7;
                                        while (node6 != null) {
                                            if ((node6.kindSet & 262144) != 0) {
                                                i3++;
                                                r7 = r7;
                                                if (i3 == 1) {
                                                    delegatingNode = node6;
                                                } else {
                                                    if (r7 == 0) {
                                                        r7 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (delegatingNode != 0) {
                                                        r7.add(delegatingNode);
                                                        delegatingNode = 0;
                                                    }
                                                    r7.add(node6);
                                                }
                                            }
                                            node6 = node6.child;
                                            delegatingNode = delegatingNode;
                                            r7 = r7;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    delegatingNode = Snake.access$pop(r7);
                                }
                            }
                        }
                    }
                    Snake.access$addLayoutNodeChildren(mutableVector, node4);
                }
            }
        };
    }

    public final void subcompose(LayoutNode layoutNode, Object obj, Function2 function2) {
        boolean z;
        HashMap hashMap = this.nodeToNodeState;
        Object obj2 = hashMap.get(layoutNode);
        Object obj3 = obj2;
        if (obj2 == null) {
            ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$SubcomposeLayoutKt.f10lambda1;
            NodeState nodeState = new NodeState();
            nodeState.slotId = obj;
            nodeState.content = composableLambdaImpl;
            nodeState.composition = null;
            nodeState.activeState = AnchoredGroupPath.mutableStateOf(Boolean.TRUE, NeverEqualPolicy.INSTANCE$3);
            hashMap.put(layoutNode, nodeState);
            obj3 = nodeState;
        }
        NodeState nodeState2 = (NodeState) obj3;
        CompositionImpl compositionImpl = nodeState2.composition;
        if (compositionImpl != null) {
            synchronized (compositionImpl.lock) {
                z = ((MutableScatterMap) compositionImpl.invalidations.impl)._size > 0;
            }
        } else {
            z = true;
        }
        if (nodeState2.content != function2 || z || nodeState2.forceRecompose) {
            nodeState2.content = function2;
            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                LayoutNode layoutNode2 = this.root;
                layoutNode2.ignoreRemeasureRequests = true;
                Function2 function22 = nodeState2.content;
                CompositionImpl compositionImpl2 = nodeState2.composition;
                CompositionContext compositionContext = this.compositionContext;
                if (compositionContext == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                nodeState2.composition = subcomposeInto(compositionImpl2, layoutNode, nodeState2.forceReuse, compositionContext, new ComposableLambdaImpl(-1750409193, new MaterialThemeKt$MaterialTheme$1(nodeState2, 14, function22), true));
                nodeState2.forceReuse = false;
                layoutNode2.ignoreRemeasureRequests = false;
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                nodeState2.forceRecompose = false;
            } catch (Throwable th) {
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                throw th;
            }
        }
    }

    public final LayoutNode takeNodeFromReusables(Object obj) {
        HashMap hashMap;
        int i;
        if (this.reusableCount == 0) {
            return null;
        }
        LayoutNode layoutNode = this.root;
        int i2 = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size - this.precomposedCount;
        int i3 = i2 - this.reusableCount;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            hashMap = this.nodeToNodeState;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object obj2 = hashMap.get((LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).get(i5));
            Intrinsics.checkNotNull(obj2);
            if (Intrinsics.areEqual(((NodeState) obj2).slotId, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (i4 >= i3) {
                Object obj3 = hashMap.get((LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).get(i4));
                Intrinsics.checkNotNull(obj3);
                NodeState nodeState = (NodeState) obj3;
                Object obj4 = nodeState.slotId;
                if (obj4 == LayoutIdKt.ReusedSlotId || this.slotReusePolicy.areCompatible(obj, obj4)) {
                    nodeState.slotId = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
            i5 = i4;
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            layoutNode.ignoreRemeasureRequests = true;
            layoutNode.move$ui_release(i5, i3, 1);
            layoutNode.ignoreRemeasureRequests = false;
        }
        this.reusableCount--;
        LayoutNode layoutNode2 = (LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).get(i3);
        Object obj5 = hashMap.get(layoutNode2);
        Intrinsics.checkNotNull(obj5);
        NodeState nodeState2 = (NodeState) obj5;
        nodeState2.activeState = AnchoredGroupPath.mutableStateOf(Boolean.TRUE, NeverEqualPolicy.INSTANCE$3);
        nodeState2.forceReuse = true;
        nodeState2.forceRecompose = true;
        return layoutNode2;
    }
}
