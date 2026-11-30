package androidx.compose.foundation;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class IndicationKt$LocalIndication$1 extends Lambda implements Function0 {
    public static final IndicationKt$LocalIndication$1 INSTANCE = new IndicationKt$LocalIndication$1(0, 0);
    public static final IndicationKt$LocalIndication$1 INSTANCE$1 = new IndicationKt$LocalIndication$1(0, 1);
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IndicationKt$LocalIndication$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return DefaultDebugIndication.INSTANCE;
            default:
                return new OverscrollConfiguration();
        }
    }
}
