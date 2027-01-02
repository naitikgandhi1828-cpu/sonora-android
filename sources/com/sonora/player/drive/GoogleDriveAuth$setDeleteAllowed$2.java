package com.sonora.player.drive;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.ui.common.Haptics;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$setDeleteAllowed$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ boolean $on;
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$setDeleteAllowed$2(GoogleDriveManager googleDriveManager, boolean z, Continuation continuation) {
        super(1, continuation);
        this.$r8$classId = 1;
        this.this$0 = googleDriveManager;
        this.$on = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GoogleDriveAuth$setDeleteAllowed$2(this.$on, (GoogleDriveAuth) this.this$0, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new GoogleDriveAuth$setDeleteAllowed$2((GoogleDriveManager) this.this$0, this.$on, continuation).invokeSuspend(Unit.INSTANCE);
            default:
                return new GoogleDriveAuth$setDeleteAllowed$2(this.$on, (GoogleDriveManager) this.this$0, continuation, 2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        z = false;
        z = false;
        Continuation continuation = null;
        boolean z2 = this.$on;
        Object obj2 = this.this$0;
        Object obj3 = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i = this.label;
                GoogleDriveAuth googleDriveAuth = (GoogleDriveAuth) obj2;
                try {
                    try {
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        int i2 = DriveError.$r8$clinit;
                        if (!Bitmaps.isCancellation(e2)) {
                            googleDriveAuth.setErrorText(GoogleDriveAuth.access$describe(googleDriveAuth, e2));
                        }
                        if (e2.equals(DriveError.NotSetUp.INSTANCE)) {
                            googleDriveAuth.rememberNeedsSetUp(true);
                        }
                        googleDriveAuth.isChangingPermission$delegate.setValue(Boolean.FALSE);
                    }
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (z2 != googleDriveAuth.getDeleteAllowed()) {
                            ParcelableSnapshotMutableState parcelableSnapshotMutableState = googleDriveAuth.isChangingPermission$delegate;
                            if (!((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                                if (!z2) {
                                    googleDriveAuth.deleteAllowed$delegate.setValue(Boolean.FALSE);
                                    googleDriveAuth.settings.putBoolean("drive.deleteAllowed", false);
                                } else if (googleDriveAuth.isSignedIn()) {
                                    googleDriveAuth.setErrorText(null);
                                    parcelableSnapshotMutableState.setValue(Boolean.TRUE);
                                    this.label = 1;
                                    Object onMain = GoogleDriveAuth.onMain(new GoogleDriveAuth$signIn$2(true, googleDriveAuth, null), this);
                                    if (onMain == coroutineSingletons) {
                                        obj3 = onMain;
                                    }
                                    if (obj3 == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    googleDriveAuth.setErrorText(DriveError.NotConnected.INSTANCE.getErrorDescription());
                                }
                            }
                            return Boolean.valueOf(z);
                        }
                        z = true;
                        return Boolean.valueOf(z);
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    googleDriveAuth.deleteAllowed$delegate.setValue(Boolean.TRUE);
                    googleDriveAuth.settings.putBoolean("drive.deleteAllowed", true);
                    googleDriveAuth.isChangingPermission$delegate.setValue(Boolean.FALSE);
                    z = true;
                    return Boolean.valueOf(z);
                } catch (Throwable th) {
                    googleDriveAuth.isChangingPermission$delegate.setValue(Boolean.FALSE);
                    throw th;
                }
            case 1:
                int i3 = this.label;
                GoogleDriveManager googleDriveManager = (GoogleDriveManager) obj2;
                try {
                } catch (CancellationException e3) {
                    googleDriveManager.didCheckAccount = false;
                    throw e3;
                } catch (Exception e4) {
                    if (!e4.equals(DriveError.SignInExpired.INSTANCE)) {
                        googleDriveManager.didCheckAccount = false;
                    }
                }
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (googleDriveManager.getAuthState() == GoogleDriveManager.AuthState.connected && (z2 || !googleDriveManager.didCheckAccount)) {
                        googleDriveManager.didCheckAccount = true;
                        GoogleDriveManager$connect$2 googleDriveManager$connect$2 = new GoogleDriveManager$connect$2(googleDriveManager, continuation, 5);
                        this.label = 1;
                        if (googleDriveManager.withDrive(googleDriveManager$connect$2, this) == coroutineSingletons) {
                            obj3 = coroutineSingletons;
                        }
                    }
                    return obj3;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj3;
            default:
                int i4 = this.label;
                GoogleDriveManager googleDriveManager2 = (GoogleDriveManager) obj2;
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GoogleDriveAuth googleDriveAuth2 = googleDriveManager2.signIn;
                    if (z2 == googleDriveAuth2.getDeleteAllowed() || ((Boolean) googleDriveAuth2.isChangingPermission$delegate.getValue()).booleanValue()) {
                        return obj3;
                    }
                    this.label = 1;
                    googleDriveAuth2.getClass();
                    obj = GoogleDriveAuth.onMain(new GoogleDriveAuth$setDeleteAllowed$2(z2, googleDriveAuth2, continuation, z ? 1 : 0), this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (!((Boolean) obj).booleanValue() || !z2) {
                    return obj3;
                }
                googleDriveManager2.platform.getClass();
                Haptics.success();
                return obj3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GoogleDriveAuth$setDeleteAllowed$2(boolean z, Object obj, Continuation continuation, int i) {
        super(1, continuation);
        this.$r8$classId = i;
        this.$on = z;
        this.this$0 = obj;
    }
}
