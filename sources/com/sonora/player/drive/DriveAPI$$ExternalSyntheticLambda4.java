package com.sonora.player.drive;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListAnimateScrollScope;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.FileDeletion;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.internal.SafeCollector;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import sh.calvin.reorderable.AbsolutePixelPadding;
import sh.calvin.reorderable.CollectionScrollPadding;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableLazyCollectionState$onDrag$1;
import sh.calvin.reorderable.ReorderableLazyCollectionState$onDrag$isScrollingStarted$2;
import sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda4;
import sh.calvin.reorderable.ReorderableLazyListKt$toLazyCollectionItemInfo$1;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.ScrollAreaOffsets;
import sh.calvin.reorderable.Scroller;
import sh.calvin.reorderable.Scroller$tryStop$1;

/* loaded from: classes.dex */
public final /* synthetic */ class DriveAPI$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DriveAPI$$ExternalSyntheticLambda4(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        CollectionScrollPadding collectionScrollPadding;
        boolean z;
        long m285plusMKHz9U;
        float coerceAtLeast;
        float f;
        Continuation continuation;
        boolean z2;
        MutexImpl mutexImpl;
        ReorderableLazyListKt$toLazyCollectionItemInfo$1 findTargetItem$default;
        Object obj3;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DriveItem driveItem = (DriveItem) obj;
                DriveItem driveItem2 = (DriveItem) obj2;
                boolean z3 = driveItem.isFolder;
                return Integer.valueOf(z3 != driveItem2.isFolder ? z3 ? -1 : 1 : ((DriveNameOrder) obj4).compare(driveItem.name, driveItem2.name));
            case 1:
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = FileDeletion.running$delegate;
                FileDeletion.running$delegate.setValue(new FileDeletion.Progress(intValue, intValue2, (String) obj4));
                return unit;
            case 2:
                ((PointerInputChange) obj).consume();
                Ref$LongRef ref$LongRef = (Ref$LongRef) obj4;
                ref$LongRef.element = Offset.m285plusMKHz9U(ref$LongRef.element, ((Offset) obj2).packedValue);
                return unit;
            case 3:
                Track song = (Track) obj;
                int intValue3 = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(song, "song");
                ((MediaLibrary) obj4).setRating(song.id, intValue3);
                Haptics.perform(4);
                return unit;
            case 4:
                int intValue4 = ((Integer) obj).intValue();
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                CoroutineContext.Key key = element.getKey();
                CoroutineContext.Element element2 = ((SafeCollector) obj4).collectContext.get(key);
                if (key != Job.Key.$$INSTANCE) {
                    intValue4 = element != element2 ? Integer.MIN_VALUE : intValue4 + 1;
                } else {
                    Job job = (Job) element2;
                    Job job2 = (Job) element;
                    while (true) {
                        if (job2 == null) {
                            job2 = null;
                        } else if (job2 != job && (job2 instanceof ScopeCoroutine)) {
                            ChildHandle childHandle = (ChildHandle) JobSupport._parentHandle$volatile$FU.get((ScopeCoroutine) job2);
                            job2 = childHandle != null ? childHandle.getParent() : null;
                        }
                    }
                    if (job2 != job) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job2 + ", expected child of " + job + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (job != null) {
                        intValue4++;
                    }
                }
                return Integer.valueOf(intValue4);
            default:
                PointerInputChange change = (PointerInputChange) obj;
                Intrinsics.checkNotNullParameter(change, "change");
                change.consume();
                ReorderableLazyListState reorderableLazyListState = ((ReorderableCollectionItemScopeImpl) obj4).reorderableLazyCollectionState;
                reorderableLazyListState.draggingItemDraggedDelta$delegate.setValue(new Offset(Offset.m285plusMKHz9U(((Offset) reorderableLazyListState.draggingItemDraggedDelta$delegate.getValue()).packedValue, ((Offset) obj2).packedValue)));
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo = reorderableLazyListState.getDraggingItemLayoutInfo();
                if (draggingItemLayoutInfo != null) {
                    long m766x5650483a = reorderableLazyListState.m766x5650483a(reorderableLazyListState.m765reverseAxisIfNecessaryMKHz9U(reorderableLazyListState.m763getDraggingItemOffsetF1C5BW0$reorderable_release()));
                    long m761getOffsetnOccac = draggingItemLayoutInfo.m761getOffsetnOccac();
                    long m285plusMKHz9U2 = Offset.m285plusMKHz9U(TsUtil.Offset((int) (m761getOffsetnOccac >> 32), (int) (m761getOffsetnOccac & 4294967295L)), m766x5650483a);
                    long m587toSizeozmzZPI = IntSizeKt.m587toSizeozmzZPI(draggingItemLayoutInfo.m762getSizeYbymL2g());
                    long Offset = TsUtil.Offset(Size.m294getWidthimpl(m587toSizeozmzZPI) + Offset.m281getXimpl(m285plusMKHz9U2), Size.m292getHeightimpl(m587toSizeozmzZPI) + Offset.m282getYimpl(m285plusMKHz9U2));
                    LazyListAnimateScrollScope lazyListAnimateScrollScope = reorderableLazyListState.state;
                    ConnectionPool layoutInfo = lazyListAnimateScrollScope.getLayoutInfo();
                    AbsolutePixelPadding absolutePixelPadding = reorderableLazyListState.scrollThresholdPadding;
                    Orientation orientation = layoutInfo.getOrientation();
                    boolean z4 = ((LazyListMeasureResult) layoutInfo.delegate).reverseLayout;
                    Intrinsics.checkNotNullParameter(orientation, "orientation");
                    int ordinal = orientation.ordinal();
                    if (ordinal == 0) {
                        collectionScrollPadding = new CollectionScrollPadding(absolutePixelPadding.top, absolutePixelPadding.bottom);
                    } else {
                        if (ordinal != 1) {
                            throw new HttpException();
                        }
                        collectionScrollPadding = new CollectionScrollPadding(absolutePixelPadding.start, absolutePixelPadding.end);
                    }
                    if (z4) {
                        collectionScrollPadding = new CollectionScrollPadding(collectionScrollPadding.end, collectionScrollPadding.start);
                    } else if (z4) {
                        throw new HttpException();
                    }
                    ScrollAreaOffsets scrollAreaOffsets = layoutInfo.getScrollAreaOffsets(collectionScrollPadding);
                    if (!((LazyListMeasureResult) lazyListAnimateScrollScope.getLayoutInfo().delegate).reverseLayout) {
                        if (reorderableLazyListState.layoutDirection != LayoutDirection.Rtl || reorderableLazyListState.getOrientation$reorderable_release() != Orientation.Horizontal) {
                            z = false;
                            if (!z) {
                                m285plusMKHz9U = Offset.m284minusMKHz9U(Offset, reorderableLazyListState.draggingItemHandleOffset);
                            } else {
                                if (z) {
                                    throw new HttpException();
                                }
                                m285plusMKHz9U = Offset.m285plusMKHz9U(m285plusMKHz9U2, reorderableLazyListState.draggingItemHandleOffset);
                            }
                            long fromAxis = CloseableKt.fromAxis(reorderableLazyListState.getOrientation$reorderable_release(), -((LazyListMeasureResult) lazyListAnimateScrollScope.getLayoutInfo().delegate).viewportStartOffset);
                            long m285plusMKHz9U3 = Offset.m285plusMKHz9U(m285plusMKHz9U, TsUtil.Offset((int) (fromAxis >> 32), (int) (fromAxis & 4294967295L)));
                            coerceAtLeast = Collections.coerceAtLeast(CloseableKt.m712getAxis3MmeM6k(m285plusMKHz9U3, reorderableLazyListState.getOrientation$reorderable_release()) - scrollAreaOffsets.start, 0.0f);
                            float coerceAtLeast2 = Collections.coerceAtLeast(scrollAreaOffsets.end - CloseableKt.m712getAxis3MmeM6k(m285plusMKHz9U3, reorderableLazyListState.getOrientation$reorderable_release()), 0.0f);
                            f = reorderableLazyListState.scrollThreshold;
                            Scroller scroller = reorderableLazyListState.scroller;
                            if (coerceAtLeast >= f) {
                                z2 = scroller.start$reorderable_release(Scroller.Direction.BACKWARD, (1 - Collections.coerceIn((coerceAtLeast + f) / (f * 2), 0.0f, 1.0f)) * 10, new ReorderableLazyListKt$$ExternalSyntheticLambda4(reorderableLazyListState, 1), new ReorderableLazyCollectionState$onDrag$isScrollingStarted$2(reorderableLazyListState, null, 0));
                                continuation = null;
                            } else if (coerceAtLeast2 < f) {
                                continuation = null;
                                z2 = scroller.start$reorderable_release(Scroller.Direction.FORWARD, (1 - Collections.coerceIn((coerceAtLeast2 + f) / (f * 2), 0.0f, 1.0f)) * 10, new ReorderableLazyListKt$$ExternalSyntheticLambda4(reorderableLazyListState, 2), new ReorderableLazyCollectionState$onDrag$isScrollingStarted$2(reorderableLazyListState, continuation, 1));
                            } else {
                                continuation = null;
                                JobKt.launch$default(scroller.scope, null, null, new Scroller$tryStop$1(scroller, null), 3);
                                z2 = false;
                            }
                            mutexImpl = reorderableLazyListState.onMoveStateMutex;
                            if (mutexImpl.tryLock(continuation)) {
                                StandaloneCoroutine standaloneCoroutine = scroller.programmaticScrollJob;
                                if ((standaloneCoroutine != null && standaloneCoroutine.isActive()) || z2 || (findTargetItem$default = ReorderableLazyListState.findTargetItem$default(reorderableLazyListState, IntSizeKt.m584Rect0a9Yr6o(m285plusMKHz9U2, Offset), lazyListAnimateScrollScope.getLayoutInfo().getVisibleItemsInfo(), null, new DiskLruCache$$ExternalSyntheticLambda0(26, draggingItemLayoutInfo), 4)) == null) {
                                    obj3 = null;
                                } else {
                                    obj3 = null;
                                    JobKt.launch$default(reorderableLazyListState.scope, null, null, new ReorderableLazyCollectionState$onDrag$1(null, draggingItemLayoutInfo, findTargetItem$default, reorderableLazyListState), 3);
                                }
                                mutexImpl.unlock(obj3);
                            }
                        }
                    }
                    z = true;
                    if (!z) {
                    }
                    long fromAxis2 = CloseableKt.fromAxis(reorderableLazyListState.getOrientation$reorderable_release(), -((LazyListMeasureResult) lazyListAnimateScrollScope.getLayoutInfo().delegate).viewportStartOffset);
                    long m285plusMKHz9U32 = Offset.m285plusMKHz9U(m285plusMKHz9U, TsUtil.Offset((int) (fromAxis2 >> 32), (int) (fromAxis2 & 4294967295L)));
                    coerceAtLeast = Collections.coerceAtLeast(CloseableKt.m712getAxis3MmeM6k(m285plusMKHz9U32, reorderableLazyListState.getOrientation$reorderable_release()) - scrollAreaOffsets.start, 0.0f);
                    float coerceAtLeast22 = Collections.coerceAtLeast(scrollAreaOffsets.end - CloseableKt.m712getAxis3MmeM6k(m285plusMKHz9U32, reorderableLazyListState.getOrientation$reorderable_release()), 0.0f);
                    f = reorderableLazyListState.scrollThreshold;
                    Scroller scroller2 = reorderableLazyListState.scroller;
                    if (coerceAtLeast >= f) {
                    }
                    mutexImpl = reorderableLazyListState.onMoveStateMutex;
                    if (mutexImpl.tryLock(continuation)) {
                    }
                }
                return unit;
        }
    }
}
