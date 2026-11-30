package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Pair;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.emoji2.text.MetadataRepo;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.CopyOnWriteMultiset;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.MediaSession$ControllerCb;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$4;
import androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$8;
import androidx.media3.session.legacy.MediaBrowserServiceCompat.ConnectionRecord;
import androidx.media3.session.legacy.MediaSessionCompat$Callback;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImpl;
import androidx.media3.session.legacy.MediaSessionManager;
import coil.ImageLoader$Builder;
import coil.disk.DiskLruCache;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.auth.zzh;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.io.FileSystemException;
import okio.Path;

/* loaded from: classes.dex */
public final class DefaultDrmSession implements DrmSession {
    public final DiskLruCache.Editor callback;
    public CryptoConfig cryptoConfig;
    public ExoMediaDrm.KeyRequest currentKeyRequest;
    public ExoMediaDrm.ProvisionRequest currentProvisionRequest;
    public final CopyOnWriteMultiset eventDispatchers;
    public final boolean isPlaceholderSession;
    public final HashMap keyRequestParameters;
    public DrmSession.DrmSessionException lastException;
    public final Path.Companion loadErrorHandlingPolicy;
    public final ExoMediaDrm mediaDrm;
    public byte[] offlineLicenseKeySetId;
    public final boolean playClearSamplesWithoutKeys;
    public final Looper playbackLooper;
    public final PlayerId playerId;
    public final RealStrongMemoryCache provisioningManager;
    public int referenceCount;
    public final DrawResult referenceCountListener;
    public RequestHandler requestHandler;
    public HandlerThread requestHandlerThread;
    public final ResponseHandler responseHandler;
    public final List schemeDatas;
    public byte[] sessionId;
    public int state;
    public final UUID uuid;

    public final class RequestHandler extends Handler {
        public boolean isReleased;

