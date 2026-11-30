package com.google.android.gms.common;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class GooglePlayServicesUtil {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static boolean zza = false;
    public static boolean zzb = false;
    public static final AtomicBoolean sCanceledAvailabilityNotification = new AtomicBoolean();
    public static final AtomicBoolean zzc = new AtomicBoolean();

    public static void ensurePlayServicesAvailable(Context context) {
        GoogleApiAvailabilityLight googleApiAvailabilityLight = GoogleApiAvailabilityLight.zza;
        int isGooglePlayServicesAvailable = googleApiAvailabilityLight.isGooglePlayServicesAvailable(context, 8400000);
        if (isGooglePlayServicesAvailable != 0) {
            Intent errorResolutionIntent = googleApiAvailabilityLight.getErrorResolutionIntent(context, isGooglePlayServicesAvailable, "e");
            Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + isGooglePlayServicesAvailable);
            if (errorResolutionIntent != null) {
                throw new GooglePlayServicesRepairableException(errorResolutionIntent, isGooglePlayServicesAvailable);
            }
            throw new GooglePlayServicesNotAvailableException();
        }
    }
}
