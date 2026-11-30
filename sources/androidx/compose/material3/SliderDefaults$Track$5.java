package androidx.compose.material3;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class SliderDefaults$Track$5 extends Lambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public static final SliderDefaults$Track$5 INSTANCE$1 = new SliderDefaults$Track$5(3, 1);
    public static final SliderDefaults$Track$5 INSTANCE$2 = new SliderDefaults$Track$5(3, 2);
    public static final SliderDefaults$Track$5 INSTANCE$3 = new SliderDefaults$Track$5(3, 3);
    public static final SliderDefaults$Track$5 INSTANCE = new SliderDefaults$Track$5(3, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SliderDefaults$Track$5(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrawScope drawScope = (DrawScope) obj;
                drawScope.mo368drawCircleVaOC9Bg(((Color) obj3).value, drawScope.mo59toPx0680j_4(SliderDefaults.TickSize) / 2.0f, (r20 & 4) != 0 ? drawScope.mo390getCenterF1C5BW0() : ((Offset) obj2).packedValue, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                return Unit.INSTANCE;
            case 1:
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 2:
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                MeasureScope measureScope = (MeasureScope) obj;
                long j = ((Constraints) obj3).value;
                int mo53roundToPx0680j_4 = measureScope.mo53roundToPx0680j_4(ProgressIndicatorKt.SemanticsBoundsPadding);
                int i = mo53roundToPx0680j_4 * 2;
                Placeable mo415measureBRTryo0 = ((Measurable) obj2).mo415measureBRTryo0(MathKt.m722offsetNN6EwU(0, i, j));
                int i2 = mo415measureBRTryo0.height - i;
                return measureScope.layout$1(mo415measureBRTryo0.width, i2, EmptyMap.INSTANCE, new ProgressIndicatorKt$IncreaseSemanticsBounds$1$1(mo53roundToPx0680j_4, 0, mo415measureBRTryo0));
        }
    }
}
