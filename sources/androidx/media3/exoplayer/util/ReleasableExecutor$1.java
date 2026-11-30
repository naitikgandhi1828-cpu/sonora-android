package androidx.media3.exoplayer.util;

import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class ReleasableExecutor$1 implements Executor {
    public final /* synthetic */ ExecutorService val$executor;
    public final /* synthetic */ DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 val$releaseCallback;

    public ReleasableExecutor$1(ExecutorService executorService, DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        this.val$executor = executorService;
        this.val$releaseCallback = defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.val$executor.execute(runnable);
    }
}
