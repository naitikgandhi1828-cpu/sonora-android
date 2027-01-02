package com.sonora.player.drive;

import com.sonora.player.drive.DriveError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$refreshedToken$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ String $replacing;
    public Mutex L$0;
    public GoogleDriveAuth L$1;
    public String L$2;
    public int label;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$refreshedToken$2(GoogleDriveAuth googleDriveAuth, String str, Continuation continuation) {
        super(1, continuation);
        this.this$0 = googleDriveAuth;
        this.$replacing = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new GoogleDriveAuth$refreshedToken$2(this.this$0, this.$replacing, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        GoogleDriveAuth googleDriveAuth;
        MutexImpl mutexImpl;
        String str;
        String access$freshToken;
        Throwable th;
        ?? r10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                googleDriveAuth = this.this$0;
                if (!googleDriveAuth.isSignedIn()) {
                    if (googleDriveAuth.getNeedsSignIn()) {
                        throw DriveError.SignInExpired.INSTANCE;
                    }
                    throw DriveError.NotConnected.INSTANCE;
                }
                mutexImpl = googleDriveAuth.tokenLock;
                this.L$0 = mutexImpl;
                this.L$1 = googleDriveAuth;
                str = this.$replacing;
                this.L$2 = str;
                this.label = 1;
                if (mutexImpl.lock(null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r10 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r10 = r10;
                            access$freshToken = (String) obj;
                            mutexImpl = r10;
                            mutexImpl.unlock(null);
                            return access$freshToken;
                        } catch (Throwable th2) {
                            th = th2;
                            ((MutexImpl) r10).unlock(null);
                            throw th;
                        }
                    }
                    GoogleDriveAuth googleDriveAuth2 = this.L$1;
                    ?? r4 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        googleDriveAuth = googleDriveAuth2;
                        mutexImpl = r4;
                        this.L$0 = mutexImpl;
                        this.L$1 = null;
                        this.label = 3;
                        obj = GoogleDriveAuth.access$renew(googleDriveAuth, this);
                        if (obj != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        r10 = mutexImpl;
                        access$freshToken = (String) obj;
                        mutexImpl = r10;
                        mutexImpl.unlock(null);
                        return access$freshToken;
                    } catch (Throwable th3) {
                        th = th3;
                        r10 = r4;
                        ((MutexImpl) r10).unlock(null);
                        throw th;
                    }
                }
                String str2 = this.L$2;
                GoogleDriveAuth googleDriveAuth3 = this.L$1;
                ?? r6 = this.L$0;
                ResultKt.throwOnFailure(obj);
                googleDriveAuth = googleDriveAuth3;
                str = str2;
                mutexImpl = r6;
            }
            access$freshToken = GoogleDriveAuth.access$freshToken(googleDriveAuth);
            if (access$freshToken == null || access$freshToken.equals(str)) {
                try {
                    googleDriveAuth.accessToken = null;
                    googleDriveAuth.accessExpiry = 0L;
                    this.L$0 = mutexImpl;
                    this.L$1 = googleDriveAuth;
                    this.L$2 = null;
                    this.label = 2;
                    try {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        Object withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new GoogleDriveAuth$forgetInPlayServices$2(googleDriveAuth, str, null), this);
                        if (withContext != coroutineSingletons) {
                            withContext = Unit.INSTANCE;
                        }
                        if (withContext == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        this.L$0 = mutexImpl;
                        this.L$1 = null;
                        this.label = 3;
                        obj = GoogleDriveAuth.access$renew(googleDriveAuth, this);
                        if (obj != coroutineSingletons) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        r10 = mutexImpl;
                        ((MutexImpl) r10).unlock(null);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            mutexImpl.unlock(null);
            return access$freshToken;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
