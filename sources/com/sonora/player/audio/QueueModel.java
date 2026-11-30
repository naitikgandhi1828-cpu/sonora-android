package com.sonora.player.audio;

import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes.dex */
public final class QueueModel {
    public List albumCacheFor;
    public String albumCacheKey;
    public boolean albumCacheMixed;
    public int currentIndex;
    public List queue;
    public String queueSourceName;
    public final Random random;
    public boolean restoredSameSong;
    public List shuffleHistory;
    public boolean stopAfterCurrent;
    public final PlayerController$$ExternalSyntheticLambda0 track;
    public List unshuffledQueue;

    public QueueModel(PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0) {
        Random.Default random = Random.Default;
        Intrinsics.checkNotNullParameter(random, "random");
        this.track = playerController$$ExternalSyntheticLambda0;
        this.random = random;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.queue = emptyList;
        this.currentIndex = -1;
        this.queueSourceName = "";
        this.unshuffledQueue = emptyList;
        this.shuffleHistory = emptyList;
    }

    public final Integer indexAfter(int i, RepeatMode repeat, boolean z) {
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        if (this.queue.isEmpty() || this.stopAfterCurrent) {
            return null;
        }
        if (!z) {
            if (repeat == RepeatMode.one) {
                return Integer.valueOf(i);
            }
            if (repeat == RepeatMode.stopAfterCurrent) {
                return null;
            }
        }
        int i2 = i + 1;
        return i2 < this.queue.size() ? Integer.valueOf(i2) : repeat == RepeatMode.all ? 0 : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    public final void noteStarted(String str, ShuffleMode shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "shuffle");
        if (shuffle == ShuffleMode.off) {
            return;
        }
        ArrayList plus = CollectionsKt.plus(str, this.shuffleHistory);
        int size = plus.size();
        ArrayList arrayList = plus;
        if (size > 200) {
            arrayList = CollectionsKt.drop(plus.size() - 200, plus);
        }
        this.shuffleHistory = arrayList;
    }

    public final ArrayList shuffled(String str, List list) {
        int indexOf;
        ArrayList mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.shuffled(list, this.random));
        if (str == null || (indexOf = mutableList.indexOf(str)) < 0) {
            return mutableList;
        }
        mutableList.remove(indexOf);
        mutableList.add(0, str);
        return mutableList;
    }

    public final ArrayList shuffledByAlbum(String str, List list) {
        PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0;
        Track track;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            playerController$$ExternalSyntheticLambda0 = this.track;
            if (!hasNext) {
                break;
            }
            Track track2 = (Track) playerController$$ExternalSyntheticLambda0.invoke((String) it.next());
            if (track2 != null) {
                String albumKey = track2.getAlbumKey();
                Object obj = linkedHashMap.get(albumKey);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(albumKey, obj);
                }
                ((List) obj).add(track2);
            }
        }
        Comparator comparator = TrackSort.trackNumber.comparator(true);
        Set keySet = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        ArrayList mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.shuffled(keySet, this.random));
        String albumKey2 = (str == null || (track = (Track) playerController$$ExternalSyntheticLambda0.invoke(str)) == null) ? null : track.getAlbumKey();
        if (albumKey2 != null && mutableList.remove(albumKey2)) {
            mutableList.add(0, albumKey2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = mutableList.iterator();
        while (it2.hasNext()) {
            List sortedWith = CollectionsKt.sortedWith((Iterable) MapsKt__MapsKt.getValue((String) it2.next(), linkedHashMap), comparator);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
            Iterator it3 = sortedWith.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((Track) it3.next()).id);
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }
}
