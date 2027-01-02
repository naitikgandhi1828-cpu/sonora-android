package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.Feature;

/* loaded from: classes.dex */
public abstract class zbar {
    public static final Feature zbc;
    public static final Feature[] zbk;

    static {
        Feature feature = new Feature(9L, "auth_api_credentials_begin_sign_in");
        Feature feature2 = new Feature(2L, "auth_api_credentials_sign_out");
        Feature feature3 = new Feature(1L, "auth_api_credentials_authorize");
        zbc = feature3;
        zbk = new Feature[]{feature, feature2, feature3, new Feature(1L, "auth_api_credentials_revoke_access"), new Feature(4L, "auth_api_credentials_save_password"), new Feature(6L, "auth_api_credentials_get_sign_in_intent"), new Feature(3L, "auth_api_credentials_save_account_linking_token"), new Feature(3L, "auth_api_credentials_get_phone_number_hint_intent"), new Feature(1L, "auth_api_credentials_verify_with_google"), new Feature(1L, "auth_api_credentials_credential_provider")};
    }
}
