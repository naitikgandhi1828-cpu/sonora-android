package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.DisposableEffectResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CrossfadeKt$Crossfade$4$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Transition $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CrossfadeKt$Crossfade$4$1(Transition transition, int i) {
        super(1);
        this.$r8$classId = i;
        this.$this_Crossfade = transition;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Boolean.valueOf(!Intrinsics.areEqual(obj, this.$this_Crossfade.targetState$delegate.getValue()));
            case 1:
                final Transition transition = this.$this_Crossfade;
                final int i = 1;
                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        switch (i) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                transition.onTransitionEnd$animation_core_release();
                                break;
                            default:
                                transition.onTransitionEnd$animation_core_release();
                                break;
                        }
                    }
                };
            default:
                final Transition transition2 = this.$this_Crossfade;
                final int i2 = 0;
                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                transition2.onTransitionEnd$animation_core_release();
                                break;
                            default:
                                transition2.onTransitionEnd$animation_core_release();
                                break;
                        }
                    }
                };
        }
    }
}
