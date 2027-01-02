package androidx.media3.session.legacy;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.os.IResultReceiver;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.compose.ui.draw.DrawResult;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.session.MediaLibraryServiceLegacyStub;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaBrowserServiceCompat.ConnectionRecord;
import androidx.media3.session.legacy.MediaSessionManager;
import coil.ImageLoader$Builder;
import com.google.android.gms.auth.zzh;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    public static final boolean DEBUG = Log.isLoggable("MBServiceCompat", 3);
    public ConnectionRecord mCurConnection;
    public final DefaultDrmSession.ResponseHandler mHandler;
    public MediaBrowserServiceImplApi28 mImpl;
    public MediaSessionCompat$Token mSession;
    public final ViewModelProvider mServiceBinderImpl = new ViewModelProvider((Object) this);
    public final ConnectionRecord mConnectionFromFwk = new ConnectionRecord("android.media.session.MediaController", -1, -1, null);
    public final ArrayList mPendingConnections = new ArrayList();
    public final ArrayMap mConnections = new ArrayMap(0);

    /* renamed from: androidx.media3.session.legacy.MediaBrowserServiceCompat$2, reason: invalid class name */
    public final class AnonymousClass2 extends Result {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ResultReceiver val$receiver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, ResultReceiver resultReceiver, int i) {
            super(obj);
            this.$r8$classId = i;
            this.val$receiver = resultReceiver;
        }

        @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat.Result
        public void onErrorSent() {
            switch (this.$r8$classId) {
                case 2:
                    IResultReceiver iResultReceiver = this.val$receiver.mReceiver;
                    if (iResultReceiver != null) {
                        try {
                            iResultReceiver.send(-1, null);
                            break;
                        } catch (RemoteException unused) {
                            return;
                        }
                    }
                    break;
                default:
                    super.onErrorSent();
                    break;
            }
        }

        @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat.Result
        public final void onResultSent(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("media_item", MathKt.convert((MediaBrowserCompat$MediaItem) obj, android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR));
                    IResultReceiver iResultReceiver = this.val$receiver.mReceiver;
                    if (iResultReceiver != null) {
                        try {
                            iResultReceiver.send(0, bundle);
                            break;
                        } catch (RemoteException unused) {
                            return;
                        }
                    }
                    break;
                case 1:
                    List list = (List) obj;
                    ResultReceiver resultReceiver = this.val$receiver;
                    try {
                        if (list == null) {
                            IResultReceiver iResultReceiver2 = resultReceiver.mReceiver;
                            if (iResultReceiver2 != null) {
                                iResultReceiver2.send(-1, null);
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelableArray("search_results", (Parcelable[]) MathKt.convertList(list, android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR).toArray(new android.support.v4.media.MediaBrowserCompat$MediaItem[0]));
                            IResultReceiver iResultReceiver3 = resultReceiver.mReceiver;
                            if (iResultReceiver3 != null) {
                                iResultReceiver3.send(0, bundle2);
                            }
                        }
                        break;
                    } catch (RemoteException unused2) {
                        return;
                    }
                default:
                    Bundle bundle3 = (Bundle) obj;
                    IResultReceiver iResultReceiver4 = this.val$receiver.mReceiver;
                    if (iResultReceiver4 != null) {
                        try {
                            iResultReceiver4.send(0, bundle3);
                            break;
                        } catch (RemoteException unused3) {
                            return;
                        }
                    }
                    break;
            }
        }
    }

    public final class ConnectionRecord implements IBinder.DeathRecipient {
        public final MediaSessionManager.RemoteUserInfo browserInfo;
        public final DrawResult callbacks;
        public final int pid;
        public final String pkg;
        public final HashMap subscriptions = new HashMap();
        public final int uid;

        public ConnectionRecord(String str, int i, int i2, DrawResult drawResult) {
            this.pkg = str;
            this.pid = i;
            this.uid = i2;
            this.browserInfo = new MediaSessionManager.RemoteUserInfo(i, i2, str);
            this.callbacks = drawResult;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            MediaBrowserServiceCompat.this.mHandler.post(new LiveData$1(6, this));
        }
    }

    public final class MediaBrowserServiceImplApi28 extends MediaSessionCompat$Callback {
        public final /* synthetic */ MediaBrowserServiceCompat this$0$1;
        public final /* synthetic */ MediaBrowserServiceCompat this$0$2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MediaBrowserServiceImplApi28() {
            super(MediaBrowserServiceCompat.this);
            this.this$0$1 = MediaBrowserServiceCompat.this;
            this.this$0$2 = MediaBrowserServiceCompat.this;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
        public final void notifyChildrenChangedForFramework(String str, Bundle bundle) {
            if (bundle == null) {
                super.notifyChildrenChangedForFramework(str, bundle);
                return;
            }
            MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 = (MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) this.mCallbackFwk;
            mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getClass();
            mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.notifyChildrenChanged(str, bundle);
        }
    }

    public abstract class Result {
        public final Object mDebug;
        public boolean mDetachCalled;
        public boolean mSendErrorCalled;
        public boolean mSendResultCalled;

        public Result(Object obj) {
            this.mDebug = obj;
        }

        public void detach() {
            boolean z = this.mDetachCalled;
            Object obj = this.mDebug;
            if (z) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + obj);
            }
            if (this.mSendResultCalled) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + obj);
            }
            if (!this.mSendErrorCalled) {
                this.mDetachCalled = true;
            } else {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + obj);
            }
        }

        public final boolean isDone() {
            return this.mDetachCalled || this.mSendResultCalled || this.mSendErrorCalled;
        }

        public void onErrorSent() {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.mDebug);
        }

        public abstract void onResultSent(Object obj);

        public final void sendError() {
            if (this.mSendResultCalled || this.mSendErrorCalled) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.mDebug);
            }
            this.mSendErrorCalled = true;
            onErrorSent();
        }

        public final void sendResult(Object obj) {
            if (this.mSendResultCalled || this.mSendErrorCalled) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.mDebug);
            }
            this.mSendResultCalled = true;
            onResultSent(obj);
        }
    }

    public MediaBrowserServiceCompat() {
        DefaultDrmSession.ResponseHandler responseHandler = new DefaultDrmSession.ResponseHandler();
        responseHandler.this$0 = this;
        this.mHandler = responseHandler;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = this.mImpl;
        mediaBrowserServiceImplApi28.getClass();
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 = (MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) mediaBrowserServiceImplApi28.mCallbackFwk;
        mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getClass();
        return mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        final MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = new MediaBrowserServiceImplApi28();
        this.mImpl = mediaBrowserServiceImplApi28;
        MediaBrowserService mediaBrowserService = new MediaBrowserService(this) { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26
            public final /* synthetic */ MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 this$1$1;
            public final /* synthetic */ MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 this$1$2;

            {
                this.this$1$1 = MediaBrowserServiceCompat.MediaBrowserServiceImplApi28.this;
                this.this$1$2 = MediaBrowserServiceCompat.MediaBrowserServiceImplApi28.this;
                attachBaseContext(this);
            }

            @Override // android.service.media.MediaBrowserService
            public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
                Bundle bundle2;
                zzh zzhVar;
                ImageLoader$Builder.ensureClassLoader(bundle);
                Bundle bundle3 = bundle == null ? null : new Bundle(bundle);
                MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi282 = this.this$1$2;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) mediaBrowserServiceImplApi282.mCallbackHandler;
                int i2 = -1;
                if (bundle3 == null || bundle3.getInt("extra_client_version", 0) == 0) {
                    bundle2 = null;
                } else {
                    bundle3.remove("extra_client_version");
                    mediaBrowserServiceImplApi282.mSessionImpl = new Messenger(mediaBrowserServiceCompat.mHandler);
                    bundle2 = new Bundle();
                    bundle2.putInt("extra_service_version", 2);
                    bundle2.putBinder("extra_messenger", ((Messenger) mediaBrowserServiceImplApi282.mSessionImpl).getBinder());
                    MediaSessionCompat$Token mediaSessionCompat$Token = mediaBrowserServiceCompat.mSession;
                    if (mediaSessionCompat$Token != null) {
                        IMediaSession extraBinder = mediaSessionCompat$Token.getExtraBinder();
                        bundle2.putBinder("extra_session_binder", extraBinder == null ? null : extraBinder.asBinder());
                    } else {
                        ((ArrayList) mediaBrowserServiceImplApi282.mLock).add(bundle2);
                    }
                    i2 = bundle3.getInt("extra_calling_pid", -1);
                    bundle3.remove("extra_calling_pid");
                }
                MediaBrowserServiceCompat.ConnectionRecord connectionRecord = ((MediaBrowserServiceCompat) mediaBrowserServiceImplApi282.mCallbackHandler).new ConnectionRecord(str, i2, i, null);
                mediaBrowserServiceCompat.mCurConnection = connectionRecord;
                zzh onGetRoot = mediaBrowserServiceCompat.onGetRoot(str, i, bundle3);
                mediaBrowserServiceCompat.mCurConnection = null;
                if (onGetRoot == null) {
                    zzhVar = null;
                } else {
                    if (((Messenger) mediaBrowserServiceImplApi282.mSessionImpl) != null) {
                        mediaBrowserServiceCompat.mPendingConnections.add(connectionRecord);
                    }
                    Bundle bundle4 = onGetRoot.zzb;
                    if (bundle2 == null) {
                        bundle2 = bundle4;
                    } else if (bundle4 != null) {
                        bundle2.putAll(bundle4);
                    }
                    zzhVar = new zzh(onGetRoot.zza, 1, bundle2);
                }
                if (zzhVar == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(zzhVar.zza, zzhVar.zzb);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result result) {
                DrawResult drawResult = new DrawResult(result);
                MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi282 = this.this$1$2;
                mediaBrowserServiceImplApi282.getClass();
                MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 mediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 = new MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2(str, drawResult, 0);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) mediaBrowserServiceImplApi282.mCallbackHandler;
                mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
                ((MediaLibraryServiceLegacyStub) mediaBrowserServiceCompat).onLoadChildren(str, mediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2, null);
                mediaBrowserServiceCompat.mCurConnection = null;
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadItem(String str, MediaBrowserService.Result result) {
                DrawResult drawResult = new DrawResult(result);
                MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi282 = this.this$1$1;
                mediaBrowserServiceImplApi282.getClass();
                MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 mediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 = new MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2(str, drawResult, 1);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = mediaBrowserServiceImplApi282.this$0$2;
                mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
                mediaBrowserServiceCompat.onLoadItem(str, mediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2);
                mediaBrowserServiceCompat.mCurConnection = null;
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
                ImageLoader$Builder.ensureClassLoader(bundle);
                MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi282 = MediaBrowserServiceCompat.MediaBrowserServiceImplApi28.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = mediaBrowserServiceImplApi282.this$0$1;
                MediaBrowserServiceCompat.ConnectionRecord connectionRecord = mediaBrowserServiceCompat.mConnectionFromFwk;
                MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 mediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 = new MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2(mediaBrowserServiceImplApi282, str, new DrawResult(result), bundle);
                mediaBrowserServiceCompat.mCurConnection = connectionRecord;
                mediaBrowserServiceCompat.onLoadChildren(str, mediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2, bundle);
                mediaBrowserServiceCompat.mCurConnection = null;
                mediaBrowserServiceImplApi282.this$0$1.mCurConnection = null;
            }
        };
        mediaBrowserServiceImplApi28.mCallbackFwk = mediaBrowserService;
        mediaBrowserService.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.mHandler.this$0 = null;
    }

    public abstract zzh onGetRoot(String str, int i, Bundle bundle);

    public abstract void onLoadChildren(String str, Result result, Bundle bundle);

    public abstract void onLoadItem(String str, Result result);

    public abstract void onUnsubscribe(String str);

    public final void performLoadChildren(final String str, final ConnectionRecord connectionRecord, final Bundle bundle, final Bundle bundle2) {
        Result result = new Result(str) { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat.1
            @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat.Result
            public final void onResultSent(Object obj) {
                List list = (List) obj;
                ArrayMap arrayMap = MediaBrowserServiceCompat.this.mConnections;
                ConnectionRecord connectionRecord2 = connectionRecord;
                DrawResult drawResult = connectionRecord2.callbacks;
                drawResult.getClass();
                Object obj2 = arrayMap.get(((Messenger) drawResult.block).getBinder());
                String str2 = connectionRecord2.pkg;
                String str3 = str;
                if (obj2 != connectionRecord2) {
                    if (MediaBrowserServiceCompat.DEBUG) {
                        Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str2 + " id=" + str3);
                        return;
                    }
                    return;
                }
                try {
                    DrawResult drawResult2 = connectionRecord2.callbacks;
                    Bundle bundle3 = bundle;
                    Bundle bundle4 = bundle2;
                    drawResult2.getClass();
                    Bundle bundle5 = new Bundle();
                    bundle5.putString("data_media_item_id", str3);
                    bundle5.putBundle("data_options", bundle3);
                    bundle5.putBundle("data_notify_children_changed_options", bundle4);
                    if (list != null) {
                        bundle5.putParcelableArrayList("data_media_item_list", MathKt.convertList(list, android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR));
                    }
                    drawResult2.sendRequest(3, bundle5);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str3 + " package=" + str2);
                }
            }
        };
        this.mCurConnection = connectionRecord;
        if (bundle == null) {
            ((MediaLibraryServiceLegacyStub) this).onLoadChildren(str, result, null);
        } else {
            onLoadChildren(str, result, bundle);
        }
        this.mCurConnection = null;
        if (result.isDone()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + connectionRecord.pkg + " id=" + str);
    }
}
