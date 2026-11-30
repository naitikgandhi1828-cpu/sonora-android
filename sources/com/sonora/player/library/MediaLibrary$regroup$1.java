package com.sonora.player.library;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class MediaLibrary$regroup$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AbstractPersistentList $snapshot;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$regroup$1(MediaLibrary mediaLibrary, AbstractPersistentList abstractPersistentList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$snapshot = abstractPersistentList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$regroup$1(this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$regroup$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        MediaLibrary mediaLibrary = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = mediaLibrary.env.background;
            MediaLibrary$regroup$1$groups$1 mediaLibrary$regroup$1$groups$1 = new MediaLibrary$regroup$1$groups$1(this.$snapshot, null);
            this.label = 1;
            obj = JobKt.withContext(defaultScheduler, mediaLibrary$regroup$1$groups$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ExecutorService executorService = MediaLibrary.saveQueue;
        mediaLibrary.applyGroups((LibraryGrouping$Groups) obj);
        return Unit.INSTANCE;
    }
}
