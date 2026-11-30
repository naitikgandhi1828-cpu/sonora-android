package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import coil.memory.RealStrongMemoryCache;
import coil.util.Bitmaps;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.zba;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.signin.zaa;
import okio.Path;

/* loaded from: classes.dex */
public final class zbz extends GoogleApi {
    public static final RealStrongMemoryCache zbc = new RealStrongMemoryCache("Auth.Api.Identity.Authorization.API", new zaa(4), new Path.Companion(18));
    public final String zbd;

    public zbz(Context context, zba zbaVar) {
        super(context, zbc, zbaVar, GoogleApi.Settings.DEFAULT_SETTINGS);
        byte[] bArr = new byte[16];
        zbas.zba.nextBytes(bArr);
        this.zbd = Base64.encodeToString(bArr, 11);
    }

    public final AuthorizationResult getAuthorizationResultFromIntent(Intent intent) {
        Status status = Status.RESULT_INTERNAL_ERROR;
        if (intent == null) {
            throw new ApiException(status);
        }
        Status status2 = (Status) Bitmaps.deserializeFromIntentExtra(intent, "status", Status.CREATOR);
        if (status2 == null) {
            throw new ApiException(Status.RESULT_CANCELED);
        }
        if (!status2.isSuccess()) {
            throw new ApiException(status2);
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) Bitmaps.deserializeFromIntentExtra(intent, "authorization_result", AuthorizationResult.CREATOR);
        if (authorizationResult != null) {
            return authorizationResult;
        }
        throw new ApiException(status);
    }
}
