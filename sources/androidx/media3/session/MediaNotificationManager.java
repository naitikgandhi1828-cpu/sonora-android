package androidx.media3.session;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import coil.memory.RealWeakMemoryCache;
import coil.util.Bitmaps;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.audio.PlaybackService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class MediaNotificationManager {
    public final RealWeakMemoryCache actionFactory;
    public ViewModelProvider mediaNotification;
    public final DefaultMediaNotificationProvider mediaNotificationProvider;
    public final PlaybackService mediaSessionService;
    public final NotificationManagerCompat notificationManagerCompat;
    public final Intent startSelfIntent;
    public int totalNotificationCount;
    public final MediaNotificationManager$$ExternalSyntheticLambda0 mainExecutor = new MediaNotificationManager$$ExternalSyntheticLambda0(new Handler(Looper.getMainLooper()), 0);
    public final HashMap controllerMap = new HashMap();
    public boolean startedInForeground = false;

    public final class MediaControllerListener implements Player.Listener {
        public final PlaybackService mediaSessionService;
        public final MediaLibraryService$MediaLibrarySession session;

        public MediaControllerListener(PlaybackService playbackService, MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession) {
            this.mediaSessionService = playbackService;
            this.session = mediaLibraryService$MediaLibrarySession;
        }

        public static ImmediateFuture onSetCustomLayout() {
            return new ImmediateFuture(new SessionResult(-6));
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onEvents(Player.Events events) {
            if (events.flags.containsAny(4, 5, 14, 0)) {
                this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
            }
        }

        public final void onMediaButtonPreferencesChanged() {
            this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
        }
    }

    public MediaNotificationManager(PlaybackService playbackService, DefaultMediaNotificationProvider defaultMediaNotificationProvider, RealWeakMemoryCache realWeakMemoryCache) {
        this.mediaSessionService = playbackService;
        this.mediaNotificationProvider = defaultMediaNotificationProvider;
        this.actionFactory = realWeakMemoryCache;
        this.notificationManagerCompat = new NotificationManagerCompat(playbackService);
        this.startSelfIntent = new Intent(playbackService, playbackService.getClass());
    }

    public final MediaController getConnectedControllerForSession(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession) {
        ListenableFuture listenableFuture = (ListenableFuture) this.controllerMap.get(mediaLibraryService$MediaLibrarySession);
        if (listenableFuture == null || !listenableFuture.isDone()) {
            return null;
        }
        try {
            return (MediaController) Bitmaps.getDone(listenableFuture);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public final void maybeStopForegroundService(boolean z) {
        PlaybackService playbackService = this.mediaSessionService;
        ArrayList sessions = playbackService.getSessions();
        for (int i = 0; i < sessions.size(); i++) {
            if (shouldRunInForeground((MediaLibraryService$MediaLibrarySession) sessions.get(i), false)) {
                return;
            }
        }
        if (Util.SDK_INT >= 24) {
            playbackService.stopForeground(z ? 1 : 2);
        } else {
            playbackService.stopForeground(z);
        }
        this.startedInForeground = false;
        if (!z || this.mediaNotification == null) {
            return;
        }
        this.notificationManagerCompat.mNotificationManager.cancel(null, 1001);
        this.totalNotificationCount++;
        this.mediaNotification = null;
    }

    public final boolean shouldRunInForeground(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, boolean z) {
        MediaController connectedControllerForSession = getConnectedControllerForSession(mediaLibraryService$MediaLibrarySession);
        return connectedControllerForSession != null && (connectedControllerForSession.getPlayWhenReady() || z) && (connectedControllerForSession.getPlaybackState() == 3 || connectedControllerForSession.getPlaybackState() == 2);
    }

    public final void updateNotificationInternal(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, ViewModelProvider viewModelProvider, boolean z) {
        ((Notification) viewModelProvider.impl).extras.putParcelable("android.mediaSession", (MediaSession.Token) ((MediaSessionCompat$MediaSessionImplApi29) mediaLibraryService$MediaLibrarySession.impl.sessionLegacyStub.sessionCompat.applicationContext).mToken.mInner);
        this.mediaNotification = viewModelProvider;
        Notification notification = (Notification) viewModelProvider.impl;
        if (z) {
            Intent intent = this.startSelfIntent;
            PlaybackService playbackService = this.mediaSessionService;
            playbackService.startForegroundService(intent);
            if (Util.SDK_INT >= 29) {
                try {
                    playbackService.startForeground(1001, notification, 2);
                } catch (RuntimeException e) {
                    Log.e("Util", "The service must be declared with a foregroundServiceType that includes mediaPlayback");
                    throw e;
                }
            } else {
                playbackService.startForeground(1001, notification);
            }
            this.startedInForeground = true;
            return;
        }
        NotificationManagerCompat notificationManagerCompat = this.notificationManagerCompat;
        notificationManagerCompat.getClass();
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = notificationManagerCompat.mNotificationManager;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, 1001, notification);
        } else {
            NotificationManagerCompat.NotifyTask notifyTask = new NotificationManagerCompat.NotifyTask(notificationManagerCompat.mContext.getPackageName(), notification);
            synchronized (NotificationManagerCompat.sLock) {
                try {
                    if (NotificationManagerCompat.sSideChannelManager == null) {
                        NotificationManagerCompat.sSideChannelManager = new NotificationManagerCompat.SideChannelManager(notificationManagerCompat.mContext.getApplicationContext());
                    }
                    NotificationManagerCompat.sSideChannelManager.mHandler.obtainMessage(0, notifyTask).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            notificationManager.cancel(null, 1001);
        }
        maybeStopForegroundService(false);
    }
}
