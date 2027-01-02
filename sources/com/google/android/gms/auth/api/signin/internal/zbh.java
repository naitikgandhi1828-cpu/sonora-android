package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;

/* loaded from: classes.dex */
public final class zbh extends zab implements zbr {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ zbi zba;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbh(zbi zbiVar, int i) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 1);
        this.$r8$classId = i;
        this.zba = zbiVar;
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zba(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 101:
                com.google.android.gms.internal.p000authapi.zbc.zbb(parcel);
                throw new UnsupportedOperationException();
            case 102:
                Status status = (Status) com.google.android.gms.internal.p000authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p000authapi.zbc.zbb(parcel);
                zbc(status);
                break;
            case 103:
                Status status2 = (Status) com.google.android.gms.internal.p000authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p000authapi.zbc.zbb(parcel);
                zbb(status2);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zbr
    public void zbb(Status status) {
        switch (this.$r8$classId) {
            case 1:
                this.zba.setResult(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zbr
    public void zbc(Status status) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.zba.setResult(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
