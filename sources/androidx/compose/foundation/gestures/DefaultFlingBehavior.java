package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.ui.MotionDurationScale;

/* loaded from: classes.dex */
public final class DefaultFlingBehavior {
    public DecayAnimationSpecImpl flingDecay;
    public final MotionDurationScale motionDurationScale = ScrollableKt.DefaultScrollMotionDurationScale;

    public DefaultFlingBehavior(DecayAnimationSpecImpl decayAnimationSpecImpl) {
        this.flingDecay = decayAnimationSpecImpl;
    }
}
