package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class PullToRefreshKt$pullToRefreshIndicator$1 extends Lambda implements Function1 {
    public static final PullToRefreshKt$pullToRefreshIndicator$1 INSTANCE = new PullToRefreshKt$pullToRefreshIndicator$1(1, 0);
    public static final PullToRefreshKt$pullToRefreshIndicator$1 INSTANCE$1 = new PullToRefreshKt$pullToRefreshIndicator$1(1, 1);
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PullToRefreshKt$pullToRefreshIndicator$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                ImageLoader$Builder drawContext = layoutNodeDrawScope.getDrawContext();
                long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    ((DrawResult) drawContext.applicationContext).m246clipRectN_I0leg(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    layoutNodeDrawScope.drawContent();
                    Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                    throw th;
                }
            default:
                return new PullToRefreshStateImpl(new Animatable(Float.valueOf(((Number) obj).floatValue()), VectorConvertersKt.FloatToVector, null, 12));
        }
    }
}
