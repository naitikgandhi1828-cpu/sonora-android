package com.google.android.gms.auth;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import coil.util.Contexts;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api$ApiOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.zacv;
import com.google.android.gms.common.internal.zzo;
import com.google.android.gms.common.internal.zzs;
import com.google.android.gms.internal.auth.zzab;
import com.google.android.gms.internal.auth.zzbw;
import com.google.android.gms.internal.auth.zzca;
import com.google.android.gms.internal.auth.zzcd;
import com.google.android.gms.internal.auth.zzcg;
import com.google.android.gms.internal.auth.zzco;
import com.google.android.gms.internal.auth.zzcv;
import com.google.android.gms.internal.auth.zzdd;
import com.google.android.gms.internal.auth.zzez;
import com.google.android.gms.internal.auth.zzhs;
import com.google.android.gms.internal.auth.zzhw;
import com.google.android.gms.internal.auth.zzhz;
import com.google.android.gms.internal.auth.zzt;
import com.google.android.gms.tasks.zzw;
import com.google.common.base.Splitter;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public abstract class GoogleAuthUtil {
    public static final ComponentName zzc = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
    public static final Splitter zzd = new Splitter("Auth", new String[]{"GoogleAuthUtil"});

    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.common.Feature[], java.io.Serializable] */
    public static void clearToken(Context context, String str) {
        Context context2;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Calling this from your main thread can lead to deadlock");
        }
        try {
            GooglePlayServicesUtil.ensurePlayServicesAvailable(context.getApplicationContext());
            Bundle bundle = new Bundle();
            String str2 = context.getApplicationInfo().packageName;
            bundle.putString("clientPackageName", str2);
            if (TextUtils.isEmpty(bundle.getString("androidPackageName"))) {
                bundle.putString("androidPackageName", str2);
            }
            bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
            if (zzcv.zze == null) {
                Object obj = zzcv.zza;
                synchronized (obj) {
                    try {
                        if (zzcv.zze == null) {
                            synchronized (obj) {
                                zzcd zzcdVar = zzcv.zze;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext == null) {
                                    applicationContext = context;
                                }
                                if (zzcdVar == null || zzcdVar.zza != applicationContext) {
                                    zzcg.zzd();
                                    zzdd.zzc();
                                    synchronized (zzco.class) {
                                        try {
                                            zzco zzcoVar = zzco.zza;
                                            if (zzcoVar != null && (context2 = (Context) zzcoVar.zzb) != null && ((zzca) zzcoVar.zzc) != null) {
                                                context2.getContentResolver().unregisterContentObserver((zzca) zzco.zza.zzc);
                                            }
                                            zzco.zza = null;
                                        } finally {
                                        }
                                    }
                                    zzcv.zze = new zzcd(applicationContext, Contexts.zza(new zzt(3, applicationContext)));
                                    zzcv.zzi.incrementAndGet();
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
            zzhw zzhwVar = zzhw.zza;
            ((zzhz) zzhwVar.zza()).getClass();
            if (((Boolean) zzhz.zzj.zzb()).booleanValue() && GoogleApiAvailability.zab.isGooglePlayServicesAvailable(context, 17895000) == 0) {
                ((zzhz) zzhwVar.zza()).getClass();
                zzez zzq = ((zzhs) zzhz.zze.zzb()).zzq();
                String str3 = context.getApplicationInfo().packageName;
                Iterator it = zzq.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzab zzabVar = new zzab(context, zzab.zzc, Api$ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
                        zzbw zzbwVar = new zzbw();
                        zzbwVar.zzb = str;
                        zacv zacvVar = new zacv();
                        zacvVar.zab = true;
                        zacvVar.zaa$1 = new Feature[]{zze.zzl};
                        zacvVar.zaa = new zzt(zzabVar, zzbwVar);
                        zacvVar.zac = 1513;
                        try {
                            zzi(zzabVar.zae(1, zacvVar.build()));
                            return;
                        } catch (ApiException e) {
                            zzd.w("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "clear token", Log.getStackTraceString(e));
                        }
                    } else if (((String) it.next()).equals(str3)) {
                        break;
                    }
                }
            }
            zzh zzhVar = new zzh(str, 0, bundle);
            ComponentName componentName = zzc;
            BlockingServiceConnection blockingServiceConnection = new BlockingServiceConnection();
            zzs zzsVar = zzs.getInstance(context);
            try {
                zzsVar.getClass();
                if (!zzsVar.zzc(new zzo(componentName), blockingServiceConnection, "GoogleAuthUtil")) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    try {
                        zzhVar.zza(blockingServiceConnection.getService());
                    } catch (RemoteException | InterruptedException | TimeoutException e2) {
                        Log.i("GoogleAuthUtil", "Error on service connection.", e2);
                        throw new IOException("Error on service connection.", e2);
                    }
                } finally {
                    zzsVar.zza(new zzo(componentName), blockingServiceConnection);
                }
            } catch (SecurityException e3) {
                Log.w("GoogleAuthUtil", "SecurityException while bind to auth service: " + e3.getMessage());
                throw new IOException("SecurityException while binding to Auth service.", e3);
            }
        } catch (GooglePlayServicesIncorrectManifestValueException | GooglePlayServicesNotAvailableException e4) {
            throw new GoogleAuthException(e4.getMessage(), e4);
        } catch (GooglePlayServicesRepairableException e5) {
            String message = e5.getMessage();
            new Intent(e5.zza$1);
            throw new GooglePlayServicesAvailabilityException(message);
        }
    }

    public static void zzi(zzw zzwVar) {
        Splitter splitter = zzd;
        try {
            DurationKt.await(zzwVar);
        } catch (InterruptedException e) {
            splitter.w("Interrupted while waiting for the task of clear token to finish.", new Object[0]);
            throw new IOException("Interrupted while waiting for the task of clear token to finish.", e);
        } catch (CancellationException e2) {
            splitter.w("Canceled while waiting for the task of clear token to finish.", new Object[0]);
            throw new IOException("Canceled while waiting for the task of clear token to finish.", e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof ApiException) {
                throw ((ApiException) cause);
            }
            splitter.w("Unable to get a result for clear token due to ExecutionException.", new Object[0]);
            throw new IOException("Unable to get a result for clear token due to ExecutionException.", e3);
        }
    }
}
