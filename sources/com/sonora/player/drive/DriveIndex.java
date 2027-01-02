package com.sonora.player.drive;

import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import coil.memory.RealStrongMemoryCache;
import coil.network.HttpException;
import com.sonora.player.core.JsonStore;
import com.sonora.player.drive.DriveJournalRecord;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public final class DriveIndex {
    public Map files;
    public Set ignoredIDs;
    public Object interrupted;
    public boolean journalOpen;
    public final RealStrongMemoryCache store;
    public List syncedFolders;
    public int unsavedChanges;
    public List unsettledPaths;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List, kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    public DriveIndex(RealStrongMemoryCache realStrongMemoryCache) {
        Object createFailure;
        Object createFailure2;
        DriveJournalRecord driveJournalRecord;
        this.store = realStrongMemoryCache;
        ?? r0 = EmptyList.INSTANCE;
        this.interrupted = r0;
        this.unsettledPaths = r0;
        JsonImpl jsonImpl = JsonStore.json;
        File file = (File) realStrongMemoryCache.weakMemoryCache;
        DriveIndexSnapshot driveIndexSnapshot = (DriveIndexSnapshot) JsonStore.load(new File(file, "SonoraGoogleDrive.json"), DriveIndexSnapshot.Companion.serializer());
        driveIndexSnapshot = driveIndexSnapshot == null ? new DriveIndexSnapshot(null, null, null, 15) : driveIndexSnapshot;
        this.files = driveIndexSnapshot.files;
        this.syncedFolders = driveIndexSnapshot.syncedFolders;
        List list = driveIndexSnapshot.ignored;
        this.ignoredIDs = CollectionsKt.toSet(list == null ? r0 : list);
        File file2 = new File(file, "SonoraGoogleDrive.journal");
        if (file2.isFile()) {
            try {
                createFailure = FilesKt.readLines(file2, Charsets.UTF_8);
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            List<String> list2 = (List) (createFailure instanceof Result.Failure ? null : createFailure);
            if (list2 != null) {
                r0 = new ArrayList();
                for (String str : list2) {
                    if (StringsKt.isBlank(str)) {
                        driveJournalRecord = null;
                    } else {
                        try {
                            createFailure2 = (DriveJournalRecord) JsonStore.json.decodeFromString(str, DriveJournalRecord.Companion.serializer());
                        } catch (Throwable th2) {
                            createFailure2 = ResultKt.createFailure(th2);
                        }
                        driveJournalRecord = (DriveJournalRecord) (createFailure2 instanceof Result.Failure ? null : createFailure2);
                    }
                    if (driveJournalRecord != null) {
                        r0.add(driveJournalRecord);
                    }
                }
            }
        }
        if (r0.isEmpty()) {
            return;
        }
        this.journalOpen = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map map = this.files;
        for (DriveJournalRecord driveJournalRecord2 : r0) {
            int ordinal = driveJournalRecord2.kind.ordinal();
            String str2 = driveJournalRecord2.id;
            if (ordinal == 0) {
                linkedHashMap.put(str2, driveJournalRecord2);
            } else if (ordinal == 1) {
                linkedHashMap.remove(str2);
                DriveIndexEntry driveIndexEntry = driveJournalRecord2.entry;
                if (driveIndexEntry != null) {
                    map = MapsKt__MapsKt.plus(map, new Pair(str2, driveIndexEntry));
                    linkedHashMap2.put(str2, driveIndexEntry.relativePath);
                }
            } else if (ordinal == 2) {
                linkedHashMap.remove(str2);
            } else {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                linkedHashMap.remove(str2);
                linkedHashMap2.remove(str2);
                map = MapsKt__MapsKt.minus(str2, map);
            }
        }
        this.files = map;
        Collection<DriveJournalRecord> values = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (DriveJournalRecord driveJournalRecord3 : values) {
            DriveIndexEntry driveIndexEntry2 = driveJournalRecord3.entry;
            DriveInterrupted driveInterrupted = driveIndexEntry2 == null ? null : new DriveInterrupted(driveJournalRecord3.id, driveIndexEntry2, driveJournalRecord3.fresh, driveJournalRecord3.video, driveJournalRecord3.expected);
            if (driveInterrupted != null) {
                arrayList.add(driveInterrupted);
            }
        }
        this.interrupted = arrayList;
        Collection values2 = linkedHashMap2.values();
        Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
        this.unsettledPaths = CollectionsKt.toList(CollectionsKt.toMutableSet(values2));
    }

    public final List adopt(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!this.files.containsKey((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        this.files = MapsKt__MapsKt.plus(this.files, linkedHashMap2);
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            journal(new DriveJournalRecord(DriveJournalRecord.Kind.done, (String) entry2.getKey(), (DriveIndexEntry) entry2.getValue(), 56));
        }
        save();
        Collection values = linkedHashMap2.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(((DriveIndexEntry) it.next()).relativePath);
        }
        return arrayList;
    }

    public final List driveFileIDs(String localPath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Map map = this.files;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((DriveIndexEntry) entry.getValue()).relativePath, localPath)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt.sorted(linkedHashMap.keySet());
    }

    public final void failDownload(String fileID, boolean z) {
        Intrinsics.checkNotNullParameter(fileID, "fileID");
        if (!z) {
            journal(new DriveJournalRecord(DriveJournalRecord.Kind.fail, fileID, null, 60));
            return;
        }
        setEntry(fileID, null);
        journal(new DriveJournalRecord(DriveJournalRecord.Kind.forget, fileID, null, 60));
        int i = this.unsavedChanges + 1;
        this.unsavedChanges = i;
        if (i >= 10) {
            save();
        }
    }

    public final boolean isSynced(String folderID) {
        Intrinsics.checkNotNullParameter(folderID, "folderID");
        List list = this.syncedFolders;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((DriveSyncedFolder) it.next()).id, folderID)) {
                return true;
            }
        }
        return false;
    }

    public final void journal(DriveJournalRecord driveJournalRecord) {
        this.journalOpen = true;
        RealStrongMemoryCache realStrongMemoryCache = this.store;
        ((ThreadPoolExecutor) realStrongMemoryCache.cache).execute(new MediaLibrary$$ExternalSyntheticLambda5(realStrongMemoryCache, new File((File) realStrongMemoryCache.weakMemoryCache, "SonoraGoogleDrive.journal"), driveJournalRecord, 28));
    }

    public final void journalForgotten(List list) {
        if (this.journalOpen) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DriveJournalRecord driveJournalRecord = new DriveJournalRecord(DriveJournalRecord.Kind.forget, (String) it.next(), null, 60);
                RealStrongMemoryCache realStrongMemoryCache = this.store;
                ((ThreadPoolExecutor) realStrongMemoryCache.cache).execute(new MediaLibrary$$ExternalSyntheticLambda5(realStrongMemoryCache, new File((File) realStrongMemoryCache.weakMemoryCache, "SonoraGoogleDrive.journal"), driveJournalRecord, 28));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final ArrayList recover(Map landed) {
        Intrinsics.checkNotNullParameter(landed, "landed");
        for (DriveInterrupted driveInterrupted : this.interrupted) {
            DriveIndexEntry driveIndexEntry = (DriveIndexEntry) landed.get(driveInterrupted.id);
            String str = driveInterrupted.id;
            if (driveIndexEntry != null) {
                setEntry(str, driveIndexEntry);
                journal(new DriveJournalRecord(DriveJournalRecord.Kind.done, str, driveIndexEntry, 56));
            } else {
                journal(new DriveJournalRecord(DriveJournalRecord.Kind.fail, str, null, 60));
            }
        }
        this.interrupted = EmptyList.INSTANCE;
        if (!landed.isEmpty()) {
            save();
        }
        Collection values = landed.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(((DriveIndexEntry) it.next()).relativePath);
        }
        return arrayList;
    }

    public final void save() {
        this.unsavedChanges = 0;
        DriveIndexSnapshot driveIndexSnapshot = new DriveIndexSnapshot(this.files, this.syncedFolders, this.ignoredIDs.isEmpty() ? null : CollectionsKt.sorted(this.ignoredIDs), 1);
        RealStrongMemoryCache realStrongMemoryCache = this.store;
        ((ThreadPoolExecutor) realStrongMemoryCache.cache).execute(new MediaLibrary$$ExternalSyntheticLambda5(new File((File) realStrongMemoryCache.weakMemoryCache, "SonoraGoogleDrive.json"), 27, driveIndexSnapshot));
    }

    public final void setEntry(String fileID, DriveIndexEntry driveIndexEntry) {
        Intrinsics.checkNotNullParameter(fileID, "fileID");
        this.files = driveIndexEntry == null ? MapsKt__MapsKt.minus(fileID, this.files) : MapsKt__MapsKt.plus(this.files, new Pair(fileID, driveIndexEntry));
    }

    public final void settle() {
        if (this.unsavedChanges > 0) {
            save();
        }
        if (this.journalOpen) {
            RealStrongMemoryCache realStrongMemoryCache = this.store;
            ((ThreadPoolExecutor) realStrongMemoryCache.cache).execute(new ComponentDialog$$ExternalSyntheticLambda1(realStrongMemoryCache, new File((File) realStrongMemoryCache.weakMemoryCache, "SonoraGoogleDrive.journal")));
            this.journalOpen = false;
        }
    }
}
