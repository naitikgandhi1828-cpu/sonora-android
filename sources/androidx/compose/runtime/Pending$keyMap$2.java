package androidx.compose.runtime;

import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.CombinedClickableNodeImpl;
import androidx.compose.foundation.FocusableNode;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableNode;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.selection.ToggleableNode;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.foundation.text.modifiers.TextStringSimpleNode;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.material.ripple.AndroidRippleIndicationInstance;
import androidx.compose.material.ripple.AndroidRippleNode;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.SwipeToDismissBoxKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusRequester$focus$1;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.loader.app.LoaderManagerImpl;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableList;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class Pending$keyMap$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Pending$keyMap$2(int i, Object obj) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:261:0x0370, code lost:
    
        continue;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fc  */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.KeyInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object[]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        boolean z;
        boolean requestFocus;
        float f;
        TopAppBarState topAppBarState;
        Function0 function0;
        CancellableContinuation deriveStateLocked;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Pending pending = (Pending) this.this$0;
                MutableScatterMap mutableScatterMap = new MutableScatterMap(pending.keyInfos.size());
                ArrayList arrayList = pending.keyInfos;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ?? r5 = (KeyInfo) arrayList.get(i);
                    Object obj = r5.objectKey;
                    int i2 = r5.key;
                    Object joinedKey = obj != null ? new JoinedKey(Integer.valueOf(i2), r5.objectKey) : Integer.valueOf(i2);
                    int findInsertIndex = mutableScatterMap.findInsertIndex(joinedKey);
                    boolean z2 = findInsertIndex < 0;
                    Object obj2 = z2 ? null : mutableScatterMap.values[findInsertIndex];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof KMappedMarker) && !(obj2 instanceof KMutableList))) {
                            r5 = CollectionsKt__CollectionsKt.mutableListOf(obj2, r5);
                        } else {
                            List asMutableList = TypeIntrinsics.asMutableList(obj2);
                            asMutableList.add(r5);
                            r5 = asMutableList;
                        }
                    }
                    if (z2) {
                        int i3 = ~findInsertIndex;
                        mutableScatterMap.keys[i3] = joinedKey;
                        mutableScatterMap.values[i3] = r5;
                    } else {
                        mutableScatterMap.values[findInsertIndex] = r5;
                    }
                }
                return new MutableScatterMultiMap(mutableScatterMap);
            case 1:
                return Float.valueOf(AnimatableKt.getDurationScale(((CoroutineScope) this.this$0).getCoroutineContext()));
            case 2:
                ((AbstractClickableNode) this.this$0).onClick.invoke();
                return Boolean.TRUE;
            case 3:
                Function0 function02 = ((CombinedClickableNodeImpl) this.this$0).onLongClick;
                if (function02 != null) {
                    function02.invoke();
                }
                return Boolean.TRUE;
            case 4:
                FocusableNode focusableNode = (FocusableNode) this.this$0;
                Modifier.Node node = focusableNode.node;
                MutableVector mutableVector = null;
                while (true) {
                    FocusRequester$focus$1 focusRequester$focus$1 = FocusRequester$focus$1.INSTANCE$4;
                    z = false;
                    int i4 = 0;
                    if (node == null) {
                        Modifier.Node node2 = focusableNode.node;
                        if (!node2.isAttached) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                        Modifier.Node node3 = node2.child;
                        if (node3 == null) {
                            Snake.access$addLayoutNodeChildren(mutableVector2, node2);
                        } else {
                            mutableVector2.add(node3);
                        }
                        while (mutableVector2.isNotEmpty()) {
                            Modifier.Node node4 = (Modifier.Node) mutableVector2.removeAt(mutableVector2.size - 1);
                            if ((node4.aggregateChildKindSet & 1024) == 0) {
                                Snake.access$addLayoutNodeChildren(mutableVector2, node4);
                            } else {
                                while (true) {
                                    if (node4 == null) {
                                        break;
                                    }
                                    if ((node4.kindSet & 1024) != 0) {
                                        MutableVector mutableVector3 = null;
                                        while (node4 != null) {
                                            if (node4 instanceof FocusTargetNode) {
                                                FocusTargetNode focusTargetNode = (FocusTargetNode) node4;
                                                requestFocus = focusTargetNode.fetchFocusProperties$ui_release().canFocus ? FocusTraversalKt.requestFocus(focusTargetNode) : FocusTraversalKt.m262findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, 7, focusRequester$focus$1);
                                            } else {
                                                if ((node4.kindSet & 1024) != 0 && (node4 instanceof DelegatingNode)) {
                                                    int i5 = 0;
                                                    for (Modifier.Node node5 = ((DelegatingNode) node4).delegate; node5 != null; node5 = node5.child) {
                                                        if ((node5.kindSet & 1024) != 0) {
                                                            i5++;
                                                            if (i5 == 1) {
                                                                node4 = node5;
                                                            } else {
                                                                if (mutableVector3 == null) {
                                                                    mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                                }
                                                                if (node4 != null) {
                                                                    mutableVector3.add(node4);
                                                                    node4 = null;
                                                                }
                                                                mutableVector3.add(node5);
                                                            }
                                                        }
                                                    }
                                                    if (i5 == 1) {
                                                    }
                                                }
                                                node4 = Snake.access$pop(mutableVector3);
                                            }
                                        }
                                    } else {
                                        node4 = node4.child;
                                    }
                                }
                            }
                        }
                    } else if (node instanceof FocusTargetNode) {
                        FocusTargetNode focusTargetNode2 = (FocusTargetNode) node;
                        requestFocus = focusTargetNode2.fetchFocusProperties$ui_release().canFocus ? FocusTraversalKt.requestFocus(focusTargetNode2) : FocusTraversalKt.m262findChildCorrespondingToFocusEnterOMvw8(focusTargetNode2, 7, focusRequester$focus$1);
                    } else {
                        if ((node.kindSet & 1024) != 0 && (node instanceof DelegatingNode)) {
                            for (Modifier.Node node6 = ((DelegatingNode) node).delegate; node6 != null; node6 = node6.child) {
                                if ((node6.kindSet & 1024) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        node = node6;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (node != null) {
                                            mutableVector.add(node);
                                            node = null;
                                        }
                                        mutableVector.add(node6);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        node = Snake.access$pop(mutableVector);
                    }
                }
                z = requestFocus;
                return Boolean.valueOf(z);
            case OffsetKt.Right /* 5 */:
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                ScrollableNode scrollableNode = (ScrollableNode) this.this$0;
                scrollableNode.defaultFlingBehavior.flingDecay = new DecayAnimationSpecImpl(new DrawResult((Density) Snake.currentValueOf(scrollableNode, staticProvidableCompositionLocal)));
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                LazyLayoutItemAnimator.DisplayingDisappearingItemsNode displayingDisappearingItemsNode = ((LazyLayoutItemAnimator) this.this$0).displayingNode;
                if (displayingDisappearingItemsNode != null) {
                    Snake.invalidateDraw(displayingDisappearingItemsNode);
                }
                return Unit.INSTANCE;
            case 7:
                return new LazySaveableStateHolder((SaveableStateRegistry) this.this$0, EmptyMap.INSTANCE);
            case 8:
                ((ToggleableNode) this.this$0).onValueChange.invoke(Boolean.valueOf(!r0.value));
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                AtomicLong atomicLong = ((SelectionRegistrarImpl) ((SelectionRegistrar) this.this$0)).incrementId;
                long andIncrement = atomicLong.getAndIncrement();
                while (andIncrement == 0) {
                    andIncrement = atomicLong.getAndIncrement();
                }
                return Long.valueOf(andIncrement);
            case OffsetKt.Left /* 10 */:
                return ((LegacyTextFieldState) this.this$0).getLayoutResult();
            case 11:
                return new TextFieldScrollerPosition((Orientation) this.this$0, 0.0f);
            case 12:
                Object systemService = ((View) ((LoaderManagerImpl) this.this$0).mLifecycleOwner).getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 13:
                return new BaseInputConnection(((LegacyTextInputMethodRequest) this.this$0).view, false);
            case 14:
                TextAnnotatedStringNode textAnnotatedStringNode = (TextAnnotatedStringNode) this.this$0;
                textAnnotatedStringNode.textSubstitution = null;
                Snake.invalidateSemantics(textAnnotatedStringNode);
                Snake.invalidateMeasurement(textAnnotatedStringNode);
                Snake.invalidateDraw(textAnnotatedStringNode);
                return Boolean.TRUE;
            case OffsetKt.Horizontal /* 15 */:
                TextStringSimpleNode textStringSimpleNode = (TextStringSimpleNode) this.this$0;
                textStringSimpleNode.textSubstitution = null;
                Snake.invalidateSemantics(textStringSimpleNode);
                Snake.invalidateMeasurement(textStringSimpleNode);
                Snake.invalidateDraw(textStringSimpleNode);
                return Boolean.TRUE;
            case 16:
                ((AndroidRippleIndicationInstance) this.this$0).invalidateTick$delegate.setValue(Boolean.valueOf(!((Boolean) r0.invalidateTick$delegate.getValue()).booleanValue()));
                return Unit.INSTANCE;
            case 17:
                Snake.invalidateDraw((AndroidRippleNode) this.this$0);
                return Unit.INSTANCE;
            case 18:
                Request.Builder builder = (Request.Builder) this.this$0;
                if (builder != null && (topAppBarState = (TopAppBarState) builder.url) != null) {
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = topAppBarState.heightOffsetLimit$delegate;
                    if (parcelableSnapshotMutableFloatState.getFloatValue() != 0.0f) {
                        f = 1 - (Collections.coerceIn(parcelableSnapshotMutableFloatState.getFloatValue() - topAppBarState.contentOffset$delegate.getFloatValue(), parcelableSnapshotMutableFloatState.getFloatValue(), 0.0f) / parcelableSnapshotMutableFloatState.getFloatValue());
                        return Float.valueOf(f > 0.01f ? 1.0f : 0.0f);
                    }
                }
                f = 0.0f;
                return Float.valueOf(f > 0.01f ? 1.0f : 0.0f);
            case 19:
                return Float.valueOf(((Density) this.this$0).mo59toPx0680j_4(125));
            case 20:
                SliderState sliderState = (SliderState) this.this$0;
                if (!((Boolean) sliderState.isDragging$delegate.getValue()).booleanValue() && (function0 = sliderState.onValueChangeFinished) != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 21:
                return Float.valueOf(((SwipeToDismissBoxState) this.this$0).density.mo59toPx0680j_4(SwipeToDismissBoxKt.DismissVelocityThreshold));
            case 22:
                return Float.valueOf(((Number) ((PullToRefreshStateImpl) ((PullToRefreshState) this.this$0)).anim.getValue()).floatValue());
            case 23:
                Recomposer recomposer = (Recomposer) this.this$0;
                synchronized (recomposer.stateLock) {
                    deriveStateLocked = recomposer.deriveStateLocked();
                    if (((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                        Throwable th = recomposer.closeCause;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (deriveStateLocked != null) {
                    ((CancellableContinuationImpl) deriveStateLocked).resumeWith(Unit.INSTANCE);
                }
                return Unit.INSTANCE;
            case 24:
                SaveableHolder saveableHolder = (SaveableHolder) this.this$0;
                Saver saver = saveableHolder.saver;
                Object obj3 = saveableHolder.value;
                if (obj3 != null) {
                    return saver.save(saveableHolder, obj3);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 25:
                break;
            case 26:
                VectorPainter vectorPainter = (VectorPainter) this.this$0;
                int i6 = vectorPainter.drawCount;
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = vectorPainter.invalidateCount$delegate;
                if (i6 == parcelableSnapshotMutableIntState.getIntValue()) {
                    parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                }
                return Unit.INSTANCE;
            case 27:
                return (CoroutineScope) ((ImageLoader$Builder) this.this$0).options;
            case 28:
                return ((NestedScrollNode) this.this$0).getNestedCoroutineScope();
            default:
                LayoutNodeSubcompositionsState state = ((SubcomposeLayoutState) this.this$0).getState();
                LayoutNode layoutNode = state.root;
                if (state.reusableCount != ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size) {
                    Iterator it = state.nodeToNodeState.entrySet().iterator();
                    while (it.hasNext()) {
                        ((LayoutNodeSubcompositionsState.NodeState) ((Map.Entry) it.next()).getValue()).forceRecompose = true;
                    }
                    if (!layoutNode.layoutDelegate.measurePending) {
                        LayoutNode.requestRemeasure$ui_release$default(layoutNode, false, 7);
                    }
                }
                return Unit.INSTANCE;
        }
        do {
            SnapshotStateObserver snapshotStateObserver = (SnapshotStateObserver) this.this$0;
            synchronized (snapshotStateObserver.observedScopeMaps) {
                if (!snapshotStateObserver.sendingNotifications) {
                    snapshotStateObserver.sendingNotifications = true;
                    try {
                        MutableVector mutableVector4 = snapshotStateObserver.observedScopeMaps;
                        int i7 = mutableVector4.size;
                        if (i7 > 0) {
                            Object[] objArr4 = mutableVector4.content;
                            int i8 = 0;
                            while (true) {
                                SnapshotStateObserver.ObservedScopeMap observedScopeMap = (SnapshotStateObserver.ObservedScopeMap) objArr4[i8];
                                MutableScatterSet mutableScatterSet = observedScopeMap.invalidated;
                                Object[] objArr5 = mutableScatterSet.elements;
                                long[] jArr = mutableScatterSet.metadata;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i9 = 0;
                                    while (true) {
                                        long j = jArr[i9];
                                        objArr = objArr4;
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i10 = 8;
                                            int i11 = 8 - ((~(i9 - length)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j & 255) < 128) {
                                                    objArr3 = objArr5;
                                                    observedScopeMap.onChanged.invoke(objArr5[(i9 << 3) + i12]);
                                                    i10 = 8;
                                                } else {
                                                    objArr3 = objArr5;
                                                }
                                                j >>= i10;
                                                i12++;
                                                objArr5 = objArr3;
                                            }
                                            objArr2 = objArr5;
                                            if (i11 == i10) {
                                            }
                                        } else {
                                            objArr2 = objArr5;
                                        }
                                        if (i9 != length) {
                                            i9++;
                                            objArr4 = objArr;
                                            objArr5 = objArr2;
                                        }
                                    }
                                } else {
                                    objArr = objArr4;
                                }
                                mutableScatterSet.clear();
                                i8++;
                                if (i8 < i7) {
                                    objArr4 = objArr;
                                }
                            }
                        }
                        snapshotStateObserver.sendingNotifications = false;
                    } catch (Throwable th2) {
                        snapshotStateObserver.sendingNotifications = false;
                        throw th2;
                    }
                }
            }
        } while (SnapshotStateObserver.access$drainChanges((SnapshotStateObserver) this.this$0));
        return Unit.INSTANCE;
    }
}
