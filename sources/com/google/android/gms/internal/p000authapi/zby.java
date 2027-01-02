package com.google.android.gms.internal.p000authapi;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.draw.DrawResult;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.auth.api.signin.internal.zbb;
import com.google.android.gms.auth.api.signin.internal.zbi;
import com.google.android.gms.auth.api.signin.internal.zbm;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.zag;
import com.google.android.gms.common.internal.zap;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.base.Splitter;
import okio.Path;

/* loaded from: classes.dex */
public final class zby extends zab {
    public final /* synthetic */ int $r8$classId = 1;
    public final Object zba;

    public zby(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 1);
        this.zba = revocationBoundService;
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zba(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        int i2 = 20;
        Object obj = this.zba;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) zbc.zba(parcel, Status.CREATOR);
                AuthorizationResult authorizationResult = (AuthorizationResult) zbc.zba(parcel, AuthorizationResult.CREATOR);
                zbc.zbb(parcel);
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                if (status.isSuccess()) {
                    taskCompletionSource.setResult(authorizationResult);
                    return true;
                }
                taskCompletionSource.setException(zzah.fromStatus(status));
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    zbd$1();
                    DrawResult.zbc(revocationBoundService).zbd();
                    return true;
                }
                zbd$1();
                Storage storage = Storage.getInstance(revocationBoundService);
                GoogleSignInAccount savedDefaultGoogleSignInAccount = storage.getSavedDefaultGoogleSignInAccount();
                GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.DEFAULT_SIGN_IN;
                if (savedDefaultGoogleSignInAccount != null) {
                    googleSignInOptions = storage.getSavedDefaultGoogleSignInOptions();
                }
                zzah.checkNotNull(googleSignInOptions);
                GoogleSignInClient googleSignInClient = new GoogleSignInClient(revocationBoundService, Auth.GOOGLE_SIGN_IN_API, googleSignInOptions, new GoogleApi.Settings(new Path.Companion(19), Looper.getMainLooper()));
                zabv zabvVar = googleSignInClient.zai;
                Context context = googleSignInClient.zab;
                if (savedDefaultGoogleSignInAccount == null) {
                    boolean z = googleSignInClient.zba() == 3;
                    Object[] objArr = new Object[0];
                    Splitter splitter = zbm.zba;
                    if (splitter.limit <= 3) {
                        Log.d((String) splitter.trimmer, splitter.format("Signing out", objArr));
                    }
                    zbm.zbh(context);
                    if (z) {
                        Result result = Status.RESULT_SUCCESS;
                        BasePendingResult statusPendingResult = new StatusPendingResult(zabvVar);
                        statusPendingResult.setResult(result);
                        basePendingResult = statusPendingResult;
                    } else {
                        zbi zbiVar = new zbi(zabvVar, 0);
                        zabvVar.execute(zbiVar);
                        basePendingResult = zbiVar;
                    }
                    basePendingResult.addStatusListener(new zap(basePendingResult, new TaskCompletionSource(), new Path.Companion(i2)));
                    return true;
                }
                boolean z2 = googleSignInClient.zba() == 3;
                Object[] objArr2 = new Object[0];
                Splitter splitter2 = zbm.zba;
                if (splitter2.limit <= 3) {
                    Log.d((String) splitter2.trimmer, splitter2.format("Revoking access", objArr2));
                }
                String zaa = Storage.getInstance(context).zaa("refreshToken");
                zbm.zbh(context);
                if (!z2) {
                    zbi zbiVar2 = new zbi(zabvVar, 1);
                    zabvVar.execute(zbiVar2);
                    basePendingResult2 = zbiVar2;
                } else if (zaa == null) {
                    Splitter splitter3 = zbb.zba;
                    Status status2 = new Status(4, null, null, null);
                    zzah.checkArgument("Status code must not be SUCCESS", !status2.isSuccess());
                    BasePendingResult zagVar = new zag(status2);
                    zagVar.setResult(status2);
                    basePendingResult2 = zagVar;
                } else {
                    zbb zbbVar = new zbb(zaa);
                    new Thread(zbbVar).start();
                    basePendingResult2 = zbbVar.zbc;
                }
                basePendingResult2.addStatusListener(new zap(basePendingResult2, new TaskCompletionSource(), new Path.Companion(i2)));
                return true;
        }
    }

    public void zbd$1() {
        AppOpsManager appOpsManager;
        int callingUid = Binder.getCallingUid();
        RevocationBoundService revocationBoundService = (RevocationBoundService) this.zba;
        PackageManagerWrapper packageManager = Wrappers.packageManager(revocationBoundService);
        packageManager.getClass();
        try {
            appOpsManager = (AppOpsManager) packageManager.zza.getSystemService("appops");
        } catch (SecurityException unused) {
        }
        if (appOpsManager == null) {
            throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
        }
        appOpsManager.checkPackage(callingUid, "com.google.android.gms");
        try {
            PackageInfo packageInfo = revocationBoundService.getPackageManager().getPackageInfo("com.google.android.gms", 64);
            ViewModelProvider viewModelProvider = ViewModelProvider.getInstance(revocationBoundService);
            viewModelProvider.getClass();
            if (packageInfo != null) {
                if (ViewModelProvider.zzb(packageInfo, false)) {
                    return;
                }
                if (ViewModelProvider.zzb(packageInfo, true)) {
                    Context context = (Context) viewModelProvider.impl;
                    try {
                        if (!GooglePlayServicesUtil.zza) {
                            try {
                                PackageInfo packageInfo2 = Wrappers.packageManager(context).zza.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                                ViewModelProvider.getInstance(context);
                                if (packageInfo2 == null || ViewModelProvider.zzb(packageInfo2, false) || !ViewModelProvider.zzb(packageInfo2, true)) {
                                    GooglePlayServicesUtil.zzb = false;
                                } else {
                                    GooglePlayServicesUtil.zzb = true;
                                }
                                GooglePlayServicesUtil.zza = true;
                            } catch (PackageManager.NameNotFoundException e) {
                                Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
                                GooglePlayServicesUtil.zza = true;
                            }
                        }
                        if (GooglePlayServicesUtil.zzb || !"user".equals(Build.TYPE)) {
                            return;
                        } else {
                            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                        }
                    } catch (Throwable th) {
                        GooglePlayServicesUtil.zza = true;
                        throw th;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            if (Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            }
        }
        throw new SecurityException(Scale$$ExternalSyntheticOutline0.m(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zby(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IAuthorizationCallback", 1);
        this.zba = taskCompletionSource;
    }
}
