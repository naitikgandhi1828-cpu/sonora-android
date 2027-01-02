package com.sonora.player;

import androidx.compose.foundation.layout.OffsetKt;
import coil.compose.AsyncImagePainter;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.audio.QueueModel$Change$None;
import com.sonora.player.audio.QueueModel$Change$Reordered;
import com.sonora.player.audio.QueueModel$Change$StartCurrent;
import com.sonora.player.audio.QueueModel$Change$Stop;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.settings.FontStyle;
import com.sonora.player.settings.PowerMode;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.settings.VisualizerStyle;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.ID3TagWriter$Frame;
import com.sonora.player.tags.online.ArtworkFinder;
import com.sonora.player.tags.online.ArtworkFinder$findIfMissing$1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.JsonBuilder;
import okhttp3.HttpUrl;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class App$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ App$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0371  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        QueueModel$Change$None queueModel$Change$None;
        List list;
        int i;
        Object obj2;
        Object obj3;
        int intValue;
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Track it = (Track) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ArtworkFinder artworkFinder = App.artworkFinder;
                if (artworkFinder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("artworkFinder");
                    throw null;
                }
                if (!artworkFinder.isRunning() && it.artworkKey == null) {
                    HashMap hashMap = App.getLibrary().artworkOverrideMap;
                    ExecutorService executorService = MediaLibrary.saveQueue;
                    if (hashMap.get(Okio.tagOverrideKey(it)) == null) {
                        if (artworkFinder.attempted.add(it.getAlbumKey())) {
                            JobKt.launch$default(artworkFinder.scope, null, null, new ArtworkFinder$findIfMissing$1(artworkFinder, it, null), 3);
                        }
                    }
                }
                return unit;
            case 1:
                return unit;
            case 2:
                return (AsyncImagePainter.State) obj;
            case 3:
                String albumKey = (String) obj;
                Intrinsics.checkNotNullParameter(albumKey, "albumKey");
                PlayerController player = App.getPlayer();
                Track currentTrack = player.getCurrentTrack();
                if (currentTrack != null && Intrinsics.areEqual(currentTrack.getAlbumKey(), albumKey)) {
                    player.refreshCurrentTrackFromLibrary();
                }
                return unit;
            case 4:
                Set ids = (Set) obj;
                Intrinsics.checkNotNullParameter(ids, "ids");
                PlayerController player2 = App.getPlayer();
                boolean playingState = player2.getPlayingState();
                Track currentTrack2 = player2.getCurrentTrack();
                String str = currentTrack2 != null ? currentTrack2.id : null;
                QueueModel queueModel = player2.model;
                queueModel.getClass();
                boolean isEmpty = ids.isEmpty();
                Object obj4 = QueueModel$Change$None.INSTANCE;
                Object obj5 = QueueModel$Change$Reordered.INSTANCE;
                Object obj6 = QueueModel$Change$Stop.INSTANCE;
                Object obj7 = QueueModel$Change$StartCurrent.INSTANCE;
                if (!isEmpty && ((list = queueModel.queue) == null || !list.isEmpty())) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (ids.contains((String) it2.next())) {
                            int i2 = queueModel.currentIndex;
                            boolean z = str != null && ids.contains(str);
                            if (!z || i2 < 0 || i2 >= queueModel.queue.size()) {
                                i = -1;
                            } else {
                                IntProgressionIterator it3 = Collections.until(i2 + 1, queueModel.queue.size()).iterator();
                                while (true) {
                                    if (it3.hasNext) {
                                        obj2 = it3.next();
                                        if (!ids.contains(queueModel.queue.get(((Number) obj2).intValue()))) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                Integer num = (Integer) obj2;
                                if (num != null) {
                                    intValue = num.intValue();
                                } else {
                                    int i3 = i2 - 1;
                                    IntProgressionIterator intProgressionIterator = new IntProgressionIterator(i3, zaa.getProgressionLastElement(i3, 0, -1), -1);
                                    while (true) {
                                        if (intProgressionIterator.hasNext) {
                                            obj3 = intProgressionIterator.next();
                                            if (!ids.contains(queueModel.queue.get(((Number) obj3).intValue()))) {
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                    Integer num2 = (Integer) obj3;
                                    intValue = num2 != null ? num2.intValue() : -1;
                                }
                                i = intValue;
                            }
                            QueueModel$$ExternalSyntheticLambda2 queueModel$$ExternalSyntheticLambda2 = new QueueModel$$ExternalSyntheticLambda2(queueModel, 0, ids);
                            int intValue2 = i >= 0 ? ((Number) queueModel$$ExternalSyntheticLambda2.invoke(Integer.valueOf(i))).intValue() : -1;
                            int intValue3 = (z || i2 < 0 || i2 >= queueModel.queue.size()) ? -1 : ((Number) queueModel$$ExternalSyntheticLambda2.invoke(Integer.valueOf(i2))).intValue();
                            List list2 = queueModel.queue;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj8 : list2) {
                                if (!ids.contains((String) obj8)) {
                                    arrayList.add(obj8);
                                }
                            }
                            queueModel.queue = arrayList;
                            List list3 = queueModel.unshuffledQueue;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj9 : list3) {
                                if (!ids.contains((String) obj9)) {
                                    arrayList2.add(obj9);
                                }
                            }
                            queueModel.unshuffledQueue = arrayList2;
                            List list4 = queueModel.shuffleHistory;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj10 : list4) {
                                if (!ids.contains((String) obj10)) {
                                    arrayList3.add(obj10);
                                }
                            }
                            queueModel.shuffleHistory = arrayList3;
                            if (!z) {
                                if (intValue3 >= 0) {
                                    queueModel.currentIndex = intValue3;
                                }
                                queueModel$Change$None = obj5;
                            } else if (intValue2 >= 0) {
                                queueModel.currentIndex = intValue2;
                                queueModel$Change$None = obj7;
                            } else {
                                queueModel.currentIndex = -1;
                                if (queueModel.queue.isEmpty()) {
                                    queueModel.queueSourceName = "";
                                }
                                queueModel$Change$None = obj6;
                            }
                            if (!queueModel$Change$None.equals(obj4)) {
                                if (queueModel$Change$None.equals(obj7)) {
                                    player2.publishQueue();
                                    player2.startCurrent(playingState);
                                } else if (queueModel$Change$None.equals(obj6)) {
                                    player2.stop();
                                    player2.publishQueue();
                                } else {
                                    if (!queueModel$Change$None.equals(obj5)) {
                                        throw new HttpException();
                                    }
                                    player2.queueChanged();
                                }
                            }
                            return unit;
                        }
                    }
                }
                queueModel$Change$None = obj4;
                if (!queueModel$Change$None.equals(obj4)) {
                }
                return unit;
            case OffsetKt.Right /* 5 */:
                Set ids2 = (Set) obj;
                Intrinsics.checkNotNullParameter(ids2, "ids");
                Set set = ids2;
                Track currentTrack3 = App.getPlayer().getCurrentTrack();
                if (CollectionsKt.contains(set, currentTrack3 != null ? currentTrack3.id : null)) {
                    App.getPlayer().refreshCurrentTrackFromLibrary();
                }
                return unit;
            case OffsetKt.End /* 6 */:
                ((Boolean) obj).getClass();
                return unit;
            case 7:
                JsonBuilder Json = (JsonBuilder) obj;
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.ignoreUnknownKeys = true;
                Json.encodeDefaults = true;
                Json.isLenient = true;
                return unit;
            case 8:
                JsonBuilder Json2 = (JsonBuilder) obj;
                Intrinsics.checkNotNullParameter(Json2, "$this$Json");
                Json2.ignoreUnknownKeys = true;
                Json2.isLenient = true;
                return unit;
            case OffsetKt.Start /* 9 */:
                HttpUrl.Builder url = (HttpUrl.Builder) obj;
                Intrinsics.checkNotNullParameter(url, "$this$url");
                url.addQueryParameter("alt", "media");
                url.addQueryParameter("supportsAllDrives", "true");
                return unit;
            case OffsetKt.Left /* 10 */:
                HttpUrl.Builder url2 = (HttpUrl.Builder) obj;
                Intrinsics.checkNotNullParameter(url2, "$this$url");
                url2.addQueryParameter("supportsAllDrives", "true");
                url2.addQueryParameter("fields", "id,trashed");
                return unit;
            case 11:
                HttpUrl.Builder url3 = (HttpUrl.Builder) obj;
                Intrinsics.checkNotNullParameter(url3, "$this$url");
                url3.addQueryParameter("fields", "user(emailAddress,displayName)");
                return unit;
            case 12:
                return String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 13:
                return Boolean.TRUE;
            case 14:
                RepeatMode it4 = (RepeatMode) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return Integer.valueOf(it4.rawValue);
            case OffsetKt.Horizontal /* 15 */:
                ArtworkShape it5 = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return Integer.valueOf(it5.rawValue);
            case 16:
                VisualizerStyle it6 = (VisualizerStyle) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return Integer.valueOf(it6.rawValue);
            case 17:
                FontStyle it7 = (FontStyle) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return Integer.valueOf(it7.rawValue);
            case 18:
                PowerMode it8 = (PowerMode) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                return Integer.valueOf(it8.rawValue);
            case 19:
                JsonBuilder Json3 = (JsonBuilder) obj;
                Intrinsics.checkNotNullParameter(Json3, "$this$Json");
                Json3.ignoreUnknownKeys = true;
                Json3.encodeDefaults = true;
                return unit;
            case 20:
                ShuffleMode it9 = (ShuffleMode) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                return Integer.valueOf(it9.rawValue);
            case 21:
                ReplayGainMode it10 = (ReplayGainMode) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                return Integer.valueOf(it10.rawValue);
            case 22:
                ReverbEngine it11 = (ReverbEngine) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                return Integer.valueOf(it11.rawValue);
            case 23:
                return Double.valueOf(Collections.coerceIn(((Double) obj).doubleValue(), 0.0d, 1.0d));
            case 24:
                return Double.valueOf(Collections.coerceIn(((Double) obj).doubleValue(), 0.0d, 1.0d));
            case 25:
                return Double.valueOf(Collections.coerceIn(((Double) obj).doubleValue(), 0.0d, 1.0d));
            case 26:
                byte[] it12 = (byte[]) obj;
                Intrinsics.checkNotNullParameter(it12, "it");
                return Boolean.valueOf(BytesKt.keyMatches(it12, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"METADATA_BLOCK_PICTURE", "COVERART", "COVERARTMIME"})));
            case 27:
                ID3TagWriter$Frame it13 = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it13, "it");
                String str2 = it13.id;
                return Boolean.valueOf(Intrinsics.areEqual(str2, "TYER") || Intrinsics.areEqual(str2, "TDRC"));
            case 28:
                ID3TagWriter$Frame it14 = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it14, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it14.id, "TRCK"));
            default:
                ID3TagWriter$Frame it15 = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it15, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it15.id, "TPOS"));
        }
    }
}
