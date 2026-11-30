package com.google.android.gms.common.internal;

import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okio.Path;

/* loaded from: classes.dex */
public final class zap {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ BasePendingResult zaa;
    public final /* synthetic */ Object zab;

    public zap(RealStrongMemoryCache realStrongMemoryCache, BasePendingResult basePendingResult) {
        this.zab = realStrongMemoryCache;
        this.zaa = basePendingResult;
    }

    public final void onComplete(Status status) {
        Result result;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (!status.isSuccess()) {
                    ((TaskCompletionSource) this.zab).setException(zzah.fromStatus(status));
                    return;
                }
                BasePendingResult basePendingResult = this.zaa;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                zzah.checkState("Result has already been consumed.", !basePendingResult.zal);
                try {
                    if (!basePendingResult.zaf.await(0L, timeUnit)) {
                        basePendingResult.forceFailureUnlessReady(Status.RESULT_TIMEOUT);
                    }
                } catch (InterruptedException unused) {
                    basePendingResult.forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
                }
                zzah.checkState("Result is not ready.", basePendingResult.isReady());
                synchronized (basePendingResult.zae) {
                    zzah.checkState("Result has already been consumed.", !basePendingResult.zal);
                    zzah.checkState("Result is not ready.", basePendingResult.isReady());
                    result = basePendingResult.zaj;
                    basePendingResult.zaj = null;
                    basePendingResult.zal = true;
                }
                if (basePendingResult.zai.getAndSet(null) != null) {
                    throw new ClassCastException();
                }
                zzah.checkNotNull(result);
                ((TaskCompletionSource) this.zab).setResult(null);
                return;
            default:
                ((Map) ((RealStrongMemoryCache) this.zab).weakMemoryCache).remove(this.zaa);
                return;
        }
    }

    public zap(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, Path.Companion companion) {
        this.zaa = basePendingResult;
        this.zab = taskCompletionSource;
    }
}
