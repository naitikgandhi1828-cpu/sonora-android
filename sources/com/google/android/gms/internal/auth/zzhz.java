package com.google.android.gms.internal.auth;

import android.net.Uri;
import android.util.Base64;
import androidx.collection.ArrayMap;
import androidx.media3.common.FlagSet;

/* loaded from: classes.dex */
public final class zzhz implements zzhx {
    public static final zzcv zze;
    public static final zzcv zzj;

    static {
        Uri uri;
        ArrayMap arrayMap = zzcr.zza;
        synchronized (zzcr.class) {
            ArrayMap arrayMap2 = zzcr.zza;
            uri = (Uri) arrayMap2.get("com.google.android.gms.auth_account");
            if (uri == null) {
                uri = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
                arrayMap2.put("com.google.android.gms.auth_account", uri);
            }
        }
        FlagSet.Builder builder = new FlagSet.Builder(uri, true, true);
        new zzcv(builder, "getTokenRefactor__account_data_service_sample_percentage", Double.valueOf(0.0d), 2);
        builder.zze("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        builder.zzd(20L, "getTokenRefactor__account_manager_timeout_seconds");
        builder.zzd(0L, "getTokenRefactor__android_id_shift");
        try {
            zze = new zzcv(builder, "getTokenRefactor__blocked_packages", zzhs.zzp(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), 3);
            builder.zze("getTokenRefactor__chimera_get_token_evolved", true);
            builder.zzd(20L, "getTokenRefactor__clear_token_timeout_seconds");
            builder.zzd(20L, "getTokenRefactor__default_task_timeout_seconds");
            builder.zze("getTokenRefactor__gaul_accounts_api_evolved", false);
            zzj = builder.zze("getTokenRefactor__gaul_token_api_evolved", false);
            builder.zzd(120L, "getTokenRefactor__get_token_timeout_seconds");
            builder.zze("getTokenRefactor__gms_account_authenticator_evolved", true);
            new zzcv(builder, "getTokenRefactor__gms_account_authenticator_sample_percentage", Double.valueOf(0.0d), 2);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }
}
