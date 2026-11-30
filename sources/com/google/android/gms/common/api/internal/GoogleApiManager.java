package com.google.android.gms.common.api.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.unit.TextUnitKt;
import coil.memory.RealStrongMemoryCache;
import coil.util.Collections;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.common.internal.service.zao;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.common.internal.zzs;
import com.google.android.gms.internal.base.zaf;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.internal.base.zau;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class GoogleApiManager implements Handler.Callback {
    public static final Status zaa = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status zab = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object zac = new Object();
    public static GoogleApiManager zad;
    public long zae;
    public boolean zaf;
    public TelemetryData zag;
    public zao zah;
    public final Context zai;
    public final GoogleApiAvailability zaj;
    public final RealStrongMemoryCache zak;
    public final AtomicInteger zal;
    public final AtomicInteger zam;
    public final ConcurrentHashMap zan;
    public final ArraySet zap;
    public final ArraySet zaq;
    public final zau zar;
    public volatile boolean zas;

    public GoogleApiManager(Context context, Looper looper) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.zab;
        this.zae = 10000L;
        this.zaf = false;
        this.zal = new AtomicInteger(1);
        this.zam = new AtomicInteger(0);
        this.zan = new ConcurrentHashMap(5, 0.75f, 1);
        this.zap = new ArraySet(null);
        this.zaq = new ArraySet(null);
        this.zas = true;
        this.zai = context;
        zau zauVar = new zau(looper, this);
        Looper.getMainLooper();
        this.zar = zauVar;
        this.zaj = googleApiAvailability;
        this.zak = new RealStrongMemoryCache(22, (byte) 0);
        PackageManager packageManager = context.getPackageManager();
        if (Collections.zzj == null) {
            Collections.zzj = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (Collections.zzj.booleanValue()) {
            this.zas = false;
        }
        zauVar.sendMessage(zauVar.obtainMessage(6));
    }

    public static Status zaF(ApiKey apiKey, ConnectionResult connectionResult) {
        return new Status(17, "API: " + ((String) apiKey.zab.cache) + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult), connectionResult.zzc, connectionResult);
    }

    public static GoogleApiManager zak(Context context) {
        GoogleApiManager googleApiManager;
        HandlerThread handlerThread;
        synchronized (zac) {
            if (zad == null) {
                synchronized (zzs.zzb$1) {
                    try {
                        handlerThread = zzs.zza;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            zzs.zza = handlerThread2;
                            handlerThread2.start();
                            handlerThread = zzs.zza;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = GoogleApiAvailability.zaa;
                zad = new GoogleApiManager(applicationContext, looper);
            }
            googleApiManager = zad;
        }
        return googleApiManager;
    }

    /* JADX WARN: Type inference failed for: r3v23, types: [com.google.android.gms.common.Feature[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.common.Feature[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.google.android.gms.common.Feature[], java.io.Serializable] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        zabq zabqVar;
        Feature[] zab2;
        int i = 5;
        int i2 = message.what;
        switch (i2) {
            case 1:
                this.zae = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.zar.removeMessages(12);
                for (ApiKey apiKey : this.zan.keySet()) {
                    zau zauVar = this.zar;
                    zauVar.sendMessageDelayed(zauVar.obtainMessage(12, apiKey), this.zae);
                }
                return true;
            case 2:
                throw Transition$$ExternalSyntheticOutline0.m(message.obj);
            case 3:
                for (zabq zabqVar2 : this.zan.values()) {
                    zzah.checkHandlerThread(zabqVar2.zaa.zar);
                    zabqVar2.zal = null;
                    zabqVar2.zao();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zach zachVar = (zach) message.obj;
                zabq zabqVar3 = (zabq) this.zan.get(zachVar.zac.zaf);
                if (zabqVar3 == null) {
                    zabqVar3 = zaG(zachVar.zac);
                }
                if (!zabqVar3.zac.requiresSignIn() || this.zam.get() == zachVar.zab) {
                    zabqVar3.zap(zachVar.zaa);
                } else {
                    zachVar.zaa.zad(zaa);
                    zabqVar3.zav();
                }
                return true;
            case OffsetKt.Right /* 5 */:
                int i3 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it = this.zan.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        zabqVar = (zabq) it.next();
                        if (zabqVar.zah == i3) {
                        }
                    } else {
                        zabqVar = null;
                    }
                }
                if (zabqVar != null) {
                    int i4 = connectionResult.zzb;
                    if (i4 == 13) {
                        this.zaj.getClass();
                        int i5 = GooglePlayServicesUtil.$r8$clinit;
                        zabqVar.zaE(new Status(17, "Error resolution was canceled by the user, original error message: " + ConnectionResult.zza(i4) + ": " + connectionResult.zzd, null, null));
                    } else {
                        zabqVar.zaE(zaF(zabqVar.zad, connectionResult));
                    }
                } else {
                    Log.wtf("GoogleApiManager", Scale$$ExternalSyntheticOutline0.m(i3, "Could not find API instance ", " while trying to fail enqueued calls."), new Exception());
                }
                return true;
            case OffsetKt.End /* 6 */:
                if (this.zai.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.zai.getApplicationContext();
                    BackgroundDetector backgroundDetector = BackgroundDetector.zza;
                    synchronized (backgroundDetector) {
                        try {
                            if (!backgroundDetector.zze) {
                                application.registerActivityLifecycleCallbacks(backgroundDetector);
                                application.registerComponentCallbacks(backgroundDetector);
                                backgroundDetector.zze = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    zabl zablVar = new zabl(this);
                    synchronized (backgroundDetector) {
                        backgroundDetector.zzd.add(zablVar);
                    }
                    AtomicBoolean atomicBoolean = backgroundDetector.zzc;
                    boolean z = atomicBoolean.get();
                    AtomicBoolean atomicBoolean2 = backgroundDetector.zzb;
                    if (!z) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean2.set(true);
                        }
                    }
                    if (!atomicBoolean2.get()) {
                        this.zae = 300000L;
                    }
                }
                return true;
            case 7:
                zaG((GoogleApi) message.obj);
                return true;
            case OffsetKt.Start /* 9 */:
                if (this.zan.containsKey(message.obj)) {
                    zabq zabqVar4 = (zabq) this.zan.get(message.obj);
                    zzah.checkHandlerThread(zabqVar4.zaa.zar);
                    if (zabqVar4.zaj) {
                        zabqVar4.zao();
                    }
                }
                return true;
            case OffsetKt.Left /* 10 */:
                ArraySet arraySet = this.zaq;
                arraySet.getClass();
                ArrayMap.KeyIterator keyIterator = new ArrayMap.KeyIterator(arraySet);
                while (keyIterator.hasNext()) {
                    zabq zabqVar5 = (zabq) this.zan.remove((ApiKey) keyIterator.next());
                    if (zabqVar5 != null) {
                        zabqVar5.zav();
                    }
                }
                this.zaq.clear();
                return true;
            case 11:
                if (this.zan.containsKey(message.obj)) {
                    zabq zabqVar6 = (zabq) this.zan.get(message.obj);
                    GoogleApiManager googleApiManager = zabqVar6.zaa;
                    zzah.checkHandlerThread(googleApiManager.zar);
                    boolean z2 = zabqVar6.zaj;
                    if (z2) {
                        if (z2) {
                            GoogleApiManager googleApiManager2 = zabqVar6.zaa;
                            zau zauVar2 = googleApiManager2.zar;
                            ApiKey apiKey2 = zabqVar6.zad;
                            zauVar2.removeMessages(11, apiKey2);
                            googleApiManager2.zar.removeMessages(9, apiKey2);
                            zabqVar6.zaj = false;
                        }
                        zabqVar6.zaE(googleApiManager.zaj.isGooglePlayServicesAvailable(googleApiManager.zai, GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        zabqVar6.zac.disconnect("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                if (this.zan.containsKey(message.obj)) {
                    zabq zabqVar7 = (zabq) this.zan.get(message.obj);
                    zzah.checkHandlerThread(zabqVar7.zaa.zar);
                    Api$Client api$Client = zabqVar7.zac;
                    if (api$Client.isConnected() && zabqVar7.zag.isEmpty()) {
                        RealStrongMemoryCache realStrongMemoryCache = zabqVar7.zae;
                        if (((Map) realStrongMemoryCache.weakMemoryCache).isEmpty() && ((Map) realStrongMemoryCache.cache).isEmpty()) {
                            api$Client.disconnect("Timing out service connection.");
                        } else {
                            zabqVar7.zaJ();
                        }
                    }
                }
                return true;
            case 14:
                throw Transition$$ExternalSyntheticOutline0.m(message.obj);
            case OffsetKt.Horizontal /* 15 */:
                zabs zabsVar = (zabs) message.obj;
                if (this.zan.containsKey(zabsVar.zaa)) {
                    zabq zabqVar8 = (zabq) this.zan.get(zabsVar.zaa);
                    if (zabqVar8.zak.contains(zabsVar) && !zabqVar8.zaj) {
                        if (zabqVar8.zac.isConnected()) {
                            zabqVar8.zaG();
                        } else {
                            zabqVar8.zao();
                        }
                    }
                }
                return true;
            case 16:
                zabs zabsVar2 = (zabs) message.obj;
                if (this.zan.containsKey(zabsVar2.zaa)) {
                    zabq zabqVar9 = (zabq) this.zan.get(zabsVar2.zaa);
                    if (zabqVar9.zak.remove(zabsVar2)) {
                        GoogleApiManager googleApiManager3 = zabqVar9.zaa;
                        googleApiManager3.zar.removeMessages(15, zabsVar2);
                        googleApiManager3.zar.removeMessages(16, zabsVar2);
                        Feature feature = zabsVar2.zab;
                        LinkedList<zai> linkedList = zabqVar9.zab;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (zai zaiVar : linkedList) {
                            if ((zaiVar instanceof zac) && (zab2 = ((zac) zaiVar).zab(zabqVar9)) != null) {
                                int length = zab2.length;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= length) {
                                        break;
                                    }
                                    if (!zzah.equal(zab2[i6], feature)) {
                                        i6++;
                                    } else if (i6 >= 0) {
                                        arrayList.add(zaiVar);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            zai zaiVar2 = (zai) arrayList.get(i7);
                            linkedList.remove(zaiVar2);
                            zaiVar2.zae(new UnsupportedApiCallException(feature));
                        }
                    }
                }
                return true;
            case 17:
                TelemetryData telemetryData = this.zag;
                if (telemetryData != null) {
                    if (telemetryData.zaa > 0 || zaD()) {
                        if (this.zah == null) {
                            this.zah = new zao(this.zai, zao.zae, TelemetryLoggingOptions.zaa, GoogleApi.Settings.DEFAULT_SETTINGS);
                        }
                        zao zaoVar = this.zah;
                        zaoVar.getClass();
                        zacv zacvVar = new zacv();
                        zacvVar.zac = 0;
                        zacvVar.zaa$1 = new Feature[]{zaf.zaa};
                        zacvVar.zab = false;
                        zacvVar.zaa = new ConnectionPool(i, telemetryData);
                        zaoVar.zae(2, zacvVar.build());
                    }
                    this.zag = null;
                }
                return true;
            case 18:
                zace zaceVar = (zace) message.obj;
                if (zaceVar.zac == 0) {
                    TelemetryData telemetryData2 = new TelemetryData(zaceVar.zab, Arrays.asList(zaceVar.zaa));
                    if (this.zah == null) {
                        this.zah = new zao(this.zai, zao.zae, TelemetryLoggingOptions.zaa, GoogleApi.Settings.DEFAULT_SETTINGS);
                    }
                    zao zaoVar2 = this.zah;
                    zaoVar2.getClass();
                    zacv zacvVar2 = new zacv();
                    zacvVar2.zac = 0;
                    zacvVar2.zaa$1 = new Feature[]{zaf.zaa};
                    zacvVar2.zab = false;
                    zacvVar2.zaa = new ConnectionPool(i, telemetryData2);
                    zaoVar2.zae(2, zacvVar2.build());
                } else {
                    TelemetryData telemetryData3 = this.zag;
                    if (telemetryData3 != null) {
                        List list = telemetryData3.zab;
                        if (telemetryData3.zaa != zaceVar.zab || (list != null && list.size() >= zaceVar.zad)) {
                            this.zar.removeMessages(17);
                            TelemetryData telemetryData4 = this.zag;
                            if (telemetryData4 != null) {
                                if (telemetryData4.zaa > 0 || zaD()) {
                                    if (this.zah == null) {
                                        this.zah = new zao(this.zai, zao.zae, TelemetryLoggingOptions.zaa, GoogleApi.Settings.DEFAULT_SETTINGS);
                                    }
                                    zao zaoVar3 = this.zah;
                                    zaoVar3.getClass();
                                    zacv zacvVar3 = new zacv();
                                    zacvVar3.zac = 0;
                                    zacvVar3.zaa$1 = new Feature[]{zaf.zaa};
                                    zacvVar3.zab = false;
                                    zacvVar3.zaa = new ConnectionPool(i, telemetryData4);
                                    zaoVar3.zae(2, zacvVar3.build());
                                }
                                this.zag = null;
                            }
                        } else {
                            TelemetryData telemetryData5 = this.zag;
                            MethodInvocation methodInvocation = zaceVar.zaa;
                            if (telemetryData5.zab == null) {
                                telemetryData5.zab = new ArrayList();
                            }
                            telemetryData5.zab.add(methodInvocation);
                        }
                    }
                    if (this.zag == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(zaceVar.zaa);
                        this.zag = new TelemetryData(zaceVar.zab, arrayList2);
                        zau zauVar3 = this.zar;
                        zauVar3.sendMessageDelayed(zauVar3.obtainMessage(17), zaceVar.zac);
                    }
                }
                return true;
            case 19:
                this.zaf = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i2);
                return false;
        }
    }

    public final boolean zaD() {
        if (this.zaf) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) com.google.android.gms.common.internal.zah.getInstance().zaa;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.zzb) {
            return false;
        }
        int i = ((SparseIntArray) this.zak.weakMemoryCache).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean zaE(ConnectionResult connectionResult, int i) {
        boolean z;
        PendingIntent activity;
        Boolean bool;
        GoogleApiAvailability googleApiAvailability = this.zaj;
        Context context = this.zai;
        googleApiAvailability.getClass();
        synchronized (TextUnitKt.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = TextUnitKt.zza;
            if (context2 != null && (bool = TextUnitKt.zzb) != null && context2 == applicationContext) {
                z = bool.booleanValue();
            }
            TextUnitKt.zzb = null;
            boolean isInstantApp = applicationContext.getPackageManager().isInstantApp();
            TextUnitKt.zzb = Boolean.valueOf(isInstantApp);
            TextUnitKt.zza = applicationContext;
            z = isInstantApp;
        }
        if (z) {
            return false;
        }
        int i2 = connectionResult.zzb;
        if (i2 == 0 || (activity = connectionResult.zzc) == null) {
            Intent errorResolutionIntent = googleApiAvailability.getErrorResolutionIntent(context, i2, null);
            activity = errorResolutionIntent != null ? PendingIntent.getActivity(context, 0, errorResolutionIntent, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i3 = connectionResult.zzb;
        int i4 = GoogleApiActivity.$r8$clinit;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        googleApiAvailability.zae(context, i3, PendingIntent.getActivity(context, 0, intent, zap.zaa | 134217728));
        return true;
    }

    public final zabq zaG(GoogleApi googleApi) {
        ConcurrentHashMap concurrentHashMap = this.zan;
        ApiKey apiKey = googleApi.zaf;
        zabq zabqVar = (zabq) concurrentHashMap.get(apiKey);
        if (zabqVar == null) {
            zabqVar = new zabq(this, googleApi);
            concurrentHashMap.put(apiKey, zabqVar);
        }
        if (zabqVar.zac.requiresSignIn()) {
            this.zaq.add(apiKey);
        }
        zabqVar.zao();
        return zabqVar;
    }

    public final void zax(ConnectionResult connectionResult, int i) {
        if (zaE(connectionResult, i)) {
            return;
        }
        zau zauVar = this.zar;
        zauVar.sendMessage(zauVar.obtainMessage(5, i, 0, connectionResult));
    }
}
