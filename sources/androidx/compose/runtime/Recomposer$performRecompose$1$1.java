package androidx.compose.runtime;

import android.view.KeyEvent;
import androidx.collection.MutableScatterSet;
import androidx.compose.foundation.FocusablePinnableContainerNode;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManagerKt$WhenMappings;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$WhenMappings;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$3$1;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PlaceableResult;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TailModifierNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.platform.ScrollObservationScope;
import androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class Recomposer$performRecompose$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ Object $composition;
    public final /* synthetic */ Object $modifiedValues;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Recomposer$performRecompose$1$1(Object obj, int i, Object obj2) {
        super(0);
        this.$r8$classId = i;
        this.$modifiedValues = obj;
        this.$composition = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x036e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r14.composition, ((androidx.compose.ui.text.input.TextFieldValue) r13.getValue()).composition) == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v70, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v73, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v30, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r5v9, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        long m180getMagnifierCenterJVtK1S4;
        long j;
        TextLayoutResultProxy layoutResult;
        LegacyTextFieldState legacyTextFieldState;
        AnnotatedString annotatedString;
        Placeable.PlacementScope placementScope;
        boolean dispatchKeyEvent;
        SemanticsNode semanticsNode;
        LayoutNode layoutNode;
        long j2 = 9205357640488583168L;
        Unit unit = Unit.INSTANCE;
        Object obj = this.$composition;
        Object obj2 = this.$modifiedValues;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
                Object[] objArr = mutableScatterSet.elements;
                long[] jArr = mutableScatterSet.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j3 = jArr[i];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j3) < 128) {
                                    ((CompositionImpl) obj).recordWriteOf(objArr[(i << 3) + i3]);
                                }
                                j3 >>= 8;
                            }
                            if (i2 != 8) {
                            }
                        }
                        if (i != length) {
                            i++;
                        }
                    }
                }
                return unit;
            case 1:
                ((Channel) obj2).mo743trySendJP2dKIU(obj);
                return unit;
            case 2:
                ((Ref$ObjectRef) obj2).element = Snake.currentValueOf((FocusablePinnableContainerNode) obj, PinnableContainerKt.LocalPinnableContainer);
                return unit;
            case 3:
                LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) ((DerivedSnapshotState) obj2).getValue();
                LazyGridState lazyGridState = (LazyGridState) obj;
                return new LazyGridItemProviderImpl(lazyGridState, lazyGridIntervalContent, new Splitter((IntRange) lazyGridState.scrollPosition.nearestRangeState.getValue(), lazyGridIntervalContent));
            case 4:
                Rect rect = (Rect) obj2;
                if (rect != null) {
                    return rect;
                }
                NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
                if (!nodeCoordinator.getTail().isAttached) {
                    nodeCoordinator = null;
                }
                if (nodeCoordinator != null) {
                    return IntSizeKt.m585Recttz77jQw(0L, IntSizeKt.m587toSizeozmzZPI(nodeCoordinator.measuredSize));
                }
                return null;
            case OffsetKt.Right /* 5 */:
                TextFieldValue textFieldValue = (TextFieldValue) obj2;
                MutableState mutableState = (MutableState) obj;
                if (TextRange.m520equalsimpl0(textFieldValue.selection, ((TextFieldValue) mutableState.getValue()).selection)) {
                    break;
                }
                mutableState.setValue(textFieldValue);
                return unit;
            case OffsetKt.End /* 6 */:
                ((LegacyTextFieldState) obj2).onImeActionPerformed.invoke(new ImeAction(((ImeOptions) obj).imeAction));
                return Boolean.TRUE;
            case 7:
                long j4 = ((IntSize) ((MutableState) obj).getValue()).packedValue;
                SelectionManager selectionManager = (SelectionManager) obj2;
                Selection selection = selectionManager.getSelection();
                if (selection != null) {
                    Handle draggingHandle = selectionManager.getDraggingHandle();
                    int i4 = draggingHandle == null ? -1 : SelectionManagerKt$WhenMappings.$EnumSwitchMapping$0[draggingHandle.ordinal()];
                    if (i4 != -1) {
                        if (i4 == 1) {
                            m180getMagnifierCenterJVtK1S4 = SimpleLayoutKt.m180getMagnifierCenterJVtK1S4(selectionManager, j4, selection.start);
                        } else {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    throw new HttpException();
                                }
                                throw new IllegalStateException("SelectionContainer does not support cursor");
                            }
                            m180getMagnifierCenterJVtK1S4 = SimpleLayoutKt.m180getMagnifierCenterJVtK1S4(selectionManager, j4, selection.end);
                        }
                        j2 = m180getMagnifierCenterJVtK1S4;
                    }
                }
                return new Offset(j2);
            case 8:
                long j5 = ((IntSize) ((MutableState) obj).getValue()).packedValue;
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) obj2;
                Offset m185getCurrentDragPosition_m7T9E = textFieldSelectionManager.m185getCurrentDragPosition_m7T9E();
                if (m185getCurrentDragPosition_m7T9E != null) {
                    LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                    AnnotatedString annotatedString2 = legacyTextFieldState2 != null ? legacyTextFieldState2.textDelegate.text : null;
                    if (annotatedString2 != null && annotatedString2.text.length() != 0) {
                        Handle handle = (Handle) textFieldSelectionManager.draggingHandle$delegate.getValue();
                        int i5 = handle == null ? -1 : TextFieldSelectionManagerKt$WhenMappings.$EnumSwitchMapping$0[handle.ordinal()];
                        if (i5 != -1) {
                            if (i5 == 1 || i5 == 2) {
                                long j6 = textFieldSelectionManager.getValue$foundation_release().selection;
                                int i6 = TextRange.$r8$clinit;
                                j = j6 >> 32;
                            } else {
                                if (i5 != 3) {
                                    throw new HttpException();
                                }
                                long j7 = textFieldSelectionManager.getValue$foundation_release().selection;
                                int i7 = TextRange.$r8$clinit;
                                j = j7 & 4294967295L;
                            }
                            int i8 = (int) j;
                            LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
                            if (legacyTextFieldState3 != null && (layoutResult = legacyTextFieldState3.getLayoutResult()) != null && (legacyTextFieldState = textFieldSelectionManager.state) != null && (annotatedString = legacyTextFieldState.textDelegate.text) != null) {
                                textFieldSelectionManager.offsetMapping.originalToTransformed(i8);
                                int coerceIn = Collections.coerceIn(i8, 0, annotatedString.text.length());
                                float m281getXimpl = Offset.m281getXimpl(layoutResult.m145translateDecorationToInnerCoordinatesMKHz9U$foundation_release(m185getCurrentDragPosition_m7T9E.packedValue));
                                TextLayoutResult textLayoutResult = layoutResult.value;
                                int lineForOffset = textLayoutResult.getLineForOffset(coerceIn);
                                float lineLeft = textLayoutResult.getLineLeft(lineForOffset);
                                float lineRight = textLayoutResult.getLineRight(lineForOffset);
                                float coerceIn2 = Collections.coerceIn(m281getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
                                if (IntSize.m582equalsimpl0(j5, 0L) || Math.abs(m281getXimpl - coerceIn2) <= ((int) (j5 >> 32)) / 2) {
                                    MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
                                    float lineTop = multiParagraph.getLineTop(lineForOffset);
                                    j2 = TsUtil.Offset(coerceIn2, ((multiParagraph.getLineBottom(lineForOffset) - lineTop) / 2) + lineTop);
                                }
                            }
                        }
                    }
                }
                return new Offset(j2);
            case OffsetKt.Start /* 9 */:
                SheetState sheetState = (SheetState) obj2;
                if (((Boolean) sheetState.anchoredDraggableState.confirmValueChange.invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
                    JobKt.launch$default((ContextScope) obj, null, null, new ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$3$1(sheetState, null), 3);
                }
                return Boolean.TRUE;
            case OffsetKt.Left /* 10 */:
                ((CacheDrawModifierNodeImpl) obj2).block.invoke((CacheDrawScope) obj);
                return unit;
            case 11:
                ((Ref$ObjectRef) obj2).element = ((FocusTargetNode) obj).fetchFocusProperties$ui_release();
                return unit;
            case 12:
                NodeChain nodeChain = ((LayoutNode) obj2).nodes;
                if ((((Modifier.Node) nodeChain.head).aggregateChildKindSet & 8) != 0) {
                    for (Modifier.Node node = (TailModifierNode) nodeChain.tail; node != null; node = node.parent) {
                        if ((node.kindSet & 8) != 0) {
                            DelegatingNode delegatingNode = node;
                            ?? r2 = 0;
                            while (delegatingNode != 0) {
                                if (delegatingNode instanceof SemanticsModifierNode) {
                                    SemanticsModifierNode semanticsModifierNode = (SemanticsModifierNode) delegatingNode;
                                    Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj;
                                    if (semanticsModifierNode.getShouldClearDescendantSemantics()) {
                                        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
                                        ref$ObjectRef.element = semanticsConfiguration;
                                        semanticsConfiguration.isClearingSemantics = true;
                                    }
                                    if (semanticsModifierNode.getShouldMergeDescendantSemantics()) {
                                        ((SemanticsConfiguration) ref$ObjectRef.element).isMergingSemanticsOfDescendants = true;
                                    }
                                    semanticsModifierNode.applySemantics((SemanticsConfiguration) ref$ObjectRef.element);
                                } else if ((delegatingNode.kindSet & 8) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                    Modifier.Node node2 = delegatingNode.delegate;
                                    int i9 = 0;
                                    delegatingNode = delegatingNode;
                                    r2 = r2;
                                    while (node2 != null) {
                                        if ((node2.kindSet & 8) != 0) {
                                            i9++;
                                            r2 = r2;
                                            if (i9 == 1) {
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
                                    if (i9 == 1) {
                                    }
                                }
                                delegatingNode = Snake.access$pop(r2);
                            }
                        }
                    }
                }
                return unit;
            case 13:
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = (LayoutNodeLayoutDelegate) obj2;
                NodeCoordinator nodeCoordinator2 = layoutNodeLayoutDelegate.getOuterCoordinator().wrappedBy;
                if (nodeCoordinator2 == null || (placementScope = nodeCoordinator2.placementScope) == null) {
                    placementScope = ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNodeLayoutDelegate.layoutNode)).getPlacementScope();
                }
                LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = (LayoutNodeLayoutDelegate.MeasurePassDelegate) obj;
                Function1 function1 = measurePassDelegate.placeOuterCoordinatorLayerBlock;
                GraphicsLayer graphicsLayer = measurePassDelegate.placeOuterCoordinatorLayer;
                if (graphicsLayer != null) {
                    NodeCoordinator outerCoordinator = layoutNodeLayoutDelegate.getOuterCoordinator();
                    long j8 = measurePassDelegate.placeOuterCoordinatorPosition;
                    float f = measurePassDelegate.placeOuterCoordinatorZIndex;
                    placementScope.getClass();
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, outerCoordinator);
                    outerCoordinator.mo433placeAtf8xVGno(IntOffset.m580plusqkQi6aY(j8, outerCoordinator.apparentToRealOffset), f, graphicsLayer);
                } else if (function1 == null) {
                    NodeCoordinator outerCoordinator2 = layoutNodeLayoutDelegate.getOuterCoordinator();
                    long j9 = measurePassDelegate.placeOuterCoordinatorPosition;
                    float f2 = measurePassDelegate.placeOuterCoordinatorZIndex;
                    placementScope.getClass();
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, outerCoordinator2);
                    outerCoordinator2.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(j9, outerCoordinator2.apparentToRealOffset), f2, (Function1) null);
                } else {
                    NodeCoordinator outerCoordinator3 = layoutNodeLayoutDelegate.getOuterCoordinator();
                    long j10 = measurePassDelegate.placeOuterCoordinatorPosition;
                    float f3 = measurePassDelegate.placeOuterCoordinatorZIndex;
                    placementScope.getClass();
                    Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, outerCoordinator3);
                    outerCoordinator3.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(j10, outerCoordinator3.apparentToRealOffset), f3, function1);
                }
                return unit;
            case 14:
                Function1 rulers = ((PlaceableResult) obj2).result.getRulers();
                if (rulers != null) {
                    final LookaheadCapablePlaceable lookaheadCapablePlaceable = (LookaheadCapablePlaceable) obj;
                    lookaheadCapablePlaceable.getClass();
                    rulers.invoke(new Density() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$rulerScope$1
                        @Override // androidx.compose.ui.unit.Density
                        public final float getDensity() {
                            return LookaheadCapablePlaceable.this.getDensity();
                        }

                        @Override // androidx.compose.ui.unit.Density
                        public final float getFontScale() {
                            return LookaheadCapablePlaceable.this.getFontScale();
                        }
                    });
                }
                return unit;
            case OffsetKt.Horizontal /* 15 */:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj);
                return Boolean.valueOf(dispatchKeyEvent);
            default:
                ScrollObservationScope scrollObservationScope = (ScrollObservationScope) obj2;
                ScrollAxisRange scrollAxisRange = scrollObservationScope.horizontalScrollAxisRange;
                ScrollAxisRange scrollAxisRange2 = scrollObservationScope.verticalScrollAxisRange;
                Float f4 = scrollObservationScope.oldXValue;
                Float f5 = scrollObservationScope.oldYValue;
                float floatValue = (scrollAxisRange == null || f4 == null) ? 0.0f : ((Number) scrollAxisRange.value.invoke()).floatValue() - f4.floatValue();
                float floatValue2 = (scrollAxisRange2 == null || f5 == null) ? 0.0f : ((Number) scrollAxisRange2.value.invoke()).floatValue() - f5.floatValue();
                if (floatValue != 0.0f || floatValue2 != 0.0f) {
                    AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) obj;
                    int semanticsNodeIdToAccessibilityVirtualNodeId = androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(scrollObservationScope.semanticsNodeId);
                    SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.getCurrentSemanticsNodes().get(androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId);
                    if (semanticsNodeWithAdjustedBounds != null) {
                        try {
                            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = androidComposeViewAccessibilityDelegateCompat.currentlyFocusedANI;
                            if (accessibilityNodeInfoCompat != null) {
                                accessibilityNodeInfoCompat.mInfo.setBoundsInScreen(androidComposeViewAccessibilityDelegateCompat.boundsInScreen(semanticsNodeWithAdjustedBounds));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    androidComposeViewAccessibilityDelegateCompat.view.invalidate();
                    SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds2 = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.getCurrentSemanticsNodes().get(semanticsNodeIdToAccessibilityVirtualNodeId);
                    if (semanticsNodeWithAdjustedBounds2 != null && (semanticsNode = semanticsNodeWithAdjustedBounds2.semanticsNode) != null && (layoutNode = semanticsNode.layoutNode) != null) {
                        if (scrollAxisRange != null) {
                            androidComposeViewAccessibilityDelegateCompat.pendingHorizontalScrollEvents.set(semanticsNodeIdToAccessibilityVirtualNodeId, scrollAxisRange);
                        }
                        if (scrollAxisRange2 != null) {
                            androidComposeViewAccessibilityDelegateCompat.pendingVerticalScrollEvents.set(semanticsNodeIdToAccessibilityVirtualNodeId, scrollAxisRange2);
                        }
                        androidComposeViewAccessibilityDelegateCompat.notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
                    }
                }
                if (scrollAxisRange != null) {
                    scrollObservationScope.oldXValue = (Float) scrollAxisRange.value.invoke();
                }
                if (scrollAxisRange2 != null) {
                    scrollObservationScope.oldYValue = (Float) scrollAxisRange2.value.invoke();
                }
                return unit;
        }
    }
}
