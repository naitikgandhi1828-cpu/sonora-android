package okhttp3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Collections;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Buffer;

/* loaded from: classes.dex */
public final class HttpUrl {
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String fragment;
    public final String host;
    public final boolean isHttps;
    public final String password;
    public final int port;
    public final ArrayList queryNamesAndValues;
    public final String scheme;
    public final String url;
    public final String username;

    public final class Builder {
        public String encodedFragment;
        public final ArrayList encodedPathSegments;
        public ArrayList encodedQueryNamesAndValues;
        public String host;
        public String scheme;
        public String encodedUsername = "";
        public String encodedPassword = "";
        public int port = -1;

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }

        public final void addQueryParameter(String str, String str2) {
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            ArrayList arrayList = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(Companion.canonicalize$okhttp$default(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219));
            ArrayList arrayList2 = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(str2 != null ? Companion.canonicalize$okhttp$default(str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219) : null);
        }

        public final HttpUrl build() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String percentDecode$okhttp$default = Companion.percentDecode$okhttp$default(this.encodedUsername, 0, 0, false, 7);
            String percentDecode$okhttp$default2 = Companion.percentDecode$okhttp$default(this.encodedPassword, 0, 0, false, 7);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int effectivePort = effectivePort();
            ArrayList arrayList2 = this.encodedPathSegments;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Companion.percentDecode$okhttp$default((String) it.next(), 0, 0, false, 7));
            }
            ArrayList<String> arrayList4 = this.encodedQueryNamesAndValues;
            if (arrayList4 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                for (String str3 : arrayList4) {
                    arrayList.add(str3 != null ? Companion.percentDecode$okhttp$default(str3, 0, 0, true, 3) : null);
                }
            } else {
                arrayList = null;
            }
            String str4 = this.encodedFragment;
            return new HttpUrl(str, percentDecode$okhttp$default, percentDecode$okhttp$default2, str2, effectivePort, arrayList3, arrayList, str4 != null ? Companion.percentDecode$okhttp$default(str4, 0, 0, false, 7) : null, toString());
        }

        public final int effectivePort() {
            int i;
            int i2 = this.port;
            if (i2 != -1) {
                return i2;
            }
            String str = this.scheme;
            Intrinsics.checkNotNull(str);
            if (str.equals("http")) {
                i = 80;
            } else {
                if (!str.equals("https")) {
                    return -1;
                }
                i = 443;
            }
            return i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:153:0x028b, code lost:
        
            if (r1 < 65536) goto L126;
         */
        /* JADX WARN: Code restructure failed: missing block: B:225:0x0079, code lost:
        
            if (r7 == ':') goto L38;
         */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x025d  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x02f0  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x0424  */
        /* JADX WARN: Removed duplicated region for block: B:167:0x02c0  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0254 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:181:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x02fe  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x03d5 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x03cf A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x014a  */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void parse$okhttp(HttpUrl httpUrl, String str) {
            int i;
            int i2;
            int i3;
            char c;
            char c2;
            int i4;
            int delimiterOffset;
            char charAt;
            ArrayList arrayList;
            int i5;
            int i6;
            int i7;
            int i8;
            String str2;
            boolean z;
            int i9;
            int i10;
            int i11;
            String str3;
            String str4;
            String str5;
            ArrayList arrayList2;
            int i12;
            int i13;
            int delimiterOffset2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            char charAt2;
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            int indexOfFirstNonAsciiWhitespace = Util.indexOfFirstNonAsciiWhitespace(0, str.length(), str);
            int indexOfLastNonAsciiWhitespace = Util.indexOfLastNonAsciiWhitespace(indexOfFirstNonAsciiWhitespace, str.length(), str);
            char c3 = 65535;
            if (indexOfLastNonAsciiWhitespace - indexOfFirstNonAsciiWhitespace >= 2) {
                char charAt3 = str.charAt(indexOfFirstNonAsciiWhitespace);
                char c4 = 'a';
                if ((Intrinsics.compare(charAt3, 97) >= 0 && Intrinsics.compare(charAt3, 122) <= 0) || (Intrinsics.compare(charAt3, 65) >= 0 && Intrinsics.compare(charAt3, 90) <= 0)) {
                    i = indexOfFirstNonAsciiWhitespace + 1;
                    while (true) {
                        if (i >= indexOfLastNonAsciiWhitespace) {
                            break;
                        }
                        char charAt4 = str.charAt(i);
                        if ((c4 <= charAt4 && charAt4 < '{') || (('A' <= charAt4 && charAt4 < '[') || (('0' <= charAt4 && charAt4 < ':') || charAt4 == '+' || charAt4 == '-' || charAt4 == '.'))) {
                            i++;
                            c4 = 'a';
                        }
                    }
                    String str6 = "http";
                    String str7 = "https";
                    String str8 = "this as java.lang.String…ing(startIndex, endIndex)";
                    if (i == -1) {
                        if (StringsKt__StringsJVMKt.startsWith(indexOfFirstNonAsciiWhitespace, str, "https:", true)) {
                            this.scheme = "https";
                            indexOfFirstNonAsciiWhitespace += 6;
                        } else {
                            if (!StringsKt__StringsJVMKt.startsWith(indexOfFirstNonAsciiWhitespace, str, "http:", true)) {
                                StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                                String substring = str.substring(0, i);
                                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                sb.append(substring);
                                sb.append('\'');
                                throw new IllegalArgumentException(sb.toString());
                            }
                            this.scheme = "http";
                            indexOfFirstNonAsciiWhitespace += 5;
                        }
                    } else {
                        if (httpUrl == null) {
                            throw new IllegalArgumentException(ErrorCode$EnumUnboxingLocalUtility.m("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? StringsKt.take(str, 6).concat("...") : str));
                        }
                        this.scheme = httpUrl.scheme;
                    }
                    i2 = indexOfFirstNonAsciiWhitespace;
                    i3 = 0;
                    while (true) {
                        c = '/';
                        c2 = '\\';
                        if (i2 >= indexOfLastNonAsciiWhitespace || !((charAt2 = str.charAt(i2)) == '\\' || charAt2 == '/')) {
                            break;
                        }
                        i3++;
                        i2++;
                    }
                    ArrayList arrayList5 = this.encodedPathSegments;
                    char c5 = '#';
                    if (i3 < 2 && httpUrl != null) {
                        if (Intrinsics.areEqual(httpUrl.scheme, this.scheme)) {
                            this.encodedUsername = httpUrl.encodedUsername();
                            this.encodedPassword = httpUrl.encodedPassword();
                            this.host = httpUrl.host;
                            this.port = httpUrl.port;
                            arrayList5.clear();
                            arrayList5.addAll(httpUrl.encodedPathSegments());
                            if (indexOfFirstNonAsciiWhitespace == indexOfLastNonAsciiWhitespace || str.charAt(indexOfFirstNonAsciiWhitespace) == '#') {
                                String encodedQuery = httpUrl.encodedQuery();
                                this.encodedQueryNamesAndValues = encodedQuery != null ? Companion.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(encodedQuery, 0, 0, " \"'<>#", true, false, true, false, null, 211)) : null;
                            }
                            arrayList = arrayList5;
                            i5 = indexOfLastNonAsciiWhitespace;
                            z = false;
                            i13 = i5;
                            delimiterOffset2 = Util.delimiterOffset(indexOfFirstNonAsciiWhitespace, i13, str, "?#");
                            if (indexOfFirstNonAsciiWhitespace != delimiterOffset2) {
                                char charAt5 = str.charAt(indexOfFirstNonAsciiWhitespace);
                                if (charAt5 == '/' || charAt5 == '\\') {
                                    arrayList3 = arrayList;
                                    arrayList3.clear();
                                    arrayList3.add("");
                                    indexOfFirstNonAsciiWhitespace++;
                                } else {
                                    arrayList3 = arrayList;
                                    arrayList3.set(arrayList.size() - 1, "");
                                }
                                int i14 = indexOfFirstNonAsciiWhitespace;
                                while (i14 < delimiterOffset2) {
                                    int delimiterOffset3 = Util.delimiterOffset(i14, delimiterOffset2, str, "/\\");
                                    boolean z2 = delimiterOffset3 < delimiterOffset2 ? true : z;
                                    ArrayList arrayList6 = arrayList3;
                                    String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(str, i14, delimiterOffset3, " \"<>^`{}|/\\?#", true, false, false, false, null, 240);
                                    if (canonicalize$okhttp$default.equals(".") || canonicalize$okhttp$default.equalsIgnoreCase("%2e")) {
                                        arrayList4 = arrayList6;
                                    } else if (canonicalize$okhttp$default.equals("..") || canonicalize$okhttp$default.equalsIgnoreCase("%2e.") || canonicalize$okhttp$default.equalsIgnoreCase(".%2e") || canonicalize$okhttp$default.equalsIgnoreCase("%2e%2e")) {
                                        arrayList4 = arrayList6;
                                        if (((String) arrayList4.remove(arrayList4.size() - 1)).length() != 0 || arrayList4.isEmpty()) {
                                            arrayList4.add("");
                                        } else {
                                            arrayList4.set(arrayList4.size() - 1, "");
                                        }
                                        if (z2) {
                                            arrayList3 = arrayList4;
                                            i14 = delimiterOffset3;
                                        } else {
                                            i14 = delimiterOffset3 + 1;
                                            arrayList3 = arrayList4;
                                        }
                                    } else {
                                        arrayList4 = arrayList6;
                                        if (((CharSequence) arrayList4.get(arrayList6.size() - 1)).length() == 0) {
                                            arrayList4.set(arrayList4.size() - 1, canonicalize$okhttp$default);
                                        } else {
                                            arrayList4.add(canonicalize$okhttp$default);
                                        }
                                        if (z2) {
                                            arrayList4.add("");
                                        }
                                    }
                                    if (z2) {
                                    }
                                }
                            }
                            if (delimiterOffset2 < i13 && str.charAt(delimiterOffset2) == '?') {
                                int delimiterOffset4 = Util.delimiterOffset(str, '#', delimiterOffset2, i13);
                                this.encodedQueryNamesAndValues = Companion.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(str, delimiterOffset2 + 1, delimiterOffset4, " \"'<>#", true, false, true, false, null, 208));
                                delimiterOffset2 = delimiterOffset4;
                            }
                            if (delimiterOffset2 < i13 || str.charAt(delimiterOffset2) != '#') {
                                return;
                            }
                            this.encodedFragment = Companion.canonicalize$okhttp$default(str, delimiterOffset2 + 1, i13, "", true, false, false, true, null, 176);
                            return;
                        }
                    }
                    i4 = indexOfFirstNonAsciiWhitespace + i3;
                    boolean z3 = false;
                    boolean z4 = false;
                    while (true) {
                        delimiterOffset = Util.delimiterOffset(i4, indexOfLastNonAsciiWhitespace, str, "@/\\?#");
                        charAt = delimiterOffset == indexOfLastNonAsciiWhitespace ? str.charAt(delimiterOffset) : c3;
                        if (charAt == c3 || charAt == c5 || charAt == c || charAt == c2 || charAt == '?') {
                            break;
                        }
                        if (charAt == '@') {
                            if (z3) {
                                i11 = delimiterOffset;
                                str3 = str8;
                                str4 = str7;
                                str5 = str6;
                                arrayList2 = arrayList5;
                                i12 = indexOfLastNonAsciiWhitespace;
                                this.encodedPassword += "%40" + Companion.canonicalize$okhttp$default(str, i4, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                            } else {
                                int delimiterOffset5 = Util.delimiterOffset(str, ':', i4, delimiterOffset);
                                i11 = delimiterOffset;
                                str3 = str8;
                                str4 = str7;
                                str5 = str6;
                                arrayList2 = arrayList5;
                                i12 = indexOfLastNonAsciiWhitespace;
                                String canonicalize$okhttp$default2 = Companion.canonicalize$okhttp$default(str, i4, delimiterOffset5, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                                if (z4) {
                                    canonicalize$okhttp$default2 = this.encodedUsername + "%40" + canonicalize$okhttp$default2;
                                }
                                this.encodedUsername = canonicalize$okhttp$default2;
                                if (delimiterOffset5 != i11) {
                                    this.encodedPassword = Companion.canonicalize$okhttp$default(str, delimiterOffset5 + 1, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                                    z3 = true;
                                }
                                z4 = true;
                            }
                            i4 = i11 + 1;
                            arrayList5 = arrayList2;
                            indexOfLastNonAsciiWhitespace = i12;
                            str8 = str3;
                            str7 = str4;
                            str6 = str5;
                            c = '/';
                            c5 = '#';
                            c2 = '\\';
                            c3 = 65535;
                        }
                    }
                    String str9 = str8;
                    String str10 = str7;
                    String str11 = str6;
                    arrayList = arrayList5;
                    i5 = indexOfLastNonAsciiWhitespace;
                    i6 = i4;
                    while (true) {
                        if (i6 >= delimiterOffset) {
                            i7 = delimiterOffset;
                            break;
                        }
                        char charAt6 = str.charAt(i6);
                        if (charAt6 == '[') {
                            do {
                                i6++;
                                if (i6 >= delimiterOffset) {
                                    break;
                                }
                            } while (str.charAt(i6) != ']');
                            i10 = 1;
                        } else {
                            if (charAt6 == ':') {
                                i7 = i6;
                                break;
                            }
                            i10 = 1;
                        }
                        i6 += i10;
                    }
                    i8 = i7 + 1;
                    if (i8 >= delimiterOffset) {
                        this.host = DurationKt.toCanonicalHost(Companion.percentDecode$okhttp$default(str, i4, i7, false, 4));
                        int i15 = i4;
                        try {
                            i9 = Integer.parseInt(Companion.canonicalize$okhttp$default(str, i8, delimiterOffset, "", false, false, false, false, null, 248));
                            if (1 <= i9) {
                            }
                        } catch (NumberFormatException unused) {
                        }
                        i9 = -1;
                        this.port = i9;
                        if (i9 == -1) {
                            StringBuilder sb2 = new StringBuilder("Invalid URL port: \"");
                            String substring2 = str.substring(i8, delimiterOffset);
                            Intrinsics.checkNotNullExpressionValue(substring2, str9);
                            sb2.append(substring2);
                            sb2.append('\"');
                            throw new IllegalArgumentException(sb2.toString().toString());
                        }
                        str2 = str9;
                        i4 = i15;
                        z = false;
                    } else {
                        str2 = str9;
                        z = false;
                        this.host = DurationKt.toCanonicalHost(Companion.percentDecode$okhttp$default(str, i4, i7, false, 4));
                        String str12 = this.scheme;
                        Intrinsics.checkNotNull(str12);
                        this.port = str12.equals(str11) ? 80 : str12.equals(str10) ? 443 : -1;
                    }
                    if (this.host != null) {
                        StringBuilder sb3 = new StringBuilder("Invalid URL host: \"");
                        String substring3 = str.substring(i4, i7);
                        Intrinsics.checkNotNullExpressionValue(substring3, str2);
                        sb3.append(substring3);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    indexOfFirstNonAsciiWhitespace = delimiterOffset;
                    i13 = i5;
                    delimiterOffset2 = Util.delimiterOffset(indexOfFirstNonAsciiWhitespace, i13, str, "?#");
                    if (indexOfFirstNonAsciiWhitespace != delimiterOffset2) {
                    }
                    if (delimiterOffset2 < i13) {
                        int delimiterOffset42 = Util.delimiterOffset(str, '#', delimiterOffset2, i13);
                        this.encodedQueryNamesAndValues = Companion.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(str, delimiterOffset2 + 1, delimiterOffset42, " \"'<>#", true, false, true, false, null, 208));
                        delimiterOffset2 = delimiterOffset42;
                    }
                    if (delimiterOffset2 < i13) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            i = -1;
            String str62 = "http";
            String str72 = "https";
            String str82 = "this as java.lang.String…ing(startIndex, endIndex)";
            if (i == -1) {
            }
            i2 = indexOfFirstNonAsciiWhitespace;
            i3 = 0;
            while (true) {
                c = '/';
                c2 = '\\';
                if (i2 >= indexOfLastNonAsciiWhitespace) {
                    break;
                } else {
                    break;
                }
                i3++;
                i2++;
            }
            ArrayList arrayList52 = this.encodedPathSegments;
            char c52 = '#';
            if (i3 < 2) {
                if (Intrinsics.areEqual(httpUrl.scheme, this.scheme)) {
                }
            }
            i4 = indexOfFirstNonAsciiWhitespace + i3;
            boolean z32 = false;
            boolean z42 = false;
            while (true) {
                delimiterOffset = Util.delimiterOffset(i4, indexOfLastNonAsciiWhitespace, str, "@/\\?#");
                if (delimiterOffset == indexOfLastNonAsciiWhitespace) {
                }
                if (charAt == c3) {
                    break;
                } else {
                    break;
                }
            }
            String str92 = str82;
            String str102 = str72;
            String str112 = str62;
            arrayList = arrayList52;
            i5 = indexOfLastNonAsciiWhitespace;
            i6 = i4;
            while (true) {
                if (i6 >= delimiterOffset) {
                }
                i6 += i10;
            }
            i8 = i7 + 1;
            if (i8 >= delimiterOffset) {
            }
            if (this.host != null) {
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
        
            if (r1 != r3) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
                sb.append(this.encodedUsername);
                if (this.encodedPassword.length() > 0) {
                    sb.append(':');
                    sb.append(this.encodedPassword);
                }
                sb.append('@');
            }
            String str2 = this.host;
            if (str2 != null) {
                if (StringsKt.contains$default(str2, ':')) {
                    sb.append('[');
                    sb.append(this.host);
                    sb.append(']');
                } else {
                    sb.append(this.host);
                }
            }
            int i = -1;
            if (this.port != -1 || this.scheme != null) {
                int effectivePort = effectivePort();
                String str3 = this.scheme;
                if (str3 != null) {
                    if (str3.equals("http")) {
                        i = 80;
                    } else if (str3.equals("https")) {
                        i = 443;
                    }
                }
                sb.append(':');
                sb.append(effectivePort);
            }
            ArrayList arrayList = this.encodedPathSegments;
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append('/');
                sb.append((String) arrayList.get(i2));
            }
            if (this.encodedQueryNamesAndValues != null) {
                sb.append('?');
                ArrayList arrayList2 = this.encodedQueryNamesAndValues;
                Intrinsics.checkNotNull(arrayList2);
                Companion.toQueryString$okhttp(arrayList2, sb);
            }
            if (this.encodedFragment != null) {
                sb.append('#');
                sb.append(this.encodedFragment);
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
    }

    public final class Companion implements Dns {
        public static final Companion NONE = new Companion();
        public static final Companion NO_COOKIES = new Companion();

        public static final CipherSuite access$init(Companion companion, String str) {
            CipherSuite cipherSuite = new CipherSuite(str);
            CipherSuite.INSTANCES.put(str, cipherSuite);
            return cipherSuite;
        }

        public static String canonicalize$okhttp$default(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3) {
            int i4 = (i3 & 1) != 0 ? 0 : i;
            int length = (i3 & 2) != 0 ? str.length() : i2;
            boolean z5 = (i3 & 8) != 0 ? false : z;
            boolean z6 = (i3 & 16) != 0 ? false : z2;
            boolean z7 = (i3 & 32) != 0 ? false : z3;
            boolean z8 = (i3 & 64) != 0 ? false : z4;
            int i5 = 128;
            Charset charset2 = (i3 & 128) != 0 ? null : charset;
            Intrinsics.checkNotNullParameter(str, "<this>");
            int i6 = i4;
            while (i6 < length) {
                int codePointAt = str.codePointAt(i6);
                int i7 = 32;
                int i8 = 127;
                if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= i5 && !z8) || StringsKt.contains$default(str2, (char) codePointAt) || ((codePointAt == 37 && (!z5 || (z6 && !isPercentEncoded(i6, length, str)))) || (codePointAt == 43 && z7)))) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(i4, i6, str);
                    Buffer buffer2 = null;
                    while (i6 < length) {
                        int codePointAt2 = str.codePointAt(i6);
                        if (!z5 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                            if (codePointAt2 == 43 && z7) {
                                buffer.m759writeUtf8(z5 ? "+" : "%2B");
                            } else {
                                if (codePointAt2 >= i7 && codePointAt2 != i8) {
                                    if ((codePointAt2 < 128 || z8) && !StringsKt.contains$default(str2, (char) codePointAt2) && (codePointAt2 != 37 || (z5 && (!z6 || isPercentEncoded(i6, length, str))))) {
                                        buffer.writeUtf8CodePoint(codePointAt2);
                                        i6 += Character.charCount(codePointAt2);
                                        i8 = 127;
                                        i7 = 32;
                                    }
                                }
                                if (buffer2 == null) {
                                    buffer2 = new Buffer();
                                }
                                if (charset2 == null || charset2.equals(StandardCharsets.UTF_8)) {
                                    buffer2.writeUtf8CodePoint(codePointAt2);
                                } else {
                                    int charCount = Character.charCount(codePointAt2) + i6;
                                    if (i6 < 0) {
                                        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("beginIndex < 0: ", i6).toString());
                                    }
                                    if (charCount < i6) {
                                        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(charCount, i6, "endIndex < beginIndex: ", " < ").toString());
                                    }
                                    if (charCount > str.length()) {
                                        StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(charCount, "endIndex > string.length: ", " > ");
                                        m16m.append(str.length());
                                        throw new IllegalArgumentException(m16m.toString().toString());
                                    }
                                    if (charset2.equals(Charsets.UTF_8)) {
                                        buffer2.writeUtf8(i6, charCount, str);
                                    } else {
                                        String substring = str.substring(i6, charCount);
                                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                                        byte[] bytes = substring.getBytes(charset2);
                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                        buffer2.write(bytes, 0, bytes.length);
                                    }
                                }
                                while (!buffer2.exhausted()) {
                                    byte readByte = buffer2.readByte();
                                    buffer.m758writeByte(37);
                                    char[] cArr = HttpUrl.HEX_DIGITS;
                                    buffer.m758writeByte((int) cArr[((readByte & 255) >> 4) & 15]);
                                    buffer.m758writeByte((int) cArr[readByte & 15]);
                                }
                                i6 += Character.charCount(codePointAt2);
                                i8 = 127;
                                i7 = 32;
                            }
                        }
                        i6 += Character.charCount(codePointAt2);
                        i8 = 127;
                        i7 = 32;
                    }
                    return buffer.readString(buffer.size, Charsets.UTF_8);
                }
                i6 += Character.charCount(codePointAt);
                i5 = 128;
            }
            String substring2 = str.substring(i4, length);
            Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring2;
        }

        public static boolean isPercentEncoded(int i, int i2, String str) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && Util.parseHexDigit(str.charAt(i + 1)) != -1 && Util.parseHexDigit(str.charAt(i3)) != -1;
        }

        public static String percentDecode$okhttp$default(String str, int i, int i2, boolean z, int i3) {
            int i4;
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            Intrinsics.checkNotNullParameter(str, "<this>");
            int i5 = i;
            while (i5 < i2) {
                char charAt = str.charAt(i5);
                if (charAt == '%' || (charAt == '+' && z)) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(i, i5, str);
                    while (i5 < i2) {
                        int codePointAt = str.codePointAt(i5);
                        if (codePointAt != 37 || (i4 = i5 + 2) >= i2) {
                            if (codePointAt == 43 && z) {
                                buffer.m758writeByte(32);
                                i5++;
                            }
                            buffer.writeUtf8CodePoint(codePointAt);
                            i5 += Character.charCount(codePointAt);
                        } else {
                            int parseHexDigit = Util.parseHexDigit(str.charAt(i5 + 1));
                            int parseHexDigit2 = Util.parseHexDigit(str.charAt(i4));
                            if (parseHexDigit != -1 && parseHexDigit2 != -1) {
                                buffer.m758writeByte((parseHexDigit << 4) + parseHexDigit2);
                                i5 = Character.charCount(codePointAt) + i4;
                            }
                            buffer.writeUtf8CodePoint(codePointAt);
                            i5 += Character.charCount(codePointAt);
                        }
                    }
                    return buffer.readString(buffer.size, Charsets.UTF_8);
                }
                i5++;
            }
            String substring = str.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public static ArrayList toQueryNamesAndValues$okhttp(String str) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '&', i, false, 4);
                if (indexOf$default == -1) {
                    indexOf$default = str.length();
                }
                int indexOf$default2 = StringsKt.indexOf$default((CharSequence) str, '=', i, false, 4);
                if (indexOf$default2 == -1 || indexOf$default2 > indexOf$default) {
                    String substring = str.substring(i, indexOf$default);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    arrayList.add(null);
                } else {
                    String substring2 = str.substring(i, indexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    String substring3 = str.substring(indexOf$default2 + 1, indexOf$default);
                    Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring3);
                }
                i = indexOf$default + 1;
            }
            return arrayList;
        }

        public static void toQueryString$okhttp(ArrayList arrayList, StringBuilder sb) {
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            IntProgression step = Collections.step(Collections.until(0, arrayList.size()), 2);
            int i = step.first;
            int i2 = step.last;
            int i3 = step.step;
            if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
                return;
            }
            while (true) {
                String str = (String) arrayList.get(i);
                String str2 = (String) arrayList.get(i + 1);
                if (i > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (i == i2) {
                    return;
                } else {
                    i += i3;
                }
            }
        }

        public synchronized CipherSuite forJavaName(String javaName) {
            CipherSuite cipherSuite;
            String str;
            try {
                Intrinsics.checkNotNullParameter(javaName, "javaName");
                LinkedHashMap linkedHashMap = CipherSuite.INSTANCES;
                cipherSuite = (CipherSuite) linkedHashMap.get(javaName);
                if (cipherSuite == null) {
                    if (StringsKt__StringsJVMKt.startsWith(javaName, "TLS_", false)) {
                        String substring = javaName.substring(4);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                        str = "SSL_".concat(substring);
                    } else if (StringsKt__StringsJVMKt.startsWith(javaName, "SSL_", false)) {
                        String substring2 = javaName.substring(4);
                        Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                        str = "TLS_".concat(substring2);
                    } else {
                        str = javaName;
                    }
                    cipherSuite = (CipherSuite) linkedHashMap.get(str);
                    if (cipherSuite == null) {
                        cipherSuite = new CipherSuite(javaName);
                    }
                    linkedHashMap.put(javaName, cipherSuite);
                }
            } catch (Throwable th) {
                throw th;
            }
            return cipherSuite;
        }

        @Override // okhttp3.Dns
        public List lookup(String hostname) {
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            try {
                InetAddress[] allByName = InetAddress.getAllByName(hostname);
                Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(hostname)");
                return ArraysKt.toList(allByName);
            } catch (NullPointerException e) {
                UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostname));
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
        }
    }

    public HttpUrl(String scheme, String str, String str2, String host, int i, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(host, "host");
        this.scheme = scheme;
        this.username = str;
        this.password = str2;
        this.host = host;
        this.port = i;
        this.queryNamesAndValues = arrayList2;
        this.fragment = str3;
        this.url = str4;
        this.isHttps = scheme.equals("https");
    }

    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String substring = str.substring(StringsKt.indexOf$default((CharSequence) str, ':', length, false, 4) + 1, StringsKt.indexOf$default((CharSequence) str, '@', 0, false, 6));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String encodedPath() {
        int length = this.scheme.length() + 3;
        String str = this.url;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '/', length, false, 4);
        String substring = str.substring(indexOf$default, Util.delimiterOffset(indexOf$default, str.length(), str, "?#"));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final ArrayList encodedPathSegments() {
        int length = this.scheme.length() + 3;
        String str = this.url;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '/', length, false, 4);
        int delimiterOffset = Util.delimiterOffset(indexOf$default, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf$default < delimiterOffset) {
            int i = indexOf$default + 1;
            int delimiterOffset2 = Util.delimiterOffset(str, '/', i, delimiterOffset);
            String substring = str.substring(i, delimiterOffset2);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            indexOf$default = delimiterOffset2;
        }
        return arrayList;
    }

    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        String str = this.url;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '?', 0, false, 6) + 1;
        String substring = str.substring(indexOf$default, Util.delimiterOffset(str, '#', indexOf$default, str.length()));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String substring = str.substring(length, Util.delimiterOffset(length, str.length(), str, ":@"));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && Intrinsics.areEqual(((HttpUrl) obj).url, this.url);
    }

    public final int hashCode() {
        return this.url.hashCode();
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        String scheme = this.scheme;
        builder.scheme = scheme;
        builder.encodedUsername = encodedUsername();
        builder.encodedPassword = encodedPassword();
        builder.host = this.host;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        int i = scheme.equals("http") ? 80 : scheme.equals("https") ? 443 : -1;
        int i2 = this.port;
        builder.port = i2 != i ? i2 : -1;
        ArrayList arrayList = builder.encodedPathSegments;
        arrayList.clear();
        arrayList.addAll(encodedPathSegments());
        String encodedQuery = encodedQuery();
        String str = null;
        builder.encodedQueryNamesAndValues = encodedQuery != null ? Companion.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(encodedQuery, 0, 0, " \"'<>#", true, false, true, false, null, 211)) : null;
        if (this.fragment != null) {
            String str2 = this.url;
            str = str2.substring(StringsKt.indexOf$default((CharSequence) str2, '#', 0, false, 6) + 1);
            Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).substring(startIndex)");
        }
        builder.encodedFragment = str;
        return builder;
    }

    public final String redact() {
        Builder builder;
        try {
            builder = new Builder();
            builder.parse$okhttp(this, "/...");
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        Intrinsics.checkNotNull(builder);
        builder.encodedUsername = Companion.canonicalize$okhttp$default("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        builder.encodedPassword = Companion.canonicalize$okhttp$default("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        return builder.build().url;
    }

    public final String toString() {
        return this.url;
    }

    public final URI uri() {
        String str;
        Builder newBuilder = newBuilder();
        String str2 = newBuilder.host;
        if (str2 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
            str = compile.matcher(str2).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(str, "replaceAll(...)");
        } else {
            str = null;
        }
        newBuilder.host = str;
        ArrayList arrayList = newBuilder.encodedPathSegments;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, Companion.canonicalize$okhttp$default((String) arrayList.get(i), 0, 0, "[]", true, true, false, false, null, 227));
        }
        ArrayList arrayList2 = newBuilder.encodedQueryNamesAndValues;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str3 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str3 != null ? Companion.canonicalize$okhttp$default(str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195) : null);
            }
        }
        String str4 = newBuilder.encodedFragment;
        newBuilder.encodedFragment = str4 != null ? Companion.canonicalize$okhttp$default(str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163) : null;
        String builder = newBuilder.toString();
        try {
            return new URI(builder);
        } catch (URISyntaxException e) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                Intrinsics.checkNotNullExpressionValue(compile2, "compile(...)");
                String replaceAll = compile2.matcher(builder).replaceAll("");
                Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
                URI create = URI.create(replaceAll);
                Intrinsics.checkNotNullExpressionValue(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }
}
