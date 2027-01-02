package com.sonora.player.drive;

import android.content.IntentSender;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.sonora.player.drive.DriveError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class DriveAuthHostKt$DriveAuthHost$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ GoogleDriveAuth $auth;
    public final /* synthetic */ ManagedActivityResultLauncher $launcher;
    public final /* synthetic */ DriveConsentRequest $request;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAuthHostKt$DriveAuthHost$2$1(DriveConsentRequest driveConsentRequest, GoogleDriveAuth googleDriveAuth, ManagedActivityResultLauncher managedActivityResultLauncher, Continuation continuation) {
        super(2, continuation);
        this.$request = driveConsentRequest;
        this.$auth = googleDriveAuth;
        this.$launcher = managedActivityResultLauncher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DriveAuthHostKt$DriveAuthHost$2$1(this.$request, this.$auth, this.$launcher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DriveAuthHostKt$DriveAuthHost$2$1 driveAuthHostKt$DriveAuthHost$2$1 = (DriveAuthHostKt$DriveAuthHost$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        driveAuthHostKt$DriveAuthHost$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        DriveConsentRequest driveConsentRequest = this.$request;
        if (driveConsentRequest != null && driveConsentRequest == this.$auth.getPendingConsent() && !driveConsentRequest.claimed) {
            CompletableDeferredImpl completableDeferredImpl = driveConsentRequest.answer;
            if (!completableDeferredImpl.isCompleted()) {
                driveConsentRequest.claimed = true;
                try {
                    ManagedActivityResultLauncher managedActivityResultLauncher = this.$launcher;
                    IntentSender intentSender = driveConsentRequest.intent.getIntentSender();
                    Intrinsics.checkNotNullExpressionValue(intentSender, "getIntentSender(...)");
                    managedActivityResultLauncher.launch(new IntentSenderRequest(intentSender, null, 0, 0));
                } catch (Exception unused) {
                    completableDeferredImpl.completeExceptionally(new DriveError.SignInFailed("Couldn't open the Google sign-in page."));
                }
            }
        }
        return Unit.INSTANCE;
    }
}
