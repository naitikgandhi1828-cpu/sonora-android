package com.sonora.player.ui.player;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.PlayerController$$ExternalSyntheticLambda0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class NowPlayingViewKt$ArtworkArea$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PlayerController $player;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowPlayingViewKt$ArtworkArea$2$1(PlayerController playerController, Continuation continuation) {
        super(2, continuation);
        this.$player = playerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NowPlayingViewKt$ArtworkArea$2$1 nowPlayingViewKt$ArtworkArea$2$1 = new NowPlayingViewKt$ArtworkArea$2$1(this.$player, continuation);
        nowPlayingViewKt$ArtworkArea$2$1.L$0 = obj;
        return nowPlayingViewKt$ArtworkArea$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NowPlayingViewKt$ArtworkArea$2$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = new PlayerController$$ExternalSyntheticLambda0(this.$player, 14);
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(suspendingPointerInputModifierNodeImpl, playerController$$ExternalSyntheticLambda0, null, null, this, 14) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
