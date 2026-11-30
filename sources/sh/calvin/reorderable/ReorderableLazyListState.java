package sh.calvin.reorderable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.lazy.LazyListAnimateScrollScope;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.TimeoutCoroutine;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okhttp3.ConnectionPool;
import sh.calvin.reorderable.Scroller;

/* loaded from: classes.dex */
public final class ReorderableLazyListState {
    public final ParcelableSnapshotMutableState draggingItemDraggedDelta$delegate;
    public long draggingItemHandleOffset;
    public final ParcelableSnapshotMutableState draggingItemInitialOffset$delegate;
    public final ParcelableSnapshotMutableState draggingItemKey$delegate;
    public final DerivedSnapshotState isAnyItemDragging$delegate;
    public final LayoutDirection layoutDirection;
    public final ConnectionPool layoutInfoFlow;
    public final ParcelableSnapshotMutableState oldDraggingItemIndex$delegate;
    public final MutableState onMoveState;
    public final ParcelableSnapshotMutableState predictedDraggingItemOffset$delegate;
    public final ParcelableSnapshotMutableState previousDraggingItemKey$delegate;
    public final Animatable previousDraggingItemOffset;
    public final HashSet reorderableKeys;
    public final ContextScope scope;
    public final float scrollThreshold;
    public final AbsolutePixelPadding scrollThresholdPadding;
    public final Scroller scroller;
    public final Function2 shouldItemMove;
    public final LazyListAnimateScrollScope state;
    public final boolean lazyVerticalStaggeredGridRtlFix = false;
    public final MutexImpl onMoveStateMutex = MutexKt.Mutex$default();

