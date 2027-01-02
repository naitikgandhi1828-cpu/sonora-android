package com.sonora.player.library;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final class MediaLibrary$rescan$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $rootId;
    public Mutex L$0;
    public MediaLibrary L$1;
    public String L$2;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$rescan$2(MediaLibrary mediaLibrary, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$rootId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$rescan$2(this.this$0, this.$rootId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$rescan$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutexImpl mutexImpl;
        String str;
        MediaLibrary mediaLibrary;
        Mutex mutex;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.cancelRequested = false;
                MediaLibrary mediaLibrary2 = this.this$0;
                mutexImpl = mediaLibrary2.scanLock;
                str = this.$rootId;
                this.L$0 = mutexImpl;
                this.L$1 = mediaLibrary2;
                this.L$2 = str;
                this.label = 1;
                if (mutexImpl.lock(null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mediaLibrary = mediaLibrary2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        ((MutexImpl) mutex).unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        ((MutexImpl) mutex).unlock(null);
                        throw th;
                    }
                }
                String str2 = this.L$2;
                mediaLibrary = this.L$1;
                ?? r5 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
                mutexImpl = r5;
            }
            this.L$0 = mutexImpl;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            if (MediaLibrary.access$rescanNow(mediaLibrary, str, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex = mutexImpl;
            ((MutexImpl) mutex).unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex = mutexImpl;
            ((MutexImpl) mutex).unlock(null);
            throw th;
        }
    }
}
