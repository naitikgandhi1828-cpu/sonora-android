package androidx.compose.animation.core;

import androidx.compose.animation.EnterExitState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Transition$totalDurationNanos$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Transition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Transition$totalDurationNanos$2(Transition transition, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = transition;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Long.valueOf(this.this$0.calculateTotalDurationNanos());
            default:
                Transition transition = this.this$0;
                Object currentState = transition.getCurrentState();
                EnterExitState enterExitState = EnterExitState.PostExit;
                return Boolean.valueOf(currentState == enterExitState && transition.targetState$delegate.getValue() == enterExitState);
        }
    }
}