    public ReorderableLazyListState(LazyListAnimateScrollScope lazyListAnimateScrollScope, ContextScope contextScope, MutableState mutableState, float f, AbsolutePixelPadding absolutePixelPadding, Scroller scroller, LayoutDirection layoutDirection, Function2 function2) {
        this.state = lazyListAnimateScrollScope;
        this.scope = contextScope;
        this.onMoveState = mutableState;
        this.scrollThreshold = f;
        this.scrollThresholdPadding = absolutePixelPadding;
        this.scroller = scroller;
        this.layoutDirection = layoutDirection;
        this.shouldItemMove = function2;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.draggingItemKey$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.isAnyItemDragging$delegate = AnchoredGroupPath.derivedStateOf(new ReorderableLazyListKt$$ExternalSyntheticLambda4(this, 3));
        this.draggingItemDraggedDelta$delegate = AnchoredGroupPath.mutableStateOf(new Offset(0L), neverEqualPolicy);
        this.draggingItemInitialOffset$delegate = AnchoredGroupPath.mutableStateOf(new IntOffset(0L), neverEqualPolicy);
        this.oldDraggingItemIndex$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.predictedDraggingItemOffset$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.draggingItemHandleOffset = 0L;
        this.reorderableKeys = new HashSet();
        this.previousDraggingItemKey$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.previousDraggingItemOffset = new Animatable(new Offset(0L), VectorConvertersKt.OffsetToVector, null, 12);
        this.layoutInfoFlow = AnchoredGroupPath.snapshotFlow(new ReorderableLazyListKt$$ExternalSyntheticLambda4(this, 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r4.getIndex() == r9.getIndex()) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        r15.unlock(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00a2, code lost:
    
        if (r4.getIndex() == r14.state.scrollPosition.index$delegate.getIntValue()) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$moveDraggingItemToEnd(ReorderableLazyListState reorderableLazyListState, Scroller.Direction direction, ContinuationImpl continuationImpl) {
        ReorderableLazyCollectionState$moveDraggingItemToEnd$1 reorderableLazyCollectionState$moveDraggingItemToEnd$1;
        int i;
        Scroller.Direction direction2;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo;
        Rect copy$default;
        Scroller.Direction direction3;
        Object obj;
        Object obj2;
        ReorderableLazyListState reorderableLazyListState2 = reorderableLazyListState;
        reorderableLazyListState.getClass();
        if (continuationImpl instanceof ReorderableLazyCollectionState$moveDraggingItemToEnd$1) {
            reorderableLazyCollectionState$moveDraggingItemToEnd$1 = (ReorderableLazyCollectionState$moveDraggingItemToEnd$1) continuationImpl;
            int i2 = reorderableLazyCollectionState$moveDraggingItemToEnd$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reorderableLazyCollectionState$moveDraggingItemToEnd$1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = reorderableLazyCollectionState$moveDraggingItemToEnd$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = reorderableLazyCollectionState$moveDraggingItemToEnd$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    reorderableLazyCollectionState$moveDraggingItemToEnd$1.L$0 = reorderableLazyListState2;
                    direction2 = direction;
                    reorderableLazyCollectionState$moveDraggingItemToEnd$1.L$1 = direction2;
                    reorderableLazyCollectionState$moveDraggingItemToEnd$1.label = 1;
                    if (reorderableLazyListState2.onMoveStateMutex.lock(null, reorderableLazyCollectionState$moveDraggingItemToEnd$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj3);
                        return unit;
                    }
                    Scroller.Direction direction4 = reorderableLazyCollectionState$moveDraggingItemToEnd$1.L$1;
                    ReorderableLazyListState reorderableLazyListState3 = reorderableLazyCollectionState$moveDraggingItemToEnd$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    direction2 = direction4;
                    reorderableLazyListState2 = reorderableLazyListState3;
                }
                draggingItemLayoutInfo = reorderableLazyListState2.getDraggingItemLayoutInfo();
                MutexImpl mutexImpl = reorderableLazyListState2.onMoveStateMutex;
                if (draggingItemLayoutInfo != null) {
                    mutexImpl.unlock(null);
                } else {
                    int ordinal = direction2.ordinal();
                    LazyListAnimateScrollScope lazyListAnimateScrollScope = reorderableLazyListState2.state;
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            throw new HttpException();
                        }
                        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$1 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) CollectionsKt.lastOrNull(lazyListAnimateScrollScope.getLayoutInfo().getVisibleItemsInfo());
                        if (reorderableLazyListKt$toLazyCollectionItemInfo$1 != null) {
                        }
                        long m766x5650483a = reorderableLazyListState2.m766x5650483a(reorderableLazyListState2.m765reverseAxisIfNecessaryMKHz9U(reorderableLazyListState2.m763getDraggingItemOffsetF1C5BW0$reorderable_release()));
                        long m761getOffsetnOccac = draggingItemLayoutInfo.m761getOffsetnOccac();
                        long m285plusMKHz9U = Offset.m285plusMKHz9U(TsUtil.Offset((int) (m761getOffsetnOccac >> 32), (int) (m761getOffsetnOccac & 4294967295L)), m766x5650483a);
                        long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(draggingItemLayoutInfo.m762getSizeYbymL2g());
                        Rect m584Rect0a9Yr6o = IntSizeKt.m584Rect0a9Yr6o(m285plusMKHz9U, TsUtil.Offset(Size.m294getWidthimpl(m587toSizeozmzZPI) + Offset.m281getXimpl(m285plusMKHz9U), Size.m292getHeightimpl(m587toSizeozmzZPI) + Offset.m282getYimpl(m285plusMKHz9U)));
                        int ordinal2 = reorderableLazyListState2.getOrientation$reorderable_release().ordinal();
                        if (ordinal2 == 0) {
                            copy$default = Rect.copy$default(m584Rect0a9Yr6o, 0.0f, Float.NEGATIVE_INFINITY, 0.0f, Float.POSITIVE_INFINITY, 5);
                        } else {
                            if (ordinal2 != 1) {
                                throw new HttpException();
                            }
                            copy$default = Rect.copy$default(m584Rect0a9Yr6o, Float.NEGATIVE_INFINITY, 0.0f, Float.POSITIVE_INFINITY, 0.0f, 10);
                        }
                        Rect rect = copy$default;
                        ConnectionPool layoutInfo = lazyListAnimateScrollScope.getLayoutInfo();
                        AbsolutePixelPadding absolutePixelPadding = reorderableLazyListState2.scrollThresholdPadding;
                        ArrayList itemsInContentArea = layoutInfo.getItemsInContentArea(absolutePixelPadding);
                        int ordinal3 = direction2.ordinal();
                        if (ordinal3 == 0) {
                            direction3 = Scroller.Direction.FORWARD;
                        } else {
                            if (ordinal3 != 1) {
                                throw new HttpException();
                            }
                            direction3 = Scroller.Direction.BACKWARD;
                        }
                        ReorderableLazyListKt$toLazyCollectionItemInfo$1 findTargetItem$default = findTargetItem$default(reorderableLazyListState2, rect, itemsInContentArea, direction3, null, 8);
                        if (findTargetItem$default == null) {
                            ArrayList itemsInContentArea2 = lazyListAnimateScrollScope.getLayoutInfo().getItemsInContentArea(absolutePixelPadding);
                            ReorderableLazyListKt$$ExternalSyntheticLambda5 reorderableLazyListKt$$ExternalSyntheticLambda5 = new ReorderableLazyListKt$$ExternalSyntheticLambda5(reorderableLazyListState2, 1);
                            int ordinal4 = direction2.ordinal();
                            if (ordinal4 == 0) {
                                Iterator it = itemsInContentArea2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    obj = it.next();
                                    if (((Boolean) reorderableLazyListKt$$ExternalSyntheticLambda5.invoke(obj)).booleanValue()) {
                                        break;
                                    }
                                }
                                findTargetItem$default = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
                            } else {
                                if (ordinal4 != 1) {
                                    throw new HttpException();
                                }
                                ListIterator listIterator = itemsInContentArea2.listIterator(itemsInContentArea2.size());
                                while (true) {
                                    if (!listIterator.hasPrevious()) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = listIterator.previous();
                                    if (((Boolean) reorderableLazyListKt$$ExternalSyntheticLambda5.invoke(obj2)).booleanValue()) {
                                        break;
                                    }
                                }
                                findTargetItem$default = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj2;
                            }
                        }
                        StandaloneCoroutine launch$default = JobKt.launch$default(reorderableLazyListState2.scope, null, null, new ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1(null, findTargetItem$default, draggingItemLayoutInfo, reorderableLazyListState2), 3);
                        mutexImpl.unlock(null);
                        reorderableLazyCollectionState$moveDraggingItemToEnd$1.L$0 = null;
                        reorderableLazyCollectionState$moveDraggingItemToEnd$1.L$1 = null;
                        reorderableLazyCollectionState$moveDraggingItemToEnd$1.label = 2;
                        if (launch$default.join(reorderableLazyCollectionState$moveDraggingItemToEnd$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return unit;
            }
        }
        reorderableLazyCollectionState$moveDraggingItemToEnd$1 = new ReorderableLazyCollectionState$moveDraggingItemToEnd$1(reorderableLazyListState2, continuationImpl);
        Object obj32 = reorderableLazyCollectionState$moveDraggingItemToEnd$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = reorderableLazyCollectionState$moveDraggingItemToEnd$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        draggingItemLayoutInfo = reorderableLazyListState2.getDraggingItemLayoutInfo();
        MutexImpl mutexImpl2 = reorderableLazyListState2.onMoveStateMutex;
        if (draggingItemLayoutInfo != null) {
        }
        return unit2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(1:(1:(7:13|14|15|16|17|18|19)(2:25|26))(8:27|28|29|30|31|(1:33)(1:39)|34|(1:37)(5:36|16|17|18|19)))(6:42|43|44|45|46|(1:49)(5:48|31|(0)(0)|34|(0)(0))))(1:53))(4:58|(2:60|(4:65|(1:67)|68|(1:70))(1:64))|18|19)|54|(1:57)(4:56|45|46|(0)(0))))|72|6|7|(0)(0)|54|(0)(0)|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014a A[Catch: all -> 0x005e, TryCatch #3 {all -> 0x005e, blocks: (B:29:0x0057, B:31:0x0140, B:33:0x014a, B:34:0x0194, B:39:0x018b), top: B:28:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018b A[Catch: all -> 0x005e, TryCatch #3 {all -> 0x005e, blocks: (B:29:0x0057, B:31:0x0140, B:33:0x014a, B:34:0x0194, B:39:0x018b), top: B:28:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r0v14, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$moveItems(ReorderableLazyListState reorderableLazyListState, ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$1, ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$12, ContinuationImpl continuationImpl) {
        ReorderableLazyCollectionState$moveItems$1 reorderableLazyCollectionState$moveItems$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$13;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$14;
        MutexImpl mutexImpl;
        ReorderableLazyListState reorderableLazyListState2;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$15;
        Mutex mutex;
        Function4 function4;
        ContextScope contextScope;
        LazyListMeasuredItem lazyListMeasuredItem;
        LazyListMeasuredItem lazyListMeasuredItem2;
        Mutex mutex2;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$16;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$17;
        ReorderableLazyListState reorderableLazyListState3;
        IntOffset intOffset;
        ReorderableLazyCollectionState$moveItems$2$1 reorderableLazyCollectionState$moveItems$2$1;
        ReorderableLazyListState reorderableLazyListState4 = reorderableLazyListState;
        reorderableLazyListState.getClass();
        if (continuationImpl instanceof ReorderableLazyCollectionState$moveItems$1) {
            reorderableLazyCollectionState$moveItems$1 = (ReorderableLazyCollectionState$moveItems$1) continuationImpl;
            int i2 = reorderableLazyCollectionState$moveItems$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reorderableLazyCollectionState$moveItems$1.label = i2 - Integer.MIN_VALUE;
                Object obj = reorderableLazyCollectionState$moveItems$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = reorderableLazyCollectionState$moveItems$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (reorderableLazyListKt$toLazyCollectionItemInfo$1.getIndex() != reorderableLazyListKt$toLazyCollectionItemInfo$12.getIndex()) {
                        int index = reorderableLazyListKt$toLazyCollectionItemInfo$1.getIndex();
                        LazyListState lazyListState = reorderableLazyListState4.state.state;
                        if (index == lazyListState.scrollPosition.index$delegate.getIntValue() || reorderableLazyListKt$toLazyCollectionItemInfo$12.getIndex() == lazyListState.scrollPosition.index$delegate.getIntValue()) {
                            int intValue = lazyListState.scrollPosition.index$delegate.getIntValue();
                            int intValue2 = lazyListState.scrollPosition.scrollOffset$delegate.getIntValue();
                            reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState4;
                            reorderableLazyListKt$toLazyCollectionItemInfo$13 = reorderableLazyListKt$toLazyCollectionItemInfo$1;
                            reorderableLazyCollectionState$moveItems$1.L$1 = reorderableLazyListKt$toLazyCollectionItemInfo$13;
                            reorderableLazyListKt$toLazyCollectionItemInfo$14 = reorderableLazyListKt$toLazyCollectionItemInfo$12;
                            reorderableLazyCollectionState$moveItems$1.L$2 = reorderableLazyListKt$toLazyCollectionItemInfo$14;
                            reorderableLazyCollectionState$moveItems$1.label = 1;
                            if (lazyListState.scrollableState.isScrollInProgress()) {
                                JobKt.launch$default(((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).coroutineScope, null, null, new LazyListState$requestScrollToItem$1(lazyListState, null), 3);
                            }
                            lazyListState.snapToItemIndexInternal$foundation_release(intValue, intValue2, false);
                            if (unit == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            reorderableLazyListKt$toLazyCollectionItemInfo$13 = reorderableLazyListKt$toLazyCollectionItemInfo$1;
                            reorderableLazyListKt$toLazyCollectionItemInfo$14 = reorderableLazyListKt$toLazyCollectionItemInfo$12;
                        }
                    }
                    return unit;
                }
                if (i == 1) {
                    ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$18 = reorderableLazyCollectionState$moveItems$1.L$2;
                    ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$19 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) reorderableLazyCollectionState$moveItems$1.L$1;
                    ReorderableLazyListState reorderableLazyListState5 = reorderableLazyCollectionState$moveItems$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    reorderableLazyListKt$toLazyCollectionItemInfo$14 = reorderableLazyListKt$toLazyCollectionItemInfo$18;
                    reorderableLazyListKt$toLazyCollectionItemInfo$13 = reorderableLazyListKt$toLazyCollectionItemInfo$19;
                    reorderableLazyListState4 = reorderableLazyListState5;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutex = (Mutex) reorderableLazyCollectionState$moveItems$1.L$1;
                            reorderableLazyListState3 = reorderableLazyCollectionState$moveItems$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                reorderableLazyListState3.oldDraggingItemIndex$delegate.setValue(null);
                                reorderableLazyListState3.predictedDraggingItemOffset$delegate.setValue(null);
                                ((MutexImpl) mutex).unlock(null);
                                return unit;
                            } catch (Throwable th) {
                                th = th;
                                ((MutexImpl) mutex).unlock(null);
                                throw th;
                            }
                        }
                        mutex2 = reorderableLazyCollectionState$moveItems$1.L$3;
                        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$110 = reorderableLazyCollectionState$moveItems$1.L$2;
                        reorderableLazyListKt$toLazyCollectionItemInfo$16 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) reorderableLazyCollectionState$moveItems$1.L$1;
                        ReorderableLazyListState reorderableLazyListState6 = reorderableLazyCollectionState$moveItems$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            reorderableLazyListKt$toLazyCollectionItemInfo$17 = reorderableLazyListKt$toLazyCollectionItemInfo$110;
                            reorderableLazyListState3 = reorderableLazyListState6;
                            if (reorderableLazyListKt$toLazyCollectionItemInfo$17.getIndex() <= reorderableLazyListKt$toLazyCollectionItemInfo$16.getIndex()) {
                                long m761getOffsetnOccac = reorderableLazyListKt$toLazyCollectionItemInfo$17.m761getOffsetnOccac();
                                long m762getSizeYbymL2g = reorderableLazyListKt$toLazyCollectionItemInfo$17.m762getSizeYbymL2g();
                                long IntOffset = TsUtil.IntOffset(((int) (m761getOffsetnOccac >> 32)) + ((int) (m762getSizeYbymL2g >> 32)), ((int) (m761getOffsetnOccac & 4294967295L)) + ((int) (m762getSizeYbymL2g & 4294967295L)));
                                long m762getSizeYbymL2g2 = reorderableLazyListKt$toLazyCollectionItemInfo$16.m762getSizeYbymL2g();
                                intOffset = new IntOffset(TsUtil.IntOffset(((int) (IntOffset >> 32)) - ((int) (m762getSizeYbymL2g2 >> 32)), ((int) (IntOffset & 4294967295L)) - ((int) (m762getSizeYbymL2g2 & 4294967295L))));
                            } else {
                                intOffset = new IntOffset(reorderableLazyListKt$toLazyCollectionItemInfo$17.m761getOffsetnOccac());
                            }
                            reorderableLazyListState3.predictedDraggingItemOffset$delegate.setValue(intOffset);
                            reorderableLazyCollectionState$moveItems$2$1 = new ReorderableLazyCollectionState$moveItems$2$1(reorderableLazyListState3, null);
                            reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState3;
                            reorderableLazyCollectionState$moveItems$1.L$1 = mutex2;
                            reorderableLazyCollectionState$moveItems$1.L$2 = null;
                            reorderableLazyCollectionState$moveItems$1.L$3 = null;
                            reorderableLazyCollectionState$moveItems$1.label = 4;
                            if (JobKt.setupTimeout(new TimeoutCoroutine(1000L, reorderableLazyCollectionState$moveItems$1), reorderableLazyCollectionState$moveItems$2$1) != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            mutex = mutex2;
                            reorderableLazyListState3.oldDraggingItemIndex$delegate.setValue(null);
                            reorderableLazyListState3.predictedDraggingItemOffset$delegate.setValue(null);
                            ((MutexImpl) mutex).unlock(null);
                            return unit;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex = mutex2;
                            ((MutexImpl) mutex).unlock(null);
                            throw th;
                        }
                    }
                    ?? r0 = reorderableLazyCollectionState$moveItems$1.L$3;
                    ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$111 = reorderableLazyCollectionState$moveItems$1.L$2;
                    ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$112 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) reorderableLazyCollectionState$moveItems$1.L$1;
                    reorderableLazyListState2 = reorderableLazyCollectionState$moveItems$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutexImpl = r0;
                    reorderableLazyListKt$toLazyCollectionItemInfo$15 = reorderableLazyListKt$toLazyCollectionItemInfo$111;
                    reorderableLazyListKt$toLazyCollectionItemInfo$13 = reorderableLazyListKt$toLazyCollectionItemInfo$112;
                    try {
                        reorderableLazyListState2.oldDraggingItemIndex$delegate.setValue(new Integer(reorderableLazyListKt$toLazyCollectionItemInfo$13.getIndex()));
                        function4 = (Function4) reorderableLazyListState2.onMoveState.getValue();
                        contextScope = reorderableLazyListState2.scope;
                        lazyListMeasuredItem = reorderableLazyListKt$toLazyCollectionItemInfo$13.$this_toLazyCollectionItemInfo;
                        lazyListMeasuredItem2 = reorderableLazyListKt$toLazyCollectionItemInfo$15.$this_toLazyCollectionItemInfo;
                        reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState2;
                        reorderableLazyCollectionState$moveItems$1.L$1 = reorderableLazyListKt$toLazyCollectionItemInfo$13;
                        reorderableLazyCollectionState$moveItems$1.L$2 = reorderableLazyListKt$toLazyCollectionItemInfo$15;
                        reorderableLazyCollectionState$moveItems$1.L$3 = mutexImpl;
                        reorderableLazyCollectionState$moveItems$1.label = 3;
                        if (function4.invoke(contextScope, lazyListMeasuredItem, lazyListMeasuredItem2, reorderableLazyCollectionState$moveItems$1) != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        mutex2 = mutexImpl;
                        reorderableLazyListKt$toLazyCollectionItemInfo$16 = reorderableLazyListKt$toLazyCollectionItemInfo$13;
                        reorderableLazyListKt$toLazyCollectionItemInfo$17 = reorderableLazyListKt$toLazyCollectionItemInfo$15;
                        reorderableLazyListState3 = reorderableLazyListState2;
                        if (reorderableLazyListKt$toLazyCollectionItemInfo$17.getIndex() <= reorderableLazyListKt$toLazyCollectionItemInfo$16.getIndex()) {
                        }
                        reorderableLazyListState3.predictedDraggingItemOffset$delegate.setValue(intOffset);
                        reorderableLazyCollectionState$moveItems$2$1 = new ReorderableLazyCollectionState$moveItems$2$1(reorderableLazyListState3, null);
                        reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState3;
                        reorderableLazyCollectionState$moveItems$1.L$1 = mutex2;
                        reorderableLazyCollectionState$moveItems$1.L$2 = null;
                        reorderableLazyCollectionState$moveItems$1.L$3 = null;
                        reorderableLazyCollectionState$moveItems$1.label = 4;
                        if (JobKt.setupTimeout(new TimeoutCoroutine(1000L, reorderableLazyCollectionState$moveItems$1), reorderableLazyCollectionState$moveItems$2$1) != coroutineSingletons) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        mutex = mutexImpl;
                        ((MutexImpl) mutex).unlock(null);
                        throw th;
                    }
                }
                mutexImpl = reorderableLazyListState4.onMoveStateMutex;
                reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState4;
                reorderableLazyCollectionState$moveItems$1.L$1 = reorderableLazyListKt$toLazyCollectionItemInfo$13;
                reorderableLazyCollectionState$moveItems$1.L$2 = reorderableLazyListKt$toLazyCollectionItemInfo$14;
                reorderableLazyCollectionState$moveItems$1.L$3 = mutexImpl;
                reorderableLazyCollectionState$moveItems$1.label = 2;
                if (mutexImpl.lock(null, reorderableLazyCollectionState$moveItems$1) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                reorderableLazyListState2 = reorderableLazyListState4;
                reorderableLazyListKt$toLazyCollectionItemInfo$15 = reorderableLazyListKt$toLazyCollectionItemInfo$14;
                reorderableLazyListState2.oldDraggingItemIndex$delegate.setValue(new Integer(reorderableLazyListKt$toLazyCollectionItemInfo$13.getIndex()));
                function4 = (Function4) reorderableLazyListState2.onMoveState.getValue();
                contextScope = reorderableLazyListState2.scope;
                lazyListMeasuredItem = reorderableLazyListKt$toLazyCollectionItemInfo$13.$this_toLazyCollectionItemInfo;
                lazyListMeasuredItem2 = reorderableLazyListKt$toLazyCollectionItemInfo$15.$this_toLazyCollectionItemInfo;
                reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState2;
                reorderableLazyCollectionState$moveItems$1.L$1 = reorderableLazyListKt$toLazyCollectionItemInfo$13;
                reorderableLazyCollectionState$moveItems$1.L$2 = reorderableLazyListKt$toLazyCollectionItemInfo$15;
                reorderableLazyCollectionState$moveItems$1.L$3 = mutexImpl;
                reorderableLazyCollectionState$moveItems$1.label = 3;
                if (function4.invoke(contextScope, lazyListMeasuredItem, lazyListMeasuredItem2, reorderableLazyCollectionState$moveItems$1) != coroutineSingletons) {
                }
            }
        }
        reorderableLazyCollectionState$moveItems$1 = new ReorderableLazyCollectionState$moveItems$1(reorderableLazyListState4, continuationImpl);
        Object obj2 = reorderableLazyCollectionState$moveItems$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = reorderableLazyCollectionState$moveItems$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        mutexImpl = reorderableLazyListState4.onMoveStateMutex;
        reorderableLazyCollectionState$moveItems$1.L$0 = reorderableLazyListState4;
        reorderableLazyCollectionState$moveItems$1.L$1 = reorderableLazyListKt$toLazyCollectionItemInfo$13;
        reorderableLazyCollectionState$moveItems$1.L$2 = reorderableLazyListKt$toLazyCollectionItemInfo$14;
        reorderableLazyCollectionState$moveItems$1.L$3 = mutexImpl;
        reorderableLazyCollectionState$moveItems$1.label = 2;
        if (mutexImpl.lock(null, reorderableLazyCollectionState$moveItems$1) != coroutineSingletons) {
        }
    }

    public static ReorderableLazyListKt$toLazyCollectionItemInfo$1 findTargetItem$default(ReorderableLazyListState reorderableLazyListState, Rect rect, ArrayList arrayList, Scroller.Direction direction, DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0, int i) {
        if ((i & 4) != 0) {
            direction = Scroller.Direction.FORWARD;
        }
        Function function = diskLruCache$$ExternalSyntheticLambda0;
        if ((i & 8) != 0) {
            function = new JsonObject$$ExternalSyntheticLambda0(20);
        }
        reorderableLazyListState.getClass();
        DialogsKt$$ExternalSyntheticLambda8 dialogsKt$$ExternalSyntheticLambda8 = new DialogsKt$$ExternalSyntheticLambda8(reorderableLazyListState, rect, function, 15);
        int ordinal = direction.ordinal();
        Object obj = null;
        if (ordinal == 0) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object previous = listIterator.previous();
                if (((Boolean) dialogsKt$$ExternalSyntheticLambda8.invoke(previous)).booleanValue()) {
                    obj = previous;
                    break;
                }
            }
            return (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
        }
        if (ordinal != 1) {
            throw new HttpException();
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Boolean) dialogsKt$$ExternalSyntheticLambda8.invoke(next)).booleanValue()) {
                obj = next;
                break;
            }
        }
        return (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
    }

    public final ReorderableLazyListKt$toLazyCollectionItemInfo$1 getDraggingItemLayoutInfo() {
        Object value = this.draggingItemKey$delegate.getValue();
        Object obj = null;
        if (value == null) {
            return null;
        }
        Iterator it = this.state.getLayoutInfo().getVisibleItemsInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ReorderableLazyListKt$toLazyCollectionItemInfo$1) next).$this_toLazyCollectionItemInfo.key.equals(value)) {
                obj = next;
                break;
            }
        }
        return (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
    }

    /* renamed from: getDraggingItemOffset-F1C5BW0$reorderable_release, reason: not valid java name */
    public final long m763getDraggingItemOffsetF1C5BW0$reorderable_release() {
        long m761getOffsetnOccac;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo = getDraggingItemLayoutInfo();
        if (draggingItemLayoutInfo == null) {
            return 0L;
        }
        int index = draggingItemLayoutInfo.getIndex();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.oldDraggingItemIndex$delegate;
        Integer num = (Integer) parcelableSnapshotMutableState.getValue();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.predictedDraggingItemOffset$delegate;
        if (num == null || index != num.intValue() || ((Integer) parcelableSnapshotMutableState.getValue()) == null) {
            parcelableSnapshotMutableState.setValue(null);
            parcelableSnapshotMutableState2.setValue(null);
            m761getOffsetnOccac = draggingItemLayoutInfo.m761getOffsetnOccac();
        } else {
            IntOffset intOffset = (IntOffset) parcelableSnapshotMutableState2.getValue();
            m761getOffsetnOccac = intOffset != null ? intOffset.packedValue : draggingItemLayoutInfo.m761getOffsetnOccac();
        }
        long j = ((Offset) this.draggingItemDraggedDelta$delegate.getValue()).packedValue;
        long j2 = ((IntOffset) this.draggingItemInitialOffset$delegate.getValue()).packedValue;
        return Offset.m285plusMKHz9U(j, m766x5650483a(m765reverseAxisIfNecessaryMKHz9U(Offset.m284minusMKHz9U(TsUtil.Offset((int) (j2 >> 32), (int) (j2 & 4294967295L)), TsUtil.Offset((int) (m761getOffsetnOccac >> 32), (int) (m761getOffsetnOccac & 4294967295L))))));
    }

    public final Orientation getOrientation$reorderable_release() {
        return this.state.getLayoutInfo().getOrientation();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: onDragStart-d-4ec7I$reorderable_release, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m764onDragStartd4ec7I$reorderable_release(Long l, long j, ContinuationImpl continuationImpl) {
        ReorderableLazyCollectionState$onDragStart$1 reorderableLazyCollectionState$onDragStart$1;
        int i;
        Object obj;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$1;
        long j2;
        if (continuationImpl instanceof ReorderableLazyCollectionState$onDragStart$1) {
            reorderableLazyCollectionState$onDragStart$1 = (ReorderableLazyCollectionState$onDragStart$1) continuationImpl;
            int i2 = reorderableLazyCollectionState$onDragStart$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reorderableLazyCollectionState$onDragStart$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = reorderableLazyCollectionState$onDragStart$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = reorderableLazyCollectionState$onDragStart$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    LazyListAnimateScrollScope lazyListAnimateScrollScope = this.state;
                    Iterator it = lazyListAnimateScrollScope.getLayoutInfo().getVisibleItemsInfo().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj).$this_toLazyCollectionItemInfo.key.equals(l)) {
                            break;
                        }
                    }
                    reorderableLazyListKt$toLazyCollectionItemInfo$1 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj;
                    if (reorderableLazyListKt$toLazyCollectionItemInfo$1 != null) {
                        long m761getOffsetnOccac = reorderableLazyListKt$toLazyCollectionItemInfo$1.m761getOffsetnOccac();
                        Orientation orientation = getOrientation$reorderable_release();
                        Intrinsics.checkNotNullParameter(orientation, "orientation");
                        int ordinal = orientation.ordinal();
                        if (ordinal == 0) {
                            j2 = m761getOffsetnOccac & 4294967295L;
                        } else {
                            if (ordinal != 1) {
                                throw new HttpException();
                            }
                            j2 = m761getOffsetnOccac >> 32;
                        }
                        int i3 = (int) j2;
                        if (i3 < 0) {
                            SpringSpec spring$default = AnimatableKt.spring$default(0.0f, 0.0f, null, 7);
                            reorderableLazyCollectionState$onDragStart$1.L$0 = this;
                            reorderableLazyCollectionState$onDragStart$1.L$1 = l;
                            reorderableLazyCollectionState$onDragStart$1.L$3 = reorderableLazyListKt$toLazyCollectionItemInfo$1;
                            reorderableLazyCollectionState$onDragStart$1.J$0 = j;
                            reorderableLazyCollectionState$onDragStart$1.label = 1;
                            if (ScrollableKt.animateScrollBy(lazyListAnimateScrollScope.state, i3, spring$default, reorderableLazyCollectionState$onDragStart$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = reorderableLazyCollectionState$onDragStart$1.J$0;
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$12 = reorderableLazyCollectionState$onDragStart$1.L$3;
                l = reorderableLazyCollectionState$onDragStart$1.L$1;
                ReorderableLazyListState reorderableLazyListState = reorderableLazyCollectionState$onDragStart$1.L$0;
                ResultKt.throwOnFailure(obj2);
                reorderableLazyListKt$toLazyCollectionItemInfo$1 = reorderableLazyListKt$toLazyCollectionItemInfo$12;
                this = reorderableLazyListState;
                this.draggingItemKey$delegate.setValue(l);
                this.draggingItemInitialOffset$delegate.setValue(new IntOffset(reorderableLazyListKt$toLazyCollectionItemInfo$1.m761getOffsetnOccac()));
                this.draggingItemHandleOffset = j;
                return Unit.INSTANCE;
            }
        }
        reorderableLazyCollectionState$onDragStart$1 = new ReorderableLazyCollectionState$onDragStart$1(this, continuationImpl);
        Object obj22 = reorderableLazyCollectionState$onDragStart$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = reorderableLazyCollectionState$onDragStart$1.label;
        if (i != 0) {
        }
        this.draggingItemKey$delegate.setValue(l);
        this.draggingItemInitialOffset$delegate.setValue(new IntOffset(reorderableLazyListKt$toLazyCollectionItemInfo$1.m761getOffsetnOccac()));
        this.draggingItemHandleOffset = j;
        return Unit.INSTANCE;
    }

    /* renamed from: reverseAxisIfNecessary-MK-Hz9U, reason: not valid java name */
    public final long m765reverseAxisIfNecessaryMKHz9U(long j) {
        boolean z = ((LazyListMeasureResult) this.state.getLayoutInfo().delegate).reverseLayout;
        if (z) {
            j = CloseableKt.m713reverseAxis3MmeM6k(j, getOrientation$reorderable_release());
        } else if (z) {
            throw new HttpException();
        }
        int ordinal = getOrientation$reorderable_release().ordinal();
        if (ordinal == 0) {
            return j;
        }
        if (ordinal != 1) {
            throw new HttpException();
        }
        int ordinal2 = this.layoutDirection.ordinal();
        if (ordinal2 == 0) {
            return j;
        }
        if (ordinal2 == 1) {
            return CloseableKt.m713reverseAxis3MmeM6k(j, Orientation.Horizontal);
        }
        throw new HttpException();
    }

    /* renamed from: reverseAxisWithLayoutDirectionIfLazyVerticalStaggeredGridRtlFix-MK-Hz9U, reason: not valid java name */
    public final long m766x5650483a(long j) {
        int ordinal = this.layoutDirection.ordinal();
        if (ordinal == 0) {
            return j;
        }
        if (ordinal == 1) {
            return (this.lazyVerticalStaggeredGridRtlFix && getOrientation$reorderable_release() == Orientation.Vertical) ? CloseableKt.m713reverseAxis3MmeM6k(j, Orientation.Horizontal) : j;
        }
        throw new HttpException();
    }
}
