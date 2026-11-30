package com.sonora.player.drive;

import android.app.Application;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.settings.AppSettings;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class AndroidDrivePlatform {
    public final Context appContext;
    public long heldSince;
    public AndroidDrivePlatform$keepAwake$task$1 lapse;
    public final AppSettings settings;
    public final SynchronizedLazyImpl timer$delegate;
    public final SynchronizedLazyImpl wakeLock$delegate;
    public final SynchronizedLazyImpl wifiLock$delegate;

    public AndroidDrivePlatform(Application application, AppSettings appSettings) {
        this.settings = appSettings;
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
        final int i = 0;
        this.wakeLock$delegate = ResultKt.lazy(new Function0(this) { // from class: com.sonora.player.drive.AndroidDrivePlatform$$ExternalSyntheticLambda0
            public final /* synthetic */ AndroidDrivePlatform f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                PowerManager.WakeLock newWakeLock;
                Object obj2;
                WifiManager.WifiLock createWifiLock;
                int i2 = i;
                AndroidDrivePlatform androidDrivePlatform = this.f$0;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        try {
                            Object systemService = androidDrivePlatform.appContext.getSystemService("power");
                            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                            if (powerManager == null || (newWakeLock = powerManager.newWakeLock(1, "Sonora:DriveSync")) == null) {
                                obj = null;
                            } else {
                                newWakeLock.setReferenceCounted(false);
                                obj = newWakeLock;
                            }
                        } catch (Throwable th) {
                            obj = ResultKt.createFailure(th);
                        }
                        return (PowerManager.WakeLock) (obj instanceof Result.Failure ? null : obj);
                    default:
                        try {
                            Object systemService2 = androidDrivePlatform.appContext.getSystemService("wifi");
                            WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
                            if (wifiManager == null || (createWifiLock = wifiManager.createWifiLock(3, "Sonora:DriveSync")) == null) {
                                obj2 = null;
                            } else {
                                createWifiLock.setReferenceCounted(false);
                                obj2 = createWifiLock;
                            }
                        } catch (Throwable th2) {
                            obj2 = ResultKt.createFailure(th2);
                        }
                        return (WifiManager.WifiLock) (obj2 instanceof Result.Failure ? null : obj2);
                }
            }
        });
        final int i2 = 1;
        this.wifiLock$delegate = ResultKt.lazy(new Function0(this) { // from class: com.sonora.player.drive.AndroidDrivePlatform$$ExternalSyntheticLambda0
            public final /* synthetic */ AndroidDrivePlatform f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                PowerManager.WakeLock newWakeLock;
                Object obj2;
                WifiManager.WifiLock createWifiLock;
                int i22 = i2;
                AndroidDrivePlatform androidDrivePlatform = this.f$0;
                switch (i22) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        try {
                            Object systemService = androidDrivePlatform.appContext.getSystemService("power");
                            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                            if (powerManager == null || (newWakeLock = powerManager.newWakeLock(1, "Sonora:DriveSync")) == null) {
                                obj = null;
                            } else {
                                newWakeLock.setReferenceCounted(false);
                                obj = newWakeLock;
                            }
                        } catch (Throwable th) {
                            obj = ResultKt.createFailure(th);
                        }
                        return (PowerManager.WakeLock) (obj instanceof Result.Failure ? null : obj);
                    default:
                        try {
                            Object systemService2 = androidDrivePlatform.appContext.getSystemService("wifi");
                            WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
                            if (wifiManager == null || (createWifiLock = wifiManager.createWifiLock(3, "Sonora:DriveSync")) == null) {
                                obj2 = null;
                            } else {
                                createWifiLock.setReferenceCounted(false);
                                obj2 = createWifiLock;
                            }
                        } catch (Throwable th2) {
                            obj2 = ResultKt.createFailure(th2);
                        }
                        return (WifiManager.WifiLock) (obj2 instanceof Result.Failure ? null : obj2);
                }
            }
        });
        this.timer$delegate = ResultKt.lazy(new App$$ExternalSyntheticLambda3(7));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean canSeeStorage() {
        Object createFailure;
        boolean isExternalStorageManager;
        boolean z;
        try {
            isExternalStorageManager = Environment.isExternalStorageManager();
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (isExternalStorageManager && Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "getExternalStorageDirectory(...)");
            if (externalStorageDirectory.isDirectory()) {
                z = true;
                createFailure = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (createFailure instanceof Result.Failure) {
                    createFailure = obj;
                }
                return ((Boolean) createFailure).booleanValue();
            }
        }
        z = false;
        createFailure = Boolean.valueOf(z);
        Object obj2 = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
        }
        return ((Boolean) createFailure).booleanValue();
    }

    public final Object extractAudio(File file, File file2, File file3, GoogleDriveManager$attemptVideo$1 googleDriveManager$attemptVideo$1) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        Object withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new VideoAudioExtractor$extractAudio$2(file, file2, file3, null), googleDriveManager$attemptVideo$1);
        return withContext == CoroutineSingletons.COROUTINE_SUSPENDED ? withContext : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.sonora.player.drive.AndroidDrivePlatform$keepAwake$task$1, java.util.TimerTask] */
    public final synchronized void keepAwake() {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.heldSince;
            if (j == 0 || elapsedRealtime - j >= 300000) {
                this.heldSince = elapsedRealtime;
                try {
                    PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.wakeLock$delegate.getValue();
                    if (wakeLock != null) {
                        wakeLock.acquire(1800000L);
                    }
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                try {
                    WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) this.wifiLock$delegate.getValue();
                    if (wifiLock != null) {
                        wifiLock.acquire();
                    }
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
                AndroidDrivePlatform$keepAwake$task$1 androidDrivePlatform$keepAwake$task$1 = this.lapse;
                if (androidDrivePlatform$keepAwake$task$1 != null) {
                    androidDrivePlatform$keepAwake$task$1.cancel();
                }
                ?? r2 = new TimerTask() { // from class: com.sonora.player.drive.AndroidDrivePlatform$keepAwake$task$1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        AndroidDrivePlatform.this.letSleep();
                    }
                };
                this.lapse = r2;
                try {
                    ((Timer) this.timer$delegate.getValue()).schedule((TimerTask) r2, 1800000L);
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final synchronized void letSleep() {
        try {
            AndroidDrivePlatform$keepAwake$task$1 androidDrivePlatform$keepAwake$task$1 = this.lapse;
            if (androidDrivePlatform$keepAwake$task$1 != null) {
                androidDrivePlatform$keepAwake$task$1.cancel();
            }
            this.lapse = null;
            if (this.heldSince == 0) {
                return;
            }
            this.heldSince = 0L;
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.wakeLock$delegate.getValue();
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            try {
                WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) this.wifiLock$delegate.getValue();
                if (wifiLock != null && wifiLock.isHeld()) {
                    wifiLock.release();
                }
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
