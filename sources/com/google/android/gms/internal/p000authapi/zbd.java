package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.GmsClient;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class zbd extends GmsClient {
    public final com.google.android.gms.auth.api.zbd zba;

    public zbd(Context context, Looper looper, Request request, com.google.android.gms.auth.api.zbd zbdVar, zabq zabqVar, zabq zabqVar2) {
        super(context, looper, 68, request, zabqVar, zabqVar2);
        zbdVar = zbdVar == null ? com.google.android.gms.auth.api.zbd.zba : zbdVar;
        RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(16, (char) 0);
        realStrongMemoryCache.weakMemoryCache = Boolean.FALSE;
        com.google.android.gms.auth.api.zbd zbdVar2 = com.google.android.gms.auth.api.zbd.zba;
        zbdVar.getClass();
        realStrongMemoryCache.weakMemoryCache = Boolean.valueOf(zbdVar.zbc);
        realStrongMemoryCache.cache = zbdVar.zbd;
        byte[] bArr = new byte[16];
        zbas.zba.nextBytes(bArr);
        realStrongMemoryCache.cache = Base64.encodeToString(bArr, 11);
        this.zba = new com.google.android.gms.auth.api.zbd(realStrongMemoryCache);
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof zbe ? (zbe) queryLocalInterface : new zbe(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 1);
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final Bundle getGetServiceRequestExtraArgs() {
        com.google.android.gms.auth.api.zbd zbdVar = this.zba;
        zbdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", zbdVar.zbc);
        bundle.putString("log_session_id", zbdVar.zbd);
        return bundle;
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
