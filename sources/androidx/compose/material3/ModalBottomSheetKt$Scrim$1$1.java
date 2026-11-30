package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.IntOffset;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ModalBottomSheetKt$Scrim$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $alpha$delegate;
    public final /* synthetic */ long $color;
    public final /* synthetic */ int $r8$classId = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$Scrim$1$1(long j, State state) {
        super(1);
        this.$color = j;
        this.$alpha$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.$alpha$delegate;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrawScope.m386drawRectnJ9OG0$default((DrawScope) obj, this.$color, 0L, 0L, Collections.coerceIn(((Number) ((State) obj2).getValue()).floatValue(), 0.0f, 1.0f), 118);
                break;
            default:
                long m579minusqkQi6aY = IntOffset.m579minusqkQi6aY(((IntOffset) ((Animatable) obj).getValue()).packedValue, this.$color);
                int i = LazyLayoutItemAnimation.$r8$clinit;
                LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) obj2;
                lazyLayoutItemAnimation.m119setPlacementDeltagyyYBs(m579minusqkQi6aY);
                lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$Scrim$1$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, long j) {
        super(1);
        this.$alpha$delegate = lazyLayoutItemAnimation;
        this.$color = j;
    }
}
