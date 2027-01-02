package com.sonora.player.ui.common;

import androidx.collection.internal.Lock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ float f$0;
    public final /* synthetic */ long f$1;
    public final /* synthetic */ State f$2;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda10(float f, long j, MutableState mutableState) {
        this.f$0 = f;
        this.f$1 = j;
        this.f$2 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long Color;
        long Color2;
        long Color3;
        long Color4;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LayoutNodeDrawScope drawWithContent = (LayoutNodeDrawScope) obj;
                Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
                drawWithContent.drawContent();
                float mo59toPx0680j_4 = drawWithContent.mo59toPx0680j_4(this.f$0);
                float max = Math.max(1.0f, drawWithContent.mo59toPx0680j_4((float) 0.5d));
                int length = ((int[]) ((MutableState) this.f$2).getValue()).length;
                for (int i = 0; i < length; i++) {
                    DrawScope.m386drawRectnJ9OG0$default(drawWithContent, this.f$1, TsUtil.Offset(mo59toPx0680j_4, r11[i] - (max / 2)), FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(drawWithContent.canvasDrawScope.mo391getSizeNHjbRc()) - mo59toPx0680j_4, max), 0.0f, 120);
                }
                break;
            default:
                DrawScope Canvas = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                long j = ((Color) this.f$2.getValue()).value;
                Float valueOf = Float.valueOf(0.0f);
                Color = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), this.f$0, Color.m317getColorSpaceimpl(j));
                Pair pair = new Pair(valueOf, new Color(Color));
                Float valueOf2 = Float.valueOf(0.5f);
                Color2 = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.0f, Color.m317getColorSpaceimpl(j));
                DrawScope.m385drawRectAsUm42w$default(Canvas, Lock.m10verticalGradient8A3gB4$default(new Pair[]{pair, new Pair(valueOf2, new Color(Color2))}, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc())), 0L, 0L, 0.0f, null, 126);
                Float valueOf3 = Float.valueOf(0.5f);
                long j2 = this.f$1;
                Color3 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.0f, Color.m317getColorSpaceimpl(j2));
                Pair pair2 = new Pair(valueOf3, new Color(Color3));
                Float valueOf4 = Float.valueOf(1.0f);
                Color4 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.9f, Color.m317getColorSpaceimpl(j2));
                DrawScope.m385drawRectAsUm42w$default(Canvas, Lock.m10verticalGradient8A3gB4$default(new Pair[]{pair2, new Pair(valueOf4, new Color(Color4))}, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc())), 0L, 0L, 0.0f, null, 126);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda10(State state, float f, long j) {
        this.f$2 = state;
        this.f$0 = f;
        this.f$1 = j;
    }
}
