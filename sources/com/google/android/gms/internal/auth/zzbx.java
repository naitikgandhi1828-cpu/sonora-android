package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.io.CloseableKt;

/* loaded from: classes.dex */
public final class zzbx implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int validateObjectHeader = CloseableKt.validateObjectHeader(parcel);
        String str = null;
        int i = 0;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                i = CloseableKt.readInt(parcel, readInt);
            } else if (c != 2) {
                CloseableKt.skipUnknownField(parcel, readInt);
            } else {
                str = CloseableKt.createString(parcel, readInt);
            }
        }
        CloseableKt.ensureAtEnd(parcel, validateObjectHeader);
        return new zzbw(str, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbw[i];
    }
}
