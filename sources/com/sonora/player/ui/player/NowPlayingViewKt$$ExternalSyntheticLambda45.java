package com.sonora.player.ui.player;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class NowPlayingViewKt$$ExternalSyntheticLambda45 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ State f$0;

    public /* synthetic */ NowPlayingViewKt$$ExternalSyntheticLambda45(State state, int i) {
        this.$r8$classId = i;
        this.f$0 = state;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                float floatValue = ((Number) this.f$0.getValue()).floatValue();
                graphicsLayer.setScaleX(floatValue);
                graphicsLayer.setScaleY(floatValue);
                break;
            default:
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.setAlpha(((Number) this.f$0.getValue()).floatValue());
                graphicsLayer.m350setCompositingStrategyaDBOjCE(2);
                break;
        }
        return Unit.INSTANCE;
    }
}
