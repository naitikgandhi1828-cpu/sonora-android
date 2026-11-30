package androidx.media3.session;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.compose.ui.node.NodeChain;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import com.google.common.collect.ImmutableList;

/* loaded from: classes.dex */
public final class MediaSessionImpl$PlayerInfoChangedHandler extends Handler {
    public boolean excludeTimeline;
    public boolean excludeTracks;
    public final /* synthetic */ MediaLibrarySessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSessionImpl$PlayerInfoChangedHandler(MediaLibrarySessionImpl mediaLibrarySessionImpl, Looper looper) {
        super(looper);
        this.this$0 = mediaLibrarySessionImpl;
        this.excludeTimeline = true;
        this.excludeTracks = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        MediaSession$ControllerInfo mediaSession$ControllerInfo;
        int i;
        int i2;
        Player.Commands intersect;
        MediaSession$ControllerCb mediaSession$ControllerCb;
        if (message.what != 1) {
            throw new IllegalStateException("Invalid message what=" + message.what);
        }
        MediaLibrarySessionImpl mediaLibrarySessionImpl = this.this$0;
        PlayerInfo copyWithTimelineAndSessionPositionInfo = mediaLibrarySessionImpl.playerInfo.copyWithTimelineAndSessionPositionInfo(mediaLibrarySessionImpl.playerWrapper.getCurrentTimelineWithCommandCheck(), mediaLibrarySessionImpl.playerWrapper.createSessionPositionInfoForBundling(), mediaLibrarySessionImpl.playerInfo.timelineChangeReason);
        mediaLibrarySessionImpl.playerInfo = copyWithTimelineAndSessionPositionInfo;
        boolean z = this.excludeTimeline;
        boolean z2 = this.excludeTracks;
        MediaSessionStub mediaSessionStub = mediaLibrarySessionImpl.sessionStub;
        PlayerInfo generateAndCacheUniqueTrackGroupIds = mediaSessionStub.generateAndCacheUniqueTrackGroupIds(copyWithTimelineAndSessionPositionInfo);
        MetadataRepo metadataRepo = mediaSessionStub.connectedControllersManager;
        ImmutableList connectedControllers = metadataRepo.getConnectedControllers();
        int i3 = 0;
        while (i3 < connectedControllers.size()) {
            MediaSession$ControllerInfo mediaSession$ControllerInfo2 = (MediaSession$ControllerInfo) connectedControllers.get(i3);
            try {
                NodeChain.Differ sequencedFutureManager = metadataRepo.getSequencedFutureManager(mediaSession$ControllerInfo2);
                if (sequencedFutureManager != null) {
                    i2 = sequencedFutureManager.obtainNextSequenceNumber();
                } else if (!mediaLibrarySessionImpl.isConnected(mediaSession$ControllerInfo2)) {
                    break;
                } else {
                    i2 = 0;
                }
                intersect = MediaUtils.intersect(metadataRepo.getAvailablePlayerCommands(mediaSession$ControllerInfo2), mediaLibrarySessionImpl.playerWrapper.getAvailableCommands());
                mediaSession$ControllerCb = mediaSession$ControllerInfo2.controllerCb;
                Log.checkStateNotNull(mediaSession$ControllerCb);
                mediaSession$ControllerInfo = mediaSession$ControllerInfo2;
                i = i3;
            } catch (DeadObjectException unused) {
                mediaSession$ControllerInfo = mediaSession$ControllerInfo2;
                i = i3;
            } catch (RemoteException e) {
                e = e;
                mediaSession$ControllerInfo = mediaSession$ControllerInfo2;
                i = i3;
            }
            try {
                mediaSession$ControllerCb.onPlayerInfoChanged(i2, generateAndCacheUniqueTrackGroupIds, intersect, z, z2);
            } catch (DeadObjectException unused2) {
                mediaSessionStub.connectedControllersManager.removeController(mediaSession$ControllerInfo);
                i3 = i + 1;
            } catch (RemoteException e2) {
                e = e2;
                Log.w("MediaSessionImpl", "Exception in " + mediaSession$ControllerInfo.toString(), e);
                i3 = i + 1;
            }
            i3 = i + 1;
        }
        this.excludeTimeline = true;
        this.excludeTracks = true;
    }

    public final void sendPlayerInfoChangedMessage(boolean z, boolean z2) {
        boolean z3 = false;
        this.excludeTimeline = this.excludeTimeline && z;
        if (this.excludeTracks && z2) {
            z3 = true;
        }
        this.excludeTracks = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }
}
