package com.google.android.gms.signin.internal;

import android.os.Parcel;
import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.tasks.zzi;

/* loaded from: classes.dex */
public abstract class zac extends zab {
    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                com.google.android.gms.internal.base.zac.zab(parcel);
                break;
            case 4:
                com.google.android.gms.internal.base.zac.zab(parcel);
                break;
            case OffsetKt.Right /* 5 */:
            default:
                return false;
            case OffsetKt.End /* 6 */:
                com.google.android.gms.internal.base.zac.zab(parcel);
                break;
            case 7:
                com.google.android.gms.internal.base.zac.zab(parcel);
                break;
            case 8:
                zak zakVar = (zak) com.google.android.gms.internal.base.zac.zaa(parcel, zak.CREATOR);
                com.google.android.gms.internal.base.zac.zab(parcel);
                zact zactVar = (zact) this;
                zactVar.zac.post(new zzi(6, (Object) zactVar, (Object) zakVar, false));
                break;
            case OffsetKt.Start /* 9 */:
                com.google.android.gms.internal.base.zac.zab(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
