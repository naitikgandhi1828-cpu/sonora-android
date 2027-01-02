package com.sonora.player.ui.common;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.collection.internal.Lock;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda18 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ float f$1;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda18(Object obj, float f, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long Color;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrawScope Canvas = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                float f = 2;
                float m292getHeightimpl = Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) / f;
                DrawScope.m387drawRoundRectZuiqVtQ$default(Canvas, Lock.m7horizontalGradient8A3gB4$default((List) this.f$0, m292getHeightimpl, Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) - m292getHeightimpl, 8), 0L, 0L, Trace.CornerRadius(m292getHeightimpl, m292getHeightimpl), null, 246);
                float m294getWidthimpl = ((Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) - (f * m292getHeightimpl)) * Collections.coerceIn(this.f$1, 0.0f, 1.0f)) + m292getHeightimpl;
                Color = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), 0.35f, Color.m317getColorSpaceimpl(Color.Black));
                Canvas.mo368drawCircleVaOC9Bg(Color, m292getHeightimpl - Canvas.mo59toPx0680j_4(f), (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : TsUtil.Offset(m294getWidthimpl, m292getHeightimpl), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : new Stroke(Canvas.mo59toPx0680j_4(4), 0.0f, 0, 0, null, 30), null, 3);
                Canvas.mo368drawCircleVaOC9Bg(Color.White, m292getHeightimpl - Canvas.mo59toPx0680j_4(f), (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : TsUtil.Offset(m294getWidthimpl, m292getHeightimpl), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : new Stroke(Canvas.mo59toPx0680j_4((float) 2.5d), 0.0f, 0, 0, null, 30), null, 3);
                break;
            default:
                DrawScope onDrawBehind = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(onDrawBehind, "$this$onDrawBehind");
                Paint paint = (Paint) this.f$0;
                if (paint != null && Size.m293getMinDimensionimpl(onDrawBehind.mo391getSizeNHjbRc()) > 2.0f) {
                    Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(onDrawBehind.getDrawContext().getCanvas());
                    float m294getWidthimpl2 = Size.m294getWidthimpl(onDrawBehind.mo391getSizeNHjbRc()) - 1.0f;
                    float m292getHeightimpl2 = Size.m292getHeightimpl(onDrawBehind.mo391getSizeNHjbRc()) - 1.0f;
                    float f2 = this.f$1;
                    nativeCanvas.drawRoundRect(1.0f, 1.0f, m294getWidthimpl2, m292getHeightimpl2, f2, f2, paint);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
