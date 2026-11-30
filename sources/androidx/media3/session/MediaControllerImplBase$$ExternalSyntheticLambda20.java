package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda20 implements ListenerSet.Event, MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaControllerImplBase f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda20(MediaControllerImplBase mediaControllerImplBase, boolean z, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaControllerImplBase;
        this.f$1 = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                listener.onDeviceVolumeChanged(this.f$0.playerInfo.deviceVolume, this.f$1);
                break;
            default:
                listener.onDeviceVolumeChanged(this.f$0.playerInfo.deviceVolume, this.f$1);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 1:
                iMediaSession.setShuffleModeEnabled(this.f$0.controllerStub, i, this.f$1);
                break;
            case 2:
                iMediaSession.setDeviceMuted(this.f$0.controllerStub, i, this.f$1);
                break;
            default:
                iMediaSession.setPlayWhenReady(this.f$0.controllerStub, i, this.f$1);
                break;
        }
    }
}
