package com.sonora.player.library;

import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public abstract class PathTextKt {
    public static final char[] lineBreaks = {'\n', '\r', 11, '\f', 133, 8232, 8233};
    public static final Regex plainNumber = new Regex("[+-]?(?:\\d+\\.?\\d*(?:[eE][+-]?\\d+)?|\\.\\d+(?:[eE][+-]?\\d+)?)");

    public static final String deletingLastPathComponent(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String trimEnd = StringsKt.trimEnd(str, '/');
        int lastIndexOf$default = StringsKt.lastIndexOf$default(trimEnd, '/', 0, 6);
        if (lastIndexOf$default < 0) {
            return "";
        }
        if (lastIndexOf$default != 0) {
            String substring = trimEnd.substring(0, lastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String trimEnd2 = StringsKt.trimEnd(substring, '/');
            if (trimEnd2.length() != 0) {
                return trimEnd2;
            }
        }
        return "/";
    }

    public static final String deletingPathExtension(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int lastIndexOf$default = StringsKt.lastIndexOf$default(str, '/', 0, 6) + 1;
        int lastIndexOf$default2 = StringsKt.lastIndexOf$default(str, '.', 0, 6);
        if (lastIndexOf$default2 <= lastIndexOf$default || lastIndexOf$default2 == str.length() - 1) {
            return str;
        }
        String substring = str.substring(0, lastIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final boolean isPathInside(String path, String folder) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(folder, "folder");
        String standardizedPath = standardizedPath(path);
        String trimEnd = StringsKt.trimEnd(standardizedPath(folder), '/');
        if (Intrinsics.areEqual(standardizedPath, trimEnd)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(trimEnd);
        sb.append("/");
        return StringsKt__StringsJVMKt.startsWith(standardizedPath, sb.toString(), false);
    }

    public static final String lastPathComponent(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String trimEnd = StringsKt.trimEnd(str, '/');
        return trimEnd.length() == 0 ? str.length() == 0 ? "" : "/" : StringsKt.substringAfterLast(trimEnd, '/', trimEnd);
    }

    public static final String pathExtension(String str) {
        int lastIndexOf$default = StringsKt.lastIndexOf$default(str, '/', 0, 6) + 1;
        int lastIndexOf$default2 = StringsKt.lastIndexOf$default(str, '.', 0, 6);
        if (lastIndexOf$default2 <= lastIndexOf$default || lastIndexOf$default2 == str.length() - 1) {
            return "";
        }
        String substring = str.substring(lastIndexOf$default2 + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final String relativePathOf(String fullPath, String rootPath) {
        Intrinsics.checkNotNullParameter(fullPath, "fullPath");
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        String standardizedPath = standardizedPath(fullPath);
        String trimEnd = StringsKt.trimEnd(standardizedPath(rootPath), '/');
        if (Intrinsics.areEqual(standardizedPath, trimEnd)) {
            return "";
        }
        if (!StringsKt__StringsJVMKt.startsWith(standardizedPath, trimEnd + "/", false)) {
            return lastPathComponent(standardizedPath);
        }
        String substring = standardizedPath.substring(trimEnd.length() + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final String standardizedPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        boolean startsWith = StringsKt__StringsJVMKt.startsWith(path, "/", false);
        ArrayList arrayList = new ArrayList();
        for (String str : StringsKt.split$default(path, new char[]{'/'})) {
            int hashCode = str.hashCode();
            if (hashCode != 0) {
                if (hashCode != 46) {
                    if (hashCode == 1472 && str.equals("..")) {
                        if (!arrayList.isEmpty() && !Intrinsics.areEqual(CollectionsKt.last(arrayList), "..")) {
                            arrayList.remove(arrayList.size() - 1);
                        } else if (!startsWith) {
                            arrayList.add("..");
                        }
                    }
                    arrayList.add(str);
                } else if (!str.equals(".")) {
                    arrayList.add(str);
                }
            } else if (!str.equals("")) {
                arrayList.add(str);
            }
        }
        String joinToString$default = CollectionsKt.joinToString$default(arrayList, "/", null, null, null, 62);
        return startsWith ? "/".concat(joinToString$default) : joinToString$default;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0065, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r4, "-", false) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0067, code lost:
    
        r0 = Double.NEGATIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        return java.lang.Double.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
    
        r0 = Double.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        if (r0.equals("inf") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
    
        if (r0.equals("infinity") == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Double swiftDouble(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String removePrefix = StringsKt.removePrefix(StringsKt.removePrefix(lowerCase, "+"), "-");
        int hashCode = removePrefix.hashCode();
        if (hashCode != 104417) {
            if (hashCode != 108827) {
                if (hashCode == 173173288) {
                }
            } else if (removePrefix.equals("nan")) {
                return Double.valueOf(Double.NaN);
            }
            if (plainNumber.matches(text)) {
                return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(text);
            }
            return null;
        }
    }

    public static final Integer swiftInt(String text) {
        String substring;
        int i;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return null;
        }
        if (text.charAt(0) == '+' || text.charAt(0) == '-') {
            substring = text.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        } else {
            substring = text;
        }
        if (substring.length() != 0) {
            while (i < substring.length()) {
                char charAt = substring.charAt(i);
                i = ('0' <= charAt && charAt < ':') ? i + 1 : 0;
            }
            return StringsKt__StringsJVMKt.toIntOrNull(text);
        }
        return null;
    }

    public static final String trimSpaces(String str) {
        char charAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int i = 0;
        while (i < length && ((charAt = str.charAt(i)) == '\t' || Character.getType(charAt) == 12)) {
            i++;
        }
        while (length > i) {
            char charAt2 = str.charAt(length - 1);
            if (charAt2 != '\t' && Character.getType(charAt2) != 12) {
                break;
            }
            length--;
        }
        String substring = str.substring(i, length);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
}
