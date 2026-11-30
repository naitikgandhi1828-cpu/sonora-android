package com.sonora.player.drive;

import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveError;
import com.sonora.player.ui.drive.DriveBrowserState;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$connect$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GoogleDriveAuth$connect$2(Object obj, Continuation continuation, int i) {
        super(1, continuation);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GoogleDriveAuth$connect$2((GoogleDriveAuth) this.this$0, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new GoogleDriveAuth$connect$2((GoogleDriveAuth) this.this$0, continuation, 1).invokeSuspend(Unit.INSTANCE);
            default:
                return new GoogleDriveAuth$connect$2((DriveBrowserState) this.this$0, continuation, 2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompletableDeferredImpl completableDeferredImpl;
        boolean z = false;
        Object obj2 = Unit.INSTANCE;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj4 = this.this$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i = this.label;
                GoogleDriveAuth googleDriveAuth = (GoogleDriveAuth) obj4;
                try {
                    try {
                        try {
                        } catch (CancellationException e) {
                            throw e;
                        }
                    } catch (Exception e2) {
                        int i2 = DriveError.$r8$clinit;
                        if (!Bitmaps.isCancellation(e2)) {
                            googleDriveAuth.setErrorText(GoogleDriveAuth.access$describe(googleDriveAuth, e2));
                        }
                        if (e2.equals(DriveError.NotSetUp.INSTANCE)) {
                            googleDriveAuth.rememberNeedsSetUp(true);
                        }
                        googleDriveAuth.isConnecting$delegate.setValue(Boolean.FALSE);
                    }
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) googleDriveAuth.isConnecting$delegate.getValue()).booleanValue()) {
                            googleDriveAuth.setErrorText(null);
                            googleDriveAuth.isConnecting$delegate.setValue(Boolean.TRUE);
                            boolean deleteAllowed = googleDriveAuth.getDeleteAllowed();
                            this.label = 1;
                            Object onMain = GoogleDriveAuth.onMain(new GoogleDriveAuth$signIn$2(deleteAllowed, googleDriveAuth, null), this);
                            if (onMain == obj3) {
                                obj2 = onMain;
                            }
                            if (obj2 == obj3) {
                                return obj3;
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    googleDriveAuth.isConnecting$delegate.setValue(Boolean.FALSE);
                    z = true;
                    return Boolean.valueOf(z);
                } catch (Throwable th) {
                    googleDriveAuth.isConnecting$delegate.setValue(Boolean.FALSE);
                    throw th;
                }
            case 1:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                ResultKt.throwOnFailure(obj);
                GoogleDriveAuth googleDriveAuth2 = (GoogleDriveAuth) obj4;
                boolean isSignedIn = googleDriveAuth2.isSignedIn();
                String str = googleDriveAuth2.accessToken;
                String str2 = (String) googleDriveAuth2.accountEmail$delegate.getValue();
                boolean deleteAllowed2 = googleDriveAuth2.getDeleteAllowed();
                googleDriveAuth2.generation++;
                DriveConsentRequest pendingConsent = googleDriveAuth2.getPendingConsent();
                if (pendingConsent != null && (completableDeferredImpl = pendingConsent.answer) != null) {
                    completableDeferredImpl.completeExceptionally(DriveError.Cancelled.INSTANCE);
                }
                googleDriveAuth2.accessToken = null;
                googleDriveAuth2.accessExpiry = 0L;
                googleDriveAuth2.rememberSignedIn(false);
                googleDriveAuth2.rememberNeedsSignIn(false);
                GoogleDriveAuth.access$rememberAccount(googleDriveAuth2, null, null);
                googleDriveAuth2.setErrorText(null);
                if (!isSignedIn) {
                    return obj2;
                }
                NonCancellable nonCancellable = NonCancellable.INSTANCE;
                GoogleDriveAuth$signOut$2$1 googleDriveAuth$signOut$2$1 = new GoogleDriveAuth$signOut$2$1(str, (GoogleDriveAuth) obj4, deleteAllowed2, str2, null);
                this.label = 1;
                return JobKt.withContext(nonCancellable, googleDriveAuth$signOut$2$1, this) == obj3 ? obj3 : obj2;
            default:
                int i4 = this.label;
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    return ((DriveBrowserState) obj4).load(true, this) == obj3 ? obj3 : obj2;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj2;
        }
    }
}
