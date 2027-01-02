package androidx.compose.material3.pulltorefresh;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class PullToRefreshStateImpl$Companion$Saver$1 extends Lambda implements Function2 {
    public static final PullToRefreshStateImpl$Companion$Saver$1 INSTANCE = new PullToRefreshStateImpl$Companion$Saver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return (Float) ((PullToRefreshStateImpl) obj2).anim.getValue();
    }
}
