package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class PrefetchScheduler_androidKt {
    public static final LazyLayoutKeyIndexMap.Empty RobolectricImpl;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        RobolectricImpl = lowerCase.equals("robolectric") ? new LazyLayoutKeyIndexMap.Empty() : null;
    }
}
