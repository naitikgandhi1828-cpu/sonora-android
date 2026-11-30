package com.sonora.player.tags.online;

import coil.size.Dimension;
import coil.util.Collections;
import com.sonora.player.tags.TagParsingKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class LRCLibLookup {
    public static final LRCLibLookup INSTANCE = new LRCLibLookup();
    public static final Regex wordTimestamp = new Regex("<\\p{Nd}+:\\p{Nd}+(?:[.:]\\p{Nd}+)?>");
    public static final Regex lineTimestamp = new Regex("^[\\t\\n\\f\\r\\p{Z}]*\\[\\p{Nd}");
    public static final Regex lineBreak = new Regex("\r\n|[\n\r\u000b\f\u0085\u2028\u2029]");

    public final class Entry {
        public static final Companion Companion = new Companion();
        public final String albumName;
        public final String artistName;
        public final Double duration;
        public final Long id;
        public final Boolean instrumental;
        public final String plainLyrics;
        public final String syncedLyrics;
        public final String trackName;

        public final class Companion {
            public final KSerializer serializer() {
                return LRCLibLookup$Entry$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Entry(int i, Long l, String str, String str2, String str3, Double d, Boolean bool, String str4, String str5) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = l;
            }
            if ((i & 2) == 0) {
                this.trackName = null;
            } else {
                this.trackName = str;
            }
            if ((i & 4) == 0) {
                this.artistName = null;
            } else {
                this.artistName = str2;
            }
            if ((i & 8) == 0) {
                this.albumName = null;
            } else {
                this.albumName = str3;
            }
            if ((i & 16) == 0) {
                this.duration = null;
            } else {
                this.duration = d;
            }
            if ((i & 32) == 0) {
                this.instrumental = null;
            } else {
                this.instrumental = bool;
            }
            if ((i & 64) == 0) {
                this.plainLyrics = null;
            } else {
                this.plainLyrics = str4;
            }
            if ((i & 128) == 0) {
                this.syncedLyrics = null;
            } else {
                this.syncedLyrics = str5;
            }
        }
    }

    public static OnlineLyrics lyrics(Entry entry) {
        List<String> list;
        String str;
        int indexOf$default;
        List list2 = LookupText.trailingBrackets;
        String clean = LookupText.clean(entry.plainLyrics);
        if (clean.length() == 0) {
            String str2 = entry.syncedLyrics;
            String str3 = str2 == null ? "" : str2;
            ArrayList arrayList = new ArrayList();
            Regex regex = lineBreak;
            regex.getClass();
            StringsKt.requireNonNegativeLimit(0);
            Matcher matcher = regex.nativePattern.matcher(str3);
            if (matcher.find()) {
                ArrayList arrayList2 = new ArrayList(10);
                int i = 0;
                do {
                    arrayList2.add(str3.subSequence(i, matcher.start()).toString());
                    i = matcher.end();
                } while (matcher.find());
                arrayList2.add(str3.subSequence(i, str3.length()).toString());
                list = arrayList2;
            } else {
                list = Dimension.listOf(str3.toString());
            }
            for (String str4 : list) {
                String trimSpaces = TagParsingKt.trimSpaces(str4);
                boolean z = false;
                while (StringsKt__StringsJVMKt.startsWith(trimSpaces, "[", false) && (indexOf$default = StringsKt.indexOf$default((CharSequence) trimSpaces, ']', 0, false, 6)) >= 0) {
                    String substring = trimSpaces.substring(indexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    trimSpaces = TagParsingKt.trimSpaces(substring);
                    z = true;
                }
                String replaceAll = wordTimestamp.nativePattern.matcher(trimSpaces).replaceAll("");
                Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
                String trimSpaces2 = TagParsingKt.trimSpaces(replaceAll);
                if (z && trimSpaces2.length() == 0) {
                    Regex regex2 = lineTimestamp;
                    regex2.getClass();
                    if (regex2.nativePattern.matcher(str4).find()) {
                        arrayList.add("");
                    }
                } else {
                    arrayList.add(trimSpaces2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str5 = (String) next;
                if (str5.length() != 0 || ((str = (String) CollectionsKt.lastOrNull(arrayList3)) != null && str.length() != 0)) {
                    arrayList3.add(str5);
                }
            }
            while (true) {
                String str6 = (String) CollectionsKt.lastOrNull(arrayList3);
                if (str6 == null || str6.length() != 0) {
                    break;
                }
                arrayList3.remove(arrayList3.size() - 1);
            }
            clean = CollectionsKt.joinToString$default(arrayList3, "\n", null, null, null, 62);
        }
        String str7 = clean;
        boolean areEqual = Intrinsics.areEqual(entry.instrumental, Boolean.TRUE);
        if (str7.length() == 0 && !areEqual) {
            return null;
        }
        String str8 = entry.trackName;
        String str9 = str8 == null ? "" : str8;
        String str10 = entry.artistName;
        String str11 = str10 == null ? "" : str10;
        String str12 = entry.albumName;
        return new OnlineLyrics(str9, str11, str12 == null ? "" : str12, entry.duration, areEqual && str7.length() == 0, str7);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object find(String str, String str2, String str3, Double d, ContinuationImpl continuationImpl) {
        LRCLibLookup$find$1 lRCLibLookup$find$1;
        int i;
        String clean;
        Object obj;
        Object obj2;
        String str4;
        Object obj3;
        String str5;
        String str6;
        Pair pair;
        LRCLibLookup lRCLibLookup;
        String str7;
        Double d2;
        String str8;
        String url;
        LRCLibLookup lRCLibLookup2;
        String artist;
        Ref$ObjectRef ref$ObjectRef;
        String title;
        Double d3;
        Ref$ObjectRef ref$ObjectRef2;
        OnlineLyrics lyrics;
        int i2;
        String url2;
        Ref$ObjectRef ref$ObjectRef3;
        LRCLibLookup lRCLibLookup3;
        OnlineLyrics lyrics2;
        int i3;
        Double d4;
        LRCLibLookup lRCLibLookup4 = this;
        Double d5 = d;
        if (continuationImpl instanceof LRCLibLookup$find$1) {
            lRCLibLookup$find$1 = (LRCLibLookup$find$1) continuationImpl;
            int i4 = lRCLibLookup$find$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lRCLibLookup$find$1.label = i4 - Integer.MIN_VALUE;
                Object obj4 = lRCLibLookup$find$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = lRCLibLookup$find$1.label;
                Entry entry = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj4);
                    clean = LookupText.isPlaceholder(str) ? "" : LookupText.clean(str);
                    String clean2 = LookupText.clean(str2);
                    if (clean2.length() == 0) {
                        int i5 = TagLookupError.$r8$clinit;
                        throw LookupImages.getEmptyQuery();
                    }
                    if (clean.length() > 0) {
                        ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Pair("artist_name", clean), new Pair("track_name", clean2));
                        if (!LookupText.isPlaceholder(str3)) {
                            mutableListOf.add(new Pair("album_name", LookupText.clean(str3)));
                        }
                        if (d5 != null) {
                            double doubleValue = d.doubleValue();
                            if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue) && d.doubleValue() > 0.0d) {
                                mutableListOf.add(new Pair("duration", String.valueOf(MathKt.roundToLong(d.doubleValue()))));
                            }
                        }
                        LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                        String url3 = LookupHTTP.url("https://lrclib.net/api/get", mutableListOf);
                        if (url3 != null) {
                            lRCLibLookup$find$1.L$0 = lRCLibLookup4;
                            lRCLibLookup$find$1.L$1 = d5;
                            lRCLibLookup$find$1.L$2 = clean;
                            lRCLibLookup$find$1.L$3 = clean2;
                            lRCLibLookup$find$1.label = 1;
                            obj = "artist_name";
                            obj2 = "track_name";
                            Serializable serializable = LookupHTTP.get$default(lookupHTTP, url3, 9.0d, lRCLibLookup$find$1, 4);
                            if (serializable == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            obj3 = serializable;
                            str5 = clean;
                            str6 = clean2;
                        }
                    }
                    obj = "artist_name";
                    obj2 = "track_name";
                    str4 = clean2;
                    ArrayList mutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new Pair(obj2, str4));
                    if (clean.length() > 0) {
                    }
                    LookupHTTP lookupHTTP2 = LookupHTTP.INSTANCE;
                    url = LookupHTTP.url("https://lrclib.net/api/search", mutableListOf2);
                    if (url == null) {
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            str7 = lRCLibLookup$find$1.L$3;
                            str8 = lRCLibLookup$find$1.L$2;
                            d2 = lRCLibLookup$find$1.L$1;
                            lRCLibLookup = lRCLibLookup$find$1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            obj = "artist_name";
                            obj2 = "track_name";
                            Entry entry2 = (Entry) obj4;
                            lyrics = entry2 == null ? lyrics(entry2) : null;
                            if (lyrics == null) {
                                return lyrics;
                            }
                            str4 = str7;
                            clean = str8;
                            d5 = d2;
                            lRCLibLookup4 = lRCLibLookup;
                            ArrayList mutableListOf22 = CollectionsKt__CollectionsKt.mutableListOf(new Pair(obj2, str4));
                            if (clean.length() > 0) {
                                mutableListOf22.add(new Pair(obj, clean));
                            }
                            LookupHTTP lookupHTTP22 = LookupHTTP.INSTANCE;
                            url = LookupHTTP.url("https://lrclib.net/api/search", mutableListOf22);
                            if (url == null) {
                                int i6 = TagLookupError.$r8$clinit;
                                throw LookupImages.getBadResponse();
                            }
                            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                            ArrayListSerializer ListSerializer = Collections.ListSerializer(Entry.Companion.serializer());
                            lRCLibLookup$find$1.L$0 = lRCLibLookup4;
                            lRCLibLookup$find$1.L$1 = d5;
                            lRCLibLookup$find$1.L$2 = clean;
                            lRCLibLookup$find$1.L$3 = str4;
                            lRCLibLookup$find$1.L$4 = ref$ObjectRef4;
                            lRCLibLookup$find$1.L$5 = ref$ObjectRef4;
                            lRCLibLookup$find$1.label = 3;
                            Object json = lookupHTTP22.json(ListSerializer, url, 9.0d, lRCLibLookup$find$1);
                            if (json == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            lRCLibLookup2 = lRCLibLookup4;
                            artist = clean;
                            obj4 = json;
                            ref$ObjectRef = ref$ObjectRef4;
                            title = str4;
                            d3 = d5;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef.element = obj4;
                            if (((List) ref$ObjectRef2.element).isEmpty()) {
                                LookupHTTP lookupHTTP3 = LookupHTTP.INSTANCE;
                                url2 = LookupHTTP.url("https://lrclib.net/api/search", Dimension.listOf(new Pair("q", ErrorCode$EnumUnboxingLocalUtility.m(artist, " ", title))));
                                if (url2 != null) {
                                }
                            }
                            i2 = 4;
                            List<Entry> entries = (List) ref$ObjectRef2.element;
                            lRCLibLookup2.getClass();
                            Intrinsics.checkNotNullParameter(entries, "entries");
                            Intrinsics.checkNotNullParameter(artist, "artist");
                            Intrinsics.checkNotNullParameter(title, "title");
                            String normalise = LookupText.normalise(LookupText.strippingEditionSuffixes(title));
                            String normalise2 = LookupText.normalise(artist);
                            int i7 = Integer.MIN_VALUE;
                            while (r0.hasNext()) {
                            }
                            if (entry == null) {
                            }
                            int i8 = TagLookupError.$r8$clinit;
                            throw LookupImages.getNoResults();
                        }
                        if (i == 3) {
                            ref$ObjectRef = lRCLibLookup$find$1.L$5;
                            ref$ObjectRef2 = lRCLibLookup$find$1.L$4;
                            title = lRCLibLookup$find$1.L$3;
                            artist = lRCLibLookup$find$1.L$2;
                            d3 = lRCLibLookup$find$1.L$1;
                            lRCLibLookup2 = lRCLibLookup$find$1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            ref$ObjectRef.element = obj4;
                            if (((List) ref$ObjectRef2.element).isEmpty() && artist.length() > 0) {
                                LookupHTTP lookupHTTP32 = LookupHTTP.INSTANCE;
                                url2 = LookupHTTP.url("https://lrclib.net/api/search", Dimension.listOf(new Pair("q", ErrorCode$EnumUnboxingLocalUtility.m(artist, " ", title))));
                                if (url2 != null) {
                                    ArrayListSerializer ListSerializer2 = Collections.ListSerializer(Entry.Companion.serializer());
                                    lRCLibLookup$find$1.L$0 = lRCLibLookup2;
                                    lRCLibLookup$find$1.L$1 = d3;
                                    lRCLibLookup$find$1.L$2 = artist;
                                    lRCLibLookup$find$1.L$3 = title;
                                    lRCLibLookup$find$1.L$4 = ref$ObjectRef2;
                                    lRCLibLookup$find$1.L$5 = ref$ObjectRef2;
                                    i2 = 4;
                                    lRCLibLookup$find$1.label = 4;
                                    obj4 = lookupHTTP32.json(ListSerializer2, url2, 9.0d, lRCLibLookup$find$1);
                                    if (obj4 == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    ref$ObjectRef3 = ref$ObjectRef2;
                                    lRCLibLookup3 = lRCLibLookup2;
                                    ref$ObjectRef3.element = obj4;
                                    lRCLibLookup2 = lRCLibLookup3;
                                    List<Entry> entries2 = (List) ref$ObjectRef2.element;
                                    lRCLibLookup2.getClass();
                                    Intrinsics.checkNotNullParameter(entries2, "entries");
                                    Intrinsics.checkNotNullParameter(artist, "artist");
                                    Intrinsics.checkNotNullParameter(title, "title");
                                    String normalise3 = LookupText.normalise(LookupText.strippingEditionSuffixes(title));
                                    String normalise22 = LookupText.normalise(artist);
                                    int i72 = Integer.MIN_VALUE;
                                    while (r0.hasNext()) {
                                    }
                                    if (entry == null) {
                                    }
                                    int i82 = TagLookupError.$r8$clinit;
                                    throw LookupImages.getNoResults();
                                }
                            }
                            i2 = 4;
                            List<Entry> entries22 = (List) ref$ObjectRef2.element;
                            lRCLibLookup2.getClass();
                            Intrinsics.checkNotNullParameter(entries22, "entries");
                            Intrinsics.checkNotNullParameter(artist, "artist");
                            Intrinsics.checkNotNullParameter(title, "title");
                            String normalise32 = LookupText.normalise(LookupText.strippingEditionSuffixes(title));
                            String normalise222 = LookupText.normalise(artist);
                            int i722 = Integer.MIN_VALUE;
                            while (r0.hasNext()) {
                            }
                            if (entry == null) {
                            }
                            int i822 = TagLookupError.$r8$clinit;
                            throw LookupImages.getNoResults();
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ref$ObjectRef3 = lRCLibLookup$find$1.L$5;
                        ref$ObjectRef2 = lRCLibLookup$find$1.L$4;
                        title = lRCLibLookup$find$1.L$3;
                        artist = lRCLibLookup$find$1.L$2;
                        d3 = lRCLibLookup$find$1.L$1;
                        lRCLibLookup3 = lRCLibLookup$find$1.L$0;
                        ResultKt.throwOnFailure(obj4);
                        i2 = 4;
                        ref$ObjectRef3.element = obj4;
                        lRCLibLookup2 = lRCLibLookup3;
                        List<Entry> entries222 = (List) ref$ObjectRef2.element;
                        lRCLibLookup2.getClass();
                        Intrinsics.checkNotNullParameter(entries222, "entries");
                        Intrinsics.checkNotNullParameter(artist, "artist");
                        Intrinsics.checkNotNullParameter(title, "title");
                        String normalise322 = LookupText.normalise(LookupText.strippingEditionSuffixes(title));
                        String normalise2222 = LookupText.normalise(artist);
                        int i7222 = Integer.MIN_VALUE;
                        for (Entry entry3 : entries222) {
                            List list = LookupText.trailingBrackets;
                            boolean z = LookupText.clean(entry3.plainLyrics).length() > 0 || LookupText.clean(entry3.syncedLyrics).length() > 0;
                            if (!z) {
                                if (!Intrinsics.areEqual(entry3.instrumental, Boolean.TRUE)) {
                                }
                            }
                            String str9 = entry3.trackName;
                            if (str9 == null) {
                                str9 = "";
                            }
                            String normalise4 = LookupText.normalise(LookupText.strippingEditionSuffixes(str9));
                            if (normalise4.equals(normalise322)) {
                                i3 = i2;
                            } else if (normalise4.length() > 0 && (StringsKt.contains(normalise4, normalise322, false) || StringsKt.contains(normalise322, normalise4, false))) {
                                i3 = 2;
                            }
                            String str10 = entry3.artistName;
                            if (str10 == null) {
                                str10 = "";
                            }
                            String normalise5 = LookupText.normalise(str10);
                            if (normalise2222.length() > 0) {
                                if (normalise5.equals(normalise2222)) {
                                    i3 += 3;
                                } else if (normalise5.length() > 0 && (StringsKt.contains(normalise5, normalise2222, false) || StringsKt.contains(normalise2222, normalise5, false))) {
                                    i3++;
                                }
                            }
                            if (d3 != null && d3.doubleValue() > 0.0d && (d4 = entry3.duration) != null && d4.doubleValue() > 0.0d) {
                                double abs = Math.abs(d4.doubleValue() - d3.doubleValue());
                                if (abs <= 3.0d) {
                                    i3 += 2;
                                } else if (abs > 20.0d) {
                                    i3 -= 2;
                                }
                            }
                            if (z) {
                                i3++;
                            }
                            if (i3 > i7222) {
                                entry = entry3;
                                i7222 = i3;
                            }
                        }
                        if (entry == null && (lyrics2 = lyrics(entry)) != null) {
                            return lyrics2;
                        }
                        int i8222 = TagLookupError.$r8$clinit;
                        throw LookupImages.getNoResults();
                    }
                    String str11 = lRCLibLookup$find$1.L$3;
                    String str12 = lRCLibLookup$find$1.L$2;
                    Double d6 = lRCLibLookup$find$1.L$1;
                    LRCLibLookup lRCLibLookup5 = lRCLibLookup$find$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                    obj = "artist_name";
                    obj2 = "track_name";
                    str6 = str11;
                    lRCLibLookup4 = lRCLibLookup5;
                    obj3 = obj4;
                    str5 = str12;
                    d5 = d6;
                }
                pair = (Pair) obj3;
                byte[] bArr = (byte[]) pair.first;
                if (((Number) pair.second).intValue() != 200) {
                    LookupHTTP lookupHTTP4 = LookupHTTP.INSTANCE;
                    KSerializer serializer = Entry.Companion.serializer();
                    lRCLibLookup$find$1.L$0 = lRCLibLookup4;
                    lRCLibLookup$find$1.L$1 = d5;
                    lRCLibLookup$find$1.L$2 = str5;
                    lRCLibLookup$find$1.L$3 = str6;
                    lRCLibLookup$find$1.label = 2;
                    Object decodeOffMain = LookupHTTP.decodeOffMain(serializer, bArr, lRCLibLookup$find$1);
                    if (decodeOffMain == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    lRCLibLookup = lRCLibLookup4;
                    str7 = str6;
                    obj4 = decodeOffMain;
                    String str13 = str5;
                    d2 = d5;
                    str8 = str13;
                    Entry entry22 = (Entry) obj4;
                    if (entry22 == null) {
                    }
                    if (lyrics == null) {
                    }
                } else {
                    str4 = str6;
                    clean = str5;
                    ArrayList mutableListOf222 = CollectionsKt__CollectionsKt.mutableListOf(new Pair(obj2, str4));
                    if (clean.length() > 0) {
                    }
                    LookupHTTP lookupHTTP222 = LookupHTTP.INSTANCE;
                    url = LookupHTTP.url("https://lrclib.net/api/search", mutableListOf222);
                    if (url == null) {
                    }
                }
            }
        }
        lRCLibLookup$find$1 = new LRCLibLookup$find$1(lRCLibLookup4, continuationImpl);
        Object obj42 = lRCLibLookup$find$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lRCLibLookup$find$1.label;
        Entry entry4 = null;
        if (i != 0) {
        }
        pair = (Pair) obj3;
        byte[] bArr2 = (byte[]) pair.first;
        if (((Number) pair.second).intValue() != 200) {
        }
    }
}
