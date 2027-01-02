package androidx.compose.ui.focus;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FocusOwnerImpl$takeFocus$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $focusDirection;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FocusOwnerImpl$takeFocus$1(int i, int i2) {
        super(1);
        this.$r8$classId = i2;
        this.$focusDirection = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Boolean m268requestFocusMxy_nc0 = FocusTraversalKt.m268requestFocusMxy_nc0((FocusTargetNode) obj, this.$focusDirection);
                return Boolean.valueOf(m268requestFocusMxy_nc0 != null ? m268requestFocusMxy_nc0.booleanValue() : false);
            default:
                Boolean m268requestFocusMxy_nc02 = FocusTraversalKt.m268requestFocusMxy_nc0((FocusTargetNode) obj, this.$focusDirection);
                return Boolean.valueOf(m268requestFocusMxy_nc02 != null ? m268requestFocusMxy_nc02.booleanValue() : false);
        }
    }
}
