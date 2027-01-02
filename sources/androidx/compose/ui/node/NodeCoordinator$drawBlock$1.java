package androidx.compose.ui.node;

import android.graphics.RectF;
import androidx.collection.MutableScatterSet;
import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundNode;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.ScrollableNode;
import androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$2;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2$1;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.material3.internal.MapDraggableAnchors;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.Request;
import okio.Okio;

/* loaded from: classes.dex */
public final class NodeCoordinator$drawBlock$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* renamed from: androidx.compose.ui.node.NodeCoordinator$drawBlock$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function0 {
        public final /* synthetic */ Object $canvas;
        public final /* synthetic */ Object $parentLayer;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator nodeCoordinator, Function0 function0) {
            super(0);
            this.$r8$classId = 4;
            this.$canvas = bringIntoViewResponderNode;
            this.this$0 = nodeCoordinator;
            this.$parentLayer = (Lambda) function0;
        }

        /* JADX WARN: Removed duplicated region for block: B:112:0x0267  */
        /* JADX WARN: Type inference failed for: r5v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invoke() {
            TopAppBarState topAppBarState;
            int i = 0;
            Unit unit = Unit.INSTANCE;
            Object obj = this.$parentLayer;
            Object obj2 = this.$canvas;
            Object obj3 = this.this$0;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = NodeCoordinator.graphicsLayerScope;
                    ((NodeCoordinator) obj3).drawContainedDrawModifiers((Canvas) obj2, (GraphicsLayer) obj);
                    return unit;
                case 1:
                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                    ((Ref$ObjectRef) obj3).element = ((BackgroundNode) obj2).shape.mo11createOutlinePq9zytI(layoutNodeDrawScope.canvasDrawScope.mo391getSizeNHjbRc(), layoutNodeDrawScope.getLayoutDirection(), layoutNodeDrawScope);
                    return unit;
                case 2:
                    ContentInViewNode contentInViewNode = (ContentInViewNode) obj3;
                    LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = contentInViewNode.bringIntoViewRequests;
                    while (lazyLayoutBeyondBoundsInfo.beyondBoundsItems.isNotEmpty()) {
                        MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                        if (mutableVector.isEmpty()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        Rect rect = (Rect) ((ContentInViewNode.Request) mutableVector.content[mutableVector.size - 1]).currentBounds.invoke();
                        if (!(rect == null ? true : contentInViewNode.m44isMaxVisibleO0kMr_c(rect, contentInViewNode.viewportSize))) {
                            if (contentInViewNode.trackingFocusedChild) {
                                Rect focusedChildBounds = contentInViewNode.getFocusedChildBounds();
                                if (((focusedChildBounds == null || !contentInViewNode.m44isMaxVisibleO0kMr_c(focusedChildBounds, contentInViewNode.viewportSize)) ? 0 : 1) != 0) {
                                    contentInViewNode.trackingFocusedChild = false;
                                }
                            }
                            ((UpdatableAnimationState) obj2).value = ContentInViewNode.access$calculateScrollDelta(contentInViewNode, (BringIntoViewSpec) obj);
                            return unit;
                        }
                        ((ContentInViewNode.Request) mutableVector.removeAt(mutableVector.size - 1)).continuation.resumeWith(unit);
                    }
                    if (contentInViewNode.trackingFocusedChild) {
                    }
                    ((UpdatableAnimationState) obj2).value = ContentInViewNode.access$calculateScrollDelta(contentInViewNode, (BringIntoViewSpec) obj);
                    return unit;
                case 3:
                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) ((DerivedSnapshotState) obj3).getValue();
                    LazyListState lazyListState = (LazyListState) obj2;
                    return new LazyListItemProviderImpl(lazyListState, lazyListIntervalContent, (LazyItemScopeImpl) obj, new Splitter((IntRange) lazyListState.scrollPosition.nearestRangeState.getValue(), lazyListIntervalContent));
                case 4:
                    BringIntoViewResponderNode bringIntoViewResponderNode = (BringIntoViewResponderNode) obj2;
                    Rect access$bringChildIntoView$localRect = BringIntoViewResponderNode.access$bringChildIntoView$localRect(bringIntoViewResponderNode, (NodeCoordinator) obj3, (Lambda) obj);
                    if (access$bringChildIntoView$localRect == null) {
                        return null;
                    }
                    ContentInViewNode contentInViewNode2 = bringIntoViewResponderNode.responder;
                    if (IntSize.m582equalsimpl0(contentInViewNode2.viewportSize, 0L)) {
                        throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                    }
                    return access$bringChildIntoView$localRect.m290translatek4lQ0M(contentInViewNode2.m46relocationOffsetBMxPBkI(access$bringChildIntoView$localRect, contentInViewNode2.viewportSize) ^ (-9223372034707292160L));
                case OffsetKt.Right /* 5 */:
                    Request.Builder builder = (Request.Builder) obj3;
                    Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj2;
                    Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) obj;
                    if (!Intrinsics.areEqual((builder == null || (topAppBarState = (TopAppBarState) builder.url) == null) ? null : Float.valueOf(topAppBarState.heightOffsetLimit$delegate.getFloatValue()), ref$FloatRef.element - ref$FloatRef2.element)) {
                        TopAppBarState topAppBarState2 = builder != null ? (TopAppBarState) builder.url : null;
                        if (topAppBarState2 != null) {
                            topAppBarState2.heightOffsetLimit$delegate.setFloatValue(ref$FloatRef.element - ref$FloatRef2.element);
                        }
                    }
                    return unit;
                case OffsetKt.End /* 6 */:
                    SheetState sheetState = (SheetState) obj3;
                    if (((Boolean) sheetState.anchoredDraggableState.confirmValueChange.invoke(SheetValue.Hidden)).booleanValue()) {
                        JobKt.launch$default((ContextScope) obj2, null, null, new ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1(sheetState, null), 3).invokeOnCompletion(new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$2(sheetState, (Function0) obj, r4));
                    }
                    return unit;
                case 7:
                    if (((Boolean) ((SheetState) obj3).anchoredDraggableState.confirmValueChange.invoke(SheetValue.Expanded)).booleanValue()) {
                        JobKt.launch$default((ContextScope) obj2, null, null, new ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2$1((SheetState) obj, null), 3);
                    }
                    return Boolean.TRUE;
                case 8:
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = (LayoutNodeLayoutDelegate.LookaheadPassDelegate) obj3;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                    layoutNodeLayoutDelegate.nextChildLookaheadPlaceOrder = 0;
                    MutableVector mutableVector2 = layoutNodeLayoutDelegate.layoutNode.get_children$ui_release();
                    int i2 = mutableVector2.size;
                    if (i2 > 0) {
                        Object[] objArr = mutableVector2.content;
                        int i3 = 0;
                        do {
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = ((LayoutNode) objArr[i3]).layoutDelegate.lookaheadPassDelegate;
                            Intrinsics.checkNotNull(lookaheadPassDelegate2);
                            lookaheadPassDelegate2.previousPlaceOrder = lookaheadPassDelegate2.placeOrder;
                            lookaheadPassDelegate2.placeOrder = Integer.MAX_VALUE;
                            if (lookaheadPassDelegate2.measuredByParent == 2) {
                                lookaheadPassDelegate2.measuredByParent = 3;
                            }
                            i3++;
                        } while (i3 < i2);
                    }
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
                    MutableVector mutableVector3 = layoutNodeLayoutDelegate2.layoutNode.get_children$ui_release();
                    int i4 = mutableVector3.size;
                    if (i4 > 0) {
                        Object[] objArr2 = mutableVector3.content;
                        int i5 = 0;
                        do {
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = ((LayoutNode) objArr2[i5]).layoutDelegate.lookaheadPassDelegate;
                            Intrinsics.checkNotNull(lookaheadPassDelegate3);
                            lookaheadPassDelegate3.alignmentLines.usedDuringParentLayout = false;
                            i5++;
                        } while (i5 < i4);
                    }
                    InnerNodeCoordinator.LookaheadDelegateImpl lookaheadDelegateImpl = lookaheadPassDelegate.getInnerCoordinator().lookaheadDelegate;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = (LayoutNodeLayoutDelegate) obj;
                    if (lookaheadDelegateImpl != null) {
                        boolean z = lookaheadDelegateImpl.isPlacingForAlignment;
                        MutableVector.MutableVectorList mutableVectorList = (MutableVector.MutableVectorList) layoutNodeLayoutDelegate3.layoutNode.getChildren$ui_release();
                        int i6 = mutableVectorList.vector.size;
                        for (int i7 = 0; i7 < i6; i7++) {
                            LookaheadDelegate lookaheadDelegate = ((NodeCoordinator) ((LayoutNode) mutableVectorList.get(i7)).nodes.outerCoordinator).getLookaheadDelegate();
                            if (lookaheadDelegate != null) {
                                lookaheadDelegate.isPlacingForAlignment = z;
                            }
                        }
                    }
                    ((InnerNodeCoordinator.LookaheadDelegateImpl) obj2).getMeasureResult$ui_release().placeChildren();
                    if (lookaheadPassDelegate.getInnerCoordinator().lookaheadDelegate != null) {
                        MutableVector.MutableVectorList mutableVectorList2 = (MutableVector.MutableVectorList) layoutNodeLayoutDelegate3.layoutNode.getChildren$ui_release();
                        int i8 = mutableVectorList2.vector.size;
                        for (int i9 = 0; i9 < i8; i9++) {
                            LookaheadDelegate lookaheadDelegate2 = ((NodeCoordinator) ((LayoutNode) mutableVectorList2.get(i9)).nodes.outerCoordinator).getLookaheadDelegate();
                            if (lookaheadDelegate2 != null) {
                                lookaheadDelegate2.isPlacingForAlignment = false;
                            }
                        }
                    }
                    LayoutNode layoutNode = layoutNodeLayoutDelegate2.layoutNode;
                    MutableVector mutableVector4 = layoutNode.get_children$ui_release();
                    int i10 = mutableVector4.size;
                    if (i10 > 0) {
                        Object[] objArr3 = mutableVector4.content;
                        int i11 = 0;
                        do {
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate4 = ((LayoutNode) objArr3[i11]).layoutDelegate.lookaheadPassDelegate;
                            Intrinsics.checkNotNull(lookaheadPassDelegate4);
                            int i12 = lookaheadPassDelegate4.previousPlaceOrder;
                            int i13 = lookaheadPassDelegate4.placeOrder;
                            if (i12 != i13 && i13 == Integer.MAX_VALUE) {
                                lookaheadPassDelegate4.markSubtreeAsNotPlaced();
                            }
                            i11++;
                        } while (i11 < i10);
                    }
                    MutableVector mutableVector5 = layoutNode.get_children$ui_release();
                    int i14 = mutableVector5.size;
                    if (i14 > 0) {
                        Object[] objArr4 = mutableVector5.content;
                        do {
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate5 = ((LayoutNode) objArr4[i]).layoutDelegate.lookaheadPassDelegate;
                            Intrinsics.checkNotNull(lookaheadPassDelegate5);
                            LookaheadAlignmentLines lookaheadAlignmentLines = lookaheadPassDelegate5.alignmentLines;
                            lookaheadAlignmentLines.previousUsedDuringParentLayout = lookaheadAlignmentLines.usedDuringParentLayout;
                            i++;
                        } while (i < i14);
                    }
                    return unit;
                case OffsetKt.Start /* 9 */:
                    AbstractComposeView abstractComposeView = (AbstractComposeView) obj3;
                    abstractComposeView.removeOnAttachStateChangeListener((AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1) obj2);
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 listener = (ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) obj;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    TextRangeKt.getPoolingContainerListenerHolder(abstractComposeView).listeners.remove(listener);
                    return unit;
                default:
                    Collections collections = ((CertificatePinner) obj3).certificateChainCleaner;
                    Intrinsics.checkNotNull(collections);
                    return collections.clean(((Address) obj).url.host, ((Handshake) obj2).peerCertificates());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, int i) {
            super(0);
            this.$r8$classId = i;
            this.this$0 = obj;
            this.$canvas = obj2;
            this.$parentLayer = obj3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NodeCoordinator$drawBlock$1(int i, Object obj) {
        super(2);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v69, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v55, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        SaveableStateRegistry saveableStateRegistry;
        Collection plus;
        boolean overlaps;
        long j = -9187201950435737472L;
        CancellableContinuation cancellableContinuation = null;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Canvas canvas = (Canvas) obj;
                GraphicsLayer graphicsLayer = (GraphicsLayer) obj2;
                NodeCoordinator nodeCoordinator = (NodeCoordinator) this.this$0;
                if (nodeCoordinator.layoutNode.isPlaced()) {
                    OwnerSnapshotObserver snapshotObserver = ((AndroidComposeView) LayoutNodeKt.requireOwner(nodeCoordinator.layoutNode)).getSnapshotObserver();
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = NodeCoordinator.graphicsLayerScope;
                    snapshotObserver.observeReads$ui_release(nodeCoordinator, OwnerSnapshotObserver$onCommitAffectingLayout$1.INSTANCE$3, new AnonymousClass1(nodeCoordinator, canvas, graphicsLayer, 0));
                    nodeCoordinator.lastLayerDrawingWasSkipped = false;
                } else {
                    nodeCoordinator.lastLayerDrawingWasSkipped = true;
                }
                return Unit.INSTANCE;
            case 1:
                EnterExitState enterExitState = (EnterExitState) obj;
                EnterExitState enterExitState2 = (EnterExitState) obj2;
                EnterExitState enterExitState3 = EnterExitState.PostExit;
                return Boolean.valueOf(enterExitState == enterExitState3 && enterExitState2 == enterExitState3 && !((ExitTransitionImpl) this.this$0).data.hold);
            case 2:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                ScrollableNode scrollableNode = (ScrollableNode) this.this$0;
                JobKt.launch$default(scrollableNode.getCoroutineScope(), null, null, new ScrollableNode$setScrollSemanticsActions$1$1(scrollableNode, floatValue, floatValue2, null), 3);
                return Boolean.TRUE;
            case 3:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ((ComposableLambdaImpl) this.this$0).invoke((Object) FlowRowScopeInstance.INSTANCE, (Object) composerImpl, (Object) 6);
                }
                return Unit.INSTANCE;
            case 4:
                return new IntOffset(((Alignment) this.this$0).mo243alignKFBX0sM(0L, ((IntSize) obj).packedValue, (LayoutDirection) obj2));
            case OffsetKt.Right /* 5 */:
                return new IntOffset(TsUtil.IntOffset(((Alignment.Horizontal) this.this$0).align(0, (int) (((IntSize) obj).packedValue >> 32), (LayoutDirection) obj2), 0));
            case OffsetKt.End /* 6 */:
                ((Number) obj2).intValue();
                return new GridItemSpan(((GridItemSpan) ((Function1) this.this$0).invoke((LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl) obj)).packedValue);
            case 7:
                long longValue = ((Number) obj2).longValue();
                if (SelectionRegistrarKt.hasSelection((SelectionRegistrar) this.this$0, longValue)) {
                    return Long.valueOf(longValue);
                }
                return null;
            case 8:
                ((TextDragObserver) this.this$0).mo140onDragk4lQ0M(((Offset) obj2).packedValue);
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                LayoutCoordinates layoutCoordinates = ((MultiWidgetSelectionDelegate) obj).getLayoutCoordinates();
                LayoutCoordinates layoutCoordinates2 = ((MultiWidgetSelectionDelegate) obj2).getLayoutCoordinates();
                LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) this.this$0;
                long mo421localPositionOfR5De75A = layoutCoordinates != null ? layoutCoordinates3.mo421localPositionOfR5De75A(layoutCoordinates, 0L) : 0L;
                long mo421localPositionOfR5De75A2 = layoutCoordinates2 != null ? layoutCoordinates3.mo421localPositionOfR5De75A(layoutCoordinates2, 0L) : 0L;
                return Integer.valueOf(Offset.m282getYimpl(mo421localPositionOfR5De75A) == Offset.m282getYimpl(mo421localPositionOfR5De75A2) ? Okio.compareValues(Float.valueOf(Offset.m281getXimpl(mo421localPositionOfR5De75A)), Float.valueOf(Offset.m281getXimpl(mo421localPositionOfR5De75A2))) : Okio.compareValues(Float.valueOf(Offset.m282getYimpl(mo421localPositionOfR5De75A)), Float.valueOf(Offset.m282getYimpl(mo421localPositionOfR5De75A2))));
            case OffsetKt.Left /* 10 */:
                long j2 = ((IntSize) obj).packedValue;
                float m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(((Constraints) obj2).value);
                SheetState sheetState = (SheetState) this.this$0;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SheetValue sheetValue = SheetValue.Hidden;
                linkedHashMap.put(sheetValue, Float.valueOf(m564getMaxHeightimpl));
                int i3 = (int) (j2 & 4294967295L);
                float f = i3;
                float f2 = m564getMaxHeightimpl / 2;
                SheetValue sheetValue2 = SheetValue.PartiallyExpanded;
                if (f > f2 && !sheetState.skipPartiallyExpanded) {
                    linkedHashMap.put(sheetValue2, Float.valueOf(m564getMaxHeightimpl / 2.0f));
                }
                SheetValue sheetValue3 = SheetValue.Expanded;
                if (i3 != 0) {
                    linkedHashMap.put(sheetValue3, Float.valueOf(Math.max(0.0f, m564getMaxHeightimpl - f)));
                }
                MapDraggableAnchors mapDraggableAnchors = new MapDraggableAnchors(linkedHashMap);
                int ordinal = ((SheetValue) sheetState.anchoredDraggableState.targetValue$delegate.getValue()).ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1 && ordinal != 2) {
                        throw new HttpException();
                    }
                    if (linkedHashMap.containsKey(sheetValue2)) {
                        sheetValue = sheetValue2;
                    } else if (linkedHashMap.containsKey(sheetValue3)) {
                        sheetValue = sheetValue3;
                    }
                }
                return new Pair(mapDraggableAnchors, sheetValue);
            case 11:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier layoutId = LayoutIdKt.layoutId("indicatorRipple");
                    float f3 = NavigationBarTokens.ActiveIndicatorHeight;
                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(layoutId, ShapesKt.getValue(5, composerImpl2)), (MappedInteractionSource) this.this$0, RippleKt.m219rippleOrFallbackImplementation9IZ8Weo(false, 0.0f, composerImpl2, 0, 7)), composerImpl2, 0);
                }
                return Unit.INSTANCE;
            case 12:
                Set set = (Set) obj;
                Recomposer recomposer = (Recomposer) this.this$0;
                synchronized (recomposer.stateLock) {
                    try {
                        if (((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.Idle) >= 0) {
                            MutableScatterSet mutableScatterSet = recomposer.snapshotInvalidations;
                            if (set instanceof ScatterSetWrapper) {
                                MutableScatterSet mutableScatterSet2 = ((ScatterSetWrapper) set).set;
                                Object[] objArr = mutableScatterSet2.elements;
                                long[] jArr = mutableScatterSet2.metadata;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j3 = jArr[i4];
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                if ((j3 & 255) < 128) {
                                                    Object obj3 = objArr[(i4 << 3) + i6];
                                                    if (!(obj3 instanceof StateObjectImpl) || ((StateObjectImpl) obj3).m241isReadInh_f27i8$runtime_release(1)) {
                                                        mutableScatterSet.add(obj3);
                                                    }
                                                }
                                                j3 >>= 8;
                                            }
                                            i = 1;
                                            if (i5 == 8) {
                                            }
                                        } else {
                                            i = 1;
                                        }
                                        if (i4 != length) {
                                            i4 += i;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof StateObjectImpl) || ((StateObjectImpl) obj4).m241isReadInh_f27i8$runtime_release(1)) {
                                        mutableScatterSet.add(obj4);
                                    }
                                }
                            }
                            cancellableContinuation = recomposer.deriveStateLocked();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (cancellableContinuation != null) {
                    ((CancellableContinuationImpl) cancellableContinuation).resumeWith(Unit.INSTANCE);
                }
                return Unit.INSTANCE;
            case 13:
                Set set2 = (Set) obj;
                if (!(set2 instanceof ScatterSetWrapper)) {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj5 : set3) {
                            if ((obj5 instanceof StateObjectImpl) && !((StateObjectImpl) obj5).m241isReadInh_f27i8$runtime_release(4)) {
                            }
                            ((BufferedChannel) this.this$0).mo743trySendJP2dKIU(set2);
                        }
                    }
                    return Unit.INSTANCE;
                }
                MutableScatterSet mutableScatterSet3 = ((ScatterSetWrapper) set2).set;
                Object[] objArr2 = mutableScatterSet3.elements;
                long[] jArr2 = mutableScatterSet3.metadata;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j4 = jArr2[i7];
                        if ((((~j4) << 7) & j4 & j) != j) {
                            int i8 = 8 - ((~(i7 - length2)) >>> 31);
                            for (int i9 = 0; i9 < i8; i9++) {
                                if ((j4 & 255) < 128) {
                                    Object obj6 = objArr2[(i7 << 3) + i9];
                                    if ((obj6 instanceof StateObjectImpl) && !((StateObjectImpl) obj6).m241isReadInh_f27i8$runtime_release(4)) {
                                    }
                                }
                                j4 >>= 8;
                            }
                            i2 = 1;
                            if (i8 != 8) {
                            }
                        } else {
                            i2 = 1;
                        }
                        if (i7 != length2) {
                            i7 += i2;
                            j = -9187201950435737472L;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 14:
                SaveableHolder saveableHolder = (SaveableHolder) obj;
                List list = (List) ((Lambda) this.this$0).invoke(saveableHolder, obj2);
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj7 = list.get(i10);
                    if (obj7 != null && (saveableStateRegistry = saveableHolder.registry) != null && !saveableStateRegistry.canBeSaved(obj7)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case OffsetKt.Horizontal /* 15 */:
                Collection collection = (Set) obj;
                while (true) {
                    SnapshotStateObserver snapshotStateObserver = (SnapshotStateObserver) this.this$0;
                    AtomicReference atomicReference = snapshotStateObserver.pendingChanges;
                    Object obj8 = atomicReference.get();
                    if (obj8 == null) {
                        plus = collection;
                    } else if (obj8 instanceof Set) {
                        plus = CollectionsKt__CollectionsKt.listOf((Object[]) new Set[]{obj8, collection});
                    } else {
                        if (!(obj8 instanceof List)) {
                            AnchoredGroupPath.composeRuntimeError("Unexpected notification");
                            throw null;
                        }
                        plus = CollectionsKt.plus((Collection) obj8, (Iterable) Dimension.listOf(collection));
                    }
                    while (!atomicReference.compareAndSet(obj8, plus)) {
                        if (atomicReference.get() != obj8) {
                            break;
                        }
                    }
                    if (SnapshotStateObserver.access$drainChanges(snapshotStateObserver)) {
                        snapshotStateObserver.onChangedExecutor.invoke(new Pending$keyMap$2(25, snapshotStateObserver));
                    }
                    return Unit.INSTANCE;
                    break;
                }
            case 16:
                Modifier modifier = (Modifier) obj;
                Modifier modifier2 = (Modifier.Element) obj2;
                if (modifier2 instanceof ComposedModifier) {
                    Function3 function3 = ((ComposedModifier) modifier2).factory;
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, function3);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    ComposerImpl composerImpl3 = (ComposerImpl) this.this$0;
                    modifier2 = Actual_jvmKt.materializeImpl(composerImpl3, (Modifier) function3.invoke(companion, composerImpl3, 0));
                }
                return modifier.then(modifier2);
            case 17:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    List list2 = (List) this.this$0;
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        Function2 function2 = (Function2) list2.get(i11);
                        int i12 = composerImpl4.compoundKeyHash;
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.VirtualConstructor;
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl4.useNode();
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i12))) {
                            Scale$$ExternalSyntheticOutline0.m(i12, composerImpl4, i12, composeUiNode$Companion$SetModifier$1);
                        }
                        function2.invoke(composerImpl4, 0);
                        composerImpl4.end(true);
                    }
                }
                return Unit.INSTANCE;
            case 18:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ((AbstractComposeView) this.this$0).Content(0, composerImpl5);
                }
                return Unit.INSTANCE;
            default:
                Rect composeRect = ColorKt.toComposeRect((RectF) obj);
                Rect composeRect2 = ColorKt.toComposeRect((RectF) obj2);
                switch (((ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) this.this$0).$r8$classId) {
                    case OffsetKt.End /* 6 */:
                        overlaps = composeRect.overlaps(composeRect2);
                        break;
                    default:
                        overlaps = composeRect2.m288containsk4lQ0M(composeRect.m289getCenterF1C5BW0());
                        break;
                }
                return Boolean.valueOf(overlaps);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NodeCoordinator$drawBlock$1(Function2 function2) {
        super(2);
        this.$r8$classId = 14;
        this.this$0 = (Lambda) function2;
    }
}
