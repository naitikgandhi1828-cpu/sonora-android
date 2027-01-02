package com.sonora.player.audio;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class AudioSessionManager$refreshCarConnection$1$connected$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $app;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSessionManager$refreshCarConnection$1$connected$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSessionManager$refreshCarConnection$1$connected$1 audioSessionManager$refreshCarConnection$1$connected$1 = new AudioSessionManager$refreshCarConnection$1$connected$1(this.$app, continuation);
        audioSessionManager$refreshCarConnection$1$connected$1.L$0 = obj;
        return audioSessionManager$refreshCarConnection$1$connected$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSessionManager$refreshCarConnection$1$connected$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        try {
            Cursor query = this.$app.getContentResolver().query(Uri.parse("content://androidx.car.app.connection"), new String[]{"CarConnectionState"}, null, null, null);
            boolean z = false;
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("CarConnectionState");
                    if (query.moveToFirst() && columnIndex >= 0) {
                        if (query.getInt(columnIndex) == 2) {
                            z = true;
                        }
                    }
                    CloseableKt.closeFinally(query, null);
                } finally {
                }
            }
            createFailure = Boolean.valueOf(z);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        return createFailure instanceof Result.Failure ? Boolean.FALSE : createFailure;
    }
}
