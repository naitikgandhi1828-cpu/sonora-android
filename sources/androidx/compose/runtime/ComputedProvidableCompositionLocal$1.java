package androidx.compose.runtime;

import android.os.Looper;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ComputedProvidableCompositionLocal$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final ComputedProvidableCompositionLocal$1 INSTANCE$1 = new ComputedProvidableCompositionLocal$1(0, 1);
    public static final ComputedProvidableCompositionLocal$1 INSTANCE = new ComputedProvidableCompositionLocal$1(0, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComputedProvidableCompositionLocal$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AnchoredGroupPath.composeRuntimeError("Unexpected call to default provider");
                throw null;
            default:
                return Looper.getMainLooper() != null ? DefaultChoreographerFrameClock.INSTANCE : SdkStubsFallbackFrameClock.INSTANCE;
        }
    }
}
