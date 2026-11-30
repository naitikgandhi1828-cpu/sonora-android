package androidx.media3.session;

import android.os.Looper;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaNotificationManager;
import com.google.common.collect.RegularImmutableList;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionImpl$$ExternalSyntheticLambda16 implements MediaControllerStub.ControllerTask, MediaSessionImpl$RemoteControllerTask {
    public final /* synthetic */ Player.Commands f$0;

    public /* synthetic */ MediaSessionImpl$$ExternalSyntheticLambda16(Player.Commands commands) {
        this.f$0 = commands;
    }

    @Override // androidx.media3.session.MediaSessionImpl$RemoteControllerTask
    public void run(MediaSession$ControllerCb mediaSession$ControllerCb, int i) {
        mediaSession$ControllerCb.onAvailableCommandsChangedFromPlayer(i, this.f$0);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        boolean z;
        if (mediaControllerImplBase.isConnected()) {
            Player.Commands commands = mediaControllerImplBase.playerCommandsFromPlayer;
            int i = Util.SDK_INT;
            Player.Commands commands2 = this.f$0;
            if (Objects.equals(commands, commands2)) {
                return;
            }
            mediaControllerImplBase.playerCommandsFromPlayer = commands2;
            Player.Commands commands3 = mediaControllerImplBase.intersectedPlayerCommands;
            Player.Commands createIntersectedCommandsEnsuringCommandReleaseAvailable = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(mediaControllerImplBase.playerCommandsFromSession, commands2);
            mediaControllerImplBase.intersectedPlayerCommands = createIntersectedCommandsEnsuringCommandReleaseAvailable;
            if (createIntersectedCommandsEnsuringCommandReleaseAvailable.equals(commands3)) {
                z = false;
            } else {
                RegularImmutableList regularImmutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
                RegularImmutableList resolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.mediaButtonPreferencesOriginal, mediaControllerImplBase.customLayoutOriginal, mediaControllerImplBase.sessionCommands, mediaControllerImplBase.intersectedPlayerCommands);
                mediaControllerImplBase.resolvedMediaButtonPreferences = resolveMediaButtonPreferences;
                z = !resolveMediaButtonPreferences.equals(regularImmutableList);
                mediaControllerImplBase.listeners.sendEvent(13, new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 16));
            }
            if (z) {
                MediaController mediaController = mediaControllerImplBase.instance;
                mediaController.getClass();
                Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                MediaNotificationManager.MediaControllerListener mediaControllerListener = mediaController.listener;
                mediaControllerListener.getClass();
                mediaControllerListener.onMediaButtonPreferencesChanged();
            }
        }
    }
}
