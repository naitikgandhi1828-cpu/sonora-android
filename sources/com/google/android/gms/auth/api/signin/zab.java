package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import kotlin.io.CloseableKt;

/* loaded from: classes.dex */
public final class zab implements Parcelable.Creator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ zab(int i) {
        this.$r8$classId = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int validateObjectHeader = CloseableKt.validateObjectHeader(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Uri uri = null;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList = null;
                String str7 = null;
                String str8 = null;
                long j = 0;
                int i = 0;
                while (parcel.dataPosition() < validateObjectHeader) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            i = CloseableKt.readInt(parcel, readInt);
                            break;
                        case 2:
                            str = CloseableKt.createString(parcel, readInt);
                            break;
                        case 3:
                            str2 = CloseableKt.createString(parcel, readInt);
                            break;
                        case 4:
                            str3 = CloseableKt.createString(parcel, readInt);
                            break;
                        case OffsetKt.Right /* 5 */:
                            str4 = CloseableKt.createString(parcel, readInt);
                            break;
                        case OffsetKt.End /* 6 */:
                            uri = (Uri) CloseableKt.createParcelable(parcel, readInt, Uri.CREATOR);
                            break;
                        case 7:
                            str5 = CloseableKt.createString(parcel, readInt);
                            break;
                        case '\b':
                            CloseableKt.zzb(parcel, readInt, 8);
                            j = parcel.readLong();
                            break;
                        case OffsetKt.Start /* 9 */:
                            str6 = CloseableKt.createString(parcel, readInt);
                            break;
                        case OffsetKt.Left /* 10 */:
                            arrayList = CloseableKt.createTypedList(parcel, readInt, Scope.CREATOR);
                            break;
                        case 11:
                            str7 = CloseableKt.createString(parcel, readInt);
                            break;
                        case '\f':
                            str8 = CloseableKt.createString(parcel, readInt);
                            break;
                        default:
                            CloseableKt.skipUnknownField(parcel, readInt);
                            break;
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader);
                return new GoogleSignInAccount(i, str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
            case 1:
                int validateObjectHeader2 = CloseableKt.validateObjectHeader(parcel);
                ArrayList arrayList2 = null;
                ArrayList arrayList3 = null;
                Account account = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                int i2 = 0;
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                while (parcel.dataPosition() < validateObjectHeader2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i2 = CloseableKt.readInt(parcel, readInt2);
                            break;
                        case 2:
                            arrayList3 = CloseableKt.createTypedList(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) CloseableKt.createParcelable(parcel, readInt2, Account.CREATOR);
                            break;
                        case 4:
                            z = CloseableKt.readBoolean(parcel, readInt2);
                            break;
                        case OffsetKt.Right /* 5 */:
                            z2 = CloseableKt.readBoolean(parcel, readInt2);
                            break;
                        case OffsetKt.End /* 6 */:
                            z3 = CloseableKt.readBoolean(parcel, readInt2);
                            break;
                        case 7:
                            str9 = CloseableKt.createString(parcel, readInt2);
                            break;
                        case '\b':
                            str10 = CloseableKt.createString(parcel, readInt2);
                            break;
                        case OffsetKt.Start /* 9 */:
                            arrayList2 = CloseableKt.createTypedList(parcel, readInt2, GoogleSignInOptionsExtensionParcelable.CREATOR);
                            break;
                        case OffsetKt.Left /* 10 */:
                            str11 = CloseableKt.createString(parcel, readInt2);
                            break;
                        default:
                            CloseableKt.skipUnknownField(parcel, readInt2);
                            break;
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader2);
                return new GoogleSignInOptions(i2, arrayList3, account, z, z2, z3, str9, str10, GoogleSignInOptions.zam(arrayList2), str11);
            default:
                int validateObjectHeader3 = CloseableKt.validateObjectHeader(parcel);
                String str12 = "";
                GoogleSignInAccount googleSignInAccount = null;
                String str13 = "";
                while (parcel.dataPosition() < validateObjectHeader3) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 4) {
                        str12 = CloseableKt.createString(parcel, readInt3);
                    } else if (c == 7) {
                        googleSignInAccount = (GoogleSignInAccount) CloseableKt.createParcelable(parcel, readInt3, GoogleSignInAccount.CREATOR);
                    } else if (c != '\b') {
                        CloseableKt.skipUnknownField(parcel, readInt3);
                    } else {
                        str13 = CloseableKt.createString(parcel, readInt3);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader3);
                return new SignInAccount(str12, googleSignInAccount, str13);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GoogleSignInAccount[i];
            case 1:
                return new GoogleSignInOptions[i];
            default:
                return new SignInAccount[i];
        }
    }
}
