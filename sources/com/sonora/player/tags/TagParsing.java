package com.sonora.player.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes.dex */
public abstract class TagParsing {
    public static final Regex plainNumber = new Regex("[+-]?([0-9]+\\.?[0-9]*|\\.[0-9]+)([eE][+-]?[0-9]+)?");
    public static final Regex fourDigits = new Regex("\\p{Nd}{4}");
    public static final Regex leadingNumber = new Regex("^[\\t\\n\\f\\r\\p{Z}]*(\\p{Nd}{1,3})[\\t\\n\\f\\r\\p{Z}]*[-.)]?[\\t\\n\\f\\r\\p{Z}]+");

    public final class ParsedFilename {
        public final String artist;
        public final Integer number;
        public final String title;

        public ParsedFilename(Integer num, String str, String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.number = num;
            this.artist = str;
            this.title = title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedFilename)) {
                return false;
            }
            ParsedFilename parsedFilename = (ParsedFilename) obj;
            return Intrinsics.areEqual(this.number, parsedFilename.number) && Intrinsics.areEqual(this.artist, parsedFilename.artist) && Intrinsics.areEqual(this.title, parsedFilename.title);
        }

        public final int hashCode() {
            Integer num = this.number;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.artist;
            return this.title.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ParsedFilename(number=");
            sb.append(this.number);
            sb.append(", artist=");
            sb.append(this.artist);
            sb.append(", title=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.title, ")");
        }
    }

    public static Double number(String str) {
        Double doubleOrNull;
        if (!plainNumber.matches(str) || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) == null) {
            return null;
        }
        double doubleValue = doubleOrNull.doubleValue();
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            return null;
        }
        return doubleOrNull;
    }

    public static Pair parsePair(String s) {
        String trimSpaces;
        Intrinsics.checkNotNullParameter(s, "s");
        List split$default = StringsKt.split$default(s, new char[]{'/'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String str = (String) CollectionsKt.firstOrNull(arrayList);
        return new Pair((str == null || (trimSpaces = TagParsingKt.trimSpaces(str)) == null) ? null : TagParsingKt.toSwiftInt(trimSpaces), arrayList.size() > 1 ? TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces((String) arrayList.get(1))) : null);
    }

    public static Integer parseYear(String s) {
        String str;
        Intrinsics.checkNotNullParameter(s, "s");
        int length = s.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                str = s;
                break;
            }
            char charAt = s.charAt(i);
            Regex regex = TagParsingKt.plainInteger;
            byte type = (byte) Character.getType(charAt);
            if (type != 9 && type != 10 && type != 11) {
                str = s.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                break;
            }
            i++;
        }
        if (str.length() >= 4) {
            return TagParsingKt.toSwiftInt(StringsKt.take(str, 4));
        }
        MatcherMatchResult find$default = Regex.find$default(fourDigits, s);
        if (find$default == null) {
            return null;
        }
        String group = ((Matcher) find$default.matcher).group();
        Intrinsics.checkNotNullExpressionValue(group, "group(...)");
        return TagParsingKt.toSwiftInt(group);
    }
}
