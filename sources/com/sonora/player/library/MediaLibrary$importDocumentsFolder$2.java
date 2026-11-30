package com.sonora.player.library;

import com.sonora.player.library.MediaLibrary;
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
public final class MediaLibrary$importDocumentsFolder$2 extends SuspendLambda implements Function2 {
    public Mutex L$0;
    public MediaLibrary L$1;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importDocumentsFolder$2(MediaLibrary mediaLibrary, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$importDocumentsFolder$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$importDocumentsFolder$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaLibrary mediaLibrary;
        MutexImpl mutexImpl;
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
                this.label = 1;
                if (mutexImpl.lock(null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        MediaLibrary.SonoraFolderResult sonoraFolderResult = (MediaLibrary.SonoraFolderResult) obj;
                        ((MutexImpl) mutex).unlock(null);
                        return sonoraFolderResult;
                    } catch (Throwable th2) {
                        th = th2;
                        ((MutexImpl) mutex).unlock(null);
                        throw th;
                    }
                }
                mediaLibrary = this.L$1;
                ?? r3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutexImpl = r3;
            }
            this.L$0 = mutexImpl;
            this.L$1 = null;
            this.label = 2;
            Object access$importDocumentsFolderNow = MediaLibrary.access$importDocumentsFolderNow(mediaLibrary, this);
            if (access$importDocumentsFolderNow == coroutineSingletons) {
                return coroutineSingletons;
            }
            MutexImpl mutexImpl2 = mutexImpl;
            obj = access$importDocumentsFolderNow;
            mutex = mutexImpl2;
            MediaLibrary.SonoraFolderResult sonoraFolderResult2 = (MediaLibrary.SonoraFolderResult) obj;
            ((MutexImpl) mutex).unlock(null);
            return sonoraFolderResult2;
        } catch (Throwable th3) {
            MutexImpl mutexImpl3 = mutexImpl;
            th = th3;
            mutex = mutexImpl3;
            ((MutexImpl) mutex).unlock(null);
            throw th;
        }
    }
}
