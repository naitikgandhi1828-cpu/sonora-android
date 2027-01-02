package androidx.compose.material3;

import androidx.compose.runtime.StaticProvidableCompositionLocal;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public abstract class InteractiveComponentSizeKt {
    public static final StaticProvidableCompositionLocal LocalMinimumInteractiveComponentSize;

    static {
        ResultKt.lazy(ShapesKt$LocalShapes$1.INSTANCE$4);
        LocalMinimumInteractiveComponentSize = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$5);
    }
}
