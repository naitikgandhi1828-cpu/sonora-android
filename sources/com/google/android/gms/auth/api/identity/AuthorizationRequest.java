package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import coil.size.Dimension;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzah;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new ParcelImpl.AnonymousClass1(28);
    public final List zba;
    public final String zbb;
    public final boolean zbc;
    public final boolean zbd;
    public final Account zbe;
    public final String zbf;
    public final String zbg;
    public final boolean zbh;
    public final Bundle zbi;
    public final boolean zbj;

    public AuthorizationRequest(List list, String str, boolean z, boolean z2, Account account, String str2, String str3, boolean z3, Bundle bundle, boolean z4) {
        boolean z5 = false;
        if (list != null && !list.isEmpty()) {
            z5 = true;
        }
        zzah.checkArgument("requestedScopes cannot be null or empty", z5);
        this.zba = list;
        this.zbb = str;
        this.zbc = z;
        this.zbd = z2;
        this.zbe = account;
        this.zbf = str2;
        this.zbg = str3;
        this.zbh = z3;
        this.zbi = bundle;
        this.zbj = z4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        List list = this.zba;
        if (list.size() == authorizationRequest.zba.size() && list.containsAll(authorizationRequest.zba)) {
            Bundle bundle = this.zbi;
            Bundle bundle2 = authorizationRequest.zbi;
            if (bundle == null) {
                if (bundle2 == null) {
                    bundle2 = null;
                }
                return false;
            }
            if (bundle == null || bundle2 != null) {
                if (bundle != null) {
                    if (bundle.size() != bundle2.size()) {
                        return false;
                    }
                    for (String str : bundle.keySet()) {
                        if (!zzah.equal(bundle.getString(str), bundle2.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.zbc == authorizationRequest.zbc && this.zbh == authorizationRequest.zbh && this.zbd == authorizationRequest.zbd && this.zbj == authorizationRequest.zbj && zzah.equal(this.zbb, authorizationRequest.zbb) && zzah.equal(this.zbe, authorizationRequest.zbe) && zzah.equal(this.zbf, authorizationRequest.zbf) && zzah.equal(this.zbg, authorizationRequest.zbg)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb, Boolean.valueOf(this.zbc), Boolean.valueOf(this.zbh), Boolean.valueOf(this.zbd), this.zbe, this.zbf, this.zbg, this.zbi, Boolean.valueOf(this.zbj)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        Dimension.writeTypedList(parcel, 1, this.zba);
        Dimension.writeString(parcel, 2, this.zbb);
        Dimension.zzc(parcel, 3, 4);
        parcel.writeInt(this.zbc ? 1 : 0);
        Dimension.zzc(parcel, 4, 4);
        parcel.writeInt(this.zbd ? 1 : 0);
        Dimension.writeParcelable(parcel, 5, this.zbe, i);
        Dimension.writeString(parcel, 6, this.zbf);
        Dimension.writeString(parcel, 7, this.zbg);
        Dimension.zzc(parcel, 8, 4);
        parcel.writeInt(this.zbh ? 1 : 0);
        Dimension.writeBundle(parcel, 9, this.zbi);
        Dimension.zzc(parcel, 10, 4);
        parcel.writeInt(this.zbj ? 1 : 0);
        Dimension.zzb(parcel, zza);
    }
}
