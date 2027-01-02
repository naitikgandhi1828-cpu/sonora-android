package com.sonora.player.ui.common;

import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ArtworkAnchorsKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ArtworkAnchor f$0;

    public /* synthetic */ ArtworkAnchorsKt$$ExternalSyntheticLambda4(ArtworkAnchor artworkAnchor, int i) {
        this.$r8$classId = i;
        this.f$0 = artworkAnchor;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.setAlpha(((Boolean) this.f$0.hidden$delegate.getValue()).booleanValue() ? 0.0f : 1.0f);
                break;
            case 1:
                LayoutCoordinates it = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.coordinates = it;
                break;
            default:
                ReusableGraphicsLayerScope graphicsLayer2 = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer2, "$this$graphicsLayer");
                graphicsLayer2.setAlpha(((Boolean) this.f$0.hidden$delegate.getValue()).booleanValue() ? 0.0f : 1.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
