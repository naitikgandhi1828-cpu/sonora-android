package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public abstract class LazyLayoutItemAnimationKt {
    public static final SpringSpec InterruptionSpec;

    static {
        Object obj = VisibilityThresholdsKt.visibilityThresholdMap;
        InterruptionSpec = AnimatableKt.spring$default(0.0f, 400.0f, new IntOffset(TsUtil.IntOffset(1, 1)), 1);
    }
}
