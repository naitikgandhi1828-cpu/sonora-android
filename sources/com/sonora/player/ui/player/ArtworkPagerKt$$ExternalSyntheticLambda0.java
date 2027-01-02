package com.sonora.player.ui.player;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ArtworkPagerKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ float f$0;
    public final /* synthetic */ ParcelableSnapshotMutableFloatState f$1;

    public /* synthetic */ ArtworkPagerKt$$ExternalSyntheticLambda0(float f, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState) {
        this.f$0 = f;
        this.f$1 = parcelableSnapshotMutableFloatState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.f$1;
                float min = 1.0f - Math.min(0.12f, Math.max(0.0f, parcelableSnapshotMutableFloatState.getFloatValue()) / 1600.0f);
                graphicsLayer.setScaleX(min);
                graphicsLayer.setScaleY(min);
                graphicsLayer.setTranslationY(parcelableSnapshotMutableFloatState.getFloatValue() * this.f$0);
                break;
            default:
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.setRotationZ(this.f$1.getFloatValue());
                graphicsLayer.setAlpha(this.f$0);
                graphicsLayer.m350setCompositingStrategyaDBOjCE(1);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ArtworkPagerKt$$ExternalSyntheticLambda0(ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, float f) {
        this.f$1 = parcelableSnapshotMutableFloatState;
        this.f$0 = f;
    }
}
