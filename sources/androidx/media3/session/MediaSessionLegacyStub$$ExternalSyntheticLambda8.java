package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSessionLegacyStub;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda8 implements MediaControllerImplBase.RemoteSessionTask, MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ float f$1;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda8(Object obj, float f, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = f;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        ((MediaSessionLegacyStub) this.f$0).sessionImpl.playerWrapper.setPlaybackSpeed(this.f$1);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 1:
                iMediaSession.setPlaybackSpeed(((MediaControllerImplBase) this.f$0).controllerStub, i, this.f$1);
                break;
            default:
                iMediaSession.setVolume(((MediaControllerImplBase) this.f$0).controllerStub, i, this.f$1);
                break;
        }
    }
}
