package com.sonora.player.drive;

import java.nio.charset.Charset;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class DriveFileNames {
    public static final Object mimeExtensions = MapsKt__MapsKt.mapOf(new Pair("audio/mpeg", "mp3"), new Pair("audio/mp3", "mp3"), new Pair("audio/flac", "flac"), new Pair("audio/x-flac", "flac"), new Pair("audio/mp4", "m4a"), new Pair("audio/x-m4a", "m4a"), new Pair("audio/m4a", "m4a"), new Pair("audio/aac", "aac"), new Pair("audio/wav", "wav"), new Pair("audio/x-wav", "wav"), new Pair("audio/wave", "wav"), new Pair("audio/aiff", "aiff"), new Pair("audio/x-aiff", "aiff"), new Pair("audio/ogg", "ogg"), new Pair("audio/opus", "opus"));
    public static final Set videoExtensions = SetsKt.setOf((Object[]) new String[]{"mp4", "m4v", "mov", "webm", "mkv", "3gp"});

    public static String deletingPathExtension(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer extensionDot = extensionDot(name);
        if (extensionDot == null) {
            return name;
        }
        String substring = name.substring(0, extensionDot.intValue());
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static Integer extensionDot(String str) {
        int lastIndexOf$default = StringsKt.lastIndexOf$default(str, '/', 0, 6) + 1;
        int lastIndexOf$default2 = StringsKt.lastIndexOf$default(str, '.', 0, 6);
        if (lastIndexOf$default2 > lastIndexOf$default) {
            return Integer.valueOf(lastIndexOf$default2);
        }
        return null;
    }

    public static String pathExtension(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer extensionDot = extensionDot(name);
        if (extensionDot == null) {
            return "";
        }
        String substring = name.substring(extensionDot.intValue() + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String sanitised(String raw) {
        String str;
        int length;
        int i;
        Intrinsics.checkNotNullParameter(raw, "raw");
        StringBuilder sb = new StringBuilder(raw.length());
        int i2 = 0;
        while (i2 < raw.length()) {
            int codePointAt = raw.codePointAt(i2);
            i2 += Character.charCount(codePointAt);
            if (codePointAt == 47 || codePointAt == 58 || codePointAt == 92) {
                sb.append('-');
            } else if (codePointAt == 42 || codePointAt == 63 || codePointAt == 34 || codePointAt == 60 || codePointAt == 62 || codePointAt == 124) {
                sb.append('_');
            } else {
                int type = Character.getType(codePointAt);
                if (type == 15 || type == 16 || type == 19 || codePointAt == 8232 || codePointAt == 8233) {
                    sb.append(' ');
                } else {
                    sb.appendCodePoint(codePointAt);
                }
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        int length2 = sb2.length() - 1;
        int i3 = 0;
        boolean z = false;
        while (i3 <= length2) {
            boolean z2 = Character.getType(sb2.charAt(!z ? i3 : length2)) == 12;
            if (z) {
                if (!z2) {
                    break;
                }
                length2--;
            } else if (z2) {
                i3++;
            } else {
                z = true;
            }
        }
        String obj = sb2.subSequence(i3, length2 + 1).toString();
        while (StringsKt.startsWith$default(obj, '.')) {
            String trimStart = StringsKt.trimStart(obj, '.');
            int length3 = trimStart.length() - 1;
            int i4 = 0;
            boolean z3 = false;
            while (i4 <= length3) {
                boolean z4 = Character.getType(trimStart.charAt(!z3 ? i4 : length3)) == 12;
                if (z3) {
                    if (!z4) {
                        break;
                    }
                    length3--;
                } else if (z4) {
                    i4++;
                } else {
                    z3 = true;
                }
            }
            obj = trimStart.subSequence(i4, length3 + 1).toString();
        }
        if (obj.length() == 0) {
            return "Untitled";
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = obj.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length <= 200) {
            return obj;
        }
        String pathExtension = pathExtension(obj);
        String deletingPathExtension = deletingPathExtension(obj);
        if (pathExtension.length() != 0) {
            byte[] bytes2 = pathExtension.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            if (bytes2.length <= 10) {
                str = ".".concat(pathExtension);
                while (deletingPathExtension.length() > 0) {
                    Charset charset2 = Charsets.UTF_8;
                    byte[] bytes3 = deletingPathExtension.getBytes(charset2);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    int length4 = bytes3.length;
                    byte[] bytes4 = str.getBytes(charset2);
                    Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                    if (bytes4.length + length4 <= 200) {
                        break;
                    }
                    deletingPathExtension = deletingPathExtension.substring(0, deletingPathExtension.offsetByCodePoints(deletingPathExtension.length(), -1));
                    Intrinsics.checkNotNullExpressionValue(deletingPathExtension, "substring(...)");
                }
                length = deletingPathExtension.length() - 1;
                i = 0;
                boolean z5 = false;
                while (i <= length) {
                    boolean z6 = Character.getType(deletingPathExtension.charAt(!z5 ? i : length)) == 12;
                    if (z5) {
                        if (!z6) {
                            break;
                        }
                        length--;
                    } else if (z6) {
                        i++;
                    } else {
                        z5 = true;
                    }
                }
                String obj2 = deletingPathExtension.subSequence(i, length + 1).toString();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(obj2.length() != 0 ? obj2 : "Untitled", str);
            }
        }
        str = "";
        while (deletingPathExtension.length() > 0) {
        }
        length = deletingPathExtension.length() - 1;
        i = 0;
        boolean z52 = false;
        while (i <= length) {
        }
        String obj22 = deletingPathExtension.subSequence(i, length + 1).toString();
        return ErrorCode$EnumUnboxingLocalUtility.m$1(obj22.length() != 0 ? obj22 : "Untitled", str);
    }
}
