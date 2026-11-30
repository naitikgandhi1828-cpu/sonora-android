package com.sonora.player.drive;

import android.app.PendingIntent;
import android.os.SystemClock;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.sonora.player.drive.DriveError;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$signIn$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ boolean $fullAccess;
    public int I$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$signIn$2(boolean z, GoogleDriveAuth googleDriveAuth, Continuation continuation) {
        super(1, continuation);
        this.$fullAccess = z;
        this.this$0 = googleDriveAuth;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new GoogleDriveAuth$signIn$2(this.$fullAccess, this.this$0, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0073  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean isSignedIn;
        AuthorizationResult authorizationResult;
        int i2;
        boolean z;
        Object createFailure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        boolean z2 = this.$fullAccess;
        GoogleDriveAuth googleDriveAuth = this.this$0;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = z2 ? "https://www.googleapis.com/auth/drive" : "https://www.googleapis.com/auth/drive.readonly";
            String playServicesProblem = googleDriveAuth.playServicesProblem();
            if (playServicesProblem != null) {
                throw new DriveError.SignInFailed(playServicesProblem);
            }
            i = googleDriveAuth.generation;
            isSignedIn = googleDriveAuth.isSignedIn();
            this.I$0 = i;
            this.Z$0 = isSignedIn;
            this.label = 1;
            obj = googleDriveAuth.authorize(str, isSignedIn, false, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$0;
                i2 = this.I$0;
                ResultKt.throwOnFailure(obj);
                authorizationResult = (AuthorizationResult) obj;
                i = i2;
                isSignedIn = z;
                if (authorizationResult.zbf == null) {
                    throw DriveError.BadResponse.INSTANCE;
                }
                googleDriveAuth.getClass();
                try {
                    createFailure = authorizationResult.zbd;
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                if (createFailure instanceof Result.Failure) {
                    createFailure = null;
                }
                Iterable iterable = (List) createFailure;
                if (iterable == null) {
                    iterable = EmptyList.INSTANCE;
                }
                Set set = CollectionsKt.toSet(iterable);
                if (!set.isEmpty()) {
                    if (!set.contains("https://www.googleapis.com/auth/drive.readonly") && !set.contains("https://www.googleapis.com/auth/drive")) {
                        throw new DriveError.SignInFailed("Sonora wasn't given permission to see your Drive files. Connect again and allow access to Google Drive.");
                    }
                    if (z2 && !set.contains("https://www.googleapis.com/auth/drive")) {
                        throw new DriveError.SignInFailed("Google didn't give Sonora permission to delete files. Try again and allow it.");
                    }
                }
                String str2 = authorizationResult.zbb;
                if (str2 != null) {
                    if (str2.length() <= 0) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        if (googleDriveAuth.generation != i) {
                            throw DriveError.Cancelled.INSTANCE;
                        }
                        googleDriveAuth.accessToken = str2;
                        googleDriveAuth.accessExpiry = SystemClock.elapsedRealtime() + 300000;
                        if (!isSignedIn) {
                            GoogleDriveAuth.access$rememberAccount(googleDriveAuth, null, null);
                        }
                        googleDriveAuth.markSignedIn();
                        return Unit.INSTANCE;
                    }
                }
                throw DriveError.BadResponse.INSTANCE;
            }
            boolean z3 = this.Z$0;
            int i4 = this.I$0;
            ResultKt.throwOnFailure(obj);
            isSignedIn = z3;
            i = i4;
        }
        authorizationResult = (AuthorizationResult) obj;
        PendingIntent pendingIntent = authorizationResult.zbf;
        if (pendingIntent != null) {
            if (pendingIntent == null) {
                throw DriveError.BadResponse.INSTANCE;
            }
            this.I$0 = i;
            this.Z$0 = isSignedIn;
            this.label = 2;
            obj = GoogleDriveAuth.access$askUser(googleDriveAuth, pendingIntent, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            i2 = i;
            z = isSignedIn;
            authorizationResult = (AuthorizationResult) obj;
            i = i2;
            isSignedIn = z;
        }
        if (authorizationResult.zbf == null) {
        }
    }
}
