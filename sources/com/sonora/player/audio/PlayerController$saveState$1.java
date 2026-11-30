package com.sonora.player.audio;

import com.sonora.player.audio.PlayerController;
import com.sonora.player.core.JsonStore;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public final class PlayerController$saveState$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $file;
    public final /* synthetic */ long $sequence;
    public final /* synthetic */ PlayerController.SavedState $state;
    public long J$0;
    public MutexImpl L$0;
    public PlayerController L$1;
    public File L$2;
    public PlayerController.SavedState L$3;
    public int label;
    public final /* synthetic */ PlayerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerController$saveState$1(PlayerController playerController, long j, File file, PlayerController.SavedState savedState, Continuation continuation) {
        super(2, continuation);
        this.this$0 = playerController;
        this.$sequence = j;
        this.$file = file;
        this.$state = savedState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PlayerController$saveState$1(this.this$0, this.$sequence, this.$file, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlayerController$saveState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PlayerController playerController;
        File file;
        MutexImpl mutexImpl;
        PlayerController.SavedState savedState;
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            playerController = this.this$0;
            MutexImpl mutexImpl2 = playerController.saveLock;
            long j2 = this.$sequence;
            file = this.$file;
            PlayerController.SavedState savedState2 = this.$state;
            this.L$0 = mutexImpl2;
            this.L$1 = playerController;
            this.L$2 = file;
            this.L$3 = savedState2;
            this.J$0 = j2;
            this.label = 1;
            if (mutexImpl2.lock(null, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutexImpl = mutexImpl2;
            savedState = savedState2;
            j = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            savedState = this.L$3;
            file = this.L$2;
            playerController = this.L$1;
            mutexImpl = this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (j > playerController.lastWrittenSequence) {
                JsonImpl jsonImpl = JsonStore.json;
                JsonStore.save(file, PlayerController.SavedState.Companion.serializer(), savedState);
                playerController.lastWrittenSequence = j;
            }
            mutexImpl.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutexImpl.unlock(null);
            throw th;
        }
    }
}
