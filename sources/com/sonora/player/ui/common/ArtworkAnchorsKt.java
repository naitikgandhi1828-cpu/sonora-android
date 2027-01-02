package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class ArtworkAnchorsKt {
    public static final StaticProvidableCompositionLocal LocalArtworkAnchors = new StaticProvidableCompositionLocal(new SFSymbols$$ExternalSyntheticLambda10(2));
    public static final DynamicProvidableCompositionLocal LocalArtworkAnchorsActive = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, new SFSymbols$$ExternalSyntheticLambda10(3));
    public static final StaticProvidableCompositionLocal LocalPlayerTransitionHost = new StaticProvidableCompositionLocal(new SFSymbols$$ExternalSyntheticLambda10(2));

    public static final Modifier artworkAnchor(Modifier modifier, ArtworkAnchor artworkAnchor, boolean z, ComposerImpl composerImpl, int i, int i2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        composerImpl.startReplaceGroup(358132651);
        if ((i2 & 2) != 0) {
            z = true;
        }
        if (artworkAnchor == null) {
            composerImpl.end(false);
            return modifier;
        }
        composerImpl.startReplaceGroup(-203784065);
        boolean changed = composerImpl.changed(artworkAnchor);
        Object rememberedValue = composerImpl.rememberedValue();
        Object obj = Composer$Companion.Empty;
        if (changed || rememberedValue == obj) {
            rememberedValue = new LayoutCoordinates[1];
            composerImpl.updateRememberedValue(rememberedValue);
        }
        LayoutCoordinates[] layoutCoordinatesArr = (LayoutCoordinates[]) rememberedValue;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(-203781262);
        boolean changedInstance = composerImpl.changedInstance(artworkAnchor) | composerImpl.changedInstance(layoutCoordinatesArr);
        Object rememberedValue2 = composerImpl.rememberedValue();
        if (changedInstance || rememberedValue2 == obj) {
            rememberedValue2 = new ArtworkAnchorsKt$$ExternalSyntheticLambda2(artworkAnchor, layoutCoordinatesArr);
            composerImpl.updateRememberedValue(rememberedValue2);
        }
        composerImpl.end(false);
        AnchoredGroupPath.DisposableEffect(artworkAnchor, (Function1) rememberedValue2, composerImpl);
        composerImpl.startReplaceGroup(-203775535);
        boolean changedInstance2 = composerImpl.changedInstance(layoutCoordinatesArr) | composerImpl.changedInstance(artworkAnchor);
        Object rememberedValue3 = composerImpl.rememberedValue();
        if (changedInstance2 || rememberedValue3 == obj) {
            rememberedValue3 = new ArtworkAnchorsKt$$ExternalSyntheticLambda2(layoutCoordinatesArr, artworkAnchor);
            composerImpl.updateRememberedValue(rememberedValue3);
        }
        composerImpl.end(false);
        Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(modifier, (Function1) rememberedValue3);
        if (z) {
            composerImpl.startReplaceGroup(-203772559);
            boolean changedInstance3 = composerImpl.changedInstance(artworkAnchor);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == obj) {
                rememberedValue4 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 0);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            onGloballyPositioned = ColorKt.graphicsLayer(onGloballyPositioned, (Function1) rememberedValue4);
        }
        composerImpl.end(false);
        return onGloballyPositioned;
    }
}
