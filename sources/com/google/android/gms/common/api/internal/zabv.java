package com.google.android.gms.common.api.internal;

import com.google.android.gms.auth.api.signin.internal.zbi;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.base.zau;

/* loaded from: classes.dex */
public final class zabv extends GoogleApiClient {
    public final GoogleApi zaa;

    public zabv(GoogleApi googleApi) {
        this.zaa = googleApi;
    }

    public final zbi execute(zbi zbiVar) {
        GoogleApi googleApi = this.zaa;
        googleApi.getClass();
        boolean z = true;
        if (!zbiVar.zaq && !((Boolean) BasePendingResult.zaa.get()).booleanValue()) {
            z = false;
        }
        zbiVar.zaq = z;
        GoogleApiManager googleApiManager = googleApi.zaa;
        googleApiManager.getClass();
        zach zachVar = new zach(new zae(zbiVar), googleApiManager.zam.get(), googleApi);
        zau zauVar = googleApiManager.zar;
        zauVar.sendMessage(zauVar.obtainMessage(4, zachVar));
        return zbiVar;
    }
}
