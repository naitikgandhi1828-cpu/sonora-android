package androidx.media3.session;

import android.os.RemoteException;
import androidx.emoji2.text.MetadataRepo;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.sonora.player.audio.PlaybackService;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrarySessionImpl f$0;

    public /* synthetic */ MediaSessionImpl$$ExternalSyntheticLambda0(MediaLibrarySessionImpl mediaLibrarySessionImpl, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrarySessionImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = this.f$0;
                MediaSessionImpl$PlayerListener mediaSessionImpl$PlayerListener = mediaLibrarySessionImpl.playerListener;
                if (mediaSessionImpl$PlayerListener != null) {
                    mediaLibrarySessionImpl.playerWrapper.removeListener(mediaSessionImpl$PlayerListener);
                    return;
                }
                return;
            case 1:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = this.f$0;
                ViewModelProvider viewModelProvider = mediaLibrarySessionImpl2.mediaSessionListener;
                if (viewModelProvider != null) {
                    ((PlaybackService) viewModelProvider.impl).onUpdateNotificationInternal(mediaLibrarySessionImpl2.instance$1, false);
                    return;
                }
                return;
            case 2:
                MediaLibrarySessionImpl mediaLibrarySessionImpl3 = this.f$0;
                synchronized (mediaLibrarySessionImpl3.lock) {
                    try {
                        if (mediaLibrarySessionImpl3.closed) {
                            return;
                        }
                        final SessionPositionInfo createSessionPositionInfoForBundling = mediaLibrarySessionImpl3.playerWrapper.createSessionPositionInfoForBundling();
                        if (!mediaLibrarySessionImpl3.onPlayerInfoChangedHandler.hasMessages(1) && MediaUtils.areSessionPositionInfosInSamePeriodOrAd(createSessionPositionInfoForBundling, mediaLibrarySessionImpl3.playerInfo.sessionPositionInfo)) {
                            MetadataRepo metadataRepo = mediaLibrarySessionImpl3.sessionStub.connectedControllersManager;
                            ImmutableList connectedControllers = metadataRepo.getConnectedControllers();
                            for (int i = 0; i < connectedControllers.size(); i++) {
                                final MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) connectedControllers.get(i);
                                final boolean isPlayerCommandAvailable = metadataRepo.isPlayerCommandAvailable(mediaSession$ControllerInfo, 16);
                                final boolean isPlayerCommandAvailable2 = metadataRepo.isPlayerCommandAvailable(mediaSession$ControllerInfo, 17);
                                mediaLibrarySessionImpl3.dispatchRemoteControllerTaskWithoutReturn(mediaSession$ControllerInfo, new MediaSessionImpl$RemoteControllerTask() { // from class: androidx.media3.session.MediaSessionImpl$$ExternalSyntheticLambda15
                                    @Override // androidx.media3.session.MediaSessionImpl$RemoteControllerTask
                                    public final void run(MediaSession$ControllerCb mediaSession$ControllerCb, int i2) {
                                        mediaSession$ControllerCb.onPeriodicSessionPositionInfoChanged(i2, SessionPositionInfo.this, isPlayerCommandAvailable, isPlayerCommandAvailable2, mediaSession$ControllerInfo.interfaceVersion);
                                    }
                                });
                            }
                            try {
                                mediaLibrarySessionImpl3.sessionLegacyStub.controllerLegacyCbForBroadcast.onPeriodicSessionPositionInfoChanged(0, createSessionPositionInfoForBundling, true, true, 0);
                            } catch (RemoteException e) {
                                Log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                        mediaLibrarySessionImpl3.schedulePeriodicSessionPositionInfoChanges();
                        return;
                    } finally {
                    }
                }
            default:
                this.f$0.schedulePeriodicSessionPositionInfoChanges();
                return;
        }
    }
}
