package com.google.android.gms.common;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.OffsetKt;
import coil.size.Dimension;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zaa;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zak;
import java.util.ArrayList;
import kotlin.io.CloseableKt;

/* loaded from: classes.dex */
public final class zzb implements Parcelable.Creator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ zzb(int i) {
        this.$r8$classId = i;
    }

    public static void zza(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int zza = Dimension.zza(parcel, 20293);
        int i2 = getServiceRequest.zzc;
        Dimension.zzc(parcel, 1, 4);
        parcel.writeInt(i2);
        Dimension.zzc(parcel, 2, 4);
        parcel.writeInt(getServiceRequest.zzd);
        Dimension.zzc(parcel, 3, 4);
        parcel.writeInt(getServiceRequest.zze);
        Dimension.writeString(parcel, 4, getServiceRequest.zzf);
        IBinder iBinder = getServiceRequest.zzg;
        if (iBinder != null) {
            int zza2 = Dimension.zza(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            Dimension.zzb(parcel, zza2);
        }
        Dimension.writeTypedArray(parcel, 6, getServiceRequest.zzh, i);
        Dimension.writeBundle(parcel, 7, getServiceRequest.zzi);
        Dimension.writeParcelable(parcel, 8, getServiceRequest.zzj, i);
        Dimension.writeTypedArray(parcel, 10, getServiceRequest.zzk, i);
        Dimension.writeTypedArray(parcel, 11, getServiceRequest.zzl, i);
        Dimension.zzc(parcel, 12, 4);
        parcel.writeInt(getServiceRequest.zzm ? 1 : 0);
        Dimension.zzc(parcel, 13, 4);
        parcel.writeInt(getServiceRequest.zzn);
        boolean z = getServiceRequest.zzo;
        Dimension.zzc(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        Dimension.writeString(parcel, 15, getServiceRequest.zzp);
        Dimension.zzb(parcel, zza);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int validateObjectHeader = CloseableKt.validateObjectHeader(parcel);
                PendingIntent pendingIntent = null;
                int i = 0;
                int i2 = 0;
                String str = null;
                while (parcel.dataPosition() < validateObjectHeader) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = CloseableKt.readInt(parcel, readInt);
                    } else if (c == 2) {
                        i2 = CloseableKt.readInt(parcel, readInt);
                    } else if (c == 3) {
                        pendingIntent = (PendingIntent) CloseableKt.createParcelable(parcel, readInt, PendingIntent.CREATOR);
                    } else if (c != 4) {
                        CloseableKt.skipUnknownField(parcel, readInt);
                    } else {
                        str = CloseableKt.createString(parcel, readInt);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader);
                return new ConnectionResult(i, i2, pendingIntent, str);
            case 1:
                int validateObjectHeader2 = CloseableKt.validateObjectHeader(parcel);
                Bundle bundle = null;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < validateObjectHeader2) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 1) {
                        i3 = CloseableKt.readInt(parcel, readInt2);
                    } else if (c2 == 2) {
                        i4 = CloseableKt.readInt(parcel, readInt2);
                    } else if (c2 != 3) {
                        CloseableKt.skipUnknownField(parcel, readInt2);
                    } else {
                        bundle = CloseableKt.createBundle(parcel, readInt2);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader2);
                return new GoogleSignInOptionsExtensionParcelable(i3, i4, bundle);
            case 2:
                int validateObjectHeader3 = CloseableKt.validateObjectHeader(parcel);
                String str2 = null;
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < validateObjectHeader3) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        str2 = CloseableKt.createString(parcel, readInt3);
                    } else if (c3 != 5) {
                        CloseableKt.skipUnknownField(parcel, readInt3);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) CloseableKt.createParcelable(parcel, readInt3, GoogleSignInOptions.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader3);
                return new SignInConfiguration(str2, googleSignInOptions);
            case 3:
                int validateObjectHeader4 = CloseableKt.validateObjectHeader(parcel);
                String str3 = null;
                int i5 = 0;
                while (parcel.dataPosition() < validateObjectHeader4) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 1) {
                        i5 = CloseableKt.readInt(parcel, readInt4);
                    } else if (c4 != 2) {
                        CloseableKt.skipUnknownField(parcel, readInt4);
                    } else {
                        str3 = CloseableKt.createString(parcel, readInt4);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader4);
                return new Scope(str3, i5);
            case 4:
                int validateObjectHeader5 = CloseableKt.validateObjectHeader(parcel);
                String str4 = null;
                ConnectionResult connectionResult = null;
                int i6 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < validateObjectHeader5) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 1) {
                        i6 = CloseableKt.readInt(parcel, readInt5);
                    } else if (c5 == 2) {
                        str4 = CloseableKt.createString(parcel, readInt5);
                    } else if (c5 == 3) {
                        pendingIntent2 = (PendingIntent) CloseableKt.createParcelable(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c5 != 4) {
                        CloseableKt.skipUnknownField(parcel, readInt5);
                    } else {
                        connectionResult = (ConnectionResult) CloseableKt.createParcelable(parcel, readInt5, ConnectionResult.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader5);
                return new Status(i6, str4, pendingIntent2, connectionResult);
            case OffsetKt.Right /* 5 */:
                int validateObjectHeader6 = CloseableKt.validateObjectHeader(parcel);
                ArrayList arrayList = null;
                int i7 = 0;
                while (parcel.dataPosition() < validateObjectHeader6) {
                    int readInt6 = parcel.readInt();
                    char c6 = (char) readInt6;
                    if (c6 == 1) {
                        i7 = CloseableKt.readInt(parcel, readInt6);
                    } else if (c6 != 2) {
                        CloseableKt.skipUnknownField(parcel, readInt6);
                    } else {
                        arrayList = CloseableKt.createTypedList(parcel, readInt6, MethodInvocation.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader6);
                return new TelemetryData(i7, arrayList);
            case OffsetKt.End /* 6 */:
                int validateObjectHeader7 = CloseableKt.validateObjectHeader(parcel);
                int i8 = -1;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                String str5 = null;
                String str6 = null;
                long j = 0;
                long j2 = 0;
                while (parcel.dataPosition() < validateObjectHeader7) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = CloseableKt.readInt(parcel, readInt7);
                            break;
                        case 2:
                            i10 = CloseableKt.readInt(parcel, readInt7);
                            break;
                        case 3:
                            i11 = CloseableKt.readInt(parcel, readInt7);
                            break;
                        case 4:
                            CloseableKt.zzb(parcel, readInt7, 8);
                            j = parcel.readLong();
                            break;
                        case OffsetKt.Right /* 5 */:
                            CloseableKt.zzb(parcel, readInt7, 8);
                            j2 = parcel.readLong();
                            break;
                        case OffsetKt.End /* 6 */:
                            str5 = CloseableKt.createString(parcel, readInt7);
                            break;
                        case 7:
                            str6 = CloseableKt.createString(parcel, readInt7);
                            break;
                        case '\b':
                            i12 = CloseableKt.readInt(parcel, readInt7);
                            break;
                        case OffsetKt.Start /* 9 */:
                            i8 = CloseableKt.readInt(parcel, readInt7);
                            break;
                        default:
                            CloseableKt.skipUnknownField(parcel, readInt7);
                            break;
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader7);
                return new MethodInvocation(i9, i10, i11, j, j2, str5, str6, i12, i8);
            case 7:
                int validateObjectHeader8 = CloseableKt.validateObjectHeader(parcel);
                Account account = null;
                int i13 = 0;
                int i14 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < validateObjectHeader8) {
                    int readInt8 = parcel.readInt();
                    char c7 = (char) readInt8;
                    if (c7 == 1) {
                        i13 = CloseableKt.readInt(parcel, readInt8);
                    } else if (c7 == 2) {
                        account = (Account) CloseableKt.createParcelable(parcel, readInt8, Account.CREATOR);
                    } else if (c7 == 3) {
                        i14 = CloseableKt.readInt(parcel, readInt8);
                    } else if (c7 != 4) {
                        CloseableKt.skipUnknownField(parcel, readInt8);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) CloseableKt.createParcelable(parcel, readInt8, GoogleSignInAccount.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader8);
                return new zat(i13, account, i14, googleSignInAccount);
            case 8:
                int validateObjectHeader9 = CloseableKt.validateObjectHeader(parcel);
                int i15 = 0;
                boolean z = false;
                boolean z2 = false;
                IBinder iBinder = null;
                ConnectionResult connectionResult2 = null;
                while (parcel.dataPosition() < validateObjectHeader9) {
                    int readInt9 = parcel.readInt();
                    char c8 = (char) readInt9;
                    if (c8 == 1) {
                        i15 = CloseableKt.readInt(parcel, readInt9);
                    } else if (c8 == 2) {
                        int readSize = CloseableKt.readSize(parcel, readInt9);
                        int dataPosition = parcel.dataPosition();
                        if (readSize == 0) {
                            iBinder = null;
                        } else {
                            iBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(dataPosition + readSize);
                        }
                    } else if (c8 == 3) {
                        connectionResult2 = (ConnectionResult) CloseableKt.createParcelable(parcel, readInt9, ConnectionResult.CREATOR);
                    } else if (c8 == 4) {
                        z = CloseableKt.readBoolean(parcel, readInt9);
                    } else if (c8 != 5) {
                        CloseableKt.skipUnknownField(parcel, readInt9);
                    } else {
                        z2 = CloseableKt.readBoolean(parcel, readInt9);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader9);
                return new zav(i15, iBinder, connectionResult2, z, z2);
            case OffsetKt.Start /* 9 */:
                int validateObjectHeader10 = CloseableKt.validateObjectHeader(parcel);
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < validateObjectHeader10) {
                    int readInt10 = parcel.readInt();
                    char c9 = (char) readInt10;
                    if (c9 == 1) {
                        i16 = CloseableKt.readInt(parcel, readInt10);
                    } else if (c9 == 2) {
                        z3 = CloseableKt.readBoolean(parcel, readInt10);
                    } else if (c9 == 3) {
                        z4 = CloseableKt.readBoolean(parcel, readInt10);
                    } else if (c9 == 4) {
                        i17 = CloseableKt.readInt(parcel, readInt10);
                    } else if (c9 != 5) {
                        CloseableKt.skipUnknownField(parcel, readInt10);
                    } else {
                        i18 = CloseableKt.readInt(parcel, readInt10);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader10);
                return new RootTelemetryConfiguration(i16, i17, i18, z3, z4);
            case OffsetKt.Left /* 10 */:
                int validateObjectHeader11 = CloseableKt.validateObjectHeader(parcel);
                Bundle bundle2 = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                int i19 = 0;
                Feature[] featureArr = null;
                while (parcel.dataPosition() < validateObjectHeader11) {
                    int readInt11 = parcel.readInt();
                    char c10 = (char) readInt11;
                    if (c10 == 1) {
                        bundle2 = CloseableKt.createBundle(parcel, readInt11);
                    } else if (c10 == 2) {
                        featureArr = (Feature[]) CloseableKt.createTypedArray(parcel, readInt11, Feature.CREATOR);
                    } else if (c10 == 3) {
                        i19 = CloseableKt.readInt(parcel, readInt11);
                    } else if (c10 != 4) {
                        CloseableKt.skipUnknownField(parcel, readInt11);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) CloseableKt.createParcelable(parcel, readInt11, ConnectionTelemetryConfiguration.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader11);
                com.google.android.gms.common.internal.zzk zzkVar = new com.google.android.gms.common.internal.zzk();
                zzkVar.zza = bundle2;
                zzkVar.zzb = featureArr;
                zzkVar.zzc = i19;
                zzkVar.zzd = connectionTelemetryConfiguration;
                return zzkVar;
            case 11:
                int validateObjectHeader12 = CloseableKt.validateObjectHeader(parcel);
                RootTelemetryConfiguration rootTelemetryConfiguration = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean z5 = false;
                boolean z6 = false;
                int i20 = 0;
                while (parcel.dataPosition() < validateObjectHeader12) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 1:
                            rootTelemetryConfiguration = (RootTelemetryConfiguration) CloseableKt.createParcelable(parcel, readInt12, RootTelemetryConfiguration.CREATOR);
                            break;
                        case 2:
                            z5 = CloseableKt.readBoolean(parcel, readInt12);
                            break;
                        case 3:
                            z6 = CloseableKt.readBoolean(parcel, readInt12);
                            break;
                        case 4:
                            int readSize2 = CloseableKt.readSize(parcel, readInt12);
                            int dataPosition2 = parcel.dataPosition();
                            if (readSize2 != 0) {
                                iArr = parcel.createIntArray();
                                parcel.setDataPosition(dataPosition2 + readSize2);
                                break;
                            } else {
                                iArr = null;
                                break;
                            }
                        case OffsetKt.Right /* 5 */:
                            i20 = CloseableKt.readInt(parcel, readInt12);
                            break;
                        case OffsetKt.End /* 6 */:
                            int readSize3 = CloseableKt.readSize(parcel, readInt12);
                            int dataPosition3 = parcel.dataPosition();
                            if (readSize3 != 0) {
                                iArr2 = parcel.createIntArray();
                                parcel.setDataPosition(dataPosition3 + readSize3);
                                break;
                            } else {
                                iArr2 = null;
                                break;
                            }
                        default:
                            CloseableKt.skipUnknownField(parcel, readInt12);
                            break;
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader12);
                return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, z5, z6, iArr, i20, iArr2);
            case 12:
                int validateObjectHeader13 = CloseableKt.validateObjectHeader(parcel);
                Scope[] scopeArr = GetServiceRequest.zza;
                Bundle bundle3 = new Bundle();
                Feature[] featureArr2 = GetServiceRequest.zzb;
                Feature[] featureArr3 = featureArr2;
                String str7 = null;
                IBinder iBinder2 = null;
                Account account2 = null;
                String str8 = null;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                boolean z7 = false;
                int i24 = 0;
                boolean z8 = false;
                while (parcel.dataPosition() < validateObjectHeader13) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i21 = CloseableKt.readInt(parcel, readInt13);
                            break;
                        case 2:
                            i22 = CloseableKt.readInt(parcel, readInt13);
                            break;
                        case 3:
                            i23 = CloseableKt.readInt(parcel, readInt13);
                            break;
                        case 4:
                            str7 = CloseableKt.createString(parcel, readInt13);
                            break;
                        case OffsetKt.Right /* 5 */:
                            int readSize4 = CloseableKt.readSize(parcel, readInt13);
                            int dataPosition4 = parcel.dataPosition();
                            if (readSize4 != 0) {
                                IBinder readStrongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(dataPosition4 + readSize4);
                                iBinder2 = readStrongBinder;
                                break;
                            } else {
                                iBinder2 = null;
                                break;
                            }
                        case OffsetKt.End /* 6 */:
                            scopeArr = (Scope[]) CloseableKt.createTypedArray(parcel, readInt13, Scope.CREATOR);
                            break;
                        case 7:
                            bundle3 = CloseableKt.createBundle(parcel, readInt13);
                            break;
                        case '\b':
                            account2 = (Account) CloseableKt.createParcelable(parcel, readInt13, Account.CREATOR);
                            break;
                        case OffsetKt.Start /* 9 */:
                        default:
                            CloseableKt.skipUnknownField(parcel, readInt13);
                            break;
                        case OffsetKt.Left /* 10 */:
                            featureArr2 = (Feature[]) CloseableKt.createTypedArray(parcel, readInt13, Feature.CREATOR);
                            break;
                        case 11:
                            featureArr3 = (Feature[]) CloseableKt.createTypedArray(parcel, readInt13, Feature.CREATOR);
                            break;
                        case '\f':
                            z7 = CloseableKt.readBoolean(parcel, readInt13);
                            break;
                        case '\r':
                            i24 = CloseableKt.readInt(parcel, readInt13);
                            break;
                        case 14:
                            z8 = CloseableKt.readBoolean(parcel, readInt13);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            str8 = CloseableKt.createString(parcel, readInt13);
                            break;
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader13);
                return new GetServiceRequest(i21, i22, i23, str7, iBinder2, scopeArr, bundle3, account2, featureArr2, featureArr3, z7, i24, z8, str8);
            case 13:
                int validateObjectHeader14 = CloseableKt.validateObjectHeader(parcel);
                long j3 = -1;
                int i25 = 0;
                String str9 = null;
                while (parcel.dataPosition() < validateObjectHeader14) {
                    int readInt14 = parcel.readInt();
                    char c11 = (char) readInt14;
                    if (c11 == 1) {
                        str9 = CloseableKt.createString(parcel, readInt14);
                    } else if (c11 == 2) {
                        i25 = CloseableKt.readInt(parcel, readInt14);
                    } else if (c11 != 3) {
                        CloseableKt.skipUnknownField(parcel, readInt14);
                    } else {
                        CloseableKt.zzb(parcel, readInt14, 8);
                        j3 = parcel.readLong();
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader14);
                return new Feature(i25, j3, str9);
            case 14:
                int validateObjectHeader15 = CloseableKt.validateObjectHeader(parcel);
                Intent intent = null;
                int i26 = 0;
                int i27 = 0;
                while (parcel.dataPosition() < validateObjectHeader15) {
                    int readInt15 = parcel.readInt();
                    char c12 = (char) readInt15;
                    if (c12 == 1) {
                        i26 = CloseableKt.readInt(parcel, readInt15);
                    } else if (c12 == 2) {
                        i27 = CloseableKt.readInt(parcel, readInt15);
                    } else if (c12 != 3) {
                        CloseableKt.skipUnknownField(parcel, readInt15);
                    } else {
                        intent = (Intent) CloseableKt.createParcelable(parcel, readInt15, Intent.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader15);
                return new zaa(i26, i27, intent);
            case OffsetKt.Horizontal /* 15 */:
                int validateObjectHeader16 = CloseableKt.validateObjectHeader(parcel);
                ArrayList<String> arrayList2 = null;
                String str10 = null;
                while (parcel.dataPosition() < validateObjectHeader16) {
                    int readInt16 = parcel.readInt();
                    char c13 = (char) readInt16;
                    if (c13 == 1) {
                        int readSize5 = CloseableKt.readSize(parcel, readInt16);
                        int dataPosition5 = parcel.dataPosition();
                        if (readSize5 == 0) {
                            arrayList2 = null;
                        } else {
                            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(dataPosition5 + readSize5);
                            arrayList2 = createStringArrayList;
                        }
                    } else if (c13 != 2) {
                        CloseableKt.skipUnknownField(parcel, readInt16);
                    } else {
                        str10 = CloseableKt.createString(parcel, readInt16);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader16);
                return new zag(str10, arrayList2);
            default:
                int validateObjectHeader17 = CloseableKt.validateObjectHeader(parcel);
                ConnectionResult connectionResult3 = null;
                int i28 = 0;
                zav zavVar = null;
                while (parcel.dataPosition() < validateObjectHeader17) {
                    int readInt17 = parcel.readInt();
                    char c14 = (char) readInt17;
                    if (c14 == 1) {
                        i28 = CloseableKt.readInt(parcel, readInt17);
                    } else if (c14 == 2) {
                        connectionResult3 = (ConnectionResult) CloseableKt.createParcelable(parcel, readInt17, ConnectionResult.CREATOR);
                    } else if (c14 != 3) {
                        CloseableKt.skipUnknownField(parcel, readInt17);
                    } else {
                        zavVar = (zav) CloseableKt.createParcelable(parcel, readInt17, zav.CREATOR);
                    }
                }
                CloseableKt.ensureAtEnd(parcel, validateObjectHeader17);
                return new zak(i28, connectionResult3, zavVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new ConnectionResult[i];
            case 1:
                return new GoogleSignInOptionsExtensionParcelable[i];
            case 2:
                return new SignInConfiguration[i];
            case 3:
                return new Scope[i];
            case 4:
                return new Status[i];
            case OffsetKt.Right /* 5 */:
                return new TelemetryData[i];
            case OffsetKt.End /* 6 */:
                return new MethodInvocation[i];
            case 7:
                return new zat[i];
            case 8:
                return new zav[i];
            case OffsetKt.Start /* 9 */:
                return new RootTelemetryConfiguration[i];
            case OffsetKt.Left /* 10 */:
                return new com.google.android.gms.common.internal.zzk[i];
            case 11:
                return new ConnectionTelemetryConfiguration[i];
            case 12:
                return new GetServiceRequest[i];
            case 13:
                return new Feature[i];
            case 14:
                return new zaa[i];
            case OffsetKt.Horizontal /* 15 */:
                return new zag[i];
            default:
                return new zak[i];
        }
    }
}
