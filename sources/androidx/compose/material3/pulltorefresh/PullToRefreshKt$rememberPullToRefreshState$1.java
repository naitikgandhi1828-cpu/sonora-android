package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class PullToRefreshKt$rememberPullToRefreshState$1 extends Lambda implements Function0 {
    public static final PullToRefreshKt$rememberPullToRefreshState$1 INSTANCE = new PullToRefreshKt$rememberPullToRefreshState$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new PullToRefreshStateImpl(new Animatable(Float.valueOf(0.0f), VectorConvertersKt.FloatToVector, null, 12));
    }
}
