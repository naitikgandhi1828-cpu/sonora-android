package com.sonora.player.drive;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class DrivePlanner$plan$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LinkedHashSet $busyIDs;
    public final /* synthetic */ List $candidates;
    public final /* synthetic */ ArrayList $inFlight;
    public final /* synthetic */ Map $index;
    public final /* synthetic */ File $root;
    public final /* synthetic */ boolean $wifiOnly;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrivePlanner$plan$2(List list, Map map, LinkedHashSet linkedHashSet, boolean z, File file, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.$candidates = list;
        this.$index = map;
        this.$busyIDs = linkedHashSet;
        this.$wifiOnly = z;
        this.$root = file;
        this.$inFlight = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        File file = this.$root;
        ArrayList arrayList = this.$inFlight;
        return new DrivePlanner$plan$2(this.$candidates, this.$index, this.$busyIDs, this.$wifiOnly, file, arrayList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DrivePlanner$plan$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0268, code lost:
    
        r42 = r28;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0278  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        Iterator it;
        Map map;
        LinkedHashSet linkedHashSet;
        File file;
        String str2;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet2;
        LinkedHashSet linkedHashSet3;
        File file2;
        ArrayList arrayList2;
        boolean equals;
        String str3;
        boolean z;
        String str4;
        DriveItem driveItem;
        String fileName;
        String str5;
        Object obj2;
        DrivePlanner$plan$2 drivePlanner$plan$2 = this;
        ResultKt.throwOnFailure(obj);
        List candidates = drivePlanner$plan$2.$candidates;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Map index = drivePlanner$plan$2.$index;
        Intrinsics.checkNotNullParameter(index, "index");
        LinkedHashSet linkedHashSet4 = drivePlanner$plan$2.$busyIDs;
        File file3 = drivePlanner$plan$2.$root;
        ArrayList arrayList3 = drivePlanner$plan$2.$inFlight;
        ArrayList arrayList4 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it2 = index.entrySet().iterator();
        while (true) {
            str = "toLowerCase(...)";
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            String str6 = (String) entry.getKey();
            DriveIndexEntry driveIndexEntry = (DriveIndexEntry) entry.getValue();
            String lowerCase = driveIndexEntry.relativePath.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap2.put(lowerCase, str6);
            linkedHashMap3.put(str6, new Pair(Long.valueOf(driveIndexEntry.size), driveIndexEntry.md5));
            arrayList4 = arrayList4;
            linkedHashMap = linkedHashMap;
        }
        ArrayList arrayList5 = arrayList4;
        LinkedHashMap linkedHashMap4 = linkedHashMap;
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            DriveJob driveJob = (DriveJob) it3.next();
            String lowerCase2 = driveJob.relativePath.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String str7 = driveJob.id;
            linkedHashMap2.put(lowerCase2, str7);
            linkedHashMap3.put(str7, new Pair(driveJob.expectedSize, driveJob.md5));
        }
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        Iterator it4 = candidates.iterator();
        int i = 0;
        while (it4.hasNext()) {
            DriveCandidate driveCandidate = (DriveCandidate) it4.next();
            DriveItem driveItem2 = driveCandidate.item;
            if (!driveItem2.isFolder) {
                String str8 = driveItem2.id;
                if (linkedHashSet5.add(str8) && !linkedHashSet4.contains(str8)) {
                    DriveIndexEntry driveIndexEntry2 = (DriveIndexEntry) index.get(str8);
                    boolean z2 = drivePlanner$plan$2.$wifiOnly;
                    String str9 = driveItem2.md5;
                    it = it4;
                    Long l = driveItem2.size;
                    if (driveIndexEntry2 != null) {
                        if (new File(file3, driveIndexEntry2.relativePath).exists()) {
                            String str10 = driveIndexEntry2.md5;
                            if (str10 == null || str9 == null) {
                                if (l != null) {
                                    linkedHashSet3 = linkedHashSet4;
                                    file2 = file3;
                                    if (l.longValue() != driveIndexEntry2.size) {
                                        equals = false;
                                    }
                                } else {
                                    linkedHashSet3 = linkedHashSet4;
                                    file2 = file3;
                                }
                                String str11 = driveIndexEntry2.modifiedTime;
                                equals = (str11 == null || (str3 = driveItem2.modifiedTime) == null) ? true : str11.equals(str3);
                            } else {
                                equals = str10.equals(str9);
                                linkedHashSet3 = linkedHashSet4;
                                file2 = file3;
                            }
                            if (equals) {
                                i++;
                                arrayList2 = arrayList5;
                                drivePlanner$plan$2 = this;
                                arrayList5 = arrayList2;
                                it4 = it;
                                linkedHashSet4 = linkedHashSet3;
                                file3 = file2;
                            }
                        } else {
                            linkedHashSet3 = linkedHashSet4;
                            file2 = file3;
                        }
                        arrayList2 = arrayList5;
                        arrayList2.add(new DriveJob(driveItem2.size, driveItem2.id, driveItem2.name, driveIndexEntry2.relativePath, driveItem2.md5, driveItem2.modifiedTime, z2, driveItem2.isVideo));
                        drivePlanner$plan$2 = this;
                        arrayList5 = arrayList2;
                        it4 = it;
                        linkedHashSet4 = linkedHashSet3;
                        file3 = file2;
                    } else {
                        linkedHashSet = linkedHashSet4;
                        File file4 = file3;
                        ArrayList arrayList6 = arrayList5;
                        List list = driveCandidate.folders;
                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            arrayList7.add(DriveFileNames.sanitised((String) it5.next()));
                        }
                        Object obj3 = DriveFileNames.mimeExtensions;
                        String fileName2 = DriveFileNames.sanitised(driveItem2.localName);
                        linkedHashSet2 = linkedHashSet5;
                        int i2 = 1;
                        while (true) {
                            if (i2 > 300) {
                                str2 = str;
                                file = file4;
                                map = index;
                                arrayList = arrayList6;
                                break;
                            }
                            ArrayList arrayList8 = arrayList6;
                            if (i2 != 1) {
                                Object obj4 = DriveFileNames.mimeExtensions;
                                Intrinsics.checkNotNullParameter(fileName2, "fileName");
                                String pathExtension = DriveFileNames.pathExtension(fileName2);
                                z = z2;
                                String deletingPathExtension = DriveFileNames.deletingPathExtension(fileName2);
                                str4 = fileName2;
                                if (pathExtension.length() != 0) {
                                    driveItem = driveItem2;
                                    fileName = deletingPathExtension + " (" + i2 + ")." + pathExtension;
                                    Object obj5 = DriveFileNames.mimeExtensions;
                                    Intrinsics.checkNotNullParameter(fileName, "fileName");
                                    String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus(fileName, arrayList7), "/", null, null, null, 62);
                                    String lowerCase3 = joinToString$default.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, str);
                                    str5 = (String) linkedHashMap2.get(lowerCase3);
                                    if (str5 != null) {
                                        File file5 = file4;
                                        File file6 = new File(file5, joinToString$default);
                                        if (!file6.exists()) {
                                            DriveItem driveItem3 = driveItem;
                                            map = index;
                                            file = file5;
                                            str2 = str;
                                            arrayList = arrayList8;
                                            arrayList.add(new DriveJob(driveItem3.size, driveItem3.id, driveItem3.name, joinToString$default, driveItem3.md5, driveItem3.modifiedTime, z, driveItem3.isVideo));
                                            linkedHashMap2.put(lowerCase3, str8);
                                            linkedHashMap3.put(str8, new Pair(l, str9));
                                            break;
                                        }
                                        if (l != null) {
                                            if (Intrinsics.areEqual(file6.isFile() ? Long.valueOf(file6.length()) : null, l)) {
                                                DriveItem driveItem4 = driveItem;
                                                linkedHashMap4.put(str8, new DriveIndexEntry(joinToString$default, l.longValue(), driveItem4.md5, driveItem4.modifiedTime));
                                                linkedHashMap2.put(lowerCase3, str8);
                                                linkedHashMap3.put(str8, new Pair(l, str9));
                                                i++;
                                                drivePlanner$plan$2 = this;
                                                linkedHashSet5 = linkedHashSet2;
                                                file3 = file5;
                                                it4 = it;
                                                linkedHashSet4 = linkedHashSet;
                                                break;
                                            }
                                        }
                                        i2++;
                                        driveItem2 = driveItem;
                                        file4 = file5;
                                        fileName2 = str4;
                                        z2 = z;
                                        arrayList6 = arrayList8;
                                    } else {
                                        Pair pair = (Pair) linkedHashMap3.get(str5);
                                        if (pair == null || (obj2 = pair.second) == null || str9 == null || !obj2.equals(str9) || !Intrinsics.areEqual(pair.first, l)) {
                                            i2++;
                                            driveItem2 = driveItem;
                                            fileName2 = str4;
                                            z2 = z;
                                            arrayList6 = arrayList8;
                                        } else {
                                            DriveIndexEntry driveIndexEntry3 = (DriveIndexEntry) index.get(str5);
                                            if (driveIndexEntry3 == null) {
                                                driveIndexEntry3 = (DriveIndexEntry) linkedHashMap4.get(str5);
                                            }
                                            if (driveIndexEntry3 != null) {
                                                linkedHashMap4.put(str8, driveIndexEntry3);
                                            }
                                            i++;
                                            drivePlanner$plan$2 = this;
                                            linkedHashSet5 = linkedHashSet2;
                                            it4 = it;
                                            linkedHashSet4 = linkedHashSet;
                                            file3 = file4;
                                        }
                                    }
                                } else {
                                    fileName = deletingPathExtension + " (" + i2 + ")";
                                }
                            } else {
                                z = z2;
                                fileName = fileName2;
                                str4 = fileName;
                            }
                            driveItem = driveItem2;
                            Object obj52 = DriveFileNames.mimeExtensions;
                            Intrinsics.checkNotNullParameter(fileName, "fileName");
                            String joinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.plus(fileName, arrayList7), "/", null, null, null, 62);
                            String lowerCase32 = joinToString$default2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase32, str);
                            str5 = (String) linkedHashMap2.get(lowerCase32);
                            if (str5 != null) {
                            }
                        }
                        drivePlanner$plan$2 = this;
                        linkedHashSet5 = linkedHashSet2;
                        arrayList5 = arrayList;
                        it4 = it;
                        linkedHashSet4 = linkedHashSet;
                        index = map;
                        file3 = file;
                        str = str2;
                    }
                }
            }
            it = it4;
            map = index;
            linkedHashSet = linkedHashSet4;
            file = file3;
            str2 = str;
            arrayList = arrayList5;
            linkedHashSet2 = linkedHashSet5;
            drivePlanner$plan$2 = this;
            linkedHashSet5 = linkedHashSet2;
            arrayList5 = arrayList;
            it4 = it;
            linkedHashSet4 = linkedHashSet;
            index = map;
            file3 = file;
            str = str2;
        }
        return new DrivePlan(arrayList5, linkedHashMap4, i);
    }
}
