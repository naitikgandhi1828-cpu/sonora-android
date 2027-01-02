package androidx.compose.material3;

import android.content.ClipDescription;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.MutableScatterMap;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.SizeTransformImpl;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.Transition$animateTo$1$1$1;
import androidx.compose.animation.core.Transition$animateTo$1$1$invoke$$inlined$onDispose$1;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.DefaultDraggableState;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1;
import androidx.compose.foundation.gestures.DraggableNode;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.ExcludeInsets;
import androidx.compose.foundation.layout.InsetsListener;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$1;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.AndroidClipboardManager;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.DefaultMediaNotificationProvider;
import coil.memory.RealWeakMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public final class ScaffoldKt$Scaffold$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $contentWindowInsets;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $safeInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScaffoldKt$Scaffold$1$1(Object obj, int i, Object obj2) {
        super(1);
        this.$r8$classId = i;
        this.$safeInsets = obj;
        this.$contentWindowInsets = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        int i;
        long m278copydBAh8RU$default;
        GraphicsLayer graphicsLayer;
        Placeable placeable;
        boolean z;
        ClipboardManager clipboardManager;
        int i2 = 6;
        int i3 = 5;
        int i4 = 7;
        int i5 = 4;
        final int i6 = 3;
        final int i7 = 2;
        final int i8 = 0;
        r12 = false;
        r12 = false;
        r12 = false;
        r12 = false;
        r12 = false;
        boolean z2 = false;
        r12 = false;
        r12 = false;
        boolean z3 = false;
        final int i9 = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((MutableWindowInsets) this.$safeInsets).insets$delegate.setValue(new ExcludeInsets((WindowInsets) this.$contentWindowInsets, (WindowInsets) obj));
                return Unit.INSTANCE;
            case 1:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                float floatValue = ((ContentTransform) this.$contentWindowInsets).targetContentZIndex$delegate.getFloatValue();
                Placeable placeable2 = (Placeable) this.$safeInsets;
                placementScope.getClass();
                long IntOffset = TsUtil.IntOffset(0, 0);
                Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable2);
                placeable2.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable2.apparentToRealOffset), floatValue, (Function1) null);
                return Unit.INSTANCE;
            case 2:
                Transition.Segment segment = (Transition.Segment) obj;
                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) this.$safeInsets;
                Object initialState = segment.getInitialState();
                MutableScatterMap mutableScatterMap = animatedContentTransitionScopeImpl.targetSizeMap;
                State state = (State) mutableScatterMap.get(initialState);
                long j = state != null ? ((IntSize) state.getValue()).packedValue : 0L;
                State state2 = (State) mutableScatterMap.get(segment.getTargetState());
                long j2 = state2 != null ? ((IntSize) state2.getValue()).packedValue : 0L;
                SizeTransformImpl sizeTransformImpl = (SizeTransformImpl) ((AnimatedContentTransitionScopeImpl.SizeModifier) this.$contentWindowInsets).sizeTransform.getValue();
                if (sizeTransformImpl != null) {
                    FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec) sizeTransformImpl.sizeAnimationSpec.invoke(new IntSize(j), new IntSize(j2));
                    if (finiteAnimationSpec != null) {
                        return finiteAnimationSpec;
                    }
                }
                return AnimatableKt.spring$default(0.0f, 0.0f, null, 7);
            case 3:
                InfiniteTransition infiniteTransition = (InfiniteTransition) this.$safeInsets;
                MutableVector mutableVector = infiniteTransition._animations;
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) this.$contentWindowInsets;
                mutableVector.add(transitionAnimationState);
                infiniteTransition.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(infiniteTransition, 1, transitionAnimationState);
            case 4:
                JobKt.launch$default((ContextScope) this.$safeInsets, null, CoroutineStart.UNDISPATCHED, new Transition$animateTo$1$1$1((Transition) this.$contentWindowInsets, null), 1);
                return new Transition$animateTo$1$1$invoke$$inlined$onDispose$1(0);
            case OffsetKt.Right /* 5 */:
                Transition transition = (Transition) this.$safeInsets;
                SnapshotStateList snapshotStateList = transition._transitions;
                Transition transition2 = (Transition) this.$contentWindowInsets;
                snapshotStateList.add(transition2);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(transition, i7, transition2);
            case OffsetKt.End /* 6 */:
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1((Transition) this.$safeInsets, 3, (Transition.DeferredAnimation) this.$contentWindowInsets);
            case 7:
                Transition transition3 = (Transition) this.$safeInsets;
                SnapshotStateList snapshotStateList2 = transition3._animations;
                Transition.TransitionAnimationState transitionAnimationState2 = (Transition.TransitionAnimationState) this.$contentWindowInsets;
                snapshotStateList2.add(transitionAnimationState2);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(transition3, i5, transitionAnimationState2);
            case 8:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                DrawScope.m383drawPathGBMwjPU$default(layoutNodeDrawScope, ((Outline.Generic) this.$safeInsets).path, (SolidColor) this.$contentWindowInsets, 0.0f, null, 60);
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope2.drawContent();
                DrawScope.m383drawPathGBMwjPU$default(layoutNodeDrawScope2, (AndroidPath) this.$safeInsets, (SolidColor) this.$contentWindowInsets, 0.0f, null, 60);
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                ((MutableInteractionSourceImpl) this.$safeInsets).tryEmit((Interaction) this.$contentWindowInsets);
                return Unit.INSTANCE;
            case 11:
                ((LazyLayoutBeyondBoundsInfo) this.$safeInsets).beyondBoundsItems.remove((ContentInViewNode.Request) this.$contentWindowInsets);
                return Unit.INSTANCE;
            case 12:
                VelocityTracker velocityTracker = (VelocityTracker) this.$safeInsets;
                TextRangeKt.addPointerInputChange(velocityTracker, (PointerInputChange) obj);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalViewConfiguration;
                DragGestureNode dragGestureNode = (DragGestureNode) this.$contentWindowInsets;
                float maximumFlingVelocity = ((ViewConfiguration) Snake.currentValueOf(dragGestureNode, staticProvidableCompositionLocal)).getMaximumFlingVelocity();
                long m413calculateVelocityAH228Gc = velocityTracker.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                VelocityTracker1D velocityTracker1D = velocityTracker.xVelocityTracker;
                ArraysKt.fill(r7, 0, velocityTracker1D.samples.length);
                velocityTracker1D.index = 0;
                VelocityTracker1D velocityTracker1D2 = velocityTracker.yVelocityTracker;
                ArraysKt.fill(r8, 0, velocityTracker1D2.samples.length);
                velocityTracker1D2.index = 0;
                velocityTracker.lastMoveEventTimeStamp = 0L;
                BufferedChannel bufferedChannel = dragGestureNode.channel;
                if (bufferedChannel != null) {
                    DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = DraggableKt.NoOpOnDragStarted;
                    bufferedChannel.mo743trySendJP2dKIU(new DragEvent.DragStopped(FragmentManager$FragmentIntentSenderContract.Velocity(Float.isNaN(Velocity.m596getXimpl(m413calculateVelocityAH228Gc)) ? 0.0f : Velocity.m596getXimpl(m413calculateVelocityAH228Gc), Float.isNaN(Velocity.m597getYimpl(m413calculateVelocityAH228Gc)) ? 0.0f : Velocity.m597getYimpl(m413calculateVelocityAH228Gc))));
                }
                return Unit.INSTANCE;
            case 13:
                long j3 = ((DragEvent.DragDelta) obj).delta;
                DraggableNode draggableNode = (DraggableNode) this.$contentWindowInsets;
                long m286timestuRUvjQ = draggableNode.reverseDirection ? Offset.m286timestuRUvjQ(-1.0f, j3) : Offset.m286timestuRUvjQ(1.0f, j3);
                Orientation orientation = draggableNode.orientation;
                DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$12 = DraggableKt.NoOpOnDragStarted;
                float m282getYimpl = orientation == Orientation.Vertical ? Offset.m282getYimpl(m286timestuRUvjQ) : Offset.m281getXimpl(m286timestuRUvjQ);
                SliderState$dragScope$1 sliderState$dragScope$1 = (SliderState$dragScope$1) this.$safeInsets;
                switch (sliderState$dragScope$1.$r8$classId) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        ((SliderState) sliderState$dragScope$1.this$0).dispatchRawDelta(m282getYimpl);
                        break;
                    case 1:
                        ((DefaultDraggableState) sliderState$dragScope$1.this$0).onDelta.invoke(Float.valueOf(m282getYimpl));
                        break;
                    default:
                        AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) sliderState$dragScope$1.this$0;
                        AnchoredDraggableState$anchoredDragScope$1.dragTo$default(anchoredDraggableState.anchoredDragScope, anchoredDraggableState.newOffsetForDelta$material3_release(m282getYimpl));
                        break;
                }
                return Unit.INSTANCE;
            case 14:
                long j4 = ((DragEvent.DragDelta) obj).delta;
                if (((ScrollingLogic) this.$contentWindowInsets).orientation == Orientation.Horizontal) {
                    i = 1;
                    m278copydBAh8RU$default = Offset.m278copydBAh8RU$default(j4, 0.0f, 1);
                } else {
                    i = 1;
                    m278copydBAh8RU$default = Offset.m278copydBAh8RU$default(j4, 0.0f, 2);
                }
                ScrollingLogic scrollingLogic = ((ScrollingLogic$nestedScrollScope$1) this.$safeInsets).this$0;
                scrollingLogic.latestScrollSource = i;
                OverscrollEffect overscrollEffect = scrollingLogic.overscrollEffect;
                if (overscrollEffect == null || !(scrollingLogic.scrollableState.getCanScrollForward() || scrollingLogic.scrollableState.getCanScrollBackward())) {
                    ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic, scrollingLogic.outerStateScope, m278copydBAh8RU$default, 1);
                } else {
                    overscrollEffect.mo25applyToScrollRhakbz0(m278copydBAh8RU$default, scrollingLogic.latestScrollSource, scrollingLogic.performScrollForOverscroll);
                }
                return Unit.INSTANCE;
            case OffsetKt.Horizontal /* 15 */:
                ((Number) obj).longValue();
                UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) this.$safeInsets;
                float f = updatableAnimationState.value;
                updatableAnimationState.value = 0.0f;
                ((Function1) this.$contentWindowInsets).invoke(Float.valueOf(f));
                return Unit.INSTANCE;
            case 16:
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) this.$safeInsets;
                int i10 = windowInsetsHolder.accessCount;
                View view = (View) this.$contentWindowInsets;
                if (i10 == 0) {
                    int i11 = ViewCompat.$r8$clinit;
                    InsetsListener insetsListener = windowInsetsHolder.insetsListener;
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, insetsListener);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(insetsListener);
                    ViewCompat.setWindowInsetsAnimationCallback(view, insetsListener);
                }
                windowInsetsHolder.accessCount++;
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(windowInsetsHolder, i3, view);
            case 17:
                RealWeakMemoryCache lineConfiguration = ((RealInterceptorChain) this.$safeInsets).getLineConfiguration(((Number) obj).intValue());
                ?? r3 = lineConfiguration.cache;
                ArrayList arrayList = new ArrayList(r3.size());
                int size = r3.size();
                int i12 = lineConfiguration.operationsSinceCleanUp;
                int i13 = 0;
                for (int i14 = 0; i14 < size; i14++) {
                    int i15 = (int) ((GridItemSpan) r3.get(i14)).packedValue;
                    arrayList.add(new Pair(Integer.valueOf(i12), new Constraints(((DefaultMediaNotificationProvider) this.$contentWindowInsets).m636childConstraintsJhjzzOo$foundation_release(i13, i15))));
                    i12++;
                    i13 += i15;
                }
                return arrayList;
            case 18:
                Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
                ArrayList arrayList2 = (ArrayList) this.$safeInsets;
                int size2 = arrayList2.size();
                int i16 = 0;
                while (i16 < size2) {
                    LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) arrayList2.get(i16);
                    if (lazyGridMeasuredItem.mainAxisLayoutSize == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first");
                    }
                    List list = lazyGridMeasuredItem.placeables;
                    int size3 = list.size();
                    int i17 = i8;
                    while (i17 < size3) {
                        Placeable placeable3 = (Placeable) list.get(i17);
                        int i18 = lazyGridMeasuredItem.minMainAxisOffset - placeable3.height;
                        int i19 = lazyGridMeasuredItem.maxMainAxisOffset;
                        long j5 = lazyGridMeasuredItem.offset;
                        LazyLayoutItemAnimation animation = lazyGridMeasuredItem.animator.getAnimation(i17, lazyGridMeasuredItem.key);
                        if (animation != null) {
                            long m580plusqkQi6aY = IntOffset.m580plusqkQi6aY(j5, ((IntOffset) animation.placementDelta$delegate.getValue()).packedValue);
                            int i20 = (int) (j5 & 4294967295L);
                            if (((i20 <= i18 && ((int) (m580plusqkQi6aY & 4294967295L)) <= i18) || (i20 >= i19 && ((int) (m580plusqkQi6aY & 4294967295L)) >= i19)) && ((Boolean) animation.isPlacementAnimationInProgress$delegate.getValue()).booleanValue()) {
                                JobKt.launch$default(animation.coroutineScope, null, null, new LazyLayoutItemAnimation$cancelPlacementAnimation$1(animation, null), 3);
                            }
                            graphicsLayer = animation.layer;
                            j5 = m580plusqkQi6aY;
                        } else {
                            graphicsLayer = null;
                        }
                        if (lazyGridMeasuredItem.reverseLayout) {
                            placeable = placeable3;
                            j5 = TsUtil.IntOffset((int) (j5 >> 32), (lazyGridMeasuredItem.mainAxisLayoutSize - ((int) (j5 & 4294967295L))) - placeable.height);
                        } else {
                            placeable = placeable3;
                        }
                        ArrayList arrayList3 = arrayList2;
                        int i21 = size2;
                        long m580plusqkQi6aY2 = IntOffset.m580plusqkQi6aY(j5, lazyGridMeasuredItem.visualOffset);
                        if (animation != null) {
                            animation.finalOffset = m580plusqkQi6aY2;
                        }
                        if (graphicsLayer != null) {
                            placementScope2.getClass();
                            Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope2, placeable);
                            placeable.mo433placeAtf8xVGno(IntOffset.m580plusqkQi6aY(m580plusqkQi6aY2, placeable.apparentToRealOffset), 0.0f, graphicsLayer);
                        } else {
                            Placeable.PlacementScope.m437placeWithLayeraW9wM$default(placementScope2, placeable, m580plusqkQi6aY2);
                        }
                        i17++;
                        i9 = 1;
                        size2 = i21;
                        arrayList2 = arrayList3;
                    }
                    i16 += i9;
                    i8 = 0;
                    arrayList2 = arrayList2;
                }
                ((MutableState) this.$contentWindowInsets).getValue();
                return Unit.INSTANCE;
            case 19:
                LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) this.$safeInsets;
                LinkedHashSet linkedHashSet = lazySaveableStateHolder.previouslyComposedKeys;
                Object obj2 = this.$contentWindowInsets;
                linkedHashSet.remove(obj2);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(lazySaveableStateHolder, i2, obj2);
            case 20:
                KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                if (((LegacyTextFieldState) this.$safeInsets).getHandleState() == HandleState.Selection && keyEvent.getKeyCode() == 4 && KeyEventType.m400equalsimpl0(KeyEventType.m402getTypeZmokQxo(keyEvent), 1)) {
                    ((TextFieldSelectionManager) this.$contentWindowInsets).m184deselect_kEHs6E$foundation_release(null);
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 21:
                KeyEvent keyEvent2 = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                InputDevice device = keyEvent2.getDevice();
                if (device != null && device.supportsSource(513) && !device.isVirtual() && KeyEventType.m400equalsimpl0(KeyEventType.m402getTypeZmokQxo(keyEvent2), 2) && keyEvent2.getSource() != 257) {
                    boolean m133access$isKeyCodeYhN2O0w = BasicTextKt.m133access$isKeyCodeYhN2O0w(keyEvent2, 19);
                    FocusOwner focusOwner = (FocusOwner) this.$safeInsets;
                    if (m133access$isKeyCodeYhN2O0w) {
                        z2 = ((FocusOwnerImpl) focusOwner).m259moveFocus3ESFkO8(5);
                    } else if (BasicTextKt.m133access$isKeyCodeYhN2O0w(keyEvent2, 20)) {
                        z2 = ((FocusOwnerImpl) focusOwner).m259moveFocus3ESFkO8(6);
                    } else if (BasicTextKt.m133access$isKeyCodeYhN2O0w(keyEvent2, 21)) {
                        z2 = ((FocusOwnerImpl) focusOwner).m259moveFocus3ESFkO8(3);
                    } else if (BasicTextKt.m133access$isKeyCodeYhN2O0w(keyEvent2, 22)) {
                        z2 = ((FocusOwnerImpl) focusOwner).m259moveFocus3ESFkO8(4);
                    } else if (BasicTextKt.m133access$isKeyCodeYhN2O0w(keyEvent2, 23)) {
                        SoftwareKeyboardController softwareKeyboardController = ((LegacyTextFieldState) this.$contentWindowInsets).keyboardController;
                        if (softwareKeyboardController != null) {
                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                        }
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 22:
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1((MutableState) this.$safeInsets, i4, (MutableInteractionSourceImpl) this.$contentWindowInsets);
            case 23:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                if (((MouseSelectionObserver) this.$safeInsets).mo170onDrag3MmeM6k(pointerInputChange.position, (SelectionAdjustment$Companion$$ExternalSyntheticLambda0) this.$contentWindowInsets)) {
                    pointerInputChange.consume();
                }
                return Unit.INSTANCE;
            case 24:
                Selection selection = (Selection) obj;
                ((SelectionManager) this.$safeInsets).setSelection(selection);
                ((Function1) this.$contentWindowInsets).invoke(selection);
                return Unit.INSTANCE;
            case 25:
                ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
                final SelectionManager selectionManager = (SelectionManager) this.$contentWindowInsets;
                boolean isNonEmptySelection$foundation_release = selectionManager.isNonEmptySelection$foundation_release();
                ContextMenu_androidKt$TextItem$1 contextMenu_androidKt$TextItem$1 = new ContextMenu_androidKt$TextItem$1(2);
                final ContextMenuState contextMenuState = (ContextMenuState) this.$safeInsets;
                ContextMenuScope.item$default(contextMenuScope, contextMenu_androidKt$TextItem$1, isNonEmptySelection$foundation_release, new Function0() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i8) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                selectionManager.copy$foundation_release();
                                TextRangeKt.close(contextMenuState);
                                break;
                            default:
                                selectionManager.selectAll$foundation_release();
                                TextRangeKt.close(contextMenuState);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                Unit unit = Unit.INSTANCE;
                ContextMenuScope.item$default(contextMenuScope, new ContextMenu_androidKt$TextItem$1(4), !selectionManager.isEntireContainerSelected$foundation_release(), new Function0() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i9) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                selectionManager.copy$foundation_release();
                                TextRangeKt.close(contextMenuState);
                                break;
                            default:
                                selectionManager.selectAll$foundation_release();
                                TextRangeKt.close(contextMenuState);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                CollectionsKt__CollectionsKt.listOf((Object[]) new Unit[]{unit, unit});
                return unit;
            case 26:
                ContextMenuScope contextMenuScope2 = (ContextMenuScope) obj;
                final TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.$safeInsets;
                boolean m521getCollapsedimpl = TextRange.m521getCollapsedimpl(textFieldSelectionManager.getValue$foundation_release().selection);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldSelectionManager.editable$delegate;
                boolean z4 = !m521getCollapsedimpl && ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
                ContextMenu_androidKt$TextItem$1 contextMenu_androidKt$TextItem$12 = new ContextMenu_androidKt$TextItem$1(1);
                final ContextMenuState contextMenuState2 = (ContextMenuState) this.$contentWindowInsets;
                ContextMenuScope.item$default(contextMenuScope2, contextMenu_androidKt$TextItem$12, z4, new Function0() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i8) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                textFieldSelectionManager.cut$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 1:
                                textFieldSelectionManager.copy$foundation_release(false);
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 2:
                                textFieldSelectionManager.paste$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            default:
                                textFieldSelectionManager.selectAll$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                ContextMenuScope.item$default(contextMenuScope2, new ContextMenu_androidKt$TextItem$1(2), !m521getCollapsedimpl, new Function0() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i9) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                textFieldSelectionManager.cut$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 1:
                                textFieldSelectionManager.copy$foundation_release(false);
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 2:
                                textFieldSelectionManager.paste$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            default:
                                textFieldSelectionManager.selectAll$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() && (clipboardManager = textFieldSelectionManager.clipboardManager) != null) {
                    ClipDescription primaryClipDescription = ((AndroidClipboardManager) clipboardManager).clipboardManager.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        z = true;
                        ContextMenuScope.item$default(contextMenuScope2, new ContextMenu_androidKt$TextItem$1(3), z, new Function0() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i7) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        textFieldSelectionManager.cut$foundation_release();
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                    case 1:
                                        textFieldSelectionManager.copy$foundation_release(false);
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                    case 2:
                                        textFieldSelectionManager.paste$foundation_release();
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                    default:
                                        textFieldSelectionManager.selectAll$foundation_release();
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        ContextMenuScope.item$default(contextMenuScope2, new ContextMenu_androidKt$TextItem$1(4), TextRange.m522getLengthimpl(textFieldSelectionManager.getValue$foundation_release().selection) != textFieldSelectionManager.getValue$foundation_release().annotatedString.text.length(), new Function0() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i6) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        textFieldSelectionManager.cut$foundation_release();
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                    case 1:
                                        textFieldSelectionManager.copy$foundation_release(false);
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                    case 2:
                                        textFieldSelectionManager.paste$foundation_release();
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                    default:
                                        textFieldSelectionManager.selectAll$foundation_release();
                                        TextRangeKt.close(contextMenuState2);
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }
                z = false;
                ContextMenuScope.item$default(contextMenuScope2, new ContextMenu_androidKt$TextItem$1(3), z, new Function0() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i7) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                textFieldSelectionManager.cut$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 1:
                                textFieldSelectionManager.copy$foundation_release(false);
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 2:
                                textFieldSelectionManager.paste$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            default:
                                textFieldSelectionManager.selectAll$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                ContextMenuScope.item$default(contextMenuScope2, new ContextMenu_androidKt$TextItem$1(4), TextRange.m522getLengthimpl(textFieldSelectionManager.getValue$foundation_release().selection) != textFieldSelectionManager.getValue$foundation_release().annotatedString.text.length(), new Function0() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i6) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                textFieldSelectionManager.cut$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 1:
                                textFieldSelectionManager.copy$foundation_release(false);
                                TextRangeKt.close(contextMenuState2);
                                break;
                            case 2:
                                textFieldSelectionManager.paste$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                            default:
                                textFieldSelectionManager.selectAll$foundation_release();
                                TextRangeKt.close(contextMenuState2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            case 27:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                float floatValue2 = ((SheetState) this.$safeInsets).anchoredDraggableState.offset$delegate.getFloatValue();
                float m292getHeightimpl = Size.m292getHeightimpl(reusableGraphicsLayerScope.size);
                if (!Float.isNaN(floatValue2) && !Float.isNaN(m292getHeightimpl) && m292getHeightimpl != 0.0f) {
                    float floatValue3 = ((Number) ((Animatable) this.$contentWindowInsets).getValue()).floatValue();
                    reusableGraphicsLayerScope.setScaleX(ModalBottomSheetKt.access$calculatePredictiveBackScaleX(reusableGraphicsLayerScope, floatValue3));
                    reusableGraphicsLayerScope.setScaleY(ModalBottomSheetKt.access$calculatePredictiveBackScaleY(reusableGraphicsLayerScope, floatValue3));
                    reusableGraphicsLayerScope.m352setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, (floatValue2 + m292getHeightimpl) / m292getHeightimpl));
                }
                return Unit.INSTANCE;
            case 28:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TraversalIndex;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[9];
                semanticsPropertyKey.setValue(semanticsConfiguration, Float.valueOf(1.0f));
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, (String) this.$safeInsets);
                semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(null, new ModalBottomSheetKt$Scrim$dismissSheet$2$1$1((Function0) this.$contentWindowInsets, 0)));
                return Unit.INSTANCE;
            default:
                BroadcastFrameClock broadcastFrameClock = (BroadcastFrameClock) this.$safeInsets;
                Object obj3 = broadcastFrameClock.lock;
                BroadcastFrameClock.FrameAwaiter frameAwaiter = (BroadcastFrameClock.FrameAwaiter) this.$contentWindowInsets;
                synchronized (obj3) {
                    broadcastFrameClock.awaiters.remove(frameAwaiter);
                    if (broadcastFrameClock.awaiters.isEmpty()) {
                        broadcastFrameClock.hasAwaitersUnlocked.set(0);
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
