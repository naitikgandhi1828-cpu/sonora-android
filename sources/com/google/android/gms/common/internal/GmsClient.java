package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.lifecycle.LiveData$1;
import androidx.media3.common.FlagSet;
import coil.request.RequestService;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.internal.p000authapi.zbf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Request;

/* loaded from: classes.dex */
public abstract class GmsClient implements Api$Client {
    public static final Feature[] zze = new Feature[0];
    public final Set zac;
    public volatile String zzA;
    public ConnectionResult zzB;
    public boolean zzC;
    public volatile zzk zzD;
    public FlagSet.Builder zza;
    public final zzb zzb;
    public BaseGmsClient$ConnectionProgressReportCallbacks zzc;
    public final AtomicInteger zzd;
    public volatile String zzk;
    public final Context zzl;
    public final zzs zzn;
    public final Object zzp;
    public final Object zzq;
    public zzad zzr;
    public IInterface zzs;
    public final ArrayList zzt;
    public zze zzu;
    public int zzv;
    public final zah zzw;
    public final zah zzx;
    public final int zzy;
    public final String zzz;

    public GmsClient(Context context, Looper looper, int i, Request request, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        zzs zzsVar = zzs.getInstance(context);
        Object obj = GoogleApiAvailability.zaa;
        zzah.checkNotNull(connectionCallbacks);
        zzah.checkNotNull(onConnectionFailedListener);
        zah zahVar = new zah(connectionCallbacks);
        zah zahVar2 = new zah(onConnectionFailedListener);
        String str = (String) request.body;
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        zzah.checkNotNull(context, "Context must not be null");
        this.zzl = context;
        zzah.checkNotNull(looper, "Looper must not be null");
        zzah.checkNotNull(zzsVar, "Supervisor must not be null");
        this.zzn = zzsVar;
        this.zzb = new zzb(this, looper);
        this.zzy = i;
        this.zzw = zahVar;
        this.zzx = zahVar2;
        this.zzz = str;
        Set set = (Set) request.headers;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.zac = set;
    }

