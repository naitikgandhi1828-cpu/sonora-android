package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.LazyListIntervalContent$item$3;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import com.google.common.base.Splitter;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public final class LazyGridIntervalContent extends LazyLayoutKt {
    public boolean hasCustomSpans;
    public final RealInterceptorChain spanLayoutProvider = new RealInterceptorChain(this);
    public final Splitter intervals = new Splitter(1, (byte) 0);

    public LazyGridIntervalContent(Function1 function1) {
        function1.invoke(this);
    }

    public static void item$default(LazyGridIntervalContent lazyGridIntervalContent, String str, Function1 function1, ComposableLambdaImpl composableLambdaImpl) {
        lazyGridIntervalContent.getClass();
        lazyGridIntervalContent.intervals.addInterval(1, new LazyGridInterval(new GlobalSnapshot$1$1$1(4, str), function1 != null ? new NodeCoordinator$drawBlock$1(6, function1) : LazyGridState$Companion$Saver$1.INSTANCE$1, new GlobalSnapshot$1$1$1(5, null), new ComposableLambdaImpl(-34608120, new LazyListIntervalContent$item$3(composableLambdaImpl, 1), true)));
        if (function1 != null) {
            lazyGridIntervalContent.hasCustomSpans = true;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKt
    public final Splitter getIntervals$1() {
        return this.intervals;
    }
}
