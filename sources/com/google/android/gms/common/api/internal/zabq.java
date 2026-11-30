package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.lifecycle.LiveData$1;
import coil.memory.RealStrongMemoryCache;
import coil.request.RequestService;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.service.zap;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.signin.internal.SignInClientImpl;
import com.google.android.gms.signin.zaa;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.sonora.player.audio.EQRouteBook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import okhttp3.Request;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class zabq implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public final /* synthetic */ GoogleApiManager zaa;
    public final Api$Client zac;
    public final ApiKey zad;
    public final RealStrongMemoryCache zae;
    public final int zah;
    public final zact zai;
    public boolean zaj;
    public final LinkedList zab = new LinkedList();
    public final HashSet zaf = new HashSet();
    public final HashMap zag = new HashMap();
    public final ArrayList zak = new ArrayList();
    public ConnectionResult zal = null;
    public int zam = 0;

    public zabq(GoogleApiManager googleApiManager, GoogleApi googleApi) {
        this.zaa = googleApiManager;
        Looper looper = googleApiManager.zar.getLooper();
        EQRouteBook createClientSettingsBuilder = googleApi.createClientSettingsBuilder();
        Request request = new Request((ArraySet) createClientSettingsBuilder.persist, createClientSettingsBuilder.currentKey, (String) createClientSettingsBuilder.snapshots);
        zaa zaaVar = (zaa) googleApi.zad.weakMemoryCache;
        zzah.checkNotNull(zaaVar);
        Api$Client buildClient = zaaVar.buildClient(googleApi.zab, looper, request, googleApi.zae, this, this);
        String str = googleApi.zac;
        if (str != null && (buildClient instanceof GmsClient)) {
            ((GmsClient) buildClient).zzA = str;
        }
        if (str != null && (buildClient instanceof NonGmsServiceBrokerClient)) {
            ErrorCode$EnumUnboxingLocalUtility.m(buildClient);
            throw null;
        }
        this.zac = buildClient;
        this.zad = googleApi.zaf;
        this.zae = new RealStrongMemoryCache(19, (byte) 0);
        this.zah = googleApi.zah;
        if (!buildClient.requiresSignIn()) {
            this.zai = null;
            return;
        }
        Context context = googleApiManager.zai;
        zau zauVar = googleApiManager.zar;
        EQRouteBook createClientSettingsBuilder2 = googleApi.createClientSettingsBuilder();
        this.zai = new zact(context, zauVar, new Request((ArraySet) createClientSettingsBuilder2.persist, createClientSettingsBuilder2.currentKey, (String) createClientSettingsBuilder2.snapshots));
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnected() {
        Looper myLooper = Looper.myLooper();
        GoogleApiManager googleApiManager = this.zaa;
        if (myLooper == googleApiManager.zar.getLooper()) {
            zaH();
        } else {
            googleApiManager.zar.post(new LiveData$1(7, this));
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        zar(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        Looper myLooper = Looper.myLooper();
        GoogleApiManager googleApiManager = this.zaa;
        if (myLooper == googleApiManager.zar.getLooper()) {
            zaI(i);
        } else {
            googleApiManager.zar.post(new zabn(this, i));
        }
    }

    public final void zaD(ConnectionResult connectionResult) {
        HashSet hashSet = this.zaf;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (zzah.equal(connectionResult, ConnectionResult.RESULT_SUCCESS)) {
                this.zac.getEndpointPackageName();
            }
            throw null;
        }
    }

    public final void zaE(Status status) {
        zzah.checkHandlerThread(this.zaa.zar);
        zaF(status, null, false);
    }

    public final void zaF(Status status, RuntimeException runtimeException, boolean z) {
        zzah.checkHandlerThread(this.zaa.zar);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.zab.iterator();
        while (it.hasNext()) {
            zai zaiVar = (zai) it.next();
            if (!z || zaiVar.zac == 2) {
                if (status != null) {
                    zaiVar.zad(status);
                } else {
                    zaiVar.zae(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void zaG() {
        LinkedList linkedList = this.zab;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zai zaiVar = (zai) arrayList.get(i);
            if (!this.zac.isConnected()) {
                return;
            }
            if (zaM(zaiVar)) {
                linkedList.remove(zaiVar);
            }
        }
    }

    public final void zaH() {
        GoogleApiManager googleApiManager = this.zaa;
        zzah.checkHandlerThread(googleApiManager.zar);
        this.zal = null;
        zaD(ConnectionResult.RESULT_SUCCESS);
        if (this.zaj) {
            zau zauVar = googleApiManager.zar;
            ApiKey apiKey = this.zad;
            zauVar.removeMessages(11, apiKey);
            googleApiManager.zar.removeMessages(9, apiKey);
            this.zaj = false;
        }
        Iterator it = this.zag.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        zaG();
        zaJ();
    }

    public final void zaI(int i) {
        GoogleApiManager googleApiManager = this.zaa;
        zzah.checkHandlerThread(googleApiManager.zar);
        this.zal = null;
        this.zaj = true;
        String lastDisconnectMessage = this.zac.getLastDisconnectMessage();
        RealStrongMemoryCache realStrongMemoryCache = this.zae;
        realStrongMemoryCache.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(lastDisconnectMessage);
        }
        realStrongMemoryCache.zah(true, new Status(20, sb.toString(), null, null));
        zau zauVar = googleApiManager.zar;
        ApiKey apiKey = this.zad;
        zauVar.sendMessageDelayed(Message.obtain(zauVar, 9, apiKey), 5000L);
        zau zauVar2 = googleApiManager.zar;
        zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 11, apiKey), 120000L);
        ((SparseIntArray) googleApiManager.zak.weakMemoryCache).clear();
        Iterator it = this.zag.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final void zaJ() {
        GoogleApiManager googleApiManager = this.zaa;
        zau zauVar = googleApiManager.zar;
        ApiKey apiKey = this.zad;
        zauVar.removeMessages(12, apiKey);
        zau zauVar2 = googleApiManager.zar;
        zauVar2.sendMessageDelayed(zauVar2.obtainMessage(12, apiKey), googleApiManager.zae);
    }

    public final boolean zaM(zai zaiVar) {
        Feature feature;
        if (!(zaiVar instanceof zac)) {
            Api$Client api$Client = this.zac;
            zaiVar.zag(this.zae, api$Client.requiresSignIn());
            try {
                zaiVar.zaf(this);
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                api$Client.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        zac zacVar = (zac) zaiVar;
        Feature[] zab = zacVar.zab(this);
        if (zab != null && zab.length != 0) {
            Feature[] availableFeatures = this.zac.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new Feature[0];
            }
            ArrayMap arrayMap = new ArrayMap(availableFeatures.length);
            for (Feature feature2 : availableFeatures) {
                arrayMap.put(feature2.zza, Long.valueOf(feature2.getVersion()));
            }
            int length = zab.length;
            for (int i = 0; i < length; i++) {
                feature = zab[i];
                Long l = (Long) arrayMap.get(feature.zza);
                if (l == null || l.longValue() < feature.getVersion()) {
                    break;
                }
            }
        }
        feature = null;
        if (feature == null) {
            Api$Client api$Client2 = this.zac;
            zaiVar.zag(this.zae, api$Client2.requiresSignIn());
            try {
                zaiVar.zaf(this);
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                api$Client2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.zac.getClass().getName() + " could not execute call because it requires feature (" + feature.zza + ", " + feature.getVersion() + ").");
        if (!this.zaa.zas || !zacVar.zaa(this)) {
            zacVar.zae(new UnsupportedApiCallException(feature));
            return true;
        }
        zabs zabsVar = new zabs(this.zad, feature);
        int indexOf = this.zak.indexOf(zabsVar);
        if (indexOf >= 0) {
            zabs zabsVar2 = (zabs) this.zak.get(indexOf);
            this.zaa.zar.removeMessages(15, zabsVar2);
            zau zauVar = this.zaa.zar;
            zauVar.sendMessageDelayed(Message.obtain(zauVar, 15, zabsVar2), 5000L);
        } else {
            this.zak.add(zabsVar);
            zau zauVar2 = this.zaa.zar;
            zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 15, zabsVar), 5000L);
            zau zauVar3 = this.zaa.zar;
            zauVar3.sendMessageDelayed(Message.obtain(zauVar3, 16, zabsVar), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(2, null);
            if (!zaN(connectionResult)) {
                this.zaa.zaE(connectionResult, this.zah);
            }
        }
        return false;
    }

    public final boolean zaN(ConnectionResult connectionResult) {
        synchronized (GoogleApiManager.zac) {
            this.zaa.getClass();
        }
        return false;
    }

    public final void zao() {
        GoogleApiManager googleApiManager = this.zaa;
        zzah.checkHandlerThread(googleApiManager.zar);
        Api$Client api$Client = this.zac;
        if (api$Client.isConnected() || api$Client.isConnecting()) {
            return;
        }
        try {
            RealStrongMemoryCache realStrongMemoryCache = googleApiManager.zak;
            Context context = googleApiManager.zai;
            realStrongMemoryCache.getClass();
            zzah.checkNotNull(context);
            int minApkVersion = api$Client.getMinApkVersion();
            SparseIntArray sparseIntArray = (SparseIntArray) realStrongMemoryCache.weakMemoryCache;
            int i = sparseIntArray.get(minApkVersion, -1);
            if (i == -1) {
                i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= sparseIntArray.size()) {
                        i = -1;
                        break;
                    }
                    int keyAt = sparseIntArray.keyAt(i2);
                    if (keyAt > minApkVersion && sparseIntArray.get(keyAt) == 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i == -1) {
                    i = ((GoogleApiAvailability) realStrongMemoryCache.cache).isGooglePlayServicesAvailable(context, minApkVersion);
                }
                sparseIntArray.put(minApkVersion, i);
            }
            if (i != 0) {
                ConnectionResult connectionResult = new ConnectionResult(i, null);
                Log.w("GoogleApiManager", "The service for " + api$Client.getClass().getName() + " is not available: " + connectionResult.toString());
                zar(connectionResult, null);
                return;
            }
            zabu zabuVar = new zabu(googleApiManager, api$Client, this.zad);
            if (api$Client.requiresSignIn()) {
                zact zactVar = this.zai;
                zzah.checkNotNull(zactVar);
                SignInClientImpl signInClientImpl = zactVar.zag;
                if (signInClientImpl != null) {
                    signInClientImpl.disconnect();
                }
                Integer valueOf = Integer.valueOf(System.identityHashCode(zactVar));
                Request request = zactVar.zaf;
                request.lazyCacheControl = valueOf;
                zau zauVar = zactVar.zac;
                zactVar.zag = (SignInClientImpl) zactVar.zad.buildClient(zactVar.zab, zauVar.getLooper(), request, (SignInOptions) request.tags, zactVar, zactVar);
                zactVar.zah = zabuVar;
                Set set = zactVar.zae;
                if (set == null || set.isEmpty()) {
                    zauVar.post(new LiveData$1(9, zactVar));
                } else {
                    SignInClientImpl signInClientImpl2 = zactVar.zag;
                    signInClientImpl2.getClass();
                    signInClientImpl2.connect(new com.google.android.gms.common.internal.zah(signInClientImpl2));
                }
            }
            try {
                api$Client.connect(zabuVar);
            } catch (SecurityException e) {
                zar(new ConnectionResult(10), e);
            }
        } catch (IllegalStateException e2) {
            zar(new ConnectionResult(10), e2);
        }
    }

    public final void zap(zai zaiVar) {
        zzah.checkHandlerThread(this.zaa.zar);
        boolean isConnected = this.zac.isConnected();
        LinkedList linkedList = this.zab;
        if (isConnected) {
            if (zaM(zaiVar)) {
                zaJ();
                return;
            } else {
                linkedList.add(zaiVar);
                return;
            }
        }
        linkedList.add(zaiVar);
        ConnectionResult connectionResult = this.zal;
        if (connectionResult == null || connectionResult.zzb == 0 || connectionResult.zzc == null) {
            zao();
        } else {
            zar(connectionResult, null);
        }
    }

    public final void zar(ConnectionResult connectionResult, RuntimeException runtimeException) {
        SignInClientImpl signInClientImpl;
        zzah.checkHandlerThread(this.zaa.zar);
        zact zactVar = this.zai;
        if (zactVar != null && (signInClientImpl = zactVar.zag) != null) {
            signInClientImpl.disconnect();
        }
        zzah.checkHandlerThread(this.zaa.zar);
        this.zal = null;
        ((SparseIntArray) this.zaa.zak.weakMemoryCache).clear();
        zaD(connectionResult);
        if ((this.zac instanceof zap) && connectionResult.zzb != 24) {
            GoogleApiManager googleApiManager = this.zaa;
            googleApiManager.zaf = true;
            zau zauVar = googleApiManager.zar;
            zauVar.sendMessageDelayed(zauVar.obtainMessage(19), 300000L);
        }
        if (connectionResult.zzb == 4) {
            zaE(GoogleApiManager.zab);
            return;
        }
        if (this.zab.isEmpty()) {
            this.zal = connectionResult;
            return;
        }
        if (runtimeException != null) {
            zzah.checkHandlerThread(this.zaa.zar);
            zaF(null, runtimeException, false);
            return;
        }
        if (!this.zaa.zas) {
            zaE(GoogleApiManager.zaF(this.zad, connectionResult));
            return;
        }
        zaF(GoogleApiManager.zaF(this.zad, connectionResult), null, true);
        if (this.zab.isEmpty() || zaN(connectionResult) || this.zaa.zaE(connectionResult, this.zah)) {
            return;
        }
        if (connectionResult.zzb == 18) {
            this.zaj = true;
        }
        if (!this.zaj) {
            zaE(GoogleApiManager.zaF(this.zad, connectionResult));
            return;
        }
        GoogleApiManager googleApiManager2 = this.zaa;
        ApiKey apiKey = this.zad;
        zau zauVar2 = googleApiManager2.zar;
        zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 9, apiKey), 5000L);
    }

    public final void zas(ConnectionResult connectionResult) {
        zzah.checkHandlerThread(this.zaa.zar);
        Api$Client api$Client = this.zac;
        api$Client.disconnect("onSignInFailed for " + api$Client.getClass().getName() + " with " + String.valueOf(connectionResult));
        zar(connectionResult, null);
    }

    public final void zav() {
        zzah.checkHandlerThread(this.zaa.zar);
        Status status = GoogleApiManager.zaa;
        zaE(status);
        this.zae.zah(false, status);
        for (ListenerHolder$ListenerKey listenerHolder$ListenerKey : (ListenerHolder$ListenerKey[]) this.zag.keySet().toArray(new ListenerHolder$ListenerKey[0])) {
            zap(new zah(new TaskCompletionSource()));
        }
        zaD(new ConnectionResult(4));
        Api$Client api$Client = this.zac;
        if (api$Client.isConnected()) {
            api$Client.onUserSignOut(new RequestService(this));
        }
    }
}
