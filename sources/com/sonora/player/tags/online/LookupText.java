package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.tags.TagParsingKt;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public abstract class LookupText {
    public static final List trailingBrackets = CollectionsKt__CollectionsKt.listOf((Object[]) new Regex[]{new Regex("[\\t\\n\\f\\r\\p{Z}]*\\([^)]*\\)[\\t\\n\\f\\r\\p{Z}]*$"), new Regex("[\\t\\n\\f\\r\\p{Z}]*\\[[^\\]]*\\][\\t\\n\\f\\r\\p{Z}]*$")});

    public static String clean(String str) {
        if (str == null) {
            str = "";
        }
        return StringsKt.trim(str).toString();
    }

    public static boolean isPlaceholder(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String normalise = normalise(s);
        return normalise.length() == 0 || normalise.equals("unknown artist") || normalise.equals("unknown album") || normalise.equals("various artists");
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x011f, code lost:
    
        if (r0.length() <= 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0121, code lost:
    
        r0.append(' ');
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String normalise(String s) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        String normalize = Normalizer.normalize(s, Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(normalize.length());
        int length = normalize.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = normalize.charAt(i2);
            if (768 > charAt || charAt >= 880) {
                sb.append(charAt);
            }
        }
        String normalize2 = Normalizer.normalize(sb, Normalizer.Form.NFC);
        Intrinsics.checkNotNullExpressionValue(normalize2, "normalize(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = normalize2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (int i3 = 0; i3 < lowerCase.length(); i3++) {
            char charAt2 = lowerCase.charAt(i3);
            if (charAt2 == 223 || charAt2 == 962 || charAt2 == 329 || (64256 <= charAt2 && charAt2 < 64263)) {
                StringBuilder sb2 = new StringBuilder(lowerCase.length() + 4);
                int length2 = lowerCase.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    char charAt3 = lowerCase.charAt(i4);
                    if (charAt3 == 223) {
                        sb2.append("ss");
                    } else if (charAt3 == 329) {
                        sb2.append("ʼn");
                    } else if (charAt3 != 962) {
                        switch (charAt3) {
                            case 64256:
                                sb2.append("ff");
                                break;
                            case 64257:
                                sb2.append("fi");
                                break;
                            case 64258:
                                sb2.append("fl");
                                break;
                            case 64259:
                                sb2.append("ffi");
                                break;
                            case 64260:
                                sb2.append("ffl");
                                break;
                            case 64261:
                            case 64262:
                                sb2.append("st");
                                break;
                            default:
                                sb2.append(charAt3);
                                break;
                        }
                    } else {
                        sb2.append((char) 963);
                    }
                }
                lowerCase = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toString(...)");
                StringBuilder sb3 = new StringBuilder(lowerCase.length());
                i = 0;
                boolean z = false;
                while (i < lowerCase.length()) {
                    int codePointAt = lowerCase.codePointAt(i);
                    i += Character.charCount(codePointAt);
                    byte type = (byte) Character.getType(codePointAt);
                    if (type == 1 || type == 2 || type == 3 || type == 4 || type == 5 || type == 6 || type == 7 || type == 8 || type == 9 || type == 10 || type == 11) {
                        sb3.appendCodePoint(codePointAt);
                        z = false;
                    } else {
                        z = true;
                    }
                }
                String sb4 = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
                return sb4;
            }
        }
        StringBuilder sb32 = new StringBuilder(lowerCase.length());
        i = 0;
        boolean z2 = false;
        while (i < lowerCase.length()) {
        }
        String sb42 = sb32.toString();
        Intrinsics.checkNotNullExpressionValue(sb42, "toString(...)");
        return sb42;
    }

    public static Integer positive(Integer num) {
        if (num == null || num.intValue() <= 0 || num.intValue() > 9999) {
            return null;
        }
        return num;
    }

    public static String quoted(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return Scale$$ExternalSyntheticOutline0.m("\"", StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(clean(s), "\\", " ", false), "\"", " ", false), "\"");
    }

    public static String strippingEditionSuffixes(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        for (Regex regex : trailingBrackets) {
            while (true) {
                MatcherMatchResult find$default = Regex.find$default(regex, s);
                if (find$default == null) {
                    break;
                }
                String substring = s.substring(0, find$default.getRange().first);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                if (!StringsKt.isBlank(substring)) {
                    s = substring;
                }
            }
        }
        return StringsKt.trim(s).toString();
    }

    public static Set tokens(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List split$default = StringsKt.split$default(normalise(s), new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    public static Integer year(String str) {
        Integer swiftInt;
        int intValue;
        if (str == null || str.length() < 4 || (swiftInt = TagParsingKt.toSwiftInt(StringsKt.take(str, 4))) == null || 1 > (intValue = swiftInt.intValue()) || intValue >= 10000) {
            return null;
        }
        return swiftInt;
    }
}
