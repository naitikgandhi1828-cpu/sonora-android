package com.sonora.player.drive;

import com.google.android.gms.auth.GoogleAuthUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$forgetInPlayServices$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $token;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$forgetInPlayServices$2(GoogleDriveAuth googleDriveAuth, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = googleDriveAuth;
        this.$token = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GoogleDriveAuth$forgetInPlayServices$2 googleDriveAuth$forgetInPlayServices$2 = new GoogleDriveAuth$forgetInPlayServices$2(this.this$0, this.$token, continuation);
        googleDriveAuth$forgetInPlayServices$2.L$0 = obj;
        return googleDriveAuth$forgetInPlayServices$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveAuth$forgetInPlayServices$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        GoogleDriveAuth googleDriveAuth = this.this$0;
        try {
            GoogleAuthUtil.clearToken(googleDriveAuth.appContext, this.$token);
            createFailure = Unit.INSTANCE;
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        return new Result(createFailure);
    }
}
