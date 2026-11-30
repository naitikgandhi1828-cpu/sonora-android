package com.google.android.gms.internal.auth;

import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.signin.zaa;
import com.google.common.base.Splitter;
import okio.Path;

/* loaded from: classes.dex */
public final class zzab extends GoogleApi {
    public static final RealStrongMemoryCache zzc = new RealStrongMemoryCache("GoogleAuthService.API", new zaa(5), new Path.Companion(18));
    public static final Splitter zzd = new Splitter("Auth", new String[]{"GoogleAuthServiceClient"});
}
