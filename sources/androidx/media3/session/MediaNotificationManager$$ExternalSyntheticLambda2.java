package androidx.media3.session;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat$Action;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.graphics.drawable.IconCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.CommandButton;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.legacy.MediaSessionManager;
import coil.memory.RealWeakMemoryCache;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.zzi;
import com.google.android.gms.tasks.zzr;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.R;
import com.sonora.player.audio.PlaybackService;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaNotificationManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ boolean f$4;

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda2(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
        this.f$4 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03f9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int[] iArr;
        DefaultMediaNotificationProvider defaultMediaNotificationProvider;
        boolean z;
        MediaNotificationManager$$ExternalSyntheticLambda1 mediaNotificationManager$$ExternalSyntheticLambda1;
        DefaultMediaNotificationProvider defaultMediaNotificationProvider2;
        Player player;
        MediaStyleNotificationHelper$MediaStyle mediaStyleNotificationHelper$MediaStyle;
        int[] iArr2;
        int[] iArr3;
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaNotificationManager mediaNotificationManager = (MediaNotificationManager) this.f$0;
                MediaNotificationManager$$ExternalSyntheticLambda1 mediaNotificationManager$$ExternalSyntheticLambda12 = (MediaNotificationManager$$ExternalSyntheticLambda1) this.f$3;
                DefaultMediaNotificationProvider defaultMediaNotificationProvider3 = mediaNotificationManager.mediaNotificationProvider;
                MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession2 = (MediaLibraryService$MediaLibrarySession) this.f$1;
                ImmutableList immutableList = (ImmutableList) this.f$2;
                RealWeakMemoryCache realWeakMemoryCache = mediaNotificationManager.actionFactory;
                defaultMediaNotificationProvider3.getClass();
                int i = Util.SDK_INT;
                String str = (String) defaultMediaNotificationProvider3.channelId;
                Context context = (Context) defaultMediaNotificationProvider3.context;
                if (i >= 26) {
                    NotificationManager notificationManager = (NotificationManager) defaultMediaNotificationProvider3.notificationManager;
                    if (notificationManager.getNotificationChannel(str) == null) {
                        NotificationChannel notificationChannel = new NotificationChannel(str, context.getString(defaultMediaNotificationProvider3.channelNameResourceId), 2);
                        if (i <= 27) {
                            notificationChannel.setShowBadge(false);
                        }
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                }
                ImmutableList.Builder builder = new ImmutableList.Builder();
                for (int i2 = 0; i2 < immutableList.size(); i2++) {
                    CommandButton commandButton = (CommandButton) immutableList.get(i2);
                    SessionCommand sessionCommand = commandButton.sessionCommand;
                    if (sessionCommand != null && sessionCommand.commandCode == 0 && commandButton.isEnabled) {
                        builder.add$1(immutableList.get(i2));
                    }
                }
                Player player2 = mediaLibraryService$MediaLibrarySession2.getPlayer();
                NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(context, str);
                MediaStyleNotificationHelper$MediaStyle mediaStyleNotificationHelper$MediaStyle2 = new MediaStyleNotificationHelper$MediaStyle(mediaLibraryService$MediaLibrarySession2);
                Player.Commands availableCommands = player2.getAvailableCommands();
                RegularImmutableList build = builder.build();
                boolean shouldShowPlayButton = Util.shouldShowPlayButton(player2, mediaLibraryService$MediaLibrarySession2.impl.playIfSuppressed);
                ImmutableList.Builder builder2 = new ImmutableList.Builder();
                if (availableCommands.containsAny(7, 6)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                    CommandButton.Builder builder3 = new CommandButton.Builder(57413);
                    builder3.setPlayerCommand(6);
                    builder3.setDisplayName(context.getString(R.string.media3_controls_seek_to_previous_description));
                    builder3.setExtras(bundle);
                    builder2.add$1((Object) builder3.build());
                }
                if (availableCommands.contains(1)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                    if (shouldShowPlayButton) {
                        CommandButton.Builder builder4 = new CommandButton.Builder(57399);
                        builder4.setPlayerCommand(1);
                        builder4.setExtras(bundle2);
                        builder4.setDisplayName(context.getString(R.string.media3_controls_play_description));
                        builder2.add$1((Object) builder4.build());
                    } else {
                        CommandButton.Builder builder5 = new CommandButton.Builder(57396);
                        builder5.setPlayerCommand(1);
                        builder5.setExtras(bundle2);
                        builder5.setDisplayName(context.getString(R.string.media3_controls_pause_description));
                        builder2.add$1((Object) builder5.build());
                    }
                }
                if (availableCommands.containsAny(9, 8)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                    CommandButton.Builder builder6 = new CommandButton.Builder(57412);
                    builder6.setPlayerCommand(8);
                    builder6.setExtras(bundle3);
                    builder6.setDisplayName(context.getString(R.string.media3_controls_seek_to_next_description));
                    builder2.add$1((Object) builder6.build());
                }
                for (int i3 = 0; i3 < build.size(); i3++) {
                    CommandButton commandButton2 = (CommandButton) build.get(i3);
                    SessionCommand sessionCommand2 = commandButton2.sessionCommand;
                    if (sessionCommand2 != null && sessionCommand2.commandCode == 0) {
                        builder2.add$1((Object) commandButton2);
                    }
                }
                RegularImmutableList build2 = builder2.build();
                int[] iArr4 = new int[3];
                int[] iArr5 = new int[3];
                Arrays.fill(iArr4, -1);
                Arrays.fill(iArr5, -1);
                int i4 = 0;
                int i5 = 0;
                while (i5 < build2.size()) {
                    CommandButton commandButton3 = (CommandButton) build2.get(i5);
                    SessionCommand sessionCommand3 = commandButton3.sessionCommand;
                    RegularImmutableList regularImmutableList = build2;
                    int i6 = commandButton3.playerCommand;
                    if (sessionCommand3 != null) {
                        realWeakMemoryCache.getClass();
                        SessionCommand sessionCommand4 = commandButton3.sessionCommand;
                        mediaNotificationManager$$ExternalSyntheticLambda1 = mediaNotificationManager$$ExternalSyntheticLambda12;
                        Log.checkArgument(sessionCommand4 != null && sessionCommand4.commandCode == 0);
                        sessionCommand4.getClass();
                        defaultMediaNotificationProvider2 = defaultMediaNotificationProvider3;
                        PlaybackService playbackService = (PlaybackService) realWeakMemoryCache.cache;
                        player = player2;
                        IconCompat createWithResource = IconCompat.createWithResource(playbackService, commandButton3.iconResId);
                        mediaStyleNotificationHelper$MediaStyle = mediaStyleNotificationHelper$MediaStyle2;
                        iArr3 = iArr5;
                        Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
                        intent.setData(mediaLibraryService$MediaLibrarySession2.impl.sessionUri);
                        iArr2 = iArr4;
                        intent.setComponent(new ComponentName(playbackService, playbackService.getClass()));
                        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", sessionCommand4.customAction);
                        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", sessionCommand4.customExtras);
                        int i7 = realWeakMemoryCache.operationsSinceCleanUp + 1;
                        realWeakMemoryCache.operationsSinceCleanUp = i7;
                        notificationCompat$Builder.addAction(new NotificationCompat$Action(createWithResource, commandButton3.displayName, PendingIntent.getService(playbackService, i7, intent, (Util.SDK_INT >= 23 ? 67108864 : 0) | 134217728)));
                    } else {
                        mediaNotificationManager$$ExternalSyntheticLambda1 = mediaNotificationManager$$ExternalSyntheticLambda12;
                        defaultMediaNotificationProvider2 = defaultMediaNotificationProvider3;
                        player = player2;
                        mediaStyleNotificationHelper$MediaStyle = mediaStyleNotificationHelper$MediaStyle2;
                        iArr2 = iArr4;
                        iArr3 = iArr5;
                        Log.checkState(i6 != -1);
                        notificationCompat$Builder.addAction(new NotificationCompat$Action(IconCompat.createWithResource(context, commandButton3.iconResId), commandButton3.displayName, realWeakMemoryCache.createMediaActionPendingIntent(mediaLibraryService$MediaLibrarySession2, i6)));
                    }
                    if (i4 != 3) {
                        int i8 = commandButton3.extras.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                        if (i8 >= 0 && i8 < 3) {
                            i4++;
                            iArr2[i8] = i5;
                        } else if (i6 == 7 || i6 == 6) {
                            iArr3[0] = i5;
                            i5++;
                            build2 = regularImmutableList;
                            mediaNotificationManager$$ExternalSyntheticLambda12 = mediaNotificationManager$$ExternalSyntheticLambda1;
                            defaultMediaNotificationProvider3 = defaultMediaNotificationProvider2;
                            player2 = player;
                            mediaStyleNotificationHelper$MediaStyle2 = mediaStyleNotificationHelper$MediaStyle;
                            iArr5 = iArr3;
                            iArr4 = iArr2;
                        } else if (i6 == 1) {
                            iArr3[1] = i5;
                            i5++;
                            build2 = regularImmutableList;
                            mediaNotificationManager$$ExternalSyntheticLambda12 = mediaNotificationManager$$ExternalSyntheticLambda1;
                            defaultMediaNotificationProvider3 = defaultMediaNotificationProvider2;
                            player2 = player;
                            mediaStyleNotificationHelper$MediaStyle2 = mediaStyleNotificationHelper$MediaStyle;
                            iArr5 = iArr3;
                            iArr4 = iArr2;
                        } else {
                            if (i6 == 9 || i6 == 8) {
                                iArr3[2] = i5;
                            }
                            i5++;
                            build2 = regularImmutableList;
                            mediaNotificationManager$$ExternalSyntheticLambda12 = mediaNotificationManager$$ExternalSyntheticLambda1;
                            defaultMediaNotificationProvider3 = defaultMediaNotificationProvider2;
                            player2 = player;
                            mediaStyleNotificationHelper$MediaStyle2 = mediaStyleNotificationHelper$MediaStyle;
                            iArr5 = iArr3;
                            iArr4 = iArr2;
                        }
                    }
                    i5++;
                    build2 = regularImmutableList;
                    mediaNotificationManager$$ExternalSyntheticLambda12 = mediaNotificationManager$$ExternalSyntheticLambda1;
                    defaultMediaNotificationProvider3 = defaultMediaNotificationProvider2;
                    player2 = player;
                    mediaStyleNotificationHelper$MediaStyle2 = mediaStyleNotificationHelper$MediaStyle;
                    iArr5 = iArr3;
                    iArr4 = iArr2;
                }
                MediaNotificationManager$$ExternalSyntheticLambda1 mediaNotificationManager$$ExternalSyntheticLambda13 = mediaNotificationManager$$ExternalSyntheticLambda12;
                DefaultMediaNotificationProvider defaultMediaNotificationProvider4 = defaultMediaNotificationProvider3;
                Player player3 = player2;
                MediaStyleNotificationHelper$MediaStyle mediaStyleNotificationHelper$MediaStyle3 = mediaStyleNotificationHelper$MediaStyle2;
                int[] iArr6 = iArr4;
                int[] iArr7 = iArr5;
                if (i4 == 0) {
                    int i9 = 0;
                    for (int i10 = 0; i10 < 3; i10++) {
                        int i11 = iArr7[i10];
                        if (i11 != -1) {
                            iArr6[i9] = i11;
                            i9++;
                        }
                    }
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= 3) {
                        iArr = iArr6;
                    } else if (iArr6[i12] == -1) {
                        iArr = Arrays.copyOf(iArr6, i12);
                    } else {
                        i12++;
                    }
                }
                mediaStyleNotificationHelper$MediaStyle3.actionsToShowInCompact = iArr;
                if (player3.isCommandAvailable(18)) {
                    MediaMetadata mediaMetadata = player3.getMediaMetadata();
                    notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(mediaMetadata.title);
                    notificationCompat$Builder.setContentText(mediaMetadata.artist);
                    ListenableFuture loadBitmapFromMetadata = mediaLibraryService$MediaLibrarySession2.impl.bitmapLoader.loadBitmapFromMetadata(mediaMetadata);
                    if (loadBitmapFromMetadata != null) {
                        defaultMediaNotificationProvider = defaultMediaNotificationProvider4;
                        zzr zzrVar = (zzr) defaultMediaNotificationProvider.pendingOnBitmapLoadedFutureCallback;
                        if (zzrVar != null) {
                            zzrVar.zzc = true;
                        }
                        if (loadBitmapFromMetadata.isDone()) {
                            try {
                                notificationCompat$Builder.setLargeIcon((Bitmap) Bitmaps.getDone(loadBitmapFromMetadata));
                            } catch (CancellationException | ExecutionException e) {
                                Log.w("NotificationProvider", "Failed to load bitmap: " + e.getMessage());
                            }
                        } else {
                            zzr zzrVar2 = new zzr(notificationCompat$Builder, mediaNotificationManager$$ExternalSyntheticLambda13);
                            defaultMediaNotificationProvider.pendingOnBitmapLoadedFutureCallback = zzrVar2;
                            Handler applicationHandler = mediaLibraryService$MediaLibrarySession2.impl.getApplicationHandler();
                            Objects.requireNonNull(applicationHandler);
                            loadBitmapFromMetadata.addListener(new zzi(loadBitmapFromMetadata, 1, zzrVar2), new MediaNotificationManager$$ExternalSyntheticLambda0(applicationHandler, 1));
                        }
                        long currentTimeMillis = (player3.isPlaying() || player3.isPlayingAd() || player3.isCurrentMediaItemDynamic() || player3.getPlaybackParameters().speed != 1.0f) ? -9223372036854775807L : System.currentTimeMillis() - player3.getContentPosition();
                        z = currentTimeMillis != -9223372036854775807L;
                        if (!z) {
                            currentTimeMillis = 0;
                        }
                        notificationCompat$Builder.mNotification.when = currentTimeMillis;
                        notificationCompat$Builder.mShowWhen = z;
                        notificationCompat$Builder.mUseChronometer = z;
                        if (Util.SDK_INT >= 31) {
                            notificationCompat$Builder.mFgsDeferBehavior = 1;
                        }
                        notificationCompat$Builder.mContentIntent = mediaLibraryService$MediaLibrarySession2.impl.sessionActivity;
                        notificationCompat$Builder.mNotification.deleteIntent = realWeakMemoryCache.createMediaActionPendingIntent(mediaLibraryService$MediaLibrarySession2, 3L);
                        notificationCompat$Builder.setFlag(8, true);
                        notificationCompat$Builder.mNotification.icon = defaultMediaNotificationProvider.smallIconResourceId;
                        notificationCompat$Builder.setStyle(mediaStyleNotificationHelper$MediaStyle3);
                        notificationCompat$Builder.mVisibility = 1;
                        notificationCompat$Builder.setFlag(2, false);
                        notificationCompat$Builder.mGroupKey = "media3_group_key";
                        mediaNotificationManager.mainExecutor.execute(new MediaNotificationManager$$ExternalSyntheticLambda4(mediaNotificationManager, mediaLibraryService$MediaLibrarySession2, new ViewModelProvider(notificationCompat$Builder.build()), this.f$4));
                        return;
                    }
                }
                defaultMediaNotificationProvider = defaultMediaNotificationProvider4;
                if (player3.isPlaying()) {
                }
                if (currentTimeMillis != -9223372036854775807L) {
                }
                if (!z) {
                }
                notificationCompat$Builder.mNotification.when = currentTimeMillis;
                notificationCompat$Builder.mShowWhen = z;
                notificationCompat$Builder.mUseChronometer = z;
                if (Util.SDK_INT >= 31) {
                }
                notificationCompat$Builder.mContentIntent = mediaLibraryService$MediaLibrarySession2.impl.sessionActivity;
                notificationCompat$Builder.mNotification.deleteIntent = realWeakMemoryCache.createMediaActionPendingIntent(mediaLibraryService$MediaLibrarySession2, 3L);
                notificationCompat$Builder.setFlag(8, true);
                notificationCompat$Builder.mNotification.icon = defaultMediaNotificationProvider.smallIconResourceId;
                notificationCompat$Builder.setStyle(mediaStyleNotificationHelper$MediaStyle3);
                notificationCompat$Builder.mVisibility = 1;
                notificationCompat$Builder.setFlag(2, false);
                notificationCompat$Builder.mGroupKey = "media3_group_key";
                mediaNotificationManager.mainExecutor.execute(new MediaNotificationManager$$ExternalSyntheticLambda4(mediaNotificationManager, mediaLibraryService$MediaLibrarySession2, new ViewModelProvider(notificationCompat$Builder.build()), this.f$4));
                return;
            default:
                MediaSessionManager.RemoteUserInfo remoteUserInfo = (MediaSessionManager.RemoteUserInfo) this.f$2;
                ConnectionRequest connectionRequest = (ConnectionRequest) this.f$3;
                boolean z2 = this.f$4;
                MediaSessionService$MediaSessionServiceStub mediaSessionService$MediaSessionServiceStub = (MediaSessionService$MediaSessionServiceStub) this.f$0;
                Set set = mediaSessionService$MediaSessionServiceStub.pendingControllers;
                IMediaController iMediaController = (IMediaController) this.f$1;
                set.remove(iMediaController);
                boolean z3 = true;
                try {
                    PlaybackService playbackService2 = (PlaybackService) mediaSessionService$MediaSessionServiceStub.serviceReference.get();
                    if (playbackService2 != null) {
                        int i13 = connectionRequest.libraryVersion;
                        int i14 = connectionRequest.controllerInterfaceVersion;
                        MediaSession$ControllerInfo mediaSession$ControllerInfo = new MediaSession$ControllerInfo(remoteUserInfo, i13, i14, z2, new MediaSessionStub.Controller2Cb(iMediaController, i14), connectionRequest.connectionHints);
                        try {
                            mediaLibraryService$MediaLibrarySession = playbackService2.session;
                        } catch (Exception e2) {
                            Log.w("MSessionService", "Failed to add a session to session service", e2);
                        }
                        if (mediaLibraryService$MediaLibrarySession != null) {
                            playbackService2.addSession(mediaLibraryService$MediaLibrarySession);
                            z3 = false;
                            mediaLibraryService$MediaLibrarySession.impl.sessionStub.connect(iMediaController, mediaSession$ControllerInfo);
                            if (!z3) {
                                return;
                            }
                        }
                    }
                    try {
                        iMediaController.onDisconnected();
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                } catch (Throwable th) {
                    if (z3) {
                        try {
                            iMediaController.onDisconnected();
                        } catch (RemoteException unused2) {
                        }
                    }
                    throw th;
                }
        }
    }
}
