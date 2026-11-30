package com.sonora.player.audio;

import com.sonora.player.library.ArtworkStore;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class PlayerController$loadArtwork$1$image$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $key;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ PlayerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerController$loadArtwork$1$image$1(PlayerController playerController, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = playerController;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PlayerController$loadArtwork$1$image$1 playerController$loadArtwork$1$image$1 = new PlayerController$loadArtwork$1$image$1(this.this$0, this.$key, continuation);
        playerController$loadArtwork$1$image$1.L$0 = obj;
        return playerController$loadArtwork$1$image$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlayerController$loadArtwork$1$image$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        PlayerController playerController = this.this$0;
        try {
            createFailure = ArtworkStore.image$default(playerController.artwork, this.$key);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            return null;
        }
        return createFailure;
    }
}
