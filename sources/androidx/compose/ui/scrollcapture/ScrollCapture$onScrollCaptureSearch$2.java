package androidx.compose.ui.scrollcapture;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ScrollCapture$onScrollCaptureSearch$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final ScrollCapture$onScrollCaptureSearch$2 INSTANCE$1 = new ScrollCapture$onScrollCaptureSearch$2(1, 1);
    public static final ScrollCapture$onScrollCaptureSearch$2 INSTANCE = new ScrollCapture$onScrollCaptureSearch$2(1, 0);
    public static final ScrollCapture$onScrollCaptureSearch$2 INSTANCE$2 = new ScrollCapture$onScrollCaptureSearch$2(1, 2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScrollCapture$onScrollCaptureSearch$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Integer.valueOf(((ScrollCaptureCandidate) obj).depth);
            case 1:
                ((Number) obj).longValue();
                return Unit.INSTANCE;
            default:
                return Integer.valueOf(((ScrollCaptureCandidate) obj).viewportBoundsInWindow.getHeight());
        }
    }
}
