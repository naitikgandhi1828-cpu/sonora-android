package androidx.media3.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.PlayerWrapper;
import androidx.media3.session.PlayerWrapper.AnonymousClass1;
import androidx.media3.session.legacy.IMediaControllerCallback;
import androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi29;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$1;
import androidx.media3.session.legacy.MediaSessionCompat$Callback;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.MediaSessionManager;
import androidx.media3.session.legacy.RatingCompat;
import coil.ImageLoader$Builder;
import coil.util.Bitmaps;
import com.google.android.gms.tasks.zzi;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.audio.PlaybackService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class MediaSessionLegacyStub extends MediaSessionCompat$Callback {
    public static final int PENDING_INTENT_FLAG_MUTABLE;
    public final ComponentName broadcastReceiverComponentName;
    public final MetadataRepo connectedControllersManager;
    public final DefaultDrmSession.ResponseHandler connectionTimeoutHandler;
    public volatile long connectionTimeoutMs;
    public final ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast;
    public ControllerLegacyCbForBroadcast pendingBitmapLoadCallback;
    public final NetworkTypeObserver.Receiver runtimeBroadcastReceiver;
    public final ImageLoader$Builder sessionCompat;
    public int sessionFlags;
    public final MediaLibrarySessionImpl sessionImpl;
    public final MediaSessionManager sessionManager;
    public PlayerWrapper.AnonymousClass1 volumeProviderCompat;

    public final class ControllerLegacyCb implements MediaSession$ControllerCb {
        public final MediaSessionManager.RemoteUserInfo remoteUserInfo;

        public ControllerLegacyCb(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.remoteUserInfo = remoteUserInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != ControllerLegacyCb.class) {
                return false;
            }
            int i = Util.SDK_INT;
            return Objects.equals(this.remoteUserInfo, ((ControllerLegacyCb) obj).remoteUserInfo);
        }

        public final int hashCode() {
            return Objects.hash(this.remoteUserInfo);
        }
    }

    public interface SessionTask {
        void run(MediaSession$ControllerInfo mediaSession$ControllerInfo);
    }

    static {
        PENDING_INTENT_FLAG_MUTABLE = Util.SDK_INT >= 31 ? 33554432 : 0;
    }

    public MediaSessionLegacyStub(MediaLibrarySessionImpl mediaLibrarySessionImpl, Uri uri, Handler handler, Bundle bundle) {
        ComponentName componentName;
        ComponentName serviceComponentByAction;
        boolean z;
        PendingIntent foregroundService;
        ComponentName componentName2 = null;
        this.sessionImpl = mediaLibrarySessionImpl;
        PlaybackService playbackService = mediaLibrarySessionImpl.context;
        this.sessionManager = MediaSessionManager.getSessionManager(playbackService);
        this.controllerLegacyCbForBroadcast = new ControllerLegacyCbForBroadcast(this);
        MetadataRepo metadataRepo = new MetadataRepo(mediaLibrarySessionImpl);
        this.connectedControllersManager = metadataRepo;
        this.connectionTimeoutMs = 300000L;
        this.connectionTimeoutHandler = new DefaultDrmSession.ResponseHandler(mediaLibrarySessionImpl.applicationHandler.getLooper(), metadataRepo);
        PackageManager packageManager = playbackService.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(playbackService.getPackageName());
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!queryBroadcastReceivers.isEmpty()) {
                throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size());
            }
            componentName = null;
        }
        this.broadcastReceiverComponentName = componentName;
        if (componentName == null || Util.SDK_INT < 31) {
            serviceComponentByAction = getServiceComponentByAction(playbackService, "androidx.media3.session.MediaLibraryService");
            serviceComponentByAction = serviceComponentByAction == null ? getServiceComponentByAction(playbackService, "androidx.media3.session.MediaSessionService") : serviceComponentByAction;
            z = (serviceComponentByAction == null || serviceComponentByAction.equals(componentName)) ? false : true;
        } else {
            z = false;
            serviceComponentByAction = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (serviceComponentByAction == null) {
            NetworkTypeObserver.Receiver receiver = new NetworkTypeObserver.Receiver(2, this);
            this.runtimeBroadcastReceiver = receiver;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme(uri.getScheme());
            if (Util.SDK_INT < 33) {
                playbackService.registerReceiver(receiver, intentFilter);
            } else {
                playbackService.registerReceiver(receiver, intentFilter, 4);
            }
            intent2.setPackage(playbackService.getPackageName());
            foregroundService = PendingIntent.getBroadcast(playbackService, 0, intent2, PENDING_INTENT_FLAG_MUTABLE);
            serviceComponentByAction = new ComponentName(playbackService, (Class<?>) PlaybackService.class);
        } else {
            intent2.setComponent(serviceComponentByAction);
            foregroundService = z ? Util.SDK_INT >= 26 ? PendingIntent.getForegroundService(playbackService, 0, intent2, PENDING_INTENT_FLAG_MUTABLE) : PendingIntent.getService(playbackService, 0, intent2, PENDING_INTENT_FLAG_MUTABLE) : PendingIntent.getBroadcast(playbackService, 0, intent2, PENDING_INTENT_FLAG_MUTABLE);
            this.runtimeBroadcastReceiver = null;
        }
        String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", mediaLibrarySessionImpl.sessionId});
        int i = Util.SDK_INT;
        serviceComponentByAction = i >= 31 ? null : serviceComponentByAction;
        foregroundService = i >= 31 ? null : foregroundService;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.options = new ArrayList();
        if (playbackService == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(join)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (serviceComponentByAction == null) {
            int i2 = androidx.media3.session.legacy.MediaButtonReceiver.$r8$clinit;
            Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent3.setPackage(playbackService.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers2 = playbackService.getPackageManager().queryBroadcastReceivers(intent3, 0);
            if (queryBroadcastReceivers2.size() == 1) {
                ActivityInfo activityInfo2 = queryBroadcastReceivers2.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo2.packageName, activityInfo2.name);
            } else if (queryBroadcastReceivers2.size() > 1) {
                Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            if (componentName2 == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
            serviceComponentByAction = componentName2;
        }
        if (serviceComponentByAction != null && foregroundService == null) {
            Intent intent4 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent4.setComponent(serviceComponentByAction);
            foregroundService = PendingIntent.getBroadcast(playbackService, 0, intent4, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = new MediaSessionCompat$MediaSessionImplApi29(playbackService, join, bundle);
        imageLoader$Builder.applicationContext = mediaSessionCompat$MediaSessionImplApi29;
        Looper myLooper = Looper.myLooper();
        mediaSessionCompat$MediaSessionImplApi29.setCallback(new MediaSessionCompat$1(), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        mediaSessionCompat$MediaSessionImplApi29.mSessionFwk.setMediaButtonReceiver(foregroundService);
        imageLoader$Builder.defaults = new ConnectionPool(playbackService, mediaSessionCompat$MediaSessionImplApi29.mToken);
        if (ImageLoader$Builder.sMaxBitmapSize == 0) {
            ImageLoader$Builder.sMaxBitmapSize = (int) (TypedValue.applyDimension(1, 320.0f, playbackService.getResources().getDisplayMetrics()) + 0.5f);
        }
        this.sessionCompat = imageLoader$Builder;
        if (i >= 31 && componentName != null) {
            try {
                MediaSession mediaSession = ((MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext).mSessionFwk;
                mediaSession.getClass();
                mediaSession.setMediaButtonBroadcastReceiver(componentName);
            } catch (IllegalArgumentException e) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e;
                }
                androidx.media3.common.util.Log.e("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
            }
        }
        PendingIntent pendingIntent = mediaLibrarySessionImpl.sessionActivity;
        if (pendingIntent != null) {
            ((MediaSessionCompat$MediaSessionImplApi29) this.sessionCompat.applicationContext).mSessionFwk.setSessionActivity(pendingIntent);
        }
        ((MediaSessionCompat$MediaSessionImplApi29) this.sessionCompat.applicationContext).setCallback(this, handler);
    }

    public static void access$1000(ImageLoader$Builder imageLoader$Builder, MediaMetadataCompat mediaMetadataCompat) {
        MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
        mediaSessionCompat$MediaSessionImplApi29.mMetadata = mediaMetadataCompat;
        MediaMetadata mediaMetadata = mediaMetadataCompat.mMetadataFwk;
        if (mediaMetadata == null) {
            Parcel obtain = Parcel.obtain();
            try {
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                MediaMetadata mediaMetadata2 = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                mediaMetadataCompat.mMetadataFwk = mediaMetadata2;
                obtain.recycle();
                mediaMetadata = mediaMetadata2;
            } catch (Throwable th) {
                obtain.recycle();
                throw th;
            }
        }
        mediaSessionCompat$MediaSessionImplApi29.mSessionFwk.setMetadata(mediaMetadata);
    }

    public static void access$200(MediaSessionLegacyStub mediaSessionLegacyStub, PlayerWrapper playerWrapper) {
        mediaSessionLegacyStub.getClass();
        int i = playerWrapper.isCommandAvailable(20) ? 4 : 0;
        if (mediaSessionLegacyStub.sessionFlags != i) {
            mediaSessionLegacyStub.sessionFlags = i;
            ((MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext).mSessionFwk.setFlags(i | 3);
        }
    }

    public static void access$500(ImageLoader$Builder imageLoader$Builder, ArrayList arrayList) {
        if (arrayList != null) {
            imageLoader$Builder.getClass();
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) it.next();
                if (mediaSessionCompat$QueueItem == null) {
                    throw new IllegalArgumentException("queue shouldn't have null items");
                }
                long j = mediaSessionCompat$QueueItem.mId;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", Scale$$ExternalSyntheticOutline0.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
        mediaSessionCompat$MediaSessionImplApi29.mQueue = arrayList;
        MediaSession mediaSession = mediaSessionCompat$MediaSessionImplApi29.mSessionFwk;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) it2.next();
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.mItemFwk;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(mediaSessionCompat$QueueItem2.mDescription.getMediaDescription(), mediaSessionCompat$QueueItem2.mId);
                mediaSessionCompat$QueueItem2.mItemFwk = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public static MediaItem createMediaItemForMediaRequest(String str, Uri uri, String str2, Bundle bundle) {
        MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        Collections.emptyList();
        RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.applicationContext = uri;
        imageLoader$Builder.defaults = str2;
        imageLoader$Builder.options = bundle;
        return new MediaItem(str3, new MediaItem.ClippingProperties(builder), null, new MediaItem.LiveConfiguration(builder2), androidx.media3.common.MediaMetadata.EMPTY, new MediaItem.RequestMetadata(imageLoader$Builder));
    }

    public static ComponentName getServiceComponentByAction(PlaybackService playbackService, String str) {
        PackageManager packageManager = playbackService.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(playbackService.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    public final void dispatchSessionTaskWithPlayerCommand(final int i, final SessionTask sessionTask, final MediaSessionManager.RemoteUserInfo remoteUserInfo, final boolean z) {
        MediaLibrarySessionImpl mediaLibrarySessionImpl = this.sessionImpl;
        if (mediaLibrarySessionImpl.isReleased()) {
            return;
        }
        if (remoteUserInfo != null) {
            Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new Runnable() { // from class: androidx.media3.session.MediaSessionLegacyStub$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    MediaSessionLegacyStub mediaSessionLegacyStub = MediaSessionLegacyStub.this;
                    MediaLibrarySessionImpl mediaLibrarySessionImpl2 = mediaSessionLegacyStub.sessionImpl;
                    if (mediaLibrarySessionImpl2.isReleased()) {
                        return;
                    }
                    boolean isActive = ((MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext).mSessionFwk.isActive();
                    int i2 = i;
                    MediaSessionManager.RemoteUserInfo remoteUserInfo2 = remoteUserInfo;
                    if (!isActive) {
                        StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(i2, "Ignore incoming player command before initialization. command=", ", pid=");
                        m16m.append(remoteUserInfo2.mImpl.mPid);
                        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", m16m.toString());
                        return;
                    }
                    MediaSession$ControllerInfo tryGetController = mediaSessionLegacyStub.tryGetController(remoteUserInfo2);
                    if (!mediaSessionLegacyStub.connectedControllersManager.isPlayerCommandAvailable(tryGetController, i2)) {
                        if (i2 != 1 || mediaLibrarySessionImpl2.playerWrapper.getPlayWhenReady()) {
                            return;
                        }
                        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    mediaLibrarySessionImpl2.resolveControllerInfoForCallback(tryGetController);
                    mediaLibrarySessionImpl2.callback$1.getClass();
                    try {
                        sessionTask.run(tryGetController);
                    } catch (RemoteException e) {
                        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", "Exception in " + tryGetController, e);
                    }
                    if (z) {
                        new SparseBooleanArray().append(i2, true);
                        mediaLibrarySessionImpl2.onPlayerInteractionFinishedOnHandler(tryGetController);
                    }
                }
            });
            return;
        }
        androidx.media3.common.util.Log.d("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    public final void dispatchSessionTaskWithSessionCommandInternal(final SessionCommand sessionCommand, final int i, final SessionTask sessionTask, final MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        if (remoteUserInfo != null) {
            Util.postOrRun(this.sessionImpl.applicationHandler, new Runnable() { // from class: androidx.media3.session.MediaSessionLegacyStub$$ExternalSyntheticLambda23
                @Override // java.lang.Runnable
                public final void run() {
                    MediaSessionLegacyStub.SessionTask sessionTask2 = sessionTask;
                    MediaSessionLegacyStub mediaSessionLegacyStub = MediaSessionLegacyStub.this;
                    if (mediaSessionLegacyStub.sessionImpl.isReleased()) {
                        return;
                    }
                    boolean isActive = ((MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext).mSessionFwk.isActive();
                    SessionCommand sessionCommand2 = sessionCommand;
                    int i2 = i;
                    MediaSessionManager.RemoteUserInfo remoteUserInfo2 = remoteUserInfo;
                    if (!isActive) {
                        StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb.append(sessionCommand2 == null ? Integer.valueOf(i2) : sessionCommand2.customAction);
                        sb.append(", pid=");
                        sb.append(remoteUserInfo2.mImpl.mPid);
                        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", sb.toString());
                        return;
                    }
                    MediaSession$ControllerInfo tryGetController = mediaSessionLegacyStub.tryGetController(remoteUserInfo2);
                    MetadataRepo metadataRepo = mediaSessionLegacyStub.connectedControllersManager;
                    if (sessionCommand2 != null) {
                        if (!metadataRepo.isSessionCommandAvailable(tryGetController, sessionCommand2)) {
                            return;
                        }
                    } else if (!metadataRepo.isSessionCommandAvailable(tryGetController, i2)) {
                        return;
                    }
                    try {
                        sessionTask2.run(tryGetController);
                    } catch (RemoteException e) {
                        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", "Exception in " + tryGetController, e);
                    }
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = sessionCommand;
        if (sessionCommand == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        androidx.media3.common.util.Log.d("MediaSessionLegacyStub", sb.toString());
    }

    public final MetadataRepo getConnectedControllersManager() {
        return this.connectedControllersManager;
    }

    public final void handleMediaRequest(MediaItem mediaItem, boolean z) {
        dispatchSessionTaskWithPlayerCommand(31, new MediaSessionLegacyStub$$ExternalSyntheticLambda20(this, mediaItem, z), this.sessionCompat.getCurrentControllerInfo(), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
        if (mediaDescriptionCompat != null) {
            dispatchSessionTaskWithPlayerCommand(20, new MediaNotificationManager$$ExternalSyntheticLambda1(this, mediaDescriptionCompat, -1), this.sessionCompat.getCurrentControllerInfo(), false);
        }
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        androidx.media3.common.util.Log.checkStateNotNull(str);
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.sessionImpl.sessionToken.toBundle());
        } else {
            SessionCommand sessionCommand = new SessionCommand(str, Bundle.EMPTY);
            dispatchSessionTaskWithSessionCommandInternal(sessionCommand, 0, new MediaSessionLegacyStub$$ExternalSyntheticLambda17(this, sessionCommand, bundle, resultReceiver), this.sessionCompat.getCurrentControllerInfo());
        }
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onCustomAction(String str, Bundle bundle) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        SessionCommand sessionCommand = new SessionCommand(str, Bundle.EMPTY);
        dispatchSessionTaskWithSessionCommandInternal(sessionCommand, 0, new MediaSessionStub$$ExternalSyntheticLambda76(this, sessionCommand, bundle, 2), this.sessionCompat.getCurrentControllerInfo());
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onFastForward() {
        dispatchSessionTaskWithPlayerCommand(12, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 0), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        return this.sessionImpl.onMediaButtonEvent(new MediaSession$ControllerInfo(this.sessionCompat.getCurrentControllerInfo(), 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPause() {
        dispatchSessionTaskWithPlayerCommand(1, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 10), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPlay() {
        dispatchSessionTaskWithPlayerCommand(1, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 9), this.sessionCompat.getCurrentControllerInfo(), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        handleMediaRequest(createMediaItemForMediaRequest(str, null, null, bundle), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        handleMediaRequest(createMediaItemForMediaRequest(null, null, str, bundle), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        handleMediaRequest(createMediaItemForMediaRequest(null, uri, null, bundle), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPrepare() {
        dispatchSessionTaskWithPlayerCommand(2, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 4), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        handleMediaRequest(createMediaItemForMediaRequest(str, null, null, bundle), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        handleMediaRequest(createMediaItemForMediaRequest(null, null, str, bundle), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        handleMediaRequest(createMediaItemForMediaRequest(null, uri, null, bundle), false);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
        if (mediaDescriptionCompat == null) {
            return;
        }
        dispatchSessionTaskWithPlayerCommand(20, new MediaSessionStub$$ExternalSyntheticLambda1(this, 16, mediaDescriptionCompat), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onRewind() {
        dispatchSessionTaskWithPlayerCommand(11, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 3), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSeekTo(long j) {
        dispatchSessionTaskWithPlayerCommand(5, new MediaSessionLegacyStub$$ExternalSyntheticLambda4(this, j, 0), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSetPlaybackSpeed(float f) {
        if (f <= 0.0f) {
            return;
        }
        dispatchSessionTaskWithPlayerCommand(13, new MediaSessionLegacyStub$$ExternalSyntheticLambda8(this, f, 0), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSetRating(RatingCompat ratingCompat) {
        onSetRating$1(ratingCompat);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSetRating$1(RatingCompat ratingCompat) {
        Rating convertToRating = LegacyConversions.convertToRating(ratingCompat);
        if (convertToRating != null) {
            dispatchSessionTaskWithSessionCommandInternal(null, 40010, new MediaSessionStub$$ExternalSyntheticLambda1(this, 15, convertToRating), this.sessionCompat.getCurrentControllerInfo());
            return;
        }
        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + ratingCompat);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSetRepeatMode(int i) {
        dispatchSessionTaskWithPlayerCommand(15, new MediaSessionLegacyStub$$ExternalSyntheticLambda6(this, i, 1), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSetShuffleMode(int i) {
        dispatchSessionTaskWithPlayerCommand(14, new MediaSessionLegacyStub$$ExternalSyntheticLambda6(this, i, 0), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSkipToNext() {
        boolean isCommandAvailable = this.sessionImpl.playerWrapper.isCommandAvailable(9);
        ImageLoader$Builder imageLoader$Builder = this.sessionCompat;
        if (isCommandAvailable) {
            dispatchSessionTaskWithPlayerCommand(9, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 7), imageLoader$Builder.getCurrentControllerInfo(), true);
        } else {
            dispatchSessionTaskWithPlayerCommand(8, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 8), imageLoader$Builder.getCurrentControllerInfo(), true);
        }
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSkipToPrevious() {
        boolean isCommandAvailable = this.sessionImpl.playerWrapper.isCommandAvailable(7);
        ImageLoader$Builder imageLoader$Builder = this.sessionCompat;
        if (isCommandAvailable) {
            dispatchSessionTaskWithPlayerCommand(7, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 1), imageLoader$Builder.getCurrentControllerInfo(), true);
        } else {
            dispatchSessionTaskWithPlayerCommand(6, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 2), imageLoader$Builder.getCurrentControllerInfo(), true);
        }
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onSkipToQueueItem(long j) {
        if (j < 0) {
            return;
        }
        dispatchSessionTaskWithPlayerCommand(10, new MediaSessionLegacyStub$$ExternalSyntheticLambda4(this, j, 1), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onStop() {
        dispatchSessionTaskWithPlayerCommand(3, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(this, 5), this.sessionCompat.getCurrentControllerInfo(), true);
    }

    public final MediaSession$ControllerInfo tryGetController(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        MediaSession$ControllerInfo controller = this.connectedControllersManager.getController(remoteUserInfo);
        if (controller == null) {
            controller = new MediaSession$ControllerInfo(remoteUserInfo, 0, 0, this.sessionManager.isTrustedForMediaControl(remoteUserInfo), new ControllerLegacyCb(remoteUserInfo), Bundle.EMPTY);
            MediaSession$ConnectionResult onConnectOnHandler = this.sessionImpl.onConnectOnHandler(controller);
            this.connectedControllersManager.addController(remoteUserInfo, controller, onConnectOnHandler.availableSessionCommands, onConnectOnHandler.availablePlayerCommands);
        }
        DefaultDrmSession.ResponseHandler responseHandler = this.connectionTimeoutHandler;
        long j = this.connectionTimeoutMs;
        responseHandler.removeMessages(1001, controller);
        responseHandler.sendMessageDelayed(responseHandler.obtainMessage(1001, controller), j);
        return controller;
    }

    public final void updateLegacySessionPlaybackState(PlayerWrapper playerWrapper) {
        Util.postOrRun(this.sessionImpl.applicationHandler, new MediaSessionLegacyStub$$ExternalSyntheticLambda21(this, playerWrapper, 0));
    }

    public final class ControllerLegacyCbForBroadcast implements FutureCallback, MediaSession$ControllerCb {
        public long lastDurationMs;
        public String lastMediaId;
        public androidx.media3.common.MediaMetadata lastMediaMetadata;
        public Uri lastMediaUri;
        public final /* synthetic */ Object this$0;

        public ControllerLegacyCbForBroadcast(MediaSessionLegacyStub mediaSessionLegacyStub) {
            this.this$0 = mediaSessionLegacyStub;
            this.lastMediaMetadata = androidx.media3.common.MediaMetadata.EMPTY;
            this.lastMediaId = "";
            this.lastDurationMs = -9223372036854775807L;
        }

        public void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            if (mediaSessionLegacyStub.sessionImpl.playerWrapper.getDeviceInfo().playbackType == 0) {
                int legacyStreamType = LegacyConversions.getLegacyStreamType(audioAttributes);
                MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext;
                mediaSessionCompat$MediaSessionImplApi29.getClass();
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setLegacyStreamType(legacyStreamType);
                mediaSessionCompat$MediaSessionImplApi29.mSessionFwk.setPlaybackToLocal(builder.build());
            }
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public void onAvailableCommandsChangedFromPlayer(int i, Player.Commands commands) {
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
            MediaSessionLegacyStub.access$200(mediaSessionLegacyStub, playerWrapper);
            mediaSessionLegacyStub.updateLegacySessionPlaybackState(playerWrapper);
        }

        public void onDeviceInfoChanged() {
            int i;
            PlayerWrapper.AnonymousClass1 anonymousClass1;
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
            if (playerWrapper.getDeviceInfo().playbackType == 0) {
                anonymousClass1 = null;
            } else {
                Player.Commands availableCommands = playerWrapper.getAvailableCommands();
                if (availableCommands.flags.containsAny(26, 34)) {
                    i = availableCommands.flags.containsAny(25, 33) ? 2 : 1;
                } else {
                    i = 0;
                }
                Handler handler = new Handler(((Player) playerWrapper.window).getApplicationLooper());
                int deviceVolume = playerWrapper.isCommandAvailable(23) ? playerWrapper.getDeviceVolume() : 0;
                DeviceInfo deviceInfo = playerWrapper.getDeviceInfo();
                anonymousClass1 = playerWrapper.new AnonymousClass1(i, deviceInfo.maxVolume, deviceVolume, deviceInfo.routingControllerId, handler);
            }
            mediaSessionLegacyStub.volumeProviderCompat = anonymousClass1;
            ImageLoader$Builder imageLoader$Builder = mediaSessionLegacyStub.sessionCompat;
            if (anonymousClass1 != null) {
                MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
                mediaSessionCompat$MediaSessionImplApi29.getClass();
                mediaSessionCompat$MediaSessionImplApi29.mSessionFwk.setPlaybackToRemote(anonymousClass1.getVolumeProvider());
            } else {
                int legacyStreamType = LegacyConversions.getLegacyStreamType(playerWrapper.isCommandAvailable(21) ? playerWrapper.getAudioAttributes() : androidx.media3.common.AudioAttributes.DEFAULT);
                MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi292 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
                mediaSessionCompat$MediaSessionImplApi292.getClass();
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setLegacyStreamType(legacyStreamType);
                mediaSessionCompat$MediaSessionImplApi292.mSessionFwk.setPlaybackToLocal(builder.build());
            }
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public void onDisconnected() {
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public void onFailure(Throwable th) {
            if (this != ((MediaSessionLegacyStub) ((ControllerLegacyCbForBroadcast) this.this$0).this$0).pendingBitmapLoadCallback) {
                return;
            }
            androidx.media3.common.util.Log.w("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
        }

        public void onMediaItemTransition(MediaItem mediaItem) {
            updateMetadataIfChanged();
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            if (mediaItem == null) {
                ((MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext).mSessionFwk.setRatingType(0);
            } else {
                ImageLoader$Builder imageLoader$Builder = mediaSessionLegacyStub.sessionCompat;
                ((MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext).mSessionFwk.setRatingType(LegacyConversions.getRatingCompatStyle(mediaItem.mediaMetadata.userRating));
            }
            mediaSessionLegacyStub.updateLegacySessionPlaybackState(mediaSessionLegacyStub.sessionImpl.playerWrapper);
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public void onPeriodicSessionPositionInfoChanged(int i, SessionPositionInfo sessionPositionInfo, boolean z, boolean z2, int i2) {
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            mediaSessionLegacyStub.updateLegacySessionPlaybackState(mediaSessionLegacyStub.sessionImpl.playerWrapper);
        }

        public void onPlayerChanged(int i, PlayerWrapper playerWrapper) {
            onTimelineChanged(playerWrapper.getCurrentTimelineWithCommandCheck());
            onPlaylistMetadataChanged(playerWrapper.isCommandAvailable(18) ? playerWrapper.getPlaylistMetadata() : androidx.media3.common.MediaMetadata.EMPTY);
            playerWrapper.getMediaMetadataWithCommandCheck();
            updateMetadataIfChanged();
            onShuffleModeEnabledChanged(playerWrapper.getShuffleModeEnabled());
            onRepeatModeChanged(playerWrapper.getRepeatMode());
            playerWrapper.getDeviceInfo();
            onDeviceInfoChanged();
            MediaSessionLegacyStub.access$200((MediaSessionLegacyStub) this.this$0, playerWrapper);
            onMediaItemTransition(playerWrapper.getCurrentMediaItemWithCommandCheck());
        }

        public void onPlaylistMetadataChanged(androidx.media3.common.MediaMetadata mediaMetadata) {
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            CharSequence queueTitle = ((MediaControllerCompat$MediaControllerImplApi29) ((ConnectionPool) mediaSessionLegacyStub.sessionCompat.defaults).delegate).mControllerFwk.getQueueTitle();
            CharSequence charSequence = mediaMetadata.title;
            if (TextUtils.equals(queueTitle, charSequence)) {
                return;
            }
            PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
            if (!playerWrapper.availablePlayerCommands.contains(17) || !playerWrapper.getAvailableCommands().contains(17)) {
                charSequence = null;
            }
            ((MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext).mSessionFwk.setQueueTitle(charSequence);
        }

        public void onRepeatModeChanged(int i) {
            ImageLoader$Builder imageLoader$Builder = ((MediaSessionLegacyStub) this.this$0).sessionCompat;
            int i2 = LegacyConversions.$r8$clinit;
            int i3 = 0;
            if (i != 0) {
                if (i == 1) {
                    i3 = 1;
                } else if (i != 2) {
                    androidx.media3.common.util.Log.w("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    i3 = 2;
                }
            }
            MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
            if (mediaSessionCompat$MediaSessionImplApi29.mRepeatMode != i3) {
                mediaSessionCompat$MediaSessionImplApi29.mRepeatMode = i3;
                synchronized (mediaSessionCompat$MediaSessionImplApi29.mLock) {
                    for (int beginBroadcast = mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                        try {
                            ((IMediaControllerCallback) mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.getBroadcastItem(beginBroadcast)).onRepeatModeChanged(i3);
                        } catch (RemoteException unused) {
                        }
                    }
                    mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.finishBroadcast();
                }
            }
        }

        public void onShuffleModeEnabledChanged(boolean z) {
            ImageLoader$Builder imageLoader$Builder = ((MediaSessionLegacyStub) this.this$0).sessionCompat;
            int i = LegacyConversions.$r8$clinit;
            MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
            if (mediaSessionCompat$MediaSessionImplApi29.mShuffleMode != z) {
                mediaSessionCompat$MediaSessionImplApi29.mShuffleMode = z ? 1 : 0;
                synchronized (mediaSessionCompat$MediaSessionImplApi29.mLock) {
                    for (int beginBroadcast = mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                        try {
                            ((IMediaControllerCallback) mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.getBroadcastItem(beginBroadcast)).onShuffleModeChanged(z ? 1 : 0);
                        } catch (RemoteException unused) {
                        }
                    }
                    mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.finishBroadcast();
                }
            }
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public void onSuccess(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast = (ControllerLegacyCbForBroadcast) this.this$0;
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) controllerLegacyCbForBroadcast.this$0;
            if (this != mediaSessionLegacyStub.pendingBitmapLoadCallback) {
                return;
            }
            MediaSessionLegacyStub.access$1000(mediaSessionLegacyStub.sessionCompat, LegacyConversions.convertToMediaMetadataCompat(this.lastMediaMetadata, this.lastMediaId, this.lastMediaUri, this.lastDurationMs, bitmap));
            MediaLibrarySessionImpl mediaLibrarySessionImpl = ((MediaSessionLegacyStub) controllerLegacyCbForBroadcast.this$0).sessionImpl;
            Util.postOrRun(mediaLibrarySessionImpl.mainHandler, new MediaSessionImpl$$ExternalSyntheticLambda0(mediaLibrarySessionImpl, 1));
        }

        public void onTimelineChanged(Timeline timeline) {
            updateQueue(timeline);
            updateMetadataIfChanged();
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public void setCustomLayout(int i, List list) {
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            mediaSessionLegacyStub.updateLegacySessionPlaybackState(mediaSessionLegacyStub.sessionImpl.playerWrapper);
        }

        public void updateMetadataIfChanged() {
            Bitmap bitmap;
            MediaItem.LocalConfiguration localConfiguration;
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
            MediaItem currentMediaItemWithCommandCheck = playerWrapper.getCurrentMediaItemWithCommandCheck();
            androidx.media3.common.MediaMetadata mediaMetadataWithCommandCheck = playerWrapper.getMediaMetadataWithCommandCheck();
            long j = -9223372036854775807L;
            if ((!playerWrapper.isCommandAvailable(16) || !playerWrapper.isCurrentMediaItemLive()) && playerWrapper.isCommandAvailable(16)) {
                j = playerWrapper.getDuration();
            }
            long j2 = j;
            String str = currentMediaItemWithCommandCheck != null ? currentMediaItemWithCommandCheck.mediaId : "";
            Uri uri = (currentMediaItemWithCommandCheck == null || (localConfiguration = currentMediaItemWithCommandCheck.localConfiguration) == null) ? null : localConfiguration.uri;
            if (Objects.equals(this.lastMediaMetadata, mediaMetadataWithCommandCheck) && Objects.equals(this.lastMediaId, str) && Objects.equals(this.lastMediaUri, uri) && this.lastDurationMs == j2) {
                return;
            }
            this.lastMediaId = str;
            this.lastMediaUri = uri;
            this.lastMediaMetadata = mediaMetadataWithCommandCheck;
            this.lastDurationMs = j2;
            MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaSessionLegacyStub.sessionImpl;
            ListenableFuture loadBitmapFromMetadata = mediaLibrarySessionImpl.bitmapLoader.loadBitmapFromMetadata(mediaMetadataWithCommandCheck);
            if (loadBitmapFromMetadata != null) {
                mediaSessionLegacyStub.pendingBitmapLoadCallback = null;
                if (loadBitmapFromMetadata.isDone()) {
                    try {
                        bitmap = (Bitmap) Bitmaps.getDone(loadBitmapFromMetadata);
                    } catch (CancellationException | ExecutionException e) {
                        androidx.media3.common.util.Log.w("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                    }
                    MediaSessionLegacyStub.access$1000(mediaSessionLegacyStub.sessionCompat, LegacyConversions.convertToMediaMetadataCompat(mediaMetadataWithCommandCheck, str, uri, j2, bitmap));
                }
                ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast = new ControllerLegacyCbForBroadcast(this, mediaMetadataWithCommandCheck, str, uri, j2);
                mediaSessionLegacyStub.pendingBitmapLoadCallback = controllerLegacyCbForBroadcast;
                Handler handler = mediaLibrarySessionImpl.applicationHandler;
                Objects.requireNonNull(handler);
                loadBitmapFromMetadata.addListener(new zzi(loadBitmapFromMetadata, 1, controllerLegacyCbForBroadcast), new MediaNotificationManager$$ExternalSyntheticLambda0(handler, 1));
            }
            bitmap = null;
            MediaSessionLegacyStub.access$1000(mediaSessionLegacyStub.sessionCompat, LegacyConversions.convertToMediaMetadataCompat(mediaMetadataWithCommandCheck, str, uri, j2, bitmap));
        }

        public void updateQueue(Timeline timeline) {
            MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.this$0;
            PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
            if (!(playerWrapper.availablePlayerCommands.contains(17) && playerWrapper.getAvailableCommands().contains(17)) || timeline.isEmpty()) {
                MediaSessionLegacyStub.access$500(mediaSessionLegacyStub.sessionCompat, null);
                return;
            }
            int i = LegacyConversions.$r8$clinit;
            ArrayList arrayList = new ArrayList();
            Timeline.Window window = new Timeline.Window();
            for (int i2 = 0; i2 < timeline.getWindowCount(); i2++) {
                arrayList.add(timeline.getWindow(i2, window, 0L).mediaItem);
            }
            ArrayList arrayList2 = new ArrayList();
            MediaSessionStub$$ExternalSyntheticLambda3 mediaSessionStub$$ExternalSyntheticLambda3 = new MediaSessionStub$$ExternalSyntheticLambda3(this, new AtomicInteger(0), arrayList, arrayList2, 9);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((MediaItem) arrayList.get(i3)).mediaMetadata.artworkData;
                if (bArr == null) {
                    arrayList2.add(null);
                    mediaSessionStub$$ExternalSyntheticLambda3.run();
                } else {
                    MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaSessionLegacyStub.sessionImpl;
                    ListenableFuture decodeBitmap = mediaLibrarySessionImpl.bitmapLoader.decodeBitmap(bArr);
                    arrayList2.add(decodeBitmap);
                    Handler handler = mediaLibrarySessionImpl.applicationHandler;
                    Objects.requireNonNull(handler);
                    decodeBitmap.addListener(mediaSessionStub$$ExternalSyntheticLambda3, new MediaNotificationManager$$ExternalSyntheticLambda0(handler, 1));
                }
            }
        }

        public ControllerLegacyCbForBroadcast(ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast, androidx.media3.common.MediaMetadata mediaMetadata, String str, Uri uri, long j) {
            this.this$0 = controllerLegacyCbForBroadcast;
            this.lastMediaMetadata = mediaMetadata;
            this.lastMediaId = str;
            this.lastMediaUri = uri;
            this.lastDurationMs = j;
        }
    }

    @Override // androidx.media3.session.legacy.MediaSessionCompat$Callback
    public final void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
        if (mediaDescriptionCompat != null) {
            if (i == -1 || i >= 0) {
                dispatchSessionTaskWithPlayerCommand(20, new MediaNotificationManager$$ExternalSyntheticLambda1(this, mediaDescriptionCompat, i), this.sessionCompat.getCurrentControllerInfo(), false);
            }
        }
    }
}
