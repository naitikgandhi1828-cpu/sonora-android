package com.sonora.player.library;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$rescanNow$result$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AtomicReference $latest;
    public final /* synthetic */ int $token;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$rescanNow$result$1$1$1(AtomicReference atomicReference, MediaLibrary mediaLibrary, int i, Continuation continuation) {
        super(2, continuation);
        this.$latest = atomicReference;
        this.this$0 = mediaLibrary;
        this.$token = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$rescanNow$result$1$1$1(this.$latest, this.this$0, this.$token, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaLibrary$rescanNow$result$1$1$1 mediaLibrary$rescanNow$result$1$1$1 = (MediaLibrary$rescanNow$result$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        mediaLibrary$rescanNow$result$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        IndexProgress indexProgress = (IndexProgress) this.$latest.getAndSet(null);
        if (indexProgress != null) {
            MediaLibrary mediaLibrary = this.this$0;
            if (mediaLibrary.scanToken == this.$token && mediaLibrary.isScanning() && !this.this$0.cancelRequested) {
                MediaLibrary mediaLibrary2 = this.this$0;
                int i = indexProgress.total;
                mediaLibrary2.setScanProgress(i > 0 ? indexProgress.processed / i : 0.0d);
                this.this$0.setScanStatus(indexProgress.currentPath);
            }
        }
        return Unit.INSTANCE;
    }
}
