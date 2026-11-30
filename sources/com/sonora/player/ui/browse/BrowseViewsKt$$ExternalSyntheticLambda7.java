package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.library.DuplicateMemory;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MergedSongGroup;
import com.sonora.player.library.Track;
import com.sonora.player.ui.settings.SettingsEntryKt$LibrarySection$5$1$1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;

    public /* synthetic */ BrowseViewsKt$$ExternalSyntheticLambda7(MediaLibrary mediaLibrary, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        MediaLibrary mediaLibrary = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                List<MergedSongGroup> mergedGroups = mediaLibrary.getMergedGroups();
                ArrayList arrayList = new ArrayList();
                for (MergedSongGroup mergedSongGroup : mergedGroups) {
                    Track track = mediaLibrary.track(mergedSongGroup.keeper);
                    MergedGroup mergedGroup = track != null ? new MergedGroup(track, mergedSongGroup.copies) : null;
                    if (mergedGroup != null) {
                        arrayList.add(mergedGroup);
                    }
                }
                break;
            case OffsetKt.Right /* 5 */:
                ExecutorService executorService = MediaLibrary.saveQueue;
                break;
            case OffsetKt.End /* 6 */:
                DuplicateMemory duplicateMemory = mediaLibrary.getDuplicateMemory();
                EmptyMap emptyMap = EmptyMap.INSTANCE;
                mediaLibrary.setDuplicateMemory(DuplicateMemory.copy$default(duplicateMemory, false, emptyMap, emptyMap, null, null, 25));
                mediaLibrary.saveDuplicates();
                mediaLibrary.reconcileDuplicates();
                mediaLibrary.save();
                break;
            case 7:
                break;
            case 8:
                break;
            case OffsetKt.Start /* 9 */:
                break;
            case OffsetKt.Left /* 10 */:
                break;
            case 11:
                ArrayList tracks = mediaLibrary.tracks(CollectionsKt.take(mediaLibrary.getRecentlyPlayedIds(), 20));
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = tracks.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (hashSet.add(((Track) next).id)) {
                        arrayList2.add(next);
                    }
                }
                break;
            case 12:
                mediaLibrary.cancelScan();
                break;
            case 13:
                int size = mediaLibrary.tracks.size();
                double totalDuration = mediaLibrary.getTotalDuration();
                Iterator<E> it2 = mediaLibrary._tracks.getReadable$runtime_release().list.iterator();
                long j = 0;
                while (it2.hasNext()) {
                    j += ((Track) it2.next()).fileSize;
                }
                break;
            case 14:
                break;
            case OffsetKt.Horizontal /* 15 */:
                break;
            case 16:
                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$LibrarySection$5$1$1(mediaLibrary, null), 3);
                break;
            default:
                mediaLibrary.cancelScan();
                break;
        }
        return unit;
    }
}
