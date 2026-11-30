package okhttp3.internal.tls;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class OkHostnameVerifier implements HostnameVerifier {
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

    public static List getSubjectAltNames(X509Certificate x509Certificate, int i) {
        Object obj;
        EmptyList emptyList = EmptyList.INSTANCE;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return emptyList;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && Intrinsics.areEqual(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return emptyList;
        }
    }

    public static boolean isAscii(String str) {
        int i;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(length2, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(length2, "endIndex > string.length: ", " > ");
            m16m.append(str.length());
            throw new IllegalArgumentException(m16m.toString().toString());
        }
        long j = 0;
        int i2 = 0;
        while (i2 < length2) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                j++;
            } else {
                if (charAt < 2048) {
                    i = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i = 3;
                } else {
                    int i3 = i2 + 1;
                    char charAt2 = i3 < length2 ? str.charAt(i3) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j++;
                        i2 = i3;
                    } else {
                        j += 4;
                        i2 += 2;
                    }
                }
                j += i;
            }
            i2++;
        }
        return length == ((int) j);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(session, "session");
        if (!isAscii(host)) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return verify(host, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:1: B:23:0x0065->B:54:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean verify(String host, X509Certificate x509Certificate) {
        boolean z;
        int length;
        Intrinsics.checkNotNullParameter(host, "host");
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        if (Util.VERIFY_AS_IP_ADDRESS.matches(host)) {
            String canonicalHost = DurationKt.toCanonicalHost(host);
            List subjectAltNames = getSubjectAltNames(x509Certificate, 7);
            if (!subjectAltNames.isEmpty()) {
                Iterator it = subjectAltNames.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(canonicalHost, DurationKt.toCanonicalHost((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (isAscii(host)) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                host = host.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(host, "this as java.lang.String).toLowerCase(locale)");
            }
            List<String> subjectAltNames2 = getSubjectAltNames(x509Certificate, 2);
            if (!subjectAltNames2.isEmpty()) {
                for (String str : subjectAltNames2) {
                    if (host.length() != 0 && !StringsKt__StringsJVMKt.startsWith(host, ".", false) && !StringsKt__StringsJVMKt.endsWith(host, "..", false) && str != null && str.length() != 0 && !StringsKt__StringsJVMKt.startsWith(str, ".", false) && !StringsKt__StringsJVMKt.endsWith(str, "..", false)) {
                        String concat = !StringsKt__StringsJVMKt.endsWith(host, ".", false) ? host.concat(".") : host;
                        if (!StringsKt__StringsJVMKt.endsWith(str, ".", false)) {
                            str = str.concat(".");
                        }
                        if (isAscii(str)) {
                            Locale US2 = Locale.US;
                            Intrinsics.checkNotNullExpressionValue(US2, "US");
                            str = str.toLowerCase(US2);
                            Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if (!StringsKt.contains(str, "*", false)) {
                            z = Intrinsics.areEqual(concat, str);
                        } else if (StringsKt__StringsJVMKt.startsWith(str, "*.", false) && StringsKt.indexOf$default((CharSequence) str, '*', 1, false, 4) == -1 && concat.length() >= str.length() && !"*.".equals(str)) {
                            String substring = str.substring(1);
                            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                            if (StringsKt__StringsJVMKt.endsWith(concat, substring, false) && ((length = concat.length() - substring.length()) <= 0 || StringsKt.lastIndexOf$default(concat, '.', length - 1, 4) == -1)) {
                                z = true;
                            }
                        }
                        if (!z) {
                            return true;
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                }
            }
        }
        return false;
    }
}
