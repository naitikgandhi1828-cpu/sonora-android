package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.internal.p000authapi.zbas;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class zbe extends GmsClient {
    public final GoogleSignInOptions zba;

    public zbe(Context context, Looper looper, Request request, GoogleSignInOptions googleSignInOptions, zabq zabqVar, zabq zabqVar2) {
        super(context, looper, 91, request, zabqVar, zabqVar2);
        GoogleSignInOptions.Builder builder;
        if (googleSignInOptions != null) {
            builder = new GoogleSignInOptions.Builder();
            builder.zaa = new HashSet();
            builder.zah = new HashMap();
            builder.zaa = new HashSet(googleSignInOptions.zah);
            builder.zab = googleSignInOptions.zak;
            builder.zac = googleSignInOptions.zal;
            builder.zad = googleSignInOptions.zaj;
            builder.zae = googleSignInOptions.zam;
            builder.zaf = googleSignInOptions.zai;
            builder.zag = googleSignInOptions.zan;
            builder.zah = GoogleSignInOptions.zam(googleSignInOptions.zao);
            builder.zai = googleSignInOptions.zap;
        } else {
            builder = new GoogleSignInOptions.Builder();
            builder.zaa = new HashSet();
            builder.zah = new HashMap();
        }
        byte[] bArr = new byte[16];
        zbas.zba.nextBytes(bArr);
        builder.zai = Base64.encodeToString(bArr, 11);
        Set<Scope> set = (Set) request.headers;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = builder.zaa;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        Scope scope2 = GoogleSignInOptions.zae;
        HashSet hashSet2 = builder.zaa;
        if (hashSet2.contains(scope2)) {
            Scope scope3 = GoogleSignInOptions.zad;
            if (hashSet2.contains(scope3)) {
                hashSet2.remove(scope3);
            }
        }
        if (builder.zad && (builder.zaf == null || !hashSet2.isEmpty())) {
            builder.zaa.add(GoogleSignInOptions.zac);
        }
        this.zba = new GoogleSignInOptions(3, new ArrayList(hashSet2), builder.zaf, builder.zad, builder.zab, builder.zac, builder.zae, builder.zag, builder.zah, builder.zai);
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof zbs ? (zbs) queryLocalInterface : new zbs(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 1);
    }

    @Override // com.google.android.gms.common.api.Api$Client
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.GmsClient
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
