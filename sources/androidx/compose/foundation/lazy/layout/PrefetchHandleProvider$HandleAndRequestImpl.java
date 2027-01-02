package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.collection.MutableObjectLongMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.NestedPrefetchScopeImpl;
import androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.unit.Constraints;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.mp4.BoxParser;
import coil.ImageLoader$Builder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class PrefetchHandleProvider$HandleAndRequestImpl implements LazyLayoutPrefetchState.PrefetchHandle {
    public final long constraints;
    public boolean hasResolvedNestedPrefetches;
    public final int index;
    public boolean isCanceled;
    public boolean isMeasured;
    public boolean isUrgent;
    public SnapshotDoubleIndexHeap nestedPrefetchController;
    public SubcomposeLayoutState.PrecomposedSlotHandle precomposeHandle;
    public final BoxParser.EsdsData prefetchMetrics;
    public final /* synthetic */ ImageLoader$Builder this$0;

    public PrefetchHandleProvider$HandleAndRequestImpl(ImageLoader$Builder imageLoader$Builder, int i, long j, BoxParser.EsdsData esdsData) {
        this.this$0 = imageLoader$Builder;
        this.index = i;
        this.constraints = j;
        this.prefetchMetrics = esdsData;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
    public final void cancel() {
        if (this.isCanceled) {
            return;
        }
        this.isCanceled = true;
        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
        if (precomposedSlotHandle != null) {
            precomposedSlotHandle.dispose();
        }
        this.precomposeHandle = null;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final boolean execute(PositionHolder positionHolder) {
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap;
        if (!isValid()) {
            return false;
        }
        Object contentType = ((LazyLayoutItemProvider) ((LazyLayoutItemContentFactory) this.this$0.applicationContext).itemProvider.invoke()).getContentType(this.index);
        boolean z = this.precomposeHandle != null;
        BoxParser.EsdsData esdsData = this.prefetchMetrics;
        if (!z) {
            long j = (contentType == null || ((MutableObjectLongMap) esdsData.mimeType).findKeyIndex(contentType) < 0) ? esdsData.bitrate : ((MutableObjectLongMap) esdsData.mimeType).get(contentType);
            long availableTimeNanos = positionHolder.availableTimeNanos();
            if ((!this.isUrgent || availableTimeNanos <= 0) && j >= availableTimeNanos) {
                return true;
            }
            long nanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                performComposition();
                Trace.endSection();
                long nanoTime2 = System.nanoTime() - nanoTime;
                if (contentType != null) {
                    MutableObjectLongMap mutableObjectLongMap = (MutableObjectLongMap) esdsData.mimeType;
                    int findKeyIndex = mutableObjectLongMap.findKeyIndex(contentType);
                    ((MutableObjectLongMap) esdsData.mimeType).set(BoxParser.EsdsData.access$calculateAverageTime(esdsData, nanoTime2, findKeyIndex >= 0 ? mutableObjectLongMap.values[findKeyIndex] : 0L), contentType);
                }
                esdsData.bitrate = BoxParser.EsdsData.access$calculateAverageTime(esdsData, nanoTime2, esdsData.bitrate);
            } finally {
            }
        }
        if (!this.isUrgent) {
            if (!this.hasResolvedNestedPrefetches) {
                if (positionHolder.availableTimeNanos() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
                    if (precomposedSlotHandle == null) {
                        throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
                    }
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    precomposedSlotHandle.traverseDescendants(new PointerHoverIconModifierNode$findOverridingAncestorNode$1(ref$ObjectRef, 1));
                    List list = (List) ref$ObjectRef.element;
                    if (list != null) {
                        snapshotDoubleIndexHeap = new SnapshotDoubleIndexHeap();
                        snapshotDoubleIndexHeap.handles = this;
                        snapshotDoubleIndexHeap.values = list;
                        snapshotDoubleIndexHeap.index = new List[list.size()];
                        if (list.isEmpty()) {
                            throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                        }
                    } else {
                        snapshotDoubleIndexHeap = null;
                    }
                    this.nestedPrefetchController = snapshotDoubleIndexHeap;
                    this.hasResolvedNestedPrefetches = true;
                } finally {
                }
            }
            SnapshotDoubleIndexHeap snapshotDoubleIndexHeap2 = this.nestedPrefetchController;
            if (snapshotDoubleIndexHeap2 != null) {
                List[] listArr = (List[]) snapshotDoubleIndexHeap2.index;
                int i = snapshotDoubleIndexHeap2.size;
                List list2 = (List) snapshotDoubleIndexHeap2.values;
                if (i < list2.size()) {
                    if (((PrefetchHandleProvider$HandleAndRequestImpl) snapshotDoubleIndexHeap2.handles).isCanceled) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (snapshotDoubleIndexHeap2.size < list2.size()) {
                        try {
                            if (listArr[snapshotDoubleIndexHeap2.size] == null) {
                                if (positionHolder.availableTimeNanos() <= 0) {
                                    return true;
                                }
                                int i2 = snapshotDoubleIndexHeap2.size;
                                LazyLayoutPrefetchState lazyLayoutPrefetchState = (LazyLayoutPrefetchState) list2.get(i2);
                                ?? r11 = lazyLayoutPrefetchState.onNestedPrefetch;
                                LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl = lazyLayoutPrefetchState.new NestedPrefetchScopeImpl();
                                r11.invoke(nestedPrefetchScopeImpl);
                                listArr[i2] = nestedPrefetchScopeImpl._requests;
                            }
                            List list3 = listArr[snapshotDoubleIndexHeap2.size];
                            Intrinsics.checkNotNull(list3);
                            while (snapshotDoubleIndexHeap2.firstFreeHandle < list3.size()) {
                                if (((PrefetchHandleProvider$HandleAndRequestImpl) list3.get(snapshotDoubleIndexHeap2.firstFreeHandle)).execute(positionHolder)) {
                                    return true;
                                }
                                snapshotDoubleIndexHeap2.firstFreeHandle++;
                            }
                            snapshotDoubleIndexHeap2.firstFreeHandle = 0;
                            snapshotDoubleIndexHeap2.size++;
                        } finally {
                        }
                    }
                }
            }
        }
        if (!this.isMeasured) {
            long j2 = this.constraints;
            if (!Constraints.m568isZeroimpl(j2)) {
                long j3 = (contentType == null || ((MutableObjectLongMap) esdsData.initializationData).findKeyIndex(contentType) < 0) ? esdsData.peakBitrate : ((MutableObjectLongMap) esdsData.initializationData).get(contentType);
                long availableTimeNanos2 = positionHolder.availableTimeNanos();
                if ((!this.isUrgent || availableTimeNanos2 <= 0) && j3 >= availableTimeNanos2) {
                    return true;
                }
                long nanoTime3 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:measure");
                try {
                    m124performMeasureBRTryo0(j2);
                    Trace.endSection();
                    long nanoTime4 = System.nanoTime() - nanoTime3;
                    if (contentType != null) {
                        MutableObjectLongMap mutableObjectLongMap2 = (MutableObjectLongMap) esdsData.initializationData;
                        int findKeyIndex2 = mutableObjectLongMap2.findKeyIndex(contentType);
                        ((MutableObjectLongMap) esdsData.initializationData).set(BoxParser.EsdsData.access$calculateAverageTime(esdsData, nanoTime4, findKeyIndex2 >= 0 ? mutableObjectLongMap2.values[findKeyIndex2] : 0L), contentType);
                    }
                    esdsData.peakBitrate = BoxParser.EsdsData.access$calculateAverageTime(esdsData, nanoTime4, esdsData.peakBitrate);
                } finally {
                }
            }
        }
        return false;
    }

    public final boolean isValid() {
        if (!this.isCanceled) {
            int itemCount = ((LazyLayoutItemProvider) ((LazyLayoutItemContentFactory) this.this$0.applicationContext).itemProvider.invoke()).getItemCount();
            int i = this.index;
            if (i >= 0 && i < itemCount) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
    public final void markAsUrgent() {
        this.isUrgent = true;
    }

    public final void performComposition() {
        if (!isValid()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if (this.precomposeHandle != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        ImageLoader$Builder imageLoader$Builder = this.this$0;
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) ((LazyLayoutItemContentFactory) imageLoader$Builder.applicationContext).itemProvider.invoke();
        int i = this.index;
        Object key = lazyLayoutItemProvider.getKey(i);
        this.precomposeHandle = ((SubcomposeLayoutState) imageLoader$Builder.defaults).getState().precompose(key, ((LazyLayoutItemContentFactory) imageLoader$Builder.applicationContext).getContent(key, i, lazyLayoutItemProvider.getContentType(i)));
    }

    /* renamed from: performMeasure-BRTryo0, reason: not valid java name */
    public final void m124performMeasureBRTryo0(long j) {
        if (this.isCanceled) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.isMeasured) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.isMeasured = true;
        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
        if (precomposedSlotHandle == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int placeablesCount = precomposedSlotHandle.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            precomposedSlotHandle.mo430premeasure0kLqBqw(j, i);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.index);
        sb.append(", constraints = ");
        sb.append((Object) Constraints.m569toStringimpl(this.constraints));
        sb.append(", isComposed = ");
        sb.append(this.precomposeHandle != null);
        sb.append(", isMeasured = ");
        sb.append(this.isMeasured);
        sb.append(", isCanceled = ");
        sb.append(this.isCanceled);
        sb.append(" }");
        return sb.toString();
    }
}
