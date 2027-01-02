package com.sonora.player.ui.player;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import com.sonora.player.audio.EQRouteMemory$start$4;
import com.sonora.player.audio.PlaybackService$onCreate$1;
import com.sonora.player.audio.PlayerController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class NowPlayingViewKt$NowPlayingScreen$12$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PlayerController $player;
    public final /* synthetic */ MutableState $showErrorAlert$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowPlayingViewKt$NowPlayingScreen$12$1(PlayerController playerController, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$player = playerController;
        this.$showErrorAlert$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NowPlayingViewKt$NowPlayingScreen$12$1(this.$player, this.$showErrorAlert$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NowPlayingViewKt$NowPlayingScreen$12$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new SeekSectionKt$$ExternalSyntheticLambda8(this.$player, 2));
            PlaybackService$onCreate$1.AnonymousClass2 anonymousClass2 = new PlaybackService$onCreate$1.AnonymousClass2(4, this.$showErrorAlert$delegate);
            this.label = 1;
            Object collect = snapshotFlow.collect(new EQRouteMemory$start$4.AnonymousClass2(new Ref$IntRef(), 7, anonymousClass2), this);
            if (collect != coroutineSingletons) {
                collect = unit;
            }
            if (collect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
