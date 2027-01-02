package androidx.media3.session;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda0 implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaControllerImplBase f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda0(MediaControllerImplBase mediaControllerImplBase, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = mediaControllerImplBase;
        this.f$1 = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.$r8$classId) {
            case 1:
                listener.onDeviceVolumeChanged(this.f$1, this.f$0.playerInfo.deviceMuted);
                break;
            case 2:
            case 4:
            case OffsetKt.End /* 6 */:
            case 7:
            default:
                listener.onDeviceVolumeChanged(this.f$1, this.f$0.playerInfo.deviceMuted);
                break;
            case 3:
                listener.onDeviceVolumeChanged(this.f$1, this.f$0.playerInfo.deviceMuted);
                break;
            case OffsetKt.Right /* 5 */:
                listener.onDeviceVolumeChanged(this.f$1, this.f$0.playerInfo.deviceMuted);
                break;
            case 8:
                listener.onDeviceVolumeChanged(this.f$1, this.f$0.playerInfo.deviceMuted);
                break;
            case OffsetKt.Start /* 9 */:
                listener.onDeviceVolumeChanged(this.f$1, this.f$0.playerInfo.deviceMuted);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                iMediaSession.seekToDefaultPositionWithMediaItemIndex(this.f$0.controllerStub, i, this.f$1);
                break;
            case 1:
            case 3:
            case OffsetKt.Right /* 5 */:
            default:
                iMediaSession.decreaseDeviceVolumeWithFlags(this.f$0.controllerStub, i, this.f$1);
                break;
            case 2:
                iMediaSession.removeMediaItem(this.f$0.controllerStub, i, this.f$1);
                break;
            case 4:
                iMediaSession.increaseDeviceVolumeWithFlags(this.f$0.controllerStub, i, this.f$1);
                break;
            case OffsetKt.End /* 6 */:
                iMediaSession.setRepeatMode(this.f$0.controllerStub, i, this.f$1);
                break;
            case 7:
                iMediaSession.setDeviceVolume(this.f$0.controllerStub, i, this.f$1);
                break;
        }
    }
}
