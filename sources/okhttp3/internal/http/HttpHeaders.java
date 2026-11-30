package okhttp3.internal.http;

import coil.util.Bitmaps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.ByteString;
import okio.Path;

/* loaded from: classes.dex */
public abstract class HttpHeaders {
    static {
        ByteString byteString = ByteString.EMPTY;
        Path.Companion.encodeUtf8("\"\\");
        Path.Companion.encodeUtf8("\t ,=");
    }

    public static final boolean promisesBody(Response response) {
        if (Intrinsics.areEqual((String) response.request.method, "HEAD")) {
            return false;
        }
        int i = response.code;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && Util.headersContentLength(response) == -1 && !"chunked".equalsIgnoreCase(Response.header$default("Transfer-Encoding", response))) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0232  */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void receiveHeaders(HttpUrl.Companion companion, HttpUrl url, Headers headers) {
        List list;
        Cookie cookie;
        String str;
        int i = 1;
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (companion == HttpUrl.Companion.NO_COOKIES) {
            return;
        }
        Pattern pattern = Cookie.YEAR_PATTERN;
        int size = headers.size();
        int i2 = 0;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < size; i3++) {
            if ("Set-Cookie".equalsIgnoreCase(headers.name(i3))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(headers.value(i3));
            }
        }
        List list2 = EmptyList.INSTANCE;
        if (arrayList != null) {
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
            list = unmodifiableList;
        } else {
            list = list2;
        }
        int size2 = list.size();
        ArrayList arrayList2 = null;
        for (int i4 = 0; i4 < size2; i4++) {
            String setCookie = (String) list.get(i4);
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            long currentTimeMillis = System.currentTimeMillis();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            char c = ';';
            int delimiterOffset = Util.delimiterOffset(setCookie, ';', i2, setCookie.length());
            char c2 = '=';
            int delimiterOffset2 = Util.delimiterOffset(setCookie, '=', i2, delimiterOffset);
            if (delimiterOffset2 != delimiterOffset) {
                String trimSubstring = Util.trimSubstring(i2, delimiterOffset2, setCookie);
                if (trimSubstring.length() != 0 && Util.indexOfControlOrNonAscii(trimSubstring) == -1) {
                    String trimSubstring2 = Util.trimSubstring(delimiterOffset2 + i, delimiterOffset, setCookie);
                    if (Util.indexOfControlOrNonAscii(trimSubstring2) == -1) {
                        int i5 = delimiterOffset + i;
                        int length = setCookie.length();
                        long j = 253402300799999L;
                        boolean z = i;
                        long j2 = 253402300799999L;
                        String str2 = null;
                        long j3 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        boolean z4 = 0;
                        String str3 = null;
                        while (true) {
                            if (i5 < length) {
                                int delimiterOffset3 = Util.delimiterOffset(setCookie, c, i5, length);
                                int delimiterOffset4 = Util.delimiterOffset(setCookie, c2, i5, delimiterOffset3);
                                String trimSubstring3 = Util.trimSubstring(i5, delimiterOffset4, setCookie);
                                String trimSubstring4 = delimiterOffset4 < delimiterOffset3 ? Util.trimSubstring(delimiterOffset4 + i, delimiterOffset3, setCookie) : "";
                                if (trimSubstring3.equalsIgnoreCase("expires")) {
                                    try {
                                        j2 = Bitmaps.parseExpires(trimSubstring4, trimSubstring4.length());
                                        z4 = i;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                } else if (trimSubstring3.equalsIgnoreCase("max-age")) {
                                    try {
                                        long parseLong = Long.parseLong(trimSubstring4);
                                        j3 = parseLong > 0 ? parseLong : Long.MIN_VALUE;
                                    } catch (NumberFormatException e) {
                                        Pattern compile = Pattern.compile("-?\\d+");
                                        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
                                        if (!compile.matcher(trimSubstring4).matches()) {
                                            throw e;
                                        }
                                        j3 = StringsKt__StringsJVMKt.startsWith(trimSubstring4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                    }
                                    i = 1;
                                    z4 = 1;
                                } else if (!trimSubstring3.equalsIgnoreCase("domain")) {
                                    if (trimSubstring3.equalsIgnoreCase("path")) {
                                        str3 = trimSubstring4;
                                    } else if (trimSubstring3.equalsIgnoreCase("secure")) {
                                        i = 1;
                                        z2 = true;
                                    } else if (trimSubstring3.equalsIgnoreCase("httponly")) {
                                        i = 1;
                                        z3 = true;
                                    }
                                    i = 1;
                                } else {
                                    if (StringsKt__StringsJVMKt.endsWith(trimSubstring4, ".", false)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    String canonicalHost = DurationKt.toCanonicalHost(StringsKt.removePrefix(trimSubstring4, "."));
                                    if (canonicalHost == null) {
                                        throw new IllegalArgumentException();
                                    }
                                    str2 = canonicalHost;
                                    i = 1;
                                    z = 0;
                                }
                                i5 = delimiterOffset3 + 1;
                                c = ';';
                                c2 = '=';
                                z4 = z4;
                                z = z;
                            } else {
                                if (j3 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j3 != -1) {
                                    long j4 = currentTimeMillis + (j3 <= 9223372036854775L ? j3 * 1000 : Long.MAX_VALUE);
                                    if (j4 >= currentTimeMillis && j4 <= 253402300799999L) {
                                        j = j4;
                                    }
                                } else {
                                    j = j2;
                                }
                                String str4 = url.host;
                                if (str2 == null) {
                                    str2 = str4;
                                } else if (!Intrinsics.areEqual(str4, str2) && (!StringsKt__StringsJVMKt.endsWith(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || Util.VERIFY_AS_IP_ADDRESS.matches(str4))) {
                                    i2 = 0;
                                }
                                if (str4.length() == str2.length() || PublicSuffixDatabase.instance.getEffectiveTldPlusOne(str2) != null) {
                                    String str5 = "/";
                                    String str6 = str3;
                                    i2 = 0;
                                    if (str6 == null || !StringsKt__StringsJVMKt.startsWith(str6, "/", false)) {
                                        String encodedPath = url.encodedPath();
                                        int lastIndexOf$default = StringsKt.lastIndexOf$default(encodedPath, '/', 0, 6);
                                        if (lastIndexOf$default != 0) {
                                            str5 = encodedPath.substring(0, lastIndexOf$default);
                                            Intrinsics.checkNotNullExpressionValue(str5, "this as java.lang.String…ing(startIndex, endIndex)");
                                        }
                                        str = str5;
                                    } else {
                                        str = str6;
                                    }
                                    cookie = new Cookie(trimSubstring, trimSubstring2, j, str2, str, z2, z3, z4, z);
                                }
                            }
                        }
                    }
                }
                cookie = null;
                i2 = 0;
                if (cookie != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(cookie);
                }
                i = 1;
            }
            cookie = null;
            if (cookie != null) {
            }
            i = 1;
        }
        if (arrayList2 != null) {
            list2 = Collections.unmodifiableList(arrayList2);
            Intrinsics.checkNotNullExpressionValue(list2, "{\n        Collections.un…ableList(cookies)\n      }");
        }
        list2.isEmpty();
    }
}
