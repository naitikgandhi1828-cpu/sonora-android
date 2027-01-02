package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import androidx.collection.ArraySet;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.internal.zacd;
import com.google.android.gms.common.api.internal.zach;
import com.google.android.gms.common.api.internal.zacv;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zah;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.zzl;
import com.google.android.gms.tasks.zzr;
import com.google.android.gms.tasks.zzu;
import com.google.android.gms.tasks.zzw;
import com.sonora.player.audio.EQRouteBook;
import java.util.Collections;
import java.util.Set;
import okio.Path;

/* loaded from: classes.dex */
public abstract class GoogleApi {
    public final GoogleApiManager zaa;
    public final Context zab;
    public final String zac;
    public final RealStrongMemoryCache zad;
    public final Api$ApiOptions zae;
    public final ApiKey zaf;
    public final Looper zag;
    public final int zah;
    public final zabv zai;
    public final Path.Companion zaj;

    public final class Settings {
        public static final Settings DEFAULT_SETTINGS = new Settings(new Path.Companion(19), Looper.getMainLooper());
        public final Path.Companion zaa;
        public final Looper zab;

        public Settings(Path.Companion companion, Looper looper) {
            this.zaa = companion;
            this.zab = looper;
        }
    }

    public GoogleApi(Context context, RealStrongMemoryCache realStrongMemoryCache, Api$ApiOptions api$ApiOptions, Settings settings) {
        zzah.checkNotNull(context, "Null context is not permitted.");
        zzah.checkNotNull(realStrongMemoryCache, "Api must not be null.");
        zzah.checkNotNull(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        zzah.checkNotNull(applicationContext, "The provided context did not have an application context.");
        this.zab = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.zac = attributionTag;
        this.zad = realStrongMemoryCache;
        this.zae = api$ApiOptions;
        this.zag = settings.zab;
        this.zaf = new ApiKey(realStrongMemoryCache, api$ApiOptions, attributionTag);
        this.zai = new zabv(this);
        GoogleApiManager zak = GoogleApiManager.zak(applicationContext);
        this.zaa = zak;
        this.zah = zak.zal.getAndIncrement();
        this.zaj = settings.zaa;
        zau zauVar = zak.zar;
        zauVar.sendMessage(zauVar.obtainMessage(7, this));
    }

    public final EQRouteBook createClientSettingsBuilder() {
        EQRouteBook eQRouteBook = new EQRouteBook();
        Set emptySet = Collections.emptySet();
        if (((ArraySet) eQRouteBook.persist) == null) {
            eQRouteBook.persist = new ArraySet(null);
        }
        ((ArraySet) eQRouteBook.persist).addAll(emptySet);
        Context context = this.zab;
        eQRouteBook.snapshots = context.getClass().getName();
        eQRouteBook.currentKey = context.getPackageName();
        return eQRouteBook;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzw zae(int i, zacv zacvVar) {
        zacd zacdVar;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        GoogleApiManager googleApiManager = this.zaa;
        googleApiManager.getClass();
        int i2 = zacvVar.zac;
        zau zauVar = googleApiManager.zar;
        zzw zzwVar = taskCompletionSource.zza;
        if (i2 != 0) {
            if (googleApiManager.zaD()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) zah.getInstance().zaa;
                ApiKey apiKey = this.zaf;
                boolean z = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.zzb) {
                        zabq zabqVar = (zabq) googleApiManager.zan.get(apiKey);
                        if (zabqVar != null) {
                            Api$Client api$Client = zabqVar.zac;
                            if (api$Client instanceof GmsClient) {
                                GmsClient gmsClient = (GmsClient) api$Client;
                                if (gmsClient.zzD != null && !gmsClient.isConnecting()) {
                                    ConnectionTelemetryConfiguration zab = zacd.zab(zabqVar, gmsClient, i2);
                                    if (zab != null) {
                                        zabqVar.zam++;
                                        z = zab.zzc;
                                    }
                                }
                            }
                        }
                        z = rootTelemetryConfiguration.zzc;
                    }
                }
                zacdVar = new zacd(googleApiManager, i2, apiKey, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
                if (zacdVar != null) {
                    zauVar.getClass();
                    zzu zzuVar = new zzu(zauVar);
                    zzwVar.getClass();
                    ((zzr) zzwVar.zzb).zza(new zzl(zzuVar, zacdVar));
                    zzwVar.zzi();
                }
            }
            zacdVar = null;
            if (zacdVar != null) {
            }
        }
        zauVar.sendMessage(zauVar.obtainMessage(4, new zach(new com.google.android.gms.common.api.internal.zag(i, zacvVar, taskCompletionSource, this.zaj), googleApiManager.zam.get(), this)));
        return zzwVar;
    }
}
