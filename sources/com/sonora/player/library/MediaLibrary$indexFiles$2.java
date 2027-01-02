package com.sonora.player.library;

import java.util.List;
import java.util.concurrent.ExecutorService;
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
public final class MediaLibrary$indexFiles$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List $relativePaths;
    public final /* synthetic */ String $rootId;
    public Mutex L$0;
    public MediaLibrary L$1;
    public String L$2;
    public List L$3;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$indexFiles$2(MediaLibrary mediaLibrary, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$rootId = str;
        this.$relativePaths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$indexFiles$2(this.this$0, this.$rootId, this.$relativePaths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$indexFiles$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaLibrary mediaLibrary;
        MutexImpl mutexImpl;
        String str;
        List list;
        Throwable th;
        Mutex mutex;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mediaLibrary = this.this$0;
                mutexImpl = mediaLibrary.scanLock;
                this.L$0 = mutexImpl;
                this.L$1 = mediaLibrary;
                String str2 = this.$rootId;
                this.L$2 = str2;
                List list2 = this.$relativePaths;
                this.L$3 = list2;
                this.label = 1;
                if (mutexImpl.lock(null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str = str2;
                list = list2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Integer num = new Integer(((Number) obj).intValue());
                        ((MutexImpl) mutex).unlock(null);
                        return num;
                    } catch (Throwable th2) {
                        th = th2;
                        ((MutexImpl) mutex).unlock(null);
                        throw th;
                    }
                }
                list = this.L$3;
                str = this.L$2;
                mediaLibrary = this.L$1;
                ?? r6 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutexImpl = r6;
            }
            this.L$0 = mutexImpl;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 2;
            ExecutorService executorService = MediaLibrary.saveQueue;
            Object indexFilesNow = mediaLibrary.indexFilesNow(str, list, this);
            if (indexFilesNow == coroutineSingletons) {
                return coroutineSingletons;
            }
            MutexImpl mutexImpl2 = mutexImpl;
            obj = indexFilesNow;
            mutex = mutexImpl2;
            Integer num2 = new Integer(((Number) obj).intValue());
            ((MutexImpl) mutex).unlock(null);
            return num2;
        } catch (Throwable th3) {
            MutexImpl mutexImpl3 = mutexImpl;
            th = th3;
            mutex = mutexImpl3;
            ((MutexImpl) mutex).unlock(null);
            throw th;
        }
    }
}
