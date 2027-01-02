package com.google.android.gms.tasks;

import coil.request.RequestService;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzl implements zzq {
    public final /* synthetic */ int $r8$classId;
    public final Executor zza;
    public final Object zzb;
    public final Object zzc;

    public zzl(zzt zztVar, RequestService requestService, int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                this.zzb = new Object();
                this.zza = zztVar;
                this.zzc = requestService;
                break;
            default:
                this.zzb = new Object();
                this.zza = zztVar;
                this.zzc = requestService;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(zzw zzwVar) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (zzwVar.isSuccessful()) {
                    return;
                }
                synchronized (this.zzb) {
                }
                zzt zztVar = (zzt) this.zza;
                zzi zziVar = new zzi(7, (Object) this, (Object) zzwVar, false);
                zztVar.getClass();
                zziVar.run();
                return;
            case 1:
                if (zzwVar.isSuccessful()) {
                    synchronized (this.zzb) {
                    }
                    ((zzt) this.zza).getClass();
                    synchronized (this.zzb) {
                        RequestService requestService = (RequestService) this.zzc;
                        zzwVar.getResult();
                        ((CountDownLatch) requestService.systemCallbacks).countDown();
                    }
                    return;
                }
                return;
            default:
                synchronized (this.zzb) {
                }
                this.zza.execute(new zzi(0, (Object) this, (Object) zzwVar, false));
                return;
        }
    }

    public zzl(Executor executor, OnCompleteListener onCompleteListener) {
        this.$r8$classId = 2;
        this.zzb = new Object();
        this.zza = executor;
        this.zzc = onCompleteListener;
    }
}
