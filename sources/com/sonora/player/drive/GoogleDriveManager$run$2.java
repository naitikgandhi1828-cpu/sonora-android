package com.sonora.player.drive;

import com.sonora.player.audio.SnapshotPump$$ExternalSyntheticLambda1;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class GoogleDriveManager$run$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$run$2(GoogleDriveManager googleDriveManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveManager$run$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GoogleDriveManager$run$2 googleDriveManager$run$2 = (GoogleDriveManager$run$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        googleDriveManager$run$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        try {
            ((ThreadPoolExecutor) this.this$0.index.store.cache).submit(new SnapshotPump$$ExternalSyntheticLambda1(1)).get(10L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        return Unit.INSTANCE;
    }
}
