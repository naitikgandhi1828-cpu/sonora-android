package com.google.android.gms.common.api.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import coil.size.Dimension;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.signin.internal.SignInClientImpl;
import com.google.android.gms.signin.internal.zaf;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.signin.zaa;
import com.google.android.gms.signin.zad;
import com.google.android.gms.tasks.zzi;
import java.util.Set;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class zact extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public static final zaa zaa = zad.zac;
    public final Context zab;
    public final zau zac;
    public final zaa zad;
    public final Set zae;
    public final Request zaf;
    public SignInClientImpl zag;
    public zabu zah;

    public zact(Context context, zau zauVar, Request request) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.zab = context;
        this.zac = zauVar;
        this.zaf = request;
        this.zae = (Set) request.url;
        this.zad = zaa;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnected() {
        boolean z = false;
        SignInClientImpl signInClientImpl = this.zag;
        signInClientImpl.getClass();
        try {
            signInClientImpl.zac.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount savedDefaultGoogleSignInAccount = "<<default account>>".equals(account.name) ? Storage.getInstance(signInClientImpl.zzl).getSavedDefaultGoogleSignInAccount() : null;
            Integer num = signInClientImpl.zae;
            zzah.checkNotNull(num);
            zat zatVar = new zat(2, account, num.intValue(), savedDefaultGoogleSignInAccount);
            zaf zafVar = (zaf) signInClientImpl.getService();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(zafVar.zzb);
            int i = com.google.android.gms.internal.base.zac.$r8$clinit;
            obtain.writeInt(1);
            int zza = Dimension.zza(obtain, 20293);
            Dimension.zzc(obtain, 1, 4);
            obtain.writeInt(1);
            Dimension.writeParcelable(obtain, 2, zatVar, 0);
            Dimension.zzb(obtain, zza);
            obtain.writeStrongBinder(this);
            Parcel obtain2 = Parcel.obtain();
            try {
                zafVar.zza.transact(12, obtain, obtain2, 0);
                obtain2.readException();
                obtain.recycle();
                obtain2.recycle();
            } catch (Throwable th) {
                obtain.recycle();
                obtain2.recycle();
                throw th;
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.zac.post(new zzi(6, this, new zak(1, new ConnectionResult(8, null), null), z));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.zah.zae(connectionResult);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        zabu zabuVar = this.zah;
        zabq zabqVar = (zabq) ((GoogleApiManager) zabuVar.zaa).zan.get((ApiKey) zabuVar.zac);
        if (zabqVar != null) {
            if (zabqVar.zaj) {
                zabqVar.zas(new ConnectionResult(17));
            } else {
                zabqVar.onConnectionSuspended(i);
            }
        }
    }
}
