package com.sonora.player.audio;

import android.app.Application;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.session.MediaSessionManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.datasource.DataSourceBitmapLoader;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.IMediaController;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaLibraryServiceLegacyStub;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaLibrarySessionImpl$$ExternalSyntheticLambda4;
import androidx.media3.session.MediaNotificationManager;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda1;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda2;
import androidx.media3.session.MediaSession$Api31$$ExternalSyntheticApiModelOutline0;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionService$MediaSessionServiceStub;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda3;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import coil.memory.RealStrongMemoryCache;
import coil.memory.RealWeakMemoryCache;
import coil.request.RequestService;
import coil.util.Bitmaps;
import coil.util.Lifecycles;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.App;
import com.sonora.player.MainActivity;
import com.sonora.player.R;
import com.sonora.player.auto.AutoLibrary;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import com.sonora.player.settings.AppSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class PlaybackService extends Service {
    public static volatile boolean isRunning;
    public RealWeakMemoryCache actionFactory;
    public AutoLibrary auto;
    public long holdForegroundUntil;
    public MediaNotificationManager mediaNotificationManager;
    public DefaultMediaNotificationProvider mediaNotificationProvider;
    public ContextScope scope;
    public MediaLibraryService$MediaLibrarySession session;
    public MediaSessionService$MediaSessionServiceStub stub;
    public boolean wasPlaying;
    public final Object lock = new Object();
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    public final ArrayMap sessions = new ArrayMap(0);
    public final Handler handler = new Handler(Looper.getMainLooper());
    public final PlaybackService$$ExternalSyntheticLambda0 releaseForeground = new PlaybackService$$ExternalSyntheticLambda0(this, 2);

    /* renamed from: $r8$lambda$GOet3wbTn-e_oASr-vrvYwTw_4k, reason: not valid java name */
    public static void m677$r8$lambda$GOet3wbTne_oASrvrvYwTw_4k(PlaybackService playbackService) {
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = playbackService.session;
        if (mediaLibraryService$MediaLibrarySession == null || App.getPlayer().getPlayingState()) {
            return;
        }
        playbackService.holdForegroundUntil = 0L;
        try {
            playbackService.onUpdateNotification$androidx$media3$session$MediaLibraryService(mediaLibraryService$MediaLibrarySession, false);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static final void access$notifyListsChanged(PlaybackService playbackService, List list) {
        AutoLibrary autoLibrary;
        int i;
        int size;
        MediaLibrarySessionImpl mediaLibrarySessionImpl;
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = playbackService.session;
        if (mediaLibraryService$MediaLibrarySession == null || (autoLibrary = playbackService.auto) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String parentId = (String) it.next();
            try {
                Intrinsics.checkNotNullParameter(parentId, "parentId");
                List children = autoLibrary.children(parentId);
                size = children != null ? children.size() : 0;
                Log.checkArgument(size >= 0);
                mediaLibrarySessionImpl = mediaLibraryService$MediaLibrarySession.impl;
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            if (TextUtils.isEmpty(parentId)) {
                throw new IllegalArgumentException();
            }
            ArrayList connectedControllers = mediaLibrarySessionImpl.instance.impl.getConnectedControllers();
            for (i = 0; i < connectedControllers.size(); i++) {
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) connectedControllers.get(i);
                if (!mediaLibrarySessionImpl.isMediaNotificationControllerConnected || !mediaLibrarySessionImpl.isMediaNotificationController(mediaSession$ControllerInfo) || (mediaSession$ControllerInfo = mediaLibrarySessionImpl.getSystemUiControllerInfo()) != null) {
                    mediaLibrarySessionImpl.dispatchRemoteControllerTaskWithoutReturn(mediaSession$ControllerInfo, new MediaLibrarySessionImpl$$ExternalSyntheticLambda4(mediaLibrarySessionImpl, parentId, size, null));
                }
            }
        }
    }

    public final void addSession(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession) {
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession2;
        Log.checkNotNull(mediaLibraryService$MediaLibrarySession, "session must not be null");
        boolean z = true;
        Log.checkArgument("session is already released", !mediaLibraryService$MediaLibrarySession.impl.isReleased());
        synchronized (this.lock) {
            mediaLibraryService$MediaLibrarySession2 = (MediaLibraryService$MediaLibrarySession) this.sessions.get(mediaLibraryService$MediaLibrarySession.impl.sessionId);
            if (mediaLibraryService$MediaLibrarySession2 != null && mediaLibraryService$MediaLibrarySession2 != mediaLibraryService$MediaLibrarySession) {
                z = false;
            }
            Log.checkArgument("Session ID should be unique", z);
            this.sessions.put(mediaLibraryService$MediaLibrarySession.impl.sessionId, mediaLibraryService$MediaLibrarySession);
        }
        if (mediaLibraryService$MediaLibrarySession2 == null) {
            Util.postOrRun(this.mainHandler, new Util$$ExternalSyntheticLambda3(this, getMediaNotificationManager(), mediaLibraryService$MediaLibrarySession, 13));
        }
    }

    public final RealWeakMemoryCache getActionFactory() {
        RealWeakMemoryCache realWeakMemoryCache;
        synchronized (this.lock) {
            try {
                if (this.actionFactory == null) {
                    this.actionFactory = new RealWeakMemoryCache(6, this);
                }
                realWeakMemoryCache = this.actionFactory;
            } catch (Throwable th) {
                throw th;
            }
        }
        return realWeakMemoryCache;
    }

    public final MediaNotificationManager getMediaNotificationManager() {
        MediaNotificationManager mediaNotificationManager;
        synchronized (this.lock) {
            try {
                if (this.mediaNotificationManager == null) {
                    if (this.mediaNotificationProvider == null) {
                        DefaultBandwidthMeter.Builder builder = new DefaultBandwidthMeter.Builder(getApplicationContext(), 1);
                        Log.checkState(!builder.resetOnNetworkTypeChange);
                        DefaultMediaNotificationProvider defaultMediaNotificationProvider = new DefaultMediaNotificationProvider(builder);
                        builder.resetOnNetworkTypeChange = true;
                        this.mediaNotificationProvider = defaultMediaNotificationProvider;
                    }
                    this.mediaNotificationManager = new MediaNotificationManager(this, this.mediaNotificationProvider, getActionFactory());
                }
                mediaNotificationManager = this.mediaNotificationManager;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaNotificationManager;
    }

    public final ArrayList getSessions() {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList(this.sessions.values());
        }
        return arrayList;
    }

    public final boolean isSessionAdded(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession) {
        boolean containsKey;
        synchronized (this.lock) {
            containsKey = this.sessions.containsKey(mediaLibraryService$MediaLibrarySession.impl.sessionId);
        }
        return containsKey;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        MediaSessionService$MediaSessionServiceStub mediaSessionService$MediaSessionServiceStub;
        if (intent == null) {
            return null;
        }
        if (!"androidx.media3.session.MediaLibraryService".equals(intent.getAction())) {
            return onBind$androidx$media3$session$MediaSessionService(intent);
        }
        synchronized (this.lock) {
            mediaSessionService$MediaSessionServiceStub = this.stub;
            Log.checkStateNotNull(mediaSessionService$MediaSessionServiceStub);
        }
        return mediaSessionService$MediaSessionServiceStub;
    }

    public final IBinder onBind$androidx$media3$session$MediaSessionService(Intent intent) {
        String action;
        MediaSessionService$MediaSessionServiceStub mediaSessionService$MediaSessionServiceStub;
        MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            synchronized (this.lock) {
                mediaSessionService$MediaSessionServiceStub = this.stub;
                Log.checkStateNotNull(mediaSessionService$MediaSessionServiceStub);
            }
            return mediaSessionService$MediaSessionServiceStub;
        }
        if (!action.equals("android.media.browse.MediaBrowserService")) {
            return null;
        }
        if (TextUtils.isEmpty("android.media.session.MediaController")) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        new MediaSessionManager.RemoteUserInfo("android.media.session.MediaController", -1, -1);
        Bundle bundle = Bundle.EMPTY;
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = this.session;
        if (mediaLibraryService$MediaLibrarySession == null) {
            return null;
        }
        addSession(mediaLibraryService$MediaLibrarySession);
        MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaLibraryService$MediaLibrarySession.impl;
        synchronized (mediaLibrarySessionImpl.lock) {
            try {
                if (mediaLibrarySessionImpl.browserServiceLegacyStub == null) {
                    MediaSessionCompat$Token mediaSessionCompat$Token = ((MediaSessionCompat$MediaSessionImplApi29) mediaLibrarySessionImpl.instance$1.impl.sessionLegacyStub.sessionCompat.applicationContext).mToken;
                    MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub2 = new MediaLibraryServiceLegacyStub(mediaLibrarySessionImpl);
                    mediaLibraryServiceLegacyStub2.initialize(mediaSessionCompat$Token);
                    mediaLibrarySessionImpl.browserServiceLegacyStub = mediaLibraryServiceLegacyStub2;
                }
                mediaLibraryServiceLegacyStub = mediaLibrarySessionImpl.browserServiceLegacyStub;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaLibraryServiceLegacyStub.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // android.app.Service
    public final void onCreate() {
        boolean isActivity;
        onCreate$androidx$media3$session$MediaLibraryService();
        Application application = App.context;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
        App.start(application2);
        isRunning = true;
        PlayerController player = App.getPlayer();
        AppSettings settings = App.getSettings();
        DefaultBandwidthMeter.Builder builder = new DefaultBandwidthMeter.Builder(this, 1);
        builder.clock = "playback";
        builder.slidingWindowMaxWeight = R.string.playback_channel_name;
        Log.checkState(!builder.resetOnNetworkTypeChange);
        DefaultMediaNotificationProvider defaultMediaNotificationProvider = new DefaultMediaNotificationProvider(builder);
        builder.resetOnNetworkTypeChange = true;
        defaultMediaNotificationProvider.smallIconResourceId = R.drawable.playback_ic_notification;
        synchronized (this.lock) {
            this.mediaNotificationProvider = defaultMediaNotificationProvider;
        }
        this.auto = new AutoLibrary(App.getLibrary(), App.getArtwork(), player.items);
        SessionPlayer sessionPlayer = player.sessionPlayer;
        RequestService requestService = new RequestService(this);
        sessionPlayer.getClass();
        Log.checkArgument(((Player) sessionPlayer.window).canAdvertiseSession());
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        ImmutableList copyOf = ImmutableList.copyOf((Collection) NowPlayingCenter.buttons(settings));
        Intent addFlags = new Intent(this, (Class<?>) MainActivity.class).addFlags(805306368);
        Intrinsics.checkNotNullExpressionValue(addFlags, "addFlags(...)");
        PendingIntent activity = PendingIntent.getActivity(this, 0, addFlags, 201326592);
        if (Util.SDK_INT >= 31) {
            isActivity = activity.isActivity();
            Log.checkArgument(isActivity);
        }
        activity.getClass();
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = new MediaLibraryService$MediaLibrarySession(this, sessionPlayer, activity, copyOf, regularImmutableList, regularImmutableList, requestService, bundle, bundle2, new RealStrongMemoryCache(new DataSourceBitmapLoader(this)));
        this.session = mediaLibraryService$MediaLibrarySession;
        addSession(mediaLibraryService$MediaLibrarySession);
        SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        ContextScope CoroutineScope = JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate));
        this.scope = CoroutineScope;
        JobKt.launch$default(CoroutineScope, null, null, new PlaybackService$onCreate$1(settings, this, null), 3);
        JobKt.launch$default(CoroutineScope, null, null, new PlaybackService$onCreate$2(this, null), 3);
        JobKt.launch$default(CoroutineScope, null, null, new PlaybackService$onCreate$3(player, this, null), 3);
    }

    public final void onCreate$androidx$media3$session$MediaLibraryService() {
        super.onCreate();
        synchronized (this.lock) {
            this.stub = new MediaSessionService$MediaSessionServiceStub(this);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        isRunning = false;
        this.handler.removeCallbacksAndMessages(null);
        ContextScope contextScope = this.scope;
        if (contextScope != null) {
            JobKt.cancel(contextScope, null);
        }
        this.scope = null;
        try {
            App.getPlayer().persistNow();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = this.session;
        if (mediaLibraryService$MediaLibrarySession != null) {
            try {
                synchronized (MediaLibraryService$MediaLibrarySession.STATIC_LOCK) {
                    MediaLibraryService$MediaLibrarySession.SESSION_ID_TO_SESSION_MAP.remove(mediaLibraryService$MediaLibrarySession.impl.sessionId);
                }
                mediaLibraryService$MediaLibrarySession.impl.release();
            } catch (Exception unused) {
            }
        }
        this.session = null;
        onDestroy$androidx$media3$session$MediaLibraryService();
    }

    public final void onDestroy$androidx$media3$session$MediaLibraryService() {
        super.onDestroy();
        synchronized (this.lock) {
            try {
                MediaSessionService$MediaSessionServiceStub mediaSessionService$MediaSessionServiceStub = this.stub;
                if (mediaSessionService$MediaSessionServiceStub != null) {
                    mediaSessionService$MediaSessionServiceStub.serviceReference.clear();
                    mediaSessionService$MediaSessionServiceStub.handler.removeCallbacksAndMessages(null);
                    Iterator it = mediaSessionService$MediaSessionServiceStub.pendingControllers.iterator();
                    while (it.hasNext()) {
                        try {
                            ((IMediaController) it.next()).onDisconnected();
                        } catch (RemoteException unused) {
                        }
                    }
                    this.stub = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        onStartCommand$androidx$media3$session$MediaLibraryService(intent, i, i2);
        if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.MEDIA_BUTTON")) {
            return 1;
        }
        this.handler.postDelayed(new PlaybackService$$ExternalSyntheticLambda0(this, 0), 1500L);
        return 1;
    }

    public final int onStartCommand$androidx$media3$session$MediaLibraryService(Intent intent, int i, int i2) {
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession;
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession2;
        if (intent == null) {
            return 1;
        }
        RealWeakMemoryCache actionFactory = getActionFactory();
        Uri data = intent.getData();
        if (data != null) {
            synchronized (MediaLibraryService$MediaLibrarySession.STATIC_LOCK) {
                try {
                    Iterator it = MediaLibraryService$MediaLibrarySession.SESSION_ID_TO_SESSION_MAP.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            mediaLibraryService$MediaLibrarySession2 = null;
                            break;
                        }
                        mediaLibraryService$MediaLibrarySession2 = (MediaLibraryService$MediaLibrarySession) it.next();
                        Uri uri = mediaLibraryService$MediaLibrarySession2.impl.sessionUri;
                        int i3 = Util.SDK_INT;
                        if (Objects.equals(uri, data)) {
                        }
                    }
                } finally {
                }
            }
            mediaLibraryService$MediaLibrarySession = mediaLibraryService$MediaLibrarySession2;
        } else {
            mediaLibraryService$MediaLibrarySession = null;
        }
        actionFactory.getClass();
        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
            if (mediaLibraryService$MediaLibrarySession == null) {
                if (TextUtils.isEmpty("android.media.session.MediaController")) {
                    throw new IllegalArgumentException("packageName should be nonempty");
                }
                new MediaSessionManager.RemoteUserInfo("android.media.session.MediaController", -1, -1);
                Bundle bundle = Bundle.EMPTY;
                mediaLibraryService$MediaLibrarySession = this.session;
                if (mediaLibraryService$MediaLibrarySession == null) {
                    return 1;
                }
                addSession(mediaLibraryService$MediaLibrarySession);
            }
            MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaLibraryService$MediaLibrarySession.impl;
            mediaLibrarySessionImpl.applicationHandler.post(new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrarySessionImpl, 21, intent));
        } else if (mediaLibraryService$MediaLibrarySession != null && "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION") : null;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return 1;
            }
            Bundle extras2 = intent.getExtras();
            Object obj2 = extras2 != null ? extras2.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
            Bundle bundle2 = obj2 instanceof Bundle ? (Bundle) obj2 : Bundle.EMPTY;
            MediaNotificationManager mediaNotificationManager = getMediaNotificationManager();
            MediaController connectedControllerForSession = mediaNotificationManager.getConnectedControllerForSession(mediaLibraryService$MediaLibrarySession);
            if (connectedControllerForSession != null) {
                Util.postOrRun(new Handler(mediaLibraryService$MediaLibrarySession.getPlayer().getApplicationLooper()), new MediaSessionStub$$ExternalSyntheticLambda3(mediaNotificationManager, mediaLibraryService$MediaLibrarySession, str, bundle2, connectedControllerForSession));
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        PlayerController player = App.getPlayer();
        player.persistNow();
        if (player.getPlayingState()) {
            return;
        }
        this.holdForegroundUntil = 0L;
        this.handler.removeCallbacks(this.releaseForeground);
        ArrayList sessions = getSessions();
        for (int i = 0; i < sessions.size(); i++) {
            ((MediaLibraryService$MediaLibrarySession) sessions.get(i)).getPlayer().setPlayWhenReady(false);
        }
        stopSelf();
    }

    public final void onUpdateNotification(MediaLibraryService$MediaLibrarySession session, boolean z) {
        Intrinsics.checkNotNullParameter(session, "session");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.handler;
        PlaybackService$$ExternalSyntheticLambda0 playbackService$$ExternalSyntheticLambda0 = this.releaseForeground;
        if (z) {
            this.wasPlaying = true;
            handler.removeCallbacks(playbackService$$ExternalSyntheticLambda0);
        } else if (this.wasPlaying) {
            this.wasPlaying = false;
            this.holdForegroundUntil = elapsedRealtime + 600000;
            handler.removeCallbacks(playbackService$$ExternalSyntheticLambda0);
            handler.postDelayed(playbackService$$ExternalSyntheticLambda0, 600000L);
        }
        onUpdateNotification$androidx$media3$session$MediaLibraryService(session, z || (!z && (elapsedRealtime > this.holdForegroundUntil ? 1 : (elapsedRealtime == this.holdForegroundUntil ? 0 : -1)) < 0 && getMediaNotificationManager().startedInForeground));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onUpdateNotification$androidx$media3$session$MediaLibraryService(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, boolean z) {
        MediaController connectedControllerForSession;
        MediaController mediaController;
        RegularImmutableList regularImmutableList;
        MediaNotificationManager mediaNotificationManager = getMediaNotificationManager();
        if (!mediaNotificationManager.mediaSessionService.isSessionAdded(mediaLibraryService$MediaLibrarySession) || (connectedControllerForSession = mediaNotificationManager.getConnectedControllerForSession(mediaLibraryService$MediaLibrarySession)) == null || connectedControllerForSession.getCurrentTimeline().isEmpty() || connectedControllerForSession.getPlaybackState() == 1) {
            mediaNotificationManager.maybeStopForegroundService(true);
            return;
        }
        int i = mediaNotificationManager.totalNotificationCount + 1;
        mediaNotificationManager.totalNotificationCount = i;
        ListenableFuture listenableFuture = (ListenableFuture) mediaNotificationManager.controllerMap.get(mediaLibraryService$MediaLibrarySession);
        if (listenableFuture != null && listenableFuture.isDone()) {
            try {
                mediaController = (MediaController) Bitmaps.getDone(listenableFuture);
            } catch (ExecutionException unused) {
            }
            if (mediaController == null) {
                mediaController.verifyApplicationThread$2();
                MediaControllerImplBase mediaControllerImplBase = mediaController.impl;
                if (mediaControllerImplBase.isConnected()) {
                    regularImmutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
                } else {
                    ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                    regularImmutableList = RegularImmutableList.EMPTY;
                }
            } else {
                ImmutableList.Itr itr2 = ImmutableList.EMPTY_ITR;
                regularImmutableList = RegularImmutableList.EMPTY;
            }
            Util.postOrRun(new Handler(mediaLibraryService$MediaLibrarySession.getPlayer().getApplicationLooper()), new MediaNotificationManager$$ExternalSyntheticLambda2(mediaNotificationManager, mediaLibraryService$MediaLibrarySession, regularImmutableList, new MediaNotificationManager$$ExternalSyntheticLambda1(mediaNotificationManager, i, mediaLibraryService$MediaLibrarySession, 0), z, 0));
        }
        mediaController = null;
        if (mediaController == null) {
        }
        Util.postOrRun(new Handler(mediaLibraryService$MediaLibrarySession.getPlayer().getApplicationLooper()), new MediaNotificationManager$$ExternalSyntheticLambda2(mediaNotificationManager, mediaLibraryService$MediaLibrarySession, regularImmutableList, new MediaNotificationManager$$ExternalSyntheticLambda1(mediaNotificationManager, i, mediaLibraryService$MediaLibrarySession, 0), z, 0));
    }

    public final boolean onUpdateNotificationInternal(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, boolean z) {
        try {
            onUpdateNotification(mediaLibraryService$MediaLibrarySession, getMediaNotificationManager().shouldRunInForeground(mediaLibraryService$MediaLibrarySession, z));
            return true;
        } catch (IllegalStateException e) {
            if (Util.SDK_INT < 31 || !MediaSession$Api31$$ExternalSyntheticApiModelOutline0.m638m(e)) {
                throw e;
            }
            Log.e("MSessionService", "Failed to start foreground", e);
            this.mainHandler.post(new PlaybackService$$ExternalSyntheticLambda0(this, 1));
            return false;
        }
    }

    public final void removeSession(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession) {
        Log.checkNotNull(mediaLibraryService$MediaLibrarySession, "session must not be null");
        synchronized (this.lock) {
            Log.checkArgument("session not found", this.sessions.containsKey(mediaLibraryService$MediaLibrarySession.impl.sessionId));
            this.sessions.remove(mediaLibraryService$MediaLibrarySession.impl.sessionId);
        }
        Util.postOrRun(this.mainHandler, new MediaLibrary$$ExternalSyntheticLambda5(getMediaNotificationManager(), 22, mediaLibraryService$MediaLibrarySession));
    }
}
