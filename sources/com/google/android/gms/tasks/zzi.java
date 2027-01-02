package com.google.android.gms.tasks;

import android.animation.ValueAnimator;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.executor.DefaultTaskExecutor;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.MutableLiveData;
import androidx.loader.app.LoaderManagerImpl;
import androidx.loader.content.AsyncTaskLoader$LoadTask;
import androidx.media3.session.legacy.IMediaSession;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import coil.memory.RealStrongMemoryCache;
import coil.request.RequestService;
import coil.util.Bitmaps;
import com.google.android.gms.auth.api.signin.internal.zbc;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabu;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.AccountAccessor;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.signin.internal.zak;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.sonora.player.audio.EQRouteBook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.LimitedDispatcher;

/* loaded from: classes.dex */
public final class zzi implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public Object zza;
    public final Object zzb;

    public /* synthetic */ zzi(int i, Object obj, Object obj2, boolean z) {
        this.$r8$classId = i;
        this.zzb = obj;
        this.zza = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        IAccountAccessor iAccountAccessor;
        Set set;
        Throwable th = null;
        IAccountAccessor iAccountAccessor2 = null;
        th = null;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                synchronized (((zzl) this.zzb).zzb) {
                    ((OnCompleteListener) ((zzl) this.zzb).zzc).onComplete((zzw) this.zza);
                }
                return;
            case 1:
                ListenableFuture listenableFuture = (ListenableFuture) this.zza;
                boolean z = listenableFuture instanceof InternalFutureFailureAccess;
                FutureCallback futureCallback = (FutureCallback) this.zzb;
                if (z) {
                    AbstractFuture abstractFuture = (AbstractFuture) ((InternalFutureFailureAccess) listenableFuture);
                    if (abstractFuture instanceof AbstractFuture.Trusted) {
                        Object obj = abstractFuture.value;
                        if (obj instanceof AbstractFuture.Failure) {
                            th = ((AbstractFuture.Failure) obj).exception;
                        }
                    }
                    if (th != null) {
                        futureCallback.onFailure(th);
                        return;
                    }
                }
                try {
                    futureCallback.onSuccess(Bitmaps.getDone(listenableFuture));
                    return;
                } catch (ExecutionException e) {
                    futureCallback.onFailure(e.getCause());
                    return;
                } catch (Throwable th2) {
                    futureCallback.onFailure(th2);
                    return;
                }
            case 2:
                WindowInsetsAnimationCompat.Impl21.dispatchOnStart((View) this.zza);
                ((ValueAnimator) this.zzb).start();
                return;
            case 3:
                AsyncTaskLoader$LoadTask asyncTaskLoader$LoadTask = (AsyncTaskLoader$LoadTask) this.zzb;
                Object obj2 = this.zza;
                if (asyncTaskLoader$LoadTask.mCancelled.get()) {
                    zbc zbcVar = asyncTaskLoader$LoadTask.this$0;
                    if (zbcVar.mCancellingTask == asyncTaskLoader$LoadTask) {
                        SystemClock.uptimeMillis();
                        zbcVar.mCancellingTask = null;
                        zbcVar.executePendingTask();
                    }
                } else {
                    zbc zbcVar2 = asyncTaskLoader$LoadTask.this$0;
                    if (zbcVar2.mTask != asyncTaskLoader$LoadTask) {
                        if (zbcVar2.mCancellingTask == asyncTaskLoader$LoadTask) {
                            SystemClock.uptimeMillis();
                            zbcVar2.mCancellingTask = null;
                            zbcVar2.executePendingTask();
                        }
                    } else if (!zbcVar2.mAbandoned) {
                        SystemClock.uptimeMillis();
                        zbcVar2.mTask = null;
                        LoaderManagerImpl.LoaderInfo loaderInfo = zbcVar2.mListener;
                        if (loaderInfo != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                loaderInfo.setValue(obj2);
                            } else {
                                synchronized (loaderInfo.mDataLock) {
                                    if (loaderInfo.mPendingData != MutableLiveData.NOT_SET) {
                                        r1 = false;
                                    }
                                    loaderInfo.mPendingData = obj2;
                                }
                                if (r1) {
                                    ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
                                    LiveData$1 liveData$1 = loaderInfo.mPostValueRunnable;
                                    DefaultTaskExecutor defaultTaskExecutor = archTaskExecutor.mDelegate;
                                    if (defaultTaskExecutor.mMainHandler == null) {
                                        synchronized (defaultTaskExecutor.mLock) {
                                            try {
                                                if (defaultTaskExecutor.mMainHandler == null) {
                                                    defaultTaskExecutor.mMainHandler = Handler.createAsync(Looper.getMainLooper());
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                    defaultTaskExecutor.mMainHandler.post(liveData$1);
                                }
                            }
                        }
                    }
                }
                asyncTaskLoader$LoadTask.mStatus = 3;
                return;
            case 4:
                MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = (MediaBrowserServiceCompat.MediaBrowserServiceImplApi28) this.zzb;
                ArrayList arrayList = (ArrayList) mediaBrowserServiceImplApi28.mLock;
                boolean isEmpty = arrayList.isEmpty();
                MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.zza;
                if (!isEmpty) {
                    IMediaSession extraBinder = mediaSessionCompat$Token.getExtraBinder();
                    if (extraBinder != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((Bundle) it.next()).putBinder("extra_session_binder", extraBinder.asBinder());
                        }
                    }
                    arrayList.clear();
                }
                MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 = (MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) mediaBrowserServiceImplApi28.mCallbackFwk;
                mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getClass();
                MediaSession.Token token = (MediaSession.Token) mediaSessionCompat$Token.mInner;
                token.getClass();
                mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.setSessionToken(token);
                return;
            case OffsetKt.Right /* 5 */:
                zabu zabuVar = (zabu) this.zzb;
                zabq zabqVar = (zabq) ((GoogleApiManager) zabuVar.zaa).zan.get((ApiKey) zabuVar.zac);
                if (zabqVar == null) {
                    return;
                }
                ConnectionResult connectionResult = (ConnectionResult) this.zza;
                if ((connectionResult.zzb == 0 ? 1 : 0) == 0) {
                    zabqVar.zar(connectionResult, null);
                    return;
                }
                zabuVar.zaf = true;
                Api$Client api$Client = (Api$Client) zabuVar.zab;
                if (api$Client.requiresSignIn()) {
                    if (!zabuVar.zaf || (iAccountAccessor = (IAccountAccessor) zabuVar.zad) == null) {
                        return;
                    }
                    api$Client.getRemoteService(iAccountAccessor, (Set) zabuVar.zae);
                    return;
                }
                try {
                    api$Client.getRemoteService(null, api$Client.getScopesForConnectionlessNonSignIn());
                    return;
                } catch (SecurityException e2) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
                    api$Client.disconnect("Failed to get service from broker.");
                    zabqVar.zar(new ConnectionResult(10), null);
                    return;
                }
            case OffsetKt.End /* 6 */:
                zak zakVar = (zak) this.zza;
                ConnectionResult connectionResult2 = zakVar.zab;
                r1 = connectionResult2.zzb == 0;
                zact zactVar = (zact) this.zzb;
                if (r1) {
                    zav zavVar = zakVar.zac;
                    zzah.checkNotNull(zavVar);
                    ConnectionResult connectionResult3 = zavVar.zac;
                    if (connectionResult3.zzb != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult3)), new Exception());
                        zactVar.zah.zae(connectionResult3);
                        zactVar.zag.disconnect();
                        return;
                    }
                    zabu zabuVar2 = zactVar.zah;
                    IBinder iBinder = zavVar.zab;
                    if (iBinder != null) {
                        int i = AccountAccessor.$r8$clinit;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        iAccountAccessor2 = queryLocalInterface instanceof IAccountAccessor ? (IAccountAccessor) queryLocalInterface : new com.google.android.gms.common.internal.zzw(iBinder);
                    }
                    zabuVar2.getClass();
                    if (iAccountAccessor2 == null || (set = zactVar.zae) == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        zabuVar2.zae(new ConnectionResult(4));
                    } else {
                        zabuVar2.zad = iAccountAccessor2;
                        zabuVar2.zae = set;
                        if (zabuVar2.zaf) {
                            ((Api$Client) zabuVar2.zab).getRemoteService(iAccountAccessor2, set);
                        }
                    }
                } else {
                    zactVar.zah.zae(connectionResult2);
                }
                zactVar.zag.disconnect();
                return;
            case 7:
                synchronized (((zzl) this.zzb).zzb) {
                    RequestService requestService = (RequestService) ((zzl) this.zzb).zzc;
                    zzah.checkNotNull(((zzw) this.zza).getException());
                    ((CountDownLatch) requestService.systemCallbacks).countDown();
                }
                return;
            case 8:
                ((CancellableContinuationImpl) this.zzb).resumeUndispatched((ExecutorCoroutineDispatcherImpl) this.zza);
                return;
            case OffsetKt.Start /* 9 */:
                ((CancellableContinuationImpl) this.zza).resumeUndispatched((HandlerContext) this.zzb);
                return;
        }
        while (true) {
            try {
                ((Runnable) this.zza).run();
            } catch (Throwable th3) {
                JobKt.handleCoroutineException(th3, EmptyCoroutineContext.INSTANCE);
            }
            LimitedDispatcher limitedDispatcher = (LimitedDispatcher) this.zzb;
            Runnable obtainTaskOrDeallocateWorker = limitedDispatcher.obtainTaskOrDeallocateWorker();
            if (obtainTaskOrDeallocateWorker == null) {
                return;
            }
            this.zza = obtainTaskOrDeallocateWorker;
            r2++;
            if (r2 >= 16) {
                CoroutineDispatcher coroutineDispatcher = limitedDispatcher.dispatcher;
                if (coroutineDispatcher.isDispatchNeeded(limitedDispatcher)) {
                    coroutineDispatcher.dispatch(limitedDispatcher, this);
                    return;
                }
            }
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 1:
                EQRouteBook eQRouteBook = new EQRouteBook(zzi.class.getSimpleName());
                RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(23, (char) 0);
                ((RealStrongMemoryCache) eQRouteBook.snapshots).cache = realStrongMemoryCache;
                eQRouteBook.snapshots = realStrongMemoryCache;
                realStrongMemoryCache.weakMemoryCache = (FutureCallback) this.zzb;
                return eQRouteBook.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ zzi(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.zza = obj;
        this.zzb = obj2;
    }

    public zzi(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, LoaderManagerImpl loaderManagerImpl, ValueAnimator valueAnimator) {
        this.$r8$classId = 2;
        this.zza = view;
        this.zzb = valueAnimator;
    }
}
