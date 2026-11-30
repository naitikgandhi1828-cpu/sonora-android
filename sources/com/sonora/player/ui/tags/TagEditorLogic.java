package com.sonora.player.ui.tags;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MetadataReader;
import com.sonora.player.library.Track;
import com.sonora.player.tags.TagParsing;
import com.sonora.player.tags.TagParsingKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Okio;

/* loaded from: classes.dex */
public abstract class TagEditorLogic {
    public static final Regex plainInteger = new Regex("[+-]?[0-9]+");

    public static final void applyLookup$fillNumber(LinkedHashMap linkedHashMap, TagEditorField tagEditorField, Integer num) {
        if (num == null || num.intValue() <= 0 || num.intValue() > 9999) {
            return;
        }
        linkedHashMap.put(tagEditorField, num.toString());
    }

    public static final void applyLookup$fillText(LinkedHashMap linkedHashMap, TagEditorField tagEditorField, String str) {
        String obj = StringsKt.trim(str).toString();
        if (obj.length() > 0) {
            linkedHashMap.put(tagEditorField, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String autoTagQuery(PersistentMap values, boolean z, String str) {
        Integer num;
        TagParsing.ParsedFilename parsedFilename;
        Intrinsics.checkNotNullParameter(values, "values");
        if (z) {
            String firstNonEmpty = firstNonEmpty(values.get(TagEditorField.albumArtist), values.get(TagEditorField.artist));
            String str2 = (String) values.get(TagEditorField.album);
            List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{firstNonEmpty, str2 != null ? str2 : ""});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10));
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (((String) next).length() > 0) {
                    arrayList2.add(next);
                }
            }
            return CollectionsKt.joinToString$default(arrayList2, " ", null, null, null, 62);
        }
        String str3 = (String) values.get(TagEditorField.artist);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) values.get(TagEditorField.title);
        if (str4 == null) {
            str4 = "";
        }
        String obj = StringsKt.trim(str3).toString();
        String obj2 = StringsKt.trim(str4).toString();
        if (obj2.length() > 0) {
            List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{obj, obj2});
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listOf2) {
                if (((String) obj3).length() > 0) {
                    arrayList3.add(obj3);
                }
            }
            return CollectionsKt.joinToString$default(arrayList3, " ", null, null, null, 62);
        }
        int lastIndexOf$default = StringsKt.lastIndexOf$default(str, '.', 0, 6);
        if (lastIndexOf$default > 0 && StringsKt.indexOf$default((CharSequence) str, '/', lastIndexOf$default, false, 4) < 0) {
            str = str.substring(0, lastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        Regex regex = TagParsing.plainNumber;
        String replace = StringsKt__StringsJVMKt.replace(str, "_", " ", false);
        MatcherMatchResult find$default = Regex.find$default(TagParsing.leadingNumber, replace);
        if (find$default != null) {
            String group = ((Matcher) find$default.matcher).group();
            Intrinsics.checkNotNullExpressionValue(group, "group(...)");
            num = TagParsingKt.toSwiftInt(StringsKt.trim(group, ' ', '-', '.', ')'));
            replace = StringsKt.removeRange(replace, find$default.getRange()).toString();
        } else {
            num = null;
        }
        Iterator it3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{" - ", " – ", " — "}).iterator();
        while (true) {
            if (!it3.hasNext()) {
                parsedFilename = new TagParsing.ParsedFilename(num, null, TagParsingKt.trimSpaces(replace));
                break;
            }
            String str5 = (String) it3.next();
            int indexOf$default = StringsKt.indexOf$default((CharSequence) replace, str5, 0, false, 6);
            if (indexOf$default >= 0) {
                String substring = replace.substring(0, indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String trimSpaces = TagParsingKt.trimSpaces(substring);
                String substring2 = replace.substring(str5.length() + indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                String trimSpaces2 = TagParsingKt.trimSpaces(substring2);
                if (trimSpaces.length() > 0 && trimSpaces2.length() > 0) {
                    parsedFilename = new TagParsing.ParsedFilename(num, trimSpaces, trimSpaces2);
                    break;
                }
            }
        }
        if (obj.length() == 0) {
            String str6 = parsedFilename.artist;
            obj = str6 != null ? str6 : "";
        }
        List listOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{obj, parsedFilename.title});
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf3, 10));
        Iterator it4 = listOf3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(StringsKt.trim((String) it4.next()).toString());
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            if (((String) next2).length() > 0) {
                arrayList5.add(next2);
            }
        }
        return CollectionsKt.joinToString$default(arrayList5, " ", null, null, null, 62);
    }

    public static String fileNameTitle(String str) {
        int lastIndexOf$default = StringsKt.lastIndexOf$default(str, '.', 0, 6);
        if (lastIndexOf$default > 0) {
            str = str.substring(0, lastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        MetadataReader metadataReader = MetadataReader.INSTANCE;
        return MetadataReader.parseFilename(str).title;
    }

    public static String firstNonEmpty(String... strArr) {
        for (String str : strArr) {
            if (str != null && StringsKt.trim(str).toString().length() > 0) {
                return str;
            }
        }
        return "";
    }

    public static int writableCount(List tracks) {
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        int i = 0;
        if (!tracks.isEmpty()) {
            Iterator it = tracks.iterator();
            while (it.hasNext()) {
                Track track = (Track) it.next();
                ExecutorService executorService = MediaLibrary.saveQueue;
                if (Okio.canWriteTags(track) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        return i;
    }
}
