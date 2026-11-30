package com.sonora.player.audio;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import androidx.core.app.NotificationCompat$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.R;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class PlaybackService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlaybackService f$0;

    public /* synthetic */ PlaybackService$$ExternalSyntheticLambda0(PlaybackService playbackService, int i) {
        this.$r8$classId = i;
        this.f$0 = playbackService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PlaybackService playbackService = this.f$0;
                if (playbackService.session == null || playbackService.getMediaNotificationManager().startedInForeground) {
                    return;
                }
                try {
                    Object systemService = playbackService.getSystemService("notification");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                    ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("playback", playbackService.getString(R.string.playback_channel_name), 2));
                    NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(playbackService, "playback");
                    notificationCompat$Builder.mNotification.icon = R.drawable.playback_ic_notification;
                    notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength("Sonora");
                    notificationCompat$Builder.setFlag(2, false);
                    Notification build = notificationCompat$Builder.build();
                    Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                    playbackService.startForeground(1001, build, 2);
                    playbackService.stopForeground(1);
                    return;
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                    return;
                }
            case 1:
                synchronized (this.f$0.lock) {
                }
                return;
            default:
                PlaybackService.m677$r8$lambda$GOet3wbTne_oASrvrvYwTw_4k(this.f$0);
                return;
        }
    }
}
