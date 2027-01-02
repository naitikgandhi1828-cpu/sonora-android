package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzo {
    public static final Uri zza = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
    public final String zzb;
    public final String zzc;
    public final ComponentName zzd;
    public final boolean zzf;

    public zzo(ComponentName componentName) {
        this.zzb = null;
        this.zzc = null;
        zzah.checkNotNull(componentName);
        this.zzd = componentName;
        this.zzf = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzo)) {
            return false;
        }
        zzo zzoVar = (zzo) obj;
        return zzah.equal(this.zzb, zzoVar.zzb) && zzah.equal(this.zzc, zzoVar.zzc) && zzah.equal(this.zzd, zzoVar.zzd) && this.zzf == zzoVar.zzf;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzb, this.zzc, this.zzd, 4225, Boolean.valueOf(this.zzf)});
    }

    public final String toString() {
        String str = this.zzb;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.zzd;
        zzah.checkNotNull(componentName);
        return componentName.flattenToString();
    }

    public final Intent zzb(Context context) {
        Bundle bundle;
        String str = this.zzb;
        if (str == null) {
            return new Intent().setComponent(this.zzd);
        }
        if (this.zzf) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("serviceActionBundleKey", str);
            try {
                bundle = context.getContentResolver().call(zza, "serviceIntentCall", (String) null, bundle2);
            } catch (IllegalArgumentException e) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                bundle = null;
            }
            r3 = bundle != null ? (Intent) bundle.getParcelable("serviceResponseIntentKey") : null;
            if (r3 == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return r3 == null ? new Intent(str).setPackage(this.zzc) : r3;
    }

    public zzo(String str, boolean z) {
        zzah.checkNotEmpty(str);
        this.zzb = str;
        zzah.checkNotEmpty("com.google.android.gms");
        this.zzc = "com.google.android.gms";
        this.zzd = null;
        this.zzf = z;
    }
}