        public RequestHandler(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00be  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(Message message) {
            Exception exc;
            long j;
            RequestTask requestTask = (RequestTask) message.obj;
            try {
                int i = message.what;
                if (i == 1) {
                    exc = DefaultDrmSession.this.callback.executeProvisionRequest((ExoMediaDrm.ProvisionRequest) requestTask.request);
                } else {
                    if (i != 2) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    exc = defaultDrmSession.callback.executeKeyRequest(defaultDrmSession.uuid, (ExoMediaDrm.KeyRequest) requestTask.request);
                }
            } catch (MediaDrmCallbackException e) {
                RequestTask requestTask2 = (RequestTask) message.obj;
                if (requestTask2.allowRetry) {
                    int i2 = requestTask2.errorCount + 1;
                    requestTask2.errorCount = i2;
                    DefaultDrmSession.this.loadErrorHandlingPolicy.getClass();
                    if (i2 <= 3) {
                        SystemClock.elapsedRealtime();
                        SystemClock.elapsedRealtime();
                        Throwable fileSystemException = e.getCause() instanceof IOException ? (IOException) e.getCause() : new FileSystemException(e.getCause());
                        Path.Companion companion = DefaultDrmSession.this.loadErrorHandlingPolicy;
                        int i3 = requestTask2.errorCount;
                        companion.getClass();
                        if (!(fileSystemException instanceof ParserException) && !(fileSystemException instanceof FileNotFoundException) && !(fileSystemException instanceof HttpDataSource$CleartextNotPermittedException) && !(fileSystemException instanceof Loader.UnexpectedLoaderException)) {
                            int i4 = DataSourceException.$r8$clinit;
                            while (fileSystemException != null) {
                                if (!(fileSystemException instanceof DataSourceException) || ((DataSourceException) fileSystemException).reason != 2008) {
                                    fileSystemException = fileSystemException.getCause();
                                }
                            }
                            j = Math.min((i3 - 1) * 1000, 5000);
                            if (j != -9223372036854775807L) {
                                synchronized (this) {
                                    try {
                                        if (!this.isReleased) {
                                            sendMessageDelayed(Message.obtain(message), j);
                                            return;
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                        j = -9223372036854775807L;
                        if (j != -9223372036854775807L) {
                        }
                    }
                }
                exc = e;
            } catch (Exception e2) {
                Log.w("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                exc = e2;
            }
            Path.Companion companion2 = DefaultDrmSession.this.loadErrorHandlingPolicy;
            long j2 = requestTask.taskId;
            companion2.getClass();
            synchronized (this) {
                try {
                    if (!this.isReleased) {
                        DefaultDrmSession.this.responseHandler.obtainMessage(message.what, Pair.create(requestTask.request, exc)).sendToTarget();
                    }
                } finally {
                }
            }
        }
    }

    public final class RequestTask {
        public final boolean allowRetry;
        public int errorCount;
        public final Object request;
        public final long taskId;

        public RequestTask(long j, boolean z, long j2, Object obj) {
            this.taskId = j;
            this.allowRetry = z;
            this.request = obj;
        }
    }

    public final class ResponseHandler extends Handler {
        public final /* synthetic */ int $r8$classId;
        public Object this$0;

        public /* synthetic */ ResponseHandler() {
            this.$r8$classId = 4;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Set set;
            MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl;
            MediaSessionCompat$Callback mediaSessionCompat$Callback;
            ResponseHandler responseHandler;
            final int i = 0;
            AsynchronousMediaCodecBufferEnqueuer.MessageParams messageParams = null;
            final int i2 = 1;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Pair pair = (Pair) message.obj;
                    Object obj = pair.first;
                    Object obj2 = pair.second;
                    int i3 = message.what;
                    if (i3 == 1) {
                        DefaultDrmSession defaultDrmSession = (DefaultDrmSession) this.this$0;
                        if (obj == defaultDrmSession.currentProvisionRequest) {
                            if (defaultDrmSession.state == 2 || defaultDrmSession.isOpen()) {
                                defaultDrmSession.currentProvisionRequest = null;
                                boolean z = obj2 instanceof Exception;
                                RealStrongMemoryCache realStrongMemoryCache = defaultDrmSession.provisioningManager;
                                if (z) {
                                    realStrongMemoryCache.onProvisionError((Exception) obj2, false);
                                    return;
                                }
                                try {
                                    defaultDrmSession.mediaDrm.provideProvisionResponse((byte[]) obj2);
                                    realStrongMemoryCache.cache = null;
                                    HashSet hashSet = (HashSet) realStrongMemoryCache.weakMemoryCache;
                                    ImmutableList copyOf = ImmutableList.copyOf((Collection) hashSet);
                                    hashSet.clear();
                                    ImmutableList.Itr listIterator = copyOf.listIterator(0);
                                    while (listIterator.hasNext()) {
                                        DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) listIterator.next();
                                        if (defaultDrmSession2.openInternal()) {
                                            defaultDrmSession2.doLicense(true);
                                        }
                                    }
                                    return;
                                } catch (Exception e) {
                                    realStrongMemoryCache.onProvisionError(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (i3 != 2) {
                        return;
                    }
                    DefaultDrmSession defaultDrmSession3 = (DefaultDrmSession) this.this$0;
                    if (obj == defaultDrmSession3.currentKeyRequest && defaultDrmSession3.isOpen()) {
                        defaultDrmSession3.currentKeyRequest = null;
                        if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                            defaultDrmSession3.onKeysError((Throwable) obj2, false);
                            return;
                        }
                        try {
                            byte[] provideKeyResponse = defaultDrmSession3.mediaDrm.provideKeyResponse(defaultDrmSession3.sessionId, (byte[]) obj2);
                            if (defaultDrmSession3.offlineLicenseKeySetId != null && provideKeyResponse != null && provideKeyResponse.length != 0) {
                                defaultDrmSession3.offlineLicenseKeySetId = provideKeyResponse;
                            }
                            defaultDrmSession3.state = 4;
                            CopyOnWriteMultiset copyOnWriteMultiset = defaultDrmSession3.eventDispatchers;
                            synchronized (copyOnWriteMultiset.lock) {
                                set = copyOnWriteMultiset.elementSet;
                            }
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                ((DrmSessionEventListener.EventDispatcher) it.next()).drmKeysLoaded();
                            }
                            return;
                        } catch (Exception | NoSuchMethodError e2) {
                            defaultDrmSession3.onKeysError(e2, true);
                            return;
                        }
                    }
                    return;
                case 1:
                    byte[] bArr = (byte[]) message.obj;
                    if (bArr == null) {
                        return;
                    }
                    Iterator it2 = ((DefaultDrmSessionManager) this.this$0).sessions.iterator();
                    while (it2.hasNext()) {
                        DefaultDrmSession defaultDrmSession4 = (DefaultDrmSession) it2.next();
                        defaultDrmSession4.verifyPlaybackThread();
                        if (Arrays.equals(defaultDrmSession4.sessionId, bArr)) {
                            if (message.what == 2 && defaultDrmSession4.state == 4) {
                                int i4 = Util.SDK_INT;
                                defaultDrmSession4.doLicense(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                case 2:
                    AsynchronousMediaCodecBufferEnqueuer asynchronousMediaCodecBufferEnqueuer = (AsynchronousMediaCodecBufferEnqueuer) this.this$0;
                    asynchronousMediaCodecBufferEnqueuer.getClass();
                    int i5 = message.what;
                    if (i5 == 1) {
                        AsynchronousMediaCodecBufferEnqueuer.MessageParams messageParams2 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams) message.obj;
                        try {
                            asynchronousMediaCodecBufferEnqueuer.codec.queueInputBuffer(messageParams2.index, 0, messageParams2.size, messageParams2.presentationTimeUs, messageParams2.flags);
                        } catch (RuntimeException e3) {
                            AtomicReference atomicReference = asynchronousMediaCodecBufferEnqueuer.pendingRuntimeException;
                            while (!atomicReference.compareAndSet(null, e3) && atomicReference.get() == null) {
                            }
                        }
                        messageParams = messageParams2;
                    } else if (i5 == 2) {
                        AsynchronousMediaCodecBufferEnqueuer.MessageParams messageParams3 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams) message.obj;
                        int i6 = messageParams3.index;
                        MediaCodec.CryptoInfo cryptoInfo = messageParams3.cryptoInfo;
                        long j = messageParams3.presentationTimeUs;
                        int i7 = messageParams3.flags;
                        try {
                            synchronized (AsynchronousMediaCodecBufferEnqueuer.QUEUE_SECURE_LOCK) {
                                asynchronousMediaCodecBufferEnqueuer.codec.queueSecureInputBuffer(i6, 0, cryptoInfo, j, i7);
                            }
                        } catch (RuntimeException e4) {
                            AtomicReference atomicReference2 = asynchronousMediaCodecBufferEnqueuer.pendingRuntimeException;
                            while (!atomicReference2.compareAndSet(null, e4) && atomicReference2.get() == null) {
                            }
                        }
                        messageParams = messageParams3;
                    } else if (i5 == 3) {
                        asynchronousMediaCodecBufferEnqueuer.conditionVariable.open();
                    } else if (i5 != 4) {
                        AtomicReference atomicReference3 = asynchronousMediaCodecBufferEnqueuer.pendingRuntimeException;
                        IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                        while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                        }
                    } else {
                        try {
                            asynchronousMediaCodecBufferEnqueuer.codec.setParameters((Bundle) message.obj);
                        } catch (RuntimeException e5) {
                            AtomicReference atomicReference4 = asynchronousMediaCodecBufferEnqueuer.pendingRuntimeException;
                            while (!atomicReference4.compareAndSet(null, e5) && atomicReference4.get() == null) {
                            }
                        }
                    }
                    if (messageParams != null) {
                        ArrayDeque arrayDeque = AsynchronousMediaCodecBufferEnqueuer.MESSAGE_PARAMS_INSTANCE_POOL;
                        synchronized (arrayDeque) {
                            arrayDeque.add(messageParams);
                        }
                        return;
                    }
                    return;
                case 3:
                    MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) message.obj;
                    MetadataRepo metadataRepo = (MetadataRepo) this.this$0;
                    if (metadataRepo.isConnected(mediaSession$ControllerInfo)) {
                        try {
                            MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo.controllerCb;
                            Log.checkStateNotNull(mediaSession$ControllerCb);
                            mediaSession$ControllerCb.onDisconnected();
                        } catch (RemoteException unused) {
                        }
                        metadataRepo.removeController(mediaSession$ControllerInfo);
                        return;
                    }
                    return;
                case 4:
                    MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) this.this$0;
                    if (mediaBrowserServiceCompat == null) {
                        removeCallbacksAndMessages(null);
                        return;
                    }
                    Bundle data = message.getData();
                    int i8 = message.what;
                    final ViewModelProvider viewModelProvider = mediaBrowserServiceCompat.mServiceBinderImpl;
                    switch (i8) {
                        case 1:
                            final Bundle bundle = data.getBundle("data_root_hints");
                            ImageLoader$Builder.ensureClassLoader(bundle);
                            final String string = data.getString("data_package_name");
                            final int i9 = data.getInt("data_calling_pid");
                            final int i10 = data.getInt("data_calling_uid");
                            final DrawResult drawResult = new DrawResult(message.replyTo);
                            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = (MediaBrowserServiceCompat) viewModelProvider.impl;
                            if (string != null) {
                                String[] packagesForUid = mediaBrowserServiceCompat2.getPackageManager().getPackagesForUid(i10);
                                if (packagesForUid != null) {
                                    int length = packagesForUid.length;
                                    while (i < length) {
                                        if (packagesForUid[i].equals(string)) {
                                            mediaBrowserServiceCompat2.mHandler.postOrRun(new Runnable() { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$1
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    DrawResult drawResult2 = drawResult;
                                                    IBinder binder = ((Messenger) drawResult2.block).getBinder();
                                                    ViewModelProvider viewModelProvider2 = viewModelProvider;
                                                    ((MediaBrowserServiceCompat) viewModelProvider2.impl).mConnections.remove(binder);
                                                    String str = string;
                                                    MediaBrowserServiceCompat.ConnectionRecord connectionRecord = ((MediaBrowserServiceCompat) viewModelProvider2.impl).new ConnectionRecord(str, i9, i10, drawResult2);
                                                    MediaBrowserServiceCompat mediaBrowserServiceCompat3 = (MediaBrowserServiceCompat) viewModelProvider2.impl;
                                                    mediaBrowserServiceCompat3.mCurConnection = connectionRecord;
                                                    zzh onGetRoot = mediaBrowserServiceCompat3.onGetRoot(str, i10, bundle);
                                                    mediaBrowserServiceCompat3.mCurConnection = null;
                                                    if (onGetRoot == null) {
                                                        android.util.Log.i("MBServiceCompat", "No root for client " + str + " from service " + MediaBrowserServiceCompat$ServiceBinderImpl$1.class.getName());
                                                        try {
                                                            drawResult2.sendRequest(2, null);
                                                            return;
                                                        } catch (RemoteException unused2) {
                                                            android.util.Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=".concat(str));
                                                            return;
                                                        }
                                                    }
                                                    try {
                                                        mediaBrowserServiceCompat3.mConnections.put(binder, connectionRecord);
                                                        binder.linkToDeath(connectionRecord, 0);
                                                        MediaSessionCompat$Token mediaSessionCompat$Token = mediaBrowserServiceCompat3.mSession;
                                                        if (mediaSessionCompat$Token != null) {
                                                            drawResult2.onConnect(onGetRoot.zza, mediaSessionCompat$Token, onGetRoot.zzb);
                                                        }
                                                    } catch (RemoteException unused3) {
                                                        android.util.Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=".concat(str));
                                                        mediaBrowserServiceCompat3.mConnections.remove(binder);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        i++;
                                    }
                                }
                            } else {
                                mediaBrowserServiceCompat2.getClass();
                            }
                            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i10 + " package=" + string);
                        case 2:
                            final DrawResult drawResult2 = new DrawResult(message.replyTo);
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new Runnable() { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            MediaBrowserServiceCompat.ConnectionRecord connectionRecord = (MediaBrowserServiceCompat.ConnectionRecord) ((MediaBrowserServiceCompat) viewModelProvider.impl).mConnections.remove(((Messenger) drawResult2.block).getBinder());
                                            if (connectionRecord != null) {
                                                DrawResult drawResult3 = connectionRecord.callbacks;
                                                drawResult3.getClass();
                                                ((Messenger) drawResult3.block).getBinder().unlinkToDeath(connectionRecord, 0);
                                                break;
                                            }
                                            break;
                                        default:
                                            IBinder binder = ((Messenger) drawResult2.block).getBinder();
                                            MediaBrowserServiceCompat.ConnectionRecord connectionRecord2 = (MediaBrowserServiceCompat.ConnectionRecord) ((MediaBrowserServiceCompat) viewModelProvider.impl).mConnections.remove(binder);
                                            if (connectionRecord2 != null) {
                                                binder.unlinkToDeath(connectionRecord2, 0);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        case 3:
                            Bundle bundle2 = data.getBundle("data_options");
                            ImageLoader$Builder.ensureClassLoader(bundle2);
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new MediaBrowserServiceCompat$ServiceBinderImpl$8(viewModelProvider, new DrawResult(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle2));
                            return;
                        case 4:
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new MediaBrowserServiceCompat$ServiceBinderImpl$4(viewModelProvider, new DrawResult(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), 0));
                            return;
                        case OffsetKt.Right /* 5 */:
                            String string2 = data.getString("data_media_item_id");
                            ResultReceiver resultReceiver = (ResultReceiver) data.getParcelable("data_result_receiver");
                            DrawResult drawResult3 = new DrawResult(message.replyTo);
                            viewModelProvider.getClass();
                            if (TextUtils.isEmpty(string2) || resultReceiver == null) {
                                return;
                            }
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new MediaBrowserServiceCompat$ServiceBinderImpl$4(viewModelProvider, drawResult3, string2, resultReceiver, 2));
                            return;
                        case OffsetKt.End /* 6 */:
                            final Bundle bundle3 = data.getBundle("data_root_hints");
                            ImageLoader$Builder.ensureClassLoader(bundle3);
                            final DrawResult drawResult4 = new DrawResult(message.replyTo);
                            final String string3 = data.getString("data_package_name");
                            final int i11 = data.getInt("data_calling_pid");
                            final int i12 = data.getInt("data_calling_uid");
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new Runnable(i12, i11, bundle3, drawResult4, viewModelProvider, string3) { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$6
                                public final /* synthetic */ ViewModelProvider this$1;
                                public final /* synthetic */ DrawResult val$callbacks;
                                public final /* synthetic */ int val$pid;
                                public final /* synthetic */ String val$pkg;
                                public final /* synthetic */ int val$uid;

                                {
                                    this.this$1 = viewModelProvider;
                                    this.val$callbacks = drawResult4;
                                    this.val$pkg = string3;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    MediaBrowserServiceCompat.ConnectionRecord connectionRecord;
                                    DrawResult drawResult5 = this.val$callbacks;
                                    IBinder binder = ((Messenger) drawResult5.block).getBinder();
                                    ViewModelProvider viewModelProvider2 = this.this$1;
                                    ((MediaBrowserServiceCompat) viewModelProvider2.impl).mConnections.remove(binder);
                                    MediaBrowserServiceCompat mediaBrowserServiceCompat3 = (MediaBrowserServiceCompat) viewModelProvider2.impl;
                                    Iterator it3 = mediaBrowserServiceCompat3.mPendingConnections.iterator();
                                    while (true) {
                                        connectionRecord = null;
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        MediaBrowserServiceCompat.ConnectionRecord connectionRecord2 = (MediaBrowserServiceCompat.ConnectionRecord) it3.next();
                                        if (connectionRecord2.uid == this.val$uid) {
                                            if (TextUtils.isEmpty(this.val$pkg) || this.val$pid <= 0) {
                                                connectionRecord = ((MediaBrowserServiceCompat) viewModelProvider2.impl).new ConnectionRecord(connectionRecord2.pkg, connectionRecord2.pid, connectionRecord2.uid, drawResult5);
                                            }
                                            it3.remove();
                                        }
                                    }
                                    if (connectionRecord == null) {
                                        connectionRecord = ((MediaBrowserServiceCompat) viewModelProvider2.impl).new ConnectionRecord(this.val$pkg, this.val$pid, this.val$uid, drawResult5);
                                    }
                                    mediaBrowserServiceCompat3.mConnections.put(binder, connectionRecord);
                                    try {
                                        binder.linkToDeath(connectionRecord, 0);
                                    } catch (RemoteException unused2) {
                                        android.util.Log.w("MBServiceCompat", "IBinder is already dead.");
                                    }
                                }
                            });
                            return;
                        case 7:
                            final DrawResult drawResult5 = new DrawResult(message.replyTo);
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new Runnable() { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i2) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            MediaBrowserServiceCompat.ConnectionRecord connectionRecord = (MediaBrowserServiceCompat.ConnectionRecord) ((MediaBrowserServiceCompat) viewModelProvider.impl).mConnections.remove(((Messenger) drawResult5.block).getBinder());
                                            if (connectionRecord != null) {
                                                DrawResult drawResult32 = connectionRecord.callbacks;
                                                drawResult32.getClass();
                                                ((Messenger) drawResult32.block).getBinder().unlinkToDeath(connectionRecord, 0);
                                                break;
                                            }
                                            break;
                                        default:
                                            IBinder binder = ((Messenger) drawResult5.block).getBinder();
                                            MediaBrowserServiceCompat.ConnectionRecord connectionRecord2 = (MediaBrowserServiceCompat.ConnectionRecord) ((MediaBrowserServiceCompat) viewModelProvider.impl).mConnections.remove(binder);
                                            if (connectionRecord2 != null) {
                                                binder.unlinkToDeath(connectionRecord2, 0);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        case 8:
                            Bundle bundle4 = data.getBundle("data_search_extras");
                            ImageLoader$Builder.ensureClassLoader(bundle4);
                            String string4 = data.getString("data_search_query");
                            ResultReceiver resultReceiver2 = (ResultReceiver) data.getParcelable("data_result_receiver");
                            DrawResult drawResult6 = new DrawResult(message.replyTo);
                            viewModelProvider.getClass();
                            if (TextUtils.isEmpty(string4) || resultReceiver2 == null) {
                                return;
                            }
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new MediaBrowserServiceCompat$ServiceBinderImpl$8(viewModelProvider, drawResult6, string4, bundle4, resultReceiver2, 0));
                            return;
                        case OffsetKt.Start /* 9 */:
                            Bundle bundle5 = data.getBundle("data_custom_action_extras");
                            ImageLoader$Builder.ensureClassLoader(bundle5);
                            String string5 = data.getString("data_custom_action");
                            ResultReceiver resultReceiver3 = (ResultReceiver) data.getParcelable("data_result_receiver");
                            DrawResult drawResult7 = new DrawResult(message.replyTo);
                            viewModelProvider.getClass();
                            if (TextUtils.isEmpty(string5) || resultReceiver3 == null) {
                                return;
                            }
                            ((MediaBrowserServiceCompat) viewModelProvider.impl).mHandler.postOrRun(new MediaBrowserServiceCompat$ServiceBinderImpl$8(viewModelProvider, drawResult7, string5, bundle5, resultReceiver3, 1));
                            return;
                        default:
                            android.util.Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                            return;
                    }
                default:
                    if (message.what == 1) {
                        synchronized (((MediaSessionCompat$Callback) this.this$0).mLock) {
                            mediaSessionCompat$MediaSessionImpl = (MediaSessionCompat$MediaSessionImpl) ((WeakReference) ((MediaSessionCompat$Callback) this.this$0).mSessionImpl).get();
                            mediaSessionCompat$Callback = (MediaSessionCompat$Callback) this.this$0;
                            responseHandler = (ResponseHandler) mediaSessionCompat$Callback.mCallbackHandler;
                        }
                        if (mediaSessionCompat$MediaSessionImpl == null || mediaSessionCompat$Callback != mediaSessionCompat$MediaSessionImpl.getCallback() || responseHandler == null) {
                            return;
                        }
                        mediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo((MediaSessionManager.RemoteUserInfo) message.obj);
                        ((MediaSessionCompat$Callback) this.this$0).getClass();
                        mediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo(null);
                        return;
                    }
                    return;
            }
        }

        public void postOrRun(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            switch (this.$r8$classId) {
                case 4:
                    Bundle data = message.getData();
                    ClassLoader classLoader = TsUtil.class.getClassLoader();
                    classLoader.getClass();
                    data.setClassLoader(classLoader);
                    data.putInt("data_calling_uid", Binder.getCallingUid());
                    int callingPid = Binder.getCallingPid();
                    if (callingPid > 0) {
                        data.putInt("data_calling_pid", callingPid);
                    } else if (!data.containsKey("data_calling_pid")) {
                        data.putInt("data_calling_pid", -1);
                    }
                    break;
            }
            return super.sendMessageAtTime(message, j);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ResponseHandler(Object obj, Looper looper, int i) {
            super(looper);
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseHandler(Looper looper, MetadataRepo metadataRepo) {
            super(looper);
            this.$r8$classId = 3;
            this.this$0 = metadataRepo;
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, RealStrongMemoryCache realStrongMemoryCache, DrawResult drawResult, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, DiskLruCache.Editor editor, Looper looper, Path.Companion companion, PlayerId playerId) {
        this.uuid = uuid;
        this.provisioningManager = realStrongMemoryCache;
        this.referenceCountListener = drawResult;
        this.mediaDrm = exoMediaDrm;
        this.playClearSamplesWithoutKeys = z;
        this.isPlaceholderSession = z2;
        if (bArr != null) {
            this.offlineLicenseKeySetId = bArr;
            this.schemeDatas = null;
        } else {
            list.getClass();
            this.schemeDatas = Collections.unmodifiableList(list);
        }
        this.keyRequestParameters = hashMap;
        this.callback = editor;
        this.eventDispatchers = new CopyOnWriteMultiset();
        this.loadErrorHandlingPolicy = companion;
        this.playerId = playerId;
        this.state = 2;
        this.playbackLooper = looper;
        this.responseHandler = new ResponseHandler(this, looper, 0);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void acquire(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        verifyPlaybackThread();
        if (this.referenceCount < 0) {
            Log.e("DefaultDrmSession", "Session reference count less than zero: " + this.referenceCount);
            this.referenceCount = 0;
        }
        if (eventDispatcher != null) {
            CopyOnWriteMultiset copyOnWriteMultiset = this.eventDispatchers;
            synchronized (copyOnWriteMultiset.lock) {
                try {
                    ArrayList arrayList = new ArrayList(copyOnWriteMultiset.elements);
                    arrayList.add(eventDispatcher);
                    copyOnWriteMultiset.elements = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) copyOnWriteMultiset.elementCounts.get(eventDispatcher);
                    if (num == null) {
                        HashSet hashSet = new HashSet(copyOnWriteMultiset.elementSet);
                        hashSet.add(eventDispatcher);
                        copyOnWriteMultiset.elementSet = Collections.unmodifiableSet(hashSet);
                    }
                    copyOnWriteMultiset.elementCounts.put(eventDispatcher, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } finally {
                }
            }
        }
        int i = this.referenceCount + 1;
        this.referenceCount = i;
        if (i == 1) {
            Log.checkState(this.state == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.requestHandlerThread = handlerThread;
            handlerThread.start();
            this.requestHandler = new RequestHandler(this.requestHandlerThread.getLooper());
            if (openInternal()) {
                doLicense(true);
            }
        } else if (eventDispatcher != null && isOpen() && this.eventDispatchers.count(eventDispatcher) == 1) {
            eventDispatcher.drmSessionAcquired(this.state);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = (DefaultDrmSessionManager) this.referenceCountListener.block;
        if (defaultDrmSessionManager.sessionKeepaliveMs != -9223372036854775807L) {
            defaultDrmSessionManager.keepaliveSessions.remove(this);
            Handler handler = defaultDrmSessionManager.playbackHandler;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:41|(2:42|43)|(6:45|46|47|48|(1:50)|52)|55|46|47|48|(0)|52) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0071 A[Catch: NumberFormatException -> 0x0075, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0075, blocks: (B:48:0x0069, B:50:0x0071), top: B:47:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void doLicense(boolean z) {
        long min;
        long j;
        String str;
        String str2;
        Set set;
        boolean z2 = true;
        if (this.isPlaceholderSession) {
            return;
        }
        byte[] bArr = this.sessionId;
        int i = Util.SDK_INT;
        if (this.offlineLicenseKeySetId == null) {
            postKeyRequest(1, z, bArr);
            return;
        }
        if (this.state != 4) {
            try {
                this.mediaDrm.restoreKeys(this.sessionId, this.offlineLicenseKeySetId);
            } catch (Exception | NoSuchMethodError e) {
                onError(e, 1);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (C.WIDEVINE_UUID.equals(this.uuid)) {
            verifyPlaybackThread();
            byte[] bArr2 = this.sessionId;
            Pair pair = null;
            Map queryKeyStatus = bArr2 == null ? null : this.mediaDrm.queryKeyStatus(bArr2);
            if (queryKeyStatus != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) queryKeyStatus.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) queryKeyStatus.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) queryKeyStatus.get("PlaybackDurationRemaining");
                if (str != null) {
                }
                pair = new Pair(valueOf2, Long.valueOf(j2));
            }
            pair.getClass();
            min = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            min = Long.MAX_VALUE;
        }
        if (min <= 60) {
            Log.d("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            postKeyRequest(2, z, bArr);
            return;
        }
        if (min <= 0) {
            onError(new KeysExpiredException(), 2);
            return;
        }
        this.state = 4;
        CopyOnWriteMultiset copyOnWriteMultiset = this.eventDispatchers;
        synchronized (copyOnWriteMultiset.lock) {
            set = copyOnWriteMultiset.elementSet;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((DrmSessionEventListener.EventDispatcher) it.next()).drmKeysRestored();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final CryptoConfig getCryptoConfig() {
        verifyPlaybackThread();
        return this.cryptoConfig;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        verifyPlaybackThread();
        if (this.state == 1) {
            return this.lastException;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID getSchemeUuid() {
        verifyPlaybackThread();
        return this.uuid;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        verifyPlaybackThread();
        return this.state;
    }

    public final boolean isOpen() {
        int i = this.state;
        return i == 3 || i == 4;
    }

    public final void onError(Throwable th, int i) {
        int i2;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = Util.getErrorCodeForMediaDrmErrorCode(Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (Util.SDK_INT < 23 || !(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !TextUnitKt.isFailureToConstructNotProvisionedException(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof UnsupportedDrmException) {
                        i2 = 6001;
                    } else if (th instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
                        i2 = 6003;
                    } else if (th instanceof KeysExpiredException) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.lastException = new DrmSession.DrmSessionException(th, i2);
        Log.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            CopyOnWriteMultiset copyOnWriteMultiset = this.eventDispatchers;
            synchronized (copyOnWriteMultiset.lock) {
                set = copyOnWriteMultiset.elementSet;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((DrmSessionEventListener.EventDispatcher) it.next()).drmSessionManagerError((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!TextUnitKt.isFailureToConstructResourceBusyException(th) && !TextUnitKt.isFailureToConstructNotProvisionedException(th)) {
                throw ((Error) th);
            }
        }
        if (this.state != 4) {
            this.state = 1;
        }
    }

    public final void onKeysError(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || TextUnitKt.isFailureToConstructNotProvisionedException(th)) {
            this.provisioningManager.provisionRequired(this);
        } else {
            onError(th, z ? 1 : 2);
        }
    }

    public final boolean openInternal() {
        Set set;
        if (isOpen()) {
            return true;
        }
        try {
            try {
                byte[] openSession = this.mediaDrm.openSession();
                this.sessionId = openSession;
                this.mediaDrm.setPlayerIdForSession(openSession, this.playerId);
                this.cryptoConfig = this.mediaDrm.createCryptoConfig(this.sessionId);
                this.state = 3;
                CopyOnWriteMultiset copyOnWriteMultiset = this.eventDispatchers;
                synchronized (copyOnWriteMultiset.lock) {
                    set = copyOnWriteMultiset.elementSet;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((DrmSessionEventListener.EventDispatcher) it.next()).drmSessionAcquired(3);
                }
                this.sessionId.getClass();
                return true;
            } catch (NotProvisionedException unused) {
                this.provisioningManager.provisionRequired(this);
                return false;
            }
        } catch (Exception | NoSuchMethodError e) {
            if (TextUnitKt.isFailureToConstructNotProvisionedException(e)) {
                this.provisioningManager.provisionRequired(this);
                return false;
            }
            onError(e, 1);
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean playClearSamplesWithoutKeys() {
        verifyPlaybackThread();
        return this.playClearSamplesWithoutKeys;
    }

    public final void postKeyRequest(int i, boolean z, byte[] bArr) {
        try {
            ExoMediaDrm.KeyRequest keyRequest = this.mediaDrm.getKeyRequest(bArr, this.schemeDatas, i, this.keyRequestParameters);
            this.currentKeyRequest = keyRequest;
            RequestHandler requestHandler = this.requestHandler;
            int i2 = Util.SDK_INT;
            keyRequest.getClass();
            requestHandler.getClass();
            requestHandler.obtainMessage(2, new RequestTask(LoadEventInfo.idSource.getAndIncrement(), z, SystemClock.elapsedRealtime(), keyRequest)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            onKeysError(e, true);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void release(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        verifyPlaybackThread();
        int i = this.referenceCount;
        if (i <= 0) {
            Log.e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.referenceCount = i2;
        if (i2 == 0) {
            this.state = 0;
            ResponseHandler responseHandler = this.responseHandler;
            int i3 = Util.SDK_INT;
            responseHandler.removeCallbacksAndMessages(null);
            RequestHandler requestHandler = this.requestHandler;
            synchronized (requestHandler) {
                requestHandler.removeCallbacksAndMessages(null);
                requestHandler.isReleased = true;
            }
            this.requestHandler = null;
            this.requestHandlerThread.quit();
            this.requestHandlerThread = null;
            this.cryptoConfig = null;
            this.lastException = null;
            this.currentKeyRequest = null;
            this.currentProvisionRequest = null;
            byte[] bArr = this.sessionId;
            if (bArr != null) {
                this.mediaDrm.closeSession(bArr);
                this.sessionId = null;
            }
        }
        if (eventDispatcher != null) {
            CopyOnWriteMultiset copyOnWriteMultiset = this.eventDispatchers;
            synchronized (copyOnWriteMultiset.lock) {
                try {
                    Integer num = (Integer) copyOnWriteMultiset.elementCounts.get(eventDispatcher);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(copyOnWriteMultiset.elements);
                        arrayList.remove(eventDispatcher);
                        copyOnWriteMultiset.elements = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            copyOnWriteMultiset.elementCounts.remove(eventDispatcher);
                            HashSet hashSet = new HashSet(copyOnWriteMultiset.elementSet);
                            hashSet.remove(eventDispatcher);
                            copyOnWriteMultiset.elementSet = Collections.unmodifiableSet(hashSet);
                        } else {
                            copyOnWriteMultiset.elementCounts.put(eventDispatcher, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } finally {
                }
            }
            if (this.eventDispatchers.count(eventDispatcher) == 0) {
                eventDispatcher.drmSessionReleased();
            }
        }
        DrawResult drawResult = this.referenceCountListener;
        int i4 = this.referenceCount;
        DefaultDrmSessionManager defaultDrmSessionManager = (DefaultDrmSessionManager) drawResult.block;
        if (i4 == 1 && defaultDrmSessionManager.prepareCallsCount > 0 && defaultDrmSessionManager.sessionKeepaliveMs != -9223372036854775807L) {
            defaultDrmSessionManager.keepaliveSessions.add(this);
            Handler handler = defaultDrmSessionManager.playbackHandler;
            handler.getClass();
            handler.postAtTime(new ComponentDialog$$ExternalSyntheticLambda1(13, this), this, SystemClock.uptimeMillis() + defaultDrmSessionManager.sessionKeepaliveMs);
        } else if (i4 == 0) {
            defaultDrmSessionManager.sessions.remove(this);
            if (defaultDrmSessionManager.placeholderDrmSession == this) {
                defaultDrmSessionManager.placeholderDrmSession = null;
            }
            if (defaultDrmSessionManager.noMultiSessionDrmSession == this) {
                defaultDrmSessionManager.noMultiSessionDrmSession = null;
            }
            RealStrongMemoryCache realStrongMemoryCache = defaultDrmSessionManager.provisioningManagerImpl;
            HashSet hashSet2 = (HashSet) realStrongMemoryCache.weakMemoryCache;
            hashSet2.remove(this);
            if (((DefaultDrmSession) realStrongMemoryCache.cache) == this) {
                realStrongMemoryCache.cache = null;
                if (!hashSet2.isEmpty()) {
                    DefaultDrmSession defaultDrmSession = (DefaultDrmSession) hashSet2.iterator().next();
                    realStrongMemoryCache.cache = defaultDrmSession;
                    ExoMediaDrm.ProvisionRequest provisionRequest = defaultDrmSession.mediaDrm.getProvisionRequest();
                    defaultDrmSession.currentProvisionRequest = provisionRequest;
                    RequestHandler requestHandler2 = defaultDrmSession.requestHandler;
                    int i5 = Util.SDK_INT;
                    provisionRequest.getClass();
                    requestHandler2.getClass();
                    requestHandler2.obtainMessage(1, new RequestTask(LoadEventInfo.idSource.getAndIncrement(), true, SystemClock.elapsedRealtime(), provisionRequest)).sendToTarget();
                }
            }
            if (defaultDrmSessionManager.sessionKeepaliveMs != -9223372036854775807L) {
                Handler handler2 = defaultDrmSessionManager.playbackHandler;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                defaultDrmSessionManager.keepaliveSessions.remove(this);
            }
        }
        defaultDrmSessionManager.maybeReleaseMediaDrm();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean requiresSecureDecoder(String str) {
        verifyPlaybackThread();
        byte[] bArr = this.sessionId;
        Log.checkStateNotNull(bArr);
        return this.mediaDrm.requiresSecureDecoder(str, bArr);
    }

    public final void verifyPlaybackThread() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.playbackLooper;
        if (currentThread != looper.getThread()) {
            Log.w("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
