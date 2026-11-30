package coil.compose;

import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.collections.EmptyMap;

/* loaded from: classes.dex */
public final class AsyncImageKt$Content$2 implements MeasurePolicy {
    public static final AsyncImageKt$Content$2 INSTANCE = new AsyncImageKt$Content$2();

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
        return measureScope.layout$1(Constraints.m567getMinWidthimpl(j), Constraints.m566getMinHeightimpl(j), EmptyMap.INSTANCE, new App$$ExternalSyntheticLambda0(1));
    }
}
