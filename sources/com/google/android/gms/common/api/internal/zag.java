package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.android.gms.tasks.zzl;
import com.google.android.gms.tasks.zzr;
import com.google.android.gms.tasks.zzw;
import java.util.Map;
import okio.Path;

/* loaded from: classes.dex */
public final class zag extends zac {
    public final zacv zaa;
    public final TaskCompletionSource zab;
    public final Path.Companion zad;

    public zag(int i, zacv zacvVar, TaskCompletionSource taskCompletionSource, Path.Companion companion) {
        super(i);
        this.zab = taskCompletionSource;
        this.zaa = zacvVar;
        this.zad = companion;
        if (i == 2 && zacvVar.zab) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final boolean zaa(zabq zabqVar) {
        return this.zaa.zab;
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final Feature[] zab(zabq zabqVar) {
        return (Feature[]) this.zaa.zaa$1;
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zad(Status status) {
        this.zad.getClass();
        this.zab.trySetException(zzah.fromStatus(status));
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zae(RuntimeException runtimeException) {
        this.zab.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zaf(zabq zabqVar) {
        TaskCompletionSource taskCompletionSource = this.zab;
        try {
            zacv zacvVar = this.zaa;
            ((RemoteCall) ((zacv) zacvVar.zaa).zaa).accept(zabqVar.zac, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            zad(zai.zah(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zag(RealStrongMemoryCache realStrongMemoryCache, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) realStrongMemoryCache.cache;
        TaskCompletionSource taskCompletionSource = this.zab;
        map.put(taskCompletionSource, valueOf);
        RealStrongMemoryCache realStrongMemoryCache2 = new RealStrongMemoryCache(18, realStrongMemoryCache, taskCompletionSource, false);
        zzw zzwVar = taskCompletionSource.zza;
        zzwVar.getClass();
        ((zzr) zzwVar.zzb).zza(new zzl(TaskExecutors.MAIN_THREAD, realStrongMemoryCache2));
        zzwVar.zzi();
    }
}
