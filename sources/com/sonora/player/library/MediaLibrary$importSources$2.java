package com.sonora.player.library;

import com.sonora.player.library.MediaLibrary;
import java.util.ArrayList;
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
public final class MediaLibrary$importSources$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $sources;
    public Mutex L$0;
    public MediaLibrary L$1;
    public ArrayList L$2;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importSources$2(MediaLibrary mediaLibrary, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$sources = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$importSources$2(this.this$0, this.$sources, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$importSources$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutexImpl mutexImpl;
        ArrayList arrayList;
        MediaLibrary mediaLibrary;
        Mutex mutex;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaLibrary mediaLibrary2 = this.this$0;
                mutexImpl = mediaLibrary2.scanLock;
                this.L$0 = mutexImpl;
                this.L$1 = mediaLibrary2;
                arrayList = this.$sources;
                this.L$2 = arrayList;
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
                        MediaLibrary.ImportFilesResult importFilesResult = (MediaLibrary.ImportFilesResult) obj;
                        ((MutexImpl) mutex).unlock(null);
                        return importFilesResult;
                    } catch (Throwable th) {
                        th = th;
                        ((MutexImpl) mutex).unlock(null);
                        throw th;
                    }
                }
                ArrayList arrayList2 = this.L$2;
                mediaLibrary = this.L$1;
                ?? r5 = this.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = arrayList2;
                mutexImpl = r5;
            }
            this.L$0 = mutexImpl;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            obj = MediaLibrary.access$importSourcesNow(mediaLibrary, arrayList, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex = mutexImpl;
            MediaLibrary.ImportFilesResult importFilesResult2 = (MediaLibrary.ImportFilesResult) obj;
            ((MutexImpl) mutex).unlock(null);
            return importFilesResult2;
        } catch (Throwable th2) {
            th = th2;
            mutex = mutexImpl;
            ((MutexImpl) mutex).unlock(null);
            throw th;
        }
    }
}
