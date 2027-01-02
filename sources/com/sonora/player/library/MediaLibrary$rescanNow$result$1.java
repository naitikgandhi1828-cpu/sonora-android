package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.util.Bitmaps;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.signin.zaa;
import com.sonora.player.library.CueSheet;
import com.sonora.player.library.LibraryIndexer;
import com.sonora.player.library.MetadataReader;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class MediaLibrary$rescanNow$result$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LibraryIndexer.IndexSettings $cfg;
    public final /* synthetic */ File $dir;
    public final /* synthetic */ AtomicReference $latest;
    public final /* synthetic */ FolderRoot $root;
    public final /* synthetic */ int $token;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$rescanNow$result$1(MediaLibrary mediaLibrary, FolderRoot folderRoot, File file, LibraryIndexer.IndexSettings indexSettings, AtomicReference atomicReference, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$root = folderRoot;
        this.$dir = file;
        this.$cfg = indexSettings;
        this.$latest = atomicReference;
        this.$token = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$rescanNow$result$1(this.this$0, this.$root, this.$dir, this.$cfg, this.$latest, this.$token, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$rescanNow$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:344:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x098d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0979  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<M3UEntry> list;
        String trimSpaces;
        String str;
        String str2;
        String str3;
        AtomicReference atomicReference;
        HashSet hashSet;
        int i;
        int i2;
        Iterator it;
        FolderRoot folderRoot;
        String str4;
        LibraryIndexer.IndexSettings indexSettings;
        String str5;
        String str6;
        String str7;
        byte[] bArr;
        Iterator it2;
        MediaLibrary mediaLibrary;
        int i3;
        ArrayList arrayList;
        String str8;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashSet hashSet2;
        CueSheet cueSheet;
        String str9;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        HashSet hashSet3;
        double doubleValue;
        double d;
        CueSheet.Entry copy$default;
        File parentFile;
        String str10;
        Iterator it3;
        double d2;
        byte[] bArr2;
        ResultKt.throwOnFailure(obj);
        MediaLibrary mediaLibrary2 = this.this$0;
        LibraryIndexer libraryIndexer = mediaLibrary2.indexer;
        FolderRoot folderRoot2 = this.$root;
        File file = this.$dir;
        LibraryIndexer.IndexSettings indexSettings2 = this.$cfg;
        AtomicReference atomicReference2 = this.$latest;
        int i4 = this.$token;
        libraryIndexer.getClass();
        libraryIndexer.cancelled = false;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList walk = Bitmaps.walk(file, SetsKt.plus(indexSettings2.skipTopFolders, indexSettings2.skipFolders), new BitmapFactoryDecoder$$ExternalSyntheticLambda0(7, libraryIndexer));
        if (walk == null) {
            return new IndexResult(null, null, null, 0, false, 31);
        }
        if (libraryIndexer.cancelled) {
            return new IndexResult(arrayList8, arrayList9, arrayList10, 0, true, 32);
        }
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        Iterator it4 = walk.iterator();
        while (it4.hasNext()) {
            FolderWalker$Entry folderWalker$Entry = (FolderWalker$Entry) it4.next();
            Set set = AudioFormats.supported;
            Iterator it5 = it4;
            String name = folderWalker$Entry.file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String extensionOf = AudioFormats.extensionOf(name);
            if (extensionOf.length() != 0) {
                if (AudioFormats.isPlayable(extensionOf)) {
                    arrayList11.add(folderWalker$Entry);
                } else if (extensionOf.equals("cue") && indexSettings2.parseCueSheets) {
                    arrayList12.add(folderWalker$Entry);
                } else if (AudioFormats.playlistExtensions.contains(extensionOf) && indexSettings2.importM3U) {
                    arrayList13.add(folderWalker$Entry);
                } else if (AudioFormats.unsupportedButKnown.contains(extensionOf)) {
                    arrayList10.add(folderWalker$Entry.file.getName());
                }
            }
            it4 = it5;
        }
        int size = arrayList11.size();
        String absolutePath = file.getAbsolutePath();
        String str11 = "getAbsolutePath(...)";
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String standardizedPath = PathTextKt.standardizedPath(absolutePath);
        String str12 = "getName(...)";
        HashSet hashSet4 = new HashSet();
        Iterator it6 = arrayList12.iterator();
        String str13 = "iterator(...)";
        Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
        while (true) {
            LibraryIndexer.IndexSettings indexSettings3 = indexSettings2;
            AtomicReference atomicReference3 = atomicReference2;
            String str14 = "next(...)";
            if (!it6.hasNext()) {
                int i5 = i4;
                String str15 = str13;
                int i6 = size;
                MediaLibrary mediaLibrary3 = mediaLibrary2;
                LibraryIndexer libraryIndexer2 = libraryIndexer;
                FolderRoot folderRoot3 = folderRoot2;
                String str16 = standardizedPath;
                ArrayList arrayList14 = arrayList9;
                ArrayList arrayList15 = arrayList10;
                ArrayList arrayList16 = arrayList11;
                HashSet hashSet5 = hashSet4;
                ArrayList arrayList17 = arrayList8;
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                HashSet hashSet6 = new HashSet();
                Iterator it7 = arrayList16.iterator();
                Intrinsics.checkNotNullExpressionValue(it7, str15);
                int i7 = 0;
                while (it7.hasNext()) {
                    Object next = it7.next();
                    Intrinsics.checkNotNullExpressionValue(next, str14);
                    FolderWalker$Entry folderWalker$Entry2 = (FolderWalker$Entry) next;
                    LibraryIndexer libraryIndexer3 = libraryIndexer2;
                    if (libraryIndexer3.cancelled) {
                        return new IndexResult(arrayList17, arrayList14, arrayList15, i6, true, 32);
                    }
                    int i8 = i7 + 1;
                    if (!hashSet5.isEmpty()) {
                        String absolutePath2 = folderWalker$Entry2.file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, str11);
                        if (hashSet5.contains(PathTextKt.standardizedPath(absolutePath2))) {
                            i = i8;
                            str4 = str11;
                            i2 = i5;
                            indexSettings = indexSettings3;
                            atomicReference = atomicReference3;
                            folderRoot = folderRoot3;
                            hashSet = hashSet5;
                            it = it7;
                            str5 = str14;
                            it7 = it;
                            str14 = str5;
                            hashSet5 = hashSet;
                            i5 = i2;
                            folderRoot3 = folderRoot;
                            str11 = str4;
                            indexSettings3 = indexSettings;
                            libraryIndexer2 = libraryIndexer3;
                            atomicReference3 = atomicReference;
                            i7 = i;
                        }
                    }
                    String str17 = folderWalker$Entry2.relativePath;
                    atomicReference = atomicReference3;
                    if (atomicReference.getAndSet(new IndexProgress(i8, arrayList16.size(), str17)) == null) {
                        hashSet = hashSet5;
                        i = i8;
                        int i9 = i5;
                        it = it7;
                        i2 = i9;
                        JobKt.launch$default(mediaLibrary3.scope, null, null, new MediaLibrary$rescanNow$result$1$1$1(atomicReference, mediaLibrary3, i9, null), 3);
                    } else {
                        hashSet = hashSet5;
                        i = i8;
                        i2 = i5;
                        it = it7;
                    }
                    FolderRoot folderRoot4 = folderRoot3;
                    folderRoot = folderRoot4;
                    str4 = str11;
                    MetadataReader.FileInfo readKeeping = Contexts.readKeeping(libraryIndexer3.reader, folderWalker$Entry2.file, folderRoot4.id, str17, new DialogsKt$$ExternalSyntheticLambda8(hashMap, hashMap2, libraryIndexer3, 1));
                    if (readKeeping == null) {
                        indexSettings = indexSettings3;
                        str5 = str14;
                        it7 = it;
                        str14 = str5;
                        hashSet5 = hashSet;
                        i5 = i2;
                        folderRoot3 = folderRoot;
                        str11 = str4;
                        indexSettings3 = indexSettings;
                        libraryIndexer2 = libraryIndexer3;
                        atomicReference3 = atomicReference;
                        i7 = i;
                    } else {
                        Track track = readKeeping.track;
                        indexSettings = indexSettings3;
                        double d3 = indexSettings.minimumSeconds;
                        str5 = str14;
                        double d4 = track.duration;
                        if (d4 <= 0.0d || d4 >= d3) {
                            String albumKey = track.getAlbumKey();
                            String str18 = (String) hashMap.get(albumKey);
                            if (str18 == null) {
                                if (hashMap2.containsKey(albumKey)) {
                                    str18 = (String) hashMap2.get(albumKey);
                                } else {
                                    str18 = libraryIndexer3.artwork.hasArtwork(albumKey);
                                    hashMap2.put(albumKey, str18);
                                }
                            }
                            if (str18 != null || (bArr = readKeeping.artwork) == null) {
                                if (str18 == null) {
                                    File parentFile2 = folderWalker$Entry2.file.getParentFile();
                                    if (parentFile2 == null || (str7 = parentFile2.getPath()) == null) {
                                        str7 = "";
                                    }
                                    String m = ErrorCode$EnumUnboxingLocalUtility.m(str7, "|", albumKey);
                                    if (parentFile2 != null && hashSet6.add(m)) {
                                        str6 = libraryIndexer3.artwork.importSidecarArtwork(parentFile2, albumKey);
                                    }
                                }
                                str6 = str18;
                            } else {
                                str6 = libraryIndexer3.artwork.store(albumKey, bArr);
                            }
                            if (str6 != null) {
                                hashMap.put(albumKey, str6);
                                track = Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, str6, false, -1, 11);
                            }
                            arrayList17.add(track);
                        }
                        it7 = it;
                        str14 = str5;
                        hashSet5 = hashSet;
                        i5 = i2;
                        folderRoot3 = folderRoot;
                        str11 = str4;
                        indexSettings3 = indexSettings;
                        libraryIndexer2 = libraryIndexer3;
                        atomicReference3 = atomicReference;
                        i7 = i;
                    }
                }
                String str19 = str14;
                LibraryIndexer libraryIndexer4 = libraryIndexer2;
                HashMap hashMap3 = new HashMap();
                Iterator it8 = arrayList17.iterator();
                Intrinsics.checkNotNullExpressionValue(it8, str15);
                while (it8.hasNext()) {
                    Object next2 = it8.next();
                    String str20 = str19;
                    Intrinsics.checkNotNullExpressionValue(next2, str20);
                    Track track2 = (Track) next2;
                    hashMap3.putIfAbsent(track2.relativePath, track2.id);
                    str19 = str20;
                }
                String str21 = str19;
                Iterator it9 = arrayList13.iterator();
                Intrinsics.checkNotNullExpressionValue(it9, str15);
                while (it9.hasNext()) {
                    Object next3 = it9.next();
                    Intrinsics.checkNotNullExpressionValue(next3, str21);
                    FolderWalker$Entry folderWalker$Entry3 = (FolderWalker$Entry) next3;
                    if (libraryIndexer4.cancelled) {
                        return new IndexResult(arrayList17, arrayList14, arrayList15, i6, true, 32);
                    }
                    String readText = zaa.readText(folderWalker$Entry3.file);
                    if (readText == null) {
                        list = EmptyList.INSTANCE;
                    } else {
                        ArrayList arrayList18 = new ArrayList();
                        Iterator it10 = StringsKt.split$default(readText, Arrays.copyOf(PathTextKt.lineBreaks, 7)).iterator();
                        while (true) {
                            String str22 = null;
                            Double d5 = null;
                            while (it10.hasNext()) {
                                trimSpaces = PathTextKt.trimSpaces((String) it10.next());
                                if (trimSpaces.length() != 0) {
                                    if (StringsKt__StringsJVMKt.startsWith(trimSpaces, "#EXTINF:", false)) {
                                        String drop = StringsKt.drop(trimSpaces, 8);
                                        int indexOf$default = StringsKt.indexOf$default((CharSequence) drop, ',', 0, false, 6);
                                        if (indexOf$default >= 0) {
                                            String substring = drop.substring(0, indexOf$default);
                                            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                                            Double swiftDouble = PathTextKt.swiftDouble(PathTextKt.trimSpaces(substring));
                                            String substring2 = drop.substring(indexOf$default + 1);
                                            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                                            d5 = swiftDouble;
                                            str22 = PathTextKt.trimSpaces(substring2);
                                        }
                                    } else if (!StringsKt__StringsJVMKt.startsWith(trimSpaces, "#", false)) {
                                        break;
                                    }
                                }
                            }
                            arrayList18.add(new M3UEntry(trimSpaces, str22, d5));
                        }
                        list = arrayList18;
                    }
                    if (!list.isEmpty()) {
                        File parentFile3 = folderWalker$Entry3.file.getParentFile();
                        if (parentFile3 == null || (str = parentFile3.getAbsolutePath()) == null) {
                            str = str16;
                        }
                        ArrayList arrayList19 = new ArrayList();
                        for (M3UEntry m3UEntry : list) {
                            if (StringsKt.contains$default(m3UEntry.path, '\\') && !StringsKt.contains$default(m3UEntry.path, '/')) {
                                str2 = StringsKt__StringsJVMKt.replace$default(m3UEntry.path, '\\', '/');
                                if (!StringsKt__StringsJVMKt.startsWith(str2, "/", false)) {
                                    str2 = ErrorCode$EnumUnboxingLocalUtility.m(str, "/", str2);
                                }
                                String str23 = str16;
                                str3 = (String) hashMap3.get(PathTextKt.relativePathOf(str2, str23));
                                if (str3 == null) {
                                    arrayList19.add(str3);
                                }
                                str16 = str23;
                            }
                            str2 = m3UEntry.path;
                            if (!StringsKt__StringsJVMKt.startsWith(str2, "/", false)) {
                            }
                            String str232 = str16;
                            str3 = (String) hashMap3.get(PathTextKt.relativePathOf(str2, str232));
                            if (str3 == null) {
                            }
                            str16 = str232;
                        }
                        String str24 = str16;
                        if (!arrayList19.isEmpty()) {
                            String name2 = folderWalker$Entry3.file.getName();
                            String str25 = str12;
                            Intrinsics.checkNotNullExpressionValue(name2, str25);
                            arrayList14.add(new Playlist(25, PathTextKt.deletingPathExtension(name2), folderWalker$Entry3.relativePath, arrayList19));
                            str12 = str25;
                        }
                        str16 = str24;
                    }
                }
                return new IndexResult(arrayList17, arrayList14, arrayList15, i6, libraryIndexer4.cancelled, 32);
            }
            int i10 = i4;
            Object next4 = it6.next();
            Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
            FolderWalker$Entry folderWalker$Entry4 = (FolderWalker$Entry) next4;
            if (libraryIndexer.cancelled) {
                return new IndexResult(arrayList8, arrayList9, arrayList10, size, true, 32);
            }
            String readText2 = zaa.readText(folderWalker$Entry4.file);
            if (readText2 == null) {
                str8 = str13;
                i3 = size;
                mediaLibrary = mediaLibrary2;
                arrayList2 = arrayList8;
                arrayList3 = arrayList9;
                arrayList = arrayList10;
                it2 = it6;
                arrayList4 = arrayList11;
                hashSet2 = hashSet4;
                cueSheet = null;
            } else {
                it2 = it6;
                ArrayList arrayList20 = new ArrayList();
                mediaLibrary = mediaLibrary2;
                ArrayList arrayList21 = new ArrayList();
                i3 = size;
                arrayList = arrayList10;
                Iterator it11 = StringsKt.split$default(readText2, Arrays.copyOf(PathTextKt.lineBreaks, 7)).iterator();
                String str26 = "";
                String str27 = str26;
                String str28 = str27;
                String str29 = str28;
                boolean z = false;
                CueSheet.Entry entry = null;
                while (it11.hasNext()) {
                    Iterator it12 = it11;
                    String trimSpaces2 = PathTextKt.trimSpaces((String) it11.next());
                    if (trimSpaces2.length() == 0) {
                        str9 = str13;
                        arrayList5 = arrayList8;
                        arrayList6 = arrayList9;
                        arrayList7 = arrayList11;
                        hashSet3 = hashSet4;
                    } else {
                        arrayList6 = arrayList9;
                        String upperCase = trimSpaces2.toUpperCase(Locale.ROOT);
                        str9 = str13;
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        arrayList7 = arrayList11;
                        if (StringsKt__StringsJVMKt.startsWith(upperCase, "FILE ", false)) {
                            String firstQuoted = zaa.firstQuoted(trimSpaces2);
                            if (firstQuoted != null) {
                                arrayList20.add(firstQuoted);
                            } else {
                                List split$default = StringsKt.split$default(trimSpaces2, new char[]{' '});
                                ArrayList arrayList22 = new ArrayList();
                                for (Object obj2 : split$default) {
                                    if (((String) obj2).length() > 0) {
                                        arrayList22.add(obj2);
                                    }
                                }
                                if (arrayList22.size() >= 2) {
                                    arrayList20.add(arrayList22.get(1));
                                }
                            }
                        } else if (StringsKt__StringsJVMKt.startsWith(upperCase, "TRACK ", false)) {
                            if (entry != null) {
                                arrayList21.add(entry);
                            }
                            List split$default2 = StringsKt.split$default(trimSpaces2, new char[]{' '});
                            ArrayList arrayList23 = new ArrayList();
                            for (Object obj3 : split$default2) {
                                if (((String) obj3).length() > 0) {
                                    arrayList23.add(obj3);
                                }
                            }
                            Integer swiftInt = arrayList23.size() > 1 ? PathTextKt.swiftInt((String) arrayList23.get(1)) : null;
                            entry = new CueSheet.Entry(swiftInt != null ? swiftInt.intValue() : arrayList21.size() + 1, "", str26, 0.0d, null, null);
                            it11 = it12;
                            arrayList9 = arrayList6;
                            str13 = str9;
                            arrayList11 = arrayList7;
                            z = true;
                        } else {
                            if (StringsKt__StringsJVMKt.startsWith(upperCase, "TITLE ", false)) {
                                String firstQuoted2 = zaa.firstQuoted(trimSpaces2);
                                if (firstQuoted2 == null) {
                                    firstQuoted2 = PathTextKt.trimSpaces(StringsKt.drop(trimSpaces2, 6));
                                }
                                String str30 = firstQuoted2;
                                if (z) {
                                    if (entry != null) {
                                        copy$default = CueSheet.Entry.copy$default(entry, str30, null, 0.0d, null, null, 61);
                                        entry = copy$default;
                                        it11 = it12;
                                    }
                                    entry = null;
                                    it11 = it12;
                                } else {
                                    it11 = it12;
                                    str27 = str30;
                                }
                            } else {
                                if (StringsKt__StringsJVMKt.startsWith(upperCase, "PERFORMER ", false)) {
                                    String firstQuoted3 = zaa.firstQuoted(trimSpaces2);
                                    if (firstQuoted3 == null) {
                                        firstQuoted3 = PathTextKt.trimSpaces(StringsKt.drop(trimSpaces2, 10));
                                    }
                                    String str31 = firstQuoted3;
                                    if (z) {
                                        if (entry != null) {
                                            copy$default = CueSheet.Entry.copy$default(entry, null, str31, 0.0d, null, null, 59);
                                            entry = copy$default;
                                        }
                                        entry = null;
                                    } else {
                                        it11 = it12;
                                        str26 = str31;
                                    }
                                } else if (StringsKt__StringsJVMKt.startsWith(upperCase, "REM GENRE ", false)) {
                                    str28 = PathTextKt.trimSpaces(StringsKt.drop(trimSpaces2, 10));
                                } else if (StringsKt__StringsJVMKt.startsWith(upperCase, "REM DATE ", false)) {
                                    str29 = PathTextKt.trimSpaces(StringsKt.drop(trimSpaces2, 9));
                                } else if (StringsKt__StringsJVMKt.startsWith(upperCase, "ISRC ", false)) {
                                    if (entry != null) {
                                        copy$default = CueSheet.Entry.copy$default(entry, null, null, 0.0d, null, PathTextKt.trimSpaces(StringsKt.drop(trimSpaces2, 5)), 31);
                                        entry = copy$default;
                                    }
                                    entry = null;
                                } else if (StringsKt__StringsJVMKt.startsWith(upperCase, "INDEX 01 ", false)) {
                                    String trimSpaces3 = PathTextKt.trimSpaces(StringsKt.drop(trimSpaces2, 9));
                                    if (entry != null) {
                                        List split$default3 = StringsKt.split$default(trimSpaces3, new char[]{':'});
                                        ArrayList arrayList24 = new ArrayList();
                                        for (Object obj4 : split$default3) {
                                            if (((String) obj4).length() > 0) {
                                                arrayList24.add(obj4);
                                            }
                                        }
                                        ArrayList arrayList25 = new ArrayList();
                                        Iterator it13 = arrayList24.iterator();
                                        while (it13.hasNext()) {
                                            Double swiftDouble2 = PathTextKt.swiftDouble((String) it13.next());
                                            if (swiftDouble2 != null) {
                                                arrayList25.add(swiftDouble2);
                                            }
                                        }
                                        int size2 = arrayList25.size();
                                        if (size2 == 1) {
                                            arrayList5 = arrayList8;
                                            doubleValue = ((Number) arrayList25.get(0)).doubleValue();
                                        } else if (size2 == 2) {
                                            arrayList5 = arrayList8;
                                            doubleValue = ((Number) arrayList25.get(1)).doubleValue() + (((Number) arrayList25.get(0)).doubleValue() * 60);
                                        } else if (size2 != 3) {
                                            arrayList5 = arrayList8;
                                            doubleValue = 0.0d;
                                        } else {
                                            arrayList5 = arrayList8;
                                            doubleValue = (((Number) arrayList25.get(2)).doubleValue() / 75.0d) + ((Number) arrayList25.get(1)).doubleValue() + (((Number) arrayList25.get(0)).doubleValue() * 60);
                                        }
                                        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
                                            hashSet3 = hashSet4;
                                            d = 0.0d;
                                        } else {
                                            hashSet3 = hashSet4;
                                            d = Math.min(Math.max(0.0d, doubleValue), 1000000.0d);
                                        }
                                        entry = CueSheet.Entry.copy$default(entry, null, null, d, null, null, 55);
                                    } else {
                                        hashSet3 = hashSet4;
                                        arrayList5 = arrayList8;
                                        entry = null;
                                    }
                                }
                                it11 = it12;
                            }
                            arrayList9 = arrayList6;
                            str13 = str9;
                            arrayList11 = arrayList7;
                        }
                        hashSet3 = hashSet4;
                        arrayList5 = arrayList8;
                    }
                    arrayList8 = arrayList5;
                    hashSet4 = hashSet3;
                    it11 = it12;
                    arrayList9 = arrayList6;
                    str13 = str9;
                    arrayList11 = arrayList7;
                }
                str8 = str13;
                arrayList2 = arrayList8;
                arrayList3 = arrayList9;
                arrayList4 = arrayList11;
                hashSet2 = hashSet4;
                if (entry != null) {
                    arrayList21.add(entry);
                }
                int max = Math.max(0, arrayList21.size() - 1);
                int i11 = 0;
                while (i11 < max) {
                    int i12 = i11 + 1;
                    arrayList21.set(i11, CueSheet.Entry.copy$default((CueSheet.Entry) arrayList21.get(i11), null, null, 0.0d, Double.valueOf(((CueSheet.Entry) arrayList21.get(i12)).startTime), null, 47));
                    i11 = i12;
                }
                int size3 = arrayList21.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    if (((CueSheet.Entry) arrayList21.get(i13)).performer.length() == 0) {
                        arrayList21.set(i13, CueSheet.Entry.copy$default((CueSheet.Entry) arrayList21.get(i13), null, str26, 0.0d, null, null, 59));
                    }
                }
                cueSheet = new CueSheet(str26, str27, str28, str29, arrayList20, arrayList21);
            }
            if (cueSheet != null && (parentFile = folderWalker$Entry4.file.getParentFile()) != null && (str10 = (String) CollectionsKt.firstOrNull(cueSheet.audioFileNames)) != null) {
                File file2 = new File(parentFile, str10);
                if (!file2.isFile()) {
                    String substringAfterLast = StringsKt.substringAfterLast(str10, '\\', str10);
                    String substringAfterLast2 = StringsKt.substringAfterLast(substringAfterLast, '/', substringAfterLast);
                    if (!substringAfterLast2.equals(str10) && substringAfterLast2.length() != 0) {
                        File file3 = new File(parentFile, substringAfterLast2);
                        if (file3.isFile()) {
                            file2 = file3;
                        }
                    }
                }
                String absolutePath3 = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                String relativePathOf = PathTextKt.relativePathOf(absolutePath3, standardizedPath);
                String m2 = ErrorCode$EnumUnboxingLocalUtility.m(cueSheet.performer, "|", cueSheet.albumTitle);
                String hasArtwork = libraryIndexer.artwork.hasArtwork(m2);
                MetadataReader.FileInfo readKeeping2 = Contexts.readKeeping(libraryIndexer.reader, file2, folderRoot2.id, relativePathOf, new ID3TagWriter$$ExternalSyntheticLambda8(hasArtwork, 1));
                if (readKeeping2 != null) {
                    double d6 = readKeeping2.track.duration;
                    if (hasArtwork == null && (bArr2 = readKeeping2.artwork) != null) {
                        hasArtwork = libraryIndexer.artwork.store(m2, bArr2);
                    }
                    if (hasArtwork == null) {
                        hasArtwork = libraryIndexer.artwork.importSidecarArtwork(parentFile, m2);
                    }
                    Iterator it14 = cueSheet.entries.iterator();
                    while (it14.hasNext()) {
                        CueSheet.Entry entry2 = (CueSheet.Entry) it14.next();
                        Double d7 = entry2.endTime;
                        if (d7 != null) {
                            d2 = d7.doubleValue();
                            it3 = it14;
                        } else {
                            it3 = it14;
                            d2 = d6;
                        }
                        Track track3 = readKeeping2.track;
                        String newId = Lifecycles.newId();
                        double d8 = d6;
                        String str32 = entry2.title;
                        if (str32.length() == 0) {
                            str32 = Scale$$ExternalSyntheticOutline0.m("Track ", entry2.number);
                        }
                        String str33 = str32;
                        String str34 = entry2.performer;
                        if (str34.length() == 0) {
                            str34 = cueSheet.performer;
                        }
                        String str35 = str34;
                        String str36 = cueSheet.performer;
                        String str37 = cueSheet.albumTitle;
                        HashSet hashSet7 = hashSet2;
                        String str38 = cueSheet.genre;
                        if (str38.length() == 0) {
                            str38 = readKeeping2.track.genre;
                        }
                        String str39 = str38;
                        String str40 = standardizedPath;
                        Integer swiftInt2 = PathTextKt.swiftInt(StringsKt.take(cueSheet.date, 4));
                        if (swiftInt2 == null) {
                            swiftInt2 = readKeeping2.track.year;
                        }
                        Integer num = swiftInt2;
                        int i14 = entry2.number;
                        int size4 = cueSheet.entries.size();
                        CueSheet cueSheet2 = cueSheet;
                        double d9 = entry2.startTime;
                        ArrayList arrayList26 = arrayList2;
                        arrayList26.add(Track.copy$default(track3, newId, null, null, str33, str35, str36, str37, str39, null, num, Integer.valueOf(i14), Integer.valueOf(size4), null, null, null, Math.max(0.0d, d2 - d9), 0.0d, 0, null, null, null, null, null, null, Double.valueOf(d9), Double.valueOf(d2), 0L, 0L, 0, null, 0, hasArtwork, false, -402726386, 11));
                        arrayList2 = arrayList26;
                        it14 = it3;
                        cueSheet = cueSheet2;
                        d6 = d8;
                        hashSet2 = hashSet7;
                        readKeeping2 = readKeeping2;
                        standardizedPath = str40;
                        libraryIndexer = libraryIndexer;
                        folderRoot2 = folderRoot2;
                        file2 = file2;
                    }
                    HashSet hashSet8 = hashSet2;
                    String absolutePath4 = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                    hashSet8.add(PathTextKt.standardizedPath(absolutePath4));
                    arrayList8 = arrayList2;
                    hashSet4 = hashSet8;
                    i4 = i10;
                    indexSettings2 = indexSettings3;
                    atomicReference2 = atomicReference3;
                    it6 = it2;
                    mediaLibrary2 = mediaLibrary;
                    size = i3;
                    arrayList10 = arrayList;
                    arrayList9 = arrayList3;
                    str13 = str8;
                    arrayList11 = arrayList4;
                }
            }
            arrayList8 = arrayList2;
            hashSet4 = hashSet2;
            i4 = i10;
            indexSettings2 = indexSettings3;
            atomicReference2 = atomicReference3;
            it6 = it2;
            mediaLibrary2 = mediaLibrary;
            size = i3;
            arrayList10 = arrayList;
            arrayList9 = arrayList3;
            str13 = str8;
            arrayList11 = arrayList4;
        }
    }
}
