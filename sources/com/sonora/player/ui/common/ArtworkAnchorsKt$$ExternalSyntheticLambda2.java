package com.sonora.player.ui.common;

import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ArtworkAnchorsKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ ArtworkAnchor f$0;
    public final /* synthetic */ LayoutCoordinates[] f$1;

    public /* synthetic */ ArtworkAnchorsKt$$ExternalSyntheticLambda2(ArtworkAnchor artworkAnchor, LayoutCoordinates[] layoutCoordinatesArr) {
        this.f$0 = artworkAnchor;
        this.f$1 = layoutCoordinatesArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(this.f$0, 11, this.f$1);
            default:
                LayoutCoordinates it = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$1[0] = it;
                this.f$0.coordinates = it;
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ ArtworkAnchorsKt$$ExternalSyntheticLambda2(LayoutCoordinates[] layoutCoordinatesArr, ArtworkAnchor artworkAnchor) {
        this.f$1 = layoutCoordinatesArr;
        this.f$0 = artworkAnchor;
    }
}
