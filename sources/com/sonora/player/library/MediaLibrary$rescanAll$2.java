package com.sonora.player.library;

import java.util.Iterator;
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
public final class MediaLibrary$rescanAll$2 extends SuspendLambda implements Function2 {
    public Iterator L$0;
    public Object L$1;
    public MutexImpl L$2;
    public MediaLibrary L$3;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$rescanAll$2(MediaLibrary mediaLibrary, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$rescanAll$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$rescanAll$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007f -> B:9:0x0080). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Throwable th;
        FolderRoot folderRoot;
        MutexImpl mutexImpl;
        MediaLibrary mediaLibrary;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.cancelRequested = false;
            it = this.this$0.getRoots().iterator();
            if (it.hasNext()) {
            }
            this.this$0.save();
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex = (Mutex) this.L$1;
            Iterator it2 = this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                it = it2;
                ((MutexImpl) mutex).unlock(null);
                if (it.hasNext()) {
                    folderRoot = (FolderRoot) it.next();
                    if (!this.this$0.cancelRequested) {
                        try {
                            mediaLibrary = this.this$0;
                            mutexImpl = mediaLibrary.scanLock;
                            this.L$0 = it;
                            this.L$1 = folderRoot;
                            this.L$2 = mutexImpl;
                            this.L$3 = mediaLibrary;
                            this.label = 1;
                            if (mutexImpl.lock(null, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            str = folderRoot.id;
                            this.L$0 = it;
                            this.L$1 = mutexImpl;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 2;
                            if (MediaLibrary.access$rescanNow(mediaLibrary, str, this) != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            mutex = mutexImpl;
                            ((MutexImpl) mutex).unlock(null);
                            if (it.hasNext()) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mutex = mutexImpl;
                            ((MutexImpl) mutex).unlock(null);
                            throw th;
                        }
                    }
                }
                this.this$0.save();
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                ((MutexImpl) mutex).unlock(null);
                throw th;
            }
        }
        mediaLibrary = this.L$3;
        mutexImpl = this.L$2;
        folderRoot = (FolderRoot) this.L$1;
        Iterator it3 = this.L$0;
        ResultKt.throwOnFailure(obj);
        it = it3;
        str = folderRoot.id;
        this.L$0 = it;
        this.L$1 = mutexImpl;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 2;
        if (MediaLibrary.access$rescanNow(mediaLibrary, str, this) != coroutineSingletons) {
        }
    }
}
