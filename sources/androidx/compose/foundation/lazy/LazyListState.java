package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.DummyHandle;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1;
import androidx.compose.ui.node.LayoutNode;
import androidx.core.view.WindowCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import coil.ImageLoader$Builder;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class LazyListState implements ScrollableState {
    public static final LoaderManagerImpl Saver = WindowCompat.listSaver(LazyListState$Companion$Saver$1.INSTANCE, LazyListState$Companion$Saver$2.INSTANCE);
    public AnimationState _scrollDeltaBetweenPasses;
    public final ParcelableSnapshotMutableState canScrollBackward$delegate;
    public final ParcelableSnapshotMutableState canScrollForward$delegate;
    public boolean hasLookaheadPassOccurred;
    public final MutableState measurementScopeInvalidator;
    public final MutableState placementScopeInvalidator;
    public LazyListMeasureResult postLookaheadLayoutInfo;
    public final LazyLayoutPrefetchState prefetchState;
    public LayoutNode remeasurement;
    public final LazyListScrollPosition scrollPosition;
    public float scrollToBeConsumed;
    public final DefaultLazyListPrefetchStrategy prefetchStrategy = new DefaultLazyListPrefetchStrategy(2, 0);
    public final LazyListAnimateScrollScope animateScrollScope = new LazyListAnimateScrollScope(this);
    public final ParcelableSnapshotMutableState layoutInfoState = AnchoredGroupPath.mutableStateOf(LazyListStateKt.EmptyLazyListMeasureResult, NeverEqualPolicy.INSTANCE);
    public final MutableInteractionSourceImpl internalInteractionSource = new MutableInteractionSourceImpl();
    public final DefaultScrollableState scrollableState = new DefaultScrollableState(new Recomposer$effectJob$1$1(11, this));
    public final boolean prefetchingEnabled = true;
    public final LazyListState$remeasurementModifier$1 remeasurementModifier = new LazyListState$remeasurementModifier$1(this, 0);
    public final AwaitFirstLayoutModifier awaitLayoutModifier = new AwaitFirstLayoutModifier();
    public final LazyLayoutItemAnimator itemAnimator = new LazyLayoutItemAnimator();
    public final LazyLayoutBeyondBoundsInfo beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo(0);
    public final ViewModelProvider prefetchScope = new ViewModelProvider(this);
    public final LazyLayoutPinnedItemList pinnedItems = new LazyLayoutPinnedItemList();

    public LazyListState(int i, int i2) {
        MutableState mutableStateOf;
        MutableState mutableStateOf2;
        this.scrollPosition = new LazyListScrollPosition(i, i2, 0);
        this.prefetchState = new LazyLayoutPrefetchState(new SnapshotStateList$addAll$1(i, 1, this));
        mutableStateOf = AnchoredGroupPath.mutableStateOf(Unit.INSTANCE, NeverEqualPolicy.INSTANCE);
        this.measurementScopeInvalidator = mutableStateOf;
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.canScrollForward$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.canScrollBackward$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        mutableStateOf2 = AnchoredGroupPath.mutableStateOf(Unit.INSTANCE, NeverEqualPolicy.INSTANCE);
        this.placementScopeInvalidator = mutableStateOf2;
        this._scrollDeltaBetweenPasses = new AnimationState(VectorConvertersKt.FloatToVector, Float.valueOf(0.0f), new AnimationVector1D(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void applyMeasureResult$foundation_release(LazyListMeasureResult lazyListMeasureResult, boolean z, boolean z2) {
        if (!z && this.hasLookaheadPassOccurred) {
            this.postLookaheadLayoutInfo = lazyListMeasureResult;
            return;
        }
        if (z) {
            this.hasLookaheadPassOccurred = true;
        }
        LazyListMeasuredItem lazyListMeasuredItem = lazyListMeasureResult.firstVisibleItem;
        this.canScrollBackward$delegate.setValue(Boolean.valueOf(((lazyListMeasuredItem != null ? lazyListMeasuredItem.index : 0) == 0 && lazyListMeasureResult.firstVisibleItemScrollOffset == 0) ? false : true));
        this.canScrollForward$delegate.setValue(Boolean.valueOf(lazyListMeasureResult.canScrollForward));
        this.scrollToBeConsumed -= lazyListMeasureResult.consumedScroll;
        this.layoutInfoState.setValue(lazyListMeasureResult);
        LazyListScrollPosition lazyListScrollPosition = this.scrollPosition;
        if (z2) {
            int i = lazyListMeasureResult.firstVisibleItemScrollOffset;
            if (i < 0.0f) {
                lazyListScrollPosition.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
            }
            lazyListScrollPosition.scrollOffset$delegate.setIntValue(i);
        } else {
            lazyListScrollPosition.getClass();
            lazyListScrollPosition.lastKnownFirstItemKey = lazyListMeasuredItem != null ? lazyListMeasuredItem.key : null;
            if (lazyListScrollPosition.hadFirstNotEmptyLayout || lazyListMeasureResult.totalItemsCount > 0) {
                lazyListScrollPosition.hadFirstNotEmptyLayout = true;
                int i2 = lazyListMeasureResult.firstVisibleItemScrollOffset;
                if (i2 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i2 + ')').toString());
                }
                lazyListScrollPosition.update(lazyListMeasuredItem != null ? lazyListMeasuredItem.index : 0, i2);
            }
            if (this.prefetchingEnabled) {
                DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy = this.prefetchStrategy;
                if (defaultLazyListPrefetchStrategy.indexToPrefetch != -1) {
                    ?? r1 = lazyListMeasureResult.visibleItemsInfo;
                    if (!r1.isEmpty()) {
                        if (defaultLazyListPrefetchStrategy.indexToPrefetch != (defaultLazyListPrefetchStrategy.wasScrollingForward ? ((LazyListMeasuredItem) CollectionsKt.last(r1)).index + 1 : ((LazyListMeasuredItem) CollectionsKt.first((List) r1)).index - 1)) {
                            defaultLazyListPrefetchStrategy.indexToPrefetch = -1;
                            LazyLayoutPrefetchState.PrefetchHandle prefetchHandle = (LazyLayoutPrefetchState.PrefetchHandle) defaultLazyListPrefetchStrategy.currentPrefetchHandle;
                            if (prefetchHandle != null) {
                                prefetchHandle.cancel();
                            }
                            defaultLazyListPrefetchStrategy.currentPrefetchHandle = null;
                        }
                    }
                }
            }
        }
        if (z) {
            float mo59toPx0680j_4 = lazyListMeasureResult.density.mo59toPx0680j_4(LazyListStateKt.DeltaThresholdForScrollAnimation);
            float f = lazyListMeasureResult.scrollBackAmount;
            if (f <= mo59toPx0680j_4) {
                return;
            }
            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                float floatValue = ((Number) this._scrollDeltaBetweenPasses.value$delegate.getValue()).floatValue();
                AnimationState animationState = this._scrollDeltaBetweenPasses;
                boolean z3 = animationState.isRunning;
                ContextScope contextScope = lazyListMeasureResult.coroutineScope;
                if (z3) {
                    this._scrollDeltaBetweenPasses = AnimatableKt.copy$default(animationState, floatValue - f);
                    JobKt.launch$default(contextScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$1(this, null), 3);
                } else {
                    this._scrollDeltaBetweenPasses = new AnimationState(VectorConvertersKt.FloatToVector, Float.valueOf(-f), null, 60);
                    JobKt.launch$default(contextScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$2(this, null), 3);
                }
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
            } catch (Throwable th) {
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                throw th;
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.scrollableState.dispatchRawDelta(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
    }

    public final LazyListMeasureResult getLayoutInfo() {
        return (LazyListMeasureResult) this.layoutInfoState.getValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public final void notifyPrefetchOnScroll(float f, LazyListMeasureResult lazyListMeasureResult) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle2;
        DummyHandle dummyHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle3;
        if (this.prefetchingEnabled) {
            DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy = this.prefetchStrategy;
            if (lazyListMeasureResult.visibleItemsInfo.isEmpty()) {
                return;
            }
            boolean z = f < 0.0f;
            ?? r3 = lazyListMeasureResult.visibleItemsInfo;
            int i = z ? ((LazyListMeasuredItem) CollectionsKt.last(r3)).index + 1 : ((LazyListMeasuredItem) CollectionsKt.first((List) r3)).index - 1;
            if (i < 0 || i >= lazyListMeasureResult.totalItemsCount) {
                return;
            }
            if (i != defaultLazyListPrefetchStrategy.indexToPrefetch) {
                if (defaultLazyListPrefetchStrategy.wasScrollingForward != z && (prefetchHandle3 = (LazyLayoutPrefetchState.PrefetchHandle) defaultLazyListPrefetchStrategy.currentPrefetchHandle) != null) {
                    prefetchHandle3.cancel();
                }
                defaultLazyListPrefetchStrategy.wasScrollingForward = z;
                defaultLazyListPrefetchStrategy.indexToPrefetch = i;
                LazyListState lazyListState = (LazyListState) this.prefetchScope.impl;
                Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    long j = ((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).childConstraints;
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    LazyLayoutPrefetchState lazyLayoutPrefetchState = lazyListState.prefetchState;
                    ImageLoader$Builder imageLoader$Builder = lazyLayoutPrefetchState.prefetchHandleProvider;
                    if (imageLoader$Builder != null) {
                        PrefetchHandleProvider$HandleAndRequestImpl prefetchHandleProvider$HandleAndRequestImpl = new PrefetchHandleProvider$HandleAndRequestImpl(imageLoader$Builder, i, j, lazyLayoutPrefetchState.prefetchMetrics);
                        ((PrefetchScheduler) imageLoader$Builder.options).schedulePrefetch(prefetchHandleProvider$HandleAndRequestImpl);
                        dummyHandle = prefetchHandleProvider$HandleAndRequestImpl;
                    } else {
                        dummyHandle = DummyHandle.INSTANCE;
                    }
                    defaultLazyListPrefetchStrategy.currentPrefetchHandle = dummyHandle;
                } catch (Throwable th) {
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            if (!z) {
                if (lazyListMeasureResult.viewportStartOffset - ((LazyListMeasuredItem) CollectionsKt.first((List) r3)).offset >= f || (prefetchHandle = (LazyLayoutPrefetchState.PrefetchHandle) defaultLazyListPrefetchStrategy.currentPrefetchHandle) == null) {
                    return;
                }
                prefetchHandle.markAsUrgent();
                return;
            }
            LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) CollectionsKt.last(r3);
            if (((lazyListMeasuredItem.offset + lazyListMeasuredItem.size) + lazyListMeasureResult.mainAxisItemSpacing) - lazyListMeasureResult.viewportEndOffset >= (-f) || (prefetchHandle2 = (LazyLayoutPrefetchState.PrefetchHandle) defaultLazyListPrefetchStrategy.currentPrefetchHandle) == null) {
                return;
            }
            prefetchHandle2.markAsUrgent();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        LazyListState$scroll$1 lazyListState$scroll$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        DefaultScrollableState defaultScrollableState;
        if (continuation instanceof LazyListState$scroll$1) {
            lazyListState$scroll$1 = (LazyListState$scroll$1) continuation;
            int i2 = lazyListState$scroll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lazyListState$scroll$1.label = i2 - Integer.MIN_VALUE;
                Object obj = lazyListState$scroll$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = lazyListState$scroll$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    lazyListState$scroll$1.L$0 = this;
                    lazyListState$scroll$1.L$1 = mutatePriority;
                    lazyListState$scroll$1.L$2 = function2;
                    lazyListState$scroll$1.label = 1;
                    if (this.awaitLayoutModifier.waitForFirstLayout(lazyListState$scroll$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    function2 = lazyListState$scroll$1.L$2;
                    mutatePriority = lazyListState$scroll$1.L$1;
                    this = lazyListState$scroll$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                defaultScrollableState = this.scrollableState;
                lazyListState$scroll$1.L$0 = null;
                lazyListState$scroll$1.L$1 = null;
                lazyListState$scroll$1.L$2 = null;
                lazyListState$scroll$1.label = 2;
                if (defaultScrollableState.scroll(mutatePriority, function2, lazyListState$scroll$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.INSTANCE;
            }
        }
        lazyListState$scroll$1 = new LazyListState$scroll$1(this, continuation);
        Object obj2 = lazyListState$scroll$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lazyListState$scroll$1.label;
        if (i != 0) {
        }
        defaultScrollableState = this.scrollableState;
        lazyListState$scroll$1.L$0 = null;
        lazyListState$scroll$1.L$1 = null;
        lazyListState$scroll$1.L$2 = null;
        lazyListState$scroll$1.label = 2;
        if (defaultScrollableState.scroll(mutatePriority, function2, lazyListState$scroll$1) == coroutineSingletons) {
        }
        return Unit.INSTANCE;
    }

    public final void snapToItemIndexInternal$foundation_release(int i, int i2, boolean z) {
        LazyListScrollPosition lazyListScrollPosition = this.scrollPosition;
        if (lazyListScrollPosition.index$delegate.getIntValue() != i || lazyListScrollPosition.scrollOffset$delegate.getIntValue() != i2) {
            this.itemAnimator.reset();
        }
        lazyListScrollPosition.update(i, i2);
        lazyListScrollPosition.lastKnownFirstItemKey = null;
        if (!z) {
            this.measurementScopeInvalidator.setValue(Unit.INSTANCE);
        } else {
            LayoutNode layoutNode = this.remeasurement;
            if (layoutNode != null) {
                layoutNode.forceRemeasure();
            }
        }
    }
}
