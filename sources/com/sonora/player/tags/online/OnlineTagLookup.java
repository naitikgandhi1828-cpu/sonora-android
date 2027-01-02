package com.sonora.player.tags.online;

import coil.network.HttpException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class OnlineTagLookup {
    public static final OnlineTagLookup INSTANCE = new OnlineTagLookup();
    public static final Set junk = SetsKt.setOf((Object[]) new String[]{"karaoke", "tribute", "instrumental", "cover", "originally", "performed"});

    public final class CoverResults {
        public final ArrayList covers;
        public final LinkedHashMap failures;

        public CoverResults(ArrayList arrayList, LinkedHashMap failures) {
            Intrinsics.checkNotNullParameter(failures, "failures");
            this.covers = arrayList;
            this.failures = failures;
        }
    }

    public final class SongResults {
        public final ArrayList all;
        public final LinkedHashMap failures;

        public SongResults(ArrayList arrayList, LinkedHashMap failures) {
            Intrinsics.checkNotNullParameter(failures, "failures");
            this.all = arrayList;
            this.failures = failures;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00e9  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0114  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x016a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List results(LookupSource lookupSource) {
            LookupSource lookupSource2;
            ArrayList arrayList = this.all;
            if (lookupSource != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((TagLookupCandidate) next).source == lookupSource) {
                        arrayList2.add(next);
                    }
                }
                return arrayList2;
            }
            OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                TagLookupCandidate tagLookupCandidate = (TagLookupCandidate) it2.next();
                List list = LookupText.trailingBrackets;
                String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{LookupText.normalise(LookupText.strippingEditionSuffixes(tagLookupCandidate.title)), LookupText.normalise(tagLookupCandidate.artist), LookupText.normalise(LookupText.strippingEditionSuffixes(tagLookupCandidate.album))}), "|", null, null, null, 62);
                TagLookupCandidate tagLookupCandidate2 = (TagLookupCandidate) linkedHashMap.get(joinToString$default);
                if (tagLookupCandidate2 == null) {
                    linkedHashMap.put(joinToString$default, tagLookupCandidate);
                } else {
                    LookupSource lookupSource3 = tagLookupCandidate2.source;
                    LookupSource lookupSource4 = tagLookupCandidate.source;
                    if (lookupSource4 != lookupSource3) {
                        List list2 = tagLookupCandidate2.alsoFoundIn;
                        if (!list2.contains(lookupSource4)) {
                            lookupSource2 = lookupSource4;
                            tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, null, null, null, null, null, CollectionsKt.plus(lookupSource4, list2), null, null, null, null, 0.0d, 2093055);
                            if (tagLookupCandidate2.genre.length() == 0) {
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, tagLookupCandidate.genre, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 2097135);
                            }
                            if (tagLookupCandidate2.year == null) {
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, tagLookupCandidate.year, null, null, null, null, null, null, null, null, null, null, 0.0d, 2097119);
                            }
                            if (tagLookupCandidate2.trackNumber == null) {
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, tagLookupCandidate.trackNumber, null, null, null, null, null, null, null, null, null, 0.0d, 2097087);
                            }
                            if (tagLookupCandidate2.trackCount == null) {
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, null, tagLookupCandidate.trackCount, null, null, null, null, null, null, null, null, 0.0d, 2097023);
                            }
                            if (tagLookupCandidate2.discNumber == null) {
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, null, null, tagLookupCandidate.discNumber, null, null, null, null, null, null, null, 0.0d, 2096895);
                            }
                            if (tagLookupCandidate2.artworkURL600 == null) {
                                String str = tagLookupCandidate2.artworkURL100;
                                if (str == null) {
                                    str = tagLookupCandidate.artworkURL100;
                                }
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, null, null, null, str, tagLookupCandidate.artworkURL600, null, tagLookupCandidate.artworkFallbackURL, null, null, null, 0.0d, 2079231);
                            }
                            if (tagLookupCandidate2.deezerTrackID == null && lookupSource2 == LookupSource.deezer) {
                                tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, null, null, null, null, null, null, null, tagLookupCandidate.deezerTrackID, tagLookupCandidate.deezerAlbumID, null, 0.0d, 1998847);
                            }
                            linkedHashMap.put(joinToString$default, tagLookupCandidate2);
                        }
                    }
                    lookupSource2 = lookupSource4;
                    if (tagLookupCandidate2.genre.length() == 0) {
                    }
                    if (tagLookupCandidate2.year == null) {
                    }
                    if (tagLookupCandidate2.trackNumber == null) {
                    }
                    if (tagLookupCandidate2.trackCount == null) {
                    }
                    if (tagLookupCandidate2.discNumber == null) {
                    }
                    if (tagLookupCandidate2.artworkURL600 == null) {
                    }
                    if (tagLookupCandidate2.deezerTrackID == null) {
                        tagLookupCandidate2 = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, null, null, null, null, null, null, null, null, tagLookupCandidate.deezerTrackID, tagLookupCandidate.deezerAlbumID, null, 0.0d, 1998847);
                    }
                    linkedHashMap.put(joinToString$default, tagLookupCandidate2);
                }
            }
            Collection values = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            return CollectionsKt.toList(values);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: access$attempt-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m682access$attemptgIAlus(Function1 function1, ContinuationImpl continuationImpl) {
        OnlineTagLookup$attempt$1 onlineTagLookup$attempt$1;
        int i;
        try {
            if (continuationImpl instanceof OnlineTagLookup$attempt$1) {
                onlineTagLookup$attempt$1 = (OnlineTagLookup$attempt$1) continuationImpl;
                int i2 = onlineTagLookup$attempt$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    onlineTagLookup$attempt$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = onlineTagLookup$attempt$1.result;
                    Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = onlineTagLookup$attempt$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        onlineTagLookup$attempt$1.label = 1;
                        obj = function1.invoke(onlineTagLookup$attempt$1);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } catch (Throwable th) {
            return ResultKt.createFailure(th);
        }
        onlineTagLookup$attempt$1 = new OnlineTagLookup$attempt$1(continuationImpl);
        Object obj3 = onlineTagLookup$attempt$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = onlineTagLookup$attempt$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r4v8, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable downloadCover(TagLookupCandidate tagLookupCandidate, ContinuationImpl continuationImpl) {
        OnlineTagLookup$downloadCover$1 onlineTagLookup$downloadCover$1;
        int i;
        try {
            if (continuationImpl instanceof OnlineTagLookup$downloadCover$1) {
                onlineTagLookup$downloadCover$1 = (OnlineTagLookup$downloadCover$1) continuationImpl;
                int i2 = onlineTagLookup$downloadCover$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    onlineTagLookup$downloadCover$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = onlineTagLookup$downloadCover$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = onlineTagLookup$downloadCover$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        String str = tagLookupCandidate.artworkURL600;
                        String str2 = tagLookupCandidate.artworkURL100;
                        if (str == null) {
                            if (str2 == null) {
                                return null;
                            }
                            str = str2;
                        }
                        String str3 = tagLookupCandidate.artworkFallbackURL;
                        if (str3 != null) {
                            str2 = str3;
                        } else if (str.equals(str2)) {
                            str2 = null;
                        }
                        DeezerLookup deezerLookup = DeezerLookup.INSTANCE$1;
                        onlineTagLookup$downloadCover$1.label = 1;
                        obj = deezerLookup.downloadArtwork(str, str2, onlineTagLookup$downloadCover$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (byte[]) obj;
                }
            }
            if (i != 0) {
            }
            return (byte[]) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
        onlineTagLookup$downloadCover$1 = new OnlineTagLookup$downloadCover$1(this, continuationImpl);
        Object obj2 = onlineTagLookup$downloadCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = onlineTagLookup$downloadCover$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object searchCovers(String str, String str2, String str3, ArrayList arrayList, ContinuationImpl continuationImpl) {
        OnlineTagLookup$searchCovers$1 onlineTagLookup$searchCovers$1;
        int i;
        String str4;
        String str5;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Throwable th;
        ArrayList arrayList2;
        int i2;
        int i3;
        int ordinal;
        int i4 = 2;
        if (continuationImpl instanceof OnlineTagLookup$searchCovers$1) {
            onlineTagLookup$searchCovers$1 = (OnlineTagLookup$searchCovers$1) continuationImpl;
            int i5 = onlineTagLookup$searchCovers$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                onlineTagLookup$searchCovers$1.label = i5 - Integer.MIN_VALUE;
                Object obj = onlineTagLookup$searchCovers$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = onlineTagLookup$searchCovers$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String clean = LookupText.clean(str2);
                    String clean2 = LookupText.clean(str);
                    if (LookupText.isPlaceholder(clean) && LookupText.clean(str3).length() == 0) {
                        int i6 = TagLookupError.$r8$clinit;
                        throw LookupImages.getEmptyQuery();
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    OnlineTagLookup$searchCovers$outcomes$1 onlineTagLookup$searchCovers$outcomes$1 = new OnlineTagLookup$searchCovers$outcomes$1(arrayList, clean, clean2, str3, null);
                    onlineTagLookup$searchCovers$1.L$0 = clean;
                    onlineTagLookup$searchCovers$1.L$1 = clean2;
                    onlineTagLookup$searchCovers$1.L$2 = linkedHashMap3;
                    onlineTagLookup$searchCovers$1.L$3 = linkedHashMap4;
                    onlineTagLookup$searchCovers$1.label = 1;
                    Object coroutineScope = JobKt.coroutineScope(onlineTagLookup$searchCovers$outcomes$1, onlineTagLookup$searchCovers$1);
                    if (coroutineScope == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str4 = clean;
                    obj = coroutineScope;
                    str5 = clean2;
                    linkedHashMap = linkedHashMap3;
                    linkedHashMap2 = linkedHashMap4;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    linkedHashMap2 = onlineTagLookup$searchCovers$1.L$3;
                    linkedHashMap = onlineTagLookup$searchCovers$1.L$2;
                    str5 = onlineTagLookup$searchCovers$1.L$1;
                    str4 = onlineTagLookup$searchCovers$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                th = null;
                for (Pair pair : (List) obj) {
                    LookupSource lookupSource = (LookupSource) pair.first;
                    Object obj2 = ((Result) pair.second).value;
                    Throwable m708exceptionOrNullimpl = Result.m708exceptionOrNullimpl(obj2);
                    if (m708exceptionOrNullimpl == null) {
                        ResultKt.throwOnFailure(obj2);
                        linkedHashMap.put(lookupSource, obj2);
                    } else {
                        if (m708exceptionOrNullimpl instanceof TagLookupError) {
                            int i7 = TagLookupError.$r8$clinit;
                            if (m708exceptionOrNullimpl.equals(LookupImages.getNoResults())) {
                                linkedHashMap.put(lookupSource, EmptyList.INSTANCE);
                            }
                        }
                        if (!(m708exceptionOrNullimpl instanceof CancellationException)) {
                            String message = m708exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = m708exceptionOrNullimpl.toString();
                            }
                            linkedHashMap2.put(lookupSource, message);
                            if (th == null) {
                                th = m708exceptionOrNullimpl;
                            }
                        }
                    }
                }
                CoroutineContext coroutineContext = onlineTagLookup$searchCovers$1._context;
                Intrinsics.checkNotNull(coroutineContext);
                JobKt.ensureActive(coroutineContext);
                if (th == null && linkedHashMap.isEmpty()) {
                    throw th;
                }
                String normalise = LookupText.normalise(LookupText.strippingEditionSuffixes(str4));
                String normalise2 = !LookupText.isPlaceholder(str5) ? "" : LookupText.normalise(str5);
                arrayList2 = new ArrayList();
                for (Object obj3 : linkedHashMap.values()) {
                    Intrinsics.checkNotNullExpressionValue(obj3, "next(...)");
                    boolean z = false;
                    int i8 = 0;
                    for (CoverCandidate coverCandidate : (List) obj3) {
                        int i9 = i8 + 1;
                        List list = LookupText.trailingBrackets;
                        String normalise3 = LookupText.normalise(LookupText.strippingEditionSuffixes(coverCandidate.album));
                        double d = 0.0d;
                        if (normalise.length() > 0) {
                            if (normalise3.equals(normalise)) {
                                d = 0.0d + 4;
                            } else if (normalise3.length() > 0 && (StringsKt__StringsJVMKt.startsWith(normalise3, normalise, z) || StringsKt__StringsJVMKt.startsWith(normalise, normalise3, z))) {
                                d = 0.0d + i4;
                            }
                        }
                        String str6 = coverCandidate.artist;
                        String normalise4 = LookupText.normalise(str6);
                        if (normalise2.length() > 0) {
                            if (normalise4.equals(normalise2)) {
                                d += 3;
                                i3 = i8;
                                double d2 = i3;
                                double d3 = 0.2d;
                                double d4 = d - (d2 * 0.2d);
                                LookupSource lookupSource2 = coverCandidate.source;
                                ordinal = lookupSource2.ordinal();
                                if (ordinal == 0) {
                                    d3 = 0.3d;
                                } else if (ordinal == 1) {
                                    continue;
                                } else {
                                    if (ordinal != 2) {
                                        throw new HttpException();
                                    }
                                    d3 = 0.1d;
                                }
                                double d5 = d3 + d4;
                                String album = coverCandidate.album;
                                Intrinsics.checkNotNullParameter(album, "album");
                                String fullURL = coverCandidate.fullURL;
                                Intrinsics.checkNotNullParameter(fullURL, "fullURL");
                                String sizeNote = coverCandidate.sizeNote;
                                Intrinsics.checkNotNullParameter(sizeNote, "sizeNote");
                                String id = coverCandidate.id;
                                Intrinsics.checkNotNullParameter(id, "id");
                                arrayList2.add(new CoverCandidate(lookupSource2, album, str6, coverCandidate.year, coverCandidate.thumbnailURL, fullURL, coverCandidate.fallbackURL, sizeNote, d5, id));
                                normalise = normalise;
                                i8 = i9;
                                i4 = 2;
                                z = false;
                            } else if (normalise4.length() > 0 && (StringsKt.contains(normalise4, normalise2, z) || StringsKt.contains(normalise2, normalise4, z))) {
                                i2 = i8;
                                d++;
                                i3 = i2;
                                double d22 = i3;
                                double d32 = 0.2d;
                                double d42 = d - (d22 * 0.2d);
                                LookupSource lookupSource22 = coverCandidate.source;
                                ordinal = lookupSource22.ordinal();
                                if (ordinal == 0) {
                                }
                                double d52 = d32 + d42;
                                String album2 = coverCandidate.album;
                                Intrinsics.checkNotNullParameter(album2, "album");
                                String fullURL2 = coverCandidate.fullURL;
                                Intrinsics.checkNotNullParameter(fullURL2, "fullURL");
                                String sizeNote2 = coverCandidate.sizeNote;
                                Intrinsics.checkNotNullParameter(sizeNote2, "sizeNote");
                                String id2 = coverCandidate.id;
                                Intrinsics.checkNotNullParameter(id2, "id");
                                arrayList2.add(new CoverCandidate(lookupSource22, album2, str6, coverCandidate.year, coverCandidate.thumbnailURL, fullURL2, coverCandidate.fallbackURL, sizeNote2, d52, id2));
                                normalise = normalise;
                                i8 = i9;
                                i4 = 2;
                                z = false;
                            }
                        }
                        i2 = i8;
                        i3 = i2;
                        double d222 = i3;
                        double d322 = 0.2d;
                        double d422 = d - (d222 * 0.2d);
                        LookupSource lookupSource222 = coverCandidate.source;
                        ordinal = lookupSource222.ordinal();
                        if (ordinal == 0) {
                        }
                        double d522 = d322 + d422;
                        String album22 = coverCandidate.album;
                        Intrinsics.checkNotNullParameter(album22, "album");
                        String fullURL22 = coverCandidate.fullURL;
                        Intrinsics.checkNotNullParameter(fullURL22, "fullURL");
                        String sizeNote22 = coverCandidate.sizeNote;
                        Intrinsics.checkNotNullParameter(sizeNote22, "sizeNote");
                        String id22 = coverCandidate.id;
                        Intrinsics.checkNotNullParameter(id22, "id");
                        arrayList2.add(new CoverCandidate(lookupSource222, album22, str6, coverCandidate.year, coverCandidate.thumbnailURL, fullURL22, coverCandidate.fallbackURL, sizeNote22, d522, id22));
                        normalise = normalise;
                        i8 = i9;
                        i4 = 2;
                        z = false;
                    }
                }
                if (arrayList2.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new OnlineTagLookup$searchSongs$$inlined$sortByDescending$1(2));
                }
                return new CoverResults(arrayList2, linkedHashMap2);
            }
        }
        onlineTagLookup$searchCovers$1 = new OnlineTagLookup$searchCovers$1(this, continuationImpl);
        Object obj4 = onlineTagLookup$searchCovers$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = onlineTagLookup$searchCovers$1.label;
        if (i != 0) {
        }
        th = null;
        while (r0.hasNext()) {
        }
        CoroutineContext coroutineContext2 = onlineTagLookup$searchCovers$1._context;
        Intrinsics.checkNotNull(coroutineContext2);
        JobKt.ensureActive(coroutineContext2);
        if (th == null) {
        }
        String normalise5 = LookupText.normalise(LookupText.strippingEditionSuffixes(str4));
        if (!LookupText.isPlaceholder(str5)) {
        }
        arrayList2 = new ArrayList();
        while (r5.hasNext()) {
        }
        if (arrayList2.size() > 1) {
        }
        return new CoverResults(arrayList2, linkedHashMap2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0105, code lost:
    
        if (r2 == null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a2 A[EDGE_INSN: B:111:0x02a2->B:90:0x02a2 BREAK  A[LOOP:3: B:104:0x028d->B:110:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object searchSongs(String str, LookupHint lookupHint, ArrayList arrayList, ContinuationImpl continuationImpl) {
        OnlineTagLookup$searchSongs$1 onlineTagLookup$searchSongs$1;
        int i;
        Throwable th;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String str2;
        String str3;
        Iterator it;
        ArrayList arrayList2;
        OnlineTagLookup onlineTagLookup;
        Iterator it2;
        Iterator it3;
        int i2;
        LinkedHashMap linkedHashMap3;
        ArrayList arrayList3;
        Set set;
        Iterator it4;
        int ordinal;
        double d;
        double d2;
        OnlineTagLookup onlineTagLookup2 = this;
        LookupHint lookupHint2 = lookupHint;
        if (continuationImpl instanceof OnlineTagLookup$searchSongs$1) {
            onlineTagLookup$searchSongs$1 = (OnlineTagLookup$searchSongs$1) continuationImpl;
            int i3 = onlineTagLookup$searchSongs$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                onlineTagLookup$searchSongs$1.label = i3 - Integer.MIN_VALUE;
                Object obj = onlineTagLookup$searchSongs$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = onlineTagLookup$searchSongs$1.label;
                th = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String clean = LookupText.clean(str);
                    if (clean.length() == 0) {
                        int i4 = TagLookupError.$r8$clinit;
                        throw LookupImages.getEmptyQuery();
                    }
                    if (arrayList.isEmpty()) {
                        int i5 = TagLookupError.$r8$clinit;
                        throw LookupImages.getNoResults();
                    }
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap2 = new LinkedHashMap();
                    OnlineTagLookup$searchSongs$outcomes$1 onlineTagLookup$searchSongs$outcomes$1 = new OnlineTagLookup$searchSongs$outcomes$1(lookupHint2, clean, arrayList, null);
                    onlineTagLookup$searchSongs$1.L$0 = onlineTagLookup2;
                    onlineTagLookup$searchSongs$1.L$1 = lookupHint2;
                    onlineTagLookup$searchSongs$1.L$2 = clean;
                    onlineTagLookup$searchSongs$1.L$3 = linkedHashMap;
                    onlineTagLookup$searchSongs$1.L$4 = linkedHashMap2;
                    onlineTagLookup$searchSongs$1.label = 1;
                    Object coroutineScope = JobKt.coroutineScope(onlineTagLookup$searchSongs$outcomes$1, onlineTagLookup$searchSongs$1);
                    if (coroutineScope == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str2 = clean;
                    obj = coroutineScope;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LinkedHashMap linkedHashMap4 = onlineTagLookup$searchSongs$1.L$4;
                    LinkedHashMap linkedHashMap5 = onlineTagLookup$searchSongs$1.L$3;
                    str2 = onlineTagLookup$searchSongs$1.L$2;
                    LookupHint lookupHint3 = onlineTagLookup$searchSongs$1.L$1;
                    OnlineTagLookup onlineTagLookup3 = onlineTagLookup$searchSongs$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    linkedHashMap2 = linkedHashMap4;
                    onlineTagLookup2 = onlineTagLookup3;
                    linkedHashMap = linkedHashMap5;
                    lookupHint2 = lookupHint3;
                }
                for (Pair pair : (List) obj) {
                    LookupSource lookupSource = (LookupSource) pair.first;
                    Object obj2 = ((Result) pair.second).value;
                    Throwable m708exceptionOrNullimpl = Result.m708exceptionOrNullimpl(obj2);
                    if (m708exceptionOrNullimpl == null) {
                        ResultKt.throwOnFailure(obj2);
                        linkedHashMap.put(lookupSource, obj2);
                    } else {
                        if (m708exceptionOrNullimpl instanceof TagLookupError) {
                            int i6 = TagLookupError.$r8$clinit;
                            if (m708exceptionOrNullimpl.equals(LookupImages.getNoResults())) {
                                linkedHashMap.put(lookupSource, EmptyList.INSTANCE);
                            }
                        }
                        if (!(m708exceptionOrNullimpl instanceof CancellationException)) {
                            String message = m708exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = m708exceptionOrNullimpl.toString();
                            }
                            linkedHashMap2.put(lookupSource, message);
                            if (th == null) {
                                th = m708exceptionOrNullimpl;
                            }
                        }
                    }
                }
                CoroutineContext coroutineContext = onlineTagLookup$searchSongs$1._context;
                Intrinsics.checkNotNull(coroutineContext);
                JobKt.ensureActive(coroutineContext);
                if (th == null && linkedHashMap.isEmpty()) {
                    throw th;
                }
                List list = LookupText.trailingBrackets;
                if (lookupHint2 != null) {
                    str3 = lookupHint2.artist + " " + lookupHint2.title;
                }
                str3 = str2;
                Set set2 = LookupText.tokens(str3);
                Set set3 = LookupText.tokens(str2);
                Set mutableSet = CollectionsKt.toMutableSet(set2);
                CollectionsKt__MutableCollectionsKt.addAll(mutableSet, set3);
                ArrayList arrayList4 = new ArrayList();
                it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Iterator it5 = ((List) next).iterator();
                    int i7 = 0;
                    while (it5.hasNext()) {
                        int i8 = i7 + 1;
                        TagLookupCandidate c = (TagLookupCandidate) it5.next();
                        onlineTagLookup2.getClass();
                        Intrinsics.checkNotNullParameter(c, "c");
                        if (mutableSet.isEmpty()) {
                            onlineTagLookup = onlineTagLookup2;
                            arrayList3 = arrayList4;
                            it2 = it;
                            it3 = it5;
                            linkedHashMap3 = linkedHashMap2;
                            i2 = i8;
                            d2 = -i7;
                        } else {
                            List list2 = LookupText.trailingBrackets;
                            String str4 = c.title;
                            Set set4 = LookupText.tokens(LookupText.strippingEditionSuffixes(str4));
                            String str5 = c.artist;
                            Set set5 = LookupText.tokens(str5);
                            Set set6 = LookupText.tokens(c.albumArtist);
                            Set mutableSet2 = CollectionsKt.toMutableSet(set5);
                            CollectionsKt__MutableCollectionsKt.addAll(mutableSet2, set6);
                            String str6 = c.album;
                            Set set7 = LookupText.tokens(str6);
                            Set set8 = set4;
                            Set mutableSet3 = CollectionsKt.toMutableSet(set8);
                            CollectionsKt__MutableCollectionsKt.addAll(mutableSet3, mutableSet2);
                            onlineTagLookup = onlineTagLookup2;
                            CollectionsKt.toMutableSet(mutableSet).retainAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(mutableSet3));
                            it2 = it;
                            it3 = it5;
                            LinkedHashMap linkedHashMap6 = linkedHashMap2;
                            i2 = i8;
                            double size = (r0.size() / mutableSet.size()) * 10;
                            Set set9 = set4;
                            if (!set9.isEmpty()) {
                                Set mutableSet4 = CollectionsKt.toMutableSet(mutableSet);
                                CollectionsKt__MutableCollectionsKt.addAll(mutableSet4, set7);
                                if (mutableSet4.containsAll(set9)) {
                                    linkedHashMap3 = linkedHashMap6;
                                    arrayList3 = arrayList4;
                                    size += 3;
                                    CollectionsKt.toMutableSet(set8).removeAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(mutableSet));
                                    double size2 = size - (r4.size() * 0.6d);
                                    if (lookupHint2 != null) {
                                        String normalise = LookupText.normalise(LookupText.strippingEditionSuffixes(lookupHint2.title));
                                        String normalise2 = LookupText.normalise(LookupText.strippingEditionSuffixes(str4));
                                        if (normalise.length() > 0 && normalise.equals(normalise2)) {
                                            size2 += 3;
                                        }
                                        String normalise3 = LookupText.normalise(lookupHint2.artist);
                                        if (normalise3.length() > 0 && LookupText.normalise(str5).equals(normalise3)) {
                                            size2 += 2;
                                        }
                                        String normalise4 = LookupText.normalise(LookupText.strippingEditionSuffixes(lookupHint2.album));
                                        if (normalise4.length() > 0 && LookupText.normalise(LookupText.strippingEditionSuffixes(str6)).equals(normalise4)) {
                                            size2 += 1.5d;
                                        }
                                    }
                                    Set mutableSet5 = CollectionsKt.toMutableSet(set8);
                                    CollectionsKt__MutableCollectionsKt.addAll(mutableSet5, set7);
                                    Set mutableSet6 = CollectionsKt.toMutableSet(mutableSet5);
                                    CollectionsKt__MutableCollectionsKt.addAll(mutableSet6, mutableSet2);
                                    Set mutableSet7 = CollectionsKt.toMutableSet(mutableSet6);
                                    mutableSet7.removeAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(mutableSet));
                                    set = junk;
                                    if ((set instanceof Collection) || !set.isEmpty()) {
                                        it4 = set.iterator();
                                        while (true) {
                                            if (!it4.hasNext()) {
                                                break;
                                            }
                                            if (mutableSet7.contains((String) it4.next())) {
                                                size2 -= 4;
                                                break;
                                            }
                                        }
                                    }
                                    double d3 = size2 - (i7 * 0.15d);
                                    ordinal = c.source.ordinal();
                                    if (ordinal != 0) {
                                        d = 0.3d;
                                    } else if (ordinal == 1) {
                                        d = 0.2d;
                                    } else {
                                        if (ordinal != 2) {
                                            throw new HttpException();
                                        }
                                        d = 0.1d;
                                    }
                                    d2 = d + d3;
                                }
                            }
                            linkedHashMap3 = linkedHashMap6;
                            arrayList3 = arrayList4;
                            CollectionsKt.toMutableSet(set8).removeAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(mutableSet));
                            double size22 = size - (r4.size() * 0.6d);
                            if (lookupHint2 != null) {
                            }
                            Set mutableSet52 = CollectionsKt.toMutableSet(set8);
                            CollectionsKt__MutableCollectionsKt.addAll(mutableSet52, set7);
                            Set mutableSet62 = CollectionsKt.toMutableSet(mutableSet52);
                            CollectionsKt__MutableCollectionsKt.addAll(mutableSet62, mutableSet2);
                            Set mutableSet72 = CollectionsKt.toMutableSet(mutableSet62);
                            mutableSet72.removeAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(mutableSet));
                            set = junk;
                            if (set instanceof Collection) {
                            }
                            it4 = set.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                }
                            }
                            double d32 = size22 - (i7 * 0.15d);
                            ordinal = c.source.ordinal();
                            if (ordinal != 0) {
                            }
                            d2 = d + d32;
                        }
                        ArrayList arrayList5 = arrayList3;
                        arrayList5.add(TagLookupCandidate.copy$default(c, null, null, null, null, null, null, null, null, null, null, null, null, null, d2, 1572863));
                        it = it2;
                        it5 = it3;
                        i7 = i2;
                        linkedHashMap2 = linkedHashMap3;
                        arrayList4 = arrayList5;
                        onlineTagLookup2 = onlineTagLookup;
                    }
                }
                arrayList2 = arrayList4;
                LinkedHashMap linkedHashMap7 = linkedHashMap2;
                if (arrayList2.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new OnlineTagLookup$searchSongs$$inlined$sortByDescending$1(0));
                }
                return new SongResults(arrayList2, linkedHashMap7);
            }
        }
        onlineTagLookup$searchSongs$1 = new OnlineTagLookup$searchSongs$1(onlineTagLookup2, continuationImpl);
        Object obj3 = onlineTagLookup$searchSongs$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = onlineTagLookup$searchSongs$1.label;
        th = null;
        if (i != 0) {
        }
        while (r2.hasNext()) {
        }
        CoroutineContext coroutineContext2 = onlineTagLookup$searchSongs$1._context;
        Intrinsics.checkNotNull(coroutineContext2);
        JobKt.ensureActive(coroutineContext2);
        if (th == null) {
        }
        List list3 = LookupText.trailingBrackets;
        if (lookupHint2 != null) {
        }
        str3 = str2;
        Set set22 = LookupText.tokens(str3);
        Set set32 = LookupText.tokens(str2);
        Set mutableSet8 = CollectionsKt.toMutableSet(set22);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet8, set32);
        ArrayList arrayList42 = new ArrayList();
        it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
        }
        arrayList2 = arrayList42;
        LinkedHashMap linkedHashMap72 = linkedHashMap2;
        if (arrayList2.size() > 1) {
        }
        return new SongResults(arrayList2, linkedHashMap72);
    }
}
