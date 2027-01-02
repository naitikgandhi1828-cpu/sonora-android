package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zap;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.dynamite.zzd;
import com.google.android.gms.internal.base.zau;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.time.DurationKt;

@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends Result> extends DurationKt {
    public static final zzd zaa = new zzd(2);
    public Result zaj;
    public Status zak;
    public volatile boolean zal;
    public boolean zan;
    public final Object zae = new Object();
    public final CountDownLatch zaf = new CountDownLatch(1);
    public final ArrayList zag = new ArrayList();
    public final AtomicReference zai = new AtomicReference();
    public boolean zaq = false;

    public final class CallbackHandler extends zau {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    Log.wtf("BasePendingResult", Scale$$ExternalSyntheticOutline0.m("Don't know how to handle message: ", i), new Exception());
                    return;
                } else {
                    ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            if (pair.first != null) {
                throw new ClassCastException();
            }
            try {
                throw null;
            } catch (RuntimeException e) {
                zzd zzdVar = BasePendingResult.zaa;
                throw e;
            }
        }
    }

    public BasePendingResult(zabv zabvVar) {
        new CallbackHandler(zabvVar != null ? zabvVar.zaa.zag : Looper.getMainLooper(), 0);
        new WeakReference(zabvVar);
    }

    public final void addStatusListener(zap zapVar) {
        synchronized (this.zae) {
            try {
                if (isReady()) {
                    zapVar.onComplete(this.zak);
                } else {
                    this.zag.add(zapVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Result createFailedResult(Status status);

    public final void forceFailureUnlessReady(Status status) {
        synchronized (this.zae) {
            try {
                if (!isReady()) {
                    setResult(createFailedResult(status));
                    this.zan = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isReady() {
        return this.zaf.getCount() == 0;
    }

    public final void setResult(Result result) {
        synchronized (this.zae) {
            try {
                if (this.zan) {
                    return;
                }
                isReady();
                zzah.checkState("Results have already been set", !isReady());
                zzah.checkState("Result has already been consumed", !this.zal);
                this.zaj = result;
                this.zak = result.getStatus();
                this.zaf.countDown();
                ArrayList arrayList = this.zag;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((zap) arrayList.get(i)).onComplete(this.zak);
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
