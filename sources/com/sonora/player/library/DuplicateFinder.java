package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.ReversedList;
import kotlin.collections.ReversedList$listIterator$1;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class DuplicateFinder {
    public static final Pattern featInBrackets = pattern("\\s*[\\(\\[]\\s*(?:feat\\.?|ft\\.?|featuring|with)\\s+[^\\)\\]]*[\\)\\]]");
    public static final Pattern featAtEnd = pattern("\\s+(?:feat\\.?|ft\\.?|featuring)\\s+.*$");
    public static final Pattern anyBrackets = pattern("\\s*[\\(\\[]([^\\)\\]]*)[\\)\\]]");
    public static final Pattern dashEnding = pattern("\\s+[\\-–—]\\s+([^\\-–—]*)$");
    public static final Pattern titleLabel = pattern("^\\s*(?:from\\b.*|.*\\bremaster(?:ed)?\\b.*|(?:album|single|original|radio|full|lp|ep) version|original(?: mix)?|explicit|clean|stereo|mono|deluxe.*|bonus track|full song|full audio|official.*|audio|lyrics?|lyrical(?: video)?|hq|hd|\\d{2,3} ?kbps)\\s*$");
    public static final Pattern albumLabel = pattern("^.*\\b(?:deluxe|remaster(?:ed)?|edition|version|expanded|bonus|soundtrack|ost|anniversary|explicit|clean)\\b.*$");
    public static final Pattern leadingNumber = pattern("^(?:\\d{1,3}\\s*[\\.\\-_]+\\s*|0\\d\\s+)");
    public static final Pattern copyMarker = pattern("(?:\\s*\\(\\d{1,2}\\)|(?:\\s+|\\s*-\\s*)copy(?: \\d+)?)\\s*$");
    public static final Pattern artistSeparator = pattern("\\s*(?:,|;|/|&|\\+|\\band\\b|\\bwith\\b|\\bvs\\.?)\\s*");
    public static final List featWords = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"feat", "ft", "with "});
    public static final List separatorWords = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{",", ";", "/", "&", "+", " and ", " with ", " vs"});
    public static final Set losslessExtensions = SetsKt.setOf((Object[]) new String[]{"flac", "alac", "wav", "wave", "aif", "aiff", "aifc"});

    public final class RawTags {
        public final String album;
        public final String albumArtist;
        public final String artist;
        public final String fileName;
        public final String title;

        public RawTags(String title, String artist, String albumArtist, String album, String str) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(albumArtist, "albumArtist");
            Intrinsics.checkNotNullParameter(album, "album");
            this.title = title;
            this.artist = artist;
            this.albumArtist = albumArtist;
            this.album = album;
            this.fileName = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RawTags)) {
                return false;
            }
            RawTags rawTags = (RawTags) obj;
            return Intrinsics.areEqual(this.title, rawTags.title) && Intrinsics.areEqual(this.artist, rawTags.artist) && Intrinsics.areEqual(this.albumArtist, rawTags.albumArtist) && Intrinsics.areEqual(this.album, rawTags.album) && Intrinsics.areEqual(this.fileName, rawTags.fileName);
        }

        public final int hashCode() {
            return this.fileName.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.artist), 31, this.albumArtist), 31, this.album);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RawTags(title=");
            sb.append(this.title);
            sb.append(", artist=");
            sb.append(this.artist);
            sb.append(", albumArtist=");
            sb.append(this.albumArtist);
            sb.append(", album=");
            sb.append(this.album);
            sb.append(", fileName=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.fileName, ")");
        }
    }

    public final class Result {
        public final List groups;
        public final List questions;

        public Result(List groups, List questions) {
            Intrinsics.checkNotNullParameter(groups, "groups");
            Intrinsics.checkNotNullParameter(questions, "questions");
            this.groups = groups;
            this.questions = questions;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return Intrinsics.areEqual(this.groups, result.groups) && Intrinsics.areEqual(this.questions, result.questions);
        }

        public final int hashCode() {
            return this.questions.hashCode() + (this.groups.hashCode() * 31);
        }

        public final String toString() {
            return "Result(groups=" + this.groups + ", questions=" + this.questions + ")";
        }
    }

    public static final int analyse$find(int[] iArr, int i) {
        int i2 = i;
        while (true) {
            int i3 = iArr[i2];
            if (i3 == i2) {
                break;
            }
            i2 = i3;
        }
        while (true) {
            int i4 = iArr[i];
            if (i4 == i2) {
                return i2;
            }
            iArr[i] = i2;
            i = i4;
        }
    }

    public static final String analyse$signatureOf(HashMap hashMap, ArrayList arrayList, ArrayList arrayList2, int i) {
        Integer valueOf = Integer.valueOf(i);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = signature((SongKey) arrayList.get(i), ((Track) arrayList2.get(i)).duration);
            hashMap.put(valueOf, obj);
        }
        return (String) obj;
    }

    public static final void analyse$union(int[] iArr, int i, int i2) {
        int analyse$find = analyse$find(iArr, i);
        int analyse$find2 = analyse$find(iArr, i2);
        if (analyse$find != analyse$find2) {
            iArr[Math.max(analyse$find, analyse$find2)] = Math.min(analyse$find, analyse$find2);
        }
    }

    public static ArrayList bestFirst$app_release(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            int size = arrayList2.size();
            while (size > 0) {
                Track track = (Track) arrayList.get(intValue);
                Object obj = arrayList2.get(size - 1);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (isBetter(track, (Track) arrayList.get(((Number) obj).intValue()))) {
                    size--;
                }
            }
            arrayList2.add(size, Integer.valueOf(intValue));
        }
        return arrayList2;
    }

    public static boolean containsAny(String str, List list) {
        String str2;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                str2 = null;
                break;
            }
            char charAt = str.charAt(i);
            if ('A' > charAt || charAt >= '[') {
                i++;
            } else {
                char[] charArray = str.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                int length2 = charArray.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    char c = charArray[i2];
                    if ('A' <= c && c < '[') {
                        charArray[i2] = (char) (c + ' ');
                    }
                }
                str2 = new String(charArray);
            }
        }
        if (str2 != null) {
            str = str2;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (str3.length() > 0 && StringsKt.contains(str, str3, false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x00f2, code lost:
    
        if (r0.length() <= 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00f4, code lost:
    
        r0.append(' ');
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String fold(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = new StringBuilder(text.length());
        int length = text.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = text.charAt(i);
            if (charAt >= 128) {
                StringBuilder sb2 = new StringBuilder(text.length());
                int length2 = text.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char charAt2 = text.charAt(i2);
                    if (65281 <= charAt2 && charAt2 < 65375) {
                        sb2.append((char) (charAt2 - 65248));
                    } else if (charAt2 == 12288) {
                        sb2.append(' ');
                    } else if ((65377 > charAt2 || charAt2 >= 65501) && (65504 > charAt2 || charAt2 >= 65519)) {
                        sb2.append(charAt2);
                    } else {
                        sb2.append(Normalizer.normalize(String.valueOf(charAt2), Normalizer.Form.NFKC));
                    }
                }
                String sb3 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = sb3.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                String lowerCase = upperCase.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String normalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
                StringBuilder sb4 = new StringBuilder(normalize.length());
                int i3 = 0;
                boolean z2 = false;
                int i4 = 0;
                boolean z3 = false;
                while (i3 < normalize.length()) {
                    int codePointAt = normalize.codePointAt(i3);
                    i3 += Character.charCount(codePointAt);
                    int type = Character.getType(codePointAt);
                    if (type == 6 || type == 8 || type == 7 || codePointAt == 8204 || codePointAt == 8205) {
                        if (type != 6 || i4 >= 1296) {
                            sb4.appendCodePoint(codePointAt);
                        }
                    } else if (Character.isAlphabetic(codePointAt) || type == 9 || type == 10 || type == 11) {
                        sb4.appendCodePoint(codePointAt);
                        z3 = false;
                        i4 = codePointAt;
                        z2 = true;
                    } else {
                        z2 = false;
                        z3 = true;
                    }
                }
                String normalize2 = Normalizer.normalize(sb4, Normalizer.Form.NFC);
                Intrinsics.checkNotNullExpressionValue(normalize2, "normalize(...)");
                return normalize2;
            }
            if ('A' <= charAt && charAt < '[') {
                charAt = (char) (charAt + ' ');
            }
            if (('a' > charAt || charAt >= '{') && ('0' > charAt || charAt >= ':')) {
                z = true;
            } else {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(charAt);
                z = false;
            }
        }
        String sb5 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
        return sb5;
    }

    public static boolean hasBrackets(String str) {
        return StringsKt.indexOf$default((CharSequence) str, '(', 0, false, 6) >= 0 || StringsKt.indexOf$default((CharSequence) str, '[', 0, false, 6) >= 0;
    }

    public static boolean isBetter(Track a, Track than) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(than, "than");
        Set set = AudioFormats.supported;
        boolean isPlayable = AudioFormats.isPlayable(a.fileExtension);
        if (isPlayable != AudioFormats.isPlayable(than.fileExtension)) {
            return isPlayable;
        }
        boolean isLossless = isLossless(a);
        if (isLossless != isLossless(than)) {
            return isLossless;
        }
        double qualityNumber = qualityNumber(a);
        double qualityNumber2 = qualityNumber(than);
        if (Math.abs(qualityNumber - qualityNumber2) > Math.max(qualityNumber, qualityNumber2) * 0.03d) {
            return qualityNumber > qualityNumber2;
        }
        boolean z = than.hasEmbeddedArtwork;
        boolean z2 = a.hasEmbeddedArtwork;
        if (z2 != z) {
            return z2;
        }
        int tagScore = tagScore(a);
        int tagScore2 = tagScore(than);
        if (tagScore != tagScore2) {
            return tagScore > tagScore2;
        }
        String str = a.lyrics;
        boolean z3 = !(str == null || str.length() == 0);
        String str2 = than.lyrics;
        if (z3 != (!(str2 == null || str2.length() == 0))) {
            return z3;
        }
        String str3 = a.rootId;
        if ((str3 != null) != (than.rootId != null)) {
            return str3 != null;
        }
        long j = a.dateAdded;
        long j2 = than.dateAdded;
        if (j != j2) {
            return j < j2;
        }
        int compareTo = a.relativePath.compareTo(than.relativePath);
        if (compareTo != 0) {
            if (compareTo >= 0) {
                return false;
            }
        } else if (a.id.compareTo(than.id) >= 0) {
            return false;
        }
        return true;
    }

    public static boolean isLossless(Track track) {
        if (track.bitDepth == null) {
            String lowerCase = track.fileExtension.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!losslessExtensions.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        if (r0.length() > 0) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SongKey key(RawTags rawTags) {
        String str;
        Pattern pattern;
        String obj = StringsKt.trim(rawTags.title).toString();
        boolean z = false;
        if (obj.length() == 0) {
            obj = removing(removing(StringsKt__StringsJVMKt.replace(PathTextKt.deletingPathExtension(rawTags.fileName), "_", " ", false), leadingNumber), copyMarker);
        }
        List list = featWords;
        boolean containsAny = containsAny(obj, list);
        Pattern pattern2 = featAtEnd;
        Pattern pattern3 = featInBrackets;
        if (containsAny) {
            if (hasBrackets(obj)) {
                obj = removing(obj, pattern3);
            }
            obj = removing(obj, pattern2);
        }
        String fold = fold(obj);
        String removingLabels = removingLabels(obj, titleLabel);
        String fold2 = Intrinsics.areEqual(removingLabels, obj) ? fold : fold(removingLabels);
        String str2 = fold2.length() == 0 ? fold : fold2;
        String str3 = rawTags.artist;
        if (str3.length() == 0) {
            str3 = rawTags.albumArtist;
        }
        if (containsAny(str3, list)) {
            if (hasBrackets(str3)) {
                str3 = removing(str3, pattern3);
            }
            str3 = removing(str3, pattern2);
        }
        String fold3 = fold(str3);
        boolean z2 = (fold3.length() <= 0 || fold3.equals("unknown artist") || fold3.equals("unknown") || fold3.equals("various artists") || fold3.equals("various")) ? false : true;
        if (containsAny(str3, separatorWords) && (pattern = artistSeparator) != null) {
            Matcher matcher = pattern.matcher(str3);
            if (matcher.find() && matcher.start() > 0) {
                String substring = str3.substring(0, matcher.start());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                str = fold(substring);
            }
        }
        str = fold3;
        String fold4 = fold(removingLabels(rawTags.album, albumLabel));
        if (fold4.length() > 0 && !fold4.equals("unknown album") && !fold4.equals("unknown")) {
            z = true;
        }
        return new SongKey(fold, str2, z2 ? fold3 : "", z2 ? str : "", z ? fold4 : "", z2);
    }

    public static String pairKey(String str, String str2) {
        return str.compareTo(str2) <= 0 ? ErrorCode$EnumUnboxingLocalUtility.m(str, "\u001e", str2) : ErrorCode$EnumUnboxingLocalUtility.m(str2, "\u001e", str);
    }

    public static Pattern pattern(String str) {
        Object createFailure;
        Object createFailure2;
        try {
            createFailure = Pattern.compile(str, 322);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        Pattern pattern = (Pattern) createFailure;
        if (pattern != null) {
            return pattern;
        }
        try {
            createFailure2 = Pattern.compile(str, 66);
        } catch (Throwable th2) {
            createFailure2 = ResultKt.createFailure(th2);
        }
        return (Pattern) (createFailure2 instanceof Result.Failure ? null : createFailure2);
    }

    public static double qualityNumber(Track track) {
        double d = 0.0d;
        if (isLossless(track)) {
            double d2 = track.sampleRate;
            if (!Double.isInfinite(d2) && !Double.isNaN(d2)) {
                d = d2;
            }
            return d * (track.bitDepth != null ? r9.intValue() : 16);
        }
        Integer num = track.bitrate;
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        double d3 = track.duration;
        if (!Double.isInfinite(d3) && !Double.isNaN(d3) && d3 > 1.0d) {
            long j = track.fileSize;
            if (j > 0) {
                return ((j * 8) / d3) / 1000;
            }
        }
        return 0.0d;
    }

    public static String removing(String str, Pattern pattern) {
        if (pattern == null) {
            return str;
        }
        String replaceAll = pattern.matcher(str).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public static String removingLabels(String str, Pattern pattern) {
        Pattern pattern2 = anyBrackets;
        if (pattern2 == null || pattern == null) {
            return str;
        }
        if (hasBrackets(str)) {
            ArrayList arrayList = new ArrayList();
            Matcher matcher = pattern2.matcher(str);
            while (matcher.find()) {
                arrayList.add(new int[]{matcher.start(), matcher.end(), matcher.start(1), matcher.end(1)});
            }
            StringBuilder sb = new StringBuilder(str);
            Iterator it = new ReversedList(arrayList).iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((ReversedList$listIterator$1) it).delegateIterator;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                int[] iArr = (int[]) listIterator.previous();
                String substring = sb.substring(iArr[2], iArr[3]);
                Intrinsics.checkNotNull(substring);
                if (pattern.matcher(substring).find()) {
                    sb.delete(iArr[0], iArr[1]);
                }
            }
            str = sb.toString();
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '-' || (8192 <= charAt && charAt < 12288)) {
                Pattern pattern3 = dashEnding;
                if (pattern3 == null) {
                    return str;
                }
                Matcher matcher2 = pattern3.matcher(str);
                if (!matcher2.find()) {
                    return str;
                }
                String group = matcher2.group(1);
                if (group == null) {
                    group = "";
                }
                if (!pattern.matcher(group).find()) {
                    return str;
                }
                String substring2 = str.substring(0, matcher2.start());
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                return substring2;
            }
        }
        return str;
    }

    public static String signature(SongKey key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        return CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{key.title, key.artist, key.album, String.valueOf((Double.isInfinite(d) || Double.isNaN(d) || d < 0.0d || d >= 1.0E9d) ? 0L : Math.round(d))}), "\u001f", null, null, null, 62);
    }

    public static int tagScore(Track track) {
        int i = track.title.length() > 0 ? 1 : 0;
        if (track.artist.length() > 0) {
            i++;
        }
        if (track.album.length() > 0) {
            i++;
        }
        if (track.genre.length() > 0) {
            i++;
        }
        if (track.year != null) {
            i++;
        }
        return track.trackNumber != null ? i + 1 : i;
    }
}
