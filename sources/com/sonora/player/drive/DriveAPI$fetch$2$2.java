package com.sonora.player.drive;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.zzw;
import com.sonora.player.drive.DriveAPI;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class DriveAPI$fetch$2$2 implements Callback, OnCompleteListener {
    public final /* synthetic */ CancellableContinuationImpl $continuation;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DriveAPI$fetch$2$2(CancellableContinuationImpl cancellableContinuationImpl, int i) {
        this.$r8$classId = i;
        this.$continuation = cancellableContinuationImpl;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(zzw zzwVar) {
        Exception exception = zzwVar.getException();
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (exception == null) {
            cancellableContinuationImpl.resumeWith(zzwVar.getResult());
        } else {
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(exception));
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(RealCall call, IOException iOException) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(call, "call");
                boolean z = call.canceled;
                CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
                if (!z) {
                    cancellableContinuationImpl.resumeWith(ResultKt.createFailure(iOException));
                    break;
                } else {
                    cancellableContinuationImpl.cancel(null);
                    break;
                }
            default:
                Intrinsics.checkNotNullParameter(call, "call");
                this.$continuation.resumeWith(Unit.INSTANCE);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:8:0x001b, B:10:0x0023, B:12:0x002d, B:14:0x0033, B:18:0x0041, B:19:0x0051, B:21:0x0059, B:22:0x0061, B:35:0x005e), top: B:7:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:8:0x001b, B:10:0x0023, B:12:0x002d, B:14:0x0033, B:18:0x0041, B:19:0x0051, B:21:0x0059, B:22:0x0061, B:35:0x005e), top: B:7:0x001b, outer: #0 }] */
    @Override // okhttp3.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(RealCall call, Response response) {
        Object createFailure;
        Throwable m708exceptionOrNullimpl;
        String header$default;
        Long l;
        String obj;
        Long longOrNull;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(call, "call");
                try {
                    try {
                        header$default = Response.header$default("Retry-After", response);
                    } finally {
                    }
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                if (header$default != null && (obj = StringsKt.trim(header$default).toString()) != null && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(obj)) != null) {
                    if (longOrNull.longValue() < 0) {
                        longOrNull = null;
                    }
                    if (longOrNull != null) {
                        l = Long.valueOf(longOrNull.longValue() * 1000);
                        int i = response.code;
                        ResponseBody responseBody = response.body;
                        createFailure = new DriveAPI.Fetched(i, responseBody == null ? responseBody.bytes() : new byte[0], l);
                        CloseableKt.closeFinally(response, null);
                        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
                        m708exceptionOrNullimpl = Result.m708exceptionOrNullimpl(createFailure);
                        if (m708exceptionOrNullimpl != null) {
                            cancellableContinuationImpl.resumeWith((DriveAPI.Fetched) createFailure);
                            return;
                        } else if (call.canceled) {
                            cancellableContinuationImpl.cancel(null);
                            return;
                        } else {
                            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(m708exceptionOrNullimpl));
                            return;
                        }
                    }
                }
                l = null;
                int i2 = response.code;
                ResponseBody responseBody2 = response.body;
                createFailure = new DriveAPI.Fetched(i2, responseBody2 == null ? responseBody2.bytes() : new byte[0], l);
                CloseableKt.closeFinally(response, null);
                CancellableContinuationImpl cancellableContinuationImpl2 = this.$continuation;
                m708exceptionOrNullimpl = Result.m708exceptionOrNullimpl(createFailure);
                if (m708exceptionOrNullimpl != null) {
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(call, "call");
                response.close();
                this.$continuation.resumeWith(Unit.INSTANCE);
                return;
        }
    }
}
