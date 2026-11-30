package com.sonora.player.drive;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$refreshAccount$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ DriveAPI $api;
    public int I$0;
    public int label;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$refreshAccount$2(GoogleDriveAuth googleDriveAuth, DriveAPI driveAPI, Continuation continuation) {
        super(1, continuation);
        this.this$0 = googleDriveAuth;
        this.$api = driveAPI;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new GoogleDriveAuth$refreshAccount$2(this.this$0, this.$api, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        GoogleDriveAuth googleDriveAuth = this.this$0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int i3 = googleDriveAuth.generation;
            this.I$0 = i3;
            this.label = 1;
            Object account = this.$api.account(this);
            if (account == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = account;
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
        }
        DriveAccount driveAccount = (DriveAccount) obj;
        if (googleDriveAuth.generation == i && googleDriveAuth.isSignedIn()) {
            GoogleDriveAuth.access$rememberAccount(googleDriveAuth, driveAccount.email, driveAccount.name);
        }
        return Unit.INSTANCE;
    }
}
