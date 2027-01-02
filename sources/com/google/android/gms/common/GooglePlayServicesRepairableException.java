package com.google.android.gms.common;

import android.content.Intent;

/* loaded from: classes.dex */
public final class GooglePlayServicesRepairableException extends Exception {
    public final Intent zza$1;

    public GooglePlayServicesRepairableException(Intent intent, int i) {
        super("Google Play Services not available");
        this.zza$1 = intent;
    }
}
