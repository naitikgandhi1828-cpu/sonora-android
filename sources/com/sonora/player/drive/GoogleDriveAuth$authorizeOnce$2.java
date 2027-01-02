package com.sonora.player.drive;

import android.accounts.Account;
import android.os.Bundle;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import coil.ImageLoaders;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.zacv;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.internal.p000authapi.zbar;
import com.google.android.gms.internal.p000authapi.zbz;
import com.google.android.gms.tasks.zzl;
import com.google.android.gms.tasks.zzr;
import com.google.android.gms.tasks.zzw;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.tasks.DirectExecutor;
import okhttp3.ConnectionPool;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$authorizeOnce$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AuthorizationRequest $request;
    public int label;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$authorizeOnce$2(GoogleDriveAuth googleDriveAuth, AuthorizationRequest authorizationRequest, Continuation continuation) {
        super(2, continuation);
        this.this$0 = googleDriveAuth;
        this.$request = authorizationRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveAuth$authorizeOnce$2(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveAuth$authorizeOnce$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.gms.common.Feature[], java.io.Serializable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        String str;
        boolean z;
        String str2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object result;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        zbz zbzVar = (zbz) this.this$0.client$delegate.getValue();
        zbzVar.getClass();
        AuthorizationRequest authorizationRequest = this.$request;
        List list = authorizationRequest.zba;
        zzah.checkArgument("requestedScopes cannot be null or empty", (list == null || list.isEmpty()) ? false : true);
        Bundle bundle2 = authorizationRequest.zbi;
        if (bundle2 != null) {
            Bundle bundle3 = null;
            for (String str3 : bundle2.keySet()) {
                String string = bundle2.getString(str3);
                int[] values = Transition$$ExternalSyntheticOutline0.values(2);
                int length = values.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i = 0;
                        break;
                    }
                    i = values[i3];
                    if (ErrorCode$EnumUnboxingLocalUtility.getZba(i).equals(str3)) {
                        break;
                    }
                    i3++;
                }
                if (string != null && i != 0) {
                    if (bundle3 == null) {
                        bundle3 = new Bundle();
                    }
                    bundle3.putString(ErrorCode$EnumUnboxingLocalUtility.getZba(i), string);
                }
            }
            bundle = bundle3;
        } else {
            bundle = null;
        }
        String str4 = authorizationRequest.zbf;
        if (str4 != null) {
            zzah.checkNotEmpty(str4);
            str = str4;
        } else {
            str = null;
        }
        Account account = authorizationRequest.zbe;
        Account account2 = account != null ? account : null;
        boolean z5 = authorizationRequest.zbd;
        String str5 = authorizationRequest.zbb;
        if (!z5 || str5 == null) {
            z = false;
            str2 = null;
        } else {
            z = true;
            str2 = str5;
        }
        if (!authorizationRequest.zbc || str5 == null) {
            str5 = str2;
            z2 = false;
            z3 = false;
        } else {
            zzah.checkArgument("two different server client ids provided", str2 == null || str2.equals(str5));
            z2 = true;
            z3 = authorizationRequest.zbh;
        }
        AuthorizationRequest authorizationRequest2 = new AuthorizationRequest(list, str5, z2, z, account2, str, zbzVar.zbd, z3, bundle, authorizationRequest.zbj);
        zacv zacvVar = new zacv();
        zacvVar.zaa$1 = new Feature[]{zbar.zbc};
        zacvVar.zaa = new ConnectionPool(zbzVar, authorizationRequest2);
        zacvVar.zab = false;
        zacvVar.zac = 1534;
        zzw zae = zbzVar.zae(0, zacvVar.build());
        Intrinsics.checkNotNullExpressionValue(zae, "authorize(...)");
        this.label = 1;
        synchronized (zae.zza) {
            z4 = zae.zzc;
        }
        if (z4) {
            Exception exception = zae.getException();
            if (exception != null) {
                throw exception;
            }
            result = zae.getResult();
        } else {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(this));
            cancellableContinuationImpl.initCancellability();
            ((zzr) zae.zzb).zza(new zzl(DirectExecutor.INSTANCE, new DriveAPI$fetch$2$2(cancellableContinuationImpl, 2)));
            zae.zzi();
            result = cancellableContinuationImpl.getResult();
        }
        return result == coroutineSingletons ? coroutineSingletons : result;
    }
}
