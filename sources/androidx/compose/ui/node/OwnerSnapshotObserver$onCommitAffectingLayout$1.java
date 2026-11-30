package androidx.compose.ui.node;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.platform.AndroidComposeView;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class OwnerSnapshotObserver$onCommitAffectingLayout$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$1 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 1);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$2 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 2);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$3 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 3);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$4 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 4);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$5 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 5);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$6 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 6);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 0);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$7 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 7);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$8 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 8);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$9 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 9);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$10 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 10);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$11 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 11);
    public static final OwnerSnapshotObserver$onCommitAffectingLayout$1 INSTANCE$12 = new OwnerSnapshotObserver$onCommitAffectingLayout$1(1, 12);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OwnerSnapshotObserver$onCommitAffectingLayout$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LayoutNode layoutNode = (LayoutNode) obj;
                if (layoutNode.isAttached()) {
                    layoutNode.requestRelayout$ui_release(false);
                }
                break;
            case 1:
                ((BackwardsCompatNode) obj).updateModifierLocalConsumer();
                break;
            case 2:
                PlaceableResult placeableResult = (PlaceableResult) obj;
                if (placeableResult.isValidOwnerScope()) {
                    placeableResult.placeable.captureRulers(placeableResult);
                }
                break;
            case 3:
                OwnedLayer ownedLayer = ((NodeCoordinator) obj).layer;
                if (ownedLayer != null) {
                    ownedLayer.invalidate();
                }
                break;
            case 4:
                NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
                if (nodeCoordinator.isValidOwnerScope()) {
                    LayerPositionalProperties layerPositionalProperties = nodeCoordinator.layerPositionalProperties;
                    if (layerPositionalProperties == null) {
                        nodeCoordinator.updateLayerParameters(true);
                    } else {
                        LayerPositionalProperties layerPositionalProperties2 = NodeCoordinator.tmpLayerPositionalProperties;
                        layerPositionalProperties2.getClass();
                        layerPositionalProperties2.scaleX = layerPositionalProperties.scaleX;
                        layerPositionalProperties2.scaleY = layerPositionalProperties.scaleY;
                        layerPositionalProperties2.translationX = layerPositionalProperties.translationX;
                        layerPositionalProperties2.translationY = layerPositionalProperties.translationY;
                        layerPositionalProperties2.rotationX = layerPositionalProperties.rotationX;
                        layerPositionalProperties2.rotationY = layerPositionalProperties.rotationY;
                        layerPositionalProperties2.rotationZ = layerPositionalProperties.rotationZ;
                        layerPositionalProperties2.cameraDistance = layerPositionalProperties.cameraDistance;
                        layerPositionalProperties2.transformOrigin = layerPositionalProperties.transformOrigin;
                        nodeCoordinator.updateLayerParameters(true);
                        if (layerPositionalProperties2.scaleX != layerPositionalProperties.scaleX || layerPositionalProperties2.scaleY != layerPositionalProperties.scaleY || layerPositionalProperties2.translationX != layerPositionalProperties.translationX || layerPositionalProperties2.translationY != layerPositionalProperties.translationY || layerPositionalProperties2.rotationX != layerPositionalProperties.rotationX || layerPositionalProperties2.rotationY != layerPositionalProperties.rotationY || layerPositionalProperties2.rotationZ != layerPositionalProperties.rotationZ || layerPositionalProperties2.cameraDistance != layerPositionalProperties.cameraDistance || !TransformOrigin.m354equalsimpl0(layerPositionalProperties2.transformOrigin, layerPositionalProperties.transformOrigin)) {
                            LayoutNode layoutNode2 = nodeCoordinator.layoutNode;
                            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode2.layoutDelegate;
                            if (layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement > 0) {
                                if (layoutNodeLayoutDelegate.coordinatesAccessedDuringModifierPlacement || layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement) {
                                    layoutNode2.requestRelayout$ui_release(false);
                                }
                                layoutNodeLayoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
                            }
                            AndroidComposeView androidComposeView = layoutNode2.owner;
                            if (androidComposeView != null) {
                                ((MutableVector) androidComposeView.measureAndLayoutDelegate.onPositionedDispatcher.mLifecycleOwner).add(layoutNode2);
                                layoutNode2.needsOnPositionedDispatch = true;
                                androidComposeView.scheduleMeasureAndLayout(null);
                            }
                        }
                    }
                }
                break;
            case OffsetKt.Right /* 5 */:
                ObserverNodeOwnerScope observerNodeOwnerScope = (ObserverNodeOwnerScope) obj;
                if (observerNodeOwnerScope.isValidOwnerScope()) {
                    observerNodeOwnerScope.observerNode.onObservedReadsChanged();
                }
                break;
            case OffsetKt.End /* 6 */:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                break;
            case 7:
                LayoutNode layoutNode3 = (LayoutNode) obj;
                if (layoutNode3.isAttached()) {
                    layoutNode3.requestRelayout$ui_release(false);
                }
                break;
            case 8:
                LayoutNode layoutNode4 = (LayoutNode) obj;
                if (layoutNode4.isAttached()) {
                    layoutNode4.requestLookaheadRelayout$ui_release(false);
                }
                break;
            case OffsetKt.Start /* 9 */:
                LayoutNode layoutNode5 = (LayoutNode) obj;
                if (layoutNode5.isAttached()) {
                    layoutNode5.requestLookaheadRelayout$ui_release(false);
                }
                break;
            case OffsetKt.Left /* 10 */:
                LayoutNode layoutNode6 = (LayoutNode) obj;
                if (layoutNode6.isAttached()) {
                    LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode6, false, 7);
                }
                break;
            case 11:
                LayoutNode layoutNode7 = (LayoutNode) obj;
                if (layoutNode7.isAttached()) {
                    LayoutNode.requestRemeasure$ui_release$default(layoutNode7, false, 7);
                }
                break;
            default:
                LayoutNode layoutNode8 = (LayoutNode) obj;
                if (layoutNode8.isAttached()) {
                    layoutNode8.invalidateSemantics$ui_release();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
