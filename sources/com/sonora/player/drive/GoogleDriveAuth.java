package com.sonora.player.drive;

import android.accounts.Account;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.SystemClock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Lifecycles;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.zba;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.internal.p000authapi.zbz;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.drive.DriveError;
import com.sonora.player.settings.AppSettings;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class GoogleDriveAuth {
    public long accessExpiry;
    public String accessToken;
    public final ParcelableSnapshotMutableState accountEmail$delegate;
    public final ParcelableSnapshotMutableState accountName$delegate;
    public final Context appContext;
    public final SynchronizedLazyImpl client$delegate;
    public final ParcelableSnapshotMutableState deleteAllowed$delegate;
    public final ParcelableSnapshotMutableState errorText$delegate;
    public int generation;
    public final ParcelableSnapshotMutableState hasEverConnected$delegate;
    public int hostCount;
    public final OkHttpClient http;
    public final ParcelableSnapshotMutableState isChangingPermission$delegate;
    public final ParcelableSnapshotMutableState isConnecting$delegate;
    public final ParcelableSnapshotMutableState isSignedIn$delegate;
    public final ParcelableSnapshotMutableState needsSetUp$delegate;
    public final ParcelableSnapshotMutableState needsSignIn$delegate;
    public final ParcelableSnapshotMutableState pendingConsent$delegate;
    public final ContextScope scope;
    public final AppSettings settings;
    public final SynchronizedLazyImpl signingSHA1$delegate;
    public final MutexImpl tokenLock;

    public GoogleDriveAuth(Application application, AppSettings appSettings) {
        final int i = 0;
        OkHttpClient http = (OkHttpClient) DriveAPI.sharedClient$delegate.getValue();
        Intrinsics.checkNotNullParameter(http, "http");
        this.settings = appSettings;
        this.http = http;
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
        SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        this.scope = JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate));
        this.client$delegate = ResultKt.lazy(new Function0(this) { // from class: com.sonora.player.drive.GoogleDriveAuth$$ExternalSyntheticLambda0
            public final /* synthetic */ GoogleDriveAuth f$0;

            {
                this.f$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0068  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() {
                Object createFailure;
                SigningInfo signingInfo;
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Context context = this.f$0.appContext;
                        zzah.checkNotNull(context);
                        return new zbz(context, new zba());
                    default:
                        GoogleDriveAuth googleDriveAuth = this.f$0;
                        try {
                            signingInfo = googleDriveAuth.appContext.getPackageManager().getPackageInfo(googleDriveAuth.appContext.getPackageName(), 134217728).signingInfo;
                        } catch (Throwable th) {
                            createFailure = ResultKt.createFailure(th);
                        }
                        if (signingInfo != null) {
                            Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                            if (apkContentsSigners != null) {
                                Signature signature = apkContentsSigners.length == 0 ? null : apkContentsSigners[apkContentsSigners.length - 1];
                                if (signature != null) {
                                    byte[] digest = MessageDigest.getInstance("SHA-1").digest(signature.toByteArray());
                                    Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                                    createFailure = ArraysKt.joinToString$default(digest, new App$$ExternalSyntheticLambda0(12));
                                    return (String) (createFailure instanceof Result.Failure ? null : createFailure);
                                }
                            }
                        }
                        createFailure = null;
                        return (String) (createFailure instanceof Result.Failure ? null : createFailure);
                }
            }
        });
        SharedPreferences sharedPreferences = appSettings.prefs;
        Boolean valueOf = Boolean.valueOf(sharedPreferences.getBoolean("drive.signedIn", false));
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.isSignedIn$delegate = AnchoredGroupPath.mutableStateOf(valueOf, neverEqualPolicy);
        this.needsSignIn$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(sharedPreferences.getBoolean("drive.needsReconnect", false)), neverEqualPolicy);
        this.hasEverConnected$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(sharedPreferences.getBoolean("drive.everConnected", false)), neverEqualPolicy);
        KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
        String string = appSettings.getString("drive.accountEmail", "");
        this.accountEmail$delegate = AnchoredGroupPath.mutableStateOf(string.length() <= 0 ? null : string, neverEqualPolicy);
        String string2 = appSettings.getString("drive.accountName", "");
        this.accountName$delegate = AnchoredGroupPath.mutableStateOf(string2.length() <= 0 ? null : string2, neverEqualPolicy);
        this.errorText$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        Boolean bool = Boolean.FALSE;
        this.isConnecting$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.deleteAllowed$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(sharedPreferences.getBoolean("drive.deleteAllowed", false)), neverEqualPolicy);
        this.isChangingPermission$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.needsSetUp$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(sharedPreferences.getBoolean("drive.needsSetUp", false)), neverEqualPolicy);
        this.pendingConsent$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.tokenLock = MutexKt.Mutex$default();
        final int i2 = 1;
        this.signingSHA1$delegate = ResultKt.lazy(new Function0(this) { // from class: com.sonora.player.drive.GoogleDriveAuth$$ExternalSyntheticLambda0
            public final /* synthetic */ GoogleDriveAuth f$0;

            {
                this.f$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0068  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() {
                Object createFailure;
                SigningInfo signingInfo;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Context context = this.f$0.appContext;
                        zzah.checkNotNull(context);
                        return new zbz(context, new zba());
                    default:
                        GoogleDriveAuth googleDriveAuth = this.f$0;
                        try {
                            signingInfo = googleDriveAuth.appContext.getPackageManager().getPackageInfo(googleDriveAuth.appContext.getPackageName(), 134217728).signingInfo;
                        } catch (Throwable th) {
                            createFailure = ResultKt.createFailure(th);
                        }
                        if (signingInfo != null) {
                            Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                            if (apkContentsSigners != null) {
                                Signature signature = apkContentsSigners.length == 0 ? null : apkContentsSigners[apkContentsSigners.length - 1];
                                if (signature != null) {
                                    byte[] digest = MessageDigest.getInstance("SHA-1").digest(signature.toByteArray());
                                    Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                                    createFailure = ArraysKt.joinToString$default(digest, new App$$ExternalSyntheticLambda0(12));
                                    return (String) (createFailure instanceof Result.Failure ? null : createFailure);
                                }
                            }
                        }
                        createFailure = null;
                        return (String) (createFailure instanceof Result.Failure ? null : createFailure);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$askUser(GoogleDriveAuth googleDriveAuth, PendingIntent pendingIntent, ContinuationImpl continuationImpl) {
        GoogleDriveAuth$askUser$1 googleDriveAuth$askUser$1;
        int i;
        DriveConsentRequest driveConsentRequest;
        Object awaitInternal;
        CompletableDeferredImpl completableDeferredImpl;
        googleDriveAuth.getClass();
        if (continuationImpl instanceof GoogleDriveAuth$askUser$1) {
            googleDriveAuth$askUser$1 = (GoogleDriveAuth$askUser$1) continuationImpl;
            int i2 = googleDriveAuth$askUser$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveAuth$askUser$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveAuth$askUser$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveAuth$askUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (googleDriveAuth.hostCount == 0) {
                        throw new DriveError.SignInFailed("Couldn't open the Google sign-in page.");
                    }
                    DriveConsentRequest pendingConsent = googleDriveAuth.getPendingConsent();
                    if (pendingConsent != null && (completableDeferredImpl = pendingConsent.answer) != null) {
                        completableDeferredImpl.completeExceptionally(DriveError.Cancelled.INSTANCE);
                    }
                    driveConsentRequest = new DriveConsentRequest(pendingIntent);
                    googleDriveAuth.pendingConsent$delegate.setValue(driveConsentRequest);
                    try {
                        CompletableDeferredImpl completableDeferredImpl2 = driveConsentRequest.answer;
                        googleDriveAuth$askUser$1.L$0 = googleDriveAuth;
                        googleDriveAuth$askUser$1.L$1 = driveConsentRequest;
                        googleDriveAuth$askUser$1.label = 1;
                        awaitInternal = completableDeferredImpl2.awaitInternal(googleDriveAuth$askUser$1);
                        if (awaitInternal == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (googleDriveAuth.getPendingConsent() == driveConsentRequest) {
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    DriveConsentRequest driveConsentRequest2 = googleDriveAuth$askUser$1.L$1;
                    GoogleDriveAuth googleDriveAuth2 = googleDriveAuth$askUser$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        driveConsentRequest = driveConsentRequest2;
                        googleDriveAuth = googleDriveAuth2;
                        awaitInternal = obj;
                    } catch (Throwable th2) {
                        driveConsentRequest = driveConsentRequest2;
                        googleDriveAuth = googleDriveAuth2;
                        th = th2;
                        if (googleDriveAuth.getPendingConsent() == driveConsentRequest) {
                            googleDriveAuth.pendingConsent$delegate.setValue(null);
                        }
                        throw th;
                    }
                }
                if (googleDriveAuth.getPendingConsent() == driveConsentRequest) {
                    googleDriveAuth.pendingConsent$delegate.setValue(null);
                }
                return awaitInternal;
            }
        }
        googleDriveAuth$askUser$1 = new GoogleDriveAuth$askUser$1(googleDriveAuth, continuationImpl);
        Object obj2 = googleDriveAuth$askUser$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveAuth$askUser$1.label;
        if (i != 0) {
        }
        if (googleDriveAuth.getPendingConsent() == driveConsentRequest) {
        }
        return awaitInternal;
    }

    public static final String access$describe(GoogleDriveAuth googleDriveAuth, Exception exc) {
        googleDriveAuth.getClass();
        int i = DriveError.$r8$clinit;
        String message = Bitmaps.message(exc);
        String str = (String) googleDriveAuth.signingSHA1$delegate.getValue();
        return (!exc.equals(DriveError.NotSetUp.INSTANCE) || str == null) ? message : ErrorCode$EnumUnboxingLocalUtility.m(message, " SHA-1: ", str);
    }

    public static final String access$freshToken(GoogleDriveAuth googleDriveAuth) {
        String str = googleDriveAuth.accessToken;
        if (str == null || SystemClock.elapsedRealtime() >= googleDriveAuth.accessExpiry) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.length() > 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void access$rememberAccount(GoogleDriveAuth googleDriveAuth, String str, String str2) {
        if (str != null) {
            googleDriveAuth.getClass();
        }
        str = null;
        googleDriveAuth.accountEmail$delegate.setValue(str);
        if (str2 == null || str2.length() <= 0) {
            str2 = null;
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = googleDriveAuth.accountName$delegate;
        parcelableSnapshotMutableState.setValue(str2);
        String str3 = (String) googleDriveAuth.accountEmail$delegate.getValue();
        if (str3 == null) {
            str3 = "";
        }
        AppSettings appSettings = googleDriveAuth.settings;
        appSettings.putString("drive.accountEmail", str3);
        String str4 = (String) parcelableSnapshotMutableState.getValue();
        appSettings.putString("drive.accountName", str4 != null ? str4 : "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c A[Catch: SignInExpired -> 0x0050, TryCatch #1 {SignInExpired -> 0x0050, blocks: (B:13:0x0061, B:17:0x006c, B:19:0x0070, B:23:0x007b, B:25:0x007f, B:27:0x0085, B:30:0x0092, B:31:0x0094, B:33:0x0095, B:34:0x0097, B:35:0x0098, B:36:0x009a, B:50:0x0047, B:53:0x0054), top: B:49:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098 A[Catch: SignInExpired -> 0x0050, TryCatch #1 {SignInExpired -> 0x0050, blocks: (B:13:0x0061, B:17:0x006c, B:19:0x0070, B:23:0x007b, B:25:0x007f, B:27:0x0085, B:30:0x0092, B:31:0x0094, B:33:0x0095, B:34:0x0097, B:35:0x0098, B:36:0x009a, B:50:0x0047, B:53:0x0054), top: B:49:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$renew(GoogleDriveAuth googleDriveAuth, ContinuationImpl continuationImpl) {
        GoogleDriveAuth$renew$1 googleDriveAuth$renew$1;
        int i;
        int i2;
        Object authorize;
        CoroutineSingletons coroutineSingletons;
        AuthorizationResult authorizationResult;
        googleDriveAuth.getClass();
        if (continuationImpl instanceof GoogleDriveAuth$renew$1) {
            googleDriveAuth$renew$1 = (GoogleDriveAuth$renew$1) continuationImpl;
            int i3 = googleDriveAuth$renew$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                googleDriveAuth$renew$1.label = i3 - Integer.MIN_VALUE;
                Object obj = googleDriveAuth$renew$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveAuth$renew$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    i2 = googleDriveAuth.generation;
                    try {
                        String str = googleDriveAuth.getDeleteAllowed() ? "https://www.googleapis.com/auth/drive" : "https://www.googleapis.com/auth/drive.readonly";
                        googleDriveAuth$renew$1.L$0 = googleDriveAuth;
                        googleDriveAuth$renew$1.I$0 = i2;
                        googleDriveAuth$renew$1.label = 1;
                        authorize = googleDriveAuth.authorize(str, true, true, googleDriveAuth$renew$1);
                        if (authorize == coroutineSingletons2) {
                            coroutineSingletons = coroutineSingletons2;
                            return coroutineSingletons;
                        }
                    } catch (DriveError.SignInExpired e) {
                        e = e;
                        if (googleDriveAuth.generation == i2) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = googleDriveAuth$renew$1.I$0;
                    GoogleDriveAuth googleDriveAuth2 = googleDriveAuth$renew$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i2 = i4;
                        googleDriveAuth = googleDriveAuth2;
                        authorize = obj;
                    } catch (DriveError.SignInExpired e2) {
                        i2 = i4;
                        googleDriveAuth = googleDriveAuth2;
                        e = e2;
                        if (googleDriveAuth.generation == i2) {
                            throw e;
                        }
                        googleDriveAuth.accessToken = null;
                        googleDriveAuth.accessExpiry = 0L;
                        googleDriveAuth.rememberSignedIn(false);
                        googleDriveAuth.rememberNeedsSignIn(true);
                        googleDriveAuth.setErrorText(DriveError.SignInExpired.INSTANCE.getErrorDescription());
                        throw e;
                    }
                }
                authorizationResult = (AuthorizationResult) authorize;
                if (!(authorizationResult.zbf == null)) {
                    throw DriveError.SignInExpired.INSTANCE;
                }
                String str2 = authorizationResult.zbb;
                if (str2 != null) {
                    String str3 = str2.length() > 0 ? str2 : 0;
                    if (str3 != 0) {
                        if (googleDriveAuth.generation != i2 || !googleDriveAuth.isSignedIn()) {
                            throw DriveError.NotConnected.INSTANCE;
                        }
                        googleDriveAuth.accessToken = str3;
                        googleDriveAuth.accessExpiry = SystemClock.elapsedRealtime() + 300000;
                        coroutineSingletons = str3;
                        return coroutineSingletons;
                    }
                }
                throw DriveError.BadResponse.INSTANCE;
            }
        }
        googleDriveAuth$renew$1 = new GoogleDriveAuth$renew$1(googleDriveAuth, continuationImpl);
        Object obj2 = googleDriveAuth$renew$1.result;
        CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveAuth$renew$1.label;
        if (i != 0) {
        }
        authorizationResult = (AuthorizationResult) authorize;
        if (!(authorizationResult.zbf == null)) {
        }
    }

    public static Object onMain(Function1 function1, Continuation continuation) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return JobKt.withContext(MainDispatcherLoader.dispatcher.immediate, new GoogleDriveAuth$onMain$2(function1, null), continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:3|(6:5|6|7|(1:(1:(3:11|12|13)(2:15|16))(2:17|18))(5:22|(1:24)(1:32)|(2:26|(1:28))|29|(1:31)(1:13))|19|20))|7|(0)(0)|19|20) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0043, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r10 = r8.mStatus.zzb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        if (r10 == 7) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0076, code lost:
    
        throw r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object authorize(String str, boolean z, boolean z2, ContinuationImpl continuationImpl) {
        GoogleDriveAuth$authorize$1 googleDriveAuth$authorize$1;
        int i;
        try {
            if (continuationImpl instanceof GoogleDriveAuth$authorize$1) {
                googleDriveAuth$authorize$1 = (GoogleDriveAuth$authorize$1) continuationImpl;
                int i2 = googleDriveAuth$authorize$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    googleDriveAuth$authorize$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = googleDriveAuth$authorize$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = googleDriveAuth$authorize$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        String str2 = z ? (String) this.accountEmail$delegate.getValue() : null;
                        if (str2 != null) {
                            googleDriveAuth$authorize$1.L$0 = this;
                            googleDriveAuth$authorize$1.L$1 = str;
                            googleDriveAuth$authorize$1.Z$0 = z2;
                            googleDriveAuth$authorize$1.label = 1;
                            obj = authorizeOnce(str, str2, googleDriveAuth$authorize$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        googleDriveAuth$authorize$1.L$0 = this;
                        googleDriveAuth$authorize$1.L$1 = null;
                        googleDriveAuth$authorize$1.Z$0 = z2;
                        googleDriveAuth$authorize$1.label = 2;
                        obj = this.authorizeOnce(str, null, googleDriveAuth$authorize$1);
                        return obj == coroutineSingletons ? coroutineSingletons : obj;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z3 = googleDriveAuth$authorize$1.Z$0;
                        GoogleDriveAuth googleDriveAuth = googleDriveAuth$authorize$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    z2 = googleDriveAuth$authorize$1.Z$0;
                    str = googleDriveAuth$authorize$1.L$1;
                    this = googleDriveAuth$authorize$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } catch (Exception e) {
            throw this.translate(e, z2);
        }
        googleDriveAuth$authorize$1 = new GoogleDriveAuth$authorize$1(this, continuationImpl);
        Object obj2 = googleDriveAuth$authorize$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveAuth$authorize$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object authorizeOnce(String str, String str2, ContinuationImpl continuationImpl) {
        GoogleDriveAuth$authorizeOnce$1 googleDriveAuth$authorizeOnce$1;
        int i;
        AuthorizationResult authorizationResult;
        if (continuationImpl instanceof GoogleDriveAuth$authorizeOnce$1) {
            googleDriveAuth$authorizeOnce$1 = (GoogleDriveAuth$authorizeOnce$1) continuationImpl;
            int i2 = googleDriveAuth$authorizeOnce$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveAuth$authorizeOnce$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveAuth$authorizeOnce$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveAuth$authorizeOnce$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List listOf = Dimension.listOf(new Scope(str, 1));
                    zzah.checkArgument("requestedScopes cannot be null or empty", !listOf.isEmpty());
                    GoogleDriveAuth$authorizeOnce$2 googleDriveAuth$authorizeOnce$2 = new GoogleDriveAuth$authorizeOnce$2(this, new AuthorizationRequest(listOf, null, false, false, (str2 == null || str2.length() == 0) ? null : new Account(str2, "com.google"), null, null, false, null, false), null);
                    googleDriveAuth$authorizeOnce$1.label = 1;
                    obj = JobKt.withTimeoutOrNull(30000L, googleDriveAuth$authorizeOnce$2, googleDriveAuth$authorizeOnce$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                authorizationResult = (AuthorizationResult) obj;
                if (authorizationResult == null) {
                    return authorizationResult;
                }
                throw new DriveError.Network("Google Drive took too long to answer.");
            }
        }
        googleDriveAuth$authorizeOnce$1 = new GoogleDriveAuth$authorizeOnce$1(this, continuationImpl);
        Object obj2 = googleDriveAuth$authorizeOnce$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveAuth$authorizeOnce$1.label;
        if (i != 0) {
        }
        authorizationResult = (AuthorizationResult) obj2;
        if (authorizationResult == null) {
        }
    }

    public final boolean getDeleteAllowed() {
        return ((Boolean) this.deleteAllowed$delegate.getValue()).booleanValue();
    }

    public final boolean getNeedsSignIn() {
        return ((Boolean) this.needsSignIn$delegate.getValue()).booleanValue();
    }

    public final DriveConsentRequest getPendingConsent() {
        return (DriveConsentRequest) this.pendingConsent$delegate.getValue();
    }

    public final boolean isSignedIn() {
        return ((Boolean) this.isSignedIn$delegate.getValue()).booleanValue();
    }

    public final void markSignedIn() {
        rememberSignedIn(true);
        rememberNeedsSignIn(false);
        rememberNeedsSetUp(false);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.hasEverConnected$delegate;
        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
            return;
        }
        parcelableSnapshotMutableState.setValue(Boolean.TRUE);
        this.settings.putBoolean("drive.everConnected", true);
    }

    public final String playServicesProblem() {
        Object createFailure;
        try {
            createFailure = Integer.valueOf(GoogleApiAvailability.zab.isGooglePlayServicesAvailable(this.appContext, GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE));
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = 1;
        }
        int intValue = ((Number) createFailure).intValue();
        if (intValue == 0) {
            return null;
        }
        if (intValue != 1) {
            if (intValue != 2) {
                if (intValue == 3) {
                    return "Google Play services is switched off on this phone. Switch it on in the phone's Settings under Apps, then try again.";
                }
                if (intValue != 9) {
                    if (intValue != 18) {
                        return Scale$$ExternalSyntheticOutline0.m(intValue, "Google Play services isn't working on this phone (error ", "), so Sonora can't sign in to Google.");
                    }
                }
            }
            return "Google Play services on this phone is out of date. Update it in the Play Store, then try again.";
        }
        return "Google Play services isn't on this phone, so Sonora can't sign in to Google here.";
    }

    public final void rememberNeedsSetUp(boolean z) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.needsSetUp$delegate;
        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() == z) {
            return;
        }
        parcelableSnapshotMutableState.setValue(Boolean.valueOf(z));
        this.settings.putBoolean("drive.needsSetUp", z);
    }

    public final void rememberNeedsSignIn(boolean z) {
        if (getNeedsSignIn() != z) {
            this.needsSignIn$delegate.setValue(Boolean.valueOf(z));
        }
        this.settings.putBoolean("drive.needsReconnect", z);
    }

    public final void rememberSignedIn(boolean z) {
        if (isSignedIn() != z) {
            this.isSignedIn$delegate.setValue(Boolean.valueOf(z));
        }
        this.settings.putBoolean("drive.signedIn", z);
    }

    public final void setErrorText(String str) {
        this.errorText$delegate.setValue(str);
    }

    public final Throwable translate(Exception exc, boolean z) {
        if ((exc instanceof CancellationException) || (exc instanceof DriveError)) {
            return exc;
        }
        if (exc instanceof UnsupportedApiCallException) {
            String playServicesProblem = playServicesProblem();
            return new DriveError.SignInFailed(playServicesProblem != null ? playServicesProblem : "Google Play services on this phone is out of date. Update it in the Play Store, then try again.");
        }
        if (!(exc instanceof ApiException)) {
            return new DriveError.SignInFailed("Google sign-in didn't finish.");
        }
        Status status = ((ApiException) exc).mStatus;
        int i = status.zzb;
        String str = status.zzc;
        if (str == null) {
            str = "";
        }
        String message = exc.getMessage();
        String m = ErrorCode$EnumUnboxingLocalUtility.m(str, " ", message != null ? message : "");
        if (i != 10) {
            String lowerCase = m.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt.contains(lowerCase, "developer console is not set up", false) && !StringsKt.contains(lowerCase, "developer_error", false) && !StringsKt.contains(lowerCase, "unregistered_on_api_console", false)) {
                if (i == 16 || i == 12501) {
                    return z ? new DriveError.SignInFailed("Google sign-in didn't finish.") : DriveError.Cancelled.INSTANCE;
                }
                if (i == 7) {
                    return new DriveError.Network("Couldn't reach Google. Check your connection.");
                }
                if (i == 15) {
                    return new DriveError.Network("Google Drive took too long to answer.");
                }
                if (i == 4 || i == 5) {
                    return z ? DriveError.SignInExpired.INSTANCE : new DriveError.SignInFailed("Google couldn't sign in with that account. Check it in the phone's Settings under Accounts, then try again.");
                }
                if (i != 2 && i != 3 && i != 17) {
                    return new DriveError.SignInFailed(Scale$$ExternalSyntheticOutline0.m(i, "Google sign-in failed (error ", "). Please try again."));
                }
                String playServicesProblem2 = playServicesProblem();
                return new DriveError.SignInFailed(playServicesProblem2 != null ? playServicesProblem2 : "Google Play services on this phone is out of date. Update it in the Play Store, then try again.");
            }
        }
        return DriveError.NotSetUp.INSTANCE;
    }
}
