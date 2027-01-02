package androidx.compose.runtime;

import android.os.Looper;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public abstract class ActualAndroid_androidKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long MainThreadId;

    static {
        long j;
        ResultKt.lazy(ComputedProvidableCompositionLocal$1.INSTANCE$1);
        try {
            j = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            j = -1;
        }
        MainThreadId = j;
    }
}
