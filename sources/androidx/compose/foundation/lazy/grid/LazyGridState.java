package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.DefaultLazyListPrefetchStrategy;
import androidx.compose.foundation.lazy.LazyListScrollPosition;
import androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1;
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
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.core.view.WindowCompat;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class LazyGridState implements ScrollableState {
    public static final LoaderManagerImpl Saver = WindowCompat.listSaver(LazyGridState$Companion$Saver$1.INSTANCE, LazyGridState$Companion$Saver$2.INSTANCE);
    public final ParcelableSnapshotMutableState canScrollBackward$delegate;
    public final ParcelableSnapshotMutableState canScrollForward$delegate;
    public final MutableState measurementScopeInvalidator;
    public final MutableState placementScopeInvalidator;
    public final LazyLayoutPrefetchState prefetchState;
    public LayoutNode remeasurement;
    public final LazyListScrollPosition scrollPosition;
    public float scrollToBeConsumed;
    public final DefaultLazyListPrefetchStrategy prefetchStrategy = new DefaultLazyListPrefetchStrategy(2, 1);
    public final ParcelableSnapshotMutableState layoutInfoState = AnchoredGroupPath.mutableStateOf(LazyGridStateKt.EmptyLazyGridLayoutInfo, NeverEqualPolicy.INSTANCE);
    public final MutableInteractionSourceImpl internalInteractionSource = new MutableInteractionSourceImpl();
    public final DefaultScrollableState scrollableState = new DefaultScrollableState(new Recomposer$effectJob$1$1(12, this));
    public final boolean prefetchingEnabled = true;
    public final LazyListState$remeasurementModifier$1 remeasurementModifier = new LazyListState$remeasurementModifier$1(this, 1);
    public final AwaitFirstLayoutModifier awaitLayoutModifier = new AwaitFirstLayoutModifier();
    public final LazyLayoutItemAnimator itemAnimator = new LazyLayoutItemAnimator();
    public final LazyLayoutBeyondBoundsInfo beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo(0);
    public final DrawResult prefetchScope = new DrawResult(this);
    public final LazyLayoutPinnedItemList pinnedItems = new LazyLayoutPinnedItemList();

    public LazyGridState(int i, int i2) {
        MutableState mutableStateOf;
        MutableState mutableStateOf2;
        this.scrollPosition = new LazyListScrollPosition(i, i2, 1);
        this.prefetchState = new LazyLayoutPrefetchState(new SnapshotStateList$addAll$1(i, 2, this));
        mutableStateOf = AnchoredGroupPath.mutableStateOf(Unit.INSTANCE, NeverEqualPolicy.INSTANCE);
        this.placementScopeInvalidator = mutableStateOf;
        mutableStateOf2 = AnchoredGroupPath.mutableStateOf(Unit.INSTANCE, NeverEqualPolicy.INSTANCE);
        this.measurementScopeInvalidator = mutableStateOf2;
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.canScrollForward$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.canScrollBackward$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8  */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void applyMeasureResult$foundation_release(LazyGridMeasureResult lazyGridMeasureResult, boolean z) {
        Object obj;
        int i;
        int i2;
        int i3;
        this.scrollToBeConsumed -= lazyGridMeasureResult.consumedScroll;
        this.layoutInfoState.setValue(lazyGridMeasureResult);
        int i4 = 0;
        LazyGridMeasuredLine lazyGridMeasuredLine = lazyGridMeasureResult.firstVisibleLine;
        this.canScrollBackward$delegate.setValue(Boolean.valueOf(((lazyGridMeasuredLine != null ? lazyGridMeasuredLine.index : 0) == 0 && lazyGridMeasureResult.firstVisibleLineScrollOffset == 0) ? false : true));
        this.canScrollForward$delegate.setValue(Boolean.valueOf(lazyGridMeasureResult.canScrollForward));
        LazyListScrollPosition lazyListScrollPosition = this.scrollPosition;
        if (z) {
            int i5 = lazyGridMeasureResult.firstVisibleLineScrollOffset;
            if (i5 >= 0.0f) {
                lazyListScrollPosition.scrollOffset$delegate.setIntValue(i5);
                return;
            }
            lazyListScrollPosition.getClass();
            throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
        }
        lazyListScrollPosition.getClass();
        if (lazyGridMeasuredLine != null) {
            LazyGridMeasuredItem[] lazyGridMeasuredItemArr = lazyGridMeasuredLine.items;
            LazyGridMeasuredItem lazyGridMeasuredItem = lazyGridMeasuredItemArr.length == 0 ? null : lazyGridMeasuredItemArr[0];
            if (lazyGridMeasuredItem != null) {
                obj = lazyGridMeasuredItem.key;
                lazyListScrollPosition.lastKnownFirstItemKey = obj;
                if (!lazyListScrollPosition.hadFirstNotEmptyLayout || lazyGridMeasureResult.totalItemsCount > 0) {
                    lazyListScrollPosition.hadFirstNotEmptyLayout = true;
                    i = lazyGridMeasureResult.firstVisibleLineScrollOffset;
                    if (i >= 0.0f) {
                        throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
                    }
                    if (lazyGridMeasuredLine != null) {
                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr2 = lazyGridMeasuredLine.items;
                        LazyGridMeasuredItem lazyGridMeasuredItem2 = lazyGridMeasuredItemArr2.length != 0 ? lazyGridMeasuredItemArr2[0] : null;
                        if (lazyGridMeasuredItem2 != null) {
                            i2 = lazyGridMeasuredItem2.index;
                            lazyListScrollPosition.update(i2, i);
                        }
                    }
                    i2 = 0;
                    lazyListScrollPosition.update(i2, i);
                }
                if (this.prefetchingEnabled) {
                    DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy = this.prefetchStrategy;
                    if (defaultLazyListPrefetchStrategy.indexToPrefetch != -1) {
                        ?? r11 = lazyGridMeasureResult.visibleItemsInfo;
                        if (r11.isEmpty()) {
                            return;
                        }
                        boolean z2 = defaultLazyListPrefetchStrategy.wasScrollingForward;
                        Orientation orientation = Orientation.Vertical;
                        Orientation orientation2 = lazyGridMeasureResult.orientation;
                        if (z2) {
                            LazyGridMeasuredItem lazyGridMeasuredItem3 = (LazyGridMeasuredItem) CollectionsKt.last(r11);
                            i3 = (orientation2 == orientation ? lazyGridMeasuredItem3.row : lazyGridMeasuredItem3.column) + 1;
                        } else {
                            LazyGridMeasuredItem lazyGridMeasuredItem4 = (LazyGridMeasuredItem) CollectionsKt.first((List) r11);
                            i3 = (orientation2 == orientation ? lazyGridMeasuredItem4.row : lazyGridMeasuredItem4.column) - 1;
                        }
                        if (defaultLazyListPrefetchStrategy.indexToPrefetch != i3) {
                            defaultLazyListPrefetchStrategy.indexToPrefetch = -1;
                            MutableVector mutableVector = (MutableVector) defaultLazyListPrefetchStrategy.currentPrefetchHandle;
                            int i6 = mutableVector.size;
                            if (i6 > 0) {
                                Object[] objArr = mutableVector.content;
                                do {
                                    ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i4]).cancel();
                                    i4++;
                                } while (i4 < i6);
                            }
                            mutableVector.clear();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        obj = null;
        lazyListScrollPosition.lastKnownFirstItemKey = obj;
        if (!lazyListScrollPosition.hadFirstNotEmptyLayout) {
        }
        lazyListScrollPosition.hadFirstNotEmptyLayout = true;
        i = lazyGridMeasureResult.firstVisibleLineScrollOffset;
        if (i >= 0.0f) {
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

    public final LazyGridMeasureResult getLayoutInfo() {
        return (LazyGridMeasureResult) this.layoutInfoState.getValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    public final void notifyPrefetchOnScroll(float f, LazyGridMeasureResult lazyGridMeasureResult) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        DummyHandle dummyHandle;
        int i6;
        if (this.prefetchingEnabled) {
            DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy = this.prefetchStrategy;
            defaultLazyListPrefetchStrategy.getClass();
            if (lazyGridMeasureResult.visibleItemsInfo.isEmpty()) {
                return;
            }
            boolean z = f < 0.0f;
            Orientation orientation = Orientation.Vertical;
            Orientation orientation2 = lazyGridMeasureResult.orientation;
            ?? r9 = lazyGridMeasureResult.visibleItemsInfo;
            if (z) {
                LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) CollectionsKt.last(r9);
                i = (orientation2 == orientation ? lazyGridMeasuredItem.row : lazyGridMeasuredItem.column) + 1;
                i2 = ((LazyGridMeasuredItem) CollectionsKt.last(r9)).index + 1;
            } else {
                LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) CollectionsKt.first((List) r9);
                i = (orientation2 == orientation ? lazyGridMeasuredItem2.row : lazyGridMeasuredItem2.column) - 1;
                i2 = ((LazyGridMeasuredItem) CollectionsKt.first((List) r9)).index - 1;
            }
            if (i2 < 0 || i2 >= lazyGridMeasureResult.totalItemsCount) {
                return;
            }
            int i7 = defaultLazyListPrefetchStrategy.indexToPrefetch;
            MutableVector mutableVector = (MutableVector) defaultLazyListPrefetchStrategy.currentPrefetchHandle;
            if (i != i7 && i >= 0) {
                if (defaultLazyListPrefetchStrategy.wasScrollingForward != z && (i6 = mutableVector.size) > 0) {
                    Object[] objArr = mutableVector.content;
                    int i8 = 0;
                    do {
                        ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i8]).cancel();
                        i8++;
                    } while (i8 < i6);
                }
                defaultLazyListPrefetchStrategy.wasScrollingForward = z;
                defaultLazyListPrefetchStrategy.indexToPrefetch = i;
                mutableVector.clear();
                DrawResult drawResult = this.prefetchScope;
                drawResult.getClass();
                ArrayList arrayList = new ArrayList();
                LazyGridState lazyGridState = (LazyGridState) drawResult.block;
                Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    List list = (List) ((LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue()).prefetchInfoRetriever.invoke(Integer.valueOf(i));
                    int size = list.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Pair pair = (Pair) list.get(i9);
                        List list2 = list;
                        LazyLayoutPrefetchState lazyLayoutPrefetchState = lazyGridState.prefetchState;
                        LazyGridState lazyGridState2 = lazyGridState;
                        int intValue = ((Number) pair.first).intValue();
                        long j = ((Constraints) pair.second).value;
                        ImageLoader$Builder imageLoader$Builder = lazyLayoutPrefetchState.prefetchHandleProvider;
                        if (imageLoader$Builder != null) {
                            i5 = size;
                            PrefetchHandleProvider$HandleAndRequestImpl prefetchHandleProvider$HandleAndRequestImpl = new PrefetchHandleProvider$HandleAndRequestImpl(imageLoader$Builder, intValue, j, lazyLayoutPrefetchState.prefetchMetrics);
                            ((PrefetchScheduler) imageLoader$Builder.options).schedulePrefetch(prefetchHandleProvider$HandleAndRequestImpl);
                            dummyHandle = prefetchHandleProvider$HandleAndRequestImpl;
                        } else {
                            i5 = size;
                            dummyHandle = DummyHandle.INSTANCE;
                        }
                        arrayList.add(dummyHandle);
                        i9++;
                        list = list2;
                        lazyGridState = lazyGridState2;
                        size = i5;
                    }
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    mutableVector.addAll(mutableVector.size, (List) arrayList);
                } catch (Throwable th) {
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            if (!z) {
                if (lazyGridMeasureResult.viewportStartOffset - TsUtil.offsetOnMainAxis((LazyGridMeasuredItem) CollectionsKt.first((List) r9), orientation2) >= f || (i3 = mutableVector.size) <= 0) {
                    return;
                }
                Object[] objArr2 = mutableVector.content;
                int i10 = 0;
                do {
                    ((LazyLayoutPrefetchState.PrefetchHandle) objArr2[i10]).markAsUrgent();
                    i10++;
                } while (i10 < i3);
                return;
            }
            LazyGridMeasuredItem lazyGridMeasuredItem3 = (LazyGridMeasuredItem) CollectionsKt.last(r9);
            if (((TsUtil.offsetOnMainAxis(lazyGridMeasuredItem3, orientation2) + ((int) (orientation2 == orientation ? lazyGridMeasuredItem3.size & 4294967295L : lazyGridMeasuredItem3.size >> 32))) + lazyGridMeasureResult.mainAxisItemSpacing) - lazyGridMeasureResult.viewportEndOffset >= (-f) || (i4 = mutableVector.size) <= 0) {
                return;
            }
            Object[] objArr3 = mutableVector.content;
            int i11 = 0;
            do {
                ((LazyLayoutPrefetchState.PrefetchHandle) objArr3[i11]).markAsUrgent();
                i11++;
            } while (i11 < i4);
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
        LazyGridState$scroll$1 lazyGridState$scroll$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        DefaultScrollableState defaultScrollableState;
        if (continuation instanceof LazyGridState$scroll$1) {
            lazyGridState$scroll$1 = (LazyGridState$scroll$1) continuation;
            int i2 = lazyGridState$scroll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lazyGridState$scroll$1.label = i2 - Integer.MIN_VALUE;
                Object obj = lazyGridState$scroll$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = lazyGridState$scroll$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    lazyGridState$scroll$1.L$0 = this;
                    lazyGridState$scroll$1.L$1 = mutatePriority;
                    lazyGridState$scroll$1.L$2 = function2;
                    lazyGridState$scroll$1.label = 1;
                    if (this.awaitLayoutModifier.waitForFirstLayout(lazyGridState$scroll$1) == coroutineSingletons) {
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
                    function2 = lazyGridState$scroll$1.L$2;
                    mutatePriority = lazyGridState$scroll$1.L$1;
                    this = lazyGridState$scroll$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                defaultScrollableState = this.scrollableState;
                lazyGridState$scroll$1.L$0 = null;
                lazyGridState$scroll$1.L$1 = null;
                lazyGridState$scroll$1.L$2 = null;
                lazyGridState$scroll$1.label = 2;
                if (defaultScrollableState.scroll(mutatePriority, function2, lazyGridState$scroll$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.INSTANCE;
            }
        }
        lazyGridState$scroll$1 = new LazyGridState$scroll$1(this, continuation);
        Object obj2 = lazyGridState$scroll$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lazyGridState$scroll$1.label;
        if (i != 0) {
        }
        defaultScrollableState = this.scrollableState;
        lazyGridState$scroll$1.L$0 = null;
        lazyGridState$scroll$1.L$1 = null;
        lazyGridState$scroll$1.L$2 = null;
        lazyGridState$scroll$1.label = 2;
        if (defaultScrollableState.scroll(mutatePriority, function2, lazyGridState$scroll$1) == coroutineSingletons) {
        }
        return Unit.INSTANCE;
    }
}
