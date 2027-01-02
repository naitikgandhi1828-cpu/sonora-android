package com.sonora.player.drive;

import androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2;
import androidx.compose.material3.internal.AnchoredDraggableState$targetValue$2;
import androidx.compose.material3.internal.Strings_androidKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveError;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$accessToken$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ int $r8$classId = 1;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$accessToken$2(AnchoredDraggableState anchoredDraggableState, Object obj, AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2, Continuation continuation) {
        super(1, continuation);
        this.L$0 = anchoredDraggableState;
        this.L$1 = obj;
        this.this$0 = anchoredDraggableKt$animateTo$2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GoogleDriveAuth$accessToken$2((GoogleDriveAuth) this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new GoogleDriveAuth$accessToken$2((AnchoredDraggableState) this.L$0, this.L$1, (AnchoredDraggableKt$animateTo$2) this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            default:
                return new GoogleDriveAuth$accessToken$2((GoogleDriveManager) this.L$1, (String) this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GoogleDriveAuth googleDriveAuth;
        MutexImpl mutexImpl;
        Throwable th;
        ?? r8;
        String access$freshToken;
        Iterator it;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        googleDriveAuth = (GoogleDriveAuth) this.this$0;
                        if (!googleDriveAuth.isSignedIn()) {
                            if (googleDriveAuth.getNeedsSignIn()) {
                                throw DriveError.SignInExpired.INSTANCE;
                            }
                            throw DriveError.NotConnected.INSTANCE;
                        }
                        String access$freshToken2 = GoogleDriveAuth.access$freshToken(googleDriveAuth);
                        if (access$freshToken2 != null) {
                            return access$freshToken2;
                        }
                        mutexImpl = googleDriveAuth.tokenLock;
                        this.L$0 = mutexImpl;
                        this.L$1 = googleDriveAuth;
                        this.label = 1;
                        if (mutexImpl.lock(null, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r8 = (Mutex) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                r8 = r8;
                                access$freshToken = (String) obj;
                                mutexImpl = r8;
                                mutexImpl.unlock(null);
                                return access$freshToken;
                            } catch (Throwable th2) {
                                th = th2;
                                ((MutexImpl) r8).unlock(null);
                                throw th;
                            }
                        }
                        googleDriveAuth = (GoogleDriveAuth) this.L$1;
                        ?? r3 = (Mutex) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutexImpl = r3;
                    }
                    access$freshToken = GoogleDriveAuth.access$freshToken(googleDriveAuth);
                    if (access$freshToken == null) {
                        this.L$0 = mutexImpl;
                        this.L$1 = null;
                        this.label = 2;
                        Object access$renew = GoogleDriveAuth.access$renew(googleDriveAuth, this);
                        if (access$renew == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        MutexImpl mutexImpl2 = mutexImpl;
                        obj = access$renew;
                        r8 = mutexImpl2;
                        access$freshToken = (String) obj;
                        mutexImpl = r8;
                    }
                    mutexImpl.unlock(null);
                    return access$freshToken;
                } catch (Throwable th3) {
                    MutexImpl mutexImpl3 = mutexImpl;
                    th = th3;
                    r8 = mutexImpl3;
                    ((MutexImpl) r8).unlock(null);
                    throw th;
                }
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.L$1;
                    AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) this.L$0;
                    anchoredDraggableState.setDragTarget(obj2);
                    AnchoredDraggableState$targetValue$2 anchoredDraggableState$targetValue$2 = new AnchoredDraggableState$targetValue$2(anchoredDraggableState, 2);
                    AnchoredDraggableState$anchoredDrag$4$2 anchoredDraggableState$anchoredDrag$4$2 = new AnchoredDraggableState$anchoredDrag$4$2((AnchoredDraggableKt$animateTo$2) this.this$0, anchoredDraggableState, null);
                    this.label = 1;
                    if (Strings_androidKt.access$restartable(anchoredDraggableState$targetValue$2, anchoredDraggableState$anchoredDrag$4$2, this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i3 = this.label;
                GoogleDriveManager googleDriveManager = (GoogleDriveManager) this.L$1;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!googleDriveManager.signIn.getDeleteAllowed()) {
                        throw new DriveError.Api("Deleting from Google Drive is switched off. Switch on “Allow deleting from Drive” on the Google Drive screen.");
                    }
                    String forLocalPath = (String) this.this$0;
                    Intrinsics.checkNotNullParameter(forLocalPath, "forLocalPath");
                    it = googleDriveManager.index.driveFileIDs(forLocalPath).iterator();
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    GoogleDriveManager$moveToBin$2$1 googleDriveManager$moveToBin$2$1 = new GoogleDriveManager$moveToBin$2$1(googleDriveManager, (String) it.next(), null, 0);
                    this.L$0 = it;
                    this.label = 1;
                    if (googleDriveManager.withDrive(googleDriveManager$moveToBin$2$1, this) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                }
                googleDriveManager.listingCache.clear();
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$accessToken$2(GoogleDriveAuth googleDriveAuth, Continuation continuation) {
        super(1, continuation);
        this.this$0 = googleDriveAuth;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$accessToken$2(GoogleDriveManager googleDriveManager, String str, Continuation continuation) {
        super(1, continuation);
        this.L$1 = googleDriveManager;
        this.this$0 = str;
    }
}
