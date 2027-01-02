package okhttp3;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator {
    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return -1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        String a = (String) obj;
        String b = (String) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        int min = Math.min(a.length(), b.length());
        int i = 4;
        while (true) {
            if (i < min) {
                char charAt = a.charAt(i);
                char charAt2 = b.charAt(i);
                if (charAt == charAt2) {
                    i++;
                } else if (Intrinsics.compare(charAt, charAt2) >= 0) {
                    return 1;
                }
            } else {
                int length = a.length();
                int length2 = b.length();
                if (length == length2) {
                    return 0;
                }
                if (length >= length2) {
                    return 1;
                }
            }
        }
    }
}
