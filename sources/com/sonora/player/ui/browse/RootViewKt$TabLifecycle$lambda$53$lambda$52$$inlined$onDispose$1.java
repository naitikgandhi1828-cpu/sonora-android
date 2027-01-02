package com.sonora.player.ui.browse;

import android.content.Context;
import android.view.View;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda5;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ArtworkAnchors;

/* loaded from: classes.dex */
public final class RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ Object $observer$inlined;
    public final /* synthetic */ Object $parent$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.$parent$inlined = obj;
        this.$observer$inlined = obj2;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        Object obj = this.$observer$inlined;
        Object obj2 = this.$parent$inlined;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((RootViewKt$$ExternalSyntheticLambda17) obj);
                break;
            case 1:
                ((InfiniteTransition) obj2)._animations.remove((InfiniteTransition.TransitionAnimationState) obj);
                break;
            case 2:
                ((Transition) obj2)._transitions.remove((Transition) obj);
                break;
            case 3:
                Transition transition = (Transition) obj2;
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) ((Transition.DeferredAnimation) obj).data$delegate.getValue();
                if (deferredAnimationData != null) {
                    transition._animations.remove(deferredAnimationData.animation);
                    break;
                }
                break;
            case 4:
                ((Transition) obj2)._animations.remove((Transition.TransitionAnimationState) obj);
                break;
            case OffsetKt.Right /* 5 */:
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj2;
                int i = windowInsetsHolder.accessCount - 1;
                windowInsetsHolder.accessCount = i;
                if (i == 0) {
                    int i2 = ViewCompat.$r8$clinit;
                    View view = (View) obj;
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
                    ViewCompat.setWindowInsetsAnimationCallback(view, null);
                    view.removeOnAttachStateChangeListener(windowInsetsHolder.insetsListener);
                    break;
                }
                break;
            case OffsetKt.End /* 6 */:
                ((LazySaveableStateHolder) obj2).previouslyComposedKeys.add(obj);
                break;
            case 7:
                MutableState mutableState = (MutableState) obj2;
                PressInteraction.Press press = (PressInteraction.Press) mutableState.getValue();
                if (press != null) {
                    PressInteraction.Cancel cancel = new PressInteraction.Cancel(press);
                    MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) obj;
                    if (mutableInteractionSourceImpl != null) {
                        mutableInteractionSourceImpl.tryEmit(cancel);
                    }
                    mutableState.setValue(null);
                    break;
                }
                break;
            case 8:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) obj);
                break;
            case OffsetKt.Start /* 9 */:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1) obj);
                break;
            case OffsetKt.Left /* 10 */:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((ComponentActivity$$ExternalSyntheticLambda5) obj);
                break;
            case 11:
                ArtworkAnchor artworkAnchor = (ArtworkAnchor) obj2;
                LayoutCoordinates[] layoutCoordinatesArr = (LayoutCoordinates[]) obj;
                if (artworkAnchor.coordinates == layoutCoordinatesArr[0]) {
                    artworkAnchor.coordinates = null;
                }
                layoutCoordinatesArr[0] = null;
                break;
            case 12:
                ArtworkAnchor artworkAnchor2 = (ArtworkAnchor) obj;
                ((ArtworkAnchors) obj2).rows.remove(artworkAnchor2);
                artworkAnchor2.coordinates = null;
                artworkAnchor2.setHidden(false);
                break;
            default:
                boolean[] zArr = (boolean[]) obj2;
                if (zArr[0]) {
                    zArr[0] = false;
                    PlayerController playerController = (PlayerController) obj;
                    double d = playerController.position;
                    playerController.isScrubbing = false;
                    playerController.seek(d);
                    break;
                }
                break;
        }
    }
}
