package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.auth.api.signin.internal.zbi;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zap;
import java.util.Map;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class zae extends zai {
    public final zbi zaa;

    public zae(zbi zbiVar) {
        super(1);
        this.zaa = zbiVar;
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zad(Status status) {
        try {
            this.zaa.setFailedResult(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zae(RuntimeException runtimeException) {
        try {
            this.zaa.setFailedResult(new Status(10, ErrorCode$EnumUnboxingLocalUtility.m(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zaf(zabq zabqVar) {
        try {
            zbi zbiVar = this.zaa;
            Api$Client api$Client = zabqVar.zac;
            zbiVar.getClass();
            try {
                zbiVar.doExecute(api$Client);
            } catch (DeadObjectException e) {
                zbiVar.setFailedResult(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                zbiVar.setFailedResult(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            zae(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zag(RealStrongMemoryCache realStrongMemoryCache, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) realStrongMemoryCache.weakMemoryCache;
        zbi zbiVar = this.zaa;
        map.put(zbiVar, valueOf);
        zbiVar.addStatusListener(new zap(realStrongMemoryCache, zbiVar));
    }
}
