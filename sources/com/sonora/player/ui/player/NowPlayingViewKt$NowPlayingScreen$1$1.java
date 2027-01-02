package com.sonora.player.ui.player;

import androidx.compose.runtime.AnchoredGroupPath;
import com.sonora.player.audio.PlaybackService$onCreate$1;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda5;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class NowPlayingViewKt$NowPlayingScreen$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PlayerTransition $host;
    public final /* synthetic */ PullToDismiss $pull;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowPlayingViewKt$NowPlayingScreen$1$1(PlayerTransition playerTransition, PullToDismiss pullToDismiss, Continuation continuation) {
        super(2, continuation);
        this.$host = playerTransition;
        this.$pull = pullToDismiss;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NowPlayingViewKt$NowPlayingScreen$1$1(this.$host, this.$pull, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NowPlayingViewKt$NowPlayingScreen$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new RootViewKt$$ExternalSyntheticLambda5(this.$host, 2));
            PlaybackService$onCreate$1.AnonymousClass2 anonymousClass2 = new PlaybackService$onCreate$1.AnonymousClass2(3, this.$pull);
            this.label = 1;
            if (snapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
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