    public static /* bridge */ /* synthetic */ boolean zzn(GmsClient gmsClient, int i, int i2, IInterface iInterface) {
        synchronized (gmsClient.zzp) {
            try {
                if (gmsClient.zzv != i) {
                    return false;
                }
                gmsClient.zzp(i2, iInterface);
                return true;
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final void connect(BaseGmsClient$ConnectionProgressReportCallbacks baseGmsClient$ConnectionProgressReportCallbacks) {
        this.zzc = baseGmsClient$ConnectionProgressReportCallbacks;
        zzp(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder iBinder);

    @Override // com.google.android.gms.common.api.Api$Client
    public final void disconnect() {
        this.zzd.incrementAndGet();
        synchronized (this.zzt) {
            try {
                int size = this.zzt.size();
                for (int i = 0; i < size; i++) {
                    zza zzaVar = (zza) this.zzt.get(i);
                    synchronized (zzaVar) {
                        zzaVar.zza$1 = null;
                    }
                }
                this.zzt.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        zzp(1, null);
    }

    public Feature[] getApiFeatures() {
        return zze;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final Feature[] getAvailableFeatures() {
        zzk zzkVar = this.zzD;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.zzb;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final void getEndpointPackageName() {
        if (!isConnected() || this.zza == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final String getLastDisconnectMessage() {
        return this.zzk;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final void getRemoteService(IAccountAccessor iAccountAccessor, Set set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String str = this.zzA;
        int i = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Scope[] scopeArr = GetServiceRequest.zza;
        Bundle bundle = new Bundle();
        int i2 = this.zzy;
        Feature[] featureArr = GetServiceRequest.zzb;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i2, i, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.zzf = this.zzl.getPackageName();
        getServiceRequest.zzi = getServiceRequestExtraArgs;
        if (set != null) {
            getServiceRequest.zzh = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            getServiceRequest.zzj = new Account("<<default account>>", "com.google");
            if (iAccountAccessor != null) {
                getServiceRequest.zzg = ((zzw) iAccountAccessor).zza;
            }
        }
        getServiceRequest.zzk = zze;
        getServiceRequest.zzl = getApiFeatures();
        if (usesClientTelemetry()) {
            getServiceRequest.zzo = true;
        }
        try {
            try {
                synchronized (this.zzq) {
                    try {
                        zzad zzadVar = this.zzr;
                        if (zzadVar != null) {
                            zzadVar.getService(new zzd(this, this.zzd.get()), getServiceRequest);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } finally {
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i3 = this.zzd.get();
                zzf zzfVar = new zzf(this, 8, null, null);
                zzb zzbVar = this.zzb;
                zzbVar.sendMessage(zzbVar.obtainMessage(1, i3, -1, zzfVar));
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i4 = this.zzd.get();
            zzb zzbVar2 = this.zzb;
            zzbVar2.sendMessage(zzbVar2.obtainMessage(6, i4, 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final Set getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.emptySet();
    }

    public final IInterface getService() {
        IInterface iInterface;
        synchronized (this.zzp) {
            try {
                if (this.zzv == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.zzs;
                zzah.checkNotNull(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String getServiceDescriptor();

    public abstract String getStartServiceAction();

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final boolean isConnected() {
        boolean z;
        synchronized (this.zzp) {
            z = this.zzv == 4;
        }
        return z;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final boolean isConnecting() {
        boolean z;
        synchronized (this.zzp) {
            int i = this.zzv;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final void onUserSignOut(RequestService requestService) {
        ((zabq) requestService.systemCallbacks).zaa.zar.post(new LiveData$1(8, requestService));
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public boolean requiresSignIn() {
        return false;
    }

    public boolean usesClientTelemetry() {
        return this instanceof zbf;
    }

    public final void zzp(int i, IInterface iInterface) {
        FlagSet.Builder builder;
        if ((i == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.zzp) {
            try {
                this.zzv = i;
                this.zzs = iInterface;
                if (i == 1) {
                    zze zzeVar = this.zzu;
                    if (zzeVar != null) {
                        zzs zzsVar = this.zzn;
                        String str = (String) this.zza.flags;
                        zzah.checkNotNull(str);
                        this.zza.getClass();
                        if (this.zzz == null) {
                            this.zzl.getClass();
                        }
                        boolean z = this.zza.buildCalled;
                        zzsVar.getClass();
                        zzsVar.zza(new zzo(str, z), zzeVar);
                        this.zzu = null;
                    }
                } else if (i == 2 || i == 3) {
                    zze zzeVar2 = this.zzu;
                    if (zzeVar2 != null && (builder = this.zza) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) builder.flags) + " on com.google.android.gms");
                        zzs zzsVar2 = this.zzn;
                        String str2 = (String) this.zza.flags;
                        zzah.checkNotNull(str2);
                        this.zza.getClass();
                        if (this.zzz == null) {
                            this.zzl.getClass();
                        }
                        boolean z2 = this.zza.buildCalled;
                        zzsVar2.getClass();
                        zzsVar2.zza(new zzo(str2, z2), zzeVar2);
                        this.zzd.incrementAndGet();
                    }
                    zze zzeVar3 = new zze(this, this.zzd.get());
                    this.zzu = zzeVar3;
                    String startServiceAction = getStartServiceAction();
                    boolean useDynamicLookup = getUseDynamicLookup();
                    this.zza = new FlagSet.Builder(startServiceAction, useDynamicLookup);
                    if (useDynamicLookup && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.zza.flags)));
                    }
                    zzs zzsVar3 = this.zzn;
                    String str3 = (String) this.zza.flags;
                    zzah.checkNotNull(str3);
                    this.zza.getClass();
                    String str4 = this.zzz;
                    if (str4 == null) {
                        str4 = this.zzl.getClass().getName();
                    }
                    if (!zzsVar3.zzc(new zzo(str3, this.zza.buildCalled), zzeVar3, str4)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.zza.flags) + " on com.google.android.gms");
                        int i2 = this.zzd.get();
                        zzg zzgVar = new zzg(this, 16);
                        zzb zzbVar = this.zzb;
                        zzbVar.sendMessage(zzbVar.obtainMessage(7, i2, -1, zzgVar));
                    }
                } else if (i == 4) {
                    zzah.checkNotNull(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public void disconnect(String str) {
        this.zzk = str;
        disconnect();
    }
}
