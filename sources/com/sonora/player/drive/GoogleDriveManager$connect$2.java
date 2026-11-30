package com.sonora.player.drive;

import android.content.Context;
import android.os.BatteryManager;
import android.os.PowerManager;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Haptics;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.StandaloneCoroutine;

/* loaded from: classes.dex */
public final class GoogleDriveManager$connect$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GoogleDriveManager$connect$2(GoogleDriveManager googleDriveManager, Continuation continuation, int i) {
        super(1, continuation);
        this.$r8$classId = i;
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GoogleDriveManager$connect$2(this.this$0, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new GoogleDriveManager$connect$2(this.this$0, continuation, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                return new GoogleDriveManager$connect$2(this.this$0, continuation, 2).invokeSuspend(Unit.INSTANCE);
            case 3:
                return new GoogleDriveManager$connect$2(this.this$0, continuation, 3).invokeSuspend(Unit.INSTANCE);
            case 4:
                return new GoogleDriveManager$connect$2(this.this$0, continuation, 4).invokeSuspend(Unit.INSTANCE);
            default:
                return new GoogleDriveManager$connect$2(this.this$0, continuation, 5).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Type inference failed for: r9v27, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StandaloneCoroutine standaloneCoroutine;
        Object obj2;
        Object obj3;
        boolean booleanValue;
        int i;
        DriveLibraryStatus libraryStatus;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                Unit unit = Unit.INSTANCE;
                GoogleDriveManager googleDriveManager = this.this$0;
                Continuation continuation = null;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (googleDriveManager.getAuthState() != GoogleDriveManager.AuthState.connecting) {
                        this.label = 1;
                        GoogleDriveAuth googleDriveAuth = googleDriveManager.signIn;
                        googleDriveAuth.getClass();
                        obj = GoogleDriveAuth.onMain(new GoogleDriveAuth$connect$2(googleDriveAuth, continuation, 0), this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                } else if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        googleDriveManager.listingCache.clear();
                        googleDriveManager.platform.getClass();
                        Haptics.success();
                        this.label = 2;
                        Object onMain = googleDriveManager.onMain(new GoogleDriveAuth$setDeleteAllowed$2(googleDriveManager, true, null), this);
                        if (onMain != coroutineSingletons) {
                            onMain = unit;
                        }
                        if (onMain == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i3 = this.label;
                GoogleDriveManager googleDriveManager2 = this.this$0;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    StandaloneCoroutine standaloneCoroutine2 = googleDriveManager2.startUp;
                    this.label = 1;
                    if (standaloneCoroutine2.join(this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i3 != 1 && i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                do {
                    standaloneCoroutine = googleDriveManager2.finishJob;
                    if (standaloneCoroutine == null || standaloneCoroutine.isCompleted()) {
                        return Unit.INSTANCE;
                    }
                    this.label = 2;
                } while (standaloneCoroutine.join(this) != coroutineSingletons2);
                return coroutineSingletons2;
            case 2:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = this.label;
                Unit unit2 = Unit.INSTANCE;
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GoogleDriveManager googleDriveManager3 = this.this$0;
                    googleDriveManager3.cancelAll();
                    googleDriveManager3.listingCache.clear();
                    googleDriveManager3.didCheckAccount = false;
                    this.label = 1;
                    GoogleDriveAuth googleDriveAuth2 = googleDriveManager3.signIn;
                    googleDriveAuth2.getClass();
                    Object onMain2 = GoogleDriveAuth.onMain(new GoogleDriveAuth$connect$2(googleDriveAuth2, null, 1), this);
                    if (onMain2 != coroutineSingletons3) {
                        onMain2 = unit2;
                    }
                    if (onMain2 == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit2;
            case 3:
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = this.label;
                Unit unit3 = Unit.INSTANCE;
                GoogleDriveManager googleDriveManager4 = this.this$0;
                boolean z = false;
                AndroidDrivePlatform androidDrivePlatform = googleDriveManager4.platform;
                if (i5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) androidDrivePlatform.settings.driveSyncOnLaunch$delegate.getValue(AppSettings.$$delegatedProperties[83])).booleanValue()) {
                        this.label = 1;
                        Object onMain3 = googleDriveManager4.onMain(new GoogleDriveManager$connect$2(googleDriveManager4, z ? 1 : 0, 1), this);
                        if (onMain3 != coroutineSingletons4) {
                            onMain3 = unit3;
                        }
                        if (onMain3 == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    }
                    return unit3;
                }
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (googleDriveManager4.isConnected() && !googleDriveManager4.getSyncedFolders().isEmpty() && googleDriveManager4.getActivity() == GoogleDriveManager.Activity.idle) {
                    androidDrivePlatform.getClass();
                    try {
                        Object systemService = androidDrivePlatform.appContext.getSystemService("power");
                        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                        obj2 = Boolean.valueOf(powerManager != null && powerManager.isPowerSaveMode());
                    } catch (Throwable th) {
                        obj2 = ResultKt.createFailure(th);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z2 = obj2 instanceof Result.Failure;
                    Object obj4 = obj2;
                    if (z2) {
                        obj4 = bool;
                    }
                    if (!((Boolean) obj4).booleanValue()) {
                        if (androidDrivePlatform.settings.getBatterySaverActive()) {
                            try {
                                Object systemService2 = androidDrivePlatform.appContext.getSystemService("batterymanager");
                                BatteryManager batteryManager = systemService2 instanceof BatteryManager ? (BatteryManager) systemService2 : null;
                                obj3 = Boolean.valueOf(batteryManager != null && batteryManager.isCharging());
                            } catch (Throwable th2) {
                                obj3 = ResultKt.createFailure(th2);
                            }
                            Boolean bool2 = Boolean.FALSE;
                            boolean z3 = obj3 instanceof Result.Failure;
                            Object obj5 = obj3;
                            if (z3) {
                                obj5 = bool2;
                            }
                            booleanValue = ((Boolean) obj5).booleanValue();
                        } else {
                            booleanValue = true;
                        }
                        if (booleanValue) {
                            Context context = androidDrivePlatform.appContext;
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (DriveNetwork.wifiNetwork(context) != null) {
                                googleDriveManager4.syncNow(true, true);
                            }
                        }
                    }
                }
                return unit3;
            case 4:
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = this.label;
                Unit unit4 = Unit.INSTANCE;
                GoogleDriveManager.Activity activity = GoogleDriveManager.Activity.idle;
                GoogleDriveManager googleDriveManager5 = this.this$0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    i = 0;
                }
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    googleDriveManager5.getClass();
                    Object onMain4 = googleDriveManager5.onMain(new GoogleDriveManager$connect$2(googleDriveManager5, null, 1), this);
                    if (onMain4 != coroutineSingletons5) {
                        onMain4 = unit4;
                    }
                    if (onMain4 == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            ResultKt.throwOnFailure(obj);
                            this.label = 3;
                            obj = googleDriveManager5.bringMissingIntoLibrary(this);
                            if (obj == coroutineSingletons5) {
                                return coroutineSingletons5;
                            }
                            i = ((Number) obj).intValue();
                            if (i > 0) {
                                googleDriveManager5.unsettled = false;
                                googleDriveManager5.index.settle();
                            }
                            return unit4;
                        }
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        i = ((Number) obj).intValue();
                        if (i > 0 && googleDriveManager5.getActivity() == activity && !googleDriveManager5.isFinishing && googleDriveManager5.recovered && googleDriveManager5.pendingPaths.isEmpty() && (libraryStatus = googleDriveManager5.libraryStatus()) != null && libraryStatus.missing == 0) {
                            googleDriveManager5.unsettled = false;
                            googleDriveManager5.index.settle();
                        }
                        return unit4;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (googleDriveManager5.getActivity() == activity && !googleDriveManager5.isFinishing) {
                    this.label = 2;
                    if (googleDriveManager5.ensureRecovered(this) == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                    this.label = 3;
                    obj = googleDriveManager5.bringMissingIntoLibrary(this);
                    if (obj == coroutineSingletons5) {
                    }
                    i = ((Number) obj).intValue();
                    if (i > 0) {
                    }
                }
                return unit4;
            default:
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i7 = this.label;
                Unit unit5 = Unit.INSTANCE;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GoogleDriveManager googleDriveManager6 = this.this$0;
                    GoogleDriveAuth googleDriveAuth3 = googleDriveManager6.signIn;
                    this.label = 1;
                    googleDriveAuth3.getClass();
                    Object onMain5 = GoogleDriveAuth.onMain(new GoogleDriveAuth$refreshAccount$2(googleDriveAuth3, googleDriveManager6.api, null), this);
                    if (onMain5 != coroutineSingletons6) {
                        onMain5 = unit5;
                    }
                    if (onMain5 == coroutineSingletons6) {
                        return coroutineSingletons6;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit5;
        }
    }
}
