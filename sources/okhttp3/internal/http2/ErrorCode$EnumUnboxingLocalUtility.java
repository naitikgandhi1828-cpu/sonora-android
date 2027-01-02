package okhttp3.internal.http2;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.media3.common.util.Log;
import com.google.android.gms.internal.auth.zzez;
import com.google.android.gms.internal.auth.zzgh;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract /* synthetic */ class ErrorCode$EnumUnboxingLocalUtility {
    public static /* synthetic */ String getZba(int i) {
        if (i == 1) {
            return "account_selection_token";
        }
        if (i == 2) {
            return "account_selection_state";
        }
        throw null;
    }

    public static int m(double d, int i, int i2) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static String m$1(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ String stringValueOf(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "Idle" : "LookaheadLayingOut" : "LayingOut" : "LookaheadMeasuring" : "Measuring";
    }

    public static SolidColor m(ImageVector.Builder builder, ArrayList arrayList, SolidColor solidColor, long j) {
        ImageVector.Builder.m397addPathoIyEayM$default(builder, arrayList, solidColor);
        return new SolidColor(j);
    }

    public static Object m(int i, ComposerImpl composerImpl, boolean z) {
        composerImpl.end(z);
        composerImpl.startReplaceGroup(i);
        return composerImpl.rememberedValue();
    }

    public static String m(String str, int i) {
        return i + str;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void m(int i, int i2, int i3, int i4, int i5) {
        KeyEventType.Key(i);
        KeyEventType.Key(i2);
        KeyEventType.Key(i3);
        KeyEventType.Key(i4);
        KeyEventType.Key(i5);
    }

    public static void m(int i, String str, String str2) {
        Log.w(str2, str + i);
    }

    public static void m(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static /* synthetic */ void m(zzez zzezVar) {
        if (zzezVar != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void m(zzgh zzghVar) {
        if (zzghVar != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void m(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: m, reason: collision with other method in class */
    public static void m757m(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }

    public static /* synthetic */ void m(int i) {
        if (i != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        Intrinsics.sanitizeStackTrace(nullPointerException, Intrinsics.class.getName());
        throw nullPointerException;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m756m(String str, int i) {
        if (i == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = Intrinsics.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            Intrinsics.sanitizeStackTrace(nullPointerException, Intrinsics.class.getName());
            throw nullPointerException;
        }
    }
}
