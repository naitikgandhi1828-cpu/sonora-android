package com.sonora.player.ui.common;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.tracing.Trace;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ControlsKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ double f$0;
    public final /* synthetic */ long f$1;
    public final /* synthetic */ long f$2;

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda2(double d, long j, long j2, int i) {
        this.$r8$classId = i;
        this.f$0 = d;
        this.f$1 = j;
        this.f$2 = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrawScope Canvas = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                double d = this.f$0;
                float coerceIn = (Double.isInfinite(d) || Double.isNaN(d)) ? 0.0f : (float) Collections.coerceIn(d, 0.0d, 1.0d);
                float f = 2;
                long CornerRadius = Trace.CornerRadius(Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) / f, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) / f);
                Canvas.mo376drawRoundRectuAw5IA(this.f$1, (r26 & 2) != 0 ? 0L : 0L, Canvas.mo391getSizeNHjbRc(), CornerRadius, (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                if (coerceIn > 0.0f) {
                    Canvas.mo376drawRoundRectuAw5IA(this.f$2, (r26 & 2) != 0 ? 0L : 0L, FragmentManager$FragmentIntentSenderContract.Size(Math.max(Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()), Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) * coerceIn), Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc())), CornerRadius, (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                }
                break;
            default:
                DrawScope Canvas2 = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(Canvas2, "$this$Canvas");
                double d2 = this.f$0;
                float min = (Double.isInfinite(d2) || Double.isNaN(d2)) ? 0.0f : (float) Math.min(1.0d, Math.max(0.0d, d2));
                DrawScope.m386drawRectnJ9OG0$default(Canvas2, this.f$1, 0L, 0L, 0.0f, 126);
                if (min > 0.0f) {
                    DrawScope.m386drawRectnJ9OG0$default(Canvas2, this.f$2, 0L, FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(Canvas2.mo391getSizeNHjbRc()) * min, Size.m292getHeightimpl(Canvas2.mo391getSizeNHjbRc())), 0.0f, 122);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
