package androidx.media3.session;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda1 implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.IterationFinishedEvent, ListenerSet.Event {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaControllerImplBase f$0;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda1(MediaControllerImplBase mediaControllerImplBase, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaControllerImplBase;
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        this.f$0.getClass();
        ((Player.Listener) obj).onEvents(new Player.Events(flagSet));
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                iMediaSession.seekToPreviousMediaItem(this.f$0.controllerStub, i);
                break;
            case 1:
                iMediaSession.seekForward(this.f$0.controllerStub, i);
                break;
            case 2:
                iMediaSession.seekToDefaultPosition(this.f$0.controllerStub, i);
                break;
            case 3:
                iMediaSession.seekToPrevious(this.f$0.controllerStub, i);
                break;
            case 4:
                iMediaSession.clearMediaItems(this.f$0.controllerStub, i);
                break;
            case OffsetKt.Right /* 5 */:
            default:
                iMediaSession.decreaseDeviceVolume(this.f$0.controllerStub, i);
                break;
            case OffsetKt.End /* 6 */:
                iMediaSession.seekBack(this.f$0.controllerStub, i);
                break;
            case 7:
                iMediaSession.seekToNext(this.f$0.controllerStub, i);
                break;
            case 8:
                iMediaSession.pause(this.f$0.controllerStub, i);
                break;
            case OffsetKt.Start /* 9 */:
                iMediaSession.increaseDeviceVolume(this.f$0.controllerStub, i);
                break;
            case OffsetKt.Left /* 10 */:
                iMediaSession.play(this.f$0.controllerStub, i);
                break;
            case 11:
                iMediaSession.stop(this.f$0.controllerStub, i);
                break;
            case 12:
                iMediaSession.prepare(this.f$0.controllerStub, i);
                break;
            case 13:
                iMediaSession.seekToNextMediaItem(this.f$0.controllerStub, i);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.$r8$classId) {
            case OffsetKt.Horizontal /* 15 */:
                listener.onAvailableCommandsChanged(this.f$0.intersectedPlayerCommands);
                break;
            default:
                listener.onAvailableCommandsChanged(this.f$0.intersectedPlayerCommands);
                break;
        }
    }
}
