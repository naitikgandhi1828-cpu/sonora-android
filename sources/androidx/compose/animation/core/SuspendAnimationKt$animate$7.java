package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SuspendAnimationKt$animate$7 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AnimationState $this_animate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SuspendAnimationKt$animate$7(int i, AnimationState animationState) {
        super(0);
        this.$r8$classId = i;
        this.$this_animate = animationState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$this_animate.isRunning = false;
                return Unit.INSTANCE;
            case 1:
                this.$this_animate.isRunning = false;
                return Unit.INSTANCE;
            default:
                return new Offset(((Offset) this.$this_animate.value$delegate.getValue()).packedValue);
        }
    }
}
