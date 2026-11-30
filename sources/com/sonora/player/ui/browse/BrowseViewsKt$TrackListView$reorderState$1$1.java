package com.sonora.player.ui.browse;

import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import coil.size.Dimension;
import coil.util.Collections;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BrowseViewsKt$TrackListView$reorderState$1$1 extends SuspendLambda implements Function4 {
    public final /* synthetic */ MutableState $currentEntries$delegate;
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ String $playlistId;
    public final /* synthetic */ SlotKeys $slotKeys;
    public /* synthetic */ LazyListMeasuredItem L$0;
    public /* synthetic */ LazyListMeasuredItem L$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowseViewsKt$TrackListView$reorderState$1$1(String str, SlotKeys slotKeys, MediaLibrary mediaLibrary, MutableState mutableState, Continuation continuation) {
        super(4, continuation);
        this.$playlistId = str;
        this.$slotKeys = slotKeys;
        this.$library = mediaLibrary;
        this.$currentEntries$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MediaLibrary mediaLibrary = this.$library;
        MutableState mutableState = this.$currentEntries$delegate;
        BrowseViewsKt$TrackListView$reorderState$1$1 browseViewsKt$TrackListView$reorderState$1$1 = new BrowseViewsKt$TrackListView$reorderState$1$1(this.$playlistId, this.$slotKeys, mediaLibrary, mutableState, (Continuation) obj4);
        browseViewsKt$TrackListView$reorderState$1$1.L$0 = (LazyListMeasuredItem) obj2;
        browseViewsKt$TrackListView$reorderState$1$1.L$1 = (LazyListMeasuredItem) obj3;
        return browseViewsKt$TrackListView$reorderState$1$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        int i;
        int i2;
        List list;
        ResultKt.throwOnFailure(obj);
        LazyListMeasuredItem lazyListMeasuredItem = this.L$0;
        LazyListMeasuredItem lazyListMeasuredItem2 = this.L$1;
        String str = this.$playlistId;
        if (str == null) {
            return Unit.INSTANCE;
        }
        Iterator it = ((List) this.$currentEntries$delegate.getValue()).iterator();
        while (true) {
            obj2 = null;
            if (!it.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it.next();
            long j = ((TrackEntry) obj3).key;
            Object obj4 = lazyListMeasuredItem.key;
            if ((obj4 instanceof Long) && j == ((Number) obj4).longValue()) {
                break;
            }
        }
        TrackEntry trackEntry = (TrackEntry) obj3;
        Iterator it2 = ((List) this.$currentEntries$delegate.getValue()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            long j2 = ((TrackEntry) next).key;
            Object obj5 = lazyListMeasuredItem2.key;
            if ((obj5 instanceof Long) && j2 == ((Number) obj5).longValue()) {
                obj2 = next;
                break;
            }
        }
        TrackEntry trackEntry2 = (TrackEntry) obj2;
        if (trackEntry != null && trackEntry2 != null && (i = trackEntry.slot) != (i2 = trackEntry2.slot)) {
            SlotKeys slotKeys = this.$slotKeys;
            if (slotKeys != null) {
                synchronized (slotKeys) {
                    if (i != i2 && i >= 0) {
                        if (i < slotKeys.ids.size() && i2 >= 0 && i2 < slotKeys.ids.size()) {
                            ArrayList mutableList = CollectionsKt.toMutableList((Collection) slotKeys.ids);
                            ArrayList mutableList2 = CollectionsKt.toMutableList((Collection) slotKeys.keys);
                            mutableList.add(i2, mutableList.remove(i));
                            mutableList2.add(i2, mutableList2.remove(i));
                            slotKeys.ids = mutableList;
                            slotKeys.keys = mutableList2;
                        }
                    }
                }
            }
            MediaLibrary mediaLibrary = this.$library;
            int i3 = trackEntry.slot;
            int i4 = trackEntry2.slot;
            if (i3 != i4) {
                List listOf = Dimension.listOf(Integer.valueOf(i3));
                if (i4 > i3) {
                    i4++;
                }
                SnapshotStateList snapshotStateList = mediaLibrary._playlists;
                ListIterator listIterator = snapshotStateList.listIterator();
                int i5 = 0;
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (!itr.hasNext()) {
                        i5 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((Playlist) itr.next()).id, str)) {
                        break;
                    }
                    i5++;
                }
                if (i5 >= 0) {
                    Playlist playlist = (Playlist) snapshotStateList.get(i5);
                    if (!listOf.isEmpty()) {
                        Iterator it3 = listOf.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            int intValue = ((Number) it3.next()).intValue();
                            if (intValue >= 0 && intValue < playlist.trackIds.size()) {
                                List list2 = playlist.trackIds;
                                Intrinsics.checkNotNullParameter(list2, "list");
                                ArrayList arrayList = new ArrayList();
                                for (Object obj6 : listOf) {
                                    int intValue2 = ((Number) obj6).intValue();
                                    if (intValue2 >= 0 && intValue2 < list2.size()) {
                                        arrayList.add(obj6);
                                    }
                                }
                                TreeSet treeSet = new TreeSet();
                                CollectionsKt.toCollection(arrayList, treeSet);
                                if (treeSet.isEmpty()) {
                                    list = list2;
                                } else {
                                    int coerceIn = Collections.coerceIn(i4, 0, list2.size());
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(treeSet, 10));
                                    Iterator it4 = treeSet.iterator();
                                    while (it4.hasNext()) {
                                        Integer num = (Integer) it4.next();
                                        Intrinsics.checkNotNull(num);
                                        arrayList2.add(list2.get(num.intValue()));
                                    }
                                    ArrayList arrayList3 = new ArrayList(list2.size());
                                    for (int i6 = 0; i6 < coerceIn; i6++) {
                                        if (!treeSet.contains(Integer.valueOf(i6))) {
                                            arrayList3.add(list2.get(i6));
                                        }
                                    }
                                    arrayList3.addAll(arrayList2);
                                    int size = list2.size();
                                    while (coerceIn < size) {
                                        if (!treeSet.contains(Integer.valueOf(coerceIn))) {
                                            arrayList3.add(list2.get(coerceIn));
                                        }
                                        coerceIn++;
                                    }
                                    list = arrayList3;
                                }
                                snapshotStateList.set(i5, Playlist.copy$default(playlist, null, list, System.currentTimeMillis(), 43));
                                mediaLibrary.save();
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
