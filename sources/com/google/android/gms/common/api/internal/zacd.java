package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzk;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.zzw;

/* loaded from: classes.dex */
public final class zacd implements OnCompleteListener {
    public final GoogleApiManager zaa;
    public final int zab;
    public final ApiKey zac;
    public final long zad;
    public final long zae;

    public zacd(GoogleApiManager googleApiManager, int i, ApiKey apiKey, long j, long j2) {
        this.zaa = googleApiManager;
        this.zab = i;
        this.zac = apiKey;
        this.zad = j;
        this.zae = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ConnectionTelemetryConfiguration zab(zabq zabqVar, GmsClient gmsClient, int i) {
        zzk zzkVar = gmsClient.zzD;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar == null ? null : zzkVar.zzd;
        if (connectionTelemetryConfiguration != null && connectionTelemetryConfiguration.zzb) {
            int[] iArr = connectionTelemetryConfiguration.zzd;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = connectionTelemetryConfiguration.zzf;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                }
                if (zabqVar.zam >= connectionTelemetryConfiguration.zze) {
                    return connectionTelemetryConfiguration;
                }
                return null;
            }
            while (i2 < iArr.length) {
                if (iArr[i2] != i) {
                    i2++;
                } else if (zabqVar.zam >= connectionTelemetryConfiguration.zze) {
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(zzw zzwVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        GoogleApiManager googleApiManager = this.zaa;
        if (googleApiManager.zaD()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) com.google.android.gms.common.internal.zah.getInstance().zaa;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.zzb) {
                zabq zabqVar = (zabq) googleApiManager.zan.get(this.zac);
                if (zabqVar != null) {
                    Api$Client api$Client = zabqVar.zac;
                    if (api$Client instanceof GmsClient) {
                        GmsClient gmsClient = (GmsClient) api$Client;
                        long j3 = this.zad;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        int i7 = gmsClient.zzy;
                        if (rootTelemetryConfiguration != null) {
                            z &= rootTelemetryConfiguration.zzc;
                            boolean z2 = gmsClient.zzD != null;
                            i = rootTelemetryConfiguration.zzd;
                            i3 = rootTelemetryConfiguration.zza;
                            if (!z2 || gmsClient.isConnecting()) {
                                i2 = rootTelemetryConfiguration.zze;
                            } else {
                                ConnectionTelemetryConfiguration zab = zab(zabqVar, gmsClient, this.zab);
                                if (zab == null) {
                                    return;
                                }
                                boolean z3 = zab.zzc && j3 > 0;
                                i2 = zab.zze;
                                z = z3;
                            }
                        } else {
                            i = 5000;
                            i2 = 100;
                            i3 = 0;
                        }
                        int i8 = i;
                        if (zzwVar.isSuccessful()) {
                            i4 = 0;
                        } else {
                            Exception exception = zzwVar.getException();
                            if (exception instanceof ApiException) {
                                Status status = ((ApiException) exception).mStatus;
                                i6 = status.zzb;
                                ConnectionResult connectionResult = status.zze;
                                if (connectionResult != null) {
                                    i4 = connectionResult.zzb;
                                }
                            } else {
                                i6 = 101;
                            }
                            i4 = -1;
                        }
                        if (z) {
                            j = j3;
                            j2 = System.currentTimeMillis();
                            i5 = (int) (SystemClock.elapsedRealtime() - this.zae);
                        } else {
                            i5 = -1;
                            j = 0;
                            j2 = 0;
                        }
                        zace zaceVar = new zace(new MethodInvocation(this.zab, i6, i4, j, j2, null, null, i7, i5), i3, i8, i2);
                        zau zauVar = googleApiManager.zar;
                        zauVar.sendMessage(zauVar.obtainMessage(18, zaceVar));
                    }
                }
            }
        }
    }
}
