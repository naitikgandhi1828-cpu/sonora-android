package com.sonora.player.ui.player;

import androidx.compose.animation.AnimatedContentKt$SizeTransform$1;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.SizeTransformImpl;
import androidx.compose.animation.Slide;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class NowPlayingViewKt$$ExternalSyntheticLambda42 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ NowPlayingViewKt$$ExternalSyntheticLambda42(int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AnimatedContentTransitionScopeImpl AnimatedContent = (AnimatedContentTransitionScopeImpl) obj;
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                CubicBezierEasing cubicBezierEasing = EasingFunctionsKt.EaseInOut;
                TweenSpec tween$default = AnimatableKt.tween$default(280, 0, cubicBezierEasing, 2);
                EnterTransitionImpl fadeIn$default = EnterExitTransitionKt.fadeIn$default(tween$default, 2);
                TweenSpec tween$default2 = AnimatableKt.tween$default(280, 0, cubicBezierEasing, 2);
                int i = this.f$0;
                ContentTransform contentTransform = new ContentTransform(fadeIn$default.plus(new EnterTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(4, new NowPlayingViewKt$$ExternalSyntheticLambda42(i, 1)), tween$default2), null, null, false, null, 61))), EnterExitTransitionKt.fadeOut$default(tween$default, 2).plus(new ExitTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(6, new NowPlayingViewKt$$ExternalSyntheticLambda42(i, 1)), AnimatableKt.tween$default(280, 0, cubicBezierEasing, 2)), null, null, false, null, 61))));
                contentTransform.sizeTransform = new SizeTransformImpl(false, AnimatedContentKt$SizeTransform$1.INSTANCE);
                return contentTransform;
            default:
                ((Integer) obj).intValue();
                return Integer.valueOf(this.f$0);
        }
    }
}
